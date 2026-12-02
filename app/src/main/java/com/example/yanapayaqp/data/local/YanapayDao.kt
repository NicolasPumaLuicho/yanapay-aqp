package com.example.yanapayaqp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface YanapayDao {

    @Query("SELECT placeId FROM favorites")
    fun observeFavoriteIds(): Flow<List<String>>

    @Query("SELECT placeId FROM favorites")
    suspend fun favoriteIdsOnce(): List<String>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavorite(favorite: FavoriteEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavorites(favorites: List<FavoriteEntity>)

    @Query("DELETE FROM favorites WHERE placeId = :placeId")
    suspend fun removeFavorite(placeId: String)

    @Query("SELECT placeId FROM route_stops ORDER BY position ASC")
    fun observeRouteIds(): Flow<List<String>>

    @Query("SELECT placeId FROM route_stops ORDER BY position ASC")
    suspend fun routeIdsOnce(): List<String>

    @Query("SELECT * FROM route_stops ORDER BY position ASC")
    suspend fun routeStops(): List<RouteStopEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addRouteStop(stop: RouteStopEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addRouteStops(stops: List<RouteStopEntity>)

    @Query("DELETE FROM route_stops WHERE placeId = :placeId")
    suspend fun removeRouteStop(placeId: String)

    @Query("DELETE FROM route_stops")
    suspend fun clearRoute()

    @Query("DELETE FROM favorites")
    suspend fun clearFavorites()
}
