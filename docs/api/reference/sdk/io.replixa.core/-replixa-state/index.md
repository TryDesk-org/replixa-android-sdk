//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaState](index.md)

# ReplixaState

data class [ReplixaState](index.md)(val websiteId: String? = null, val config: [WidgetConfig](../../io.replixa.core.model/-widget-config/index.md)? = null, val colorScheme: [ColorScheme](../-color-scheme/index.md) = ColorScheme.WORKSPACE, val connection: [ConnectionState](../-connection-state/index.md) = ConnectionState.IDLE, val hasSession: Boolean = false, val conversation: [WidgetConversation](../../io.replixa.core.model/-widget-conversation/index.md)? = null, val messages: List&lt;[ChatMessage](../-chat-message/index.md)&gt; = emptyList(), val hasOlderMessages: Boolean = false, val operatorTyping: Boolean = false, val operatorsOnline: Boolean = false, val verified: Boolean = false, val unreadCount: Int = 0, val chatOpen: Boolean = false, val revoked: [RevokedReason](../-revoked-reason/index.md)? = null, val reconnectAtMillis: Long? = null, val networkUnavailable: Boolean = false, val visitor: [VisitorProfile](../-visitor-profile/index.md)? = null)

Everything the UI needs, for the configured website ID only.

## Constructors

| | |
|---|---|
| [ReplixaState](-replixa-state.md) | constructor(websiteId: String? = null, config: [WidgetConfig](../../io.replixa.core.model/-widget-config/index.md)? = null, colorScheme: [ColorScheme](../-color-scheme/index.md) = ColorScheme.WORKSPACE, connection: [ConnectionState](../-connection-state/index.md) = ConnectionState.IDLE, hasSession: Boolean = false, conversation: [WidgetConversation](../../io.replixa.core.model/-widget-conversation/index.md)? = null, messages: List&lt;[ChatMessage](../-chat-message/index.md)&gt; = emptyList(), hasOlderMessages: Boolean = false, operatorTyping: Boolean = false, operatorsOnline: Boolean = false, verified: Boolean = false, unreadCount: Int = 0, chatOpen: Boolean = false, revoked: [RevokedReason](../-revoked-reason/index.md)? = null, reconnectAtMillis: Long? = null, networkUnavailable: Boolean = false, visitor: [VisitorProfile](../-visitor-profile/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [chatOpen](chat-open.md) | val [chatOpen](chat-open.md): Boolean<br>Between [ReplixaClient.openChat](../-replixa-client/open-chat.md) and [ReplixaClient.closeChat](../-replixa-client/close-chat.md). |
| [colorScheme](color-scheme.md) | val [colorScheme](color-scheme.md): [ColorScheme](../-color-scheme/index.md) |
| [config](config.md) | val [config](config.md): [WidgetConfig](../../io.replixa.core.model/-widget-config/index.md)? |
| [connection](connection.md) | val [connection](connection.md): [ConnectionState](../-connection-state/index.md) |
| [conversation](conversation.md) | val [conversation](conversation.md): [WidgetConversation](../../io.replixa.core.model/-widget-conversation/index.md)? |
| [hasOlderMessages](has-older-messages.md) | val [hasOlderMessages](has-older-messages.md): Boolean |
| [hasSession](has-session.md) | val [hasSession](has-session.md): Boolean |
| [messages](messages.md) | val [messages](messages.md): List&lt;[ChatMessage](../-chat-message/index.md)&gt;<br>Oldest first. |
| [networkUnavailable](network-unavailable.md) | val [networkUnavailable](network-unavailable.md): Boolean<br>The last reconnect attempt never reached the server (no DNS, no route): most likely offline. |
| [operatorsOnline](operators-online.md) | val [operatorsOnline](operators-online.md): Boolean |
| [operatorTyping](operator-typing.md) | val [operatorTyping](operator-typing.md): Boolean |
| [reconnectAtMillis](reconnect-at-millis.md) | val [reconnectAtMillis](reconnect-at-millis.md): Long?<br>Epoch ms of the next reconnect attempt while [connection](-replixa-state.md) is `RECONNECTING`, else null. |
| [revoked](revoked.md) | val [revoked](revoked.md): [RevokedReason](../-revoked-reason/index.md)? |
| [unreadCount](unread-count.md) | val [unreadCount](unread-count.md): Int |
| [verified](verified.md) | val [verified](verified.md): Boolean |
| [visitor](visitor.md) | val [visitor](visitor.md): [VisitorProfile](../-visitor-profile/index.md)?<br>Name, email and photo passed to [ReplixaClient.identify](../-replixa-client/identify.md) (greeting and pre-chat skip). |
| [websiteId](website-id.md) | val [websiteId](website-id.md): String? |