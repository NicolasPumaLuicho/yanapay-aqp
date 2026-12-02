package com.example.yanapayaqp.data.repo

import android.content.Context
import com.example.yanapayaqp.data.local.FavoriteEntity
import com.example.yanapayaqp.data.local.YanapayDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoritesRepository(context: Context) {

    private val dao = YanapayDatabase.get(context).yanapayDao()

    fun favoriteIds(): Flow<Set<String>> =
        dao.observeFavoriteIds().map { it.toSet() }

    suspend fun toggle(placeId: String) {
        if (placeId in dao.favoriteIdsOnce()) {
            dao.removeFavorite(placeId)
        } else {
            dao.addFavorite(FavoriteEntity(placeId))
        }
    }

    suspend fun importAll(placeIds: Set<String>) {
        if (placeIds.isEmpty()) return
        dao.addFavorites(placeIds.map { FavoriteEntity(it) })
    }
}
