package com.skaik_mo.tcwc_2.ui.components.header

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp

@Composable
fun BoxScope.EndHeaderView(
    currentProgress: () -> Float,
    onHeightChanged: (Float) -> Unit,
    endHeaderTopPadding: Dp,
) {
    TransitionHeader(
        title = "Our Solar System",
        subtitle = "Earth is only one small part of a much larger story.",
        titleFontSize = 24.sp,
        paddingTop = endHeaderTopPadding,
        currentProgress = currentProgress,
        onHeightChanged = onHeightChanged,
        transform = { progress, max ->
            val endProgress = ((progress - 0.5f) / 0.5f).coerceIn(0f, 1f)
            val alpha = endProgress
            val translationY = -(1f - endProgress) * max
            Pair(alpha, translationY)
        },
    )
}