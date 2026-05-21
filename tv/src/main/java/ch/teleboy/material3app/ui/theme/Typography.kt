package ch.teleboy.material3app.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Typography

private val OpenSans = FontFamily.SansSerif

// ─── Mobile Typography ────────────────────────────────────────────────────────

val TeleboyTypography = Typography(
    displayLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W300, fontSize = 57.sp, lineHeight = 64.sp, letterSpacing = (-0.25).sp),
    displayMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W300, fontSize = 45.sp, lineHeight = 52.sp, letterSpacing = 0.sp),
    displaySmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W400, fontSize = 36.sp, lineHeight = 44.sp, letterSpacing = 0.sp),
    headlineLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 32.sp, lineHeight = 40.sp, letterSpacing = 0.sp),
    headlineMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 28.sp, lineHeight = 36.sp, letterSpacing = 0.sp),
    headlineSmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 24.sp, lineHeight = 32.sp, letterSpacing = 0.sp),
    titleLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W700, fontSize = 22.sp, lineHeight = 28.sp, letterSpacing = 0.sp),
    titleMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.15.sp),
    titleSmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.1.sp),
    bodyLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W400, fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.5.sp),
    bodyMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W400, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
    bodySmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W400, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.4.sp),
    labelLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.1.sp),
    labelMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W500, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.5.sp),
    labelSmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W500, fontSize = 11.sp, lineHeight = 16.sp, letterSpacing = 0.5.sp),
)

// ─── TV Typography (~1.4x scale for 3m viewing distance) ─────────────────────

val TeleboyTvTypography = Typography(
    displayLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W300, fontSize = 80.sp, lineHeight = 90.sp, letterSpacing = (-0.5).sp),
    displayMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W300, fontSize = 63.sp, lineHeight = 72.sp, letterSpacing = 0.sp),
    displaySmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W400, fontSize = 50.sp, lineHeight = 60.sp, letterSpacing = 0.sp),
    headlineLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 45.sp, lineHeight = 56.sp, letterSpacing = 0.sp),
    headlineMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 39.sp, lineHeight = 50.sp, letterSpacing = 0.sp),
    headlineSmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 34.sp, lineHeight = 44.sp, letterSpacing = 0.sp),
    titleLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W700, fontSize = 31.sp, lineHeight = 39.sp, letterSpacing = 0.sp),
    titleMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 22.sp, lineHeight = 33.sp, letterSpacing = 0.15.sp),
    titleSmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = 0.1.sp),
    bodyLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W400, fontSize = 22.sp, lineHeight = 33.sp, letterSpacing = 0.5.sp),
    bodyMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W400, fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = 0.25.sp),
    bodySmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W400, fontSize = 17.sp, lineHeight = 22.sp, letterSpacing = 0.4.sp),
    labelLarge = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W600, fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = 0.1.sp),
    labelMedium = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W500, fontSize = 17.sp, lineHeight = 22.sp, letterSpacing = 0.5.sp),
    labelSmall = TextStyle(fontFamily = OpenSans, fontWeight = FontWeight.W500, fontSize = 15.sp, lineHeight = 22.sp, letterSpacing = 0.5.sp),
)