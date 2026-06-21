package com.skaik_mo.tcwc_2.ui.screen

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.skaik_mo.tcwc_2.ui.components.EarthView
import com.skaik_mo.tcwc_2.ui.components.StarryUniverseBackground
import com.skaik_mo.tcwc_2.ui.components.card.CardSlider
import com.skaik_mo.tcwc_2.ui.components.header.EndHeaderView
import com.skaik_mo.tcwc_2.ui.components.header.StartHeaderView
import com.skaik_mo.tcwc_2.ui.components.indicator.ExploreIndicator
import com.skaik_mo.tcwc_2.ui.theme.color_0D0608
import com.skaik_mo.tcwc_2.util.rememberSwipeToExploreConnection
import com.skaik_mo.tcwc_2.util.scaleHeight
import com.skaik_mo.tcwc_2.util.swipeToExploreGesture

@Composable
fun SolarSystemExplorer(modifier: Modifier = Modifier) {
    val coroutineScope = rememberCoroutineScope()
    val progress = remember { Animatable(0f) }
    val dragRangePx = 800f // Swipe threshold distance

    val density = LocalDensity.current
    val defaultHeaderHeightPx = remember(density) {
        with(density) { 80.dp.toPx() }
    }
    var endHeaderHeightPx by remember { mutableFloatStateOf(defaultHeaderHeightPx) }

    val nestedScrollConnection = rememberSwipeToExploreConnection(
        progress = progress,
        coroutineScope = coroutineScope,
        dragRangePx = dragRangePx
    )

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(color = color_0D0608)
            .nestedScroll(nestedScrollConnection)
            .swipeToExploreGesture(progress, coroutineScope, dragRangePx)
    ) {
        val screenWidth = this.maxWidth
        val screenHeight = this.maxHeight
        val endHeaderTopPadding = scaleHeight(screenHeight = screenHeight, designValuePx = 138f)

        StarryUniverseBackground(currentProgress = { progress.value })

        Box(modifier = Modifier.fillMaxSize()) {

            EarthView(
                currentProgress = { progress.value },
                screenWidth = screenWidth,
                screenHeight = screenHeight,
                endHeaderHeightPx = endHeaderHeightPx,
                endHeaderTopPadding = endHeaderTopPadding,
            )

            StartHeaderView(currentProgress = { progress.value })

            EndHeaderView(
                currentProgress = { progress.value },
                onHeightChanged = { endHeaderHeightPx = it },
                endHeaderTopPadding = endHeaderTopPadding,
            )

            ExploreIndicator(currentProgress = { progress.value })

            CardSlider(
                screenHeight = screenHeight,
                screenWidth = screenWidth,
                endHeaderHeightPx = endHeaderHeightPx,
                endHeaderTopPadding = endHeaderTopPadding,
                progressProvider = { progress.value }
            )
        }
    }
}
