package com.schedulewidget.domain.usecase

import com.schedulewidget.domain.repository.ScheduleRepository
import com.schedulewidget.domain.model.Schedule
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetScheduleUseCase @Inject constructor(
    private val repository: ScheduleRepository
) {
    operator fun invoke(): Schedule? = repository.getSchedule()

    fun observe(): kotlinx.coroutines.flow.Flow<Schedule?> = repository.observeSchedule()
}