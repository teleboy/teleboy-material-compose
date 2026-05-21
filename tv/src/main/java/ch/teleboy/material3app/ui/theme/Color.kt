package ch.teleboy.material3app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.tv.material3.darkColorScheme
import androidx.tv.material3.lightColorScheme
import ch.teleboy.core.*

// ─── TV Color Schemes ─────────────────────────────────────────────────────────

@Suppress("UnusedReceiverParameter")
val TeleboyLightColorScheme = lightColorScheme(
    primary = TeleboyBlue,
    onPrimary = ColorWhite,
    primaryContainer = TeleboyBlueLight,
    onPrimaryContainer = TeleboyBlueDark,
    secondary = TeleboyRed,
    onSecondary = ColorWhite,
    secondaryContainer = Color(0xFFFFDADE),
    onSecondaryContainer = TeleboyRedDark,
    tertiary = TeleboyMagenta,
    onTertiary = ColorWhite,
    tertiaryContainer = Color(0xFFFFD6E4),
    onTertiaryContainer = Color(0xFF5C0021),
    error = TeleboyRedDark,
    onError = ColorWhite,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = ColorGrayVeryLight,
    onBackground = ColorGrayDarker,
    surface = ColorWhite,
    onSurface = ColorGrayDarker,
    surfaceVariant = ColorGrayLighter,
    onSurfaceVariant = ColorGrayDark,
    inverseSurface = ColorGrayDarker,
    inverseOnSurface = ColorGrayVeryLight,
    inversePrimary = TeleboyBlueDark,
)

@Suppress("UnusedReceiverParameter")
val TeleboyDarkColorScheme = darkColorScheme(
    primary = TeleboyBlue,
    onPrimary = ColorBlack,
    primaryContainer = TeleboyBlueDark,
    onPrimaryContainer = TeleboyBlueLight,
    secondary = TeleboyRed,
    onSecondary = ColorBlack,
    secondaryContainer = Color(0xFF5C0013),
    onSecondaryContainer = Color(0xFFFFDADE),
    tertiary = TeleboyMagenta,
    onTertiary = ColorBlack,
    tertiaryContainer = Color(0xFF5C0021),
    onTertiaryContainer = Color(0xFFFFD6E4),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = ColorBlack,
    onBackground = ColorWhite,
    surface = ColorGrayDarkModeTeaser,
    onSurface = ColorWhite,
    surfaceVariant = ColorGrayDark,
    onSurfaceVariant = ColorGrayLight,
    inverseSurface = ColorGrayLight,
    inverseOnSurface = ColorGrayDarker,
    inversePrimary = TeleboyBlue,
)

// ─── TV-Specific Colors ───────────────────────────────────────────────────────

data class TvColors(
    val focusRing: Color = TvFocusRing,
    val focusGlow: Color = TvFocusGlow,
    val selectedFocus: Color = TeleboyBlue,
)

const val DisabledAlpha = 0.38f
const val DisabledContainerAlpha = 0.12f