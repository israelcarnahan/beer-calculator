package com.beercalculator.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
  primary = androidx.compose.ui.graphics.Color(0xFF116E5F),
  secondary = androidx.compose.ui.graphics.Color(0xFF2C9C8A),
  surfaceVariant = androidx.compose.ui.graphics.Color(0xFFE6E1DA)
)

private val DarkColors = darkColorScheme(
  primary = androidx.compose.ui.graphics.Color(0xFF78D1C0),
  secondary = androidx.compose.ui.graphics.Color(0xFF53B9A8),
  surfaceVariant = androidx.compose.ui.graphics.Color(0xFF2A3532)
)

@Composable
fun BeerCalculatorTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit
) {
  val colors = if (darkTheme) DarkColors else LightColors
  MaterialTheme(
    colorScheme = colors,
    typography = MaterialTheme.typography,
    content = content
  )
}
