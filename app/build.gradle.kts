plugins {
    // Плагины для Android, Kotlin и Jetpack Compose
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    // Namespace приложения
    namespace = "com.example.mycity"
    // Версия SDK для компиляции
    compileSdk = 35

    defaultConfig {
        // Идентификатор приложения
        applicationId = "com.example.mycity"
        // Минимальная поддерживаемая версия Android (API 24 - Android 7.0)
        minSdk = 24
        // Целевая версия Android
        targetSdk = 35
        // Версия приложения
        versionCode = 1
        versionName = "1.0"

        // Тестовый runner для Android JUnit
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            // Отключение минификации для релиза (можно включить позже)
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // Настройки компиляции для Java и Kotlin
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }

    // Включение поддержки Jetpack Compose
    buildFeatures {
        compose = true
    }
}

dependencies {
    // Основные зависимости AndroidX
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    // Зависимости для Jetpack Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // ViewModel для Compose
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // Navigation для Compose
    implementation(libs.androidx.navigation.compose)

    implementation(libs.coil.compose)

    // Тестовые зависимости
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)

    // Инструменты для отладки Compose
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}