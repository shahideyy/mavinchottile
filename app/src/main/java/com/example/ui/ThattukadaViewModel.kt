package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.VillageAudioEngine
import com.example.model.GalleryMoment
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.model.ThattukadaRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ThattukadaUiState(
    val showIntro: Boolean = true,
    val isSoundEnabled: Boolean = false,
    val isEveningFireflyMode: Boolean = true,
    val selectedCategory: MenuCategory = MenuCategory.ALL,
    val menuItems: List<MenuItem> = ThattukadaRepository.menuItems,
    val trayCounts: Map<String, Int> = emptyMap(),
    val selectedMenuItem: MenuItem? = null,
    val selectedGalleryMoment: GalleryMoment? = null,
    val selectedLandmarkId: String = "shop",
    val isPouringTea: Boolean = false,
    val pouredCupsCount: Int = 0
) {
    val filteredMenuItems: List<MenuItem>
        get() = if (selectedCategory == MenuCategory.ALL) {
            menuItems
        } else {
            menuItems.filter { it.category == selectedCategory }
        }

    val totalTrayItems: Int
        get() = trayCounts.values.sum()

    val totalTrayPrice: Int
        get() = trayCounts.entries.sumOf { (id, count) ->
            val price = menuItems.firstOrNull { it.id == id }?.priceRs ?: 0
            price * count
        }
}

class ThattukadaViewModel : ViewModel() {

    private val audioEngine = VillageAudioEngine()

    private val _uiState = MutableStateFlow(ThattukadaUiState())
    val uiState: StateFlow<ThattukadaUiState> = _uiState.asStateFlow()

    fun completeIntro() {
        _uiState.update { it.copy(showIntro = false) }
    }

    fun replayIntro() {
        _uiState.update { it.copy(showIntro = true) }
    }

    fun toggleSound() {
        val next = !_uiState.value.isSoundEnabled
        _uiState.update { it.copy(isSoundEnabled = next) }
        audioEngine.setEnabled(next)
    }

    fun onLifecyclePause() {
        audioEngine.setEnabled(false)
    }

    fun onLifecycleResume() {
        if (_uiState.value.isSoundEnabled) {
            audioEngine.setEnabled(true)
        }
    }

    fun toggleEveningFireflyMode() {
        _uiState.update { it.copy(isEveningFireflyMode = !it.isEveningFireflyMode) }
    }

    fun selectCategory(category: MenuCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun addToTray(itemId: String) {
        _uiState.update { state ->
            val current = state.trayCounts[itemId] ?: 0
            state.copy(trayCounts = state.trayCounts + (itemId to current + 1))
        }
    }

    fun removeFromTray(itemId: String) {
        _uiState.update { state ->
            val current = state.trayCounts[itemId] ?: 0
            val updated = if (current <= 1) {
                state.trayCounts - itemId
            } else {
                state.trayCounts + (itemId to current - 1)
            }
            state.copy(trayCounts = updated)
        }
    }

    fun clearTray() {
        _uiState.update { it.copy(trayCounts = emptyMap()) }
    }

    fun openMenuDetail(item: MenuItem?) {
        _uiState.update { it.copy(selectedMenuItem = item) }
    }

    fun openGalleryMoment(moment: GalleryMoment?) {
        _uiState.update { it.copy(selectedGalleryMoment = moment) }
    }

    fun selectLandmark(landmarkId: String) {
        _uiState.update { it.copy(selectedLandmarkId = landmarkId) }
    }

    fun triggerTeaPour() {
        if (_uiState.value.isPouringTea) return
        _uiState.update { it.copy(isPouringTea = true) }
        audioEngine.playTeaPourEffect(forcePlay = _uiState.value.isSoundEnabled)
        viewModelScope.launch {
            delay(2100L)
            _uiState.update {
                it.copy(
                    isPouringTea = false,
                    pouredCupsCount = it.pouredCupsCount + 1
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioEngine.release()
    }
}
