package ch.teleboy.material3app.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ch.teleboy.material3app.ui.components.ShowcaseRow
import ch.teleboy.material3app.ui.components.ShowcaseSection

@Composable
fun ChipsScreen() {
    LazyColumn(modifier = Modifier.padding(vertical = 8.dp)) {

        // ─── Assist Chips ─────────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Assist Chip") {
                ShowcaseRow {
                    AssistChip(
                        onClick = {},
                        label = { Text("Search nearby") },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = null,
                                modifier = Modifier.padding(2.dp),
                            )
                        },
                    )
                    AssistChip(
                        onClick = {},
                        label = { Text("Directions") },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Place,
                                contentDescription = null,
                                modifier = Modifier.padding(2.dp),
                            )
                        },
                    )
                    AssistChip(
                        onClick = {},
                        label = { Text("More info") },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Info,
                                contentDescription = null,
                                modifier = Modifier.padding(2.dp),
                            )
                        },
                        enabled = false,
                    )
                }
                ShowcaseRow {
                    AssistChip(onClick = {}, label = { Text("No Icon") })
                    AssistChip(onClick = {}, label = { Text("Elevated") }, elevation = AssistChipDefaults.elevatedAssistChipElevation())
                }
            }
        }

        // ─── Filter Chips ─────────────────────────────────────────────────────
        item {
            var hd by remember { mutableStateOf(true) }
            var live by remember { mutableStateOf(false) }
            var sports by remember { mutableStateOf(true) }
            var news by remember { mutableStateOf(false) }
            var drama by remember { mutableStateOf(false) }

            ShowcaseSection(title = "Filter Chip") {
                ShowcaseRow {
                    FilterChip(
                        selected = hd,
                        onClick = { hd = !hd },
                        label = { Text("HD") },
                        leadingIcon = if (hd) {
                            { Icon(Icons.Default.Done, contentDescription = null, modifier = Modifier.padding(2.dp)) }
                        } else null,
                    )
                    FilterChip(
                        selected = live,
                        onClick = { live = !live },
                        label = { Text("Live") },
                        leadingIcon = if (live) {
                            { Icon(Icons.Default.Done, contentDescription = null, modifier = Modifier.padding(2.dp)) }
                        } else null,
                    )
                    FilterChip(
                        selected = sports,
                        onClick = { sports = !sports },
                        label = { Text("Sports") },
                    )
                    FilterChip(
                        selected = news,
                        onClick = { news = !news },
                        label = { Text("News") },
                    )
                    FilterChip(
                        selected = drama,
                        onClick = { drama = !drama },
                        label = { Text("Drama") },
                    )
                    FilterChip(
                        selected = false,
                        onClick = {},
                        label = { Text("Disabled") },
                        enabled = false,
                    )
                }
            }
        }

        // ─── Suggestion Chips ─────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Suggestion Chip") {
                ShowcaseRow {
                    SuggestionChip(onClick = {}, label = { Text("Teleboy Plus") })
                    SuggestionChip(onClick = {}, label = { Text("Live TV") })
                    SuggestionChip(onClick = {}, label = { Text("Series") })
                    SuggestionChip(onClick = {}, label = { Text("Movies") })
                    SuggestionChip(
                        onClick = {},
                        label = { Text("Elevated") },
                        elevation = SuggestionChipDefaults.elevatedSuggestionChipElevation(),
                    )
                    SuggestionChip(onClick = {}, label = { Text("Disabled") }, enabled = false)
                }
            }
        }

        // ─── Input Chips ──────────────────────────────────────────────────────
        item {
            var showSport by remember { mutableStateOf(true) }
            var showNews by remember { mutableStateOf(true) }
            var showMovies by remember { mutableStateOf(true) }

            ShowcaseSection(title = "Input Chip") {
                ShowcaseRow {
                    if (showSport) {
                        InputChip(
                            selected = true,
                            onClick = { showSport = false },
                            label = { Text("Sport") },
                            leadingIcon = {
                                Icon(Icons.Default.Star, contentDescription = null, modifier = Modifier.padding(2.dp))
                            },
                            trailingIcon = {
                                Icon(Icons.Default.Clear, contentDescription = "Remove")
                            },
                        )
                    }
                    if (showNews) {
                        InputChip(
                            selected = true,
                            onClick = { showNews = false },
                            label = { Text("News") },
                            trailingIcon = {
                                Icon(Icons.Default.Clear, contentDescription = "Remove")
                            },
                        )
                    }
                    if (showMovies) {
                        InputChip(
                            selected = false,
                            onClick = { showMovies = false },
                            label = { Text("Movies") },
                            trailingIcon = {
                                Icon(Icons.Default.Clear, contentDescription = "Remove")
                            },
                        )
                    }
                    InputChip(
                        selected = false,
                        onClick = {},
                        label = { Text("Disabled") },
                        enabled = false,
                    )
                }
            }
        }
    }
}