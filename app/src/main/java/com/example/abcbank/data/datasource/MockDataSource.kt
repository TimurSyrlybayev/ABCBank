package com.example.abcbank.data.datasource

import com.example.abcbank.R
import com.example.abcbank.domain.models.ListItem
import com.example.abcbank.domain.models.Page

class MockDataSource {
    fun getPages(): List<Page> {
        return listOf(
            Page(
                imageRes = R.drawable.nature1,
                items = listOf(
                    ListItem("Alpine Stream", "Mountain water flowing", R.drawable.nature1),
                    ListItem("Arctic Aurora", "Northern lights display", R.drawable.nature1),
                    ListItem("Ancient Forest", "Old growth woodland", R.drawable.nature1),
                    ListItem("Autumn Leaves", "Fall foliage colors", R.drawable.nature1),
                    ListItem("Amber River", "Golden light reflections", R.drawable.nature1),
                    ListItem("Alpine Meadow", "High altitude grassland", R.drawable.nature1),
                    ListItem("Aerial Valley", "Wide mountain landscape", R.drawable.nature1),
                    ListItem("Avalanche Ridge", "Snow-covered slopes", R.drawable.nature1),
                    ListItem("Azure Lake", "Clear mountain water", R.drawable.nature1),
                    ListItem("Aspen Grove", "White bark trees", R.drawable.nature1),
                    ListItem("Ancient Cliffs", "Eroded stone walls", R.drawable.nature1),
                )
            ),
            Page(
                imageRes = R.drawable.nature2,
                items = listOf(
                    ListItem("Beach Sunset", "Ocean view evening", R.drawable.nature2),
                    ListItem("Bamboo Forest", "Green bamboo grove", R.drawable.nature2),
                    ListItem("Butterfly Garden", "Colorful winged insects", R.drawable.nature2),
                    ListItem("Blooming Meadow", "Wildflower field", R.drawable.nature2),
                    ListItem("Blue Lagoon", "Calm turquoise waters", R.drawable.nature2),
                    ListItem("Basalt Cliffs", "Volcanic rock formations", R.drawable.nature2),
                    ListItem("Bay Horizon", "Coastal line at dusk", R.drawable.nature2),
                    ListItem("Brisk Shore", "Waves hitting rocks", R.drawable.nature2),
                    ListItem("Bright Dunes", "Sunlit sand hills", R.drawable.nature2),
                    ListItem("Botanical Trail", "Garden walking path", R.drawable.nature2),
                    ListItem("Breezy Coast", "Windy seaside cliffs", R.drawable.nature2)
                )
            ),
            Page(
                imageRes = R.drawable.nature3,
                items = listOf(
                    ListItem("Crystal Cave", "Underground formations", R.drawable.nature3),
                    ListItem("Coral Reef", "Ocean ecosystem", R.drawable.nature3),
                    ListItem("Canyon View", "Deep rock formations", R.drawable.nature3),
                    ListItem("Cloudy Peak", "Mountain summit", R.drawable.nature3),
                    ListItem("Cascade Falls", "Multi-level waterfall", R.drawable.nature3),
                    ListItem("Coastal Path", "Trail along the sea", R.drawable.nature3),
                    ListItem("Crimson Dunes", "Red desert sands", R.drawable.nature3),
                    ListItem("Cold Fjord", "Narrow sea inlet", R.drawable.nature3),
                    ListItem("Cedar Woods", "Evergreen forest", R.drawable.nature3),
                    ListItem("Cliffside Pass", "Rocky mountain road", R.drawable.nature3),
                    ListItem("Calm Wetlands", "Shallow water plains", R.drawable.nature3),
                )
            ),
        )
    }
}