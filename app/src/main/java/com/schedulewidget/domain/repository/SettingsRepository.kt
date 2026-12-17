package com.schedulewidget.domain.repository

import com.schedulewidget.domain.model.CustomTheme
import com.schedulewidget.domain.model.ThemeType
import com.schedulewidget.domain.model.WidgetBackground
import io.reactivex.rxjava3.core.Flowable

interface SettingsRepository {
    val theme: Flowable<ThemeType>
    val widgetBackground: Flowable<WidgetBackground>
    val customTheme: Flowable<CustomTheme?>
    val onboardingCompleted: Flowable<Boolean>
    val notificationsEnabled: Flowable<Boolean>
    val classStartTime: Flowable<String>
    val lessonDuration: Flowable<Int>
    val breakDuration: Flowable<Int>

    suspend fun setTheme(theme: ThemeType)
    suspend fun setWidgetBackground(background: WidgetBackground)
    suspend fun setCustomTheme(theme: CustomTheme?)
    suspend fun setOnboardingCompleted(completed: Boolean)
    suspend fun setNotificationsEnabled(enabled: Boolean)
    suspend fun setClassStartTime(time: String)
    suspend fun setLessonDuration(duration: Int)
    suspend fun setBreakDuration(duration: Int)
}