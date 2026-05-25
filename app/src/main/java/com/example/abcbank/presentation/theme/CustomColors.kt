package com.example.abcbank.presentation.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.runtime.Composable
import com.example.abcbank.R

data class CustomColors(
    val searchField: Color,
    val divider: Color,
    val itemBackground: Color,
    val searchHint: Color,
    val fabBackground: Color
)

val LocalCustomColors = staticCompositionLocalOf<CustomColors> {
    error("No CustomColors provided")
}

@Composable
fun lightCustomColors() = CustomColors(
    searchField = colorResource(R.color.search_card_gray),
    divider = colorResource(R.color.statistics_dialog_divider_light),
    itemBackground = colorResource(R.color.item_background_light),
    searchHint = colorResource(R.color.search_card_hint_light),
    fabBackground = colorResource(R.color.fab_background_light)
)

@Composable
fun darkCustomColors() = CustomColors(
    searchField = colorResource(R.color.search_card_gray),
    divider = colorResource(R.color.statistics_dialog_divider_dark),
    itemBackground = colorResource(R.color.item_background_dark),
    searchHint = colorResource(R.color.search_card_hint_dark),
    fabBackground = colorResource(R.color.fab_background_dark)
)

object MyTheme {
    val colors: CustomColors
        @Composable
        get() = LocalCustomColors.current
}
