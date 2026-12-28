# ReplixaEvent

```kotlin
package io.replixa.core

public sealed interface ReplixaEvent {
    public data object Ready : ReplixaEvent
    public data object ChatOpened : ReplixaEvent
    public data object ChatClosed : ReplixaEvent
    public data class MessageReceived(public val preview: String, public val message: ChatMessage) : ReplixaEvent
    public data class UnreadChanged(public val count: Int) : ReplixaEvent
    public data class Error(public val error: ReplixaException) : ReplixaEvent
}
```

Events the SDK reports to your app, through [`Replixa.events`](Replixa.md#events) (a hot `SharedFlow`) or
[`Replixa.addListener`](Replixa.md#addlistener).

| Event | When |
| --- | --- |
| `Ready` | Your workspace's widget settings are loaded (after `configure`, and again after a workspace switch). |
| `ChatOpened` | The chat came on screen (`ReplixaChatActivity` started, or `ReplixaClient.openChat()`). |
| `ChatClosed` | The chat left the screen. |
| `MessageReceived` | Your team (or your AI agent) wrote. `preview` is at most 120 characters of the text; `message` is the full [`ChatMessage`](ChatMessage.md) (`senderName`, `attachments`, ...). Sent also while the chat is open. |
| `UnreadChanged` | The unread count changed; `count` is the new value (same as `Replixa.unreadCount.value`). |
| `Error` | A background operation failed: loading the settings, a send, the bot check, catching up after a reconnect. `error` is a [`ReplixaException`](ReplixaException.md). Failed messages also show in the chat with Retry. |

## Delivery

- Events are not replayed: collect `events` (or add a listener) before the action you want to observe.
- Up to 64 events are buffered for a slow collector; after that the oldest are dropped.
- `addListener` listeners run on a background thread.

## Example

```kotlin
lifecycleScope.launch {
    repeatOnLifecycle(Lifecycle.State.STARTED) {
        Replixa.events.collect { event ->
            when (event) {
                is ReplixaEvent.MessageReceived ->
                    if (!chatVisible) showInAppBanner(event.message.senderName ?: "Support", event.preview)
                is ReplixaEvent.Error -> Log.w("MyApp", "Replixa", event.error)
                else -> Unit
            }
        }
    }
}
```
