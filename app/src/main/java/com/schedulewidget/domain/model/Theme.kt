package com.schedulewidget.domain.model

import androidx.compose.ui.graphics.Color
import kotlinx.serialization.Serializable

enum class ThemeType(val displayName: String, val description: String) {
    DEFAULT("Default", "Material 3 default theme"),
    GLASS("Glass", "Translucent glassmorphism"),
    NEON("Neon", "Bright neon glow effects"),
    OCEAN("Ocean", "Deep blue ocean tones"),
    SUNSET("Sunset", "Warm sunset gradients"),
    FOREST("Forest", "Natural green forest"),
    LAVENDER("Lavender", "Soft purple hues"),
    MIDNIGHT("Midnight", "Dark midnight blue"),
    ROSE("Rose", "Elegant rose pink"),
    AMBER("Amber", "Golden amber warmth"),
    MONO("Monochrome", "Clean black & white")
}

@Serializable
data class CustomTheme(
    val primary: Int = 0xFF6750A4,
    val onPrimary: Int = 0xFFFFFFFF,
    val primaryContainer: Int = 0xFFEADDFF,
    val onPrimaryContainer: Int = 0xFF21005D,
    val secondary: Int = 0xFF625B71,
    val onSecondary: Int = 0xFFFFFFFF,
    val secondaryContainer: Int = 0xFFE8DEF8,
    val onSecondaryContainer: Int = 0xFF1D192B,
    val tertiary: Int = 0xFF7D5260,
    val onTertiary: Int = 0xFFFFFFFF,
    val tertiaryContainer: Int = 0xFFFFD8E4,
    val onTertiaryContainer: Int = 0xFF31111D,
    val error: Int = 0xFFB3261E,
    val onError: Int = 0xFFFFFFFF,
    val errorContainer: Int = 0xFFF9DEDC,
    val onErrorContainer: Int = 0xFF410E0B,
    val background: Int = 0xFFFFFBFE,
    val onBackground: Int = 0xFF1C1B1F,
    val surface: Int = 0xFFFFFBFE,
    val onSurface: Int = 0xFF1C1B1F,
    val surfaceVariant: Int = 0xFFE7E0EC,
    val onSurfaceVariant: Int = 0xFF49454F,
    val outline: Int = 0xFF79747E,
    val outlineVariant: Int = 0xFFCAC4D0,
    val shadow: Int = 0xFF000000,
    val scrim: Int = 0xFF000000,
    val inverseSurface: Int = 0xFF313033,
    val inverseOnSurface: Int = 0xFFF4EFF4,
    val inversePrimary: Int = 0xFFD0BCFF,
    val isDark: Boolean = false
) {
    fun toColorScheme(): androidx.compose.material3.ColorScheme {
        return androidx.compose.material3.ColorScheme(
            primary = Color(primary),
            onPrimary = Color(onPrimary),
            primaryContainer = Color(primaryContainer),
            onPrimaryContainer = Color(onPrimaryContainer),
            secondary = Color(secondary),
            onSecondary = Color(onSecondary),
            secondaryContainer = Color(secondaryContainer),
            onSecondaryContainer = Color(onSecondaryContainer),
            tertiary = Color(tertiary),
            onTertiary = Color(onTertiary),
            tertiaryContainer = Color(tertiaryContainer),
            onTertiaryContainer = Color(onTertiaryContainer),
            error = Color(error),
            onError = Color(onError),
            errorContainer = Color(errorContainer),
            onErrorContainer = Color(onErrorContainer),
            background = Color(background),
            onBackground = Color(onBackground),
            surface = Color(surface),
            onSurface = Color(onSurface),
            surfaceVariant = Color(surfaceVariant),
            onSurfaceVariant = Color(onSurfaceVariant),
            outline = Color(outline),
            outlineVariant = Color(outlineVariant),
            shadow = Color(shadow),
            scrim = Color(scrim),
            inverseSurface = Color(inverseSurface),
            inverseOnSurface = Color(inverseOnSurface),
            inversePrimary = Color(inversePrimary),
            surfaceTint = Color(primary)
        )
    }

    companion object {
        fun fromColorScheme(scheme: androidx.compose.material3.ColorScheme, isDark: Boolean): CustomTheme {
            return CustomTheme(
                primary = scheme.primary.value,
                onPrimary = scheme.onPrimary.value,
                primaryContainer = scheme.primaryContainer.value,
                onPrimaryContainer = scheme.onPrimaryContainer.value,
                secondary = scheme.secondary.value,
                onSecondary = scheme.onSecondary.value,
                secondaryContainer = scheme.secondaryContainer.value,
                onSecondaryContainer = scheme.onSecondaryContainer.value,
                tertiary = scheme.tertiary.value,
                onTertiary = scheme.onTertiary.value,
                tertiaryContainer = scheme.tertiaryContainer.value,
                onTertiaryContainer = scheme.onTertiaryContainer.value,
                error = scheme.error.value,
                onError = scheme.onError.value,
                errorContainer = scheme.errorContainer.value,
                onErrorContainer = scheme.onErrorContainer.value,
                background = scheme.background.value,
                onBackground = scheme.onBackground.value,
                surface = scheme.surface.value,
                onSurface = scheme.onSurface.value,
                surfaceVariant = scheme.surfaceVariant.value,
                onSurfaceVariant = scheme.onSurfaceVariant.value,
                outline = scheme.outline.value,
                outlineVariant = scheme.outlineVariant.value,
                shadow = scheme.shadow.value,
                scrim = scheme.scrim.value,
                inverseSurface = scheme.inverseSurface.value,
                inverseOnSurface = scheme.inverseOnSurface.value,
                inversePrimary = scheme.inversePrimary.value,
                isDark = isDark
            )
        }

        val defaultLight: CustomTheme = CustomTheme(isDark = false)
        val defaultDark: CustomTheme = CustomTheme(
            primary = 0xFFD0BCFF,
            onPrimary = 0xFF381E72,
            primaryContainer = 0xFF4F378B,
            onPrimaryContainer = 0xFFEADDFF,
            secondary = 0xFFCCC2DC,
            onSecondary = 0xFF332D41,
            secondaryContainer = 0xFF4A4458,
            onSecondaryContainer = 0xFFE8DEF8,
            tertiary = 0xFFEFB8C8,
            onTertiary = 0xFF4A2531,
            tertiaryContainer = 0xFF633B48,
            onTertiaryContainer = 0xFFFFD8E4,
            error = 0xFFF2B8B5,
            onError = 0xFF601410,
            errorContainer = 0xFF8C1D18,
            onErrorContainer = 0xFFF9DEDC,
            background = 0xFF1C1B1F,
            onBackground = 0xFFE6E1E5,
            surface = 0xFF1C1B1F,
            onSurface = 0xFFE6E1E5,
            surfaceVariant = 0xFF49454F,
            onSurfaceVariant = 0xFFCAC4D0,
            outline = 0xFF938F99,
            outlineVariant = 0xFF49454F,
            shadow = 0xFF000000,
            scrim = 0xFF000000,
            inverseSurface = 0xFFE6E1E5,
            inverseOnSurface = 0xFF313033,
            inversePrimary = 0xFF6750A4,
            isDark = true
        )
    }
}

enum class WidgetBackground(val displayName: String) {
    NEUTRAL("Neutral"),
    THEMED("Match Theme"),
    TRANSPARENT("Transparent")
}