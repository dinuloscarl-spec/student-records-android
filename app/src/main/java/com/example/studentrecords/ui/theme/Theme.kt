package com.example.studentrecords.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = TeamBlueLight,
    secondary = TeamTealLight,
    error = TeamRedLight
)

private val LightColorScheme = lightColorScheme(
    primary = TeamBlue,
    secondary = TeamTeal,
    error = TeamRed
)

@Composable
fun StudentRecordsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
