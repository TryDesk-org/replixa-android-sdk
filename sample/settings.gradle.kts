// SPDX-License-Identifier: MIT
// Replixa Android SDK sample app. Copyright (c) [YEAR] Replixa FZE. See LICENSE-SAMPLES.

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // Optional: test a local copy of the release files, e.g. -PreplixaRepo=/path/to/maven-repo
        providers.gradleProperty("replixaRepo").orNull?.let { maven { url = uri(it) } }
    }
}

rootProject.name = "replixa-android-sample"
include(":app")
