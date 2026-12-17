package com.schedulewidget.presentation.theme

import android.content.Context
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.schedulewidget.domain.model.CustomTheme
import com.schedulewidget.domain.model.ThemeType
import com.schedulewidget.domain.model.WidgetBackground
import com.schedulewidget.domain.repository.SettingsRepository
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Flowable
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ThemeProvider @Inject constructor(
    val settingsRepository: SettingsRepository
) {

    private val disposable = CompositeDisposable()

    var themeType: ThemeType = ThemeType.DEFAULT
        private set

    var widgetBackground: WidgetBackground = WidgetBackground.NEUTRAL
        private set

    var customTheme: CustomTheme? = null
        private set

    val isDarkTheme = false

    init {
        observeSettings()
    }

    private fun observeSettings() {
        disposable.add(
            settingsRepository.theme
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe { themeType = it }
        )

        disposable.add(
            settingsRepository.widgetBackground
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe { widgetBackground = it }
        )

        disposable.add(
            settingsRepository.customTheme
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe { customTheme = it }
        )
    }

    fun getColorScheme(): androidx.compose.material3.ColorScheme {
        return when {
            customTheme != null -> customTheme!!.toColorScheme()
            themeType == ThemeType.GLASS -> glassColorScheme()
            themeType == ThemeType.NEON -> neonColorScheme()
            themeType == ThemeType.OCEAN -> oceanColorScheme()
            themeType == ThemeType.SUNSET -> sunsetColorScheme()
            themeType == ThemeType.FOREST -> forestColorScheme()
            themeType == ThemeType.LAVENDER -> lavenderColorScheme()
            themeType == ThemeType.MIDNIGHT -> midnightColorScheme()
            themeType == ThemeType.ROSE -> roseColorScheme()
            themeType == ThemeType.AMBER -> amberColorScheme()
            themeType == ThemeType.MONO -> monoColorScheme()
            else -> lightColorScheme()
        }
    }

    private fun glassColorScheme() = lightColorScheme(
        primary = Color(0xFF6750A4),
        primaryContainer = Color(0x80EADDFF),
        secondary = Color(0xFF625B71),
        secondaryContainer = Color(0x80E8DEF8),
        tertiary = Color(0xFF7D5260),
        tertiaryContainer = Color(0x80FFD8E4),
        surface = Color(0x80FFFFFF),
        surfaceVariant = Color(0x80E7E0EC),
        background = Color(0xFFFFFBFE)
    )

    private fun neonColorScheme() = lightColorScheme(
        primary = Color(0xFF00FFFF),
        primaryContainer = Color(0xFF00CCCC),
        secondary = Color(0xFFFF00FF),
        secondaryContainer = Color(0xFFCC00CC),
        tertiary = Color(0xFFFFFF00),
        tertiaryContainer = Color(0xFFCCCC00),
        error = Color(0xFFFF0040),
        surface = Color(0xFF0D0D0D),
        background = Color(0xFF000000),
        onSurface = Color(0xFFFFFFFF),
        onBackground = Color(0xFFFFFFFF)
    )

    private fun oceanColorScheme() = lightColorScheme(
        primary = Color(0xFF006D77),
        primaryContainer = Color(0xFF83C5BE),
        secondary = Color(0xFF008F9E),
        secondaryContainer = Color(0xFFB4E0E6),
        tertiary = Color(0xFFEDF6F9),
        tertiaryContainer = Color(0xFF2D6A6F),
        surface = Color(0xFFF0F9FA),
        background = Color(0xFFE0F2F1)
    )

    private fun sunsetColorScheme() = lightColorScheme(
        primary = Color(0xFFE85D04),
        primaryContainer = Color(0xFFFFD8A8),
        secondary = Color(0xFFFF8C42),
        secondaryContainer = Color(0xFFFFE0B2),
        tertiary = Color(0xFFFFB74D),
        tertiaryContainer = Color(0xFFFFF3E0),
        surface = Color(0xFFFFF8E1),
        background = Color(0xFFFFF3E0)
    )

    private fun forestColorScheme() = lightColorScheme(
        primary = Color(0xFF2E7D32),
        primaryContainer = Color(0xFFA5D6A7),
        secondary = Color(0xFF388E3C),
        secondaryContainer = Color(0xFFC8E6C9),
        tertiary = Color(0xFF558B2F),
        tertiaryContainer = Color(0xFFDCEDC8),
        surface = Color(0xFFE8F5E9),
        background = Color(0xFFF1F8E9)
    )

    private fun lavenderColorScheme() = lightColorScheme(
        primary = Color(0xFF7B1FA2),
        primaryContainer = Color(0xFFE1BEE7),
        secondary = Color(0xFF8E24AA),
        secondaryContainer = Color(0xFFF3E5F5),
        tertiary = Color(0xFF6A1B9A),
        tertiaryContainer = Color(0xFFFCE4EC),
        surface = Color(0xFFFAF3FD),
        background = Color(0xFFF3E5F5)
    )

    private fun midnightColorScheme() = darkColorScheme(
        primary = Color(0xFFB39DDB),
        primaryContainer = Color(0xFF311B92),
        secondary = Color(0xFF9575CD),
        secondaryContainer = Color(0xFF1A237E),
        tertiary = Color(0xFF7986CB),
        tertiaryContainer = Color(0xFF283593),
        surface = Color(0xFF1A1A2E),
        background = Color(0xFF0F0F1A)
    )

    private fun roseColorScheme() = lightColorScheme(
        primary = Color(0xFFC2185B),
        primaryContainer = Color(0xFFF8BBD0),
        secondary = Color(0xFFE91E63),
        secondaryContainer = Color(0xFFFCE4EC),
        tertiary = Color(0xFFAD1457),
        tertiaryContainer = Color(0xFFFCE4EC),
        surface = Color(0xFFFDF0F4),
        background = Color(0xFFFCE4EC)
    )

    private fun amberColorScheme() = lightColorScheme(
        primary = Color(0xFFFF8F00),
        primaryContainer = Color(0xFFFFE082),
        secondary = Color(0xFFFFA000),
        secondaryContainer = Color(0xFFFFF8E1),
        tertiary = Color(0xFFFF6F00),
        tertiaryContainer = Color(0xFFFFF3E0),
        surface = Color(0xFFFFFCF0),
        background = Color(0xFFFFF8E1)
    )

    private fun monoColorScheme() = lightColorScheme(
        primary = Color(0xFF212121),
        primaryContainer = Color(0xFFE0E0E0),
        secondary = Color(0xFF424242),
        secondaryContainer = Color(0xFFBDBDBD),
        tertiary = Color(0xFF616161),
        tertiaryContainer = Color(0xFF9E9E9E),
        surface = Color(0xFFFFFFFF),
        background = Color(0xFFFAFAFA),
        onSurface = Color(0xFF212121),
        onBackground = Color(0xFF212121)
    )

    fun onThemeSelected(theme: ThemeType) {
        settingsRepository.setTheme(theme)
    }

    fun onWidgetBackgroundSelected(background: WidgetBackground) {
        settingsRepository.setWidgetBackground(background)
    }

    fun onCustomThemeSaved(theme: CustomTheme?) {
        settingsRepository.setCustomTheme(theme)
    }

    fun getWidgetBackgroundColor(): Int {
        return when (widgetBackground) {
            WidgetBackground.NEUTRAL -> 0x80000000
            WidgetBackground.THEMED -> getColorScheme().surface.value
            WidgetBackground.TRANSPARENT -> 0x00000000
        }
    }

    fun cleanup() {
        disposable.clear()
    }
}