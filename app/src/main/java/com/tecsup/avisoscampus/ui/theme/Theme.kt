package com.tecsup.avisoscampus.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NavyBlue = Color(0xFF0F2C59)
private val NavyBlueDark = Color(0xFF0A1D3A)
private val TurquoiseAccent = Color(0xFF00B4D8)
private val LightBackground = Color(0xFFF4F7FC)
private val SurfaceWhite = Color(0xFFFFFFFF)
private val SuccessGreen = Color(0xFF2E7D32)
private val ErrorRed = Color(0xFFC62828)
private val WarningOrange = Color(0xFFE65100)

private val LightColorScheme = lightColorScheme(
 primary = NavyBlue,
 onPrimary = Color.White,
 primaryContainer = Color(0xFFD0E4F5),
 onPrimaryContainer = Color(0xFF041E42),
 secondary = TurquoiseAccent,
 onSecondary = Color.White,
 secondaryContainer = Color(0xFFC8F0FA),
 onSecondaryContainer = Color(0xFF003642),
 background = LightBackground,
 onBackground = Color(0xFF1A1C1E),
 surface = SurfaceWhite,
 onSurface = Color(0xFF1A1C1E),
 surfaceVariant = Color(0xFFEBF1F6),
 onSurfaceVariant = Color(0xFF42474E),
 error = ErrorRed,
 onError = Color.White
)

@Composable
fun AvisosCampusTheme(content: @Composable () -> Unit) {
 MaterialTheme(
  colorScheme = LightColorScheme,
  content = content
 )
}
