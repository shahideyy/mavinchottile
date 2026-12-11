package com.example.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.ui.components.RisingSteamCanvas
import com.example.ui.theme.ChaiAmber
import com.example.ui.theme.CreamParchment
import com.example.ui.theme.MangoLeafDark
import com.example.ui.theme.TeakBorder
import com.example.ui.theme.TeakCard
import com.example.ui.theme.TeakNight
import com.example.ui.theme.TeakSurface
import com.example.ui.theme.TungstenGlow
import com.example.ui.theme.WarmMutedText

@Composable
fun MenuSection(
    selectedCategory: MenuCategory,
    menuItems: List<MenuItem>,
    trayCounts: Map<String, Int>,
    onSelectCategory: (MenuCategory) -> Unit,
    onAddToTray: (String) -> Unit,
    onRemoveFromTray: (String) -> Unit,
    onOpenDetail: (MenuItem) -> Unit,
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
                    imageVector = Icons.Filled.RestaurantMenu,
                    contentDescription = null,
                    tint = ChaiAmber
                )
                Text(
                    text = "നമ്മുടെ മെനു • ചായയും കടിയും",
                    style = MaterialTheme.typography.headlineMedium,
                    color = CreamParchment
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "ചൂടൻ ചായയും പൊരിച്ച പലഹാരങ്ങളും • കാർഡിൽ തൊട്ട് കൂടുതൽ അറിയാം",
                style = MaterialTheme.typography.bodyMedium,
                color = WarmMutedText
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Category Filter Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MenuCategory.entries.forEach { category ->
                    val selected = category == selectedCategory
                    val bg by animateColorAsState(
                        targetValue = if (selected) ChaiAmber else TeakSurface,
                        animationSpec = tween(220),
                        label = "cat_bg"
                    )
                    val fg by animateColorAsState(
                        targetValue = if (selected) TeakNight else CreamParchment,
                        animationSpec = tween(220),
                        label = "cat_fg"
                    )
                    Surface(
                        color = bg,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .border(
                                width = 1.dp,
                                color = if (selected) ChaiAmber else TeakBorder,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSelectCategory(category) }
                            .testTag("filter_${category.name.lowercase()}")
                    ) {
                        Text(
                            text = category.labelMl,
                            style = MaterialTheme.typography.labelLarge,
                            color = fg,
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Responsive Adaptive Grid using BoxWithConstraints
            AnimatedVisibility(
                visible = revealed,
                enter = fadeIn(tween(450)) + slideInVertically(tween(450)) { it / 8 }
            ) {
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val columns = when {
                        maxWidth >= 820.dp -> 3
                        maxWidth >= 520.dp -> 2
                        else -> 1
                    }
                    val rows = menuItems.chunked(columns)
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        rows.forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                rowItems.forEach { item ->
                                    MenuCard(
                                        item = item,
                                        countInTray = trayCounts[item.id] ?: 0,
                                        onAdd = { onAddToTray(item.id) },
                                        onRemove = { onRemoveFromTray(item.id) },
                                        onClick = { onOpenDetail(item) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                repeat(columns - rowItems.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MenuCard(
    item: MenuItem,
    countInTray: Int,
    onAdd: () -> Unit,
    onRemove: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.97f else 1f,
        animationSpec = spring(),
        label = "card_scale"
    )
    val borderColor by animateColorAsState(
        targetValue = if (countInTray > 0 || pressed) ChaiAmber else TeakBorder,
        animationSpec = tween(220),
        label = "card_border"
    )

    Surface(
        color = TeakCard,
        shape = RoundedCornerShape(22.dp),
        tonalElevation = 4.dp,
        shadowElevation = 6.dp,
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .border(1.2.dp, borderColor, RoundedCornerShape(22.dp))
            .clip(RoundedCornerShape(22.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(color = ChaiAmber),
                onClick = onClick
            )
            .testTag("menu_card_${item.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Card Image with Badge & optional rising steam for hot chai items
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            ) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = item.nameMl,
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
                                    TeakCard.copy(alpha = 0.85f)
                                )
                            )
                        )
                )

                if (item.isHotDrink) {
                    RisingSteamCanvas(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 6.dp, end = 12.dp)
                            .size(54.dp, 54.dp),
                        intensity = 0.85f
                    )
                }

                // Badge
                Surface(
                    color = MangoLeafDark.copy(alpha = 0.92f),
                    shape = CircleShape,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                ) {
                    Text(
                        text = item.badgeMl,
                        style = MaterialTheme.typography.labelMedium,
                        color = CreamParchment,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                // Price Tag
                Surface(
                    color = ChaiAmber,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                ) {
                    Text(
                        text = "₹${item.priceRs}",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        ),
                        color = TeakNight,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }

            // Card Text & Add-to-Tray Controls
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                Text(
                    text = item.nameMl,
                    style = MaterialTheme.typography.titleLarge,
                    color = TungstenGlow,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = item.subtitleEn,
                    style = MaterialTheme.typography.labelMedium,
                    color = WarmMutedText,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = item.descriptionMl,
                    style = MaterialTheme.typography.bodyMedium,
                    color = CreamParchment.copy(alpha = 0.86f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = item.chefNoteMl,
                        style = MaterialTheme.typography.labelMedium,
                        color = ChaiAmber.copy(alpha = 0.9f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                    )

                    if (countInTray == 0) {
                        Surface(
                            color = TeakSurface,
                            shape = CircleShape,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .border(1.dp, ChaiAmber.copy(alpha = 0.65f), CircleShape)
                                .clip(CircleShape)
                                .clickable(onClick = onAdd)
                                .testTag("add_${item.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = "${item.nameMl} ചേർക്കുക",
                                    tint = ChaiAmber,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "ചേർക്കൂ",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CreamParchment
                                )
                            }
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(ChaiAmber.copy(alpha = 0.16f))
                                .border(1.dp, ChaiAmber, CircleShape)
                        ) {
                            IconButton(
                                onClick = onRemove,
                                modifier = Modifier
                                    .size(40.dp)
                                    .testTag("remove_${item.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Remove,
                                    contentDescription = "${item.nameMl} കുറയ്ക്കുക",
                                    tint = TungstenGlow,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = "$countInTray",
                                style = MaterialTheme.typography.titleMedium,
                                color = CreamParchment,
                                modifier = Modifier.padding(horizontal = 6.dp)
                            )
                            IconButton(
                                onClick = onAdd,
                                modifier = Modifier
                                    .size(40.dp)
                                    .testTag("plus_${item.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = "${item.nameMl} കൂട്ടുക",
                                    tint = TungstenGlow,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
