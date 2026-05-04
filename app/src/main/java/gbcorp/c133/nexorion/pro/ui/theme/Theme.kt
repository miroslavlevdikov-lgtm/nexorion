package gbcorp.c133.nexorion.pro.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = NavyPrimary,
    secondary = GoldAccent,
    tertiary = GoldAccent,
    background = DarkNavyBg,
    surface = DarkSurface,
    onPrimary = TextWhite,
    onSecondary = DarkNavyBg,
    onTertiary = DarkNavyBg,
    onBackground = TextLight,
    onSurface = TextLight,
    surfaceVariant = DarkSurface,
    onSurfaceVariant = TextMuted,
    outline = NavyDivider,
    surfaceContainer = DarkSurface,
    surfaceContainerHigh = NavyDivider,
)

private val LightColorScheme = lightColorScheme(
    primary = NavyPrimaryLight,
    secondary = GoldAccentLight,
    tertiary = GoldAccentLight,
    background = LightBg,
    surface = LightSurfaceColor,
    onPrimary = TextWhite,
    onSecondary = LightSurfaceColor,
    onTertiary = LightSurfaceColor,
    onBackground = TextDark,
    onSurface = TextDark,
    surfaceVariant = LightSurfaceColor,
    onSurfaceVariant = TextMutedLight,
    outline = DividerLight,
    surfaceContainer = LightSurfaceColor,
    surfaceContainerHigh = DividerLight,
)

@Composable
fun OrionTecTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            @Suppress("DEPRECATION")
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

@Composable
fun ServiceNXORTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    @Suppress("UNUSED_PARAMETER") dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) = OrionTecTheme(darkTheme = darkTheme, content = content)
