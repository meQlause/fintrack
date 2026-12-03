package com.meqlause.fintrack.feature.settings

import com.meqlause.fintrack.feature.settings.R.string as S

internal fun batteryGuideFor(manufacturer: String): BatteryGuide {
    val maker = manufacturer.lowercase()
    return when {
        listOf("xiaomi", "redmi", "poco").any { it in maker } -> XIAOMI_GUIDE
        listOf("oppo", "realme", "oneplus").any { it in maker } -> OPPO_GUIDE
        "vivo" in maker -> VIVO_GUIDE
        "samsung" in maker -> SAMSUNG_GUIDE
        else -> GENERIC_GUIDE
    }
}

private val XIAOMI_GUIDE =
    BatteryGuide(
        brand = S.battery_brand_xiaomi,
        steps = listOf(S.battery_xiaomi_step_1, S.battery_xiaomi_step_2, S.battery_xiaomi_step_3),
    )

private val OPPO_GUIDE =
    BatteryGuide(
        brand = S.battery_brand_oppo,
        steps = listOf(S.battery_oppo_step_1, S.battery_oppo_step_2),
    )

private val VIVO_GUIDE =
    BatteryGuide(
        brand = S.battery_brand_vivo,
        steps = listOf(S.battery_vivo_step_1, S.battery_vivo_step_2),
    )

private val SAMSUNG_GUIDE =
    BatteryGuide(
        brand = S.battery_brand_samsung,
        steps = listOf(S.battery_samsung_step_1, S.battery_samsung_step_2),
    )

private val GENERIC_GUIDE =
    BatteryGuide(
        brand = S.battery_brand_generic,
        steps = listOf(S.battery_generic_step_1, S.battery_generic_step_2),
    )
