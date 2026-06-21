package com.skaik_mo.tcwc_2.ui.components.card

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.skaik_mo.tcwc_2.R
import com.skaik_mo.tcwc_2.ui.theme.colorWhite

@Composable
fun PlanetInfoGrid(
    weight: String,
    oneDay: String,
    temperature: String,
    temperatureNote: String?,
    additionalInfo: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(vertical = 16.dp)
        ) {
            InfoCell(
                iconRes = R.drawable.ic_weight_scale,
                title = "You Would Weigh",
                value = weight,
                modifier = Modifier.weight(1f),
            )

            VerticalLine()

            InfoCell(
                iconRes = R.drawable.ic_sun,
                title = "One Day",
                value = oneDay,
                modifier = Modifier.weight(1f),
            )
        }

        HorizontalLine()

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(vertical = 16.dp)
        ) {
            InfoCell(
                iconRes = R.drawable.ic_temperature,
                title = "Temperature",
                value = temperature,
                info = temperatureNote,
                modifier = Modifier.weight(1f),
            )

            VerticalLine()

            InfoCell(
                iconRes = R.drawable.ic_alert_circle,
                title = "Additional info",
                value = additionalInfo,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun VerticalLine(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .width(0.5.dp)
            .height(30.dp)
            .background(color = colorWhite.copy(0.16f))
    )
}

@Composable
private fun HorizontalLine(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(0.5.dp)
            .fillMaxWidth()
            .background(color = colorWhite.copy(0.16f))
    )
}