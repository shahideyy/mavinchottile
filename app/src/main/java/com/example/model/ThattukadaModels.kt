package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.R

enum class MenuCategory(val labelMl: String) {
    ALL("എല്ലാം"),
    CHAI("ചായകൾ"),
    SNACKS("കടികൾ"),
    COMBOS("കോമ്പോ")
}

enum class ShopSection(val titleMl: String) {
    HERO("ഹോം"),
    MENU("മെനു"),
    STORY("കഥ"),
    GALLERY("ഗാലറി"),
    LOCATION("സ്ഥലം"),
    CONTACT("കോൺടാക്റ്റ്")
}

data class MenuItem(
    val id: String,
    val nameMl: String,
    val subtitleEn: String,
    val priceRs: Int,
    val descriptionMl: String,
    val badgeMl: String,
    val category: MenuCategory,
    @DrawableRes val imageRes: Int,
    val accentColor: Color,
    val isHotDrink: Boolean = false,
    val chefNoteMl: String
)

data class GalleryMoment(
    val id: String,
    val titleMl: String,
    val captionMl: String,
    val tagMl: String,
    @DrawableRes val imageRes: Int
)

data class StoryChapter(
    val yearMl: String,
    val titleMl: String,
    val bodyMl: String
)

data class MapLandmark(
    val id: String,
    val nameMl: String,
    val detailMl: String,
    val normX: Float,
    val normY: Float,
    val isMainShop: Boolean = false
)

object ThattukadaRepository {

    val menuItems: List<MenuItem> = listOf(
        MenuItem(
            id = "sulaimani",
            nameMl = "സുലൈമാനി",
            subtitleEn = "Malabar Spiced Sulaimani",
            priceRs = 15,
            descriptionMl = "ചെറുനാരങ്ങയും ഏലക്കയും കറുവാപ്പട്ടയും ചേർന്ന സുഗന്ധമുള്ള സ്വർണ്ണ നിറത്തിലുള്ള മലബാർ സുലൈമാനി.",
            badgeMl = "മലബാർ സ്പെഷ്യൽ",
            category = MenuCategory.CHAI,
            imageRes = R.drawable.img_chai_snacks_combo,
            accentColor = Color(0xFFD67828),
            isHotDrink = true,
            chefNoteMl = "ചായയിൽ അൽപ്പം ശർക്കരയും ഇഞ്ചിയും ചേർത്ത് ചെറുചൂടോടെ വിളമ്പുന്നു."
        ),
        MenuItem(
            id = "paal_chaya",
            nameMl = "പാൽചായ",
            subtitleEn = "Classic Frothy Paal Chaya",
            priceRs = 15,
            descriptionMl = "സമാവറിൽ നിന്നുള്ള കടുപ്പമേറിയ തേയിലയും നാടൻ പശുവിൻ പാലും നീട്ടിയടിച്ചെടുത്ത പതയുള്ള ചായ.",
            badgeMl = "ഏറ്റവും പ്രിയപ്പെട്ടത്",
            category = MenuCategory.CHAI,
            imageRes = R.drawable.img_intro_tea_master,
            accentColor = Color(0xFFF4A938),
            isHotDrink = true,
            chefNoteMl = "മീറ്റർ ചായ പോലെ ഉയരത്തിൽ നിന്നടിച്ച് നല്ല പതയോടെ ഗ്ലാസ്സിൽ നൽകുന്നു."
        ),
        MenuItem(
            id = "kattan_chaya",
            nameMl = "കട്ടൻചായ",
            subtitleEn = "Strong Village Kattan",
            priceRs = 12,
            descriptionMl = "തുളസിയിലയും ചതച്ച ഇഞ്ചിയും ചേർത്ത് തിളപ്പിച്ച കടുപ്പമുള്ള നാടൻ കട്ടൻചായ.",
            badgeMl = "മഴക്കാല കൂട്ട്",
            category = MenuCategory.CHAI,
            imageRes = R.drawable.img_malabar_evening_plate,
            accentColor = Color(0xFF9C4B24),
            isHotDrink = true,
            chefNoteMl = "പഴംപൊരിയോടും പരിപ്പുവടയോടും ഒപ്പം ചേരുന്ന തനി നാടൻ രുചി."
        ),
        MenuItem(
            id = "neyychaya",
            nameMl = "നെയ്ച്ചായ",
            subtitleEn = "Aromatic Ghee Chai",
            priceRs = 25,
            descriptionMl = "ശുദ്ധമായ നാടൻ നെയ്യും ഏലക്കായും ചേർത്തൊരുക്കുന്ന മാവിൻചോട്ടിലെ സവിശേഷ നെയ്ച്ചായ.",
            badgeMl = "തട്ടുകട സ്പെഷ്യൽ",
            category = MenuCategory.CHAI,
            imageRes = R.drawable.img_chai_snacks_combo,
            accentColor = Color(0xFFE5A135),
            isHotDrink = true,
            chefNoteMl = "വൈകുന്നേരത്തെ തണുത്ത കാറ്റിൽ മനസ്സിന് കുളിർമ നൽകുന്ന പ്രത്യേക കൂട്ട്."
        ),
        MenuItem(
            id = "parippu_vada",
            nameMl = "പരിപ്പുവട",
            subtitleEn = "Crispy Dal Fritters",
            priceRs = 12,
            descriptionMl = "ചെറിയ ഉള്ളിയും കറിവേപ്പിലയും വറ്റൽമുളകും ചേർത്ത് പൊരിച്ചെടുത്ത നല്ല മൊരിഞ്ഞ പരിപ്പുവട.",
            badgeMl = "ചൂടോടെ",
            category = MenuCategory.SNACKS,
            imageRes = R.drawable.img_chai_snacks_combo,
            accentColor = Color(0xFFC85527),
            isHotDrink = false,
            chefNoteMl = "ഓരോ മണിക്കൂറിലും ചൂടോടെ വറുത്തെടുക്കുന്ന നാടൻ കടലപ്പരിപ്പ് വട."
        ),
        MenuItem(
            id = "pazhampori",
            nameMl = "പഴംപൊരി",
            subtitleEn = "Golden Nendran Pazhampori",
            priceRs = 15,
            descriptionMl = "നല്ല പഴുത്ത നേന്ത്രപ്പഴം മഞ്ഞൾപ്പൊടി ചേർത്ത മാവിൽ മുക്കി പൊരിച്ച സ്വർണ്ണ നിറത്തിലുള്ള ഏത്തയ്ക്കാപ്പം.",
            badgeMl = "തനി നാടൻ",
            category = MenuCategory.SNACKS,
            imageRes = R.drawable.img_chai_snacks_combo,
            accentColor = Color(0xFFF2B138),
            isHotDrink = false,
            chefNoteMl = "പുറമേ നല്ല ക്രിസ്പിയും ഉള്ളിൽ മധുരമുള്ള നേന്ത്രപ്പഴവും."
        ),
        MenuItem(
            id = "ulli_vada",
            nameMl = "ഉള്ളിവട",
            subtitleEn = "Crunchy Onion Vada",
            priceRs = 12,
            descriptionMl = "സവാളയും ഇഞ്ചിയും പച്ചമുളകും കറിവേപ്പിലയും ചേർത്ത് ചൂട് എണ്ണയിൽ വറുത്തെടുത്ത ഉള്ളിവട.",
            badgeMl = "വൈകുന്നേര ഹിറ്റ്",
            category = MenuCategory.SNACKS,
            imageRes = R.drawable.img_chai_snacks_combo,
            accentColor = Color(0xFFB84E24),
            isHotDrink = false,
            chefNoteMl = "ചായക്കൊപ്പം കടിച്ചു തിന്നാൻ ഇതിലും നല്ലൊരു കൂട്ട് വേറെയില്ല."
        ),
        MenuItem(
            id = "mutta_bajji",
            nameMl = "മുട്ട ബജി",
            subtitleEn = "Spiced Egg Bajji",
            priceRs = 20,
            descriptionMl = "പുഴുങ്ങിയ കോഴിമുട്ടയും ഉരുളക്കിഴങ്ങ് മസാലയും കടലമാവിൽ പൊതിഞ്ഞു പൊരിച്ചെടുക്കുന്ന മുട്ട ബജി.",
            badgeMl = "മുളക് ചട്ണി കൂട്ട്",
            category = MenuCategory.SNACKS,
            imageRes = R.drawable.img_malabar_evening_plate,
            accentColor = Color(0xFFD96426),
            isHotDrink = false,
            chefNoteMl = "ചതച്ച ഉള്ളി-മുളക് ചമ്മന്തിയുടെ കൂടെ ചൂടോടെ വിളമ്പുന്നു."
        ),
        MenuItem(
            id = "porotta",
            nameMl = "പൊറോട്ട",
            subtitleEn = "Flaky Malabar Parotta",
            priceRs = 18,
            descriptionMl = "തട്ടിൽ അടിച്ചെടുത്ത് മൊരിയിച്ചെടുത്ത അനേകം പാളികളുള്ള മൃദുവായ മലബാർ പൊറോട്ട.",
            badgeMl = "സന്ധ്യ സ്പെഷ്യൽ",
            category = MenuCategory.SNACKS,
            imageRes = R.drawable.img_malabar_evening_plate,
            accentColor = Color(0xFFE09F42),
            isHotDrink = false,
            chefNoteMl = "കട്ടൻ ചായയും ഓംലെറ്റും ചേർന്നാൽ തട്ടുകടയിലെ രാജകീയ വിരുന്ന്."
        ),
        MenuItem(
            id = "omelette",
            nameMl = "ഓംലെറ്റ്",
            subtitleEn = "Thattukada Masala Omelette",
            priceRs = 30,
            descriptionMl = "നാടൻ കോഴിമുട്ടയിൽ ചെറിയ ഉള്ളിയും പച്ചമുളകും കുരുമുളകും ചേർത്ത് തട്ടിൽ ചുട്ടെടുത്ത ഓംലെറ്റ്.",
            badgeMl = "ഇരട്ട മുട്ട",
            category = MenuCategory.SNACKS,
            imageRes = R.drawable.img_malabar_evening_plate,
            accentColor = Color(0xFFE8B441),
            isHotDrink = false,
            chefNoteMl = "ചൂട് പൊറോട്ടയ്ക്കൊപ്പം ഏറ്റവും കൂടുതൽ ആളുകൾ ചോദിക്കുന്ന വിഭവം."
        ),
        MenuItem(
            id = "chaya_kadi_combo",
            nameMl = "ചായയും കടിയും കോമ്പോ",
            subtitleEn = "Chaya & Snacks Village Combo",
            priceRs = 45,
            descriptionMl = "ഒരു ഗ്ലാസ് പാൽചായ (അല്ലെങ്കിൽ സുലൈമാനി) + പഴംപൊരി + പരിപ്പുവട + ഉള്ളിവട അടങ്ങിയ സമ്പൂർണ്ണ സായാഹ്ന കോമ്പോ.",
            badgeMl = "ബെസ്റ്റ് വാല്യു",
            category = MenuCategory.COMBOS,
            imageRes = R.drawable.img_chai_snacks_combo,
            accentColor = Color(0xFF83AF52),
            isHotDrink = true,
            chefNoteMl = "കൂട്ടുകാരുമൊത്ത് മാവിൻചോട്ടിൽ ഇരുന്ന് സൊറ പറയുമ്പോൾ ഏറ്റവും മികച്ച തിരഞ്ഞെടുപ്പ്."
        )
    )

    val galleryMoments: List<GalleryMoment> = listOf(
        GalleryMoment(
            id = "g1",
            titleMl = "മാവിൻചോട്ടിലെ സായാഹ്നം",
            captionMl = "മഞ്ഞ ബൾബുകളുടെ വെളിച്ചത്തിൽ, പഴയ മാവിൻതണലിൽ ഒരുങ്ങുന്ന ചായക്കട.",
            tagMl = "അന്തരീക്ഷം",
            imageRes = R.drawable.img_hero_thattukada
        ),
        GalleryMoment(
            id = "g2",
            titleMl = "ഹംസക്കയുടെ സ്നേഹച്ചായ",
            captionMl = "ഓരോ ഗ്ലാസ്സിലും നിറയുന്നത് ചായ മാത്രമല്ല, ഒരു ഗ്രാമത്തിന്റെ മുഴുവൻ സ്നേഹവുമാണ്.",
            tagMl = "ചായയടി",
            imageRes = R.drawable.img_intro_tea_master
        ),
        GalleryMoment(
            id = "g3",
            titleMl = "വാഴയിലയിലെ രുചിക്കൂട്ട്",
            captionMl = "പതഞ്ഞ പാൽചായയും സുലൈമാനിയും മൊരിഞ്ഞ പഴംപൊരിയും പരിപ്പുവടയും.",
            tagMl = "ചായയും കടിയും",
            imageRes = R.drawable.img_chai_snacks_combo
        ),
        GalleryMoment(
            id = "g4",
            titleMl = "തട്ടുകട സന്ധ്യാ വിരുന്ന്",
            captionMl = "അടിച്ചെടുത്ത മലബാർ പൊറോട്ടയും ഓംലെറ്റും മുട്ടബജിയും കടുപ്പമുള്ള കട്ടനും.",
            tagMl = "തട്ടുകട സ്പെഷ്യൽ",
            imageRes = R.drawable.img_malabar_evening_plate
        )
    )

    val storyChapters: List<StoryChapter> = listOf(
        StoryChapter(
            yearMl = "1988 • തുടക്കം",
            titleMl = "നൂറുവർഷം പഴക്കമുള്ള മാവിൻതണലിൽ",
            bodyMl = "മലപ്പുറത്തെ വള്ളുവമ്പ്രം കവലയ്ക്ക് അരികെയുള്ള പഴയ നാട്ടുമാവിന്റെ ചുവട്ടിൽ, ഒരു ചെറിയ മരബെഞ്ചും പിച്ചള സമാവറുമായാണ് നമ്മുടെ കട തുടങ്ങിയത്."
        ),
        StoryChapter(
            yearMl = "സായാഹ്ന സൗഹൃദം",
            titleMl = "ഓരോ ഗ്ലാസ്സിലും ഓരോ കഥ",
            bodyMl = "വൈകുന്നേരം അഞ്ചുമണി ആകുമ്പോൾ പണിക്കാരും കോളേജ് കൂട്ടുകാരും വഴിയാത്രക്കാരും ഇവിടെ ഒത്തുകൂടും. പഴയ മലയാളം സിനിമാ പാട്ടുകളും രാഷ്ട്രീയ ചർച്ചകളും ചായക്കപ്പുകളുടെ കിലുക്കത്തിൽ അലിഞ്ഞുചേരും."
        ),
        StoryChapter(
            yearMl = "ഇന്നും അതേ രുചി",
            titleMl = "പാരമ്പര്യം കൈവിടാതെ",
            bodyMl = "മഞ്ഞ ബൾബുകളുടെ പ്രകാശവും ചുവരിലെ പഴയ സിനിമാ പോസ്റ്ററുകളും വിറകടുപ്പിലെ ചായയുടെ മണവും ഇന്നും ഒരു മാറ്റവുമില്ലാതെ നിങ്ങളെ കാത്തിരിക്കുന്നു."
        )
    )

    val mapLandmarks: List<MapLandmark> = listOf(
        MapLandmark(
            id = "shop",
            nameMl = "മാവിൻചോട്ടിലെ തട്ടുകട",
            detailMl = "പഴയ നാട്ടുമാവിന്റെ തണലിൽ • വള്ളുവമ്പ്രം റോഡ്",
            normX = 0.52f,
            normY = 0.46f,
            isMainShop = true
        ),
        MapLandmark(
            id = "junction",
            nameMl = "വള്ളുവമ്പ്രം കവല",
            detailMl = "150 മീറ്റർ പടിഞ്ഞാറ് • പ്രധാന ബസ് സ്റ്റോപ്പ്",
            normX = 0.22f,
            normY = 0.65f
        ),
        MapLandmark(
            id = "paddy",
            nameMl = "പച്ചപ്പാടം & കനാൽ",
            detailMl = "തണുത്ത കാറ്റ് വീശുന്ന ഗ്രാമവഴി",
            normX = 0.78f,
            normY = 0.28f
        ),
        MapLandmark(
            id = "auto",
            nameMl = "ഓട്ടോ സ്റ്റാൻഡ്",
            detailMl = "തട്ടുകടയ്ക്ക് സമീപം പാർക്കിംഗ് സൗകര്യം",
            normX = 0.34f,
            normY = 0.30f
        )
    )
}
