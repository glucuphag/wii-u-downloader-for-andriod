package com.example.model

enum class Region(val displayName: String, val code: String, val flag: String) {
    ALL("All Regions", "ALL", "🌐"),
    USA("USA / North America", "USA", "🇺🇸"),
    EUR("Europe / PAL", "EUR", "🇪🇺"),
    JPN("Japan", "JPN", "🇯🇵")
}
