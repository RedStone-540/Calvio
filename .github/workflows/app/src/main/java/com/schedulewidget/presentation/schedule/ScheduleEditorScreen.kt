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
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Add
import androidx.compose.material3.icons.filled.Check
import androidx.compose.material3.icons.filled.Close
import androidx.compose.material3.icons.filled.Delete
import androidx.compose.material3.icons.filled.Edit
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import com.schedulewidget.domain.model.DayOfWeek
import com.schedulewidget.domain.model.Lesson
import com.schedulewidget.domain.model.Schedule
import com.schedulewidget.presentation.theme.ThemeProvider
import java.util.UUID

@Composable
fun ScheduleEditorScreen(
    schedule: Schedule?,
    onSave: (Schedule) -> Unit,
    onCancel: () -> Unit,
    themeProvider: ThemeProvider
) {
    val colorScheme = themeProvider.getColorScheme()
    val lessons = remember { mutableStateOf(schedule?.lessons.toMutableList() ?: mutableListOf()) }
    val breaks = remember { mutableStateOf(schedule?.breaks.toMutableList() ?: mutableListOf()) }
    val scheduleName = remember { mutableStateOf(schedule?.name ?: "My Schedule") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Schedule", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.surface,
                    titleContentColor = colorScheme.onSurface
                ),
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.Filled.Close, contentDescription = "Cancel")
                    }
                },
                actions = {
                    Button(
                        onClick = {
                            onSave(Schedule(
                                name = scheduleName.value,
                                lessons = lessons.value,
                                breaks = breaks.value
                            ))
                        },
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = colorScheme.primary,
                            contentColor = colorScheme.onPrimary
                        )
                    ) {
                        Icon(Icons.Filled.Check, contentDescription = "Save")
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(start = 8.dp, end = 8.dp))
                        Text("Save")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Schedule Name
            OutlinedTextField(
                value = scheduleName.value,
                onValueChange = { scheduleName.value = it },
                label = { Text("Schedule Name") },
                modifier = Modifier.fillMaxWidth(),
                colors = androidx.compose.material3.TextFieldDefaults.textFieldColors(
                    focusedBorderColor = colorScheme.primary,
                    unfocusedBorderColor = colorScheme.outline
                )
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 16.dp))

            // Lessons Section
            Text(
                text = "Lessons",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onSurface
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 8.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(lessons.value) { lesson ->
                    LessonEditorItem(
                        lesson = lesson,
                        lessons = lessons,
                        colorScheme = colorScheme
                    )
                }
            }

            Button(
                onClick = {
                    lessons.value.add(Lesson(
                        name = "",
                        dayOfWeek = DayOfWeek.MONDAY,
                        startTime = "08:30",
                        endTime = "10:00",
                        color = themeProvider.getColorScheme().primary.value
                    ))
                },
                modifier = Modifier.fillMaxWidth(),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = colorScheme.primaryContainer,
                    contentColor = colorScheme.onPrimaryContainer
                )
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Lesson")
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(horizontal = 8.dp))
                Text("Add Lesson")
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 24.dp))

            // Breaks Section
            Text(
                text = "Breaks",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onSurface
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 8.dp))

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(breaks.value) { breakItem ->
                    BreakEditorItem(
                        breakItem = breakItem,
                        breaks = breaks,
                        colorScheme = colorScheme
                    )
                }
            }

            Button(
                onClick = {
                    breaks.value.add(com.schedulewidget.domain.model.Break(
                        name = "Break",
                        dayOfWeek = DayOfWeek.MONDAY,
                        startTime = "10:00",
                        endTime = "10:15"
                    ))
                },
                modifier = Modifier.fillMaxWidth(),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = colorScheme.secondaryContainer,
                    contentColor = colorScheme.onSecondaryContainer
                )
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Break")
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(horizontal = 8.dp))
                Text("Add Break")
            }
        }
    }
}

@Composable
private fun LessonEditorItem(
    lesson: Lesson,
    lessons: androidx.compose.runtime.MutableState<MutableList<Lesson>>,
    colorScheme: androidx.compose.material3.ColorScheme
) {
    var name by remember { mutableStateOf(lesson.name) }
    var dayOfWeek by remember { mutableStateOf(lesson.dayOfWeek) }
    var startTime by remember { mutableStateOf(lesson.startTime) }
    var endTime by remember { mutableStateOf(lesson.endTime) }
    var room by remember { mutableStateOf(lesson.room ?: "") }
    var teacher by remember { mutableStateOf(lesson.teacher ?: "") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Lesson Name") },
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    singleLine = true
                )

                androidx.compose.material3.Menu(
                    expanded = { /* dropdown for day */ },
                    onDismissRequest = { },
                    content = {
                        androidx.compose.material3.DropdownMenuItem(
                            text = { Text(dayOfWeek.displayName) },
                            onClick = { }
                        )
                        DayOfWeek.values().forEach { day ->
                            androidx.compose.material3.DropdownMenuItem(
                                text = { Text(day.displayName) },
                                onClick = { dayOfWeek = day }
                            )
                        )
                    }
                ) {
                    androidx.compose.material3.ExposedDropdownMenuBox(
                        modifier = Modifier.width(120.dp)
                    ) {
                        Text(
                            text = dayOfWeek.displayName,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            color = colorScheme.onSurface
                        )
                        Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.padding(end = 16.dp))
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = startTime,
                    onValueChange = { startTime = it },
                    label = { Text("Start") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
                )
                OutlinedTextField(
                    value = endTime,
                    onValueChange = { endTime = it },
                    label = { Text("End") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = room,
                    onValueChange = { room = it },
                    label = { Text("Room (optional)") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = teacher,
                    onValueChange = { teacher = it },
                    label = { Text("Teacher (optional)") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            // Color picker indicator
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Color:", fontSize = 14.sp, color = colorScheme.onSurface.copy(alpha = 0.7f))
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(Color(lesson.color), RoundedCornerShape(6.dp))
                )
            }

            // Update lesson in list
            androidx.compose.runtime.LaunchedEffect(lesson.id) {
                val index = lessons.value.indexOfFirst { it.id == lesson.id }
                if (index >= 0) {
                    lessons.value[index] = lesson.copy(
                        name = name,
                        dayOfWeek = dayOfWeek,
                        startTime = startTime,
                        endTime = endTime,
                        room = room.ifBlank { null },
                        teacher = teacher.ifBlank { null }
                    )
                }
            }
        }
    }
}

@Composable
private fun BreakEditorItem(
    breakItem: com.schedulewidget.domain.model.Break,
    breaks: androidx.compose.runtime.MutableState<MutableList<com.schedulewidget.domain.model.Break>>,
    colorScheme: androidx.compose.material3.ColorScheme
) {
    var name by remember { mutableStateOf(breakItem.name) }
    var dayOfWeek by remember { mutableStateOf(breakItem.dayOfWeek) }
    var startTime by remember { mutableStateOf(breakItem.startTime) }
    var endTime by remember { mutableStateOf(breakItem.endTime) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = colorScheme.secondaryContainer.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Break Name") },
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    singleLine = true
                )

                androidx.compose.material3.ExposedDropdownMenuBox(
                    modifier = Modifier.width(120.dp)
                ) {
                    Text(
                        text = dayOfWeek.displayName,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        color = colorScheme.onSurface
                    )
                    Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.padding(end = 16.dp))
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = startTime,
                    onValueChange = { startTime = it },
                    label = { Text("Start") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
                )
                OutlinedTextField(
                    value = endTime,
                    onValueChange = { endTime = it },
                    label = { Text("End") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
                )
            }

            androidx.compose.runtime.LaunchedEffect(breakItem.id) {
                val index = breaks.value.indexOfFirst { it.id == breakItem.id }
                if (index >= 0) {
                    breaks.value[index] = breakItem.copy(
                        name = name,
                        dayOfWeek = dayOfWeek,
                        startTime = startTime,
                        endTime = endTime
                    )
                }
            }
        }
    }
}