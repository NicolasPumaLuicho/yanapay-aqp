package com.example.yanapayaqp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val placeId: String,
    val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "route_stops")
data class RouteStopEntity(
    @PrimaryKey val placeId: String,
    val position: Int
)
