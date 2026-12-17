package com.schedulewidget.domain.usecase

import com.schedulewidget.domain.model.Schedule
import com.schedulewidget.domain.repository.ScheduleRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SaveScheduleUseCase @Inject constructor(
    private val repository: ScheduleRepository
) {
    operator fun invoke(schedule: Schedule) = repository.saveSchedule(schedule)
}