package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.ThattukadaViewModel
import com.example.ui.home.ThattukadaHomeScreen
import com.example.ui.intro.CinematicIntroScreen
import com.example.ui.theme.ThattukadaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            ThattukadaTheme {
                val viewModel: ThattukadaViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                val lifecycleOwner = LocalLifecycleOwner.current

                DisposableEffect(lifecycleOwner) {
                    val observer = LifecycleEventObserver { _, event ->
                        when (event) {
                            Lifecycle.Event.ON_PAUSE -> viewModel.onLifecyclePause()
                            Lifecycle.Event.ON_RESUME -> viewModel.onLifecycleResume()
                            else -> Unit
                        }
                    }
                    lifecycleOwner.lifecycle.addObserver(observer)
                    onDispose {
                        lifecycleOwner.lifecycle.removeObserver(observer)
                    }
                }

                AnimatedContent(
                    targetState = uiState.showIntro,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(550)) togetherWith fadeOut(animationSpec = tween(420))
                    },
                    label = "intro_to_shop_transition"
                ) { showingIntro ->
                    if (showingIntro) {
                        CinematicIntroScreen(
                            isSoundEnabled = uiState.isSoundEnabled,
                            onToggleSound = viewModel::toggleSound,
                            onEnterShop = viewModel::completeIntro,
                            onSkipIntro = viewModel::completeIntro
                        )
                    } else {
                        ThattukadaHomeScreen(
                            uiState = uiState,
                            onToggleSound = viewModel::toggleSound,
                            onToggleFireflyMode = viewModel::toggleEveningFireflyMode,
                            onReplayIntro = viewModel::replayIntro,
                            onSelectCategory = viewModel::selectCategory,
                            onAddToTray = viewModel::addToTray,
                            onRemoveFromTray = viewModel::removeFromTray,
                            onClearTray = viewModel::clearTray,
                            onOpenMenuDetail = viewModel::openMenuDetail,
                            onOpenGalleryMoment = viewModel::openGalleryMoment,
                            onSelectLandmark = viewModel::selectLandmark,
                            onPourTeaClick = viewModel::triggerTeaPour
                        )
                    }
                }
            }
        }
    }
}
