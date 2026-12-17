package com.schedulewidget.presentation.onboarding

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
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
import androidx.navigation.compose.NavController
import com.schedulewidget.presentation.theme.ThemeProvider
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.ArrowForward
import androidx.compose.material3.icons.filled.Close
import androidx.compose.material3.icons.filled.Image
import androidx.compose.material3.icons.filled.PhotoLibrary
import androidx.compose.material3.icons.filled.Widgets

@Composable
fun OnboardingScreen(
    onFinish: () -> Unit,
    navController: NavController,
    themeProvider: ThemeProvider
) {
    val currentPage = remember { mutableStateOf(0) }
    val pages = remember { onboardingPages() }

    val progress by animateFloatAsState(
        targetValue = currentPage.value.toFloat(),
        animationSpec = tween(300)
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Page indicator
            Row(
                modifier = Modifier.padding(bottom = 32.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                pages.indices.forEach { index ->
                    val isActive = index == currentPage.value
                    val indicatorProgress = if (index == currentPage.value) progress - index else 0f
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 24.dp else 8.dp, 8.dp)
                            .padding(horizontal = 4.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Box(
                            modifier = Modifier
                                .height(8.dp)
                                .width((8 + (if (isActive) 16 * indicatorProgress.coerceIn(0f, 1f) else 0f)).dp)
                                .background(themeProvider.getColorScheme().primary)
                        )
                    }
                }
            }

            // Content
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .weight(1f)
            ) {
                pages[currentPage.value](
                    themeProvider = themeProvider,
                    onNext = {
                        if (currentPage.value < pages.size - 1) {
                            currentPage.value++
                        } else {
                            onFinish()
                        }
                    },
                    onSkip = onFinish
                )
            }

            // Navigation buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Skip",
                    fontWeight = FontWeight.Medium,
                    color = themeProvider.getColorScheme().onSurface.copy(alpha = 0.6f),
                    onClick = onFinish
                )

                Button(
                    onClick = {
                        if (currentPage.value < pages.size - 1) {
                            currentPage.value++
                        } else {
                            onFinish()
                        }
                    },
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = themeProvider.getColorScheme().primary,
                        contentColor = themeProvider.getColorScheme().onPrimary
                    )
                ) {
                    Text(text = if (currentPage.value < pages.size - 1) "Next" else "Get Started")
                }
            }
        }
    }
}

private fun onboardingPages() = listOf(
    { themeProvider: ThemeProvider, onNext: () -> Unit, onSkip: () -> Unit ->
        OnboardingPage(
            icon = Icons.Filled.PhotoLibrary,
            title = "Add Schedule Photo",
            description = "Select a photo of your schedule from gallery. The app will automatically recognize lessons and breaks.",
            themeProvider = themeProvider
        )
    },
    { themeProvider: ThemeProvider, onNext: () -> Unit, onSkip: () -> Unit ->
        OnboardingPage(
            icon = Icons.Filled.Widgets,
            title = "Home Screen Widget",
            description = "Add the widget to your home screen to see current lesson, upcoming classes, and breaks at a glance.",
            themeProvider = themeProvider
        )
    },
    { themeProvider: ThemeProvider, onNext: () -> Unit, onSkip: () -> Unit ->
        OnboardingPage(
            icon = Icons.Filled.Image,
            title = "Customize Your Experience",
            description = "Choose from 10 beautiful themes or create your own. Customize widget background to match your style.",
            themeProvider = themeProvider
        )
    }
)

@Composable
private fun OnboardingPage(
    icon: ImageVector,
    title: String,
    description: String,
    themeProvider: ThemeProvider
) {
    val colorScheme = themeProvider.getColorScheme()
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.size(120.dp),
            colors = androidx.compose.material3.CardDefaults.cardColors(
                containerColor = colorScheme.primaryContainer,
                contentColor = colorScheme.onPrimaryContainer
            ),
            shape = RoundedCornerShape(60.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.padding(32.dp),
                tint = colorScheme.primary
            )
        }

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 32.dp))

        Text(
            text = title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 16.dp))

        Text(
            text = description,
            fontSize = 16.sp,
            color = colorScheme.onSurface.copy(alpha = 0.8f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
    }
}