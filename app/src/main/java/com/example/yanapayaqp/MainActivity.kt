package com.example.yanapayaqp

import android.appwidget.AppWidgetProviderInfo
import android.os.Build
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.collection.intSetOf
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.core.os.LocaleListCompat
import androidx.core.view.WindowCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.glance.ExperimentalGlanceApi
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.yanapayaqp.data.ThemeMode
import com.example.yanapayaqp.ui.navigation.AppRoot
import com.example.yanapayaqp.ui.screens.SplashScreen
import com.example.yanapayaqp.ui.theme.YanapayTheme
import com.example.yanapayaqp.widget.PlaceOfDayReceiver
import kotlinx.coroutines.launch

@OptIn(ExperimentalGlanceApi::class)
class MainActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PLACE_ID = "com.example.yanapayaqp.extra.PLACE_ID"
    }

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (Build.VERSION.SDK_INT >= 35) {
            lifecycleScope.launch {
                runCatching {
                    GlanceAppWidgetManager(this@MainActivity).setWidgetPreviews(
                        PlaceOfDayReceiver::class,
                        intSetOf(AppWidgetProviderInfo.WIDGET_CATEGORY_HOME_SCREEN)
                    )
                }
            }
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.language.collect { lang ->
                    val current = AppCompatDelegate.getApplicationLocales().toLanguageTags()
                    if (current != lang.tag) {
                        AppCompatDelegate.setApplicationLocales(
                            LocaleListCompat.forLanguageTags(lang.tag)
                        )
                    }
                }
            }
        }

        setContent {
            val lang by viewModel.language.collectAsStateWithLifecycle()
            val themeMode by viewModel.theme.collectAsStateWithLifecycle()
            val dark = when (themeMode) {
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
            }
            SideEffect {
                WindowCompat.getInsetsController(window, window.decorView).apply {
                    isAppearanceLightStatusBars = !dark
                    isAppearanceLightNavigationBars = !dark
                }
            }
            YanapayTheme(themeMode = themeMode) {
                var splashDone by rememberSaveable { mutableStateOf(false) }
                AnimatedContent(
                    targetState = splashDone,
                    transitionSpec = { fadeIn(tween(420)) togetherWith fadeOut(tween(280)) },
                    label = "splash"
                ) { done ->
                    if (done) {
                        AppRoot(viewModel = viewModel, lang = lang)
                    } else {
                        SplashScreen(onDone = { splashDone = true })
                    }
                }
            }
        }
    }
}
