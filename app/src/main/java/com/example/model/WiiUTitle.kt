package com.example.model

data class TitlePackage(
    val type: String, // "Base Game", "Update", "DLC"
    val titleId: String,
    val version: String,
    val sizeBytes: Long,
    val sizeFormatted: String,
    val tmdVersion: Int,
    val contentCount: Int
)

data class WiiUTitle(
    val id: String,
    val titleId: String,
    val name: String,
    val region: Region,
    val category: TitleCategory,
    val version: String,
    val sizeBytes: Long,
    val sizeFormatted: String,
    val developer: String,
    val releaseYear: String,
    val description: String,
    val hasTicket: Boolean = true,
    val updateTitleId: String? = null,
    val updateVersion: String? = null,
    val dlcTitleId: String? = null,
    val packages: List<TitlePackage> = emptyList(),
    val iconColor: Long = 0xFF0284C7,
    val iconEmoji: String = "🎮",
    val tags: List<String> = emptyList(),
    val isFavorite: Boolean = false,
    val downloadCount: Int = 0
)
