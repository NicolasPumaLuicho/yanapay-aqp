package com.example.yanapayaqp.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Route
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.yanapayaqp.AiStatus
import com.example.yanapayaqp.R
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import com.example.yanapayaqp.data.repo.AiErrorKind
import com.example.yanapayaqp.ui.components.CategoryPill
import com.example.yanapayaqp.ui.components.EmptyState
import com.example.yanapayaqp.ui.components.PlaceImage
import com.example.yanapayaqp.ui.components.Stagger
import com.example.yanapayaqp.ui.components.formatDuration
import com.example.yanapayaqp.ui.components.placeCount

@Composable
private fun aiErrorText(kind: AiErrorKind): String = stringResource(
    when (kind) {
        AiErrorKind.KEY -> R.string.assistant_error_key
        AiErrorKind.NETWORK -> R.string.assistant_error_network
        AiErrorKind.SERVER -> R.string.assistant_error_server
        AiErrorKind.EMPTY -> R.string.assistant_error_empty
    }
)

@Composable
fun RouteScreen(
    lang: Lang,
    route: List<Place>,
    aiStatus: AiStatus,
    routeSummary: String?,
    onRequestSummary: () -> Unit,
    onDismissSummary: () -> Unit,
    onPlaceClick: (Place) -> Unit,
    onMove: (Int, Int) -> Unit,
    onRemove: (String) -> Unit,
    onClear: () -> Unit,
    onExplore: () -> Unit,
    onBack: () -> Unit
) {
    var confirmClear by remember { mutableStateOf(false) }
    var showAiSummary by remember { mutableStateOf(false) }
    val totalMinutes = route.sumOf { it.durationMin }
    val animatedMinutes by animateIntAsState(
        targetValue = totalMinutes,
        animationSpec = tween(700),
        label = "routeMinutes"
    )

    if (showAiSummary) {
        AlertDialog(
            onDismissRequest = {
                showAiSummary = false
                onDismissSummary()
            },
            title = { Text(stringResource(R.string.route_summary_title)) },
            text = {
                when {
                    aiStatus.loading -> Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 8.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.width(12.dp))
                        Text(stringResource(R.string.route_summary_loading))
                    }
                    aiStatus.error != null -> Text(aiErrorText(aiStatus.error))
                    routeSummary != null -> Text(routeSummary)
                    else -> Text(stringResource(R.string.route_summary_loading))
                }
            },
            confirmButton = {
                if (aiStatus.error != null) {
                    TextButton(onClick = onRequestSummary) {
                        Text(stringResource(R.string.assistant_retry))
                    }
                } else {
                    TextButton(onClick = {
                        showAiSummary = false
                        onDismissSummary()
                    }) { Text(stringResource(R.string.common_close)) }
                }
            }
        )
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text(stringResource(R.string.route_clear)) },
            text = { Text(stringResource(R.string.route_clear_text)) },
            confirmButton = {
                TextButton(onClick = {
                    confirmClear = false
                    onClear()
                }) { Text(stringResource(R.string.route_clear)) }
            },
            dismissButton = {
                TextButton(onClick = { confirmClear = false }) {
                    Text(stringResource(R.string.common_back))
                }
            }
        )
    }

    Column(
        Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.common_back))
            }
            Text(
                text = stringResource(R.string.route_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f)
            )
            if (route.isNotEmpty()) {
                IconButton(onClick = { confirmClear = true }) {
                    Icon(
                        Icons.Outlined.DeleteOutline,
                        contentDescription = stringResource(R.string.route_clear),
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        Box(Modifier.weight(1f)) {
            AnimatedContent(
                targetState = route.isEmpty(),
                transitionSpec = {
                    (fadeIn(tween(280)) + scaleIn(initialScale = 0.97f)) togetherWith
                        (fadeOut(tween(180)) + scaleOut(targetScale = 0.97f))
                },
                label = "routeBody",
                modifier = Modifier.fillMaxSize()
            ) { empty ->
                if (empty) {
                    EmptyState(
                        title = stringResource(R.string.route_empty_title),
                        text = stringResource(R.string.route_empty_text),
                        icon = Icons.Outlined.Route,
                        actionLabel = stringResource(R.string.route_add_hint),
                        onAction = onExplore,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Column(Modifier.fillMaxSize()) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Outlined.Route,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(21.dp)
                                    )
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        text = placeCount(route.size),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Text(
                                        text = stringResource(R.string.route_total, formatDuration(animatedMinutes)),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        onRequestSummary()
                                        showAiSummary = true
                                    },
                                    modifier = Modifier.testTag("route_ai")
                                ) {
                                    Icon(
                                        Icons.Filled.AutoAwesome,
                                        contentDescription = stringResource(R.string.route_summary_button),
                                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        }

                        LazyColumn(
                            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 28.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            itemsIndexed(route, key = { _, place -> place.id }) { index, place ->
                                Stagger(
                                    index = index,
                                    modifier = Modifier.animateItem(
                                        fadeInSpec = tween(240),
                                        placementSpec = tween(320)
                                    )
                                ) {
                                    RouteRow(
                                        place = place,
                                        lang = lang,
                                        index = index,
                                        canUp = index > 0,
                                        canDown = index < route.lastIndex,
                                        onUp = { onMove(index, index - 1) },
                                        onDown = { onMove(index, index + 1) },
                                        onRemove = { onRemove(place.id) },
                                        onClick = { onPlaceClick(place) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RouteRow(
    place: Place,
    lang: Lang,
    index: Int,
    canUp: Boolean,
    canDown: Boolean,
    onUp: () -> Unit,
    onDown: () -> Unit,
    onRemove: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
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
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${index + 1}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            Spacer(Modifier.width(8.dp))
            PlaceImage(
                place = place,
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(14.dp))
            )
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text = place.name[lang],
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                CategoryPill(place.category, lang)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(onClick = onUp, enabled = canUp, modifier = Modifier.size(30.dp)) {
                    Icon(
                        Icons.Filled.KeyboardArrowUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
                IconButton(onClick = onDown, enabled = canDown, modifier = Modifier.size(30.dp)) {
                    Icon(
                        Icons.Filled.KeyboardArrowDown,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
                IconButton(onClick = onRemove, modifier = Modifier.size(30.dp)) {
                    Icon(
                        Icons.Outlined.Close,
                        contentDescription = stringResource(R.string.favorites_remove),
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
