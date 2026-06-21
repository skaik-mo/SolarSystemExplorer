package com.skaik_mo.tcwc_2.util

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

fun Modifier.swipeToExploreGesture(
    progress: Animatable<Float, AnimationVector1D>,
    coroutineScope: CoroutineScope,
    dragRangePx: Float
) = this.pointerInput(Unit) {
    detectDragGestures(
        onDragEnd = {
            coroutineScope.launch {
                val targetValue = if (progress.value > 0.5f) 1f else 0f
                progress.animateTo(
                    targetValue = targetValue,
                    animationSpec = tween(durationMillis = 350)
                )
            }
        },
        onDragCancel = {
            coroutineScope.launch {
                val targetValue = if (progress.value > 0.5f) 1f else 0f
                progress.animateTo(
                    targetValue = targetValue,
                    animationSpec = tween(durationMillis = 350)
                )
            }
        },
        onDrag = { change, dragAmount ->
            change.consume()
            val deltaProgress = -dragAmount.y / dragRangePx
            val targetProgress = (progress.value + deltaProgress).coerceIn(0f, 1f)
            coroutineScope.launch {
                progress.snapTo(targetProgress)
            }
        }
    )
}