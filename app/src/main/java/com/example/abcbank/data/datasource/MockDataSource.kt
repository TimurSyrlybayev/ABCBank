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
                    ListItem("Alpine Stream", "Mountain water flowing"),
                    ListItem("Arctic Aurora", "Northern lights display"),
                    ListItem("Ancient Forest", "Old growth woodland"),
                    ListItem("Autumn Leaves", "Fall foliage colors"),
                    ListItem("Amber River", "Golden light reflections"),
                    ListItem("Alpine Meadow", "High altitude grassland"),
                    ListItem("Aerial Valley", "Wide mountain landscape"),
                    ListItem("Avalanche Ridge", "Snow-covered slopes"),
                    ListItem("Azure Lake", "Clear mountain water"),
                    ListItem("Aspen Grove", "White bark trees"),
                    ListItem("Ancient Cliffs", "Eroded stone walls"),
                )
            ),
            Page(
                imageRes = R.drawable.nature2,
                items = listOf(
                    ListItem("Beach Sunset", "Ocean view evening"),
                    ListItem("Bamboo Forest", "Green bamboo grove"),
                    ListItem("Butterfly Garden", "Colorful winged insects"),
                    ListItem("Blooming Meadow", "Wildflower field"),
                    ListItem("Blue Lagoon", "Calm turquoise waters"),
                    ListItem("Basalt Cliffs", "Volcanic rock formations"),
                    ListItem("Bay Horizon", "Coastal line at dusk"),
                    ListItem("Brisk Shore", "Waves hitting rocks"),
                    ListItem("Bright Dunes", "Sunlit sand hills"),
                    ListItem("Botanical Trail", "Garden walking path"),
                    ListItem("Breezy Coast", "Windy seaside cliffs")
                )
            ),
            Page(
                imageRes = R.drawable.nature3,
                items = listOf(
                    ListItem("Crystal Cave", "Underground formations"),
                    ListItem("Coral Reef", "Ocean ecosystem"),
                    ListItem("Canyon View", "Deep rock formations"),
                    ListItem("Cloudy Peak", "Mountain summit"),
                    ListItem("Cascade Falls", "Multi-level waterfall"),
                    ListItem("Coastal Path", "Trail along the sea"),
                    ListItem("Crimson Dunes", "Red desert sands"),
                    ListItem("Cold Fjord", "Narrow sea inlet"),
                    ListItem("Cedar Woods", "Evergreen forest"),
                    ListItem("Cliffside Pass", "Rocky mountain road"),
                    ListItem("Calm Wetlands", "Shallow water plains"),
                )
            ),
        )
    }
}