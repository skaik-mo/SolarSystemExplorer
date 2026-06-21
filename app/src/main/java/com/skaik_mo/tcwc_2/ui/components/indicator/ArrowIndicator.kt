package com.skaik_mo.tcwc_2.ui.components.indicator

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp

@Composable
fun ArrowIndicator(
    modifier: Modifier = Modifier,
    painter: Painter,
    contentDescription: String,
    alphaProvider: () -> Float,
) {
    Image(
        painter = painter,
        contentDescription = contentDescription,
        modifier = modifier
            .size(16.dp)
            .graphicsLayer { alpha = alphaProvider() }
    )
}