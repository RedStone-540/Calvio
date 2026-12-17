package com.schedulewidget.domain.model

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Schedule(
    val id: String = "current_schedule",
    val name: String = "My Schedule",
    val lessons: List<Lesson> = emptyList(),
    val breaks: List<Break> = emptyList(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun getCurrentLesson(now: Long = System.currentTimeMillis()): Lesson? {
        val currentDay = DayOfWeek.fromTimestamp(now)
        val currentMinutes = minutesFromMidnight(now)

        return lessons
            .filter { it.dayOfWeek == currentDay }
            .filter { timeToMinutes(it.startTime) <= currentMinutes && timeToMinutes(it.endTime) > currentMinutes }
            .firstOrNull()
    }

    fun getNextLesson(now: Long = System.currentTimeMillis()): Lesson? {
        val currentDay = DayOfWeek.fromTimestamp(now)
        val currentMinutes = minutesFromMidnight(now)

        return lessons
            .filter { it.dayOfWeek == currentDay }
            .filter { timeToMinutes(it.startTime) > currentMinutes }
            .minByOrNull { timeToMinutes(it.startTime) }
    }

    fun getCurrentBreak(now: Long = System.currentTimeMillis()): Break? {
        val currentDay = DayOfWeek.fromTimestamp(now)
        val currentMinutes = minutesFromMidnight(now)

        return breaks
            .filter { it.dayOfWeek == currentDay }
            .filter { timeToMinutes(it.startTime) <= currentMinutes && timeToMinutes(it.endTime) > currentMinutes }
            .firstOrNull()
    }

    fun getNextBreak(now: Long = System.currentTimeMillis()): Break? {
        val currentDay = DayOfWeek.fromTimestamp(now)
        val currentMinutes = minutesFromMidnight(now)

        return breaks
            .filter { it.dayOfWeek == currentDay }
            .filter { timeToMinutes(it.startTime) > currentMinutes }
            .minByOrNull { timeToMinutes(it.startTime) }
    }

    private fun minutesFromMidnight(timestamp: Long): Int {
        val calendar = java.util.Calendar.getInstance()
        calendar.timeInMillis = timestamp
        return calendar.get(java.util.Calendar.HOUR_OF_DAY) * 60 + calendar.get(java.util.Calendar.MINUTE)
    }

    private fun timeToMinutes(time: String): Int {
        val parts = time.split(":")
        if (parts.size != 2) return 0
        return (parts[0].toIntOrNull() ?: 0) * 60 + (parts[1].toIntOrNull() ?: 0)
    }
}

@Serializable
data class Lesson(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val dayOfWeek: DayOfWeek,
    val startTime: String,
    val endTime: String,
    val room: String? = null,
    val teacher: String? = null,
    val color: Int = 0xFF6750A4
) {
    fun getDisplayTime(): String = "$startTime - $endTime"
}

@Serializable
data class Break(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "Break",
    val dayOfWeek: DayOfWeek,
    val startTime: String,
    val endTime: String
) {
    fun getDisplayTime(): String = "$startTime - $endTime"
}

enum class DayOfWeek(val displayName: String, val shortName: String) {
    MONDAY("Monday", "Mon"),
    TUESDAY("Tuesday", "Tue"),
    WEDNESDAY("Wednesday", "Wed"),
    THURSDAY("Thursday", "Thu"),
    FRIDAY("Friday", "Fri"),
    SATURDAY("Saturday", "Sat"),
    SUNDAY("Sunday", "Sun");

    companion object {
        fun fromTimestamp(timestamp: Long): DayOfWeek {
            val calendar = java.util.Calendar.getInstance()
            calendar.timeInMillis = timestamp
            return values()[calendar.get(java.util.Calendar.DAY_OF_WEEK) - 1]
        }

        fun fromInt(value: Int): DayOfWeek = values()[value.coerceIn(0, 6)]
    }
}