package com.example.yanapayaqp.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.yanapayaqp.R
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import com.example.yanapayaqp.data.Places
import com.example.yanapayaqp.ui.components.EmptyState
import com.example.yanapayaqp.ui.components.PlaceRow
import com.example.yanapayaqp.ui.components.Stagger
import com.example.yanapayaqp.ui.components.placeCount

@Composable
fun FavoritesScreen(
    lang: Lang,
    favorites: Set<String>,
    onPlaceClick: (Place) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onExplore: () -> Unit
) {
    val places = Places.all.filter { it.id in favorites }

    Column(
        Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        Column(Modifier.padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(R.string.favorites_title),
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.weight(1f)
                )
                if (places.isNotEmpty()) {
                    Text(
                        text = placeCount(places.size),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(14.dp))
        }

        Box(Modifier.weight(1f)) {
            AnimatedContent(
                targetState = places.isEmpty(),
                transitionSpec = {
                    (fadeIn(tween(280)) + scaleIn(initialScale = 0.97f)) togetherWith
                        (fadeOut(tween(180)) + scaleOut(targetScale = 0.97f))
                },
                label = "favoritesBody",
                modifier = Modifier.fillMaxSize()
            ) { empty ->
                if (empty) {
                    EmptyState(
                        title = stringResource(R.string.favorites_empty_title),
                        text = stringResource(R.string.favorites_empty_text),
                        icon = Icons.Outlined.FavoriteBorder,
                        actionLabel = stringResource(R.string.favorites_explore_cta),
                        onAction = onExplore,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 28.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        itemsIndexed(places, key = { _, place -> place.id }) { index, place ->
                            Stagger(
                                index = index,
                                modifier = Modifier.animateItem(
                                    fadeInSpec = tween(260),
                                    placementSpec = tween(300)
                                )
                            ) {
                                PlaceRow(
                                    place = place,
                                    lang = lang,
                                    onClick = { onPlaceClick(place) },
                                    trailing = {
                                        IconButton(onClick = { onToggleFavorite(place.id) }) {
                                            Icon(
                                                imageVector = Icons.Filled.Favorite,
                                                contentDescription = stringResource(R.string.favorites_remove),
                                                tint = Color(0xFFE05A6D)
                                            )
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
