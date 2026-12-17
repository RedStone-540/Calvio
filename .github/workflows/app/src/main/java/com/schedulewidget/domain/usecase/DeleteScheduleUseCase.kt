package com.schedulewidget.domain.usecase

import com.schedulewidget.domain.repository.ScheduleRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DeleteScheduleUseCase @Inject constructor(
    private val repository: ScheduleRepository
) {
    operator fun invoke() = repository.deleteSchedule()
}