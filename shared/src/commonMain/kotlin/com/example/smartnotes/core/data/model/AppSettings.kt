package com.example.smartnotes.core.data.model

enum class ThemeMode(val label: String) {
    Light("Light"),
    Dark("Dark"),
    System("System")
}

enum class SortOrder(val label: String) {
    Date("Date"),
    Title("Title"),
    Category("Category")
}

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.Light,
    val defaultColorIndex: Int = 0,
    val sortOrder: SortOrder = SortOrder.Date,
    val dailyReminder: Boolean = true
)
