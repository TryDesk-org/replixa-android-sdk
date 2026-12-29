# Replixa Android sample app

A minimal Jetpack Compose app that uses the released SDK from Maven Central (`io.replixa:replixa-android:1.0.0`).
It shows the two ways to show the chat, an unread count, `identify` with a test user and `reset`.

> Until version 1.0.0 is published on Maven Central, this project cannot resolve the SDK and does not build.

## Run it

1. Requirements: Android Studio or the command line with JDK 17 or later, and the Android SDK platform
   `platforms;android-37.2`.
2. In the Replixa dashboard, add the application ID `io.replixa.sample` to your workspace's mobile apps (or change
   `applicationId` in `app/build.gradle.kts` to an ID you have added).
3. Put your workspace's widget key in `app/src/main/kotlin/io/replixa/sample/SampleApp.kt`:

   ```kotlin
   const val WIDGET_KEY = "YOUR_WIDGET_KEY"
   ```

4. Build and install:

   ```sh
   cd sample
   ./gradlew :app:installDebug
   ```

`./gradlew :app:assembleRelease` builds a minified release APK (signed with the debug key) to show that the SDK's own
R8 rules are enough.

## What to look at

- `SampleApp.kt`: `Replixa.configure` in `Application.onCreate`, with `ReplixaOptions(welcomeMessage = ...)`.
- `MainActivity.kt`: the app's own buttons. "Open chat (Activity)" calls `Replixa.openChat(context)`; "Open chat
  (embedded composable)" shows `ReplixaChat(onClose = ...)` full screen; the unread count comes from
  `Replixa.unreadCount.collectAsState()`.

## Licence

The sample app is licensed under the MIT License ([LICENSE-SAMPLES](../LICENSE-SAMPLES)). The SDK it depends on is
licensed under the [Replixa SDK License](../LICENSE).
