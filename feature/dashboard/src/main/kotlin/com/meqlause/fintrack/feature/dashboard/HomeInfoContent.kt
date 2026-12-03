package com.meqlause.fintrack.feature.dashboard

internal enum class HomeTone { NORMAL, INCOME, EXPENSE }

internal data class HomeInfoRow(
    val label: String,
    val caption: String,
    val value: String,
    val tone: HomeTone,
    val iconKey: String,
    val colorKey: String,
)

internal data class HomeInfoSection(
    val title: String,
    val total: String,
    val tone: HomeTone,
    val rows: List<HomeInfoRow>,
)

internal data class HomeInfoContent(
    val title: String,
    val heroLabel: String,
    val heroValue: String,
    val heroNote: String,
    val sections: List<HomeInfoSection>,
    val actionLabel: String,
)
