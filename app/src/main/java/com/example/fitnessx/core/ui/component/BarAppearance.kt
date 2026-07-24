package com.example.fitnessx.core.ui.component

import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.core.view.WindowCompat

enum class BAR_TYPE {
    STATUS_BAR,
    NAVIGATION_BAR
}

@Composable
fun BarAppearance(barType: List<BAR_TYPE>, darkIcons: Boolean) {
    val activity = LocalActivity.current as? ComponentActivity ?: return

    DisposableEffect(darkIcons) {
        val window = activity.window
        val insetsController = WindowCompat.getInsetsController(window, window.decorView)

        // Save the previous state before changing it
        val previousState = barType.associateWith { barType ->
            when (barType) {
                BAR_TYPE.STATUS_BAR -> insetsController.isAppearanceLightStatusBars
                BAR_TYPE.NAVIGATION_BAR -> insetsController.isAppearanceLightNavigationBars
            }
        }
        barType.associateWith { barType ->
            when (barType) {
                BAR_TYPE.STATUS_BAR -> insetsController.isAppearanceLightStatusBars = darkIcons
                BAR_TYPE.NAVIGATION_BAR -> insetsController.isAppearanceLightNavigationBars =
                    darkIcons
            }
        }


        onDispose {
            // Restore whatever the state was before this screen took over

            previousState.forEach { (barType, previousState) ->
                when (barType) {
                    BAR_TYPE.STATUS_BAR -> insetsController.isAppearanceLightStatusBars =
                        previousState

                    BAR_TYPE.NAVIGATION_BAR -> insetsController.isAppearanceLightNavigationBars =
                        previousState
                }
            }

        }
    }
}
