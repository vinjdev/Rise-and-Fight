package com.example.riseandfight.core.core_ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = SunriseYellow,
    onPrimary = TextDark, // still readable on yellow

    secondary = SunriseOrange,
    onSecondary = TextDark,

    tertiary = DeepSun,
    onTertiary = TextLight,

    background = MidnightBlue,
    onBackground = TextLight,

    surface = SteelGrey,
    onSurface = TextLight
)

private val LightColorScheme = lightColorScheme(
    primary = SunriseYellow,
    onPrimary = TextDark,

    secondary = SunriseOrange,
    onSecondary = TextDark,

    tertiary = DeepSun,
    onTertiary = Color.White,

    background = SoftCream,
    onBackground = TextDark,

    surface = CardGrey,
    onSurface = TextDark
)

@Composable
fun RiseAndFightTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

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