plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    kotlin("kapt")
}

android {
    namespace = "com.example.minandroidapp"
    compileSdk = 36

    defaultConfig {
        val fallbackVersionCode = providers.gradleProperty("APP_VERSION_CODE")
            .map(String::toInt)
            .getOrElse(1)
        val fallbackVersionName = providers.gradleProperty("APP_VERSION_NAME")
            .getOrElse("1.0.0")
        val suppliedVersionCode = project.findProperty("versionCode") as String?
        val suppliedVersionName = project.findProperty("versionName") as String?

        applicationId = "com.example.minandroidapp"
        minSdk = 24
        targetSdk = 34
        versionCode = suppliedVersionCode?.toIntOrNull() ?: fallbackVersionCode
        versionName = suppliedVersionName ?: fallbackVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }

    buildFeatures {
        viewBinding = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    implementation(libs.core.ktx)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)
    implementation(libs.recyclerview)
    implementation(libs.coroutines.android)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    kapt(libs.room.compiler)
    implementation(libs.play.services.location)
    coreLibraryDesugaring(libs.desugar.jdk)
    implementation(libs.fragment.ktx)
    implementation(libs.osmdroid.android)

    testImplementation(libs.junit4)
    testImplementation(libs.mockk)
    testImplementation(libs.coroutines.test)
    testImplementation(libs.arch.core.testing)
    testImplementation(libs.turbine)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.espresso.core)
}
