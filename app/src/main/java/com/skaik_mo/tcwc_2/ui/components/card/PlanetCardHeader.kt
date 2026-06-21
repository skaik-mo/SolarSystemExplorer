package com.skaik_mo.tcwc_2.ui.components.card

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.skaik_mo.tcwc_2.ui.theme.colorWhite
import com.skaik_mo.tcwc_2.ui.theme.rubikFontFamily
import com.skaik_mo.tcwc_2.util.rememberFigmaTextShadow

@Composable
fun PlanetCardHeader(
    planetName: String,
    tagline: String,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 120.dp)
    ) {
        Text(
            text = planetName,
            fontSize = 24.sp,
            fontFamily = rubikFontFamily,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.25.sp,
            color = colorWhite,
            style = TextStyle(
                shadow = rememberFigmaTextShadow(
                    offsetX = (-4).dp,
                    offsetY = 4.dp,
                    blurRadius = 12.dp,
                    color = colorWhite.copy(0.16f)
                )
            )
        )
        Text(
            text = tagline,
            fontSize = 15.sp,
            fontFamily = rubikFontFamily,
            fontWeight = FontWeight.Normal,
            letterSpacing = 0.25.sp,
            color = colorWhite.copy(alpha = 0.6f),
            style = TextStyle(
                shadow = rememberFigmaTextShadow(
                    offsetX = (-4).dp,
                    offsetY = 4.dp,
                    blurRadius = 12.dp,
                    color = colorWhite.copy(0.16f)
                )
            )
        )
    }
}