package com.example.yanapayaqp.ui.screens

import android.graphics.drawable.Drawable
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.MyLocation
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.example.yanapayaqp.R
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import com.example.yanapayaqp.data.Places
import com.example.yanapayaqp.ui.components.CategoryPill
import com.example.yanapayaqp.ui.components.DurationChip
import com.example.yanapayaqp.ui.components.PlaceImage
import com.example.yanapayaqp.ui.components.categoryColor
import com.example.yanapayaqp.ui.components.pressScale
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.XYTileSource
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

private val osmTileSource = XYTileSource(
    "OSMDe",
    0,
    19,
    256,
    ".png",
    arrayOf("https://tile.openstreetmap.de/")
)

@Composable
fun MapScreen(
    lang: Lang,
    favorites: Set<String>,
    initialPlaceId: String? = null,
    onPlaceClick: (Place) -> Unit,
    onToggleFavorite: (String) -> Unit
) {
    val context = LocalContext.current
    var selected by remember { mutableStateOf(Places.find(initialPlaceId)) }
    var mapVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { mapVisible = true }
    val mapAlpha by animateFloatAsState(
        targetValue = if (mapVisible) 1f else 0f,
        animationSpec = tween(450),
        label = "mapAlpha"
    )

    val mapView = remember {
        val config = Configuration.getInstance()
        config.load(context, context.getSharedPreferences("osmdroid", android.content.Context.MODE_PRIVATE))
        config.userAgentValue = "YanapayAQP/1.0 (educational app)"
        MapView(context).apply {
            setTileSource(osmTileSource)
            setMultiTouchControls(true)
            setTilesScaledToDpi(true)
            controller.setZoom(12.6)
            controller.setCenter(
                if (initialPlaceId != null) {
                    Places.find(initialPlaceId)?.let { GeoPoint(it.lat, it.lon) }
                        ?: GeoPoint(-16.3989, -71.5369)
                } else GeoPoint(-16.3989, -71.5369)
            )
        }
    }

    LaunchedEffect(initialPlaceId) {
        Places.find(initialPlaceId)?.let {
            mapView.controller.zoomTo(15.5)
            mapView.controller.animateTo(GeoPoint(it.lat, it.lon))
            selected = it
        }
    }

    DisposableEffect(Unit) {
        mapView.onResume()
        onDispose {
            mapView.onPause()
            mapView.onDetach()
        }
    }

    Box(Modifier.fillMaxSize()) {
        AndroidView(
            factory = { mapView },
            update = { view ->
                view.overlays.clear()
                Places.all.forEach { place ->
                    val marker = Marker(view).apply {
                        position = GeoPoint(place.lat, place.lon)
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        title = place.name[lang]
                        snippet = place.tagline[lang]
                        icon = tintedPin(context, categoryColor(place.category).toArgb())
                        setOnMarkerClickListener { _, _ ->
                            selected = place
                            view.controller.zoomTo(15.5)
                            view.controller.animateTo(GeoPoint(place.lat, place.lon))
                            true
                        }
                    }
                    view.overlays.add(marker)
                }
                view.invalidate()
            },
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { alpha = mapAlpha }
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.background.copy(alpha = 0.92f),
                            Color.Transparent
                        )
                    )
                )
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {
            Column {
                Text(
                    text = stringResource(R.string.map_title),
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(8.dp))
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                    shape = CircleShape
                ) {
                    Text(
                        text = stringResource(R.string.map_hint),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                    )
                }
            }
        }

        Text(
            text = "© OpenStreetMap",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .navigationBarsPadding()
                .padding(14.dp)
        )

        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = CircleShape,
            shadowElevation = 4.dp,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            IconButton(
                onClick = {
                    selected = null
                    mapView.controller.zoomTo(12.6)
                    mapView.controller.animateTo(GeoPoint(-16.3989, -71.5369))
                }
            ) {
                Icon(
                    Icons.Outlined.MyLocation,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        AnimatedContent(
            targetState = selected,
            transitionSpec = {
                (slideInVertically(tween(320)) { it } + fadeIn(tween(220))) togetherWith
                    (slideOutVertically(tween(240)) { it } + fadeOut(tween(160)))
            },
            label = "mapSelection",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) { place ->
            if (place != null) {
                MapPlaceCard(
                    place = place,
                    lang = lang,
                    favorite = place.id in favorites,
                    onOpen = { onPlaceClick(place) },
                    onToggleFavorite = { onToggleFavorite(place.id) },
                    onDismiss = { selected = null }
                )
            }
        }
    }
}

@Composable
private fun MapPlaceCard(
    place: Place,
    lang: Lang,
    favorite: Boolean,
    onOpen: () -> Unit,
    onToggleFavorite: () -> Unit,
    onDismiss: () -> Unit
) {
    val heartScale by animateFloatAsState(
        targetValue = if (favorite) 1.12f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "mapHeart"
    )
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(26.dp),
        shadowElevation = 10.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 64.dp)
    ) {
        Column(
            modifier = Modifier
                .pressScale(onClick = onOpen)
                .padding(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                PlaceImage(
                    place = place,
                    modifier = Modifier
                        .size(92.dp)
                        .clip(RoundedCornerShape(18.dp))
                )
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        text = place.name[lang],
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = place.tagline[lang],
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(7.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CategoryPill(place.category, lang)
                        DurationChip(place.durationMin)
                    }
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Outlined.Close, contentDescription = null)
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = if (favorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = null,
                        tint = if (favorite) Color(0xFFE05A6D) else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.scale(heartScale)
                    )
                }
                TextButton(onClick = onOpen) {
                    Text(stringResource(R.string.detail_open))
                }
            }
        }
    }
}

private fun tintedPin(context: android.content.Context, color: Int): Drawable? {
    val drawable = ContextCompat.getDrawable(context, org.osmdroid.library.R.drawable.marker_default)
        ?.mutate()
    drawable?.setTint(color)
    return drawable
}
