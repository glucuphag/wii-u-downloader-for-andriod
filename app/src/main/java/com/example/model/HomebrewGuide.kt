package com.example.model

data class HomebrewGuide(
    val id: String,
    val title: String,
    val summary: String,
    val category: String, // "Environment", "Installer", "Plugin", "Utility"
    val icon: String,
    val steps: List<String>,
    val sdCardPaths: List<String>,
    val tips: List<String>
)

data class SdFolderStructure(
    val path: String,
    val purpose: String,
    val description: String,
    val requiredFiles: List<String>
)
