package com.skaik_mo.tcwc_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.absoluteValue
import kotlin.math.cos
import kotlin.math.pow

// region Helper
@Stable
class CardSliderMetrics(
    val contentPaddingTopPx: Float,
    val stackStepPx: Float,
    val spacingPx: Float,
    val targetCardsYPx: Float,
    val screenHeightPx: Float,
    val dynamicStridePx: Float
)

@Composable
fun rememberCardSliderMetrics(
    screenHeight: Dp,
    screenWidth: Dp,
    endHeaderHeightPx: Float,
    endHeaderTopPadding: Dp,
    measuredCardHeightPx: Float
): CardSliderMetrics {
    val density = LocalDensity.current
    val offsetY = remember { -(40).dp }

    return remember(
        density,
        screenHeight,
        screenWidth,
        endHeaderHeightPx,
        endHeaderTopPadding,
        measuredCardHeightPx
    ) {
        val contentPaddingTopPx = with(density) { (offsetY.value.absoluteValue + 24).dp.toPx() }
        val stackSpace = scaleHeight(screenHeight = screenHeight, designValuePx = 14f)
        val stackStepPx = with(density) { stackSpace.toPx() }
        val cardSpace = scaleHeight(screenHeight = screenHeight, designValuePx = 24f)
        val spacingPx = with(density) { cardSpace.toPx() }

        val dynamicStridePx = if (measuredCardHeightPx > 0f) {
            measuredCardHeightPx + spacingPx
        } else {
            spacingPx
        }

        val endHeaderHeightDp = with(density) { endHeaderHeightPx.toDp() }
        val endHeaderCenterY = endHeaderTopPadding + (endHeaderHeightDp / 2)
        val endEarthSize =
            scaleWidth(screenWidth = screenWidth, designValuePx = 200f).coerceAtMost(180.dp)
        val visualEarthBottom = endHeaderCenterY + (endEarthSize / 2)
        val spaceBetweenEarthAndCards =
            scaleHeight(screenHeight = screenHeight, designValuePx = 55f)
        val targetCardsY = visualEarthBottom + spaceBetweenEarthAndCards
        val targetCardsYPx = with(density) { targetCardsY.toPx() }

        val screenHeightPx = with(density) { screenHeight.toPx() }

        CardSliderMetrics(
            contentPaddingTopPx = contentPaddingTopPx,
            stackStepPx = stackStepPx,
            spacingPx = spacingPx,
            targetCardsYPx = targetCardsYPx,
            screenHeightPx = screenHeightPx,
            dynamicStridePx = dynamicStridePx
        )
    }
}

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

            override suspend fun onPreFling(available: Velocity): Velocity {
                if (progress.value > 0f && progress.value < 1f) {
                    val targetValue = if (progress.value > 0.5f) 1f else 0f
                    coroutineScope.launch {
                        progress.animateTo(
                            targetValue = targetValue,
                            animationSpec = tween(durationMillis = 350)
                        )
                    }
                    return available
                }
                return Velocity.Zero
            }
        }
    }
}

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
// endregion

// region Drop Shadow Modifier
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
// endregion

// region Region Properties
private val rubikFontFamily = FontFamily(
    Font(R.font.rubik_regular, FontWeight.Normal),
    Font(R.font.rubik_medium, FontWeight.Medium),
    Font(R.font.rubik_bold, FontWeight.Bold)
)
private val lilyScriptOneFontFamily = FontFamily(
    Font(R.font.lily_script_one_regular, FontWeight.Normal),
)
private val colorWhite = Color.White
// endregion

// region Region Model & Mock Data
data class Planet(
    val imageRes: Int,
    val name: String,
    val tagline: String,
    val weightOnPlanet: WeightRange,
    val oneDayDuration: String,
    val temperature: String,
    val temperatureNote: String? = null,
    val additionalInfo: String,
    val shadowColor: Color
)

data class WeightRange(
    val minKg: Int,
    val maxKg: Int
) {
    override fun toString(): String = "${minKg}kg → ${maxKg}kg"
}

val mockPlanets: List<Planet> = listOf(
    Planet(
        imageRes = R.drawable.img_saturn,
        name = "Saturn",
        tagline = "The Ring Master",
        weightOnPlanet = WeightRange(70, 74),
        oneDayDuration = "10.7 Hours",
        temperature = "-178°C",
        temperatureNote = "Bring a jacket",
        additionalInfo = "Lighter than water",
        shadowColor = Color(0xFFAB4F20)
    ),
    Planet(
        imageRes = R.drawable.img_mars,
        name = "Mars",
        tagline = "The Next Colony",
        weightOnPlanet = WeightRange(70, 27),
        oneDayDuration = "24.6 Hours",
        temperature = "-65°C",
        temperatureNote = "Bring a jacket",
        additionalInfo = "Red Dust Storms",
        shadowColor = Color(0xFFFF844E)
    ),
    Planet(
        imageRes = R.drawable.img_mercury,
        name = "Mercury",
        tagline = "The Fastest Planet",
        weightOnPlanet = WeightRange(70, 26),
        oneDayDuration = "1,408 Hours",
        temperature = "167°C",
        temperatureNote = null,
        additionalInfo = "Birthday every 88 days",
        shadowColor = Color(0xFF095B91)
    ),
    Planet(
        imageRes = R.drawable.img_venus,
        name = "Venus",
        tagline = "The Toxic Beauty",
        weightOnPlanet = WeightRange(70, 63),
        oneDayDuration = "243 Days",
        temperature = "465°C",
        temperatureNote = null,
        additionalInfo = "Sun rises from West",
        shadowColor = Color(0xFFC69E4A)
    ),
    Planet(
        imageRes = R.drawable.img_jupiter,
        name = "Jupiter",
        tagline = "The Heavy Giant",
        weightOnPlanet = WeightRange(70, 177),
        oneDayDuration = "9.9 Hours",
        temperature = "-110°C",
        temperatureNote = "Bring a jacket",
        additionalInfo = "Has 95 Moons",
        shadowColor = Color(0xFFFF8332)
    ),
    Planet(
        imageRes = R.drawable.img_uranus,
        name = "Uranus",
        tagline = "The Lazy Iceberg",
        weightOnPlanet = WeightRange(70, 62),
        oneDayDuration = "17 Hours",
        temperature = "-224°C",
        temperatureNote = "Bring 3 jackets",
        additionalInfo = "Diamond Shower",
        shadowColor = Color(0xFF31CFDB)
    ),
    Planet(
        imageRes = R.drawable.img_neptune,
        name = "Neptune",
        tagline = "The Windy World",
        weightOnPlanet = WeightRange(70, 79),
        oneDayDuration = "16 Hours",
        temperature = "-214°C",
        temperatureNote = "Bring 3 jackets",
        additionalInfo = "Wind faster than Sound",
        shadowColor = Color(0xFF2CA6DB)
    )
)
// endregion

@Stable
private fun scaleWidth(designValuePx: Float, screenWidth: Dp): Dp {
    val designBaseWidth = 360f
    return screenWidth * (designValuePx / designBaseWidth)
}

@Stable
private fun scaleHeight(designValuePx: Float, screenHeight: Dp): Dp {
    val designBaseHeight = 800f
    return screenHeight * (designValuePx / designBaseHeight)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.dark(
                android.graphics.Color.TRANSPARENT
            )
        )
        setContent {
            SolarSystemExplorer()
        }
    }
}

@Composable
private fun SolarSystemExplorer(modifier: Modifier = Modifier) {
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
            .background(color = Color(0xFF0D0608))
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

@Composable
private fun StarryUniverseBackground(currentProgress: () -> Float, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .drawBehind {
                val color_1E1B4B = Color(0xFF1E1B4B)
                val color_0F172A = Color(0xFF0F172A)
                val progress = currentProgress()
                val color1 = lerp(Color(0x00000000), color_1E1B4B, progress)
                val color2 =
                    lerp(Color(0xFF060816), lerp(color_1E1B4B, color_0F172A, 0.5f), progress)
                val color3 = color_0F172A
                val color4 = lerp(Color(0xFF020D3C), Color(0xFF030712), progress)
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
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )
    }
}


@Composable
private fun BoxScope.EarthView(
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

// region Region HeaderView
@Composable
private fun BoxScope.StartHeaderView(currentProgress: () -> Float) {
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

@Composable
private fun BoxScope.EndHeaderView(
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

@Composable
private fun BoxScope.TransitionHeader(
    title: String,
    subtitle: String,
    titleFontSize: TextUnit,
    paddingTop: Dp,
    currentProgress: () -> Float,
    onHeightChanged: ((Float) -> Unit)? = null,
    transform: (progress: Float, translationMax: Float) -> Pair<Float, Float>,
) {
    var indicatorHeightPx by remember { mutableFloatStateOf(0f) }
    val density = LocalDensity.current
    val bottomPaddingPx = remember(density) {
        with(density) { paddingTop.toPx() }
    }
    val translationMaxPx = indicatorHeightPx + bottomPaddingPx

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = paddingTop)
            .align(Alignment.TopCenter)
            .onSizeChanged { size ->
                indicatorHeightPx = size.height.toFloat()
                onHeightChanged?.invoke(size.height.toFloat())
            }
            .graphicsLayer {
                val progress = currentProgress()
                val (calcAlpha, calcTranslationY) = transform(progress, translationMaxPx)
                alpha = calcAlpha
                translationY = calcTranslationY
            },
    ) {
        Text(
            text = title,
            fontSize = titleFontSize,
            fontFamily = rubikFontFamily,
            fontWeight = FontWeight.Bold,
            color = colorWhite.copy(alpha = 0.88f),
            letterSpacing = 0.25.sp,
            style = TextStyle(
                shadow = rememberFigmaTextShadow(
                    offsetX = (-4).dp,
                    offsetY = 4.dp,
                    blurRadius = 12.dp,
                    color = colorWhite.copy(0.16f)
                )
            )
        )
        Text(
            text = subtitle,
            fontSize = 16.sp,
            fontFamily = lilyScriptOneFontFamily,
            fontWeight = FontWeight.Normal,
            color = colorWhite.copy(alpha = 0.8f),
            textAlign = TextAlign.Center,
            letterSpacing = 0.25.sp,
            modifier = Modifier.padding(horizontal = 25.dp)
        )
    }
}
// endregion

// region Region Explore Indicator
@Composable
private fun BoxScope.ExploreIndicator(currentProgress: () -> Float, modifier: Modifier = Modifier) {
    val paddingBottom = 10.dp
    val density = LocalDensity.current
    var indicatorHeightPx by remember { mutableFloatStateOf(0f) }
    val navBarHeightPx = WindowInsets.navigationBars.getBottom(density).toFloat()
    val bottomPaddingPx = remember(density) {
        with(density) { paddingBottom.toPx() }
    }
    val translationMaxPx = indicatorHeightPx + bottomPaddingPx + navBarHeightPx

    val calculateAlpha = rememberArrowWaveAlphas()


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
            .align(Alignment.BottomCenter)
            .navigationBarsPadding()
            .padding(bottom = paddingBottom)
            .onSizeChanged { size ->
                indicatorHeightPx = size.height.toFloat()
            }
            .graphicsLayer {
                val progress = currentProgress()
                val fastHideSlowAppearProgress = progress.toDouble().pow(0.25).toFloat()
                translationY = fastHideSlowAppearProgress * translationMaxPx
                alpha = if (progress >= 1f) 0f else 1f
            },
    ) {
        ArrowIndicator(
            painter = painterResource(R.drawable.ic_arrow),
            contentDescription = "Arrow High"
        ) { calculateAlpha(2.0f) }
        ArrowIndicator(
            painter = painterResource(R.drawable.ic_arrow),
            contentDescription = "Arrow Medium"
        ) { calculateAlpha(1.0f) }
        ArrowIndicator(
            painter = painterResource(R.drawable.ic_arrow),
            contentDescription = "Arrow Low"
        ) { calculateAlpha(0.0f) }

        Text(
            text = "Swipe up to explore",
            fontSize = 16.sp,
            fontFamily = rubikFontFamily,
            fontWeight = FontWeight.Medium,
            color = colorWhite,
            letterSpacing = 0.25.sp,
            modifier = Modifier.padding(top = 10.dp),
            style = TextStyle(
                shadow = rememberFigmaTextShadow(
                    offsetY = 4.dp,
                    blurRadius = 16.dp,
                    color = colorWhite.copy(0.44f)
                )
            )
        )
    }
}

@Composable
private fun ArrowIndicator(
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
// endregion

// region Region PlanetCard
@Composable
fun CardSlider(
    screenHeight: Dp,
    screenWidth: Dp,
    endHeaderHeightPx: Float,
    endHeaderTopPadding: Dp,
    progressProvider: () -> Float,
    modifier: Modifier = Modifier,
    planets: List<Planet> = mockPlanets
) {
    val scrollState = rememberScrollState()
    var measuredCardHeightPx by remember { mutableFloatStateOf(0f) }
    val metrics = rememberCardSliderMetrics(
        screenHeight = screenHeight,
        screenWidth = screenWidth,
        endHeaderHeightPx = endHeaderHeightPx,
        endHeaderTopPadding = endHeaderTopPadding,
        measuredCardHeightPx = measuredCardHeightPx
    )

    Layout(
        content = {
            planets.forEachIndexed { index, planet ->
                val bgAlphaProvider = {
                    val startOffset = index * metrics.dynamicStridePx
                    val endOffset = metrics.contentPaddingTopPx + (index * metrics.stackStepPx)
                    val collapseDistance = startOffset - endOffset

                    val moveProgress = if (collapseDistance > 0f) {
                        (scrollState.value.toFloat() / collapseDistance).coerceIn(0f, 1f)
                    } else {
                        0f
                    }
                    lerp(0.8f, 1.0f, moveProgress)
                }

                val planetAlphaProvider = {
                    val nextIndex = index + 1
                    val isLastCard = index == planets.lastIndex

                    if (isLastCard) {
                        1f // The leading active planet never fades
                    } else {
                        val nextRelativeOffset =
                            (nextIndex * metrics.dynamicStridePx) - scrollState.value
                        val nextStackY =
                            metrics.contentPaddingTopPx + (nextIndex * metrics.stackStepPx)
                        val activeCardHeightPx =
                            if (measuredCardHeightPx > 0f) measuredCardHeightPx else 1f

                        val nextCollapseFraction = if (nextRelativeOffset < nextStackY) {
                            ((nextStackY - nextRelativeOffset) / activeCardHeightPx).coerceIn(
                                0f,
                                1f
                            )
                        } else {
                            0f
                        }
                        // Smoothly fades the underlying planet to 35% as the card on top of it settles
                        lerp(1f, 0.35f, nextCollapseFraction)
                    }
                }

                PlanetCard(
                    planet = planet,
                    index = index,
                    backgroundAlphaProvider = bgAlphaProvider,
                    planetAlphaProvider = planetAlphaProvider,
                    modifier = Modifier.padding(start = 20.dp, end = 12.dp)
                )
            }
        },
        modifier = modifier
            .fillMaxSize()
            .offset(y = -(40).dp)
            .offset {
                val currentYPx =
                    lerp(metrics.screenHeightPx, metrics.targetCardsYPx, progressProvider())
                IntOffset(0, currentYPx.toInt())
            }
            .graphicsLayer {
                alpha = progressProvider()
            }
            .verticalScroll(scrollState)
    ) { measurables, constraints ->
        val placeables = measurables.map { measurable ->
            measurable.measure(constraints.copy(minHeight = 0))
        }

        var currentHeight = metrics.contentPaddingTopPx.toInt()
        val nativeTops = IntArray(placeables.size)
        placeables.forEachIndexed { index, placeable ->
            nativeTops[index] = currentHeight
            currentHeight += placeable.height + metrics.spacingPx.toInt()

            if (index == 0 && measuredCardHeightPx == 0f) {
                measuredCardHeightPx = placeable.height.toFloat()
            }
        }
        val lastCardTop = nativeTops.lastOrNull() ?: 0
        val targetLayoutHeight = maxOf(currentHeight, lastCardTop + metrics.screenHeightPx.toInt())

        layout(constraints.maxWidth, targetLayoutHeight) {
            placeables.forEachIndexed { index, placeable ->
                val nativeTop = nativeTops[index]
                val relativeOffset = nativeTop - scrollState.value
                val stackY = metrics.contentPaddingTopPx + (index * metrics.stackStepPx)

                val yPosition = if (relativeOffset < stackY) {
                    (scrollState.value + stackY).toInt()
                } else {
                    nativeTop
                }

                placeable.placeWithLayer(
                    x = 0,
                    y = yPosition,
                    layerBlock = {
                        scaleX = 1f
                        scaleY = 1f
                        alpha = 1f
                    }
                )
            }
        }
    }
}

@Composable
fun PlanetCard(
    planet: Planet,
    index: Int,
    backgroundAlphaProvider: () -> Float,
    planetAlphaProvider: () -> Float,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(Unit) {
        val staggerDelay = minOf(index * 80, 400)
        delay(staggerDelay.toLong())
    }

    val planetSize = 120.dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = 16.dp)
                .drawBehind {
                    drawRoundRect(
                        color = Color(0xFF0B1223).copy(alpha = backgroundAlphaProvider()),
                        cornerRadius = CornerRadius(20.dp.toPx())
                    )
                }
                .border(
                    width = 0.5.dp,
                    color = Color(0xFF2F2E2E),
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(horizontal = 20.dp)
                .padding(top = 16.dp, bottom = 4.dp)
        ) {
            PlanetCardHeader(planetName = planet.name, tagline = planet.tagline)
            PlanetInfoGrid(
                weight = planet.weightOnPlanet.toString(),
                oneDay = planet.oneDayDuration,
                temperature = planet.temperature,
                temperatureNote = planet.temperatureNote,
                additionalInfo = planet.additionalInfo
            )
        }
        Image(
            painter = painterResource(planet.imageRes),
            contentDescription = planet.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .padding(start = 16.dp)
                .size(planetSize)
                .offset(y = (-16).dp)
                .radialGlow(
                    blurRadius = 50.dp,
                    color = planet.shadowColor.copy(alpha = 0.2f),
                )
                .graphicsLayer {
                    alpha = planetAlphaProvider()
                }
        )
    }
}

@Composable
private fun PlanetCardHeader(
    planetName: String,
    tagline: String,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 120.dp)
    ) {
        Text(
            text = planetName,
            fontSize = 24.sp,
            fontFamily = rubikFontFamily,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.25.sp,
            color = Color.White,
            style = TextStyle(
                shadow = rememberFigmaTextShadow(
                    offsetX = (-4).dp,
                    offsetY = 4.dp,
                    blurRadius = 12.dp,
                    color = colorWhite.copy(0.16f)
                )
            )
        )
        Text(
            text = tagline,
            fontSize = 15.sp,
            fontFamily = rubikFontFamily,
            fontWeight = FontWeight.Normal,
            letterSpacing = 0.25.sp,
            color = Color.White.copy(alpha = 0.6f),
            style = TextStyle(
                shadow = rememberFigmaTextShadow(
                    offsetX = (-4).dp,
                    offsetY = 4.dp,
                    blurRadius = 12.dp,
                    color = colorWhite.copy(0.16f)
                )
            )
        )
    }
}

@Composable
fun PlanetInfoGrid(
    weight: String,
    oneDay: String,
    temperature: String,
    temperatureNote: String?,
    additionalInfo: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(vertical = 16.dp)
        ) {
            InfoCell(
                iconRes = R.drawable.ic_weight_scale,
                title = "You Would Weigh",
                value = weight,
                modifier = Modifier.weight(1f),
            )

            VerticalLine()

            InfoCell(
                iconRes = R.drawable.ic_sun,
                title = "One Day",
                value = oneDay,
                modifier = Modifier.weight(1f),
            )
        }

        HorizontalLine()

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(vertical = 16.dp)
        ) {
            InfoCell(
                iconRes = R.drawable.ic_temperature,
                title = "Temperature",
                value = temperature,
                info = temperatureNote,
                modifier = Modifier.weight(1f),
            )

            VerticalLine()

            InfoCell(
                iconRes = R.drawable.ic_alert_circle,
                title = "Additional info",
                value = additionalInfo,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun HorizontalLine(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(0.5.dp)
            .fillMaxWidth()
            .background(color = colorWhite.copy(0.16f))
    )
}

@Composable
private fun VerticalLine(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .width(0.5.dp)
            .height(30.dp)
            .background(color = colorWhite.copy(0.16f))
    )
}

@Composable
fun InfoCell(
    modifier: Modifier = Modifier,
    iconRes: Int,
    title: String,
    value: String,
    info: String? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.padding(horizontal = 16.dp),
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = colorWhite.copy(0.66f),
            modifier = Modifier
                .size(20.dp)
                .wrapContentSize()
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                fontSize = 12.sp,
                fontFamily = rubikFontFamily,
                fontWeight = FontWeight.Normal,
                letterSpacing = 0.25.sp,
                color = colorWhite.copy(0.66f)
            )
            TemperatureText(
                temperatureValue = value,
                noteText = info,
            )
        }
    }
}

@Composable
fun TemperatureText(
    temperatureValue: String,
    noteText: String?,
    fontFamily: FontFamily = rubikFontFamily,
) {
    val annotatedString = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                color = Color.White.copy(alpha = 0.88f),
                fontSize = 12.sp,
                fontFamily = fontFamily,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.25.sp
            )
        ) {
            append(temperatureValue)
        }
        if (noteText.isNullOrBlank().not()) {
            withStyle(
                style = SpanStyle(
                    color = Color.White.copy(alpha = 0.88f),
                    fontSize = 12.sp,
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.25.sp
                )
            ) {
                append(", ")
            }
            withStyle(
                style = SpanStyle(
                    color = Color.White.copy(alpha = 0.66f),
                    fontSize = 10.sp,
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.25.sp
                )
            ) {
                append(noteText)
            }
        }
    }
    Text(
        text = annotatedString,
    )
}
// endregion

@Preview
@Composable
private fun SolarSystemScreenPreview() {
    SolarSystemExplorer()
}