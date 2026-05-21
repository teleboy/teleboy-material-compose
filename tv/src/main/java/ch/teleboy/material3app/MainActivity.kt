package ch.teleboy.material3app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.tv.material3.ExperimentalTvMaterial3Api
import ch.teleboy.material3app.ui.screens.TvShowcaseScreen
import ch.teleboy.material3app.ui.theme.TeleboyTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TeleboyTheme(isTv = true) {
                TvShowcaseScreen()
            }
        }
    }
}