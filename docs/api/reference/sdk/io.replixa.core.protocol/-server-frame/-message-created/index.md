//[Replixa Android SDK](../../../../index.md)/[io.replixa.core.protocol](../../index.md)/[ServerFrame](../index.md)/[MessageCreated](index.md)

# MessageCreated

data class [MessageCreated](index.md)(val id: String, val workspaceId: String, val ts: String, val conversationId: String, val message: [WidgetMessage](../../../io.replixa.core.model/-widget-message/index.md)) : [ServerFrame.Event](../-event/index.md)

## Constructors

| | |
|---|---|
| [MessageCreated](-message-created.md) | constructor(id: String, workspaceId: String, ts: String, conversationId: String, message: [WidgetMessage](../../../io.replixa.core.model/-widget-message/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [conversationId](conversation-id.md) | val [conversationId](conversation-id.md): String |
| [id](id.md) | open override val [id](id.md): String |
| [message](message.md) | val [message](message.md): [WidgetMessage](../../../io.replixa.core.model/-widget-message/index.md) |
| [ts](ts.md) | open override val [ts](ts.md): String |
| [workspaceId](workspace-id.md) | open override val [workspaceId](workspace-id.md): String |