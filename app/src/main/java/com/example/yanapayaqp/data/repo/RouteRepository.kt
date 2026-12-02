package com.example.yanapayaqp.data.repo

import android.content.Context
import com.example.yanapayaqp.data.local.RouteStopEntity
import com.example.yanapayaqp.data.local.YanapayDatabase
import kotlinx.coroutines.flow.Flow

class RouteRepository(context: Context) {

    private val dao = YanapayDatabase.get(context).yanapayDao()

    fun routeIds(): Flow<List<String>> = dao.observeRouteIds()

    suspend fun add(placeId: String) {
        val current = dao.routeIdsOnce()
        if (placeId in current) return
        dao.addRouteStop(RouteStopEntity(placeId, current.size))
    }

    suspend fun remove(placeId: String) {
        val stops = dao.routeStops()
        if (stops.none { it.placeId == placeId }) return
        dao.removeRouteStop(placeId)
        reindex(stops.filterNot { it.placeId == placeId })
    }

    suspend fun move(from: Int, to: Int) {
        val stops = dao.routeStops().toMutableList()
        if (from !in stops.indices || to !in stops.indices || from == to) return
        val item = stops.removeAt(from)
        stops.add(to, item)
        reindex(stops)
    }

    suspend fun clear() = dao.clearRoute()

    suspend fun importAll(placeIdsInOrder: List<String>) {
        if (placeIdsInOrder.isEmpty()) return
        val existing = dao.routeIdsOnce()
        dao.addRouteStops(
            placeIdsInOrder.filter { it !in existing }
                .mapIndexed { index, id -> RouteStopEntity(id, existing.size + index) }
        )
    }

    private suspend fun reindex(stops: List<RouteStopEntity>) {
        dao.clearRoute()
        dao.addRouteStops(stops.mapIndexed { index, stop -> stop.copy(position = index) })
    }
}
