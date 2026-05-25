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
            Page(
                imageRes = R.drawable.nature4,
                items = listOf(
                    ListItem("Dawn Valley", "A peaceful valley at sunrise", R.drawable.nature4),
                    ListItem("Deep Forest", "A dense and dark woodland", R.drawable.nature4),
                    ListItem("Desert Wind", "Strong winds shaping the dunes", R.drawable.nature4),
                    ListItem("Drifting Clouds", "Clouds slowly moving across the sky", R.drawable.nature4),
                    ListItem("Dry Canyon", "A canyon with cracked earth", R.drawable.nature4),
                    ListItem("Distant Peaks", "Mountains far on the horizon", R.drawable.nature4),
                    ListItem("Dewy Meadow", "Morning dew on fresh grass", R.drawable.nature4),
                    ListItem("Dark River", "A quiet river under shadows", R.drawable.nature4),
                    ListItem("Dusty Road", "A long road through dry land", R.drawable.nature4),
                    ListItem("Dense Jungle", "Thick vegetation and trees", R.drawable.nature4),
                    ListItem("Dreamy Sunset", "A calm and colorful sunset", R.drawable.nature4)
                )
            ),
            Page(
                imageRes = R.drawable.nature5,
                items = listOf(
                    ListItem("Emerald Lake", "Crystal clear green water", R.drawable.nature5),
                    ListItem("Endless Plains", "Wide open grassy lands", R.drawable.nature5),
                    ListItem("Evening Glow", "Soft light of sunset", R.drawable.nature5),
                    ListItem("Echoing Hills", "Rolling hills with echoes", R.drawable.nature5),
                    ListItem("Early Morning", "Fresh start of the day", R.drawable.nature5),
                    ListItem("Eroded Rocks", "Wind-shaped rock formations", R.drawable.nature5),
                    ListItem("Empty Shore", "A calm empty beach", R.drawable.nature5),
                    ListItem("Enchanted Forest", "Magical feeling forest", R.drawable.nature5),
                    ListItem("Expansive Sky", "Wide open blue sky", R.drawable.nature5),
                    ListItem("Ebbing Tide", "Waves moving away", R.drawable.nature5),
                    ListItem("Evergreen Trees", "Trees staying green all year", R.drawable.nature5)
                )
            ),
            Page(
                imageRes = R.drawable.nature6,
                items = listOf(
                    ListItem("Frozen Lake", "Ice covering the lake", R.drawable.nature6),
                    ListItem("Flowing River", "Water running smoothly", R.drawable.nature6),
                    ListItem("Foggy Forest", "Trees hidden in mist", R.drawable.nature6),
                    ListItem("Falling Leaves", "Autumn leaves dropping", R.drawable.nature6),
                    ListItem("Flaming Sunset", "Bright red sky at dusk", R.drawable.nature6),
                    ListItem("Fresh Breeze", "Cool wind in the air", R.drawable.nature6),
                    ListItem("Flower Field", "Fields full of blooming flowers", R.drawable.nature6),
                    ListItem("Forest Trail", "Path through the woods", R.drawable.nature6),
                    ListItem("Farmland View", "Fields ready for harvest", R.drawable.nature6),
                    ListItem("Frozen Waterfall", "Waterfall turned into ice", R.drawable.nature6),
                    ListItem("Fairy Glade", "Peaceful clearing in forest", R.drawable.nature6)
                )
            ),
            Page(
                imageRes = R.drawable.nature7,
                items = listOf(
                    ListItem("Golden Field", "Fields shining in sunlight", R.drawable.nature7),
                    ListItem("Green Hills", "Rolling grassy hills", R.drawable.nature7),
                    ListItem("Glassy Water", "Perfect reflection on lake", R.drawable.nature7),
                    ListItem("Gentle Waves", "Soft waves on the shore", R.drawable.nature7),
                    ListItem("Grand Canyon", "Massive rock formations", R.drawable.nature7),
                    ListItem("Glistening Snow", "Snow sparkling in light", R.drawable.nature7),
                    ListItem("Garden Path", "Path through a garden", R.drawable.nature7),
                    ListItem("Glowing Sky", "Sky with warm colors", R.drawable.nature7),
                    ListItem("Grassy Meadow", "Open field with grass", R.drawable.nature7),
                    ListItem("Grey Mountains", "Mountains under clouds", R.drawable.nature7),
                    ListItem("Great Waterfall", "Powerful falling water", R.drawable.nature7)
                )
            )
        )
    }
}