package com.example.yanapayaqp.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.ExploreOff
import androidx.compose.material.icons.outlined.Hiking
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.Museum
import androidx.compose.material.icons.outlined.Park
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.yanapayaqp.R
import com.example.yanapayaqp.data.Category
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlinx.coroutines.delay

fun categoryIcon(category: Category): ImageVector = when (category) {
    Category.HISTORIA -> Icons.Outlined.AccountBalance
    Category.MUSEOS -> Icons.Outlined.Museum
    Category.MIRADORES -> Icons.Outlined.Landscape
    Category.NATURALEZA -> Icons.Outlined.Park
    Category.AVENTURA -> Icons.Outlined.Hiking
    Category.GASTRONOMIA -> Icons.Outlined.Restaurant
}

fun categoryColor(category: Category): Color = when (category) {
    Category.HISTORIA -> Color(0xFF1D5FA8)
    Category.MUSEOS -> Color(0xFFC4622D)
    Category.MIRADORES -> Color(0xFFB8862B)
    Category.NATURALEZA -> Color(0xFF3E7D4F)
    Category.AVENTURA -> Color(0xFF6C5B8C)
    Category.GASTRONOMIA -> Color(0xFFB03A2E)
}

@Composable
fun formatDuration(minutes: Int): String = when {
    minutes < 60 -> stringResource(R.string.common_minutes, minutes)
    minutes % 60 == 0 -> stringResource(R.string.common_hours, minutes / 60)
    else -> stringResource(R.string.common_hours_minutes, minutes / 60, minutes % 60)
}

@Composable
fun placeCount(count: Int): String =
    stringResource(if (count == 1) R.string.places_one else R.string.places_many, count)

fun assetModel(photo: String): String = "file:///android_asset/$photo"

@Composable
fun PlaceImage(
    place: Place,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    val request = remember(place.photo) {
        ImageRequest.Builder(context)
            .data(assetModel(place.photo))
            .crossfade(280)
            .build()
    }
    AsyncImage(
        model = request,
        contentDescription = place.name.es,
        contentScale = contentScale,
        modifier = modifier
    )
}

@Composable
fun Modifier.pressScale(onClick: () -> Unit): Modifier {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.965f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "pressScale"
    )
    return graphicsLayer {
        scaleX = scale
        scaleY = scale
    }.clickable(
        interactionSource = interaction,
        indication = LocalIndication.current,
        onClick = onClick
    )
}

@Composable
fun Stagger(
    index: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay((index.coerceAtMost(10) * 45).toLong())
        shown = true
    }
    val alpha by animateFloatAsState(
        targetValue = if (shown) 1f else 0f,
        animationSpec = tween(360),
        label = "staggerAlpha"
    )
    val lift by animateFloatAsState(
        targetValue = if (shown) 0f else 32f,
        animationSpec = tween(440, easing = FastOutSlowInEasing),
        label = "staggerLift"
    )
    Box(
        modifier = modifier.graphicsLayer {
            this.alpha = alpha
            translationY = lift
        }
    ) {
        content()
    }
}

@Composable
fun CategoryPill(
    category: Category,
    lang: Lang,
    modifier: Modifier = Modifier,
    solid: Boolean = false
) {
    val color = categoryColor(category)
    val container = if (solid) color else color.copy(alpha = 0.12f)
    val content = if (solid) Color.White else color
    Surface(
        color = container,
        shape = CircleShape,
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        ) {
            Icon(
                imageVector = categoryIcon(category),
                contentDescription = null,
                tint = content,
                modifier = Modifier.size(14.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = androidx.compose.ui.res.stringResource(category.labelRes),
                style = MaterialTheme.typography.labelMedium,
                color = content,
                maxLines = 1
            )
        }
    }
}

@Composable
fun HeartButton(
    favorited: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color? = null
) {
    val scale by animateFloatAsState(
        targetValue = if (favorited) 1.12f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "heartScale"
    )
    val burst = remember { Animatable(1f) }
    var wasFavorited by remember { mutableStateOf(favorited) }
    LaunchedEffect(favorited) {
        if (favorited && !wasFavorited) {
            burst.snapTo(0f)
            burst.animateTo(1f, tween(durationMillis = 520, easing = FastOutSlowInEasing))
        }
        wasFavorited = favorited
    }
    IconButton(
        onClick = onToggle,
        modifier = modifier.size(40.dp),
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = Color.Black.copy(alpha = 0.35f),
            contentColor = tint ?: Color.White
        )
    ) {
        Box(contentAlignment = Alignment.Center) {
            Canvas(Modifier.size(40.dp)) {
                val progress = burst.value
                if (progress < 1f) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val distance = 7.dp.toPx() + 13.dp.toPx() * progress
                    val dotAlpha = (1f - progress).coerceIn(0f, 1f)
                    repeat(8) { i ->
                        val angle = (i * 45.0 + 22.5) * PI / 180.0
                        drawCircle(
                            color = if (i % 2 == 0) Color(0xFFE05A6D) else Color(0xFFF2C14E),
                            radius = 2.2.dp.toPx() * (1f - progress * 0.55f),
                            center = Offset(
                                center.x + (cos(angle) * distance).toFloat(),
                                center.y + (sin(angle) * distance).toFloat()
                            ),
                            alpha = dotAlpha
                        )
                    }
                }
            }
            AnimatedContent(
                targetState = favorited,
                transitionSpec = {
                    (scaleIn(initialScale = 0.6f) + fadeIn()) togetherWith (scaleOut(targetScale = 0.7f) + fadeOut())
                },
                label = "heartIcon"
            ) { fav ->
                Icon(
                    imageVector = if (fav) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = null,
                    tint = if (fav) Color(0xFFE05A6D) else (tint ?: Color.White),
                    modifier = Modifier.scale(scale)
                )
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f)
        )
        if (actionLabel != null && onAction != null) {
            TextButton(onClick = onAction) {
                Text(actionLabel, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
fun DurationChip(
    minutes: Int,
    modifier: Modifier = Modifier,
    onImage: Boolean = false
) {
    val container = if (onImage) Color.Black.copy(alpha = 0.45f) else MaterialTheme.colorScheme.surfaceVariant
    val content = if (onImage) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
    Surface(color = container, shape = CircleShape, modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Schedule,
                contentDescription = null,
                tint = content,
                modifier = Modifier.size(13.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = if (minutes >= 60) "${minutes / 60} h ${minutes % 60}".trim().removeSuffix(" 0") else "$minutes min",
                style = MaterialTheme.typography.labelMedium,
                color = content
            )
        }
    }
}

@Composable
fun PlaceGridCard(
    place: Place,
    lang: Lang,
    favorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth().testTag("place_${place.id}")) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.92f)
                .clip(RoundedCornerShape(22.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .clickable(onClick = onClick)
        ) {
            PlaceImage(place, Modifier.fillMaxSize())
            Box(
                Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.55f to Color.Transparent,
                            1f to Color.Black.copy(alpha = 0.5f)
                        )
                    )
            )
            HeartButton(
                favorited = favorite,
                onToggle = onToggleFavorite,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
            )
            DurationChip(
                minutes = place.durationMin,
                onImage = true,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp)
            )
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = place.name[lang],
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = place.tagline[lang],
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(8.dp))
        CategoryPill(place.category, lang)
    }
}

@Composable
fun PlaceRow(
    place: Place,
    lang: Lang,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailing: @Composable (() -> Unit)? = null,
    subtitle: String? = null
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clickable(onClick = onClick)
                .padding(10.dp)
        ) {
            PlaceImage(
                place = place,
                modifier = Modifier
                    .size(84.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text = place.name[lang],
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = subtitle ?: place.tagline[lang],
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(6.dp))
                CategoryPill(place.category, lang)
            }
            if (trailing != null) {
                Spacer(Modifier.width(6.dp))
                trailing()
            }
        }
    }
}

@Composable
fun EmptyState(
    title: String,
    text: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    icon: ImageVector = Icons.Outlined.ExploreOff
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(84.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(38.dp)
            )
        }
        Spacer(Modifier.height(18.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        if (actionLabel != null && onAction != null) {
            Spacer(Modifier.height(10.dp))
            TextButton(onClick = onAction) {
                Text(actionLabel)
            }
        }
    }
}

@Composable
fun CategoryFilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    accent: Color = MaterialTheme.colorScheme.primary
) {
    val container by animateColorAsState(
        targetValue = if (selected) accent else MaterialTheme.colorScheme.surfaceVariant,
        animationSpec = tween(220),
        label = "chipContainer"
    )
    val content by animateColorAsState(
        targetValue = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = tween(220),
        label = "chipContent"
    )
    Surface(
        color = container,
        shape = CircleShape,
        modifier = modifier.pressScale(onClick = onClick)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = null, tint = content, modifier = Modifier.size(15.dp))
                Spacer(Modifier.width(6.dp))
            }
            Text(label, style = MaterialTheme.typography.labelLarge, color = content)
        }
    }
}
