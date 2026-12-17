package com.schedulewidget.presentation.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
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
import androidx.compose.material3.icons.filled.ArrowForward
import androidx.compose.material3.icons.filled.Close
import androidx.compose.material3.icons.filled.ColorLens
import androidx.compose.material3.icons.filled.Notifications
import androidx.compose.material3.icons.filled.Palette
import androidx.compose.material3.icons.filled.Widgets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Menu
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import com.schedulewidget.domain.model.ThemeType
import com.schedulewidget.domain.model.WidgetBackground
import com.schedulewidget.presentation.theme.ThemeProvider
import androidx.compose.foundation.layout.Spacer
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.schedulers.Schedulers
import androidx.compose.runtime.collectAsStateWithLifecycle

@Composable
fun SettingsScreen(
    themeProvider: ThemeProvider,
    onBack: () -> Unit
) {
    val colorScheme = themeProvider.getColorScheme()
    val theme = themeProvider.themeType
    val widgetBackground = themeProvider.widgetBackground
    val settingsRepository = themeProvider.settingsRepository

    // Observe settings from repository
    val notificationsEnabled by settingsRepository.notificationsEnabled
        .subscribeOn(Schedulers.io())
        .observeOn(AndroidSchedulers.mainThread())
        .collectAsStateWithLifecycle(true)
    val classStartTime by settingsRepository.classStartTime
        .subscribeOn(Schedulers.io())
        .observeOn(AndroidSchedulers.mainThread())
        .collectAsStateWithLifecycle("08:30")
    val lessonDuration by settingsRepository.lessonDuration
        .subscribeOn(Schedulers.io())
        .observeOn(AndroidSchedulers.mainThread())
        .collectAsStateWithLifecycle(90)
    val breakDuration by settingsRepository.breakDuration
        .subscribeOn(Schedulers.io())
        .observeOn(AndroidSchedulers.mainThread())
        .collectAsStateWithLifecycle(15)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.surface,
                    titleContentColor = colorScheme.onSurface
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.Close, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Theme Section
            item {
                SettingsSection(
                    title = "Appearance",
                    icon = Icons.Filled.Palette,
                    colorScheme = colorScheme
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Theme Selector
                        SettingRow(
                            title = "Theme",
                            subtitle = theme.displayName,
                            icon = Icons.Filled.ColorLens,
                            colorScheme = colorScheme
                        ) {
                            ThemeSelector(
                                currentTheme = theme,
                                onThemeSelected = { themeProvider.onThemeSelected(it) },
                                colorScheme = colorScheme
                            )
                        }

                        Divider()

                        // Custom Theme Button
                        SettingRow(
                            title = "Custom Theme",
                            subtitle = themeProvider.customTheme?.let { "Customized" } ?: "Create your own theme",
                            icon = Icons.Filled.ColorLens,
                            colorScheme = colorScheme
                        ) {
                            Button(
                                onClick = { /* Open custom theme editor */ },
                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                    containerColor = colorScheme.primaryContainer,
                                    contentColor = colorScheme.onPrimaryContainer
                                )
                            ) {
                                Text(if (themeProvider.customTheme != null) "Edit Custom Theme" else "Create Custom Theme")
                            }
                        }
                    }
                }
            }

            // Widget Background Section
            item {
                SettingsSection(
                    title = "Widget Background",
                    icon = Icons.Filled.Widgets,
                    colorScheme = colorScheme
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        WidgetBackgroundSelector(
                            currentBackground = widgetBackground,
                            onBackgroundSelected = { themeProvider.onWidgetBackgroundSelected(it) },
                            colorScheme = colorScheme
                        )
                    }
                }
            }

            // Notifications Section
            item {
                SettingsSection(
                    title = "Notifications",
                    icon = Icons.Filled.Notifications,
                    colorScheme = colorScheme
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SettingRow(
                            title = "Lesson Reminders",
                            subtitle = "Get notified before lessons start",
                            icon = Icons.Filled.Notifications,
                            colorScheme = colorScheme
                        ) {
                            Switch(
                                checked = notificationsEnabled,
                                onCheckedChange = { settingsRepository.setNotificationsEnabled(it) },
                                colors = androidx.compose.material3.SwitchDefaults.colors(
                                    thumbColor = colorScheme.primary,
                                    trackColor = colorScheme.primaryContainer
                                )
                            )
                        }
                    }
                }
            }

            // Class Times Section
            item {
                SettingsSection(
                    title = "Class Times",
                    icon = Icons.Filled.ArrowForward,
                    colorScheme = colorScheme
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SettingRow(
                            title = "First Class Start Time",
                            subtitle = "When the first lesson begins",
                            icon = Icons.Filled.ArrowForward,
                            colorScheme = colorScheme
                        ) {
                            OutlinedTextField(
                                value = classStartTime,
                                onValueChange = { settingsRepository.setClassStartTime(it) },
                                modifier = Modifier.width(120.dp),
                                singleLine = true,
                                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
                            )
                        }

                        Divider()

                        SettingRow(
                            title = "Lesson Duration",
                            subtitle = "Length of each lesson in minutes",
                            icon = Icons.Filled.ArrowForward,
                            colorScheme = colorScheme
                        ) {
                            DurationSlider(
                                value = lessonDuration,
                                min = 30,
                                max = 180,
                                step = 5,
                                onValueChange = { settingsRepository.setLessonDuration(it) },
                                colorScheme = colorScheme
                            )
                        }

                        Divider()

                        SettingRow(
                            title = "Break Duration",
                            subtitle = "Length of breaks in minutes",
                            icon = Icons.Filled.ArrowForward,
                            colorScheme = colorScheme
                        ) {
                            DurationSlider(
                                value = breakDuration,
                                min = 5,
                                max = 60,
                                step = 5,
                                onValueChange = { settingsRepository.setBreakDuration(it) },
                                colorScheme = colorScheme
                            )
                        }
                    }
                }
            }

            // About Section
            item {
                SettingsSection(
                    title = "About",
                    icon = Icons.Filled.ArrowForward,
                    colorScheme = colorScheme
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SettingRow(
                            title = "Version",
                            subtitle = "1.0.0",
                            icon = Icons.Filled.ArrowForward,
                            colorScheme = colorScheme
                        ) { }

                        SettingRow(
                            title = "Privacy Policy",
                            subtitle = "Read our privacy policy",
                            icon = Icons.Filled.ArrowForward,
                            colorScheme = colorScheme
                        ) { /* Open privacy policy */ }

                        SettingRow(
                            title = "Open Source Licenses",
                            subtitle = "View third-party licenses",
                            icon = Icons.Filled.ArrowForward,
                            colorScheme = colorScheme
                        ) { /* Open licenses */ }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsSection(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    colorScheme: androidx.compose.material3.ColorScheme,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = colorScheme.primary,
                    modifier = Modifier.size(24.dp).padding(end = 12.dp)
                )
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onSurface
                )
            }
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 16.dp))
            content()
        }
    }
}

@Composable
private fun SettingRow(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    colorScheme: androidx.compose.material3.ColorScheme,
    trailing: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = colorScheme.onSurface.copy(alpha = 0.5f),
                modifier = Modifier.size(24.dp).padding(end = 12.dp)
            )
            Column {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    color = colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
        trailing()
    }
}

@Composable
private fun ThemeSelector(
    currentTheme: com.schedulewidget.domain.model.ThemeType,
    onThemeSelected: (com.schedulewidget.domain.model.ThemeType) -> Unit,
    colorScheme: androidx.compose.material3.ColorScheme
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 4.dp)
    ) {
        items(com.schedulewidget.domain.model.ThemeType.values()) { theme ->
            val isSelected = theme == currentTheme
            val themeColor = when (theme) {
                com.schedulewidget.domain.model.ThemeType.DEFAULT -> 0xFF6750A4
                com.schedulewidget.domain.model.ThemeType.GLASS -> 0xFF6750A4
                com.schedulewidget.domain.model.ThemeType.NEON -> 0xFF00FFFF
                com.schedulewidget.domain.model.ThemeType.OCEAN -> 0xFF006D77
                com.schedulewidget.domain.model.ThemeType.SUNSET -> 0xFFE85D04
                com.schedulewidget.domain.model.ThemeType.FOREST -> 0xFF2E7D32
                com.schedulewidget.domain.model.ThemeType.LAVENDER -> 0xFF7B1FA2
                com.schedulewidget.domain.model.ThemeType.MIDNIGHT -> 0xFF311B92
                com.schedulewidget.domain.model.ThemeType.ROSE -> 0xFFC2185B
                com.schedulewidget.domain.model.ThemeType.AMBER -> 0xFFFF8F00
                com.schedulewidget.domain.model.ThemeType.MONO -> 0xFF212121
            }

            Card(
                modifier = Modifier
                    .size(60.dp)
                    .background(
                        if (isSelected) Color(themeColor) else Color(themeColor).copy(alpha = 0.3f),
                        RoundedCornerShape(12.dp)
                    ),
                onClick = { onThemeSelected(theme) },
                colors = androidx.compose.material3.CardDefaults.cardColors(
                    containerColor = if (isSelected) Color(themeColor) else Color(themeColor).copy(alpha = 0.15f)
                ),
                shape = RoundedCornerShape(12.dp),
                elevation = androidx.compose.material3.CardDefaults.cardElevation(
                    defaultElevation = if (isSelected) 8.dp else 2.dp
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                ) {
                    Text(
                        text = theme.displayName.substring(0, 1).uppercase(),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) androidx.compose.ui.graphics.Color.White else Color(themeColor)
                    )
                }
            }
        }
    }
}

@Composable
private fun WidgetBackgroundSelector(
    currentBackground: com.schedulewidget.domain.model.WidgetBackground,
    onBackgroundSelected: (com.schedulewidget.domain.model.WidgetBackground) -> Unit,
    colorScheme: androidx.compose.material3.ColorScheme
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        com.schedulewidget.domain.model.WidgetBackground.values().forEach { background ->
            val isSelected = background == currentBackground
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
                            .size(24.dp)
                            .background(
                                when (background) {
                                    com.schedulewidget.domain.model.WidgetBackground.NEUTRAL -> 0x80000000
                                    com.schedulewidget.domain.model.WidgetBackground.THEMED -> colorScheme.primaryContainer.value
                                    com.schedulewidget.domain.model.WidgetBackground.TRANSPARENT -> 0x00000000
                                },
                                RoundedCornerShape(8.dp)
                            )
                            .border(if (isSelected) 2.dp else 0.dp, colorScheme.primary, RoundedCornerShape(8.dp))
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(horizontal = 12.dp))
                    Column {
                        Text(
                            text = background.displayName,
                            fontSize = 16.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = colorScheme.onSurface
                        )
                        Text(
                            text = when (background) {
                                com.schedulewidget.domain.model.WidgetBackground.NEUTRAL -> "Dark semi-transparent"
                                com.schedulewidget.domain.model.WidgetBackground.THEMED -> "Matches app theme"
                                com.schedulewidget.domain.model.WidgetBackground.TRANSPARENT -> "Fully transparent"
                            },
                            fontSize = 12.sp,
                            color = colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
                if (isSelected) {
                    Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = null,
                        tint = colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            .fillMaxWidth()
            .clickable { onBackgroundSelected(background) }
            .background(
                if (isSelected) colorScheme.primaryContainer.copy(alpha = 0.3f) else androidx.compose.ui.graphics.Color.Transparent,
                RoundedCornerShape(12.dp)
            )
        }
    }
}

@Composable
private fun DurationSlider(
    value: Int,
    min: Int,
    max: Int,
    step: Int,
    onValueChange: (Int) -> Unit,
    colorScheme: androidx.compose.material3.ColorScheme
) {
    var sliderValue by remember { mutableStateOf(value.toFloat()) }
    androidx.compose.runtime.LaunchedEffect(value) { sliderValue = value.toFloat() }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "${sliderValue.toInt()} min", fontSize = 14.sp, color = colorScheme.onSurface)
        }
        Slider(
            modifier = Modifier.fillMaxWidth(),
            value = sliderValue,
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = min.toFloat()..max.toFloat(),
            steps = ((max - min) / step),
            colors = androidx.compose.material3.SliderDefaults.colors(
                thumbColor = colorScheme.primary,
                trackColor = colorScheme.primaryContainer,
                activeTickColor = colorScheme.primary,
                inactiveTickColor = colorScheme.outlineVariant
            )
        )
    }
}