package com.skaik_mo.tcwc_2.ui.components.header

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BoxScope.StartHeaderView(currentProgress: () -> Float) {
    TransitionHeader(
        title = "Earth",
        subtitle = "A tiny blue world drifting \nthrough the endless dark.",
        titleFontSize = 64.sp,
        paddingTop = 96.dp,
        currentProgress = currentProgress,
        transform = { progress, max ->
            val startProgress = (progress / 0.5f).coerceIn(0f, 1f)
            val alpha = (1f - startProgress).coerceIn(0f, 1f)
            val translationY = -startProgress * max
            Pair(alpha, translationY)
        },
    )
}