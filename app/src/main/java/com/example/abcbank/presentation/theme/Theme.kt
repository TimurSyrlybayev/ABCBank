package com.example.abcbank.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import com.example.abcbank.R

@Composable
fun ABCBankTheme(content: @Composable () -> Unit) {

    val isDark = isSystemInDarkTheme()

    val materialColors = if (isDark) {
        darkColorScheme(
            primary = colorResource(R.color.fab_background_dark),
            background = colorResource(R.color.main_background_dark),
            surface = colorResource(R.color.item_background_dark),
            onPrimary = colorResource(R.color.white)
        )
    } else {
        lightColorScheme(
            primary = colorResource(R.color.fab_background_light),
            background = colorResource(R.color.main_background_light),
            surface = colorResource(R.color.item_background_light),
            onPrimary = colorResource(R.color.white)
        )
    }

    val customColors = if (isDark) {
        darkCustomColors()
    } else {
        lightCustomColors()
    }

    androidx.compose.runtime.CompositionLocalProvider(
        LocalCustomColors provides customColors
    ) {
        MaterialTheme(
            colorScheme = materialColors,
            content = content
        )
    }
}