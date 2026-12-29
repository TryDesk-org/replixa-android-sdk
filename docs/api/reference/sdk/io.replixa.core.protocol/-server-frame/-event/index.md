//[Replixa Android SDK](../../../../index.md)/[io.replixa.core.protocol](../../index.md)/[ServerFrame](../index.md)/[Event](index.md)

# Event

sealed interface [Event](index.md) : [ServerFrame](../index.md)

Event envelope: [id](id.md) is the replay cursor (`since`).

#### Inheritors

| |
|---|
| [MessageCreated](../-message-created/index.md) |
| [MessageUpdated](../-message-updated/index.md) |
| [ConversationUpdated](../-conversation-updated/index.md) |
| [Typing](../-typing/index.md) |
| [Presence](../-presence/index.md) |
| [AuthRevoked](../-auth-revoked/index.md) |
| [UnknownEvent](../-unknown-event/index.md) |

## Properties

| Name | Summary |
|---|---|
| [id](id.md) | abstract val [id](id.md): String |
| [ts](ts.md) | abstract val [ts](ts.md): String |
| [workspaceId](workspace-id.md) | abstract val [workspaceId](workspace-id.md): String |