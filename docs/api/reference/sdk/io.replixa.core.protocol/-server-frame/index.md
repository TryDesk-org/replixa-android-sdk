//[Replixa Android SDK](../../../index.md)/[io.replixa.core.protocol](../index.md)/[ServerFrame](index.md)

# ServerFrame

sealed interface [ServerFrame](index.md)

Server -> client frames of the visitor socket: realtime events (`type`) and control frames (`op`).

#### Inheritors

| |
|---|
| [Event](-event/index.md) |
| [Subscribed](-subscribed/index.md) |
| [ResyncRequired](-resync-required/index.md) |
| [Error](-error/index.md) |
| [Ping](-ping/index.md) |
| [Pong](-pong/index.md) |

## Types

| Name | Summary |
|---|---|
| [AuthRevoked](-auth-revoked/index.md) | data class [AuthRevoked](-auth-revoked/index.md)(val id: String, val workspaceId: String, val ts: String, val reason: [VisitorRevokedReason](../-visitor-revoked-reason/index.md)) : [ServerFrame.Event](-event/index.md) |
| [ConversationUpdated](-conversation-updated/index.md) | data class [ConversationUpdated](-conversation-updated/index.md)(val id: String, val workspaceId: String, val ts: String, val conversation: [WidgetConversation](../../io.replixa.core.model/-widget-conversation/index.md)) : [ServerFrame.Event](-event/index.md) |
| [Error](-error/index.md) | data class [Error](-error/index.md)(val code: String, val message: String) : [ServerFrame](index.md) |
| [Event](-event/index.md) | sealed interface [Event](-event/index.md) : [ServerFrame](index.md)<br>Event envelope: [id](-event/id.md) is the replay cursor (`since`). |
| [MessageCreated](-message-created/index.md) | data class [MessageCreated](-message-created/index.md)(val id: String, val workspaceId: String, val ts: String, val conversationId: String, val message: [WidgetMessage](../../io.replixa.core.model/-widget-message/index.md)) : [ServerFrame.Event](-event/index.md) |
| [MessageUpdated](-message-updated/index.md) | data class [MessageUpdated](-message-updated/index.md)(val id: String, val workspaceId: String, val ts: String, val conversationId: String, val message: [WidgetMessage](../../io.replixa.core.model/-widget-message/index.md)) : [ServerFrame.Event](-event/index.md) |
| [Ping](-ping/index.md) | data object [Ping](-ping/index.md) : [ServerFrame](index.md) |
| [Pong](-pong/index.md) | data object [Pong](-pong/index.md) : [ServerFrame](index.md) |
| [Presence](-presence/index.md) | data class [Presence](-presence/index.md)(val id: String, val workspaceId: String, val ts: String, val online: Boolean) : [ServerFrame.Event](-event/index.md) |
| [ResyncRequired](-resync-required/index.md) | data class [ResyncRequired](-resync-required/index.md)(val workspaceId: String, val reason: String) : [ServerFrame](index.md) |
| [Subscribed](-subscribed/index.md) | data class [Subscribed](-subscribed/index.md)(val workspaceId: String, val replayed: Int) : [ServerFrame](index.md) |
| [Typing](-typing/index.md) | data class [Typing](-typing/index.md)(val id: String, val workspaceId: String, val ts: String, val conversationId: String, val typing: Boolean) : [ServerFrame.Event](-event/index.md)<br>An operator is typing (no identity, no preview). |
| [UnknownEvent](-unknown-event/index.md) | data class [UnknownEvent](-unknown-event/index.md)(val id: String, val workspaceId: String, val ts: String, val type: String) : [ServerFrame.Event](-event/index.md)<br>An event type (or payload) this SDK version cannot read; ignored but still advances the replay cursor. |