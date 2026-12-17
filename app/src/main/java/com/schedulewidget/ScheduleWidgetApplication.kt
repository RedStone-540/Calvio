package com.schedulewidget

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class ScheduleWidgetApplication : Application() {

    companion object {
        var instance: ScheduleWidgetApplication? = null
            private set

        @JvmStatic
        fun getInstance(): ScheduleWidgetApplication? = instance
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}