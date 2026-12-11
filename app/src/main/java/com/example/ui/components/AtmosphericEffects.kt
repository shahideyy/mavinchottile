package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ChaiAmber
import com.example.ui.theme.ChaiCaramel
import com.example.ui.theme.ChaiFoam
import com.example.ui.theme.FireflyGold
import com.example.ui.theme.MangoCanopyLight
import com.example.ui.theme.MangoLeaf
import com.example.ui.theme.TeakCard
import com.example.ui.theme.TeakNight
import com.example.ui.theme.TungstenGlow
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class LeafParticle(
    val xFraction: Float,
    val speed: Float,
    val phase: Float,
    val sizeDp: Float,
    val swayAmplitude: Float,
    val isGolden: Boolean
)

private data class FireflyParticle(
    val baseX: Float,
    val baseY: Float,
    val phase: Float,
    val driftX: Float,
    val driftY: Float,
    val radiusDp: Float
)

@Composable
fun FallingMangoLeavesOverlay(
    modifier: Modifier = Modifier,
    leafCount: Int = 12
) {
    val leaves = remember(leafCount) {
        val rng = Random(108)
        List(leafCount) {
            LeafParticle(
                xFraction = rng.nextFloat(),
                speed = 0.65f + rng.nextFloat() * 0.7f,
                phase = rng.nextFloat(),
                sizeDp = 9f + rng.nextFloat() * 8f,
                swayAmplitude = 20f + rng.nextFloat() * 26f,
                isGolden = rng.nextFloat() < 0.25f
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "mango_leaves")
    val masterProgress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "leaf_progress"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        leaves.forEach { leaf ->
            val t = (masterProgress * leaf.speed + leaf.phase) % 1f
            val y = -30f + t * (size.height + 60f)
            val sway = sin((t * 4f + leaf.phase) * PI.toFloat()) * leaf.swayAmplitude
            val x = leaf.xFraction * size.width + sway
            val rot = sin((t * 3f + leaf.phase) * PI.toFloat()) * 42f + t * 140f
            val alpha = when {
                t < 0.1f -> t / 0.1f
                t > 0.85f -> (1f - t) / 0.15f
                else -> 0.82f
            }.coerceIn(0f, 1f)

            val leafColor = if (leaf.isGolden) {
                ChaiAmber.copy(alpha = alpha * 0.75f)
            } else {
                MangoLeaf.copy(alpha = alpha * 0.85f)
            }

            rotate(degrees = rot, pivot = Offset(x, y)) {
                val w = leaf.sizeDp.dp.toPx()
                val h = w * 2.2f
                val path = Path().apply {
                    moveTo(x, y - h * 0.5f)
                    quadraticTo(x + w * 0.75f, y - h * 0.1f, x, y + h * 0.5f)
                    quadraticTo(x - w * 0.75f, y - h * 0.1f, x, y - h * 0.5f)
                    close()
                }
                drawPath(path = path, color = leafColor)
                drawLine(
                    color = MangoCanopyLight.copy(alpha = alpha * 0.55f),
                    start = Offset(x, y - h * 0.4f),
                    end = Offset(x, y + h * 0.42f),
                    strokeWidth = 1.2f
                )
            }
        }
    }
}

@Composable
fun FloatingFirefliesOverlay(
    visible: Boolean,
    modifier: Modifier = Modifier,
    count: Int = 18
) {
    val fireflies = remember(count) {
        val rng = Random(777)
        List(count) {
            FireflyParticle(
                baseX = rng.nextFloat(),
                baseY = 0.08f + rng.nextFloat() * 0.82f,
                phase = rng.nextFloat() * 6.28f,
                driftX = 18f + rng.nextFloat() * 34f,
                driftY = 12f + rng.nextFloat() * 24f,
                radiusDp = 2.6f + rng.nextFloat() * 2.5f
            )
        }
    }

    val visibilityAlpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(700),
        label = "firefly_alpha"
    )
    if (visibilityAlpha <= 0.01f) return

    val transition = rememberInfiniteTransition(label = "fireflies")
    val tick by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "firefly_tick"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        fireflies.forEach { fly ->
            val px = fly.baseX * size.width + sin(tick + fly.phase) * fly.driftX
            val py = fly.baseY * size.height + cos(tick * 0.8f + fly.phase) * fly.driftY
            val pulse = (0.35f + 0.65f * ((sin(tick * 2f + fly.phase * 1.7f) + 1f) * 0.5f)) * visibilityAlpha
            val coreR = fly.radiusDp.dp.toPx()

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        FireflyGold.copy(alpha = 0.55f * pulse),
                        ChaiAmber.copy(alpha = 0.18f * pulse),
                        Color.Transparent
                    ),
                    center = Offset(px, py),
                    radius = coreR * 6.5f
                ),
                radius = coreR * 6.5f,
                center = Offset(px, py)
            )
            drawCircle(
                color = TungstenGlow.copy(alpha = 0.95f * pulse),
                radius = coreR,
                center = Offset(px, py)
            )
        }
    }
}

@Composable
fun FlyingBirdsOverlay(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "birds")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 15000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "bird_flight"
    )
    val wingFlap by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wing_flap"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val birds = listOf(
            Triple(0.0f, 0.14f, 1.0f),
            Triple(0.09f, 0.18f, 0.8f),
            Triple(0.16f, 0.12f, 0.7f),
            Triple(0.45f, 0.21f, 0.65f)
        )
        birds.forEachIndexed { idx, (offset, yFrac, scale) ->
            val t = (progress + offset) % 1f
            val bx = -40f + t * (size.width + 80f)
            val by = size.height * yFrac + sin(t * 6f + idx) * 14f
            val flap = sin(wingFlap + idx * 1.1f) * 6f * scale
            val span = 14f * scale

            val path = Path().apply {
                moveTo(bx - span, by - flap)
                quadraticTo(bx - span * 0.45f, by - 7f * scale, bx, by)
                quadraticTo(bx + span * 0.45f, by - 7f * scale, bx + span, by - flap)
            }
            drawPath(
                path = path,
                color = TeakNight.copy(alpha = 0.55f),
                style = Stroke(width = 2.2f * scale, cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
fun RisingSteamCanvas(
    modifier: Modifier = Modifier,
    intensity: Float = 1f
) {
    val transition = rememberInfiniteTransition(label = "steam")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "steam_phase"
    )

    Canvas(modifier = modifier) {
        val wisps = listOf(0.28f, 0.50f, 0.72f)
        wisps.forEachIndexed { index, xFrac ->
            val p = (phase + index * 0.33f) % 1f
            val startX = size.width * xFrac
            val startY = size.height * 0.92f
            val topY = size.height * (0.85f - p * 0.8f)
            val alpha = sin(p * PI.toFloat()).coerceIn(0f, 1f) * 0.55f * intensity

            val path = Path().apply {
                moveTo(startX, startY)
                val midY = (startY + topY) * 0.5f
                val sway1 = sin((p + index * 0.4f) * 2f * PI.toFloat()) * (size.width * 0.11f)
                val sway2 = cos((p + index * 0.2f) * 2f * PI.toFloat()) * (size.width * 0.13f)
                cubicTo(
                    startX + sway1,
                    startY - (startY - midY) * 0.5f,
                    startX - sway2,
                    midY - (midY - topY) * 0.4f,
                    startX + sway1 * 0.5f,
                    topY
                )
            }
            drawPath(
                path = path,
                color = ChaiFoam.copy(alpha = alpha),
                style = Stroke(width = (7f - p * 3f).dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
fun WarmTungstenBulbsRow(
    modifier: Modifier = Modifier,
    bulbCount: Int = 5
) {
    val transition = rememberInfiniteTransition(label = "bulbs")
    val glowPulse by transition.animateFloat(
        initialValue = 0.82f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bulb_glow"
    )
    val sway by transition.animateFloat(
        initialValue = -3.5f,
        targetValue = 3.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bulb_sway"
    )

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
    ) {
        val wirePath = Path().apply {
            moveTo(0f, 6f)
            quadraticTo(size.width * 0.5f, 22f, size.width, 6f)
        }
        drawPath(
            path = wirePath,
            color = Color(0xFF1A0E07),
            style = Stroke(width = 2.dp.toPx())
        )

        for (i in 0 until bulbCount) {
            val frac = (i + 0.5f) / bulbCount
            val bx = size.width * frac + sway * (if (i % 2 == 0) 1f else -0.7f)
            val curveY = 6f + 4f * frac * (1f - frac) * 16f
            val dropLen = if (i % 2 == 0) 18.dp.toPx() else 12.dp.toPx()
            val by = curveY + dropLen

            drawLine(
                color = Color(0xFF1A0E07),
                start = Offset(size.width * frac, curveY),
                end = Offset(bx, by),
                strokeWidth = 1.6.dp.toPx()
            )
            // Halo
            val flicker = if (i == 2) glowPulse else (1.82f - glowPulse)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        TungstenGlow.copy(alpha = 0.52f * flicker),
                        ChaiAmber.copy(alpha = 0.16f * flicker),
                        Color.Transparent
                    ),
                    center = Offset(bx, by + 4.dp.toPx()),
                    radius = 28.dp.toPx()
                ),
                radius = 28.dp.toPx(),
                center = Offset(bx, by + 4.dp.toPx())
            )
            // Bulb glass
            drawCircle(
                color = TungstenGlow,
                radius = 5.5.dp.toPx(),
                center = Offset(bx, by + 4.dp.toPx())
            )
        }
    }
}

@Composable
fun RotatingCeilingFan(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "ceiling_fan")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "fan_angle"
    )

    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = size.minDimension * 0.45f

        // Subtle circular air motion ring
        drawCircle(
            color = ChaiFoam.copy(alpha = 0.08f),
            radius = radius * 1.05f,
            center = center,
            style = Stroke(width = 1.2.dp.toPx())
        )

        rotate(degrees = angle, pivot = center) {
            for (blade in 0..2) {
                rotate(degrees = blade * 120f, pivot = center) {
                    drawRoundRect(
                        color = Color(0xFF4B2B18),
                        topLeft = Offset(center.x - 5.dp.toPx(), center.y - radius),
                        size = Size(10.dp.toPx(), radius * 0.92f),
                        cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                    )
                    drawRoundRect(
                        color = ChaiAmber.copy(alpha = 0.45f),
                        topLeft = Offset(center.x - 2.dp.toPx(), center.y - radius * 0.85f),
                        size = Size(4.dp.toPx(), radius * 0.6f),
                        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
                    )
                }
            }
        }
        drawCircle(
            color = ChaiAmber,
            radius = 6.dp.toPx(),
            center = center
        )
        drawCircle(
            color = TeakCard,
            radius = 3.dp.toPx(),
            center = center
        )
    }
}

/**
 * Shared detailed Kerala ribbed chai glass rendered with Canvas for both
 * the 3D cinematic intro hand-off and the interactive tea-pouring station.
 */
fun DrawScope.drawRibbedChaiGlass(
    centerX: Float,
    topY: Float,
    glassWidth: Float,
    glassHeight: Float,
    fillFraction: Float = 0.82f,
    chaiColorTop: Color = ChaiAmber,
    chaiColorBottom: Color = Color(0xFF984B1B),
    foamHighlight: Color = ChaiFoam
) {
    val bottomWidth = glassWidth * 0.74f
    val halfTop = glassWidth / 2f
    val halfBottom = bottomWidth / 2f
    val bottomY = topY + glassHeight

    val glassOutline = Path().apply {
        moveTo(centerX - halfTop, topY)
        lineTo(centerX + halfTop, topY)
        lineTo(centerX + halfBottom, bottomY)
        lineTo(centerX - halfBottom, bottomY)
        close()
    }

    // Outer glass soft shadow/glow
    drawPath(
        path = glassOutline,
        color = Color(0x33000000)
    )

    // Liquid body clipped by fillFraction
    val clampedFill = fillFraction.coerceIn(0.05f, 0.92f)
    val liquidTopY = bottomY - glassHeight * clampedFill
    val t = clampedFill
    val halfLiquidTop = halfBottom + (halfTop - halfBottom) * t

    val liquidPath = Path().apply {
        moveTo(centerX - halfLiquidTop + 3f, liquidTopY)
        lineTo(centerX + halfLiquidTop - 3f, liquidTopY)
        lineTo(centerX + halfBottom - 3f, bottomY - 5f)
        lineTo(centerX - halfBottom + 3f, bottomY - 5f)
        close()
    }
    drawPath(
        path = liquidPath,
        brush = Brush.verticalGradient(
            colors = listOf(chaiColorTop, chaiColorBottom),
            startY = liquidTopY,
            endY = bottomY
        )
    )

    // Frothy chai foam top ellipse
    drawOval(
        color = foamHighlight,
        topLeft = Offset(centerX - halfLiquidTop + 3f, liquidTopY - 5f),
        size = Size((halfLiquidTop - 3f) * 2f, 11f)
    )

    // Classic Kerala glass vertical ribs
    val ribs = 5
    for (i in 1 until ribs) {
        val frac = i.toFloat() / ribs
        val rxTop = (centerX - halfTop) + glassWidth * frac
        val rxBot = (centerX - halfBottom) + bottomWidth * frac
        drawLine(
            color = Color.White.copy(alpha = 0.20f),
            start = Offset(rxTop, topY + 6f),
            end = Offset(rxBot, bottomY - 6f),
            strokeWidth = 2.dp.toPx()
        )
    }

    // Glass rim highlight & outline
    drawPath(
        path = glassOutline,
        color = ChaiFoam.copy(alpha = 0.72f),
        style = Stroke(width = 2.2.dp.toPx())
    )
    drawOval(
        color = ChaiFoam.copy(alpha = 0.85f),
        topLeft = Offset(centerX - halfTop, topY - 4f),
        size = Size(glassWidth, 8f),
        style = Stroke(width = 2.dp.toPx())
    )
    // Specular reflection streak on left side
    drawLine(
        color = Color.White.copy(alpha = 0.42f),
        start = Offset(centerX - halfTop + 7f, topY + 10f),
        end = Offset(centerX - halfBottom + 6f, bottomY - 12f),
        strokeWidth = 3.dp.toPx(),
        cap = StrokeCap.Round
    )
}
