package com.ssk.core.presentation.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SmartStepsColorScheme = lightColorScheme(
    primary = ButtonPrimary,
    secondary = ButtonSecondary,
    background = BackgroundMain,
    surface = BackgroundWhite,
    surfaceVariant = BackgroundSecondary,
    tertiary = BackgroundTertiary,
    onPrimary = TextWhite,
    onSecondary = TextPrimary,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    outline = StrokeMain,
)

@Composable
fun SmartStepsTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SmartStepsColorScheme,
        typography = Typography,
        content = content,
    )
}
