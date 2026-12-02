package com.example.yanapayaqp

import android.app.Application
import androidx.glance.appwidget.updateAll
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import com.example.yanapayaqp.data.Places
import com.example.yanapayaqp.data.ThemeMode
import com.example.yanapayaqp.data.UserPrefs
import com.example.yanapayaqp.data.repo.AiErrorKind
import com.example.yanapayaqp.data.repo.AiException
import com.example.yanapayaqp.data.repo.AiRepository
import com.example.yanapayaqp.data.repo.FavoritesRepository
import com.example.yanapayaqp.data.repo.RouteRepository
import com.example.yanapayaqp.widget.PlaceOfDayWidget
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class ChatRole { USER, GUIDE }

data class ChatMessage(
    val role: ChatRole,
    val text: String,
    val suggestions: List<String> = emptyList()
)

data class AiStatus(
    val loading: Boolean = false,
    val error: AiErrorKind? = null,
    val failedQuestion: String? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val context: Application get() = getApplication()

    private val favoritesRepository = FavoritesRepository(context)
    private val routeRepository = RouteRepository(context)
    private val aiRepository = AiRepository(context, BuildConfig.GEMINI_API_KEY)

    val language: StateFlow<Lang> =
        UserPrefs.language(context).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), Lang.ES)

    val theme: StateFlow<ThemeMode> =
        UserPrefs.theme(context).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ThemeMode.SYSTEM)

    val favorites: StateFlow<Set<String>> =
        favoritesRepository.favoriteIds()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    val routeIds: StateFlow<List<String>> =
        routeRepository.routeIds()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val routePlaces: StateFlow<List<Place>> =
        routeIds.map { Places.ofIDs(it) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chat: StateFlow<List<ChatMessage>> = chatMessages.asStateFlow()

    private val chatStatus = MutableStateFlow(AiStatus())
    val chatState: StateFlow<AiStatus> = chatStatus.asStateFlow()

    private val summaryStatus = MutableStateFlow(AiStatus())
    val summaryState: StateFlow<AiStatus> = summaryStatus.asStateFlow()

    private val summaryText = MutableStateFlow<String?>(null)
    val routeSummary: StateFlow<String?> = summaryText.asStateFlow()

    init {
        migrateLegacyData()
    }

    private fun migrateLegacyData() {
        viewModelScope.launch {
            val alreadyMigrated = UserPrefs.migrated(context).first()
            if (alreadyMigrated) return@launch
            val oldFavorites = UserPrefs.favorites(context).first()
            val oldRoute = UserPrefs.route(context).first()
            favoritesRepository.importAll(oldFavorites)
            routeRepository.importAll(oldRoute)
            UserPrefs.markMigrated(context)
        }
    }

    fun toggleFavorite(id: String) {
        viewModelScope.launch { favoritesRepository.toggle(id) }
    }

    fun addToRoute(id: String) {
        viewModelScope.launch { routeRepository.add(id) }
    }

    fun removeFromRoute(id: String) {
        viewModelScope.launch { routeRepository.remove(id) }
    }

    fun moveInRoute(from: Int, to: Int) {
        viewModelScope.launch { routeRepository.move(from, to) }
    }

    fun clearRoute() {
        viewModelScope.launch { routeRepository.clear() }
    }

    fun setLanguage(lang: Lang) {
        viewModelScope.launch {
            UserPrefs.setLanguage(context, lang)
            PlaceOfDayWidget().updateAll(context)
        }
    }

    fun setTheme(theme: ThemeMode) {
        viewModelScope.launch { UserPrefs.setTheme(context, theme) }
    }

    fun sendChat(question: String) {
        val trimmed = question.trim()
        if (trimmed.isEmpty() || chatStatus.value.loading) return
        chatMessages.update {
            it + ChatMessage(ChatRole.USER, trimmed)
        }
        chatStatus.value = AiStatus(loading = true)
        val history = chatMessages.value
            .dropLast(1)
            .takeLast(8)
            .map { m -> (if (m.role == ChatRole.USER) "user" else "model") to m.text }
        val currentLang = language.value
        val currentRoute = routeIds.value
        viewModelScope.launch {
            try {
                val reply = aiRepository.chat(trimmed, history, currentLang, currentRoute)
                chatMessages.update {
                    it + ChatMessage(ChatRole.GUIDE, reply.text, reply.suggestedIds)
                }
                chatStatus.value = AiStatus()
            } catch (e: AiException) {
                chatStatus.value = AiStatus(error = e.kind, failedQuestion = trimmed)
            }
        }
    }

    fun retryChat() {
        val failed = chatStatus.value.failedQuestion ?: return
        chatMessages.update { messages ->
            messages.dropLastWhile { it.role == ChatRole.USER && it.text == failed }
        }
        chatStatus.value = AiStatus()
        sendChat(failed)
    }

    fun clearChat() {
        chatMessages.value = emptyList()
        chatStatus.value = AiStatus()
    }

    fun requestRouteSummary() {
        val route = routePlaces.value
        if (route.isEmpty() || summaryStatus.value.loading) return
        summaryStatus.value = AiStatus(loading = true)
        summaryText.value = null
        val lang = language.value
        viewModelScope.launch {
            try {
                summaryText.value = aiRepository.routeSummary(route, lang)
                summaryStatus.value = AiStatus()
            } catch (e: AiException) {
                summaryStatus.value = AiStatus(error = e.kind)
            }
        }
    }

    fun dismissRouteSummary() {
        summaryText.value = null
        summaryStatus.value = AiStatus()
    }
}
