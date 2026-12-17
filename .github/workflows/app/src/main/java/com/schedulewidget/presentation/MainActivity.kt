package com.schedulewidget.presentation

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.schedulewidget.R
import com.schedulewidget.domain.usecase.GetScheduleUseCase
import com.schedulewidget.domain.usecase.ProcessScheduleUseCase
import com.schedulewidget.domain.usecase.SaveScheduleUseCase
import com.schedulewidget.presentation.onboarding.OnboardingScreen
import com.schedulewidget.presentation.schedule.MainScreen
import com.schedulewidget.presentation.schedule.ScheduleEditorScreen
import com.schedulewidget.presentation.settings.SettingsScreen
import com.schedulewidget.presentation.theme.ThemeProvider
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            result.data?.data?.let { uri ->
                processImageUri(uri)
            }
        }
    }

    @Inject lateinit var themeProvider: ThemeProvider
    @Inject lateinit var getScheduleUseCase: GetScheduleUseCase
    @Inject lateinit var processScheduleUseCase: ProcessScheduleUseCase
    @Inject lateinit var saveScheduleUseCase: SaveScheduleUseCase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    ScheduleWidgetApp(
                        themeProvider = themeProvider,
                        getScheduleUseCase = getScheduleUseCase,
                        processScheduleUseCase = processScheduleUseCase,
                        pickImageLauncher = pickImageLauncher
                    )
                }
            }
        }
    }

    private fun processImageUri(uri: Uri) {
        lifecycleScope.launch {
            val result = processScheduleUseCase(uri)
            if (result.isSuccess) {
                // Schedule updated, widget will update via observer
            }
        }
    }
}

@Composable
fun ScheduleWidgetApp(
    themeProvider: ThemeProvider,
    getScheduleUseCase: GetScheduleUseCase,
    processScheduleUseCase: ProcessScheduleUseCase,
    pickImageLauncher: androidx.activity.result.ActivityResultLauncher<Intent>
) {
    val navController = rememberNavController()
    val schedule by getScheduleUseCase.observe().collectAsStateWithLifecycle(null)
    val onboardingCompleted by themeProvider.settingsRepository.onboardingCompleted
        .subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io())
        .observeOn(io.reactivex.rxjava3.android.schedulers.AndroidSchedulers.mainThread())
        .collectAsStateWithLifecycle(false)

    val colorScheme = themeProvider.getColorScheme()
    MaterialTheme(colorScheme = colorScheme) {
        NavHost(navController, startDestination = if (onboardingCompleted) "main" else "onboarding") {
            composable("onboarding") {
                OnboardingScreen(
                    onFinish = { themeProvider.settingsRepository.setOnboardingCompleted(true) },
                    navController = navController,
                    themeProvider = themeProvider
                )
            }
            composable("main") {
                MainScreen(
                    schedule = schedule,
                    onAddPhoto = { pickImageLauncher.launch(Intent(Intent.ACTION_PICK).apply {
                        type = "image/*"
                    }) },
                    onEditSchedule = { navController.navigate("editor") },
                    onSettings = { navController.navigate("settings") },
                    themeProvider = themeProvider
                )
            }
            composable("editor") {
                ScheduleEditorScreen(
                    schedule = schedule,
                    onSave = { updatedSchedule ->
                        saveScheduleUseCase(updatedSchedule)
                        navController.popBackStack()
                    },
                    onCancel = { navController.popBackStack() },
                    themeProvider = themeProvider
                )
            }
            composable("settings") {
                SettingsScreen(
                    themeProvider = themeProvider,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}