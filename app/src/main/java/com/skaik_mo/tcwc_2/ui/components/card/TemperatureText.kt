package com.skaik_mo.tcwc_2.ui.components.card

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp
import com.skaik_mo.tcwc_2.ui.theme.colorWhite
import com.skaik_mo.tcwc_2.ui.theme.rubikFontFamily

@Composable
fun TemperatureText(
    temperatureValue: String,
    noteText: String?,
    fontFamily: FontFamily = rubikFontFamily,
) {
    val annotatedString = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                color = colorWhite.copy(alpha = 0.88f),
                fontSize = 12.sp,
                fontFamily = fontFamily,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.25.sp
            )
        ) {
            append(temperatureValue)
        }
        if (noteText.isNullOrBlank().not()) {
            withStyle(
                style = SpanStyle(
                    color = colorWhite.copy(alpha = 0.88f),
                    fontSize = 12.sp,
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.25.sp
                )
            ) {
                append(", ")
            }
            withStyle(
                style = SpanStyle(
                    color = colorWhite.copy(alpha = 0.66f),
                    fontSize = 10.sp,
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.25.sp
                )
            ) {
                append(noteText)
            }
        }
    }
    Text(
        text = annotatedString,
    )
}