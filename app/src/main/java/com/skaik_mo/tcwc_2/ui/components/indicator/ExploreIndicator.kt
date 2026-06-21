package com.skaik_mo.tcwc_2.ui.components.indicator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.skaik_mo.tcwc_2.R
import com.skaik_mo.tcwc_2.ui.theme.colorWhite
import com.skaik_mo.tcwc_2.ui.theme.rubikFontFamily
import com.skaik_mo.tcwc_2.util.rememberArrowWaveAlphas
import com.skaik_mo.tcwc_2.util.rememberFigmaTextShadow
import kotlin.math.pow

@Composable
fun BoxScope.ExploreIndicator(currentProgress: () -> Float, modifier: Modifier = Modifier) {
    val paddingBottom = 10.dp
    val density = LocalDensity.current
    var indicatorHeightPx by remember { mutableFloatStateOf(0f) }
    val navBarHeightPx = WindowInsets.navigationBars.getBottom(density).toFloat()
    val bottomPaddingPx = remember(density) {
        with(density) { paddingBottom.toPx() }
    }
    val translationMaxPx = indicatorHeightPx + bottomPaddingPx + navBarHeightPx

    val calculateAlpha = rememberArrowWaveAlphas()


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
            .align(Alignment.BottomCenter)
            .navigationBarsPadding()
            .padding(bottom = paddingBottom)
            .onSizeChanged { size ->
                indicatorHeightPx = size.height.toFloat()
            }
            .graphicsLayer {
                val progress = currentProgress()
                val fastHideSlowAppearProgress = progress.toDouble().pow(0.25).toFloat()
                translationY = fastHideSlowAppearProgress * translationMaxPx
                alpha = if (progress >= 1f) 0f else 1f
            },
    ) {
        ArrowIndicator(
            painter = painterResource(R.drawable.ic_arrow),
            contentDescription = "Arrow High"
        ) { calculateAlpha(2.0f) }
        ArrowIndicator(
            painter = painterResource(R.drawable.ic_arrow),
            contentDescription = "Arrow Medium"
        ) { calculateAlpha(1.0f) }
        ArrowIndicator(
            painter = painterResource(R.drawable.ic_arrow),
            contentDescription = "Arrow Low"
        ) { calculateAlpha(0.0f) }

        Text(
            text = "Swipe up to explore",
            fontSize = 16.sp,
            fontFamily = rubikFontFamily,
            fontWeight = FontWeight.Medium,
            color = colorWhite,
            letterSpacing = 0.25.sp,
            modifier = Modifier.padding(top = 10.dp),
            style = TextStyle(
                shadow = rememberFigmaTextShadow(
                    offsetY = 4.dp,
                    blurRadius = 16.dp,
                    color = colorWhite.copy(0.44f)
                )
            )
        )
    }
}
