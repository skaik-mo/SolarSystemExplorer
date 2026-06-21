package com.skaik_mo.tcwc_2.ui.components.card

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.skaik_mo.tcwc_2.ui.theme.colorWhite
import com.skaik_mo.tcwc_2.ui.theme.rubikFontFamily

@Composable
fun InfoCell(
    modifier: Modifier = Modifier,
    iconRes: Int,
    title: String,
    value: String,
    info: String? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.padding(horizontal = 16.dp),
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = colorWhite.copy(0.66f),
            modifier = Modifier
                .size(20.dp)
                .wrapContentSize()
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                fontSize = 12.sp,
                fontFamily = rubikFontFamily,
                fontWeight = FontWeight.Normal,
                letterSpacing = 0.25.sp,
                color = colorWhite.copy(0.66f)
            )
            TemperatureText(
                temperatureValue = value,
                noteText = info,
            )
        }
    }
}