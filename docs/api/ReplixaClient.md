# ReplixaClient

```kotlin
package io.replixa.core

public class ReplixaClient(
    http: HttpTransport,
    webSockets: WebSocketFactory,
    tokenStore: TokenStore = InMemoryTokenStore(),
    store: PersistentStore = InMemoryPersistentStore(),
    environment: ReplixaEnvironment = ReplixaEnvironment(),
    botCheck: BotCheckRunner? = null,
    newVisitorProof: NewVisitorProofProvider? = null,
    tuning: ReplixaTuning = ReplixaTuning(),
    dispatcher: CoroutineDispatcher = Dispatchers.Default,
) : AutoCloseable
```

The visitor client behind the [`Replixa`](Replixa.md) facade: session, identity, messages, attachments, realtime
connection, unread count and events. Most apps use it only through `Replixa.client`, for the conversation state or a
custom UI. One instance per app; every function can be called from any thread.

All data belongs to the widget key passed to `configure`: another key drops everything in memory, and storage is
keyed by widget key, so nothing crosses workspaces.

**Creating your own instance** (tests, or apps that do not want the singleton): use `ReplixaClient.create(...)` with
in-memory storage, or pass the SDK's encrypted stores `KeystoreTokenStore(context)` and
`KeystorePersistentStore(context)`. The constructor's transport, storage and bot check types are documented in the
[generated reference](reference/index.md). Your own instance does not follow the app's foreground and background by
itself: call `pause()` and `resume()`.

```kotlin
val client = ReplixaClient.create(
    okHttpClient = myOkHttpClient,
    tokenStore = KeystoreTokenStore(context),
    store = KeystorePersistentStore(context),
)
client.configure("YOUR_WIDGET_KEY")
lifecycleScope.launch { client.start() }
```

## Companion

| Member | Description |
| --- | --- |
| `const val VERSION: String` | SDK version, the same as `Replixa.VERSION`. |
| `const val DEFAULT_API_URL: String` | `https://api.replixa.io/v1`, the default of `ReplixaOptions.apiUrl`. |
| `fun create(okHttpClient: OkHttpClient = OkHttpClient(), tokenStore: TokenStore = InMemoryTokenStore(), store: PersistentStore = InMemoryPersistentStore(), environment: ReplixaEnvironment = ReplixaEnvironment(), botCheck: BotCheckRunner? = null): ReplixaClient` | A client on OkHttp. Pass your app's `OkHttpClient` to share its connection pool (the SDK adds a WebSocket ping interval to its own copy). |

## Properties

| Property | Description |
| --- | --- |
| `val state: StateFlow<ReplixaState>` | Everything the chat shows: settings, connection, conversation, messages. See [`ReplixaState`](ReplixaState.md). Empty until `configure`. |
| `val unreadCount: StateFlow<Int>` | Workspace messages newer than the last one seen with the chat open; kept across launches. |
| `val events: SharedFlow<ReplixaEvent>` | Hot stream of [`ReplixaEvent`](ReplixaEvent.md)s; not replayed. |

## Setup and lifecycle

### configure

```kotlin
public fun configure(websiteId: String, options: ReplixaOptions = ReplixaOptions())
```

Selects the workspace. Throws `IllegalArgumentException` for a malformed widget key or API URL. The same values
again do nothing; another key drops everything in memory and loads that key's stored queue.

### start

```kotlin
public suspend fun start()
```

Loads the workspace settings into `state.config` and resumes a stored visitor with its conversation and the realtime
connection. Never creates a new visitor. Sends `ReplixaEvent.Ready`. Throws
[`ReplixaException`](ReplixaException.md) (for example `ReplixaNetworkException`) when the settings cannot be
loaded; `Replixa.configure` calls it for you.

### pause / resume

```kotlin
public fun pause()
public fun resume()
```

`pause` closes the realtime connection (the session and the queue stay). `resume` reopens it, catches up on missed
events, reloads the settings and retries queued messages; errors arrive as `ReplixaEvent.Error`. The `Replixa`
facade calls them when your app goes to the background and comes back.

### reconnectNow / notifyNetworkAvailable

```kotlin
public fun reconnectNow()
public fun notifyNetworkAvailable()
```

Skip the reconnect wait of the realtime connection and of queued messages ("Retry now" in the chat). Call
`notifyNetworkAvailable` from your own connectivity callback if you have one; the SDK itself needs no network-state
permission and retries with backoff (up to 30 seconds).

### close

```kotlin
override fun close()
```

Stops the client: closes the connection and cancels its work. Only for instances you created yourself.

## Users

| Function | Description |
| --- | --- |
| `suspend fun identify(user: ReplixaUser): IdentifyResult` | Same as [`Replixa.identify`](Replixa.md#identify). |
| `fun identify(user: ReplixaUser, callback: (Result<IdentifyResult>) -> Unit)` | Callback form; the callback runs on the client's dispatcher (a background thread by default). |
| `fun setCustomData(data: Map<String, Any>)` | Same as [`Replixa.setCustomData`](Replixa.md#setcustomdata). |
| `fun reset()` | Same as [`Replixa.reset`](Replixa.md#reset). |

## Conversation

### refresh / loadOlderMessages

```kotlin
public suspend fun refresh()
public suspend fun loadOlderMessages(): Boolean
```

`refresh` reloads the conversation and the newest messages. `loadOlderMessages` loads the next page of older
messages into `state.messages` and returns `false` when there is nothing older. Both throw `ReplixaException`.

### sendMessage

```kotlin
public fun sendMessage(text: String, prechat: Prechat? = null): String
```

Queues a text message and returns its client message ID. It shows at once as `PENDING`, is stored encrypted on the
device (it survives the app being killed), is sent in order once there is a session and a network, and is retried
with backoff after network errors, 408, 429 and 5xx with the same ID, so it is never sent twice. A permanent error
marks it `FAILED` with `ChatMessage.error`; see `retry` and `remove`. Creates the visitor if needed. `prechat`
carries the pre-chat form's name and email. Throws `IllegalArgumentException` for blank text or more than 10,000
characters.

### sendAttachment

```kotlin
public suspend fun sendAttachment(attachment: OutgoingAttachment, caption: String? = null): String
```

Queues a file (PNG, JPEG, GIF, WebP or PDF, up to the workspace's size limit) with an optional caption and returns
its client message ID. Upload progress shows in `ChatMessage.localAttachments`. The file is kept in memory only: after
a restart it is gone. Throws [`ReplixaAttachmentException`](ReplixaException.md#replixaattachmentexception) before
uploading when the workspace refuses files or the file breaks a limit. See
[`OutgoingAttachment`](OutgoingAttachment.md) and [Attachments](../guides/attachments.md).

### retry / remove

```kotlin
public fun retry(clientMessageId: String): Boolean
public fun remove(clientMessageId: String): Boolean
```

`retry` sends a `FAILED` message again with the same ID. `remove` deletes a message that is not sent yet (failed or
queued) and cancels a running upload; once an upload has finished, the send cannot be taken back. Both return
`false` when there is no such message.

### setTyping

```kotlin
public fun setTyping(typing: Boolean, preview: String? = null)
```

Tells your team the customer is typing (sent at most every 3 seconds). `preview` (up to 200 characters) is the live
text your team sees; pass `null` to send none. The built-in chat does this for you.

### rate

```kotlin
public suspend fun rate(score: Int, comment: String? = null)
```

Rates the current conversation once it is resolved; a second call within 24 hours replaces the first. `comment` is
trimmed and cut to 1,000 characters. Throws `ReplixaException`.

### downloadAttachment

```kotlin
public suspend fun downloadAttachment(attachment: Attachment): ByteArray
```

Downloads an attachment of the conversation with the visitor's token (attachment URLs are never public). Throws
`ReplixaException`.

## Chat visibility and unread

| Function | Description |
| --- | --- |
| `fun openChat()` | The chat is on screen: workspace messages count as read, the unread count goes to 0, `ChatOpened` is sent. Called for you by `ReplixaChatActivity` and `ReplixaChat`; call it yourself only for a custom UI. |
| `fun closeChat()` | The chat left the screen: new messages count as unread again; `ChatClosed` is sent. |
| `fun markRead()` | Marks every workspace message as read without opening the chat. |

## Events

```kotlin
public fun addListener(listener: (ReplixaEvent) -> Unit): ReplixaSubscription
```

Callback form of `events`, for Java and code without coroutines. The listener runs on the client's dispatcher (a
background thread by default). Returns a [`ReplixaSubscription`](ReplixaSubscription.md).
