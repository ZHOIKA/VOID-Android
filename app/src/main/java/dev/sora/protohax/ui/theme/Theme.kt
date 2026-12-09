package dev.sora.protohax.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.google.accompanist.systemuicontroller.rememberSystemUiController

private val VoidBackground = Color(0xFF080B14)
private val VoidSurface = Color(0xFF101625)
private val VoidSurfaceVariant = Color(0xFF182235)
private val VoidPrimary = Color(0xFF9B7BFF)
private val VoidSecondary = Color(0xFF42D9C8)
private val VoidText = Color(0xFFE9EDFA)
private val VoidMuted = Color(0xFF9AA7BD)

private val VoidColorScheme = darkColorScheme(
    primary = VoidPrimary,
    onPrimary = Color(0xFF160B35),
    primaryContainer = Color(0xFF30205C),
    onPrimaryContainer = Color(0xFFE7DEFF),
    secondary = VoidSecondary,
    onSecondary = Color(0xFF00201D),
    secondaryContainer = Color(0xFF123B3A),
    onSecondaryContainer = Color(0xFFB5FFF5),
    tertiary = Color(0xFFFFB86B),
    onTertiary = Color(0xFF2B1600),
    tertiaryContainer = Color(0xFF503018),
    onTertiaryContainer = Color(0xFFFFDCC0),
    background = VoidBackground,
    onBackground = VoidText,
    surface = VoidSurface,
    onSurface = VoidText,
    surfaceVariant = VoidSurfaceVariant,
    onSurfaceVariant = VoidMuted,
    surfaceTint = VoidPrimary,
    inverseSurface = Color(0xFFE9EDFA),
    inverseOnSurface = Color(0xFF20283A),
    outline = Color(0xFF34425A),
    outlineVariant = Color(0xFF253149),
    error = Color(0xFFFF6B81),
    onError = Color(0xFF39000B),
    errorContainer = Color(0xFF5C1525),
    onErrorContainer = Color(0xFFFFD9DE)
)

@Composable
fun MyApplicationTheme(
    isActivity: Boolean = true,
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (isActivity && !view.isInEditMode) {
        rememberSystemUiController().setSystemBarsColor(
            color = VoidBackground,
            darkIcons = false
        )
        if (view.context is Activity) {
            SideEffect {
                val window = (view.context as Activity).window
                window.statusBarColor = android.graphics.Color.rgb(8, 11, 20)
                window.navigationBarColor = android.graphics.Color.rgb(8, 11, 20)
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = false
                    isAppearanceLightNavigationBars = false
                }
            }
        }
    }

    MaterialTheme(
        colorScheme = VoidColorScheme,
        content = content
    )
}
