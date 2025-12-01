package com.example.riseandfight.core.core_ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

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
 * Colors used in styling of NavigationBarItem.
 * @return NavigationBarIdemDefault with colors from appropriate theme.
 */
object AppNavBar {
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