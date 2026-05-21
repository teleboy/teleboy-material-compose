package ch.teleboy.material3app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import ch.teleboy.material3app.ui.components.ShowcaseSection
import ch.teleboy.core.CornerMedium

@Composable
fun CardsScreen() {
    LazyColumn(modifier = Modifier.padding(vertical = 8.dp)) {

        // ─── Elevated Cards ───────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Elevated Card") {
                ElevatedCard(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Text Card", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "An elevated card with text content. Supports light shadow and subtle depth.",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                ElevatedCard(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                    ImagePlaceholder(label = "Image / Thumbnail")
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Image Card", style = MaterialTheme.typography.titleMedium)
                        Text("Content below a visual", style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Spacer(Modifier.height(8.dp))
                ElevatedCard(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Action Card (clickable)", style = MaterialTheme.typography.titleMedium)
                            Text("Tap to interact", style = MaterialTheme.typography.bodySmall)
                        }
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                    }
                }
            }
        }

        // ─── Filled Cards ─────────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Filled Card") {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    colors = CardDefaults.cardColors(),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "Filled Card",
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f),
                            )
                            IconButton(onClick = {}) {
                                Icon(Icons.Default.MoreVert, contentDescription = "More")
                            }
                        }
                        Text(
                            "Uses surface container color. Great for content grouping.",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        Spacer(Modifier.height(8.dp))
                        FilledTonalButton(onClick = {}) { Text("Action") }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                    ImagePlaceholder(label = "Thumbnail 16:9")
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("TV Show Title", style = MaterialTheme.typography.titleSmall)
                                Text("Season 2 • Episode 5", style = MaterialTheme.typography.bodySmall)
                            }
                            IconButton(onClick = {}) {
                                Icon(Icons.Default.Favorite, contentDescription = "Favorite")
                            }
                        }
                    }
                }
            }
        }

        // ─── Outlined Cards ───────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Outlined Card") {
                OutlinedCard(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Outlined Card", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Has a visible border instead of elevation. Ideal for forms and list items.",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedCard(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Clickable Outlined Card", style = MaterialTheme.typography.titleSmall)
                            Text("Tap to interact", style = MaterialTheme.typography.bodySmall)
                        }
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                    }
                }
            }
        }
    }
}

@Composable
private fun ImagePlaceholder(label: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center,
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}