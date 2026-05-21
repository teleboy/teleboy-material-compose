package ch.teleboy.material3app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Label
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.SmartButton
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.ui.graphics.vector.ImageVector

enum class ShowcaseTab(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    Buttons("buttons", "Buttons", Icons.Default.SmartButton),
    Chips("chips", "Chips", Icons.AutoMirrored.Filled.Label),
    Cards("cards", "Cards", Icons.Default.GridView),
    Inputs("inputs", "Inputs", Icons.Default.TextFields),
    More("more", "More", Icons.Default.MoreHoriz),
}