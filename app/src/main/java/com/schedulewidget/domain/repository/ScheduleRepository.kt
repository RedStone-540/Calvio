package com.schedulewidget.domain.repository

import com.schedulewidget.domain.model.Schedule
import kotlinx.coroutines.flow.Flow

interface ScheduleRepository {
    fun observeSchedule(): Flow<Schedule?>
    suspend fun getSchedule(): Schedule?
    suspend fun saveSchedule(schedule: Schedule)
    suspend fun deleteSchedule()
}