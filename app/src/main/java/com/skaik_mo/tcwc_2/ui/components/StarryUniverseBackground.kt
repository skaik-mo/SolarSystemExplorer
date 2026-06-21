package com.skaik_mo.tcwc_2.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.util.lerp
import com.skaik_mo.tcwc_2.R
import com.skaik_mo.tcwc_2.ui.theme.colorTransparent
import com.skaik_mo.tcwc_2.ui.theme.color_020D3C
import com.skaik_mo.tcwc_2.ui.theme.color_030712
import com.skaik_mo.tcwc_2.ui.theme.color_060816
import com.skaik_mo.tcwc_2.ui.theme.color_0F172A
import com.skaik_mo.tcwc_2.ui.theme.color_1E1B4B

@Composable
fun StarryUniverseBackground(currentProgress: () -> Float, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .drawBehind {
                val progress = currentProgress()
                val color1 = lerp(colorTransparent, color_1E1B4B, progress)
                val color2 =
                    lerp(color_060816, lerp(color_1E1B4B, color_0F172A, 0.5f), progress)
                val color3 = color_0F172A
                val color4 = lerp(color_020D3C, color_030712, progress)
                val offset3: Float = lerp(0.43f, 0.50f, progress)

                drawRect(
                    brush = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.00f to color1,
                            0.25f to color2,
                            offset3 to color3,
                            1.00f to color4
                        )
                    )
                )
            }
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_stars),
            contentDescription = "Stars",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

