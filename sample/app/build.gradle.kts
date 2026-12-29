// SPDX-License-Identifier: MIT
// Replixa Android SDK sample app. Copyright (c) [YEAR] Replixa FZE. See LICENSE-SAMPLES.

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "io.replixa.sample"
    // The SDK is compiled against API 37.2, so apps that use it compile against 37.2 or later.
    compileSdk {
        version = release(libs.versions.android.compileSdk.get().toInt()) {
            minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
        }
    }
    defaultConfig {
        // Add this application ID to your workspace's mobile apps in the Replixa dashboard, or change it to yours.
        applicationId = "io.replixa.sample"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes {
        release {
            // Shows that the SDK's own consumer rules are enough: the app adds no Replixa rule.
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    buildFeatures { compose = true }
}

dependencies {
    implementation(libs.replixa.android)
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.foundation)
    implementation(libs.compose.ui)
    implementation(libs.androidx.activity.compose)
}
