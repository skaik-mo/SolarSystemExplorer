package com.skaik_mo.tcwc_2.util

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.unit.Velocity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos

@Composable
fun rememberArrowWaveAlphas(): (Float) -> Float {
    val infiniteTransition = rememberInfiniteTransition(label = "ArrowWaveTransition")
    val globalTime by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ArrowClock"
    )
    return remember(infiniteTransition) {
        { targetIndex ->
            val angle = (globalTime - targetIndex) * (2f * PI.toFloat() / 3f)
            val normalizedCos = (cos(angle) + 1f) / 2f
            0.2f + (normalizedCos * 0.8f)
        }
    }
}

@Composable
fun rememberSwipeToExploreConnection(
    progress: Animatable<Float, AnimationVector1D>,
    coroutineScope: CoroutineScope,
    dragRangePx: Float
): NestedScrollConnection {
    return remember(progress, dragRangePx) {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                val delta = available.y
                if (delta < 0f && progress.value < 1f) {
                    val deltaProgress = -delta / dragRangePx
                    val targetProgress = (progress.value + deltaProgress).coerceIn(0f, 1f)
                    coroutineScope.launch { progress.snapTo(targetProgress) }
                    return Offset(0f, delta)
                }
                return Offset.Zero
            }

            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                val delta = available.y
                if (delta > 0f && progress.value > 0f) {
                    val deltaProgress = -delta / dragRangePx
                    val targetProgress = (progress.value + deltaProgress).coerceIn(0f, 1f)
                    coroutineScope.launch { progress.snapTo(targetProgress) }
                    return Offset(0f, delta)
                }
                return Offset.Zero
            }

            override suspend fun onPostFling(consumed: Velocity, available: Velocity): Velocity {
                val targetValue = if (progress.value > 0.5f) 1f else 0f
                progress.animateTo(targetValue, tween(350))
                return super.onPostFling(consumed, available)
            }
        }
    }
}
