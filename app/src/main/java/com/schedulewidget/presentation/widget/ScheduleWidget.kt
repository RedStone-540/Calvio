package com.schedulewidget.presentation.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.updateAppWidgetState
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.size.dp
import androidx.glance.text.fontWeight
import androidx.glance.unit.dp
import androidx.glance.unit.sp
import com.schedulewidget.data.db.ScheduleDao
import com.schedulewidget.domain.model.DayOfWeek
import com.schedulewidget.domain.model.Schedule
import com.schedulewidget.domain.repository.SettingsRepository
import com.schedulewidget.presentation.theme.ThemeProvider
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScheduleWidget @Inject constructor(
    private val scheduleDao: ScheduleDao,
    private val settingsRepository: SettingsRepository,
    private val themeProvider: ThemeProvider
) : GlanceAppWidget() {

    @Composable
    override fun Content() {
        val schedule = getScheduleSync()
        val widgetBackgroundColor = themeProvider.getWidgetBackgroundColor()
        val colorScheme = themeProvider.getColorScheme()

        val currentLesson = schedule?.getCurrentLesson()
        val nextLesson = schedule?.getNextLesson()
        val currentBreak = schedule?.getCurrentBreak()
        val nextBreak = schedule?.getNextBreak()

        Box(
            modifier = androidx.glance.layout.Modifier
                .fillMaxSize()
                .background(widgetBackgroundColor.toColor())
                .padding(16.dp)
        ) {
            Column(
                modifier = androidx.glance.layout.Modifier.fillMaxSize(),
                verticalArrangement = androidx.glance.layout.Arrangement.SpaceBetween
            ) {
                // Header with current time indicator
                Row(
                    modifier = androidx.glance.layout.Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.glance.layout.Arrangement.SpaceBetween,
                    verticalAlignment = androidx.glance.layout.Alignment.CenterVertically
                ) {
                    Text(
                        text = "Schedule",
                        fontSize = 18.sp,
                        fontWeight = androidx.glance.text.FontWeight.Bold,
                        color = colorScheme.onSurface.toColor()
                    )
                    Text(
                        text = DayOfWeek.fromTimestamp(System.currentTimeMillis()).shortName,
                        fontSize = 12.sp,
                        color = colorScheme.onSurface.copy(alpha = 0.7f).toColor()
                    )
                }

                // Current Lesson or Next Lesson
                if (currentLesson != null) {
                    CurrentLessonWidget(
                        lesson = currentLesson,
                        currentBreak = currentBreak,
                        nextLesson = nextLesson,
                        nextBreak = nextBreak,
                        colorScheme = colorScheme
                    )
                } else if (nextLesson != null) {
                    NextLessonWidget(
                        lesson = nextLesson,
                        nextBreak = nextBreak,
                        colorScheme = colorScheme
                    )
                } else {
                    EmptyWidget(colorScheme = colorScheme)
                }

                // Bottom info
                Row(
                    modifier = androidx.glance.layout.Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.glance.layout.Arrangement.SpaceBetween,
                    verticalAlignment = androidx.glance.layout.Alignment.CenterVertically
                ) {
                    if (currentBreak != null) {
                        Text(
                            text = "Break: ${currentBreak.name} (${currentBreak.getDisplayTime()})",
                            fontSize = 11.sp,
                            color = colorScheme.tertiary.toColor()
                        )
                    }
                    Text(
                        text = "Tap to open",
                        fontSize = 10.sp,
                        color = colorScheme.onSurface.copy(alpha = 0.5f).toColor()
                    )
                }
            }
        }
    }

    private fun getScheduleSync(): Schedule? {
        try {
            val entity = kotlinx.coroutines.runBlocking {
                scheduleDao.getScheduleOnce("current_schedule")
            }
            return entity?.toDomain()
        } catch (e: Exception) {
            return null
        }
    }

    @Composable
    private fun CurrentLessonWidget(
        lesson: com.schedulewidget.domain.model.Lesson,
        currentBreak: com.schedulewidget.domain.model.Break?,
        nextLesson: com.schedulewidget.domain.model.Lesson?,
        nextBreak: com.schedulewidget.domain.model.Break?,
        colorScheme: androidx.compose.material3.ColorScheme
    ) {
        Column(
            modifier = androidx.glance.layout.Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalAlignment = androidx.glance.layout.Alignment.CenterHorizontally
        ) {
            // NOW badge
            Text(
                text = "NOW",
                fontSize = 10.sp,
                fontWeight = androidx.glance.text.FontWeight.Bold,
                color = colorScheme.onPrimary.toColor()
            )

            androidx.glance.layout.Spacer(modifier = androidx.glance.layout.Modifier.padding(vertical = 4.dp))

            // Lesson name
            Text(
                text = lesson.name,
                fontSize = 22.sp,
                fontWeight = androidx.glance.text.FontWeight.Bold,
                color = colorScheme.onSurface.toColor(),
                maxLines = 1,
                overflow = androidx.glance.text.TextOverflow.Ellipsis
            )

            androidx.glance.layout.Spacer(modifier = androidx.glance.layout.Modifier.padding(vertical = 4.dp))

            // Time
            Text(
                text = lesson.getDisplayTime(),
                fontSize = 14.sp,
                color = colorScheme.onSurface.copy(alpha = 0.7f).toColor()
            )

            // Room
            lesson.room?.let { room ->
                Text(
                    text = room,
                    fontSize = 12.sp,
                    color = colorScheme.onSurface.copy(alpha = 0.6f).toColor()
                )
            }

            // Current break
            currentBreak?.let { breakItem ->
                androidx.glance.layout.Spacer(modifier = androidx.glance.layout.Modifier.padding(vertical = 8.dp))
                Box(
                    modifier = androidx.glance.layout.Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .background(colorScheme.tertiaryContainer.toColor())
                ) {
                    Row(
                        modifier = androidx.glance.layout.Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        horizontalArrangement = androidx.glance.layout.Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Break: ${breakItem.name}",
                            fontSize = 12.sp,
                            fontWeight = androidx.glance.text.FontWeight.Medium,
                            color = colorScheme.onTertiaryContainer.toColor()
                        )
                        Text(
                            text = breakItem.getDisplayTime(),
                            fontSize = 12.sp,
                            color = colorScheme.onTertiaryContainer.copy(alpha = 0.8f).toColor()
                        )
                    }
                }
            }

            // Next up
            (nextLesson ?: nextBreak)?.let { next ->
                androidx.glance.layout.Spacer(modifier = androidx.glance.layout.Modifier.padding(vertical = 8.dp))
                Text(
                    text = "Next: ${next.name} ${next.getDisplayTime()}",
                    fontSize = 11.sp,
                    color = colorScheme.onSurface.copy(alpha = 0.6f).toColor()
                )
            }
        }
    }

    @Composable
    private fun NextLessonWidget(
        lesson: com.schedulewidget.domain.model.Lesson,
        nextBreak: com.schedulewidget.domain.model.Break?,
        colorScheme: androidx.compose.material3.ColorScheme
    ) {
        Column(
            modifier = androidx.glance.layout.Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalAlignment = androidx.glance.layout.Alignment.CenterHorizontally
        ) {
            Text(
                text = "NEXT",
                fontSize = 10.sp,
                fontWeight = androidx.glance.text.FontWeight.Bold,
                color = colorScheme.primary.toColor()
            )

            androidx.glance.layout.Spacer(modifier = androidx.glance.layout.Modifier.padding(vertical = 8.dp))

            Text(
                text = lesson.name,
                fontSize = 20.sp,
                fontWeight = androidx.glance.text.FontWeight.Bold,
                color = colorScheme.onSurface.toColor(),
                maxLines = 1,
                overflow = androidx.glance.text.TextOverflow.Ellipsis
            )

            androidx.glance.layout.Spacer(modifier = androidx.glance.layout.Modifier.padding(vertical = 4.dp))

            Text(
                text = lesson.getDisplayTime(),
                fontSize = 14.sp,
                color = colorScheme.onSurface.copy(alpha = 0.7f).toColor()
            )

            lesson.room?.let { room ->
                Text(
                    text = room,
                    fontSize = 12.sp,
                    color = colorScheme.onSurface.copy(alpha = 0.6f).toColor()
                )
            }

            nextBreak?.let { breakItem ->
                androidx.glance.layout.Spacer(modifier = androidx.glance.layout.Modifier.padding(vertical = 8.dp))
                Text(
                    text = "Then break: ${breakItem.name} ${breakItem.getDisplayTime()}",
                    fontSize = 11.sp,
                    color = colorScheme.tertiary.toColor()
                )
            }
        }
    }

    @Composable
    private fun EmptyWidget(colorScheme: androidx.compose.material3.ColorScheme) {
        Column(
            modifier = androidx.glance.layout.Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = androidx.glance.layout.Alignment.CenterHorizontally,
            verticalArrangement = androidx.glance.layout.Arrangement.Center
        ) {
            Text(
                text = "No Schedule",
                fontSize = 18.sp,
                fontWeight = androidx.glance.text.FontWeight.Bold,
                color = colorScheme.onSurface.toColor()
            )
            androidx.glance.layout.Spacer(modifier = androidx.glance.layout.Modifier.padding(vertical = 8.dp))
            Text(
                text = "Add a schedule in the app",
                fontSize = 12.sp,
                color = colorScheme.onSurface.copy(alpha = 0.6f).toColor()
            )
        }
    }

    override fun onUpdate(context: Context, glanceIds: List<GlanceId>) {
        super.onUpdate(context, glanceIds)
        glanceIds.forEach { updateAppWidgetState(context, it) }
    }

    companion object {
        const val ACTION_SCHEDULE_UPDATED = "com.schedulewidget.ACTION_SCHEDULE_UPDATED"
    }
}

@dagger.hilt.EntryPoint
@dagger.hilt.InstallIn(dagger.hilt.components.SingletonComponent::class)
interface ScheduleWidgetEntryPoint {
    fun scheduleWidget(): ScheduleWidget
}

class ScheduleWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget
        get() = EntryPointAccessors.fromApplication(
            com.schedulewidget.ScheduleWidgetApplication.getInstance()!!,
            ScheduleWidgetEntryPoint::class.java
        ).scheduleWidget()
}