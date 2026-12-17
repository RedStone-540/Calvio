package com.schedulewidget.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.schedulewidget.data.db.converters.Converters
import com.schedulewidget.domain.model.DayOfWeek
import com.schedulewidget.domain.model.Lesson
import com.schedulewidget.domain.model.Schedule
import kotlinx.serialization.Serializable

@Entity(tableName = "schedules")
@Serializable
data class ScheduleEntity(
    @PrimaryKey val id: String = "current_schedule",
    val name: String,
    @TypeConverters(Converters::class) val lessons: List<LessonEntity>,
    @TypeConverters(Converters::class) val breaks: List<BreakEntity>,
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun toDomain(): Schedule {
        return Schedule(
            id = id,
            name = name,
            lessons = lessons.map { it.toDomain() },
            breaks = breaks.map { it.toDomain() },
            updatedAt = updatedAt
        )
    }

    companion object {
        fun fromDomain(schedule: Schedule): ScheduleEntity {
            return ScheduleEntity(
                id = schedule.id,
                name = schedule.name,
                lessons = schedule.lessons.map { LessonEntity.fromDomain(it) },
                breaks = schedule.breaks.map { BreakEntity.fromDomain(it) },
                updatedAt = schedule.updatedAt
            )
        }
    }
}

@Entity(tableName = "lessons")
@Serializable
data class LessonEntity(
    @PrimaryKey val id: String,
    val scheduleId: String,
    val name: String,
    val dayOfWeek: Int,
    val startTime: String,
    val endTime: String,
    val room: String?,
    val teacher: String?,
    val color: Int
) {
    fun toDomain(): Lesson {
        return Lesson(
            id = id,
            name = name,
            dayOfWeek = DayOfWeek.valueOf(dayOfWeek),
            startTime = startTime,
            endTime = endTime,
            room = room,
            teacher = teacher,
            color = color
        )
    }

    companion object {
        fun fromDomain(lesson: Lesson, scheduleId: String): LessonEntity {
            return LessonEntity(
                id = lesson.id,
                scheduleId = scheduleId,
                name = lesson.name,
                dayOfWeek = lesson.dayOfWeek.ordinal,
                startTime = lesson.startTime,
                endTime = lesson.endTime,
                room = lesson.room,
                teacher = lesson.teacher,
                color = lesson.color
            )
        }
    }
}

@Entity(tableName = "breaks")
@Serializable
data class BreakEntity(
    @PrimaryKey val id: String,
    val scheduleId: String,
    val name: String,
    val dayOfWeek: Int,
    val startTime: String,
    val endTime: String
) {
    fun toDomain(): com.schedulewidget.domain.model.Break {
        return com.schedulewidget.domain.model.Break(
            id = id,
            name = name,
            dayOfWeek = DayOfWeek.valueOf(dayOfWeek),
            startTime = startTime,
            endTime = endTime
        )
    }

    companion object {
        fun fromDomain(breakItem: com.schedulewidget.domain.model.Break, scheduleId: String): BreakEntity {
            return BreakEntity(
                id = breakItem.id,
                scheduleId = scheduleId,
                name = breakItem.name,
                dayOfWeek = breakItem.dayOfWeek.ordinal,
                startTime = breakItem.startTime,
                endTime = breakItem.endTime
            )
        }
    }
}