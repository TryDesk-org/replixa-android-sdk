# ReplixaState

```kotlin
package io.replixa.core

public data class ReplixaState(
    public val websiteId: String? = null,
    public val config: WidgetConfig? = null,
    public val colorScheme: ColorScheme = ColorScheme.WORKSPACE,
    public val connection: ConnectionState = ConnectionState.IDLE,
    public val hasSession: Boolean = false,
    public val conversation: WidgetConversation? = null,
    public val messages: List<ChatMessage> = emptyList(),
    public val hasOlderMessages: Boolean = false,
    public val operatorTyping: Boolean = false,
    public val operatorsOnline: Boolean = false,
    public val verified: Boolean = false,
    public val unreadCount: Int = 0,
    public val chatOpen: Boolean = false,
    public val revoked: RevokedReason? = null,
    public val reconnectAtMillis: Long? = null,
    public val networkUnavailable: Boolean = false,
    public val visitor: VisitorProfile? = null,
)
```

Everything the chat shows, for the configured widget key only, as `Replixa.client.state` (a `StateFlow`). Read it
for a status line or a custom UI; the built-in chat needs nothing from you.

| Property | Description |
| --- | --- |
| `websiteId` | The configured widget key. |
| `config` | Your workspace's widget settings (`WidgetConfig`: `workspaceName`, `accent`, `operators`, `online`, ...), `null` until loaded. |
| `colorScheme` | `ReplixaOptions.colorScheme`. |
| `connection` | Realtime connection: see `ConnectionState` below. |
| `hasSession` | A visitor exists for this install. |
| `conversation` | The current conversation (`WidgetConversation`: id, status, rating), `null` before the first message. |
| `messages` | Oldest first, including unsent local messages. See [`ChatMessage`](ChatMessage.md). |
| `hasOlderMessages` | More history can be loaded with `ReplixaClient.loadOlderMessages()`. |
| `operatorTyping` | Someone in your team is typing. |
| `operatorsOnline` | Someone in your team is online. |
| `verified` | The identity passed to `identify` was verified. |
| `unreadCount` | Same as `Replixa.unreadCount.value`. |
| `chatOpen` | The chat is on screen. |
| `revoked` | Set when the visitor lost access: see `RevokedReason`. |
| `reconnectAtMillis` | While `RECONNECTING`: epoch milliseconds of the next attempt. |
| `networkUnavailable` | The last reconnect attempt did not reach the server: most likely offline. |
| `visitor` | Name, email and photo passed to `identify` (never the signature). |

## ConnectionState

```kotlin
public enum class ConnectionState { IDLE, CONNECTING, ONLINE, RECONNECTING, OFFLINE }
```

`IDLE` before a session or while the app is in the background; `CONNECTING`; `ONLINE` (realtime updates arrive);
`RECONNECTING` after a drop (with backoff from 0.5 to 30 seconds); `OFFLINE` when the server ended the visitor's
access (see `revoked`).

## RevokedReason

```kotlin
public enum class RevokedReason { SESSION, DISABLED }
```

`SESSION`: the visitor's token expired or was revoked; the next message starts a new visitor. `DISABLED`: the chat
was switched off for this workspace, or this app is no longer in its mobile apps.

## VisitorProfile

```kotlin
public data class VisitorProfile(public val name: String?, public val email: String?, public val avatarUrl: String?)
```

What your app told the SDK about the signed-in user.

## Example

```kotlin
lifecycleScope.launch {
    Replixa.client.state.collect { s ->
        status.text = "${s.config?.workspaceName ?: "..."} · ${s.connection} · unread ${s.unreadCount}"
    }
}
```
