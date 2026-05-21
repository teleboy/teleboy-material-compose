package ch.teleboy.material3app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ch.teleboy.core.ColorBlack
import ch.teleboy.core.ColorGray
import ch.teleboy.core.ColorGrayDark
import ch.teleboy.core.ColorGrayDarkModeTeaser
import ch.teleboy.core.ColorGrayDarker
import ch.teleboy.core.ColorGrayLight
import ch.teleboy.core.ColorGrayLighter
import ch.teleboy.core.ColorGrayMedium
import ch.teleboy.core.ColorGrayVeryLight
import ch.teleboy.core.ColorWhite
import ch.teleboy.core.CornerMedium
import ch.teleboy.core.TeleboyBlue
import ch.teleboy.core.TeleboyBlueDark
import ch.teleboy.core.TeleboyBlueLight
import ch.teleboy.core.TeleboyGreen
import ch.teleboy.core.TeleboyGreenDark
import ch.teleboy.core.TeleboyGreenLight
import ch.teleboy.core.TeleboyMagenta
import ch.teleboy.core.TeleboyOrange
import ch.teleboy.core.TeleboyRed
import ch.teleboy.core.TeleboyRedDark
import ch.teleboy.core.TeleboyRedLight
import ch.teleboy.core.TeleboyYellow
import ch.teleboy.material3app.ui.components.ShowcaseLabel
import ch.teleboy.material3app.ui.components.ShowcaseRow
import ch.teleboy.material3app.ui.components.ShowcaseSection
import ch.teleboy.material3app.ui.navigation.ShowcaseTab
import kotlinx.coroutines.launch

@Composable
fun MoreScreen() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(vertical = 8.dp)) {

            // ─── Selection Controls ───────────────────────────────────────────
            item {
                ShowcaseSection(title = "Checkbox") {
                    ShowcaseLabel("States")
                    ShowcaseRow {
                        var checked1 by remember { mutableStateOf(true) }
                        var checked2 by remember { mutableStateOf(false) }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = checked1, onCheckedChange = { checked1 = it })
                            Text("Checked", style = MaterialTheme.typography.bodyMedium)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = checked2, onCheckedChange = { checked2 = it })
                            Text("Unchecked", style = MaterialTheme.typography.bodyMedium)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = true, onCheckedChange = {}, enabled = false)
                            Text("Disabled On", style = MaterialTheme.typography.bodyMedium)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = false, onCheckedChange = {}, enabled = false)
                            Text("Disabled Off", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            item {
                ShowcaseSection(title = "Radio Button") {
                    var selected by remember { mutableIntStateOf(0) }
                    val options = listOf("SD Quality", "HD Quality", "4K Quality")
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        options.forEachIndexed { index, label ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                RadioButton(selected = selected == index, onClick = { selected = index })
                                Text(label, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(selected = true, onClick = {}, enabled = false)
                            Text("Disabled On", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            item {
                ShowcaseSection(title = "Switch") {
                    ShowcaseRow {
                        var on1 by remember { mutableStateOf(true) }
                        var on2 by remember { mutableStateOf(false) }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Switch(checked = on1, onCheckedChange = { on1 = it })
                            Spacer(Modifier.width(8.dp))
                            Text("Notifications", style = MaterialTheme.typography.bodyMedium)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Switch(checked = on2, onCheckedChange = { on2 = it })
                            Spacer(Modifier.width(8.dp))
                            Text("Dark Mode", style = MaterialTheme.typography.bodyMedium)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Switch(checked = true, onCheckedChange = {}, enabled = false)
                            Spacer(Modifier.width(8.dp))
                            Text("Disabled On", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            // ─── Badges ───────────────────────────────────────────────────────
            item {
                ShowcaseSection(title = "Badges") {
                    ShowcaseRow {
                        BadgedBox(badge = { Badge() }) {
                            Icon(Icons.Default.Notifications, contentDescription = null)
                        }
                        Spacer(Modifier.width(16.dp))
                        BadgedBox(badge = { Badge { Text("3") } }) {
                            Icon(Icons.Default.Notifications, contentDescription = null)
                        }
                        Spacer(Modifier.width(16.dp))
                        BadgedBox(badge = { Badge { Text("99+") } }) {
                            Icon(Icons.Default.Notifications, contentDescription = null)
                        }
                    }
                }
            }

            // ─── Navigation Bar ───────────────────────────────────────────────
            item {
                ShowcaseSection(title = "Navigation Bar (demo)") {
                    var selectedTab by remember { mutableIntStateOf(0) }
                    NavigationBar(modifier = Modifier.padding(horizontal = 16.dp)) {
                        ShowcaseTab.entries.forEach { tab ->
                            NavigationBarItem(
                                selected = selectedTab == tab.ordinal,
                                onClick = { selectedTab = tab.ordinal },
                                icon = { Icon(tab.icon, contentDescription = tab.label) },
                                label = { Text(tab.label) },
                            )
                        }
                    }
                }
            }

            // ─── Tabs ─────────────────────────────────────────────────────────
            item {
                ShowcaseSection(title = "Tabs") {
                    var selectedTab by remember { mutableIntStateOf(0) }
                    val tabs = listOf("All", "Live", "Series", "Movies")
                    TabRow(selectedTabIndex = selectedTab) {
                        tabs.forEachIndexed { index, label ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                text = { Text(label) },
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Selected: ${tabs[selectedTab]}",
                        modifier = Modifier.padding(horizontal = 16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }

            // ─── Navigation Rail ──────────────────────────────────────────────
            item {
                ShowcaseSection(title = "Navigation Rail (demo)") {
                    var selectedRail by remember { mutableIntStateOf(0) }
                    Row(modifier = Modifier.padding(horizontal = 16.dp).height(280.dp)) {
                        NavigationRail {
                            ShowcaseTab.entries.forEach { tab ->
                                NavigationRailItem(
                                    selected = selectedRail == tab.ordinal,
                                    onClick = { selectedRail = tab.ordinal },
                                    icon = { Icon(tab.icon, contentDescription = tab.label) },
                                    label = { Text(tab.label) },
                                )
                            }
                        }
                        Spacer(Modifier.width(16.dp))
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(280.dp)
                                .background(MaterialTheme.colorScheme.surfaceVariant, CornerMedium),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                "Selected: ${ShowcaseTab.entries[selectedRail].label}",
                                style = MaterialTheme.typography.bodyMedium,
                            )
                        }
                    }
                }
            }

            // ─── Feedback Components ──────────────────────────────────────────
            item {
                ShowcaseSection(title = "Snackbar") {
                    ShowcaseRow {
                        Button(onClick = {
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    "Channel added to favourites",
                                    actionLabel = "Undo",
                                    duration = SnackbarDuration.Short,
                                )
                            }
                        }) { Text("Show Snackbar") }
                    }
                }
            }

            item {
                var showDialog by remember { mutableStateOf(false) }
                ShowcaseSection(title = "Dialog") {
                    ShowcaseRow {
                        Button(onClick = { showDialog = true }) { Text("Show Dialog") }
                    }
                }
                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = { Text("Delete Recording?") },
                        text = { Text("This will permanently delete the recording and free up storage space.") },
                        confirmButton = {
                            Button(onClick = { showDialog = false }) { Text("Delete") }
                        },
                        dismissButton = {
                            TextButton(onClick = { showDialog = false }) { Text("Cancel") }
                        },
                    )
                }
            }

            item {
                ShowcaseSection(title = "Progress Indicators") {
                    ShowcaseLabel("Circular")
                    ShowcaseRow {
                        CircularProgressIndicator()
                        CircularProgressIndicator(progress = { 0.35f })
                        CircularProgressIndicator(progress = { 0.75f })
                    }
                    Spacer(Modifier.height(8.dp))
                    ShowcaseLabel("Linear")
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp))
                    Spacer(Modifier.height(4.dp))
                    LinearProgressIndicator(progress = { 0.6f }, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp))
                }
            }

            // ─── Typography Showcase ──────────────────────────────────────────
            item {
                ShowcaseSection(title = "Typography") {
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        listOf(
                            "Display Large" to MaterialTheme.typography.displayLarge,
                            "Display Medium" to MaterialTheme.typography.displayMedium,
                            "Display Small" to MaterialTheme.typography.displaySmall,
                            "Headline Large" to MaterialTheme.typography.headlineLarge,
                            "Headline Medium" to MaterialTheme.typography.headlineMedium,
                            "Headline Small" to MaterialTheme.typography.headlineSmall,
                            "Title Large" to MaterialTheme.typography.titleLarge,
                            "Title Medium" to MaterialTheme.typography.titleMedium,
                            "Title Small" to MaterialTheme.typography.titleSmall,
                            "Body Large" to MaterialTheme.typography.bodyLarge,
                            "Body Medium" to MaterialTheme.typography.bodyMedium,
                            "Body Small" to MaterialTheme.typography.bodySmall,
                            "Label Large" to MaterialTheme.typography.labelLarge,
                            "Label Medium" to MaterialTheme.typography.labelMedium,
                            "Label Small" to MaterialTheme.typography.labelSmall,
                        ).forEach { (name, style) ->
                            Text(name, style = style)
                            Spacer(Modifier.height(4.dp))
                        }
                    }
                }
            }

            // ─── Color Palette ────────────────────────────────────────────────
            item {
                ShowcaseSection(title = "Color Palette") {
                    val swatches = listOf(
                        "blue-light" to TeleboyBlueLight,
                        "blue" to TeleboyBlue,
                        "blue-dark" to TeleboyBlueDark,
                        "green-light" to TeleboyGreenLight,
                        "green" to TeleboyGreen,
                        "green-dark" to TeleboyGreenDark,
                        "yellow" to TeleboyYellow,
                        "orange" to TeleboyOrange,
                        "red-light" to TeleboyRedLight,
                        "red" to TeleboyRed,
                        "magenta" to TeleboyMagenta,
                        "red-dark" to TeleboyRedDark,
                        "gray-very-light" to ColorGrayVeryLight,
                        "gray-lighter" to ColorGrayLighter,
                        "gray-light" to ColorGrayLight,
                        "gray" to ColorGray,
                        "gray-medium" to ColorGrayMedium,
                        "gray-dark" to ColorGrayDark,
                        "gray-darkmode" to ColorGrayDarkModeTeaser,
                        "gray-darker" to ColorGrayDarker,
                        "black" to ColorBlack,
                        "white" to ColorWhite,
                    )
                    LazyRow(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(swatches) { (name, color) ->
                            ColorSwatch(name = name, color = color)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ColorSwatch(name: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CornerMedium)
                .background(color)
                .border(1.dp, MaterialTheme.colorScheme.outline, CornerMedium),
        )
        Spacer(Modifier.height(4.dp))
        Text(
            name,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 2,
        )
    }
}