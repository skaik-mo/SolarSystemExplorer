package com.skaik_mo.tcwc_2.util

import androidx.compose.ui.unit.Dp

fun scaleWidth(designValuePx: Float, screenWidth: Dp): Dp {
    val designBaseWidth = 360f
    return screenWidth * (designValuePx / designBaseWidth)
}

fun scaleHeight(designValuePx: Float, screenHeight: Dp): Dp {
    val designBaseHeight = 800f
    return screenHeight * (designValuePx / designBaseHeight)
}