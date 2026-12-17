plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.serialization)   // compose УБРАН
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.kapt)
}

Файл 2: https://github.com/RedStone-540/Calvio/blob/main/settings.gradle.kts
            if (requested.id.id == "org.jetbrains.kotlin.kapt") {
                useModule("org.jetbrains.kotlin:kotlin-gradle-plugin:2.0.0")
            }
            // compose resolution strategy УБРАН
            if (requested.id.id == "com.google.dagger.hilt.android") {
