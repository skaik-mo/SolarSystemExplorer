package com.skaik_mo.tcwc_2.ui.components.card

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.skaik_mo.tcwc_2.model.Planet
import com.skaik_mo.tcwc_2.ui.theme.color_0B1223
import com.skaik_mo.tcwc_2.ui.theme.color_2F2E2E
import com.skaik_mo.tcwc_2.util.radialGlow

@Composable
fun PlanetCard(
    planet: Planet,
    backgroundAlphaProvider: () -> Float,
    planetAlphaProvider: () -> Float,
    modifier: Modifier = Modifier
) {
    val planetSize = 120.dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = 16.dp)
                .drawBehind {
                    drawRoundRect(
                        color = color_0B1223.copy(alpha = backgroundAlphaProvider()),
                        cornerRadius = CornerRadius(20.dp.toPx())
                    )
                }
                .border(
                    width = 0.5.dp,
                    color = color_2F2E2E,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(horizontal = 20.dp)
                .padding(top = 16.dp, bottom = 4.dp)
        ) {
            PlanetCardHeader(planetName = planet.name, tagline = planet.tagline)
            PlanetInfoGrid(
                weight = planet.weightOnPlanet.toString(),
                oneDay = planet.oneDayDuration,
                temperature = planet.temperature,
                temperatureNote = planet.temperatureNote,
                additionalInfo = planet.additionalInfo
            )
        }
        Image(
            painter = painterResource(planet.imageRes),
            contentDescription = planet.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .padding(start = 16.dp)
                .size(planetSize)
                .offset(y = (-16).dp)
                .radialGlow(
                    blurRadius = 50.dp,
                    color = planet.shadowColor.copy(alpha = 0.2f),
                )
                .graphicsLayer {
                    alpha = planetAlphaProvider()
                }
        )
    }
}