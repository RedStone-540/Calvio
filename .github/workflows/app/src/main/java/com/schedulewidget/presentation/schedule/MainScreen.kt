package com.schedulewidget.presentation.schedule

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Add
import androidx.compose.material3.icons.filled.Edit
import androidx.compose.material3.icons.filled.Settings
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import com.schedulewidget.domain.model.DayOfWeek
import com.schedulewidget.domain.model.Lesson
import com.schedulewidget.domain.model.Schedule
import com.schedulewidget.presentation.theme.ThemeProvider
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@Composable
fun MainScreen(
    schedule: Schedule?,
    onAddPhoto: () -> Unit,
    onEditSchedule: () -> Unit,
    onSettings: () -> Unit,
    themeProvider: ThemeProvider
) {
    val colorScheme = themeProvider.getColorScheme()
    val currentLesson = schedule?.getCurrentLesson()
    val nextLesson = schedule?.getNextLesson()
    val currentBreak = schedule?.getCurrentBreak()
    val nextBreak = schedule?.getNextBreak()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Schedule", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.surface,
                    titleContentColor = colorScheme.onSurface
                ),
                actions = {
                    IconButton(onClick = onEditSchedule) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit Schedule")
                    }
                    IconButton(onClick = onSettings) {
                        Icon(Icons.Filled.Settings, contentDescription = "Settings")
                    }
                }
            )
        },
        floatingActionButton = {
            if (schedule == null) {
                androidx.compose.material3.FloatingActionButton(
                    onClick = onAddPhoto,
                    containerColor = colorScheme.primary,
                    contentColor = colorScheme.onPrimary
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Add Schedule Photo")
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
        ) {
            if (schedule == null) {
                EmptyState(onAddPhoto = onAddPhoto, colorScheme = colorScheme)
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 80.dp)
                ) {
                    // Current Lesson Card
                    if (currentLesson != null) {
                        item {
                            CurrentLessonCard(
                                lesson = currentLesson,
                                currentBreak = currentBreak,
                                nextLesson = nextLesson,
                                nextBreak = nextBreak,
                                colorScheme = colorScheme
                            )
                        }
                    }

                    // Today's Schedule
                    item {
                        TodaysScheduleCard(
                            schedule = schedule,
                            colorScheme = colorScheme
                        )
                    }

                    // Week Overview
                    item {
                        WeekOverviewCard(
                            schedule = schedule,
                            colorScheme = colorScheme
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyState(onAddPhoto: () -> Unit, colorScheme: androidx.compose.material3.ColorScheme) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.padding(24.dp),
            colors = androidx.compose.material3.CardDefaults.cardColors(
                containerColor = colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Filled.PhotoLibrary,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = colorScheme.primary
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 16.dp))
                Text(
                    text = "No Schedule Yet",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onSurface
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 8.dp))
                Text(
                    text = "Tap the button below to add a photo of your schedule",
                    fontSize = 14.sp,
                    color = colorScheme.onSurface.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 24.dp))
                Button(
                    onClick = onAddPhoto,
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = colorScheme.primary,
                        contentColor = colorScheme.onPrimary
                    )
                ) {
                    Text("Add Schedule Photo")
                }
            }
        }
    }
}

@Composable
private fun CurrentLessonCard(
    lesson: Lesson,
    currentBreak: com.schedulewidget.domain.model.Break?,
    nextLesson: Lesson?,
    nextBreak: com.schedulewidget.domain.model.Break?,
    colorScheme: androidx.compose.material3.ColorScheme
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = Color(lesson.color),
            contentColor = androidx.compose.ui.graphics.Color.White
        ),
        shape = RoundedCornerShape(20.dp),
        elevation = androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Now",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.9f)
                )
                Text(
                    text = lesson.getDisplayTime(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.8f)
                )
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 8.dp))

            Text(
                text = lesson.name,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = androidx.compose.ui.graphics.Color.White
            )

            lesson.room?.let { room ->
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 4.dp))
                Text(
                    text = "Room: $room",
                    fontSize = 14.sp,
                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.9f)
                )
            }

            lesson.teacher?.let { teacher ->
                Text(
                    text = "Teacher: $teacher",
                    fontSize = 14.sp,
                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.9f)
                )
            }

            // Current break indicator
            currentBreak?.let { breakItem ->
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .background(androidx.compose.ui.graphics.Color.White.copy(alpha = 0.2), RoundedCornerShape(12.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Break: ${breakItem.name}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = androidx.compose.ui.graphics.Color.White
                        )
                        Text(
                            text = breakItem.getDisplayTime(),
                            fontSize = 14.sp,
                            color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            // Next up
            (nextLesson ?: nextBreak)?.let { next ->
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Next: ${next.name}",
                        fontSize = 14.sp,
                        color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.9f)
                    )
                    Text(
                        text = next.getDisplayTime(),
                        fontSize = 14.sp,
                        color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Composable
private fun TodaysScheduleCard(
    schedule: Schedule,
    colorScheme: androidx.compose.material3.ColorScheme
) {
    val today = DayOfWeek.fromTimestamp(System.currentTimeMillis())
    val todaysLessons = schedule.lessons.filter { it.dayOfWeek == today }.sortedBy { timeToMinutes(it.startTime) }
    val todaysBreaks = schedule.breaks.filter { it.dayOfWeek == today }.sortedBy { timeToMinutes(it.startTime) }

    if (todaysLessons.isEmpty() && todaysBreaks.isEmpty()) return

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Today (${today.displayName})",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onSurface
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 12.dp))

            val allItems = mutableListOf<Any>()
            allItems.addAll(todaysLessons.map { it as Any })
            allItems.addAll(todaysBreaks.map { it as Any })
            allItems.sortBy { item ->
                val time = when (item) {
                    is Lesson -> item.startTime
                    is com.schedulewidget.domain.model.Break -> item.startTime
                    else -> "00:00"
                }
                timeToMinutes(time)
            }

            androidx.compose.foundation.layout.Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                allItems.forEach { item ->
                    when (item) {
                        is Lesson -> LessonRow(lesson = item, colorScheme = colorScheme)
                        is com.schedulewidget.domain.model.Break -> BreakRow(breakItem = item, colorScheme = colorScheme)
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonRow(lesson: Lesson, colorScheme: androidx.compose.material3.ColorScheme) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .background(Color(lesson.color), RoundedCornerShape(6.dp))
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(horizontal = 12.dp))
            Column {
                Text(
                    text = lesson.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = colorScheme.onSurface
                )
                Text(
                    text = lesson.getDisplayTime(),
                    fontSize = 12.sp,
                    color = colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
        lesson.room?.let { room ->
            Text(
                text = room,
                fontSize = 12.sp,
                color = colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
private fun BreakRow(breakItem: com.schedulewidget.domain.model.Break, colorScheme: androidx.compose.material3.ColorScheme) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .background(colorScheme.tertiary, RoundedCornerShape(6.dp))
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(horizontal = 12.dp))
            Column {
                Text(
                    text = breakItem.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = colorScheme.tertiary
                )
                Text(
                    text = breakItem.getDisplayTime(),
                    fontSize = 12.sp,
                    color = colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
        Text(
            text = "Break",
            fontSize = 12.sp,
            color = colorScheme.tertiary
        )
    }
}

@Composable
private fun WeekOverviewCard(
    schedule: Schedule,
    colorScheme: androidx.compose.material3.ColorScheme
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Week Overview",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onSurface
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                DayOfWeek.values().forEach { day ->
                    val dayLessons = schedule.lessons.filter { it.dayOfWeek == day }.size
                    val dayBreaks = schedule.breaks.filter { it.dayOfWeek == day }.size
                    val hasItems = dayLessons > 0 || dayBreaks > 0
                    val isToday = day == DayOfWeek.fromTimestamp(System.currentTimeMillis())

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 8.dp, horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = day.shortName,
                            fontSize = 12.sp,
                            fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal,
                            color = if (isToday) colorScheme.primary else colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 4.dp))
                        Box(
                            modifier = Modifier
                                .height(40.dp)
                                .fillMaxWidth()
                                .background(
                                    if (hasItems) colorScheme.primaryContainer else colorScheme.surfaceVariant,
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(4.dp)
                        ) {
                            // Mini visualization
                        }
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 4.dp))
                        Text(
                            text = "${dayLessons}L ${dayBreaks}B",
                            fontSize = 10.sp,
                            color = colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                    }
                }
            }
        }
    }
}