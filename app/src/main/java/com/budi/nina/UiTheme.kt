package com.budi.nina

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val NinaPink = Color(0xFFE91E63)
val NinaPinkLight = Color(0xFFF8BBD0)
val NinaBg = Color(0xFFFFF7F0)

@Composable
fun NinaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = NinaPink,
            secondary = NinaPinkLight,
            background = NinaBg,
            surface = Color.White
        ),
        content = content
    )
}
