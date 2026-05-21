package ch.teleboy.material3app.ui.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ch.teleboy.material3app.ui.components.ShowcaseLabel
import ch.teleboy.material3app.ui.components.ShowcaseRow
import ch.teleboy.material3app.ui.components.ShowcaseSection

@Composable
fun ButtonsScreen() {
    LazyColumn(modifier = Modifier.padding(vertical = 8.dp)) {

        // ─── Filled / Primary ─────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Filled Button") {
                ShowcaseLabel("Default")
                ShowcaseRow {
                    Button(onClick = {}) { Text("Small") }
                    Button(onClick = {}) { Text("Medium Label") }
                    Button(onClick = {}, enabled = false) { Text("Disabled") }
                }
                Spacer(Modifier.height(4.dp))
                ShowcaseLabel("With Icon")
                ShowcaseRow {
                    Button(onClick = {}) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Text("Add Item", modifier = Modifier.padding(start = 4.dp))
                    }
                    Button(onClick = {}) {
                        Text("Share", modifier = Modifier.padding(end = 4.dp))
                        Icon(Icons.Default.Share, contentDescription = null)
                    }
                }
            }
        }

        // ─── Filled Tonal ──────────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Filled Tonal Button") {
                ShowcaseRow {
                    FilledTonalButton(onClick = {}) { Text("Default") }
                    FilledTonalButton(onClick = {}) {
                        Icon(Icons.Default.Favorite, contentDescription = null)
                        Text("Like", modifier = Modifier.padding(start = 4.dp))
                    }
                    FilledTonalButton(onClick = {}, enabled = false) { Text("Disabled") }
                }
            }
        }

        // ─── Outlined ──────────────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Outlined Button") {
                ShowcaseRow {
                    OutlinedButton(onClick = {}) { Text("Default") }
                    OutlinedButton(onClick = {}) {
                        Icon(Icons.Default.Share, contentDescription = null)
                        Text("Share", modifier = Modifier.padding(start = 4.dp))
                    }
                    OutlinedButton(onClick = {}, enabled = false) { Text("Disabled") }
                }
            }
        }

        // ─── Text ──────────────────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Text Button") {
                ShowcaseRow {
                    androidx.compose.material3.TextButton(onClick = {}) { Text("Default") }
                    androidx.compose.material3.TextButton(onClick = {}) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Text("Add", modifier = Modifier.padding(start = 4.dp))
                    }
                    androidx.compose.material3.TextButton(onClick = {}, enabled = false) { Text("Disabled") }
                }
            }
        }

        // ─── Elevated ──────────────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Elevated Button") {
                ShowcaseRow {
                    ElevatedButton(onClick = {}) { Text("Default") }
                    ElevatedButton(onClick = {}) {
                        Icon(Icons.Default.Favorite, contentDescription = null)
                        Text("Save", modifier = Modifier.padding(start = 4.dp))
                    }
                    ElevatedButton(onClick = {}, enabled = false) { Text("Disabled") }
                }
            }
        }

        // ─── Icon Buttons ──────────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Icon Buttons") {
                ShowcaseLabel("FilledIconButton")
                ShowcaseRow {
                    FilledIconButton(onClick = {}) {
                        Icon(Icons.Default.Add, contentDescription = "Add")
                    }
                    FilledIconButton(onClick = {}) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favorite")
                    }
                    FilledIconButton(onClick = {}, enabled = false) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                }
                Spacer(Modifier.height(4.dp))
                ShowcaseLabel("FilledTonalIconButton")
                ShowcaseRow {
                    FilledTonalIconButton(onClick = {}) {
                        Icon(Icons.Default.Add, contentDescription = "Add")
                    }
                    FilledTonalIconButton(onClick = {}, enabled = false) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favorite")
                    }
                }
                Spacer(Modifier.height(4.dp))
                ShowcaseLabel("OutlinedIconButton")
                ShowcaseRow {
                    OutlinedIconButton(onClick = {}) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                    OutlinedIconButton(onClick = {}, enabled = false) {
                        Icon(Icons.Default.Add, contentDescription = "Add")
                    }
                }
                Spacer(Modifier.height(4.dp))
                ShowcaseLabel("IconButton (transparent)")
                ShowcaseRow {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favorite")
                    }
                    IconButton(onClick = {}, enabled = false) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                }
            }
        }
    }
}