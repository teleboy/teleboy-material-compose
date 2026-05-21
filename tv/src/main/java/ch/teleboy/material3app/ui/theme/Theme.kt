package ch.teleboy.material3app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme

val LocalTvColors = staticCompositionLocalOf { TvColors() }
val LocalIsTv = compositionLocalOf { false }

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun TeleboyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isTv: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) TeleboyDarkColorScheme else TeleboyLightColorScheme
    val typography = if (isTv) TeleboyTvTypography else TeleboyTypography

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            window?.let {
                it.statusBarColor = colorScheme.background.toArgb()
                WindowCompat.getInsetsController(it, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalTvColors provides TvColors(),
        LocalIsTv provides isTv,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = TeleboyShapes,
            content = content,
        )
    }
}