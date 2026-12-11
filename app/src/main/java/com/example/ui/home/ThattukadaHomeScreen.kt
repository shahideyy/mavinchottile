package com.example.ui.home

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.GalleryMoment
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.model.ShopSection
import com.example.ui.ThattukadaUiState
import com.example.ui.components.FallingMangoLeavesOverlay
import com.example.ui.components.FloatingFirefliesOverlay
import com.example.ui.components.RisingSteamCanvas
import com.example.ui.theme.ChaiAmber
import com.example.ui.theme.CreamParchment
import com.example.ui.theme.MangoLeafDark
import com.example.ui.theme.TeakBorder
import com.example.ui.theme.TeakCard
import com.example.ui.theme.TeakDeep
import com.example.ui.theme.TeakNight
import com.example.ui.theme.TeakSurface
import com.example.ui.theme.TungstenGlow
import com.example.ui.theme.WarmMutedText
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThattukadaHomeScreen(
    uiState: ThattukadaUiState,
    onToggleSound: () -> Unit,
    onToggleFireflyMode: () -> Unit,
    onReplayIntro: () -> Unit,
    onSelectCategory: (MenuCategory) -> Unit,
    onAddToTray: (String) -> Unit,
    onRemoveFromTray: (String) -> Unit,
    onClearTray: () -> Unit,
    onOpenMenuDetail: (MenuItem?) -> Unit,
    onOpenGalleryMoment: (GalleryMoment?) -> Unit,
    onSelectLandmark: (String) -> Unit,
    onPourTeaClick: () -> Unit
) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    // Indices of sections inside LazyColumn:
    // 0: Hero & Tea Pour
    // 1: Menu
    // 2: Story
    // 3: Gallery
    // 4: Location
    // 5: Contact
    val activeSection by remember {
        derivedStateOf {
            when (listState.firstVisibleItemIndex) {
                0 -> ShopSection.HERO
                1 -> ShopSection.MENU
                2 -> ShopSection.STORY
                3 -> ShopSection.GALLERY
                4 -> ShopSection.LOCATION
                else -> ShopSection.CONTACT
            }
        }
    }

    val heroParallaxPx by remember {
        derivedStateOf {
            if (listState.firstVisibleItemIndex == 0) {
                listState.firstVisibleItemScrollOffset.toFloat()
            } else {
                200f
            }
        }
    }

    fun scrollToSection(section: ShopSection) {
        val index = when (section) {
            ShopSection.HERO -> 0
            ShopSection.MENU -> 1
            ShopSection.STORY -> 2
            ShopSection.GALLERY -> 3
            ShopSection.LOCATION -> 4
            ShopSection.CONTACT -> 5
        }
        coroutineScope.launch {
            listState.animateScrollToItem(index)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(TeakNight, TeakDeep, TeakNight)
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            ThattukadaTopBar(
                activeSection = activeSection,
                isSoundEnabled = uiState.isSoundEnabled,
                isEveningFireflyMode = uiState.isEveningFireflyMode,
                onSelectSection = ::scrollToSection,
                onToggleSound = onToggleSound,
                onToggleFireflyMode = onToggleFireflyMode,
                onReplayIntro = onReplayIntro
            )

            Box(modifier = Modifier.weight(1f)) {
                LazyColumn(
                    state = listState,
                    contentPadding = PaddingValues(
                        bottom = if (uiState.totalTrayItems > 0) 118.dp else 44.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(34.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    item(key = "hero") {
                        HeroSection(
                            parallaxOffsetPx = heroParallaxPx,
                            isPouringTea = uiState.isPouringTea,
                            pouredCupsCount = uiState.pouredCupsCount,
                            onExploreMenuClick = { scrollToSection(ShopSection.MENU) },
                            onPourTeaClick = onPourTeaClick
                        )
                    }

                    item(key = "menu") {
                        MenuSection(
                            selectedCategory = uiState.selectedCategory,
                            menuItems = uiState.filteredMenuItems,
                            trayCounts = uiState.trayCounts,
                            onSelectCategory = onSelectCategory,
                            onAddToTray = onAddToTray,
                            onRemoveFromTray = onRemoveFromTray,
                            onOpenDetail = onOpenMenuDetail
                        )
                    }

                    item(key = "story") {
                        StorySection()
                    }

                    item(key = "gallery") {
                        GallerySection(
                            onOpenMoment = onOpenGalleryMoment
                        )
                    }

                    item(key = "location") {
                        LocationSection(
                            selectedLandmarkId = uiState.selectedLandmarkId,
                            onSelectLandmark = onSelectLandmark
                        )
                    }

                    item(key = "contact") {
                        ContactSection()
                    }
                }

                // Ambient falling mango leaves & floating evening fireflies
                FallingMangoLeavesOverlay(
                    modifier = Modifier.fillMaxSize(),
                    leafCount = 8
                )
                FloatingFirefliesOverlay(
                    visible = uiState.isEveningFireflyMode,
                    modifier = Modifier.fillMaxSize(),
                    count = 16
                )
            }
        }

        // Floating Tasting Tray Summary Bar
        AnimatedVisibility(
            visible = uiState.totalTrayItems > 0,
            enter = slideInVertically { it } + fadeIn(),
            exit = slideOutVertically { it } + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            TraySummaryBar(
                totalItems = uiState.totalTrayItems,
                totalPrice = uiState.totalTrayPrice,
                onClear = onClearTray,
                onOrderWhatsApp = {
                    val summary = uiState.trayCounts.entries.mapNotNull { (id, count) ->
                        val item = uiState.menuItems.firstOrNull { it.id == id }
                        item?.let { "${it.nameMl} x$count" }
                    }.joinToString(", ")
                    openWhatsAppMessage(
                        context,
                        "നമസ്കാരം! മാവിൻചോട്ടിലെ തട്ടുകടയിൽ നിന്ന് ഓർഡർ: $summary (ആകെ ₹${uiState.totalTrayPrice})"
                    )
                }
            )
        }

        // Menu Item Tasting Detail Bottom Sheet
        val detailItem = uiState.selectedMenuItem
        if (detailItem != null) {
            BackHandler { onOpenMenuDetail(null) }
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { onOpenMenuDetail(null) },
                sheetState = sheetState,
                containerColor = TeakCard,
                contentColor = CreamParchment
            ) {
                MenuItemDetailSheet(
                    item = detailItem,
                    countInTray = uiState.trayCounts[detailItem.id] ?: 0,
                    onAdd = { onAddToTray(detailItem.id) },
                    onClose = { onOpenMenuDetail(null) }
                )
            }
        }

        // Full-Screen Gallery Lightbox Overlay
        val galleryMoment = uiState.selectedGalleryMoment
        if (galleryMoment != null) {
            BackHandler { onOpenGalleryMoment(null) }
            GalleryLightboxModal(
                moment = galleryMoment,
                onDismiss = { onOpenGalleryMoment(null) }
            )
        }
    }
}

@Composable
private fun TraySummaryBar(
    totalItems: Int,
    totalPrice: Int,
    onClear: () -> Unit,
    onOrderWhatsApp: () -> Unit
) {
    Surface(
        color = TeakCard,
        shape = RoundedCornerShape(24.dp),
        tonalElevation = 10.dp,
        shadowElevation = 14.dp,
        modifier = Modifier
            .widthIn(max = 620.dp)
            .fillMaxWidth()
            .border(1.5.dp, ChaiAmber, RoundedCornerShape(24.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    color = ChaiAmber,
                    shape = CircleShape,
                    modifier = Modifier.size(38.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.LocalCafe,
                            contentDescription = null,
                            tint = TeakNight,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "$totalItems വിഭവങ്ങൾ • ₹$totalPrice",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = TungstenGlow
                    )
                    Text(
                        text = "ചായയും കടിയും ട്രേയിൽ",
                        style = MaterialTheme.typography.labelMedium,
                        color = WarmMutedText
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onClear,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("clear_tray_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = "ട്രേ ഒഴിവാക്കുക",
                        tint = WarmMutedText
                    )
                }

                Button(
                    onClick = onOrderWhatsApp,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ChaiAmber,
                        contentColor = TeakNight
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("tray_whatsapp_order")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Chat,
                        contentDescription = null,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "ഓർഡർ",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }
        }
    }
}

@Composable
private fun MenuItemDetailSheet(
    item: MenuItem,
    countInTray: Int,
    onAdd: () -> Unit,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .clip(RoundedCornerShape(22.dp))
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.nameMl,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            if (item.isHotDrink) {
                RisingSteamCanvas(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .size(90.dp, 70.dp),
                    intensity = 1.1f
                )
            }
            Surface(
                color = ChaiAmber,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(12.dp)
            ) {
                Text(
                    text = "₹${item.priceRs}",
                    style = MaterialTheme.typography.titleLarge,
                    color = TeakNight,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Surface(
            color = MangoLeafDark,
            shape = CircleShape
        ) {
            Text(
                text = item.badgeMl,
                style = MaterialTheme.typography.labelMedium,
                color = CreamParchment,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = item.nameMl,
            style = MaterialTheme.typography.headlineMedium,
            color = TungstenGlow
        )
        Text(
            text = item.subtitleEn,
            style = MaterialTheme.typography.labelLarge,
            color = WarmMutedText
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = item.descriptionMl,
            style = MaterialTheme.typography.bodyLarge,
            color = CreamParchment
        )
        Spacer(modifier = Modifier.height(10.dp))

        Surface(
            color = TeakSurface,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, TeakBorder, RoundedCornerShape(16.dp))
        ) {
            Text(
                text = "☕ ചായക്കാരന്റെ കുറിപ്പ്: ${item.chefNoteMl}",
                style = MaterialTheme.typography.bodyMedium,
                color = ChaiAmber,
                modifier = Modifier.padding(12.dp)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    onAdd()
                    onClose()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChaiAmber,
                    contentColor = TeakNight
                ),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("sheet_add_button")
            ) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (countInTray > 0) "ഒരെണ്ണം കൂടി ($countInTray)" else "ട്രേയിൽ ചേർക്കൂ",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun GalleryLightboxModal(
    moment: GalleryMoment,
    onDismiss: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TeakNight.copy(alpha = 0.95f))
            .clickable(onClick = onDismiss)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(26.dp))
                .background(TeakCard)
                .border(1.5.dp, ChaiAmber.copy(alpha = 0.6f), RoundedCornerShape(26.dp))
                .clickable(enabled = false) {}
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MangoLeafDark,
                    shape = CircleShape
                ) {
                    Text(
                        text = moment.tagMl,
                        style = MaterialTheme.typography.labelMedium,
                        color = CreamParchment,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("close_lightbox_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "അടയ്ക്കുക",
                        tint = CreamParchment
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Image(
                painter = painterResource(id = moment.imageRes),
                contentDescription = moment.titleMl,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(310.dp)
                    .clip(RoundedCornerShape(18.dp))
            )

            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = moment.titleMl,
                style = MaterialTheme.typography.headlineMedium,
                color = TungstenGlow
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = moment.captionMl,
                style = MaterialTheme.typography.bodyLarge,
                color = CreamParchment.copy(alpha = 0.92f)
            )
        }
    }
}
