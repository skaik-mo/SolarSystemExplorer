package com.skaik_mo.tcwc_2.ui.components.header

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.skaik_mo.tcwc_2.ui.theme.colorWhite
import com.skaik_mo.tcwc_2.ui.theme.lilyScriptOneFontFamily
import com.skaik_mo.tcwc_2.ui.theme.rubikFontFamily
import com.skaik_mo.tcwc_2.util.rememberFigmaTextShadow

@Composable
fun BoxScope.TransitionHeader(
    title: String,
    subtitle: String,
    titleFontSize: TextUnit,
    paddingTop: Dp,
    currentProgress: () -> Float,
    onHeightChanged: ((Float) -> Unit)? = null,
    transform: (progress: Float, translationMax: Float) -> Pair<Float, Float>,
) {
    var indicatorHeightPx by remember { mutableFloatStateOf(0f) }
    val density = LocalDensity.current
    val bottomPaddingPx = remember(density) {
        with(density) { paddingTop.toPx() }
    }
    val translationMaxPx = indicatorHeightPx + bottomPaddingPx

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = paddingTop)
            .align(Alignment.TopCenter)
            .onSizeChanged { size ->
                indicatorHeightPx = size.height.toFloat()
                onHeightChanged?.invoke(size.height.toFloat())
            }
            .graphicsLayer {
                val progress = currentProgress()
                val (calcAlpha, calcTranslationY) = transform(progress, translationMaxPx)
                alpha = calcAlpha
                translationY = calcTranslationY
            },
    ) {
        Text(
            text = title,
            fontSize = titleFontSize,
            fontFamily = rubikFontFamily,
            fontWeight = FontWeight.Bold,
            color = colorWhite.copy(alpha = 0.88f),
            letterSpacing = 0.25.sp,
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
            text = subtitle,
            fontSize = 16.sp,
            fontFamily = lilyScriptOneFontFamily,
            fontWeight = FontWeight.Normal,
            color = colorWhite.copy(alpha = 0.8f),
            textAlign = TextAlign.Center,
            letterSpacing = 0.25.sp,
            modifier = Modifier.padding(horizontal = 25.dp)
        )
    }
}