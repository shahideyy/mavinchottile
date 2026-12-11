package com.example.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.GalleryMoment
import com.example.model.StoryChapter
import com.example.model.ThattukadaRepository
import com.example.ui.theme.ChaiAmber
import com.example.ui.theme.CreamParchment
import com.example.ui.theme.MangoLeafDark
import com.example.ui.theme.TeakBorder
import com.example.ui.theme.TeakCard
import com.example.ui.theme.TeakNight
import com.example.ui.theme.TeakSurface
import com.example.ui.theme.TerracottaSpice
import com.example.ui.theme.TungstenGlow
import com.example.ui.theme.WarmMutedText

@Composable
fun StorySection(
    chapters: List<StoryChapter> = ThattukadaRepository.storyChapters,
    modifier: Modifier = Modifier
) {
    var revealed by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { revealed = true }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier.widthIn(max = 960.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.AutoStories,
                    contentDescription = null,
                    tint = ChaiAmber
                )
                Text(
                    text = "ഞങ്ങളുടെ കഥ • മാവിൻചോട്ടിലെ ഓർമ്മകൾ",
                    style = MaterialTheme.typography.headlineMedium,
                    color = CreamParchment
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "നാട്ടിൻപുറത്തെ സൗഹൃദങ്ങളും ചായക്കപ്പിലെ ചൂടും ചേർന്ന ഒരു പഴയ കാലം",
                style = MaterialTheme.typography.bodyMedium,
                color = WarmMutedText
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Vintage Malayalam Cinema Poster & Wooden Bench Quote Banner
            Surface(
                color = TeakCard,
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, ChaiAmber.copy(alpha = 0.45f), RoundedCornerShape(22.dp))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        color = TerracottaSpice.copy(alpha = 0.22f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .size(52.dp)
                            .border(1.dp, TerracottaSpice.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Movie,
                                contentDescription = null,
                                tint = TungstenGlow
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "“ചെമ്മീൻ മുതൽ നാടോടിക്കാറ്റ് വരെ... ചുവരിൽ പഴയ സിനിമാ പോസ്റ്ററുകളും ബെഞ്ചിൽ ഒരിക്കലും തീരാത്ത വർത്തമാനങ്ങളും!”",
                            style = MaterialTheme.typography.titleMedium,
                            color = TungstenGlow
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "വള്ളുവമ്പ്രം നാട്ടുമാവിൻ ചുവട്ടിലെ മരബെഞ്ച് സദസ്സ്",
                            style = MaterialTheme.typography.labelMedium,
                            color = WarmMutedText
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            AnimatedVisibility(
                visible = revealed,
                enter = fadeIn(tween(500)) + slideInVertically(tween(500)) { it / 8 }
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    chapters.forEach { chapter ->
                        Surface(
                            color = TeakSurface,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, TeakBorder, RoundedCornerShape(20.dp))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Surface(
                                    color = MangoLeafDark,
                                    shape = CircleShape
                                ) {
                                    Text(
                                        text = chapter.yearMl,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = CreamParchment,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = chapter.titleMl,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = TungstenGlow
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = chapter.bodyMl,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = CreamParchment.copy(alpha = 0.9f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GallerySection(
    moments: List<GalleryMoment> = ThattukadaRepository.galleryMoments,
    onOpenMoment: (GalleryMoment) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier.widthIn(max = 960.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.PhotoLibrary,
                    contentDescription = null,
                    tint = ChaiAmber
                )
                Text(
                    text = "ഗ്രാമക്കാഴ്ചകൾ • ഗാലറി",
                    style = MaterialTheme.typography.headlineMedium,
                    color = CreamParchment
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "ചായ തയ്യാറാക്കലും മാവിൻതണലും സായാഹ്ന നിമിഷങ്ങളും (വലുതാക്കി കാണാൻ തൊടുക)",
                style = MaterialTheme.typography.bodyMedium,
                color = WarmMutedText
            )

            Spacer(modifier = Modifier.height(16.dp))

            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val columns = if (maxWidth >= 560.dp) 2 else 1
                val rows = moments.chunked(columns)
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    rows.forEach { rowMoments ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            rowMoments.forEach { moment ->
                                GalleryCard(
                                    moment = moment,
                                    onClick = { onOpenMoment(moment) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (rowMoments.size < columns) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GalleryCard(
    moment: GalleryMoment,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.97f else 1f,
        animationSpec = spring(),
        label = "gallery_scale"
    )

    Surface(
        color = TeakCard,
        shape = RoundedCornerShape(22.dp),
        tonalElevation = 4.dp,
        modifier = modifier
            .height(225.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .border(1.dp, TeakBorder, RoundedCornerShape(22.dp))
            .clip(RoundedCornerShape(22.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(color = ChaiAmber),
                onClick = onClick
            )
            .testTag("gallery_card_${moment.id}")
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = moment.imageRes),
                contentDescription = moment.titleMl,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                TeakNight.copy(alpha = 0.25f),
                                TeakNight.copy(alpha = 0.92f)
                            )
                        )
                    )
            )

            Surface(
                color = ChaiAmber.copy(alpha = 0.9f),
                shape = CircleShape,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = moment.tagMl,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = TeakNight,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(14.dp)
            ) {
                Text(
                    text = moment.titleMl,
                    style = MaterialTheme.typography.titleLarge,
                    color = TungstenGlow
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = moment.captionMl,
                    style = MaterialTheme.typography.bodyMedium,
                    color = CreamParchment.copy(alpha = 0.9f)
                )
            }
        }
    }
}
