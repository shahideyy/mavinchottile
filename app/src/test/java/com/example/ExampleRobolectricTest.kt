package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.model.MenuCategory
import com.example.ui.ThattukadaViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context matches malayalam shop name`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("മാവിൻചോട്ടിലെ തട്ടുകട", appName)
    }

    @Test
    fun `viewModel manages intro, filters, and tray state`() {
        val vm = ThattukadaViewModel()
        assertTrue(vm.uiState.value.showIntro)
        assertFalse(vm.uiState.value.isSoundEnabled)
        assertEquals(11, vm.uiState.value.filteredMenuItems.size)

        vm.completeIntro()
        assertFalse(vm.uiState.value.showIntro)

        vm.selectCategory(MenuCategory.CHAI)
        assertEquals(4, vm.uiState.value.filteredMenuItems.size)

        vm.addToTray("sulaimani")
        vm.addToTray("pazhampori")
        assertEquals(2, vm.uiState.value.totalTrayItems)
        assertEquals(30, vm.uiState.value.totalTrayPrice)
    }
}
