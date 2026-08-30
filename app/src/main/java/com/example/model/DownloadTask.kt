package com.example.model

enum class DownloadStatus {
    PENDING,
    DOWNLOADING,
    DECRYPTING,
    PAUSED,
    COMPLETED,
    FAILED,
    CANCELLED
}

enum class DownloadFormat(val label: String, val subLabel: String, val targetFolder: String) {
    WUP_ENCRYPTED(
        label = "WUP Encrypted (Wii U Install)",
        subLabel = "Ready for WUP Installer GX2 / NUSspli on SD:/install/",
        targetFolder = "SD:/install/"
    ),
    DECRYPTED_RAW(
        label = "Decrypted Raw (Cemu / Emulators)",
        subLabel = "Extracted code, content, and meta folders",
        targetFolder = "SD:/wiiu/games/"
    ),
    WUP_AND_DECRYPT(
        label = "WUP Package + Decrypt Both",
        subLabel = "Keep both installable WUP and extracted files",
        targetFolder = "SD:/WiiUDownloader/"
    )
}

data class DownloadTask(
    val id: String,
    val titleId: String,
    val titleName: String,
    val packageType: String, // "Base Game", "Update v64", "DLC Pack"
    val region: Region,
    val totalBytes: Long,
    val downloadedBytes: Long = 0L,
    val speedBytesPerSec: Long = 0L,
    val status: DownloadStatus = DownloadStatus.PENDING,
    val format: DownloadFormat = DownloadFormat.WUP_ENCRYPTED,
    val errorMessage: String? = null,
    val outputPath: String = "",
    val chunksCount: Int = 12,
    val chunksDownloaded: Int = 0,
    val startedAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null
) {
    val progress: Float
        get() = if (totalBytes > 0) (downloadedBytes.toFloat() / totalBytes).coerceIn(0f, 1f) else 0f

    val progressPercent: Int
        get() = (progress * 100).toInt()

    val formattedSpeed: String
        get() {
            val speedMb = speedBytesPerSec / (1024.0 * 1024.0)
            return if (speedMb >= 1.0) {
                String.format("%.1f MB/s", speedMb)
            } else {
                val speedKb = speedBytesPerSec / 1024.0
                String.format("%.0f KB/s", speedKb)
            }
        }

    val formattedDownloaded: String
        get() {
            val dlMb = downloadedBytes / (1024.0 * 1024.0)
            val totalMb = totalBytes / (1024.0 * 1024.0)
            return if (totalMb >= 1024.0) {
                String.format("%.2f GB / %.2f GB", dlMb / 1024.0, totalMb / 1024.0)
            } else {
                String.format("%.1f MB / %.1f MB", dlMb, totalMb)
            }
        }

    val etaString: String
        get() {
            if (status != DownloadStatus.DOWNLOADING || speedBytesPerSec <= 0) return "--"
            val remainingBytes = totalBytes - downloadedBytes
            val seconds = remainingBytes / speedBytesPerSec
            return if (seconds < 60) {
                "${seconds}s remaining"
            } else {
                val minutes = seconds / 60
                val secs = seconds % 60
                "${minutes}m ${secs}s remaining"
            }
        }
}
