# Replixa

```kotlin
package io.replixa.android

public object Replixa
```

The SDK entry point. `Replixa` is a singleton on top of one shared [`ReplixaClient`](ReplixaClient.md)
(`Replixa.client`), created on the first `configure` call. Every Java-friendly member is `@JvmStatic`, so Java code
calls `Replixa.openChat(context)` directly.

**Call order.** Call `configure` once, as early as possible (in `Application.onCreate`). Every other member reads
`Replixa.client`, which throws `IllegalStateException` until `configure` has been called.

```kotlin
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        Replixa.configure(this, websiteId = "YOUR_WIDGET_KEY")
    }
}
```

## Topics

- [Properties](#properties): `VERSION`, `client`, `unreadCount`, `events`
- [Setup](#setup): `configure(context, websiteId, options)`
- [Users](#users): `identify(user)`, `identify(user, callback)`, `setCustomData(data)`, `reset()`
- [Showing the chat](#showing-the-chat): `openChat(context)`, `closeChat()`
- [Events](#events): `addListener(listener)`

## Properties

### VERSION

```kotlin
public const val VERSION: String
```

Semantic version of the SDK, for example `"1.0.0"`. Sent to the Replixa API with every request
(`X-Replixa-Client: android-sdk/1.0.0`).

### client

```kotlin
public val client: ReplixaClient
```

The client behind the facade: conversation state, paging, sending, attachments, rating. `openChat` and
`ReplixaChat()` show this client's chat. Throws `IllegalStateException` ("Call Replixa.configure(context, websiteId)
first") before `configure`.

### unreadCount

```kotlin
public val unreadCount: StateFlow<Int>
```

Number of workspace messages that arrived while the chat was not on screen. Showing the chat sets it to 0. The last
message seen is stored per widget key, so the count survives app restarts and messages are not counted twice. Throws
before `configure`.

```kotlin
// Compose
val unread by Replixa.unreadCount.collectAsState()

// Views
lifecycleScope.launch {
    repeatOnLifecycle(Lifecycle.State.STARTED) {
        Replixa.unreadCount.collect { badge.isVisible = it > 0; badge.text = "$it" }
    }
}
```

### events

```kotlin
public val events: SharedFlow<ReplixaEvent>
```

Hot stream of [`ReplixaEvent`](ReplixaEvent.md)s. It delivers events sent after you start collecting; past events
are not replayed. Throws before `configure`, so collect it right after `configure` if you want `Ready`.

## Setup

### configure

```kotlin
public fun configure(context: Context, websiteId: String, options: ReplixaOptions = ReplixaOptions())
```

Selects your workspace, loads its widget settings in the background and resumes a returning visitor. It never
creates a visitor by itself: that happens on the first message or on `identify`.

| Parameter | Description |
| --- | --- |
| `context` | Any context; the SDK keeps only the application context. |
| `websiteId` | Your workspace's widget key: `wk_` followed by 8 to 32 lower-case hex characters. Public, not a secret. |
| `options` | [`ReplixaOptions`](ReplixaOptions.md). Default: all defaults. |

- **Throws** `IllegalArgumentException` at once when `websiteId` does not have the widget key's shape, or when
  `options.apiUrl` is not an HTTPS URL ending in `/v1`.
- Loading errors (no network, unknown key, app not allowed) do not throw; they arrive as
  [`ReplixaEvent.Error`](ReplixaEvent.md). `ReplixaEvent.Ready` is sent once the settings are loaded.
- Safe to call again. The same key and options do nothing; another key switches workspace: everything in memory is
  dropped and that key's own stored visitor and queue are loaded. Data of one key is never shown for another.
- The SDK watches your app's activities: while none is started, the realtime connection is closed; it reopens (and
  catches up on missed messages) when the app returns to the foreground.
- Any thread.

## Users

### identify

```kotlin
public suspend fun identify(user: ReplixaUser): IdentifyResult

@JvmStatic
public fun identify(user: ReplixaUser, callback: (Result<IdentifyResult>) -> Unit)
```

Links the chat to your signed-in user. Creates the visitor if there is none yet. Fields that are not valid (for
example a malformed email) are dropped, not thrown. When the stored visitor is already verified as a different user,
the SDK starts a new visitor and identifies it. See [`ReplixaUser`](ReplixaUser.md) and
[Identifying users](../guides/identifying-users.md).

- **Returns** [`IdentifyResult`](IdentifyResult.md); `verified` is true only when the signature matched.
- **Throws** a [`ReplixaException`](ReplixaException.md): `ReplixaNetworkException` (no answer),
  `ReplixaApiException` (the API refused, for example `RATE_LIMITED` or the app is not in the workspace's mobile
  apps), `ReplixaBotCheckException` (a new visitor could not pass the bot check).
- The callback form delivers the same result as a `Result`; the callback runs on a background thread.

```kotlin
lifecycleScope.launch {
    try {
        val result = Replixa.identify(ReplixaUser(userId = user.id, email = user.email, name = user.name))
        Log.d("MyApp", "Replixa identify verified=${result.verified}")
    } catch (e: ReplixaException) {
        Log.w("MyApp", "Replixa identify failed", e)
    }
}
```

### setCustomData

```kotlin
@JvmStatic
public fun setCustomData(data: Map<String, Any>)
```

Custom data on the contact, shown to your team in the inbox. Values: `String` (up to 500 characters), `Number`,
`Boolean`; keys 1 to 64 characters. Other values are dropped. Merged with earlier calls and sent with the identity.
Returns at once; errors arrive as `ReplixaEvent.Error`. Any thread.

```kotlin
Replixa.setCustomData(mapOf("plan" to "pro", "seats" to 3, "trial" to false))
```

### reset

```kotlin
@JvmStatic
public fun reset()
```

Call on logout. Forgets the visitor of the current widget key: deletes the stored token, the stored message queue
and unread marker, closes the realtime connection and drops the conversation, the identity, custom data and unsent
messages. The next message starts a new, anonymous visitor. Returns at once. Any thread.

## Showing the chat

### openChat

```kotlin
@JvmStatic
public fun openChat(context: Context)
```

Opens the chat full screen as [`ReplixaChatActivity`](ReplixaChatActivity.md). With a non-Activity context, the
SDK adds `FLAG_ACTIVITY_NEW_TASK`. While the chat is on screen, messages count as read. Main thread. Throws
`IllegalStateException` (when the Activity starts) if `configure` was not called.

```kotlin
helpButton.setOnClickListener { Replixa.openChat(it.context) }
```

### closeChat

```kotlin
@JvmStatic
public fun closeChat()
```

Closes the chat Activity if it is open. The customer can also close it with the X or Back. Does nothing when the
chat is not open. Main thread.

## Events

### addListener

```kotlin
@JvmStatic
public fun addListener(listener: (ReplixaEvent) -> Unit): ReplixaSubscription
```

Callback form of [`events`](#events), for Java and code without coroutines. Returns a
[`ReplixaSubscription`](ReplixaSubscription.md); call `cancel()` to stop. The listener runs on a background thread.

```kotlin
val subscription = Replixa.addListener { event ->
    if (event is ReplixaEvent.UnreadChanged) runOnUiThread { badge.text = "${event.count}" }
}
// later, for example in onDestroy:
subscription.cancel()
```
