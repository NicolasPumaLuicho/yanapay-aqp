package com.example.yanapayaqp.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "yanapay_prefs")

object UserPrefs {
    private val FAVORITES = stringSetPreferencesKey("favoritos")
    private val ROUTE = stringPreferencesKey("ruta")
    private val LANGUAGE = stringPreferencesKey("idioma")
    private val THEME = stringPreferencesKey("tema")
    private val MIGRATED = booleanPreferencesKey("room_migrado")

    fun favorites(context: Context): Flow<Set<String>> =
        context.dataStore.data.map { it[FAVORITES] ?: emptySet() }

    fun route(context: Context): Flow<List<String>> =
        context.dataStore.data.map { data ->
            data[ROUTE]?.split(",")?.filter { it.isNotBlank() } ?: emptyList()
        }

    fun language(context: Context): Flow<Lang> =
        context.dataStore.data.map { Lang.fromTag(it[LANGUAGE]) }

    fun theme(context: Context): Flow<ThemeMode> =
        context.dataStore.data.map { ThemeMode.fromValue(it[THEME]) }

    suspend fun toggleFavorite(context: Context, id: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[FAVORITES] ?: emptySet()
            prefs[FAVORITES] = if (id in current) current - id else current + id
        }
    }

    suspend fun addToRoute(context: Context, id: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[ROUTE].orEmpty().split(",").filter { it.isNotBlank() }
            if (id !in current) prefs[ROUTE] = (current + id).joinToString(",")
        }
    }

    suspend fun removeFromRoute(context: Context, id: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[ROUTE].orEmpty().split(",").filter { it.isNotBlank() }
            prefs[ROUTE] = current.filterNot { it == id }.joinToString(",")
        }
    }

    suspend fun moveInRoute(context: Context, from: Int, to: Int) {
        context.dataStore.edit { prefs ->
            val current = prefs[ROUTE].orEmpty().split(",").filter { it.isNotBlank() }.toMutableList()
            if (from in current.indices && to in current.indices) {
                val item = current.removeAt(from)
                current.add(to, item)
                prefs[ROUTE] = current.joinToString(",")
            }
        }
    }

    suspend fun clearRoute(context: Context) {
        context.dataStore.edit { it[ROUTE] = "" }
    }

    suspend fun setLanguage(context: Context, lang: Lang) {
        context.dataStore.edit { it[LANGUAGE] = lang.tag }
    }

    suspend fun setTheme(context: Context, theme: ThemeMode) {
        context.dataStore.edit { it[THEME] = theme.value }
    }

    fun migrated(context: Context): Flow<Boolean> =
        context.dataStore.data.map { it[MIGRATED] ?: false }

    suspend fun markMigrated(context: Context) {
        context.dataStore.edit { it[MIGRATED] = true }
    }
}
