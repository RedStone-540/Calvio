package com.schedulewidget.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.PreferencesKeys
import androidx.datastore.preferences.core.mutations
import androidx.datastore.preferences.rxjava3.RxDataStore
import androidx.datastore.preferences.rxjava3.RxPreferenceDataStoreBuilder
import com.schedulewidget.domain.model.ThemeType
import com.schedulewidget.domain.repository.SettingsRepository
import io.reactivex.rxjava3.core.Flowable
import io.reactivex.rxjava3.core.Single
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val context: Context
) : SettingsRepository {

    private val dataStore: RxDataStore<Preferences> = RxPreferenceDataStoreBuilder(
        context, "settings"
    ).build()

    private val themeKey = PreferencesKeys.stringKey("theme")
    private val widgetBackgroundKey = PreferencesKeys.stringKey("widget_background")
    private val customThemeKey = PreferencesKeys.stringKey("custom_theme")
    private val onboardingCompletedKey = PreferencesKeys.booleanKey("onboarding_completed")
    private val notificationsEnabledKey = PreferencesKeys.booleanKey("notifications_enabled")
    private val classStartTimeKey = PreferencesKeys.stringKey("class_start_time")
    private val lessonDurationKey = PreferencesKeys.intKey("lesson_duration")
    private val breakDurationKey = PreferencesKeys.intKey("break_duration")

    override val theme: Flowable<ThemeType> = dataStore.data
        .map { prefs -> ThemeType.valueOf(prefs[themeKey] ?: ThemeType.DEFAULT.name) }

    override val widgetBackground: Flowable<WidgetBackground> = dataStore.data
        .map { prefs -> WidgetBackground.valueOf(prefs[widgetBackgroundKey] ?: WidgetBackground.NEUTRAL.name) }

    override val customTheme: Flowable<CustomTheme?> = dataStore.data
        .map { prefs ->
            prefs[customThemeKey]?.let { json ->
                com.google.gson.Gson().fromJson(json, CustomTheme::class.java)
            }
        }

    override val onboardingCompleted: Flowable<Boolean> = dataStore.data
        .map { prefs -> prefs[onboardingCompletedKey] ?: false }

    override val notificationsEnabled: Flowable<Boolean> = dataStore.data
        .map { prefs -> prefs[notificationsEnabledKey] ?: true }

    override val classStartTime: Flowable<String> = dataStore.data
        .map { prefs -> prefs[classStartTimeKey] ?: "08:30" }

    override val lessonDuration: Flowable<Int> = dataStore.data
        .map { prefs -> prefs[lessonDurationKey] ?: 90 }

    override val breakDuration: Flowable<Int> = dataStore.data
        .map { prefs -> prefs[breakDurationKey] ?: 15 }

    override suspend fun setTheme(theme: ThemeType) {
        dataStore.updateData { prefs ->
            prefs.mutations().apply { putString(themeKey, theme.name) }
        }.await()
    }

    override suspend fun setWidgetBackground(background: WidgetBackground) {
        dataStore.updateData { prefs ->
            prefs.mutations().apply { putString(widgetBackgroundKey, background.name) }
        }.await()
    }

    override suspend fun setCustomTheme(theme: CustomTheme?) {
        dataStore.updateData { prefs ->
            prefs.mutations().apply {
                theme?.let { putString(customThemeKey, com.google.gson.Gson().toJson(it)) }
                    ?: remove(customThemeKey)
            }
        }.await()
    }

    override suspend fun setOnboardingCompleted(completed: Boolean) {
        dataStore.updateData { prefs ->
            prefs.mutations().apply { putBoolean(onboardingCompletedKey, completed) }
        }.await()
    }

    override suspend fun setNotificationsEnabled(enabled: Boolean) {
        dataStore.updateData { prefs ->
            prefs.mutations().apply { putBoolean(notificationsEnabledKey, enabled) }
        }.await()
    }

    override suspend fun setClassStartTime(time: String) {
        dataStore.updateData { prefs ->
            prefs.mutations().apply { putString(classStartTimeKey, time) }
        }.await()
    }

    override suspend fun setLessonDuration(duration: Int) {
        dataStore.updateData { prefs ->
            prefs.mutations().apply { putInt(lessonDurationKey, duration) }
        }.await()
    }

    override suspend fun setBreakDuration(duration: Int) {
        dataStore.updateData { prefs ->
            prefs.mutations().apply { putInt(breakDurationKey, duration) }
        }.await()
    }
}