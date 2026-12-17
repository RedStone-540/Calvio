package com.schedulewidget.di

import android.content.Context
import com.schedulewidget.data.db.ScheduleDatabase
import com.schedulewidget.data.db.ScheduleDao
import com.schedulewidget.data.ocr.OcrService
import com.schedulewidget.data.preferences.SettingsRepositoryImpl
import com.schedulewidget.data.repository.ScheduleRepositoryImpl
import com.schedulewidget.domain.repository.ScheduleRepository
import com.schedulewidget.domain.repository.SettingsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideScheduleDatabase(@dagger.hilt.android.qualifiers.ApplicationContext context: Context): ScheduleDatabase {
        return ScheduleDatabase.getInstance(context)
    }

    @Provides
    fun provideScheduleDao(database: ScheduleDatabase): ScheduleDao {
        return database.scheduleDao()
    }

    @Provides
    @Singleton
    fun provideScheduleRepository(impl: ScheduleRepositoryImpl): ScheduleRepository = impl

    @Provides
    @Singleton
    fun provideSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository = impl

    @Provides
    @Singleton
    fun provideOcrService(@dagger.hilt.android.qualifiers.ApplicationContext context: Context): OcrService {
        return OcrService(context)
    }
}