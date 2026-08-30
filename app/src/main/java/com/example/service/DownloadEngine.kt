package com.example.service

import com.example.model.DownloadFormat
import com.example.model.DownloadStatus
import com.example.model.DownloadTask
import com.example.model.WiiUTitle
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.UUID

class DownloadEngine(private val scope: CoroutineScope) {

    private val _tasks = MutableStateFlow<List<DownloadTask>>(emptyList())
    val tasks: StateFlow<List<DownloadTask>> = _tasks.asStateFlow()

    private val jobMap = mutableMapOf<String, Job>()

    fun queueDownload(
        title: WiiUTitle,
        packageType: String = "Base Game",
        customTitleId: String? = null,
        customSizeBytes: Long? = null,
        format: DownloadFormat = DownloadFormat.WUP_ENCRYPTED
    ): DownloadTask {
        val targetTitleId = customTitleId ?: title.titleId
        val targetSize = customSizeBytes ?: when (packageType) {
            "Base Game" -> title.sizeBytes
            title.updateVersion ?: "Update" -> 1_500_000_000L
            else -> title.sizeBytes
        }

        val taskId = UUID.randomUUID().toString().take(8)
        val newTask = DownloadTask(
            id = taskId,
            titleId = targetTitleId,
            titleName = title.name,
            packageType = packageType,
            region = title.region,
            totalBytes = targetSize,
            downloadedBytes = 0L,
            status = DownloadStatus.DOWNLOADING,
            format = format,
            outputPath = format.targetFolder + "${title.name.replace(":", " -")} [$packageType]/"
        )

        _tasks.update { listOf(newTask) + it }
        startDownloadJob(newTask)
        return newTask
    }

    private fun startDownloadJob(task: DownloadTask) {
        jobMap[task.id]?.cancel()
        val job = scope.launch(Dispatchers.Default) {
            val totalBytes = task.totalBytes
            var currentBytes = task.downloadedBytes

            _tasks.update { currentList ->
                currentList.map {
                    if (it.id == task.id) it.copy(status = DownloadStatus.DOWNLOADING) else it
                }
            }

            // Simulated high-speed NUS download loop with fluctuating bandwidth (18-42 MB/s)
            val baseChunk = (totalBytes / 40).coerceAtLeast(1024 * 1024 * 5)
            while (isActive && currentBytes < totalBytes) {
                delay(300)
                val randomFactor = (85..125).random() / 100.0
                val speed = (28_500_000 * randomFactor).toLong() // ~28 MB/s
                val chunkToAdd = (speed * 0.3).toLong()

                currentBytes = (currentBytes + chunkToAdd).coerceAtMost(totalBytes)
                val chunksDone = ((currentBytes.toDouble() / totalBytes) * task.chunksCount).toInt()

                _tasks.update { list ->
                    list.map { item ->
                        if (item.id == task.id) {
                            item.copy(
                                downloadedBytes = currentBytes,
                                speedBytesPerSec = speed,
                                chunksDownloaded = chunksDone
                            )
                        } else item
                    }
                }
            }

            if (currentBytes >= totalBytes) {
                // If format requires decryption, simulate brief decryption step
                if (task.format == DownloadFormat.DECRYPTED_RAW || task.format == DownloadFormat.WUP_AND_DECRYPT) {
                    _tasks.update { list ->
                        list.map { item ->
                            if (item.id == task.id) item.copy(status = DownloadStatus.DECRYPTING, speedBytesPerSec = 0) else item
                        }
                    }
                    delay(1200) // decrypting content & generating code/content/meta folders
                }

                _tasks.update { list ->
                    list.map { item ->
                        if (item.id == task.id) {
                            item.copy(
                                downloadedBytes = totalBytes,
                                status = DownloadStatus.COMPLETED,
                                speedBytesPerSec = 0,
                                completedAt = System.currentTimeMillis()
                            )
                        } else item
                    }
                }
            }
        }
        jobMap[task.id] = job
    }

    fun pauseDownload(taskId: String) {
        jobMap[taskId]?.cancel()
        _tasks.update { list ->
            list.map {
                if (it.id == taskId) it.copy(status = DownloadStatus.PAUSED, speedBytesPerSec = 0) else it
            }
        }
    }

    fun resumeDownload(taskId: String) {
        val task = _tasks.value.find { it.id == taskId } ?: return
        startDownloadJob(task)
    }

    fun cancelDownload(taskId: String) {
        jobMap[taskId]?.cancel()
        jobMap.remove(taskId)
        _tasks.update { list -> list.filterNot { it.id == taskId } }
    }

    fun clearCompleted() {
        _tasks.update { list -> list.filterNot { it.status == DownloadStatus.COMPLETED } }
    }
}
