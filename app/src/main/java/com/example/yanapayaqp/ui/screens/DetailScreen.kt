package com.example.yanapayaqp.ui.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.yanapayaqp.R
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import com.example.yanapayaqp.ui.components.CategoryPill
import com.example.yanapayaqp.ui.components.HeartButton
import com.example.yanapayaqp.ui.components.PlaceImage

@Composable
fun DetailScreen(
    place: Place,
    lang: Lang,
    favorite: Boolean,
    inRoute: Boolean,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onToggleRoute: () -> Unit,
    onOpenMap: () -> Unit
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val scrollOffset = remember {
        derivedStateOf {
            if (listState.firstVisibleItemIndex > 0) 600
            else listState.firstVisibleItemScrollOffset
        }
    }
    val progress = (scrollOffset.value / 520f).coerceIn(0f, 1f)
    val barColor by animateColorAsState(
        targetValue = MaterialTheme.colorScheme.background.copy(alpha = progress),
        animationSpec = tween(120),
        label = "barColor"
    )
    val iconTint = lerp(Color.White, MaterialTheme.colorScheme.onBackground, progress)
    val headerShift = scrollOffset.value * 0.45f
    val ctaContainer by animateColorAsState(
        targetValue = if (inRoute) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.primary
        },
        animationSpec = tween(320),
        label = "ctaContainer"
    )
    val ctaContent by animateColorAsState(
        targetValue = if (inRoute) {
            MaterialTheme.colorScheme.onSecondaryContainer
        } else {
            MaterialTheme.colorScheme.onPrimary
        },
        animationSpec = tween(320),
        label = "ctaContent"
    )

    Box(Modifier.fillMaxSize().testTag("detail_screen")) {
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(bottom = 150.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item(key = "header") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(392.dp)
                ) {
                    PlaceImage(
                        place = place,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                translationY = headerShift
                                val s = 1f + (scrollOffset.value / 2200f).coerceIn(0f, 0.25f)
                                scaleX = s
                                scaleY = s
                            }
                    )
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    0f to Color.Black.copy(alpha = 0.35f),
                                    0.5f to Color.Transparent,
                                    1f to Color.Black.copy(alpha = 0.65f)
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp)
                    ) {
                        CategoryPill(place.category, lang, solid = true)
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = place.name[lang],
                            style = MaterialTheme.typography.displaySmall,
                            color = Color.White,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = place.tagline[lang],
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }
            }

            item(key = "info") {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 18.dp)
                ) {
                    InfoTile(
                        icon = Icons.Outlined.Schedule,
                        label = stringResource(R.string.detail_duration),
                        value = formatMinutes(place.durationMin),
                        modifier = Modifier.weight(1f)
                    )
                    InfoTile(
                        icon = Icons.Outlined.Payments,
                        label = stringResource(R.string.detail_price),
                        value = place.price[lang],
                        modifier = Modifier.weight(1f)
                    )
                    InfoTile(
                        icon = Icons.Outlined.WbSunny,
                        label = stringResource(R.string.detail_best_time),
                        value = place.bestTime[lang],
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item(key = "about") {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    ExpandableSection(
                        title = stringResource(R.string.detail_about),
                        body = place.description[lang],
                        icon = Icons.Outlined.Info,
                        initiallyExpanded = true
                    )
                    Spacer(Modifier.height(10.dp))
                    ExpandableSection(
                        title = stringResource(R.string.detail_history),
                        body = place.history[lang],
                        icon = Icons.Outlined.History
                    )
                    Spacer(Modifier.height(10.dp))
                    ExpandableSection(
                        title = stringResource(R.string.detail_tips),
                        body = place.tip[lang],
                        icon = Icons.Outlined.Lightbulb
                    )
                }
            }

            item(key = "location") {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Outlined.LocationOn,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(21.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.detail_map),
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "%.4f, %.4f".format(place.lat, place.lon),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        TextButton(onClick = onOpenMap) {
                            Text(stringResource(R.string.common_open_map))
                        }
                    }
                }
            }

            item(key = "directions") {
                TextButton(
                    onClick = { openDirections(context, place, lang) },
                    modifier = Modifier.padding(horizontal = 12.dp)
                ) {
                    Icon(Icons.Outlined.LocationOn, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(R.string.detail_get_directions))
                }
            }
        }

        Surface(
            color = barColor,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                ToolbarIcon(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.common_back),
                    tint = iconTint,
                    progress = progress,
                    onClick = onBack
                )
                Spacer(Modifier.width(6.dp))
                AnimatedVisibility(
                    visible = progress > 0.55f,
                    enter = fadeIn(tween(180)) + slideInVertically(tween(220)) { -it / 2 },
                    exit = fadeOut(tween(120))
                ) {
                    Text(
                        text = place.name[lang],
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(Modifier.weight(1f))
                HeartButton(
                    favorited = favorite,
                    onToggle = onToggleFavorite,
                    tint = iconTint
                )
            }
        }

        Surface(
            color = MaterialTheme.colorScheme.background.copy(alpha = 0.96f),
            shadowElevation = 16.dp,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
        ) {
            Column(
                Modifier
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Button(
                    onClick = onToggleRoute,
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ctaContainer,
                        contentColor = ctaContent
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                ) {
                    AnimatedContent(
                        targetState = inRoute,
                        transitionSpec = {
                            (fadeIn(tween(180)) + scaleIn(initialScale = 0.9f)) togetherWith
                                (fadeOut(tween(120)) + scaleOut(targetScale = 0.9f))
                        },
                        label = "routeButton"
                    ) { added ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (added) Icons.Filled.Check else Icons.Filled.Add,
                                contentDescription = null
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = stringResource(
                                    if (added) R.string.detail_added_route else R.string.detail_add_route
                                ),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ToolbarIcon(
    icon: ImageVector,
    contentDescription: String,
    tint: Color,
    progress: Float,
    onClick: () -> Unit
) {
    Surface(
        color = Color.Black.copy(alpha = 0.32f * (1f - progress)),
        shape = CircleShape
    ) {
        IconButton(onClick = onClick) {
            Icon(icon, contentDescription = contentDescription, tint = tint)
        }
    }
}

@Composable
private fun InfoTile(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ExpandableSection(
    title: String,
    body: String,
    icon: ImageVector,
    initiallyExpanded: Boolean = false
) {
    var expanded by rememberSaveable { mutableStateOf(initiallyExpanded) }
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(240),
        label = "chevron"
    )
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            Modifier
                .clickable { expanded = !expanded }
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.Filled.KeyboardArrowDown,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .size(20.dp)
                        .rotate(rotation)
                )
            }
            AnimatedVisibility(visible = expanded) {
                Column {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = body,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

private fun formatMinutes(minutes: Int): String =
    if (minutes >= 60) {
        val h = minutes / 60
        val m = minutes % 60
        if (m == 0) "$h h" else "$h h $m"
    } else "$minutes min"

private fun openDirections(context: android.content.Context, place: Place, lang: Lang) {
    val label = Uri.encode(place.name[lang])
    val geo = Uri.parse("geo:${place.lat},${place.lon}?q=${place.lat},${place.lon}($label)")
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, geo))
    } catch (e: ActivityNotFoundException) {
        val web = Uri.parse("https://www.google.com/maps/search/?api=1&query=${place.lat},${place.lon}")
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, web))
        } catch (_: ActivityNotFoundException) {
        }
    }
}
