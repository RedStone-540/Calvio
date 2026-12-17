package com.schedulewidget.data.repository

import android.content.Context
import android.content.Intent
import com.schedulewidget.data.db.ScheduleDao
import com.schedulewidget.data.model.ScheduleEntity
import com.schedulewidget.domain.model.Schedule
import com.schedulewidget.domain.repository.ScheduleRepository
import com.schedulewidget.presentation.widget.ScheduleWidget
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScheduleRepositoryImpl @Inject constructor(
    private val scheduleDao: ScheduleDao,
    @dagger.hilt.android.qualifiers.ApplicationContext private val context: Context
) : ScheduleRepository {

    override fun observeSchedule(): Flow<Schedule?> {
        return scheduleDao.getSchedule("current_schedule")
            .map { it?.toDomain() }
    }

    override suspend fun getSchedule(): Schedule? {
        return scheduleDao.getScheduleOnce("current_schedule")?.toDomain()
    }

    override suspend fun saveSchedule(schedule: Schedule) {
        val entity = ScheduleEntity.fromDomain(schedule)
        scheduleDao.insertSchedule(entity)
        notifyWidgetUpdate()
    }

    override suspend fun deleteSchedule() {
        scheduleDao.deleteSchedule("current_schedule")
        scheduleDao.deleteLessons("current_schedule")
        scheduleDao.deleteBreaks("current_schedule")
        notifyWidgetUpdate()
    }

    private fun notifyWidgetUpdate() {
        val intent = Intent(ScheduleWidget.ACTION_SCHEDULE_UPDATED)
        context.sendBroadcast(intent)
    }
}