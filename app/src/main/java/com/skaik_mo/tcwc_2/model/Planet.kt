package com.skaik_mo.tcwc_2.model

import androidx.compose.ui.graphics.Color

data class Planet(
    val imageRes: Int,
    val name: String,
    val tagline: String,
    val weightOnPlanet: WeightRange,
    val oneDayDuration: String,
    val temperature: String,
    val temperatureNote: String? = null,
    val additionalInfo: String,
    val shadowColor: Color
)