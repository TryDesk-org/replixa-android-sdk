# Replixa Android SDK API reference

Version 1.0.0. Artifact: `io.replixa:replixa-android`. Packages: `io.replixa.android` (entry point and chat UI) and
`io.replixa.core` (client, options, users, events, errors). Android 7.0 (API level 24) or later.

This reference lists every public type, function, property and option of the SDK. The pages below are written from
the SDK's public API and its documentation comments, with threading notes, errors and examples. The
[generated reference](reference/index.md) is produced by Dokka from the same comments and lists every declaration,
including the advanced and low-level types; the same content ships as the `-javadoc.jar` on Maven Central, so
Android Studio shows it in Quick Documentation.

## Essentials

| Type | Kind | Summary |
| --- | --- | --- |
| [`Replixa`](Replixa.md) | object | The entry point: configure, identify, open the chat, unread count, events. |
| [`ReplixaOptions`](ReplixaOptions.md) | data class | Options of `configure`: API URL, colour scheme, locale, time zone, log level, welcome message. |
| [`ColorScheme`](ColorScheme.md) | enum | Colour scheme of the chat screens. |
| [`LogLevel`](LogLevel.md) | enum | Log verbosity. |

## Users

| Type | Kind | Summary |
| --- | --- | --- |
| [`ReplixaUser`](ReplixaUser.md) | data class | The signed-in user of your app, passed to `identify`. |
| [`IdentifyResult`](IdentifyResult.md) | data class | Result of `identify`: verified or not. |

## Chat UI

| Type | Kind | Summary |
| --- | --- | --- |
| [`ReplixaChat`](ReplixaChat.md) | `@Composable` function | The chat as a composable you show yourself. |
| [`ReplixaChatActivity`](ReplixaChatActivity.md) | Activity | The full-screen chat opened by `Replixa.openChat`. |

## Events and unread

| Type | Kind | Summary |
| --- | --- | --- |
| [`ReplixaEvent`](ReplixaEvent.md) | sealed interface | Events the SDK reports to your app. |
| [`ReplixaSubscription`](ReplixaSubscription.md) | fun interface | Returned by `addListener`; cancels the listener. |

## Errors

| Type | Kind | Summary |
| --- | --- | --- |
| [`ReplixaException`](ReplixaException.md) | sealed class | Errors thrown by the SDK and reported in `Error` events, with its subclasses and `AttachmentRejection`. |

## Advanced

| Type | Kind | Summary |
| --- | --- | --- |
| [`ReplixaClient`](ReplixaClient.md) | class | The client behind the `Replixa` facade: state, paging, sending, attachments, rating. |
| [`ReplixaState`](ReplixaState.md) | data class | Everything the chat shows, as a `StateFlow`, with `ConnectionState`, `RevokedReason` and `VisitorProfile`. |
| [`ChatMessage`](ChatMessage.md) | data class | One message in `ReplixaState.messages`, with `LocalAttachment` and `SendError`. |
| [`OutgoingAttachment`](OutgoingAttachment.md) | class | A file to send with `ReplixaClient.sendAttachment`. |

Low-level types that most apps never use are documented only in the [generated reference](reference/index.md):
the wire models of `io.replixa.core.model` (`WidgetConfig`, `WidgetMessage`, `Attachment`, `Prechat`, ...), the
realtime protocol in `io.replixa.core.protocol`, the pluggable storage (`io.replixa.core.storage`,
`KeystoreTokenStore`, `KeystorePersistentStore`) and transport (`io.replixa.core.transport`) interfaces, the bot
check (`BotCheckRunner`, `WebViewBotCheck`, `NewVisitorProofProvider`) and `ReplixaEnvironment`, `ReplixaTuning`,
`BackoffPolicy` and `ReplixaLogger`. They are public so that `ReplixaClient` can be built and tested without the
`Replixa` singleton.

## Threading at a glance

- Every function of `Replixa` and `ReplixaClient` can be called from any thread. Nothing blocks the calling thread
  on the network; `configure`, `setCustomData`, `reset`, `sendMessage`, `retry` and `remove` return at once.
- Suspending functions (`identify`, `ReplixaClient.start`, `refresh`, `loadOlderMessages`, `sendAttachment`, `rate`,
  `downloadAttachment`) are main-safe: call them from `lifecycleScope` or `viewModelScope`.
- `unreadCount` and `ReplixaClient.state` are `StateFlow`s; `events` is a hot `SharedFlow` (subscribe before the
  action you want to observe; past events are not replayed).
- `addListener` listeners and the `identify(user, callback)` callback run on a **background thread**
  (`Dispatchers.Default`). Switch to the main thread before you touch views.
- `Replixa.openChat`, `Replixa.closeChat` and `ReplixaChat` are UI APIs: call them on the main thread.

## Not in 1.0

There is no public API for push notifications, a list of past conversations, the help center or read receipts in
1.0. They will be added in a minor release, never as placeholder APIs.

## How this reference is updated

Both parts are regenerated for every release from the SDK's public API, and the API itself is checked for binary
compatibility on every SDK change, so a minor or patch release never removes or changes a public declaration.
