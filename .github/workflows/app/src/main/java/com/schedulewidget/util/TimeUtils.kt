package com.schedulewidget.util

fun timeToMinutes(time: String): Int {
    val parts = time.split(":")
    if (parts.size != 2) return 0
    return (parts[0].toIntOrNull() ?: 0) * 60 + (parts[1].toIntOrNull() ?: 0)
}

fun minutesToTime(minutes: Int): String {
    val hours = minutes / 60
    val mins = minutes % 60
    return String.format("%02d:%02d", hours, mins)
}

fun formatTimeRange(startTime: String, endTime: String): String {
    return "$startTime - $endTime"
}

fun isTimeBetween(currentTime: String, startTime: String, endTime: String): Boolean {
    val current = timeToMinutes(currentTime)
    val start = timeToMinutes(startTime)
    val end = timeToMinutes(endTime)
    return current >= start && current < end
}

fun getCurrentTimeMinutes(): Int {
    val calendar = java.util.Calendar.getInstance()
    return calendar.get(java.util.Calendar.HOUR_OF_DAY) * 60 + calendar.get(java.util.Calendar.MINUTE)
}

fun getCurrentDayOfWeek(): com.schedulewidget.domain.model.DayOfWeek {
    return com.schedulewidget.domain.model.DayOfWeek.fromTimestamp(System.currentTimeMillis())
}