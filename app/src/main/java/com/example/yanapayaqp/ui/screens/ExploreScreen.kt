package com.example.yanapayaqp.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.yanapayaqp.R
import com.example.yanapayaqp.data.Category
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import com.example.yanapayaqp.data.Places
import com.example.yanapayaqp.ui.components.CategoryFilterChip
import com.example.yanapayaqp.ui.components.EmptyState
import com.example.yanapayaqp.ui.components.PlaceGridCard
import com.example.yanapayaqp.ui.components.Stagger
import com.example.yanapayaqp.ui.components.categoryColor
import com.example.yanapayaqp.ui.components.categoryIcon
import com.example.yanapayaqp.ui.components.placeCount

@Composable
fun ExploreScreen(
    lang: Lang,
    favorites: Set<String>,
    initialCategory: Category?,
    onPlaceClick: (Place) -> Unit,
    onToggleFavorite: (String) -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var selected by rememberSaveable { mutableStateOf(initialCategory?.name) }
    val category = selected?.let { runCatching { Category.valueOf(it) }.getOrNull() }
    val focus = LocalFocusManager.current

    val results: List<Place> = remember(query, category, lang) {
        if (query.isBlank()) Places.ofCategory(category) else Places.search(query, lang)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        Column(Modifier.padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.explore_title),
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(14.dp))
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text(stringResource(R.string.explore_search_hint)) },
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                trailingIcon = {
                    AnimatedVisibility(
                        visible = query.isNotEmpty(),
                        enter = scaleIn() + fadeIn(),
                        exit = scaleOut() + fadeOut()
                    ) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Outlined.Close, contentDescription = null)
                        }
                    }
                },
                singleLine = true,
                shape = CircleShape,
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                    focusedBorderColor = MaterialTheme.colorScheme.primary
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { focus.clearFocus() }),
                modifier = Modifier.fillMaxWidth().testTag("search_field")
            )
            Spacer(Modifier.height(14.dp))
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(9.dp),
            contentPadding = PaddingValues(horizontal = 20.dp)
        ) {
            item {
                CategoryFilterChip(
                    selected = category == null,
                    onClick = { selected = null },
                    label = stringResource(R.string.cat_all),
                    icon = Icons.Outlined.Search
                )
            }
            Category.entries.forEach { item ->
                item {
                    CategoryFilterChip(
                        selected = category == item,
                        onClick = { selected = item.name },
                        label = stringResource(item.labelRes),
                        icon = categoryIcon(item),
                        accent = categoryColor(item)
                    )
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        AnimatedContent(
            targetState = results.size,
            transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(150)) },
            label = "resultCount",
            modifier = Modifier.padding(horizontal = 20.dp)
        ) { count ->
            Text(
                text = placeCount(count),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(Modifier.height(10.dp))

        Box(Modifier.weight(1f)) {
            AnimatedContent(
                targetState = results.isEmpty(),
                transitionSpec = { fadeIn(tween(260)) togetherWith fadeOut(tween(160)) },
                label = "exploreBody"
            ) { empty ->
                if (empty) {
                    EmptyState(
                        title = stringResource(R.string.explore_empty_title),
                        text = stringResource(R.string.explore_empty_text),
                        icon = Icons.Outlined.SearchOff,
                        actionLabel = if (query.isNotBlank() || category != null) {
                            stringResource(R.string.cat_all)
                        } else null,
                        onAction = {
                            query = ""
                            selected = null
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    LazyVerticalStaggeredGrid(
                        columns = StaggeredGridCells.Fixed(2),
                        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 28.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalItemSpacing = 18.dp,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        itemsIndexed(results, key = { _, place -> place.id }) { index, place ->
                            Stagger(
                                index = index,
                                modifier = Modifier.animateItem(
                                    fadeInSpec = tween(250),
                                    placementSpec = tween(300)
                                )
                            ) {
                                PlaceGridCard(
                                    place = place,
                                    lang = lang,
                                    favorite = place.id in favorites,
                                    onClick = { onPlaceClick(place) },
                                    onToggleFavorite = { onToggleFavorite(place.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
