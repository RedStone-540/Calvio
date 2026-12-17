package com.schedulewidget.data.ocr

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizer
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.schedulewidget.domain.model.DayOfWeek
import com.schedulewidget.domain.model.Lesson
import com.schedulewidget.domain.model.Schedule
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.InputStream
import java.util.UUID
import java.util.regex.Pattern

class OcrService(private val context: Context) {

    private val textRecognizer: TextRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    suspend fun recognizeFromUri(uri: Uri): Result<Schedule> = withContext(Dispatchers.IO) {
        try {
            val inputStream: InputStream = context.contentResolver.openInputStream(uri)!!
            val bitmap = BitmapFactory.decodeStream(inputStream)
            inputStream.close()

            if (bitmap == null) {
                return@withContext Result.failure(Exception("Failed to decode image"))
            }

            val inputImage = InputImage.fromBitmap(bitmap, 0)
            val result = textRecognizer.process(inputImage).await()

            val schedule = parseScheduleFromText(result.text)
            Result.success(schedule)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun parseScheduleFromText(text: String): Schedule {
        val lines = text.split("\n").map { it.trim() }.filter { it.isNotBlank() }
        val lessons = mutableListOf<Lesson>()
        val breaks = mutableListOf<com.schedulewidget.domain.model.Break>()

        val timePattern = Pattern.compile("(\\d{1,2}):(\\d{2})\\s*[-–]\\s*(\\d{1,2}):(\\d{2})")
        val breakKeywords = listOf("break", "перемена", "перерыв", "lunch", "обед", "recess")

        var currentDay: DayOfWeek = DayOfWeek.MONDAY

        for (line in lines) {
            val lowerLine = line.lowercase()

            DayOfWeek.values().forEach { day ->
                if (lowerLine.contains(day.displayName.lowercase()) || lowerLine.contains(day.shortName.lowercase())) {
                    currentDay = day
                }
            }

            val timeMatcher = timePattern.matcher(line)
            if (timeMatcher.find()) {
                val startHour = timeMatcher.group(1).toInt()
                val startMin = timeMatcher.group(2).toInt()
                val endHour = timeMatcher.group(3).toInt()
                val endMin = timeMatcher.group(4).toInt()

                val startTime = String.format("%02d:%02d", startHour, startMin)
                val endTime = String.format("%02d:%02d", endHour, endMin)

                val namePart = line.substring(0, timeMatcher.start()).trim()
                val isBreak = breakKeywords.any { lowerLine.contains(it) }

                if (isBreak || namePart.isBlank()) {
                    breaks.add(com.schedulewidget.domain.model.Break(
                        id = UUID.randomUUID().toString(),
                        name = if (namePart.isNotBlank()) namePart else "Break",
                        dayOfWeek = currentDay,
                        startTime = startTime,
                        endTime = endTime
                    ))
                } else {
                    lessons.add(Lesson(
                        id = UUID.randomUUID().toString(),
                        name = namePart,
                        dayOfWeek = currentDay,
                        startTime = startTime,
                        endTime = endTime,
                        color = generateLessonColor(lessons.size)
                    ))
                }
            }
        }

        if (lessons.isEmpty() && breaks.isEmpty()) {
            return parseFallbackSchedule(lines)
        }

        return Schedule(
            lessons = lessons,
            breaks = breaks
        )
    }

    private fun parseFallbackSchedule(lines: List<String>): Schedule {
        val lessons = mutableListOf<Lesson>()
        val breaks = mutableListOf<com.schedulewidget.domain.model.Break>()

        val timePattern = Pattern.compile("(\\d{1,2}):(\\d{2})")
        var currentDay = DayOfWeek.MONDAY

        for (line in lines) {
            val lowerLine = line.lowercase()

            DayOfWeek.values().forEach { day ->
                if (lowerLine.contains(day.displayName.lowercase()) || lowerLine.contains(day.shortName.lowercase())) {
                    currentDay = day
                }
            }

            val matcher = timePattern.matcher(line)
            val times = mutableListOf<String>()
            while (matcher.find()) {
                times.add("${matcher.group(1)}:${matcher.group(2)}")
            }

            if (times.size >= 2) {
                val name = line.substring(0, matcher.start()).trim()
                val isBreak = breakKeywords.any { lowerLine.contains(it) }

                if (isBreak || name.isBlank()) {
                    breaks.add(com.schedulewidget.domain.model.Break(
                        id = UUID.randomUUID().toString(),
                        name = if (name.isNotBlank()) name else "Break",
                        dayOfWeek = currentDay,
                        startTime = times[0],
                        endTime = times[1]
                    ))
                } else {
                    lessons.add(Lesson(
                        id = UUID.randomUUID().toString(),
                        name = name,
                        dayOfWeek = currentDay,
                        startTime = times[0],
                        endTime = times[1],
                        color = generateLessonColor(lessons.size)
                    ))
                }
            }
        }

        return Schedule(lessons = lessons, breaks = breaks)
    }

    private fun generateLessonColor(index: Int): Int {
        val colors = intArrayOf(
            0xFF6750A4, 0xFF006D77, 0xFF8C4A2D, 0xFF4A6F4A,
            0xFF7D5260, 0xFF2D5A8C, 0xFF8C2D4A, 0xFF5A8C2D,
            0xFF8C6B2D, 0xFF2D8C8C
        )
        return colors[index % colors.size]
    }

    fun close() {
        textRecognizer.close()
    }

    companion object {
        private val breakKeywords = listOf("break", "перемена", "перерыв", "lunch", "обед", "recess")
    }
}