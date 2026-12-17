package com.schedulewidget.di

import com.schedulewidget.domain.usecase.DeleteScheduleUseCase
import com.schedulewidget.domain.usecase.GetScheduleUseCase
import com.schedulewidget.domain.usecase.ProcessScheduleUseCase
import com.schedulewidget.domain.usecase.SaveScheduleUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetScheduleUseCase(useCase: GetScheduleUseCase): GetScheduleUseCase = useCase

    @Provides
    @Singleton
    fun provideSaveScheduleUseCase(useCase: SaveScheduleUseCase): SaveScheduleUseCase = useCase

    @Provides
    @Singleton
    fun provideDeleteScheduleUseCase(useCase: DeleteScheduleUseCase): DeleteScheduleUseCase = useCase

    @Provides
    @Singleton
    fun provideProcessScheduleUseCase(useCase: ProcessScheduleUseCase): ProcessScheduleUseCase = useCase
}