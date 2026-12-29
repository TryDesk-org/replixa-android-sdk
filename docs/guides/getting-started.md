# Getting started

This guide takes you from an empty project to a working chat in your Android app.

## 1. Prepare your workspace

In the Replixa dashboard:

1. Open your website's install settings and copy the **widget key**. It starts with `wk_`. It is public: it
   identifies your workspace and is safe to ship in your app.
2. Add your app's **application ID** (for example `com.yourcompany.yourapp`) to the workspace's list of **mobile
   apps**. The Replixa API refuses apps that are not on this list. If your debug build uses an
   `applicationIdSuffix` (for example `.debug`), add that ID too.

## 2. Add the SDK

Make sure `mavenCentral()` is in your repositories (`settings.gradle.kts`), then add the dependency to your app
module:

```kotlin
dependencies {
    implementation("io.replixa:replixa-android:1.0.0")
}
```

Your app module must compile against API level 37.2 or later:

```kotlin
android {
    compileSdk {
        version = release(37) { minorApiLevel = 2 }
    }
    defaultConfig {
        minSdk = 24 // or higher
    }
}
```

No permission and no ProGuard / R8 rule to add: the SDK brings `INTERNET` and its consumer rules with it. If your
build cannot use Maven Central, see [Local AAR](../../README.md#local-aar-fallback).

## 3. Configure at launch

Create an `Application` class (or use yours) and call `configure` once:

```kotlin
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        Replixa.configure(this, websiteId = "YOUR_WIDGET_KEY")
    }
}
```

```xml
<application android:name=".App" ...>
```

`configure` throws `IllegalArgumentException` at once for a malformed widget key; everything else (loading your
widget settings, resuming a returning visitor) runs in the background. To check that it worked, listen for
`ReplixaEvent.Ready`:

```kotlin
Replixa.addListener { event ->
    if (event is ReplixaEvent.Ready) Log.d("MyApp", "Replixa ready")
    if (event is ReplixaEvent.Error) Log.w("MyApp", "Replixa", event.error)
}
```

## 4. Open the chat

The SDK draws no floating button; open the chat from your own UI.

```kotlin
// From a view or anywhere you have a Context: full-screen Activity.
helpButton.setOnClickListener { Replixa.openChat(it.context) }
```

Or embed it in Compose:

```kotlin
var showChat by rememberSaveable { mutableStateOf(false) }
if (showChat) {
    BackHandler { showChat = false }
    ReplixaChat(onClose = { showChat = false })
}
```

`ReplixaChat` should fill the screen; your Activity should call `enableEdgeToEdge()` and use
`android:windowSoftInputMode="adjustResize"` so the keyboard does not cover the message field.

## 5. Show an unread badge

```kotlin
// Compose
val unread by Replixa.unreadCount.collectAsState()
BadgedHelpButton(count = unread, onClick = { Replixa.openChat(context) })

// Views
lifecycleScope.launch {
    repeatOnLifecycle(Lifecycle.State.STARTED) {
        Replixa.unreadCount.collect { count ->
            badge.isVisible = count > 0
            badge.text = "$count"
        }
    }
}
```

The count survives app restarts and goes to 0 while the chat is on screen.

## 6. Identify your users (recommended)

When your user is signed in, pass their details so your team sees who they are. See
[Identifying users](identifying-users.md).

```kotlin
lifecycleScope.launch {
    Replixa.identify(ReplixaUser(userId = user.id, email = user.email, name = user.name))
}
```

Call `Replixa.reset()` when they sign out.

## Next steps

- [Customizing appearance](customizing-appearance.md)
- [Welcome message](welcome-message.md)
- [Attachments](attachments.md)
- [Privacy and data](privacy-and-data.md): what to declare in the Google Play Data safety form
- [Troubleshooting](troubleshooting.md)
- [API reference](../api/README.md)
