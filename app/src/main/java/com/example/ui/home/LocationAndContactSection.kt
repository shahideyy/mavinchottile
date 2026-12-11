package com.example.ui.home

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.model.MapLandmark
import com.example.model.ThattukadaRepository
import com.example.ui.theme.ChaiAmber
import com.example.ui.theme.CreamParchment
import com.example.ui.theme.MangoCanopyLight
import com.example.ui.theme.MangoLeaf
import com.example.ui.theme.MangoLeafDark
import com.example.ui.theme.TeakBorder
import com.example.ui.theme.TeakCard
import com.example.ui.theme.TeakNight
import com.example.ui.theme.TeakSurface
import com.example.ui.theme.TerracottaSpice
import com.example.ui.theme.TungstenGlow
import com.example.ui.theme.WarmMutedText
import kotlin.math.roundToInt

@Composable
fun LocationSection(
    selectedLandmarkId: String,
    onSelectLandmark: (String) -> Unit,
    landmarks: List<MapLandmark> = ThattukadaRepository.mapLandmarks,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val selectedLandmark = landmarks.firstOrNull { it.id == selectedLandmarkId } ?: landmarks.first()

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
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = ChaiAmber
                )
                Text(
                    text = "സ്ഥലവും വഴിയും • ലൊക്കേഷൻ",
                    style = MaterialTheme.typography.headlineMedium,
                    color = CreamParchment
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "വള്ളുവമ്പ്രം, മലപ്പുറം — മാപ്പിലെ അടയാളങ്ങളിൽ തൊട്ട് ചുറ്റുപാടുകൾ കാണാം",
                style = MaterialTheme.typography.bodyMedium,
                color = WarmMutedText
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Interactive Malappuram Village Road Map Card
            Surface(
                color = TeakCard,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, TeakBorder, RoundedCornerShape(24.dp))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    InteractiveVillageMap(
                        landmarks = landmarks,
                        selectedId = selectedLandmarkId,
                        onSelectLandmark = onSelectLandmark
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Surface(
                        color = TeakSurface,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, ChaiAmber.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = if (selectedLandmark.isMainShop) ChaiAmber else MangoLeafDark,
                                shape = CircleShape,
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (selectedLandmark.isMainShop) Icons.Filled.Park else Icons.Filled.Place,
                                        contentDescription = null,
                                        tint = if (selectedLandmark.isMainShop) TeakNight else CreamParchment
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = selectedLandmark.nameMl,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TungstenGlow
                                )
                                Text(
                                    text = selectedLandmark.detailMl,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = CreamParchment.copy(alpha = 0.88f)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { openGoogleMapsDirections(context) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ChaiAmber,
                            contentColor = TeakNight
                        ),
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("open_directions_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Directions,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "ഗൂഗിൾ മാപ്പിൽ വഴി കാണാം",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun InteractiveVillageMap(
    landmarks: List<MapLandmark>,
    selectedId: String,
    onSelectLandmark: (String) -> Unit
) {
    val infinite = rememberInfiniteTransition(label = "map_pulse")
    val pulseRadius by infinite.animateFloat(
        initialValue = 16f,
        targetValue = 36f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_r"
    )
    val pulseAlpha by infinite.animateFloat(
        initialValue = 0.65f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_a"
    )

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF1A2B1C),
                        Color(0xFF233824),
                        Color(0xFF2A1D12)
                    )
                )
            )
            .border(1.dp, MangoCanopyLight.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
    ) {
        val widthPx = constraints.maxWidth.toFloat()
        val heightPx = constraints.maxHeight.toFloat()

        Canvas(modifier = Modifier.fillMaxSize()) {
            // Paddy field geometric patches
            drawRect(
                color = MangoLeafDark.copy(alpha = 0.55f),
                topLeft = Offset(size.width * 0.62f, size.height * 0.08f),
                size = androidx.compose.ui.geometry.Size(size.width * 0.32f, size.height * 0.36f)
            )

            // Winding village canal
            val canal = Path().apply {
                moveTo(size.width * 0.65f, 0f)
                quadraticTo(size.width * 0.72f, size.height * 0.45f, size.width * 0.96f, size.height * 0.7f)
            }
            drawPath(
                path = canal,
                color = Color(0xFF3E6F7A).copy(alpha = 0.55f),
                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            )

            // Main Malappuram village road
            val road = Path().apply {
                moveTo(0f, size.height * 0.76f)
                quadraticTo(
                    size.width * 0.36f,
                    size.height * 0.54f,
                    size.width * 0.54f,
                    size.height * 0.52f
                )
                quadraticTo(
                    size.width * 0.74f,
                    size.height * 0.50f,
                    size.width,
                    size.height * 0.86f
                )
            }
            drawPath(
                path = road,
                color = Color(0xFF4F3828),
                style = Stroke(width = 22.dp.toPx(), cap = StrokeCap.Round)
            )
            drawPath(
                path = road,
                color = ChaiAmber.copy(alpha = 0.55f),
                style = Stroke(
                    width = 2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 14f), 0f)
                )
            )

            // Side lane to Auto stand
            drawLine(
                color = Color(0xFF4A3425),
                start = Offset(size.width * 0.34f, size.height * 0.30f),
                end = Offset(size.width * 0.40f, size.height * 0.57f),
                strokeWidth = 10.dp.toPx(),
                cap = StrokeCap.Round
            )

            // Mango Tree lush canopy around shop landmark
            val shopPos = Offset(size.width * 0.52f, size.height * 0.46f)
            drawCircle(
                color = MangoLeaf.copy(alpha = 0.45f),
                radius = 34.dp.toPx(),
                center = shopPos
            )
            drawCircle(
                color = ChaiAmber.copy(alpha = pulseAlpha),
                radius = pulseRadius.dp.toPx(),
                center = shopPos
            )
        }

        // Interactive tappable Landmark Pins
        landmarks.forEach { lm ->
            val isSelected = lm.id == selectedId
            val pinSize = if (lm.isMainShop) 48.dp else 44.dp
            val pinOffset = IntOffset(
                x = (lm.normX * widthPx).roundToInt() - (pinSize.value * 1.5f).roundToInt(),
                y = (lm.normY * heightPx).roundToInt() - (pinSize.value * 1.5f).roundToInt()
            )

            Surface(
                color = when {
                    lm.isMainShop -> ChaiAmber
                    isSelected -> TungstenGlow
                    else -> TeakSurface.copy(alpha = 0.92f)
                },
                shape = CircleShape,
                shadowElevation = 6.dp,
                modifier = Modifier
                    .offset { pinOffset }
                    .size(pinSize)
                    .border(
                        width = if (isSelected) 2.5.dp else 1.dp,
                        color = if (isSelected) CreamParchment else ChaiAmber.copy(alpha = 0.7f),
                        shape = CircleShape
                    )
                    .clip(CircleShape)
                    .clickable { onSelectLandmark(lm.id) }
                    .testTag("map_pin_${lm.id}")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (lm.isMainShop) Icons.Filled.Park else Icons.Filled.Place,
                        contentDescription = lm.nameMl,
                        tint = if (lm.isMainShop || isSelected) TeakNight else CreamParchment,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ContactSection(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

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
                    imageVector = Icons.Filled.Call,
                    contentDescription = null,
                    tint = ChaiAmber
                )
                Text(
                    text = "ബന്ധപ്പെടാം • തുറന്നിരിക്കുന്ന സമയം",
                    style = MaterialTheme.typography.headlineMedium,
                    color = CreamParchment
                )
            }
            Spacer(modifier = Modifier.height(14.dp))

            Surface(
                color = TeakCard,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, TeakBorder, RoundedCornerShape(24.dp))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            color = MangoLeafDark,
                            shape = CircleShape,
                            modifier = Modifier.size(46.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.AccessTime,
                                    contentDescription = null,
                                    tint = TungstenGlow
                                )
                            }
                        }
                        Column {
                            Text(
                                text = "എല്ലാ ദിവസവും • രാവിലെ 5:30 – രാത്രി 10:30",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = TungstenGlow
                            )
                            Text(
                                text = "പ്രഭാത ചായയും കടിയും മുതൽ രാത്രി പൊറോട്ട-ഓംലെറ്റ് വരെ",
                                style = MaterialTheme.typography.bodyMedium,
                                color = CreamParchment.copy(alpha = 0.85f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { dialShopPhone(context) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ChaiAmber,
                                contentColor = TeakNight
                            ),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(54.dp)
                                .testTag("call_shop_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Call,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "വിളിക്കാം",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                openWhatsAppMessage(
                                    context,
                                    "നമസ്കാരം! മാവിൻചോട്ടിലെ തട്ടുകടയിലേക്ക് ഒരു ചായയും കടിയും ഓർഡർ ചെയ്യാൻ ആഗ്രഹിക്കുന്നു."
                                )
                            },
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = MangoCanopyLight
                            ),
                            border = androidx.compose.foundation.BorderStroke(1.5.dp, MangoCanopyLight),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(54.dp)
                                .testTag("whatsapp_shop_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Chat,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "വാട്സാപ്പ്",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "ഫോൺ: +91 98470 42158  •  വള്ളുവമ്പ്രം, മലപ്പുറം",
                        style = MaterialTheme.typography.labelLarge,
                        color = WarmMutedText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            // Warm nostalgic footer sign-off
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "ചായയും കടിയും നിറഞ്ഞ മാവിൻചോട്ടിലെ തട്ടുകട",
                    style = MaterialTheme.typography.titleMedium,
                    color = TungstenGlow,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "സ്നേഹത്തോടെ വിളമ്പുന്ന നാട്ടിൻപുറം ചായക്കട • മലപ്പുറം",
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmMutedText,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

fun dialShopPhone(context: Context) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+919847042158"))
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "+91 98470 42158", Toast.LENGTH_SHORT).show()
    }
}

fun openWhatsAppMessage(context: Context, message: String) {
    val encoded = Uri.encode(message)
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/919847042158?text=$encoded"))
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "WhatsApp ലഭ്യമല്ല (+91 98470 42158)", Toast.LENGTH_SHORT).show()
    }
}

fun openGoogleMapsDirections(context: Context) {
    val geoUri = Uri.parse("geo:11.1202,76.0987?q=11.1202,76.0987(മാവിൻചോട്ടിലെ തട്ടുകട, വള്ളുവമ്പ്രം)")
    val mapIntent = Intent(Intent.ACTION_VIEW, geoUri)
    try {
        context.startActivity(mapIntent)
    } catch (_: ActivityNotFoundException) {
        val webUri = Uri.parse("https://maps.google.com/?q=11.1202,76.0987")
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, webUri))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, "വള്ളുവമ്പ്രം, മലപ്പുറം (11.1202, 76.0987)", Toast.LENGTH_SHORT).show()
        }
    }
}
