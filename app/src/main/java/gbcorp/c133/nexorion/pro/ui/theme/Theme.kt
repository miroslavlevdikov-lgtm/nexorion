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
    primary = VioletPrimary,
    secondary = VioletAccent,
    tertiary = VioletAccent,
    background = SlateNavyBg,
    surface = SlateSurface,
    onPrimary = SlateDeep,
    onSecondary = SlateDeep,
    onTertiary = SlateDeep,
    onBackground = TextSlateLight,
    onSurface = TextSlateLight,
    surfaceVariant = SlateSurfaceVariant,
    onSurfaceVariant = TextSlateMuted,
    outline = SlateDivider,
    surfaceContainer = SlateSurface,
    surfaceContainerHigh = SlateDivider,
    primaryContainer = SlateSurfaceVariant,
    onPrimaryContainer = VioletPrimary,
)

private val LightColorScheme = lightColorScheme(
    primary = VioletPrimaryLight,
    secondary = VioletAccentLight,
    tertiary = VioletAccentLight,
    background = LightBgLavender,
    surface = LightSurfaceWhite,
    onPrimary = LightSurfaceWhite,
    onSecondary = LightSurfaceWhite,
    onTertiary = LightSurfaceWhite,
    onBackground = TextDeepSlate,
    onSurface = TextDeepSlate,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = TextMutedViolet,
    outline = DividerLavender,
    surfaceContainer = LightSurfaceWhite,
    surfaceContainerHigh = DividerLavender,
    primaryContainer = LightSurfaceVariant,
    onPrimaryContainer = VioletPrimaryLight,
)

@Composable
fun NexOrionTheme(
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
) = NexOrionTheme(darkTheme = darkTheme, content = content)

@Composable
fun OrionTecTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) = NexOrionTheme(darkTheme = darkTheme, content = content)
