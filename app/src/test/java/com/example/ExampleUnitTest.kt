package com.example

import com.example.model.MenuCategory
import com.example.model.ThattukadaRepository
import com.example.ui.ThattukadaViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun repositoryContainsAllElevenMalayalamMenuItems() {
        val names = ThattukadaRepository.menuItems.map { it.nameMl }
        val expected = listOf(
            "സുലൈമാനി",
            "പാൽചായ",
            "കട്ടൻചായ",
            "നെയ്ച്ചായ",
            "പരിപ്പുവട",
            "പഴംപൊരി",
            "ഉള്ളിവട",
            "മുട്ട ബജി",
            "പൊറോട്ട",
            "ഓംലെറ്റ്",
            "ചായയും കടിയും കോമ്പോ"
        )
        assertEquals(expected, names)
    }

    @Test
    fun viewModelTransitionsAndTrayCalculationsWork() {
        val vm = ThattukadaViewModel()
        assertTrue(vm.uiState.value.showIntro)
        assertFalse(vm.uiState.value.isSoundEnabled)

        vm.completeIntro()
        assertFalse(vm.uiState.value.showIntro)

        vm.selectCategory(MenuCategory.CHAI)
        assertEquals(4, vm.uiState.value.filteredMenuItems.size)

        vm.addToTray("sulaimani")
        vm.addToTray("pazhampori")
        assertEquals(2, vm.uiState.value.totalTrayItems)
        assertEquals(30, vm.uiState.value.totalTrayPrice)

        vm.removeFromTray("sulaimani")
        assertEquals(1, vm.uiState.value.totalTrayItems)
        assertEquals(15, vm.uiState.value.totalTrayPrice)
    }
}
