package com.example.yanapayaqp.data.repo

import android.content.Context
import com.example.yanapayaqp.data.Category
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import com.example.yanapayaqp.data.Places
import com.example.yanapayaqp.data.remote.GeminiContent
import com.example.yanapayaqp.data.remote.GeminiGenerationConfig
import com.example.yanapayaqp.data.remote.GeminiPart
import com.example.yanapayaqp.data.remote.GeminiRequest
import com.example.yanapayaqp.data.remote.GeminiResponse
import com.example.yanapayaqp.data.remote.GeminiService
import okhttp3.OkHttpClient
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException
import java.util.concurrent.TimeUnit

enum class AiErrorKind { KEY, NETWORK, SERVER, EMPTY }

class AiException(val kind: AiErrorKind) : Exception()

data class AiReply(val text: String, val suggestedIds: List<String>)

class AiRepository(context: Context, private val apiKey: String) {

    private val service: GeminiService = Retrofit.Builder()
        .baseUrl("https://generativelanguage.googleapis.com/")
        .client(
            OkHttpClient.Builder()
                .connectTimeout(20, TimeUnit.SECONDS)
                .readTimeout(90, TimeUnit.SECONDS)
                .build()
        )
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(GeminiService::class.java)

    suspend fun chat(
        question: String,
        history: List<Pair<String, String>>,
        lang: Lang,
        routeIds: List<String>
    ): AiReply {
        val system = """
            Eres el guía turístico oficial de la app Yanapay AQP, sobre Arequipa, Perú.
            Solo puedes recomendar lugares de este catálogo (usa los ids exactos):
            ${catalog(lang)}
            La ruta actual del usuario (en orden) es: ${routeIds.ifEmpty { listOf("vacía") }.joinToString(", ")}.
            Reglas:
            - Responde en el idioma cuyo código es '${lang.tag}'. Si el código es 'qu' o 'ay', responde en español sencillo.
            - Estilo cercano y concreto, máximo 150 palabras.
            - Si recomiendas lugares del catálogo, cierra tu respuesta con EXACTAMENTE una línea:
              SUGERENCIAS: id1, id2, id3 (hasta 5 ids; solo si recomendaste lugares).
            - No inventes lugares ni precios que no estén en el catálogo.
        """.trimIndent()

        val contents = history.map { (role, text) ->
            GeminiContent(
                role = if (role == "user") "user" else "model",
                parts = listOf(GeminiPart(text))
            )
        } + GeminiContent(role = "user", parts = listOf(GeminiPart(question)))

        val text = generate {
            GeminiRequest(
                contents = contents,
                systemInstruction = GeminiContent(parts = listOf(GeminiPart(system))),
                generationConfig = GeminiGenerationConfig()
            )
        }
        val (clean, ids) = parseSuggestions(text)
        return AiReply(clean, ids)
    }

    suspend fun routeSummary(places: List<Place>, lang: Lang): String {
        val list = places.joinToString("\n") { p ->
            "- ${p.name[lang]} (${p.durationMin} min, ${p.price[lang]}, mejor momento: ${p.bestTime[lang]})"
        }
        val system = """
            Arma el itinerario ideal para la ruta del usuario en Arequipa con estos lugares EN ESTE ORDEN:
            $list
            Devuelve un itinerario claro: orden con horas aproximadas (empieza 9:00), duración total,
            un tip práctico por lugar y un dato histórico breve del más importante. Máximo 180 palabras.
            Responde en el idioma cuyo código es '${lang.tag}' (si es 'qu' o 'ay', en español sencillo).
            No incluyas línea SUGERENCIAS.
        """.trimIndent()

        val contents = listOf(
            GeminiContent(role = "user", parts = listOf(GeminiPart("Arma mi itinerario.")))
        )
        return generate {
            GeminiRequest(
                contents = contents,
                systemInstruction = GeminiContent(parts = listOf(GeminiPart(system))),
                generationConfig = GeminiGenerationConfig()
            )
        }
    }

    private suspend fun generate(request: (String) -> GeminiRequest): String {
        if (apiKey.isBlank()) throw AiException(AiErrorKind.KEY)
        val models = listOf("gemini-3.6-flash", "gemini-3.5-flash-lite", "gemini-flash-lite-latest", "gemini-3.1-flash-lite", "gemini-3.5-flash")
        var lastError: AiException? = null
        for (model in models) {
            try {
                val response = service.generate(model, apiKey, request(model))
                val text = response.candidates?.firstOrNull()
                    ?.content?.parts
                    ?.joinToString("") { it.text }
                    ?.trim()
                    .orEmpty()
                if (text.isBlank()) throw AiException(AiErrorKind.EMPTY)
                return text
            } catch (e: HttpException) {
                val kind = if (e.code() in listOf(400, 401, 403)) AiErrorKind.KEY else AiErrorKind.SERVER
                lastError = AiException(kind)
                if (kind == AiErrorKind.KEY) throw lastError
            } catch (e: IOException) {
                lastError = AiException(AiErrorKind.NETWORK)
            }
        }
        throw lastError ?: AiException(AiErrorKind.SERVER)
    }

    private fun parseSuggestions(text: String): Pair<String, List<String>> {
        val suggestionLine = text.lines().firstOrNull {
            it.trim().startsWith("SUGERENCIAS:", ignoreCase = true)
        } ?: return text.trim() to emptyList()

        val ids = suggestionLine.substringAfter(":")
            .split(",", " ")
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .filter { Places.find(it) != null }
            .distinct()
            .take(5)

        val clean = text.lines()
            .filterNot { it.trim().startsWith("SUGERENCIAS:", ignoreCase = true) }
            .joinToString("\n")
            .trim()
            .replace("**", "")
        return clean to ids
    }

    private fun categoryLabel(category: Category): String = when (category) {
        Category.HISTORIA -> "Historia"
        Category.MUSEOS -> "Museos"
        Category.MIRADORES -> "Miradores"
        Category.NATURALEZA -> "Naturaleza"
        Category.AVENTURA -> "Aventura"
        Category.GASTRONOMIA -> "Gastronomía"
    }

    private fun catalog(lang: Lang): String = Places.all.joinToString("\n") { p ->
        "- id: ${p.id} | ${p.name[lang]} | ${categoryLabel(p.category)} | ${p.durationMin} min | ${p.price[lang]} | mejor momento: ${p.bestTime[lang]} | ${p.tagline[lang]}"
    }
}
