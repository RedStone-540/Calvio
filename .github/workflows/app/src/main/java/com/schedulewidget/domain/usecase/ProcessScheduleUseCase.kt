package com.schedulewidget.domain.usecase

import android.net.Uri
import com.schedulewidget.data.ocr.OcrService
import com.schedulewidget.domain.model.Schedule
import com.schedulewidget.domain.repository.ScheduleRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Singleton
class ProcessScheduleUseCase @Inject constructor(
    private val ocrService: OcrService,
    private val saveScheduleUseCase: SaveScheduleUseCase,
    private val repository: ScheduleRepository,
    @kotlinx.coroutines.ioDispatcher private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    operator fun invoke(uri: Uri): Result<Schedule> = withContext(ioDispatcher) {
        val result = ocrService.recognizeFromUri(uri)
        if (result.isSuccess) {
            val schedule = result.getOrNull()!!
            saveScheduleUseCase(schedule)
            Result.success(schedule)
        } else {
            Result.failure(result.exceptionOrNull() ?: Exception("OCR failed"))
        }
    }
}