package com.example.ui.home

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ShopSection
import com.example.ui.components.FlyingBirdsOverlay
import com.example.ui.components.RisingSteamCanvas
import com.example.ui.components.RotatingCeilingFan
import com.example.ui.components.WarmTungstenBulbsRow
import com.example.ui.components.drawRibbedChaiGlass
import com.example.ui.theme.ChaiAmber
import com.example.ui.theme.ChaiFoam
import com.example.ui.theme.CreamParchment
import com.example.ui.theme.MangoCanopyLight
import com.example.ui.theme.TeakBorder
import com.example.ui.theme.TeakCard
import com.example.ui.theme.TeakDeep
import com.example.ui.theme.TeakNight
import com.example.ui.theme.TeakSurface
import com.example.ui.theme.TungstenGlow
import com.example.ui.theme.WarmMutedText

@Composable
fun ThattukadaTopBar(
    activeSection: ShopSection,
    isSoundEnabled: Boolean,
    isEveningFireflyMode: Boolean,
    onSelectSection: (ShopSection) -> Unit,
    onToggleSound: () -> Unit,
    onToggleFireflyMode: () -> Unit,
    onReplayIntro: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = TeakDeep.copy(alpha = 0.94f),
        tonalElevation = 6.dp,
        shadowElevation = 8.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(bottom = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = ChaiAmber.copy(alpha = 0.18f),
                        shape = CircleShape,
                        modifier = Modifier
                            .size(40.dp)
                            .border(1.dp, ChaiAmber.copy(alpha = 0.5f), CircleShape)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.LocalCafe,
                                contentDescription = null,
                                tint = TungstenGlow,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = stringResource(id = R.string.app_name),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = CreamParchment,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "മലപ്പുറം • 1988 മുതൽ",
                            style = MaterialTheme.typography.labelMedium,
                            color = ChaiAmber,
                            maxLines = 1
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleFireflyMode,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("firefly_mode_toggle")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = "മിന്നാമിനുങ്ങ് സായാഹ്ന മോഡ്",
                            tint = if (isEveningFireflyMode) TungstenGlow else WarmMutedText
                        )
                    }

                    IconButton(
                        onClick = onToggleSound,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("home_sound_toggle")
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
                            tint = if (isSoundEnabled) ChaiAmber else WarmMutedText
                        )
                    }

                    IconButton(
                        onClick = onReplayIntro,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("replay_intro_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Replay,
                            contentDescription = stringResource(id = R.string.cd_replay_intro),
                            tint = CreamParchment
                        )
                    }
                }
            }

            // Section jump chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ShopSection.entries.forEach { section ->
                    val selected = section == activeSection
                    val bg by animateColorAsState(
                        targetValue = if (selected) ChaiAmber else TeakSurface,
                        animationSpec = tween(220),
                        label = "nav_chip_bg"
                    )
                    val fg by animateColorAsState(
                        targetValue = if (selected) TeakNight else CreamParchment,
                        animationSpec = tween(220),
                        label = "nav_chip_fg"
                    )
                    Surface(
                        color = bg,
                        shape = CircleShape,
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = if (selected) ChaiAmber else TeakBorder,
                                shape = CircleShape
                            )
                            .clip(CircleShape)
                            .clickable { onSelectSection(section) }
                            .testTag("nav_${section.name.lowercase()}")
                    ) {
                        Text(
                            text = section.titleMl,
                            style = MaterialTheme.typography.labelLarge,
                            color = fg,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HeroSection(
    parallaxOffsetPx: Float,
    isPouringTea: Boolean,
    pouredCupsCount: Int,
    onExploreMenuClick: () -> Unit,
    onPourTeaClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "hero_motion")
    val ctaBounce by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "arrow_bounce"
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Atmospheric Thattukada Hero Window
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(430.dp)
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(TeakNight)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_thattukada),
                contentDescription = stringResource(id = R.string.cd_thattukada_hero),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        scaleX = 1.12f
                        scaleY = 1.12f
                        translationY = (parallaxOffsetPx * 0.28f).coerceIn(-45f, 45f)
                    }
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                TeakNight.copy(alpha = 0.45f),
                                Color.Transparent,
                                TeakNight.copy(alpha = 0.65f),
                                TeakNight.copy(alpha = 0.96f)
                            )
                        )
                    )
            )

            FlyingBirdsOverlay(modifier = Modifier.height(220.dp))
            WarmTungstenBulbsRow(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 4.dp),
                bulbCount = 6
            )

            // Rotating vintage ceiling fan under the thattukada roof
            RotatingCeilingFan(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 48.dp, end = 18.dp)
                    .size(56.dp)
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .widthIn(max = 620.dp)
                    .padding(horizontal = 20.dp, vertical = 22.dp)
            ) {
                Surface(
                    color = MangoCanopyLight.copy(alpha = 0.22f),
                    shape = CircleShape,
                    modifier = Modifier.border(
                        1.dp,
                        MangoCanopyLight.copy(alpha = 0.55f),
                        CircleShape
                    )
                ) {
                    Text(
                        text = "🌿 മാവിൻചോട്ടിലെ തനി നാടൻ ചായക്കട",
                        style = MaterialTheme.typography.labelMedium,
                        color = CreamParchment,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = stringResource(id = R.string.hero_title),
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 33.sp,
                        lineHeight = 42.sp,
                        shadow = Shadow(
                            color = TeakNight,
                            offset = Offset(0f, 3f),
                            blurRadius = 12f
                        )
                    ),
                    color = CreamParchment
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = stringResource(id = R.string.hero_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = TungstenGlow.copy(alpha = 0.92f)
                )

                Spacer(modifier = Modifier.height(16.dp))

                val ctaInteraction = remember { MutableInteractionSource() }
                val ctaPressed by ctaInteraction.collectIsPressedAsState()
                val ctaScale by animateFloatAsState(
                    targetValue = if (ctaPressed) 0.96f else 1f,
                    animationSpec = spring(),
                    label = "hero_cta_scale"
                )

                Button(
                    onClick = onExploreMenuClick,
                    interactionSource = ctaInteraction,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ChaiAmber,
                        contentColor = TeakNight
                    ),
                    shape = RoundedCornerShape(26.dp),
                    modifier = Modifier
                        .height(52.dp)
                        .graphicsLayer {
                            scaleX = ctaScale
                            scaleY = ctaScale
                        }
                        .testTag("hero_menu_cta")
                ) {
                    Text(
                        text = stringResource(id = R.string.hero_cta),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Filled.ArrowDownward,
                        contentDescription = null,
                        modifier = Modifier
                            .size(18.dp)
                            .graphicsLayer { translationY = ctaBounce }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Interactive Tea Pouring ("മീറ്റർ ചായയടി") Theatre Card
        InteractiveTeaPourCard(
            isPouringTea = isPouringTea,
            pouredCupsCount = pouredCupsCount,
            onPourTeaClick = onPourTeaClick,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .widthIn(max = 620.dp)
        )
    }
}

@Composable
private fun InteractiveTeaPourCard(
    isPouringTea: Boolean,
    pouredCupsCount: Int,
    onPourTeaClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pourProgress = remember { Animatable(0f) }

    LaunchedEffect(isPouringTea) {
        if (isPouringTea) {
            pourProgress.snapTo(0f)
            pourProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1950, easing = FastOutSlowInEasing)
            )
        } else {
            pourProgress.snapTo(0f)
        }
    }

    Surface(
        color = TeakCard,
        shape = RoundedCornerShape(24.dp),
        tonalElevation = 4.dp,
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, TeakBorder, RoundedCornerShape(24.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Live animated Tea Pour Canvas
            Box(
                modifier = Modifier
                    .size(126.dp, 136.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(TeakNight.copy(alpha = 0.72f))
                    .border(1.dp, ChaiAmber.copy(alpha = 0.25f), RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) {
                val p = pourProgress.value
                val fillLevel = if (isPouringTea) (0.20f + p * 0.65f) else 0.76f

                RisingSteamCanvas(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .size(72.dp, 54.dp)
                        .padding(top = 12.dp),
                    intensity = if (isPouringTea) 1.25f else 0.7f
                )

                Canvas(modifier = Modifier.fillMaxSize()) {
                    // Tilted kettle at top-left when pouring
                    val kettleAngle = if (isPouringTea) {
                        val tilt = if (p < 0.85f) (p * 3f).coerceAtMost(1f) else (1f - p) / 0.15f
                        38f * tilt
                    } else 8f

                    val kettlePivot = Offset(size.width * 0.26f, size.height * 0.24f)
                    rotate(degrees = kettleAngle, pivot = kettlePivot) {
                        // Kettle body
                        drawRoundRect(
                            color = Color(0xFFB5ABA0),
                            topLeft = Offset(kettlePivot.x - 18.dp.toPx(), kettlePivot.y - 12.dp.toPx()),
                            size = Size(30.dp.toPx(), 24.dp.toPx()),
                            cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx())
                        )
                        // Kettle spout
                        drawLine(
                            color = Color(0xFFD6CEC4),
                            start = Offset(kettlePivot.x + 8.dp.toPx(), kettlePivot.y),
                            end = Offset(kettlePivot.x + 22.dp.toPx(), kettlePivot.y - 8.dp.toPx()),
                            strokeWidth = 4.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }

                    // Glowing pouring stream arc when pouring
                    if (isPouringTea && p in 0.08f..0.92f) {
                        val streamPath = Path().apply {
                            moveTo(size.width * 0.44f, size.height * 0.24f)
                            quadraticTo(
                                size.width * 0.56f,
                                size.height * 0.36f,
                                size.width * 0.54f,
                                size.height * 0.76f
                            )
                        }
                        drawPath(
                            path = streamPath,
                            color = ChaiAmber,
                            style = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
                        )
                        drawPath(
                            path = streamPath,
                            color = ChaiFoam.copy(alpha = 0.7f),
                            style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }

                    // Target ribbed chai glass at bottom-right
                    drawRibbedChaiGlass(
                        centerX = size.width * 0.56f,
                        topY = size.height * 0.52f,
                        glassWidth = 48.dp.toPx(),
                        glassHeight = 56.dp.toPx(),
                        fillFraction = fillLevel
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "സമാവർ മീറ്റർ ചായയടി ☕",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = TungstenGlow
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isPouringTea) {
                        "ചൂടൻ പാൽചായ പതഞ്ഞ് ഗ്ലാസ്സിലേക്ക് ഒഴുകുന്നു..."
                    } else {
                        "തനി നാടൻ മീറ്റർ ചായ ഒഴിക്കുന്നത് നേരിൽ കാണൂ, ശബ്ദം കേൾക്കൂ."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = CreamParchment.copy(alpha = 0.88f)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onPourTeaClick,
                        enabled = !isPouringTea,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ChaiAmber,
                            contentColor = TeakNight,
                            disabledContainerColor = ChaiAmber.copy(alpha = 0.45f)
                        ),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("pour_tea_button")
                    ) {
                        Text(
                            text = if (isPouringTea) "ഒഴിക്കുന്നു..." else "ചായ ഒഴിക്കൂ",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    if (pouredCupsCount > 0) {
                        Text(
                            text = "$pouredCupsCount ഗ്ലാസ്",
                            style = MaterialTheme.typography.labelMedium,
                            color = MangoCanopyLight
                        )
                    }
                }
            }
        }
    }
}
