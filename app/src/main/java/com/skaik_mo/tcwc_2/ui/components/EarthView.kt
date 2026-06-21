package com.skaik_mo.tcwc_2.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.skaik_mo.tcwc_2.R
import com.skaik_mo.tcwc_2.util.scaleHeight
import com.skaik_mo.tcwc_2.util.scaleWidth

@Composable
fun BoxScope.EarthView(
    currentProgress: () -> Float,
    screenWidth: Dp,
    screenHeight: Dp,
    endHeaderTopPadding: Dp,
    endHeaderHeightPx: Float,
    modifier: Modifier = Modifier
) {

    val startEarthSize =
        scaleWidth(screenWidth = screenWidth, designValuePx = 644f)
    val endEarthSize =
        scaleWidth(screenWidth = screenWidth, designValuePx = 200f).coerceAtMost(200.dp)
    val earthSize = startEarthSize

    val targetScale = endEarthSize.value / startEarthSize.value

    val density = LocalDensity.current
    val endHeaderHeightDp = with(density) { endHeaderHeightPx.toDp() }
    val endHeaderCenterY = endHeaderTopPadding + (endHeaderHeightDp / 2)

    val startEarthY = scaleHeight(280f, screenHeight)
    val endEarthY = endHeaderCenterY - (endEarthSize / 2)

    Box(
        modifier = modifier
            .align(Alignment.TopCenter)
            .requiredSize(earthSize)
            .graphicsLayer {
                val progress = currentProgress()
                alpha = 1.0f - (progress * 0.5f)
                translationY = lerp(startEarthY.toPx(), endEarthY.toPx(), progress)
                scaleX = lerp(1f, targetScale, progress)
                scaleY = lerp(1f, targetScale, progress)
                transformOrigin = TransformOrigin(0.5f, 0f)
            }
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_earth),
            contentDescription = "Earth Globe",
            contentScale = ContentScale.FillHeight,
            modifier = Modifier
                .fillMaxSize()
        )
    }
}
