package com.example.riseandfight.core.core_ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

/**
 * Color scheme used for dark theme.
 */
private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = TextLight,

    secondary = OrangeSecondary,
    onSecondary = TextDark,

    tertiary = OrangeSecondary,
    onTertiary = TextLight,

    background = DarkBackground,
    onBackground = TextLight,

    surface = DarkCard,
    onSurface = TextLight
)

/**
 * Color scheme used for light theme.
 */
private val LightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = TextDark,

    secondary = OrangeSecondary,
    onSecondary = TextDark,

    tertiary = OrangeSecondary,
    onTertiary = TextDark,

    background = LightBackground,
    onBackground = TextDark,

    surface = LightCard,
    onSurface = TextDark
)

/**
 * Application theme for RiseAndFight app.
 *
 * Wraps content with [MaterialTheme] using appropriate color scheme,
 * typography, and optional dynamic colors on Android 12+.
 *
 * @param darkTheme Whether to use dark theme; defaults to system setting.
 * @param dynamicColor Whether to use dynamic color on Android 12+; default true.
 * @param content The composable content to wrap in the theme.
 */
@Composable
fun RiseAndFightTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme =
        if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

/**
 * Object providing colors used in styling [NavigationBarItem].
 *
 * Use [AppNavBar.itemColors] to get colors consistent with the
 * current [MaterialTheme] color scheme.
 */
object AppNavBar {
    /**
     * Returns [NavigationBarItemColors] configured for selected,
     * unselected, and disabled states, consistent with the current theme.
     *
     * @return Colors for [NavigationBarItem] in the current theme.
     */
    @Composable
    fun itemColors(): NavigationBarItemColors {
        val cs = MaterialTheme.colorScheme      // "cs" is short for "ColorScheme"
        return NavigationBarItemDefaults.colors(
            selectedIconColor = cs.onPrimary,
            selectedTextColor = cs.onPrimary,
            indicatorColor = cs.primary,
            unselectedIconColor = cs.onSurface.copy(alpha = 0.7f),
            unselectedTextColor = cs.onSurface.copy(alpha = 0.7f),
            disabledIconColor = cs.onSurface.copy(alpha = 0.3f),
            disabledTextColor = cs.onSurface.copy(alpha = 0.3f)
        )
    }
}