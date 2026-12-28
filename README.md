# Replixa Android SDK

Replixa is a customer-support platform: your team answers website chat, in-app chat and other channels from one
shared inbox. The Replixa Android SDK adds the Replixa chat to your Android app, connected to your Replixa workspace,
with the same conversation, team and settings as your website widget.

The SDK ships as one closed binary, the Android library `io.replixa:replixa-android`, published on Maven Central. The
same release files are also attached to each [GitHub release](https://github.com/TryDesk-org/replixa-android-sdk/releases)
of this repository. This repository holds the documentation and a sample app. It does not contain the SDK source code.

> **Before the first release:** version 1.0.0 is not published yet. Until it is on Maven Central, the dependency
> below and the sample app cannot be resolved.

## Requirements

- Android 7.0 (API level 24) or later on the device (`minSdk 24`); no core library desugaring needed
- Your app compiles against Android API level 37.2 or later (`compileSdk` 37 with minor API level 2, platform
  package `platforms;android-37.2`). The SDK is built and tested with `targetSdk 37`
- An Android Gradle Plugin that supports compileSdk minor API levels, and JDK 17 or later for the build. Version 1.0
  is built and tested with AGP 9.5.3, Gradle 9.9.4 and Kotlin 2.5.0
- Kotlin: the SDK is written in Kotlin and its API uses coroutines and `Flow`; Java callers have callback forms.
  To use the `ReplixaChat` composable, your module needs Jetpack Compose (the SDK is built with the Compose BOM
  2026.12.00, Compose 1.13). Opening the chat as an Activity needs no Compose setup in your app
- A Replixa workspace, its widget key (`wk_...`) and your app's application ID added to the workspace's list of mobile
  apps

## Installation

### Maven Central (recommended)

`settings.gradle.kts` needs only the default repositories:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}
```

Your app module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("io.replixa:replixa-android:1.0.0")
}
```

Groovy DSL (`build.gradle`):

```groovy
dependencies {
    implementation 'io.replixa:replixa-android:1.0.0'
}
```

Or with a version catalog (`gradle/libs.versions.toml`):

```toml
[versions]
replixa = "1.0.0"

[libraries]
replixa-android = { module = "io.replixa:replixa-android", version.ref = "replixa" }
```

```kotlin
dependencies {
    implementation(libs.replixa.android)
}
```

Every file on Maven Central is signed with GPG. Gradle downloads the SDK's own dependencies (OkHttp, kotlinx,
AndroidX, Compose) for you; see [NOTICES](NOTICES).

### Local AAR (fallback)

If your build cannot reach Maven Central, download `replixa-android-1.0.0.aar` (and its `.asc` signature) from the
[GitHub release](https://github.com/TryDesk-org/replixa-android-sdk/releases) `1.0.0`, put it in `app/libs/` and add
it **with the dependencies its POM declares**, because a plain AAR file carries no dependency information:

```kotlin
dependencies {
    implementation(files("libs/replixa-android-1.0.0.aar"))

    // Declared by io.replixa:replixa-android:1.0.0 (use these versions or newer):
    implementation(platform("androidx.compose:compose-bom:2026.12.00"))
    implementation("androidx.compose.runtime:runtime")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.activity:activity-compose:1.13.1")
    implementation("androidx.core:core:1.20.0")
    implementation("androidx.webkit:webkit:1.18.0")
    implementation("com.squareup.okhttp3:okhttp:5.5.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
}
```

Groovy DSL:

```groovy
dependencies {
    implementation files('libs/replixa-android-1.0.0.aar')
    implementation platform('androidx.compose:compose-bom:2026.12.00')
    implementation 'androidx.compose.runtime:runtime'
    implementation 'androidx.compose.foundation:foundation'
    implementation 'androidx.compose.ui:ui'
    implementation 'androidx.activity:activity-compose:1.13.1'
    implementation 'androidx.core:core:1.20.0'
    implementation 'androidx.webkit:webkit:1.18.0'
    implementation 'com.squareup.okhttp3:okhttp:5.5.1'
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0'
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0'
    implementation 'org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0'
}
```

Check the signature before you use the file (the public key is on `keys.openpgp.org`; fingerprint
`7C7E 4923 E741 3E65 2313 BCCB 3728 3391 2EF8 B490`):

```sh
gpg --keyserver hkps://keys.openpgp.org --recv-keys 7C7E4923E7413E652313BCCB372833912EF8B490
gpg --verify replixa-android-1.0.0.aar.asc replixa-android-1.0.0.aar
```

Add the AAR to your **application** module (Android Gradle Plugin does not allow local AAR files in library
modules). With the local AAR you update the SDK and its dependencies by hand. Prefer Maven Central when you can.

### ProGuard / R8

Nothing to add. The AAR ships its own consumer rules (`proguard.txt`), which R8 applies to your release build
automatically. The SDK adds only the `INTERNET` permission to your manifest; photos and files come through the system
pickers, and the camera through the system camera app.

## Quick start

### 1. Configure at launch

```kotlin
import android.app.Application
import io.replixa.android.Replixa

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        // Your workspace's widget key, from the Replixa dashboard. It is public; no secret ships in your app.
        Replixa.configure(this, websiteId = "YOUR_WIDGET_KEY")
    }
}
```

`configure` checks the key's shape (`wk_` and 8 to 32 hex characters) and the API URL at once and throws
`IllegalArgumentException` when one is wrong; the rest runs in the background and `ReplixaEvent.Ready` is sent when
the workspace settings are loaded. Register `App` with `android:name=".App"` in your manifest.

### 2. Open the chat from your own button

The SDK draws no floating button. Put the entry point wherever it fits your app:

```kotlin
// Views or Compose: opens the chat full screen as an Activity.
helpButton.setOnClickListener { Replixa.openChat(context) }

// Close it from code (the customer can also close it with the X):
Replixa.closeChat()
```

To show the chat inside your own Compose UI instead, use the composable. Give it the whole screen; it draws edge to
edge and handles the keyboard itself:

```kotlin
import io.replixa.android.ReplixaChat

if (showChat) {
    ReplixaChat(onClose = { showChat = false })
}
```

Show an unread badge on your button:

```kotlin
// Compose
val unread by Replixa.unreadCount.collectAsState()

// Views
lifecycleScope.launch {
    repeatOnLifecycle(Lifecycle.State.STARTED) {
        Replixa.unreadCount.collect { badge.text = "$it" }
    }
}
```

### 3. Identify your signed-in user

```kotlin
lifecycleScope.launch {
    val result = Replixa.identify(
        ReplixaUser(
            userId = user.id,
            email = user.email,
            name = user.name,
            signature = signatureFromYourServer, // HMAC-SHA256, computed on YOUR server
            signatureTs = signedAt,              // Unix seconds the server signed at
        ),
    )
    // result.verified is true when the signature matched.
}

Replixa.setCustomData(mapOf("plan" to "pro", "seats" to 3, "trial" to false))
```

Without a signature the user's details are stored as unverified. Never put your workspace's identity secret in the
app. See [Identifying users](docs/guides/identifying-users.md). Java callers use
`Replixa.identify(user, callback)`.

On logout:

```kotlin
Replixa.reset()
```

### 4. Options

```kotlin
Replixa.configure(
    this,
    websiteId = "YOUR_WIDGET_KEY",
    options = ReplixaOptions(
        colorScheme = ColorScheme.SYSTEM,      // WORKSPACE (default), SYSTEM, LIGHT or DARK
        locale = "en",                         // default: the device locale
        logLevel = LogLevel.INFO,              // NONE, ERROR (default), INFO, DEBUG
        welcomeMessage = "Hi! Ask us anything about your order.",
    ),
)
```

| Option | Default | What it does |
| --- | --- | --- |
| `apiUrl` | `https://api.replixa.io/v1` | Replixa API. HTTPS only. You normally leave it as is. |
| `colorScheme` | `ColorScheme.WORKSPACE` | `WORKSPACE` follows the colour mode set in your widget settings; `SYSTEM` follows the device; `LIGHT` / `DARK` force one. |
| `locale` | device locale | BCP 47 language tag sent with a new session. |
| `timezone` | device time zone | IANA time zone sent with a new session. |
| `logLevel` | `LogLevel.ERROR` | How much the SDK logs to Logcat (tag `Replixa`). Tokens, signatures and message text are never logged. |
| `welcomeMessage` | `null` | First bubble of the conversation and second line of the welcome screen, used only when your workspace has no welcome message of its own. |

### 5. Theming and dark mode

The chat takes its look from your workspace's widget settings in the Replixa dashboard, so the app and the website
widget match without code: accent colour (buttons, your customer's bubbles; text on the accent is picked for 4.5:1
contrast), header (agent or workspace), team photos, reply-time line, welcome texts, whether files are allowed and
the light or dark mode. Change them in the dashboard; apps pick them up on the next launch or foreground. There is no
accent option in code, so every app and the website stay consistent.

`ReplixaOptions.colorScheme` lets the app override the colour mode. The chat follows the system font size, TalkBack
and "Remove animations", and its layout is ready for right-to-left languages. See
[Customizing appearance](docs/guides/customizing-appearance.md).

### 6. Events

```kotlin
val subscription = Replixa.addListener { event ->
    when (event) {
        is ReplixaEvent.MessageReceived -> showInAppBanner(event.message.senderName, event.preview)
        is ReplixaEvent.UnreadChanged -> updateBadge(event.count)
        is ReplixaEvent.Error -> Log.w("MyApp", "Replixa", event.error)
        else -> Unit
    }
}
// Listeners run on a background thread: switch to the main thread before you touch views.
// Call subscription.cancel() to stop.
```

From coroutines, collect `Replixa.events` (a hot `SharedFlow`; subscribe before the action you want to observe).

## Screenshots

Screenshots of the welcome screen, conversation, attachments, pre-chat form and offline state, in light and dark,
will be added here (in `docs/screenshots/`) with the 1.0.0 release.

Screenshots use sample data and the default accent colour; your chat uses your workspace's settings.

## What is in 1.0

- One conversation per user, like the website widget: welcome screen, pre-chat form, conversation, typing,
  delivery states, attachments (images and PDF), offline queue and reconnect, unread count, events.
- Not yet: push notifications, a list of past conversations, the help center and read receipts. See the
  [changelog](CHANGELOG.md).

## Privacy and data

The SDK sends to the Replixa service only the data needed to provide chat: messages, attachments, visitor
identifiers, and the device and app information you configure. All traffic uses TLS. The SDK does not track users,
uses no advertising identifier and has no third-party analytics.

You are responsible for disclosing this processing in your app's privacy notice and in the Google Play Data safety
form. See [Privacy and data](docs/guides/privacy-and-data.md) for the data types to declare.

## Documentation

- Guides: [Getting started](docs/guides/getting-started.md) ·
  [Identifying users](docs/guides/identifying-users.md) ·
  [Customizing appearance](docs/guides/customizing-appearance.md) ·
  [Welcome message](docs/guides/welcome-message.md) ·
  [Attachments](docs/guides/attachments.md) ·
  [Privacy and data](docs/guides/privacy-and-data.md) ·
  [Troubleshooting](docs/guides/troubleshooting.md)
- [API reference](docs/api/README.md): every public type, function, property and option
- [Sample app](sample/README.md)
- [Changelog](CHANGELOG.md)

## Support

Questions and bug reports: support@replixa.io. Security issues: see [SECURITY.md](SECURITY.md).

## License

The SDK (`io.replixa:replixa-android`) is proprietary and licensed under the [Replixa SDK License](LICENSE).
Third-party notices are in [NOTICES](NOTICES). The sample app in `sample/` and the code snippets in the documentation
are licensed under the [MIT License](LICENSE-SAMPLES).

Replixa™ is a trademark of Replixa FZE.
