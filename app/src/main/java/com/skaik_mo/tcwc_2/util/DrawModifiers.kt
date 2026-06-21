package com.skaik_mo.tcwc_2.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun rememberFigmaTextShadow(
    color: Color,
    offsetX: Dp = 0.dp,
    offsetY: Dp = 0.dp,
    blurRadius: Dp = 0.dp,
): Shadow {
    val density = LocalDensity.current
    return remember(density) {
        Shadow(
            color = color,
            offset = Offset(
                x = with(density) { offsetX.toPx() },
                y = with(density) { offsetY.toPx() }
            ),
            blurRadius = with(density) { blurRadius.toPx() }
        )
    }
}

fun Modifier.radialGlow(
    color: Color,
    offsetX: Dp = 0.dp,
    offsetY: Dp = 0.dp,
    blurRadius: Dp = 10.dp
) = this.drawBehind {
    val offsetXPx = offsetX.toPx()
    val offsetYPx = offsetY.toPx()
    val blurPx = blurRadius.toPx()

    val glowRadius = (size.width / 2) + blurPx

    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(color, Color.Transparent),
            center = Offset((size.width / 2) + offsetXPx, (size.height / 2) + offsetYPx),
            radius = glowRadius
        ),
        radius = glowRadius
    )
}