package com.skaik_mo.tcwc_2.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.absoluteValue

@Stable
class CardSliderMetrics(
    val contentPaddingTopPx: Float,
    val stackStepPx: Float,
    val spacingPx: Float,
    val targetCardsYPx: Float,
    val screenHeightPx: Float,
    val dynamicStridePx: Float
)

@Composable
fun rememberCardSliderMetrics(
    screenHeight: Dp,
    screenWidth: Dp,
    endHeaderHeightPx: Float,
    endHeaderTopPadding: Dp,
    measuredCardHeightPx: Float
): CardSliderMetrics {
    val density = LocalDensity.current
    val offsetY = remember { -(40).dp }

    return remember(
        density,
        screenHeight,
        screenWidth,
        endHeaderHeightPx,
        endHeaderTopPadding,
        measuredCardHeightPx
    ) {
        val contentPaddingTopPx = with(density) { (offsetY.value.absoluteValue + 24).dp.toPx() }
        val stackSpace = scaleHeight(screenHeight = screenHeight, designValuePx = 14f)
        val stackStepPx = with(density) { stackSpace.toPx() }
        val cardSpace = scaleHeight(screenHeight = screenHeight, designValuePx = 24f)
        val spacingPx = with(density) { cardSpace.toPx() }

        val dynamicStridePx = if (measuredCardHeightPx > 0f) {
            measuredCardHeightPx + spacingPx
        } else {
            spacingPx
        }

        val endHeaderHeightDp = with(density) { endHeaderHeightPx.toDp() }
        val endHeaderCenterY = endHeaderTopPadding + (endHeaderHeightDp / 2)
        val endEarthSize =
            scaleWidth(screenWidth = screenWidth, designValuePx = 200f).coerceAtMost(180.dp)
        val visualEarthBottom = endHeaderCenterY + (endEarthSize / 2)
        val spaceBetweenEarthAndCards =
            scaleHeight(screenHeight = screenHeight, designValuePx = 55f)
        val targetCardsY = visualEarthBottom + spaceBetweenEarthAndCards
        val targetCardsYPx = with(density) { targetCardsY.toPx() }

        val screenHeightPx = with(density) { screenHeight.toPx() }

        CardSliderMetrics(
            contentPaddingTopPx = contentPaddingTopPx,
            stackStepPx = stackStepPx,
            spacingPx = spacingPx,
            targetCardsYPx = targetCardsYPx,
            screenHeightPx = screenHeightPx,
            dynamicStridePx = dynamicStridePx
        )
    }
}
