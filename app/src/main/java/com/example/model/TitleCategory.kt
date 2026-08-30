package com.example.model

enum class TitleCategory(val displayName: String, val badge: String) {
    ALL("All", "⭐"),
    GAME("Games", "🎮"),
    UPDATE("Updates", "🔄"),
    DLC("DLC & Add-ons", "📦"),
    VIRTUAL_CONSOLE("Virtual Console", "🕹️"),
    HOMEBREW("Homebrew & Tools", "🛠️"),
    SYSTEM("System Apps", "⚙️")
}
