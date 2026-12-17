package com.schedulewidget.data.db.converters

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.schedulewidget.data.model.LessonEntity
import com.schedulewidget.data.model.BreakEntity

class Converters {
    private val gson = Gson()
    private val lessonListType = TypeToken.getParameterized(List::class.java, LessonEntity::class.java).type
    private val breakListType = TypeToken.getParameterized(List::class.java, BreakEntity::class.java).type

    @TypeConverter
    fun fromLessonList(value: List<LessonEntity>?): String? {
        return value?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toLessonList(value: String?): List<LessonEntity>? {
        return value?.let { gson.fromJson(it, lessonListType) }
    }

    @TypeConverter
    fun fromBreakList(value: List<BreakEntity>?): String? {
        return value?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toBreakList(value: String?): List<BreakEntity>? {
        return value?.let { gson.fromJson(it, breakListType) }
    }
}