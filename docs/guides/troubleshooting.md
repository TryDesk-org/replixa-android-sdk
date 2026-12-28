# Troubleshooting

## `configure` throws `IllegalArgumentException`

The widget key does not have the right shape. It is `wk_` followed by 8 to 32 lower-case hex characters, copied from
your website's install settings in the Replixa dashboard. If you set `ReplixaOptions.apiUrl`, it must be an
`https://` URL ending in `/v1`; normally leave it out.

## `IllegalStateException: Call Replixa.configure(context, websiteId) first`

`Replixa.client`, `unreadCount`, `events` and everything that uses them need `configure` first. Call it in
`Application.onCreate` (and register the class with `android:name` in your manifest), so it runs before any Activity,
including after the system restarts your app's process.

## The chat cannot start: `ReplixaApiException` with `WIDGET_ORIGIN_NOT_ALLOWED`

Your app's application ID is not in the workspace's list of mobile apps (`reason` is `app_not_allowed`). Add it in
the Replixa dashboard. Remember build variants: a debug build with `applicationIdSuffix ".debug"` has a different ID.

## `ReplixaState.revoked` is `DISABLED`

The chat was switched off for the workspace, or your app was removed from its mobile apps. The chat shows an error
screen. Turn the chat on again in the dashboard; the next launch works again.

## `ReplixaBotCheckException`

A new visitor could not pass the bot check, which runs in an off-screen WebView. `reason`:

- `unavailable`: the WebView is missing or disabled (for example Android System WebView turned off), the check page
  did not load, or 30 seconds passed. Check the device's network and its WebView.
- `failed`: the check refused the visitor twice. Try again later.
- `config`: the workspace's bot check settings are wrong; contact support.

Returning visitors never run the check.

## `identify` returns `verified == false`

The details were saved, but as unverified. Check on your server:

- the payload is exactly `"v1\n" + userId + "\n" + email + "\n" + signatureTs`, with the email trimmed and
  lower-cased and the empty string when there is no user ID;
- the HMAC-SHA256 uses your workspace's identity secret, and the signature is sent as 64 lower-case hex characters;
- `signatureTs` is in seconds (not milliseconds) and less than 24 hours old;
- you pass the same `userId` and `email` to `ReplixaUser` that you signed.

## The previous user's conversation is visible after sign-out

Call `Replixa.reset()` when your user signs out. Without it the device keeps the same visitor.

## Messages stay "Sending..."

The device is offline or the server cannot be reached. Messages are queued and sent in order when the connection is
back, also after an app restart. The chat shows an offline or reconnecting banner with "Retry now". If your app has
its own connectivity callback, call `Replixa.client.notifyNetworkAvailable()` from it to retry at once.

## `Replixa.openChat` does nothing or crashes

- It needs `configure` first (see above).
- From a non-Activity context the SDK adds `FLAG_ACTIVITY_NEW_TASK`; prefer passing an Activity.
- If your app uses manifest merging rules that remove library components (`tools:node="remove"`), keep
  `io.replixa.android.ReplixaChatActivity` and the SDK's `FileProvider`.

## The keyboard covers the message field in `ReplixaChat`

Call `enableEdgeToEdge()` in your Activity and set `android:windowSoftInputMode="adjustResize"` on it. Give
`ReplixaChat` the whole screen, without extra window inset padding around it.

## The unread badge does not change

- Collect `Replixa.unreadCount` (a `StateFlow`) while your screen is started, for example with
  `repeatOnLifecycle(Lifecycle.State.STARTED)` or `collectAsState()`.
- The count only includes messages from your team that arrived while the chat was not on screen; it is 0 while the
  chat is open.
- While your app is in the background, the realtime connection is closed; the count catches up when the app returns
  to the foreground. 1.0 has no push notifications.

## No `Ready` event

`Ready` is sent once the widget settings are loaded. Add your listener right after `configure` (events are not
replayed), and check `ReplixaEvent.Error` and Logcat (tag `Replixa`, `LogLevel.DEBUG`) for the reason, for example no
network or an app that is not allowed.

## Colours do not match your settings

The chat reads the widget settings at launch and when the app comes back to the foreground. With
`ColorScheme.WORKSPACE` the mobile colour mode of your widget settings applies; `SYSTEM`, `LIGHT` and `DARK` override
it. See [Customizing appearance](customizing-appearance.md).

## Build: `checkDebugAarMetadata` fails, asking to compile against API 37.2 or later

Raise your app's `compileSdk` to 37 with minor API level 2 (`compileSdk { version = release(37) { minorApiLevel = 2 } }`)
and install `platforms;android-37.2` with the SDK Manager. This does not change your `minSdk` or `targetSdk`.

## Build: "Could not find io.replixa:replixa-android"

Add `mavenCentral()` to `dependencyResolutionManagement.repositories` in `settings.gradle.kts`. If your network blocks
Maven Central, use the [local AAR](../../README.md#local-aar-fallback) from the GitHub release.

## Still stuck

Write to support@replixa.io with the SDK version (`Replixa.VERSION`), the Android version, the device model, and the
`requestId` of a `ReplixaApiException` if you have one. Security issues: see [SECURITY.md](../../SECURITY.md).
