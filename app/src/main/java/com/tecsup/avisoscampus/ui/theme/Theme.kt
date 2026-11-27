package com.tecsup.avisoscampus.ui.theme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
@Composable fun AvisosCampusTheme(content: @Composable () -> Unit) {
 MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF17689B), background = Color(0xFFF8F8FC)), content = content)
}
