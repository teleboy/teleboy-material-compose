package ch.teleboy.material3app.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.tv.material3.Button
import androidx.tv.material3.Card
import androidx.tv.material3.Checkbox
import androidx.tv.material3.ClassicCard
import androidx.tv.material3.ClickableSurfaceDefaults
import androidx.tv.material3.CompactCard
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Icon
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.OutlinedButton
import androidx.tv.material3.RadioButton
import androidx.tv.material3.Surface
import androidx.tv.material3.Switch
import androidx.tv.material3.Text
import ch.teleboy.core.CornerLarge
import ch.teleboy.core.CornerMedium
import ch.teleboy.core.TvFocusGlow
import ch.teleboy.core.TvFocusRing
import ch.teleboy.material3app.ui.theme.LocalTvColors

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun TvShowcaseScreen() {
    val sections = listOf("Buttons", "Cards", "Selection", "Typography")
    var selectedSection by remember { mutableIntStateOf(0) }

    Row(modifier = Modifier.fillMaxSize()) {
        // ── Sidebar navigation ───────────────────────────────────────────────
        Column(
            modifier = Modifier
                .width(200.dp)
                .fillMaxHeight()
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(vertical = 24.dp, horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                "Teleboy TV",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            )
            sections.forEachIndexed { index, label ->
                TvNavItem(
                    label = label,
                    selected = selectedSection == index,
                    onClick = { selectedSection = index },
                )
            }
        }

        // ── Content area ─────────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp),
        ) {
            when (selectedSection) {
                0 -> TvButtonsSection()
                1 -> TvCardsSection()
                2 -> TvSelectionSection()
                3 -> TvTypographySection()
            }
        }
    }
}

// ─── Sidebar Nav Item ──────────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvNavItem(label: String, selected: Boolean, onClick: () -> Unit) {
    var focused by remember { mutableStateOf(false) }
    val tvColors = LocalTvColors.current
    val scale by animateFloatAsState(targetValue = if (focused) 1.05f else 1f, animationSpec = tween(150), label = "navScale")

    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .onFocusChanged { focused = it.isFocused }
            .then(
                if (focused) Modifier.border(2.dp, tvColors.focusRing, CornerMedium)
                else Modifier
            ),
        shape = ClickableSurfaceDefaults.shape(shape = CornerMedium),
        colors = if (selected) {
            ClickableSurfaceDefaults.colors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                focusedContainerColor = MaterialTheme.colorScheme.primary,
                focusedContentColor = MaterialTheme.colorScheme.onPrimary,
            )
        } else {
            ClickableSurfaceDefaults.colors()
        },
    ) {
        Text(
            label,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        )
    }
}

// ─── TV Section Header ─────────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvSectionHeader(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.primary,
    )
    Spacer(Modifier.height(8.dp))
}

// ─── TV Buttons Section ────────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvButtonsSection() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        TvSectionHeader("Buttons")

        TvSubSection("Filled Button — focus to see glow") {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                TvFocusButton(label = "Primary", icon = Icons.Default.PlayArrow)
                TvFocusButton(label = "Add", icon = Icons.Default.Add)
                TvFocusButton(label = "Favourite", icon = Icons.Default.Favorite)
                TvFocusButton(label = "Disabled", enabled = false)
            }
        }

        TvSubSection("Outlined Button") {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedButton(onClick = {}) { Text("Default") }
                OutlinedButton(onClick = {}) {
                    Icon(Icons.Default.Share, contentDescription = null)
                    Text("Share", modifier = Modifier.padding(start = 8.dp))
                }
                OutlinedButton(onClick = {}, enabled = false) { Text("Disabled") }
            }
        }

        TvSubSection("Icon Button") {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                listOf(Icons.Default.PlayArrow, Icons.Default.Favorite, Icons.Default.Add, Icons.Default.Star, Icons.Default.Share).forEach { icon ->
                    TvFocusIconButton(icon = icon)
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvFocusButton(
    label: String,
    icon: ImageVector? = null,
    enabled: Boolean = true,
) {
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (focused) 1.08f else 1f, animationSpec = tween(150), label = "btnScale")
    val tvColors = LocalTvColors.current

    Box(modifier = Modifier.scale(scale)) {
        if (focused) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(tvColors.focusGlow, CornerMedium),
            )
        }
        Button(
            onClick = {},
            enabled = enabled,
            modifier = Modifier
                .onFocusChanged { focused = it.isFocused }
                .then(if (focused) Modifier.border(2.dp, tvColors.focusRing, CornerMedium) else Modifier),
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = null)
                Text(label, modifier = Modifier.padding(start = 8.dp))
            } else {
                Text(label)
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvFocusIconButton(icon: ImageVector) {
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (focused) 1.12f else 1f, animationSpec = tween(150), label = "iconScale")
    val tvColors = LocalTvColors.current

    Surface(
        onClick = {},
        modifier = Modifier
            .size(48.dp)
            .scale(scale)
            .onFocusChanged { focused = it.isFocused }
            .then(if (focused) Modifier.border(2.dp, tvColors.focusRing, CornerMedium) else Modifier),
        shape = ClickableSurfaceDefaults.shape(shape = CornerMedium),
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Icon(icon, contentDescription = null)
        }
    }
}

// ─── TV Cards Section ──────────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvCardsSection() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        TvSectionHeader("Cards")

        TvSubSection("Card (focus for scale + border glow)") {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                repeat(4) { index ->
                    TvFocusCard(title = "Show ${index + 1}", subtitle = "Season 1")
                }
            }
        }

        TvSubSection("Classic Card") {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                repeat(3) { index ->
                    TvClassicCardItem(title = "Movie ${index + 1}", subtitle = "Action • 2h")
                }
            }
        }

        TvSubSection("Compact Card") {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                repeat(4) { index ->
                    TvCompactCardItem(title = "Channel ${index + 1}")
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvFocusCard(title: String, subtitle: String) {
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (focused) 1.1f else 1f, animationSpec = tween(200), label = "cardScale")
    val tvColors = LocalTvColors.current

    Box(modifier = Modifier.scale(scale)) {
        if (focused) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(tvColors.focusGlow, CornerLarge),
            )
        }
        Card(
            onClick = {},
            modifier = Modifier
                .width(180.dp)
                .onFocusChanged { focused = it.isFocused }
                .then(if (focused) Modifier.border(3.dp, tvColors.focusRing, CornerLarge) else Modifier),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    Icons.Default.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvClassicCardItem(title: String, subtitle: String) {
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (focused) 1.08f else 1f, animationSpec = tween(200), label = "classicCardScale")
    val tvColors = LocalTvColors.current

    ClassicCard(
        onClick = {},
        modifier = Modifier
            .width(200.dp)
            .scale(scale)
            .onFocusChanged { focused = it.isFocused }
            .then(if (focused) Modifier.border(3.dp, tvColors.focusRing, CornerLarge) else Modifier),
        image = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(40.dp))
            }
        },
        title = { Text(title) },
        subtitle = { Text(subtitle, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), style = MaterialTheme.typography.bodySmall) },
    )
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvCompactCardItem(title: String) {
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (focused) 1.08f else 1f, animationSpec = tween(200), label = "compactCardScale")
    val tvColors = LocalTvColors.current

    CompactCard(
        onClick = {},
        modifier = Modifier
            .width(140.dp)
            .scale(scale)
            .onFocusChanged { focused = it.isFocused }
            .then(if (focused) Modifier.border(3.dp, tvColors.focusRing, CornerMedium) else Modifier),
        image = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(title.first().toString(), style = MaterialTheme.typography.headlineLarge)
            }
        },
        title = { Text(title) },
    )
}

// ─── TV Selection Section ──────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvSelectionSection() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        TvSectionHeader("Selection Controls")

        TvSubSection("Switch") {
            var on1 by remember { mutableStateOf(true) }
            var on2 by remember { mutableStateOf(false) }
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = on1, onCheckedChange = { on1 = it })
                    Spacer(Modifier.width(16.dp))
                    Text("Subtitles", style = MaterialTheme.typography.bodyLarge)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = on2, onCheckedChange = { on2 = it })
                    Spacer(Modifier.width(16.dp))
                    Text("Auto-play next episode", style = MaterialTheme.typography.bodyLarge)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = true, onCheckedChange = {}, enabled = false)
                    Spacer(Modifier.width(16.dp))
                    Text("Disabled (on)", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }

        TvSubSection("Checkbox") {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                var ch1 by remember { mutableStateOf(true) }
                var ch2 by remember { mutableStateOf(false) }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = ch1, onCheckedChange = { ch1 = it })
                    Spacer(Modifier.width(16.dp))
                    Text("HD Channels only", style = MaterialTheme.typography.bodyLarge)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = ch2, onCheckedChange = { ch2 = it })
                    Spacer(Modifier.width(16.dp))
                    Text("Include radio channels", style = MaterialTheme.typography.bodyLarge)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = false, onCheckedChange = {}, enabled = false)
                    Spacer(Modifier.width(16.dp))
                    Text("Disabled", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }

        TvSubSection("Radio Button") {
            var selected by remember { mutableIntStateOf(1) }
            val options = listOf("Auto", "SD (576p)", "HD (1080p)", "4K (2160p)")
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                options.forEachIndexed { index, label ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = selected == index, onClick = { selected = index })
                        Spacer(Modifier.width(16.dp))
                        Text(label, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}

// ─── TV Typography Section ─────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvTypographySection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TvSectionHeader("Typography (TV Scale)")
        listOf(
            "Display Large" to MaterialTheme.typography.displayLarge,
            "Display Medium" to MaterialTheme.typography.displayMedium,
            "Display Small" to MaterialTheme.typography.displaySmall,
            "Headline Large" to MaterialTheme.typography.headlineLarge,
            "Headline Medium" to MaterialTheme.typography.headlineMedium,
            "Headline Small" to MaterialTheme.typography.headlineSmall,
            "Title Large" to MaterialTheme.typography.titleLarge,
            "Title Medium" to MaterialTheme.typography.titleMedium,
            "Body Large" to MaterialTheme.typography.bodyLarge,
            "Body Medium" to MaterialTheme.typography.bodyMedium,
            "Label Large" to MaterialTheme.typography.labelLarge,
            "Label Small" to MaterialTheme.typography.labelSmall,
        ).forEach { (name, style) ->
            Text(name, style = style)
        }
    }
}

// ─── Helper ────────────────────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvSubSection(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        content()
    }
}