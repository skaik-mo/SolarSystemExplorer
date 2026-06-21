package com.skaik_mo.tcwc_2.ui.components.card

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.skaik_mo.tcwc_2.data.mockPlanets
import com.skaik_mo.tcwc_2.model.Planet
import com.skaik_mo.tcwc_2.util.rememberCardSliderMetrics

@Composable
fun CardSlider(
    screenHeight: Dp,
    screenWidth: Dp,
    endHeaderHeightPx: Float,
    endHeaderTopPadding: Dp,
    progressProvider: () -> Float,
    modifier: Modifier = Modifier,
    planets: List<Planet> = mockPlanets
) {
    val scrollState = rememberScrollState()
    var measuredCardHeightPx by remember { mutableFloatStateOf(0f) }
    val metrics = rememberCardSliderMetrics(
        screenHeight = screenHeight,
        screenWidth = screenWidth,
        endHeaderHeightPx = endHeaderHeightPx,
        endHeaderTopPadding = endHeaderTopPadding,
        measuredCardHeightPx = measuredCardHeightPx
    )

    Layout(
        content = {
            planets.forEachIndexed { index, planet ->
                val bgAlphaProvider = {
                    val startOffset = index * metrics.dynamicStridePx
                    val endOffset = metrics.contentPaddingTopPx + (index * metrics.stackStepPx)
                    val collapseDistance = startOffset - endOffset

                    val moveProgress = if (collapseDistance > 0f) {
                        (scrollState.value.toFloat() / collapseDistance).coerceIn(0f, 1f)
                    } else {
                        0f
                    }
                    lerp(0.8f, 1.0f, moveProgress)
                }

                val planetAlphaProvider = {
                    val nextIndex = index + 1
                    val isLastCard = index == planets.lastIndex

                    if (isLastCard) {
                        1f
                    } else {
                        val nextRelativeOffset =
                            (nextIndex * metrics.dynamicStridePx) - scrollState.value
                        val nextStackY =
                            metrics.contentPaddingTopPx + (nextIndex * metrics.stackStepPx)
                        val activeCardHeightPx =
                            if (measuredCardHeightPx > 0f) measuredCardHeightPx else 1f

                        val nextCollapseFraction = if (nextRelativeOffset < nextStackY) {
                            ((nextStackY - nextRelativeOffset) / activeCardHeightPx).coerceIn(
                                0f,
                                1f
                            )
                        } else {
                            0f
                        }
                        lerp(1f, 0.35f, nextCollapseFraction)
                    }
                }

                PlanetCard(
                    planet = planet,
                    backgroundAlphaProvider = bgAlphaProvider,
                    planetAlphaProvider = planetAlphaProvider,
                    modifier = Modifier.padding(start = 20.dp, end = 12.dp)
                )
            }
        },
        modifier = modifier
            .fillMaxSize()
            .offset(y = -(40).dp)
            .offset {
                val currentYPx =
                    lerp(metrics.screenHeightPx, metrics.targetCardsYPx, progressProvider())
                IntOffset(0, currentYPx.toInt())
            }
            .graphicsLayer {
                alpha = progressProvider()
            }
            .verticalScroll(scrollState)
    ) { measurables, constraints ->
        val placeables = measurables.map { measurable ->
            measurable.measure(constraints.copy(minHeight = 0))
        }

        var currentHeight = metrics.contentPaddingTopPx.toInt()
        val nativeTops = IntArray(placeables.size)
        placeables.forEachIndexed { index, placeable ->
            nativeTops[index] = currentHeight
            currentHeight += placeable.height + metrics.spacingPx.toInt()

            if (index == 0 && measuredCardHeightPx == 0f) {
                measuredCardHeightPx = placeable.height.toFloat()
            }
        }
        val lastCardTop = nativeTops.lastOrNull() ?: 0
        val targetLayoutHeight = maxOf(currentHeight, lastCardTop + metrics.screenHeightPx.toInt())

        layout(constraints.maxWidth, targetLayoutHeight) {
            placeables.forEachIndexed { index, placeable ->
                val nativeTop = nativeTops[index]
                val relativeOffset = nativeTop - scrollState.value
                val stackY = metrics.contentPaddingTopPx + (index * metrics.stackStepPx)

                val yPosition = if (relativeOffset < stackY) {
                    (scrollState.value + stackY).toInt()
                } else {
                    nativeTop
                }

                placeable.placeWithLayer(
                    x = 0,
                    y = yPosition,
                    layerBlock = {
                        scaleX = 1f
                        scaleY = 1f
                        alpha = 1f
                    }
                )
            }
        }
    }
}