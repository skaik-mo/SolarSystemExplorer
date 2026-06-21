package com.skaik_mo.tcwc_2.data

import com.skaik_mo.tcwc_2.R
import com.skaik_mo.tcwc_2.model.Planet
import com.skaik_mo.tcwc_2.model.WeightRange
import com.skaik_mo.tcwc_2.ui.theme.color_095B91
import com.skaik_mo.tcwc_2.ui.theme.color_2CA6DB
import com.skaik_mo.tcwc_2.ui.theme.color_31CFDB
import com.skaik_mo.tcwc_2.ui.theme.color_AB4F20
import com.skaik_mo.tcwc_2.ui.theme.color_C69E4A
import com.skaik_mo.tcwc_2.ui.theme.color_FF8332
import com.skaik_mo.tcwc_2.ui.theme.color_FF844E


val mockPlanets: List<Planet> = listOf(
    Planet(
        imageRes = R.drawable.img_saturn,
        name = "Saturn",
        tagline = "The Ring Master",
        weightOnPlanet = WeightRange(70, 74),
        oneDayDuration = "10.7 Hours",
        temperature = "-178°C",
        temperatureNote = "Bring a jacket",
        additionalInfo = "Lighter than water",
        shadowColor = color_AB4F20
    ),
    Planet(
        imageRes = R.drawable.img_mars,
        name = "Mars",
        tagline = "The Next Colony",
        weightOnPlanet = WeightRange(70, 27),
        oneDayDuration = "24.6 Hours",
        temperature = "-65°C",
        temperatureNote = "Bring a jacket",
        additionalInfo = "Red Dust Storms",
        shadowColor = color_FF844E
    ),
    Planet(
        imageRes = R.drawable.img_mercury,
        name = "Mercury",
        tagline = "The Fastest Planet",
        weightOnPlanet = WeightRange(70, 26),
        oneDayDuration = "1,408 Hours",
        temperature = "167°C",
        temperatureNote = null,
        additionalInfo = "Birthday every 88 days",
        shadowColor = color_095B91
    ),
    Planet(
        imageRes = R.drawable.img_venus,
        name = "Venus",
        tagline = "The Toxic Beauty",
        weightOnPlanet = WeightRange(70, 63),
        oneDayDuration = "243 Days",
        temperature = "465°C",
        temperatureNote = null,
        additionalInfo = "Sun rises from West",
        shadowColor = color_C69E4A
    ),
    Planet(
        imageRes = R.drawable.img_jupiter,
        name = "Jupiter",
        tagline = "The Heavy Giant",
        weightOnPlanet = WeightRange(70, 177),
        oneDayDuration = "9.9 Hours",
        temperature = "-110°C",
        temperatureNote = "Bring a jacket",
        additionalInfo = "Has 95 Moons",
        shadowColor = color_FF8332
    ),
    Planet(
        imageRes = R.drawable.img_uranus,
        name = "Uranus",
        tagline = "The Lazy Iceberg",
        weightOnPlanet = WeightRange(70, 62),
        oneDayDuration = "17 Hours",
        temperature = "-224°C",
        temperatureNote = "Bring 3 jackets",
        additionalInfo = "Diamond Shower",
        shadowColor = color_31CFDB
    ),
    Planet(
        imageRes = R.drawable.img_neptune,
        name = "Neptune",
        tagline = "The Windy World",
        weightOnPlanet = WeightRange(70, 79),
        oneDayDuration = "16 Hours",
        temperature = "-214°C",
        temperatureNote = "Bring 3 jackets",
        additionalInfo = "Wind faster than Sound",
        shadowColor = color_2CA6DB
    )
)