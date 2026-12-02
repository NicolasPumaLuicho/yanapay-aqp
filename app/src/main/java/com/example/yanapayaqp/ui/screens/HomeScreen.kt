package com.example.yanapayaqp.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Route
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.yanapayaqp.R
import com.example.yanapayaqp.data.Category
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import com.example.yanapayaqp.data.Places
import com.example.yanapayaqp.ui.components.CategoryFilterChip
import com.example.yanapayaqp.ui.components.CategoryPill
import com.example.yanapayaqp.ui.components.DurationChip
import com.example.yanapayaqp.ui.components.PlaceGridCard
import com.example.yanapayaqp.ui.components.PlaceImage
import com.example.yanapayaqp.ui.components.SectionHeader
import com.example.yanapayaqp.ui.components.categoryColor
import com.example.yanapayaqp.ui.components.categoryIcon
import com.example.yanapayaqp.ui.components.formatDuration
import com.example.yanapayaqp.ui.components.placeCount
import com.example.yanapayaqp.ui.components.pressScale
import kotlinx.coroutines.delay
import java.util.Calendar
import kotlin.math.abs

@Composable
fun HomeScreen(
    lang: Lang,
    favorites: Set<String>,
    route: List<Place>,
    onPlaceClick: (Place) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onCategory: (Category) -> Unit,
    onSeeAll: () -> Unit,
    onRoute: () -> Unit,
    onSettings: () -> Unit
) {
    val greetingRes = when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
        in 5..11 -> R.string.home_greeting_morning
        in 12..18 -> R.string.home_greeting_afternoon
        else -> R.string.home_greeting_evening
    }
    val greeting = stringResource(greetingRes)
    val placeOfDay = remember { Places.placeOfDay() }
    val featured = remember {
        listOfNotNull(
            Places.find("plaza_armas"),
            Places.find("santa_catalina"),
            Places.find("colca"),
            Places.find("misti")
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 30.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item {
            Reveal(0) {
                Row(verticalAlignment = Alignment.Top) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = greeting,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.home_tagline),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onSettings) {
                        Icon(
                            Icons.Outlined.Settings,
                            contentDescription = stringResource(R.string.settings_title),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        item {
            Reveal(70) {
                HeroCarousel(
                    places = featured,
                    lang = lang,
                    onClick = onPlaceClick
                )
            }
        }

        item {
            Reveal(140) {
                PlaceOfDayCard(place = placeOfDay, lang = lang, onClick = { onPlaceClick(placeOfDay) })
            }
        }

        item {
            Reveal(200) {
                Column {
                    SectionHeader(title = stringResource(R.string.home_categories))
                    Spacer(Modifier.height(12.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(Category.entries) { category ->
                            CategoryFilterChip(
                                selected = false,
                                onClick = { onCategory(category) },
                                label = stringResource(category.labelRes),
                                icon = categoryIcon(category),
                                accent = categoryColor(category)
                            )
                        }
                    }
                }
            }
        }

        item {
            Reveal(260) {
                SectionHeader(
                    title = stringResource(R.string.home_featured),
                    actionLabel = stringResource(R.string.home_see_all),
                    onAction = onSeeAll
                )
            }
        }

        item {
            Reveal(300) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(featured, key = { it.id }) { place ->
                        PlaceGridCard(
                            place = place,
                            lang = lang,
                            favorite = place.id in favorites,
                            onClick = { onPlaceClick(place) },
                            onToggleFavorite = { onToggleFavorite(place.id) },
                            modifier = Modifier.width(216.dp)
                        )
                    }
                }
            }
        }

        item {
            Reveal(360) {
                RouteTeaser(route = route, lang = lang, onRoute = onRoute)
            }
        }
    }
}

@Composable
private fun Reveal(delayMillis: Int, content: @Composable () -> Unit) {
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { shown = true }
    AnimatedVisibility(
        visible = shown,
        enter = fadeIn(tween(450, delayMillis = delayMillis)) +
            slideInVertically(
                tween(540, delayMillis = delayMillis, easing = FastOutSlowInEasing)
            ) { it / 4 }
    ) {
        content()
    }
}

@Composable
private fun HeroCarousel(
    places: List<Place>,
    lang: Lang,
    onClick: (Place) -> Unit
) {
    if (places.isEmpty()) return
    val pagerState = rememberPagerState(pageCount = { places.size })

    LaunchedEffect(places.size) {
        while (true) {
            delay(5200)
            val next = (pagerState.currentPage + 1) % places.size
            pagerState.animateScrollToPage(next)
        }
    }

    Column {
        HorizontalPager(
            state = pagerState,
            pageSpacing = 12.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(288.dp)
        ) { page ->
            val place = places[page]
            val pageOffset = (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        val absOffset = abs(pageOffset).coerceIn(0f, 1f)
                        scaleX = 0.96f + (1f - absOffset) * 0.04f
                        scaleY = scaleX
                        alpha = 1f - absOffset * 0.22f
                    }
                    .clip(RoundedCornerShape(28.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .pressScale { onClick(place) }
            ) {
                PlaceImage(
                    place = place,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            translationX = -pageOffset * 46.dp.toPx()
                            scaleX = 1.12f
                            scaleY = 1.12f
                        }
                )
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0f to Color.Black.copy(alpha = 0.25f),
                                0.45f to Color.Transparent,
                                1f to Color.Black.copy(alpha = 0.72f)
                            )
                        )
                )
                CategoryPill(
                    category = place.category,
                    lang = lang,
                    solid = true,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(14.dp)
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(18.dp)
                ) {
                    Text(
                        text = place.name[lang],
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = place.tagline[lang],
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.88f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                DurationChip(
                    minutes = place.durationMin,
                    onImage = true,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(places.size) { index ->
                val selected = pagerState.currentPage == index
                val width by animateDpAsState(
                    targetValue = if (selected) 22.dp else 7.dp,
                    animationSpec = tween(260),
                    label = "dotWidth"
                )
                val color by animateColorAsState(
                    targetValue = if (selected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.outlineVariant
                    },
                    animationSpec = tween(260),
                    label = "dotColor"
                )
                Box(
                    modifier = Modifier
                        .padding(horizontal = 3.dp)
                        .width(width)
                        .height(7.dp)
                        .clip(CircleShape)
                        .background(color)
                )
            }
        }
    }
}

@Composable
private fun PlaceOfDayCard(place: Place, lang: Lang, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                    )
                )
            )
            .pressScale(onClick = onClick)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(14.dp)
        ) {
            PlaceImage(
                place = place,
                modifier = Modifier
                    .size(104.dp)
                    .clip(RoundedCornerShape(18.dp))
            )
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Outlined.WbSunny,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = stringResource(R.string.home_place_of_day),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Spacer(Modifier.height(5.dp))
                Text(
                    text = place.name[lang],
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = place.tagline[lang],
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.78f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
private fun RouteTeaser(route: List<Place>, lang: Lang, onRoute: () -> Unit) {
    val pulse = rememberInfiniteTransition(label = "routePulse")
    val iconScale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "routeIconPulse"
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        MaterialTheme.colorScheme.secondaryContainer,
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.95f)
                    )
                )
            )
            .pressScale(onClick = onRoute)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(18.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Outlined.Route,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.size(22.dp).scale(iconScale)
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.home_route_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    text = if (route.isEmpty()) {
                        stringResource(R.string.home_route_text)
                    } else {
                        stringResource(
                            R.string.route_total,
                            formatDuration(route.sumOf { it.durationMin })
                        ) + " · " + placeCount(route.size)
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                )
            }
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
            )
        }
    }
}
