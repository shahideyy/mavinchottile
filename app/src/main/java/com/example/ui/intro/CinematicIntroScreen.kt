package com.example.ui.intro

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.FallingMangoLeavesOverlay
import com.example.ui.components.FloatingFirefliesOverlay
import com.example.ui.components.FlyingBirdsOverlay
import com.example.ui.components.RisingSteamCanvas
import com.example.ui.components.WarmTungstenBulbsRow
import com.example.ui.components.drawRibbedChaiGlass
import com.example.ui.theme.ChaiAmber
import com.example.ui.theme.CreamParchment
import com.example.ui.theme.TeakNight
import com.example.ui.theme.TeakSurface
import com.example.ui.theme.TungstenGlow
import kotlinx.coroutines.delay

@Composable
fun CinematicIntroScreen(
    isSoundEnabled: Boolean,
    onToggleSound: () -> Unit,
    onEnterShop: () -> Unit,
    onSkipIntro: () -> Unit
) {
    val density = LocalDensity.current.density

    // Multi-stage cinematic animation progress
    val cameraPush = remember { Animatable(1.0f) }
    val glassApproach = remember { Animatable(0f) }
    val textReveal = remember { Animatable(0f) }
    val exitProgress = remember { Animatable(0f) }
    var isExiting by remember { mutableStateOf(false) }

    // Interactive 3D parallax offset when user touches/drags
    var parallaxX by remember { mutableFloatStateOf(0f) }
    var parallaxY by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        // Stage 1: Cinematic arrival under the mango tree
        cameraPush.animateTo(
            targetValue = 1.08f,
            animationSpec = tween(durationMillis = 2200, easing = FastOutSlowInEasing)
        )
    }

    LaunchedEffect(Unit) {
        delay(350L)
        // Stage 2: Tea master stretches his hand offering steaming chai directly toward camera
        glassApproach.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1900, easing = FastOutSlowInEasing)
        )
    }

    LaunchedEffect(Unit) {
        delay(950L)
        textReveal.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing)
        )
    }

    LaunchedEffect(isExiting) {
        if (isExiting) {
            exitProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 720, easing = FastOutSlowInEasing)
            )
            onEnterShop()
        }
    }

    val infinite = rememberInfiniteTransition(label = "intro_idle")
    val gentleFloat by infinite.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glass_bob"
    )
    val ctaGlow by infinite.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "cta_pulse"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TeakNight)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        parallaxX = 0f
                        parallaxY = 0f
                    },
                    onDragCancel = {
                        parallaxX = 0f
                        parallaxY = 0f
                    }
                ) { change, dragAmount ->
                    change.consume()
                    parallaxX = (parallaxX + dragAmount.x * 0.25f).coerceIn(-36f, 36f)
                    parallaxY = (parallaxY + dragAmount.y * 0.25f).coerceIn(-24f, 24f)
                }
            }
    ) {
        // Layer 1: Kerala Tea Master Scene with 3D camera zoom + exit push-in
        val bgScale = cameraPush.value + exitProgress.value * 0.24f
        Image(
            painter = painterResource(id = R.drawable.img_intro_tea_master),
            contentDescription = stringResource(id = R.string.cd_tea_master),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = bgScale
                    scaleY = bgScale
                    translationX = -parallaxX * 0.45f
                    translationY = -parallaxY * 0.45f
                    alpha = 1f - exitProgress.value * 0.85f
                }
        )

        // Warm nostalgic dusk & depth vignette
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            TeakNight.copy(alpha = 0.58f),
                            Color.Transparent,
                            TeakNight.copy(alpha = 0.45f),
                            TeakNight.copy(alpha = 0.94f)
                        )
                    )
                )
        )

        // Layer 2: Village atmosphere — flying birds, swaying bulbs, falling mango leaves, fireflies
        FlyingBirdsOverlay(modifier = Modifier.alpha(1f - exitProgress.value))
        FallingMangoLeavesOverlay(
            modifier = Modifier.alpha(0.9f * (1f - exitProgress.value)),
            leafCount = 10
        )
        FloatingFirefliesOverlay(
            visible = true,
            modifier = Modifier.alpha(1f - exitProgress.value),
            count = 14
        )
        WarmTungstenBulbsRow(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(top = 44.dp)
                .alpha(1f - exitProgress.value)
        )

        // Layer 3: 3D Perspective Offered Tea Glass coming directly toward the viewer!
        val approach = glassApproach.value
        val exit = exitProgress.value
        val glassScale = (0.38f + 0.84f * approach) * (1f - exit * 0.65f)
        val glassTransY = with(LocalDensity.current) {
            ((-60).dp.toPx() * (1f - approach)) + (gentleFloat * approach) + (exit * (-110).dp.toPx())
        }

        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 86.dp)
                .size(210.dp, 240.dp)
                .graphicsLayer {
                    cameraDistance = 14f * density
                    scaleX = glassScale
                    scaleY = glassScale
                    translationX = parallaxX * 1.15f
                    translationY = glassTransY + parallaxY * 0.9f
                    rotationY = parallaxX * 0.35f
                    rotationX = -6f * approach - parallaxY * 0.25f
                    alpha = (approach * 1.25f).coerceIn(0f, 1f) * (1f - exit)
                },
            contentAlignment = Alignment.Center
        ) {
            // Warm backlit chai aura
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            TungstenGlow.copy(alpha = 0.36f),
                            ChaiAmber.copy(alpha = 0.14f),
                            Color.Transparent
                        ),
                        center = Offset(size.width / 2f, size.height * 0.58f),
                        radius = size.minDimension * 0.56f
                    ),
                    radius = size.minDimension * 0.56f,
                    center = Offset(size.width / 2f, size.height * 0.58f)
                )
            }

            // Rising hot steam above the offered glass
            RisingSteamCanvas(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .size(120.dp, 96.dp),
                intensity = 1.15f
            )

            // Realistic ribbed glass of frothy Kerala chai
            Canvas(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .size(140.dp, 155.dp)
            ) {
                drawRibbedChaiGlass(
                    centerX = size.width / 2f,
                    topY = 16.dp.toPx(),
                    glassWidth = 104.dp.toPx(),
                    glassHeight = 124.dp.toPx(),
                    fillFraction = 0.85f
                )
            }
        }

        // Layer 4: Top controls (Sound Toggle + Skip Intro)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .alpha(1f - exit),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = TeakSurface.copy(alpha = 0.82f),
                shape = CircleShape,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .border(1.dp, ChaiAmber.copy(alpha = 0.4f), CircleShape)
                    .clip(CircleShape)
                    .clickable(onClick = onToggleSound)
                    .testTag("intro_sound_toggle")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isSoundEnabled) {
                            Icons.AutoMirrored.Filled.VolumeUp
                        } else {
                            Icons.AutoMirrored.Filled.VolumeOff
                        },
                        contentDescription = stringResource(
                            if (isSoundEnabled) R.string.sound_on_desc else R.string.sound_off_desc
                        ),
                        tint = if (isSoundEnabled) TungstenGlow else CreamParchment.copy(alpha = 0.75f),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isSoundEnabled) "ശബ്ദം ഓൺ" else "ശബ്ദം",
                        style = MaterialTheme.typography.labelMedium,
                        color = CreamParchment
                    )
                }
            }

            Surface(
                color = TeakSurface.copy(alpha = 0.82f),
                shape = CircleShape,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .border(1.dp, CreamParchment.copy(alpha = 0.28f), CircleShape)
                    .clip(CircleShape)
                    .clickable(enabled = !isExiting) { onSkipIntro() }
                    .testTag("skip_intro_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(id = R.string.intro_skip),
                        style = MaterialTheme.typography.labelLarge,
                        color = CreamParchment
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = ChaiAmber,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        // Layer 5: Bottom Malayalam Greeting & Animated Enter Button
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 24.dp, vertical = 26.dp)
                .graphicsLayer {
                    alpha = textReveal.value * (1f - exit)
                    translationY = (1f - textReveal.value) * 40f
                },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = ChaiAmber.copy(alpha = 0.16f),
                shape = CircleShape,
                modifier = Modifier.border(1.dp, ChaiAmber.copy(alpha = 0.45f), CircleShape)
            ) {
                Text(
                    text = stringResource(id = R.string.shop_place),
                    style = MaterialTheme.typography.labelMedium,
                    color = TungstenGlow,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(id = R.string.intro_greeting),
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = 30.sp,
                    shadow = Shadow(
                        color = TeakNight,
                        offset = Offset(0f, 4f),
                        blurRadius = 14f
                    )
                ),
                color = CreamParchment,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = stringResource(id = R.string.shop_full_title),
                style = MaterialTheme.typography.bodyLarge,
                color = TungstenGlow.copy(alpha = 0.92f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(22.dp))

            Button(
                onClick = {
                    if (!isExiting) {
                        isExiting = true
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChaiAmber,
                    contentColor = TeakNight
                ),
                shape = RoundedCornerShape(30.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 10.dp),
                modifier = Modifier
                    .fillMaxWidth(0.88f)
                    .height(58.dp)
                    .graphicsLayer {
                        scaleX = ctaGlow
                        scaleY = ctaGlow
                    }
                    .testTag("enter_shop_button")
            ) {
                Text(
                    text = stringResource(id = R.string.intro_enter_cta),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )
                )
            }
        }
    }
}
