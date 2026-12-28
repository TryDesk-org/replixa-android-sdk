//[Replixa Android SDK](../../../../index.md)/[io.replixa.core.protocol](../../index.md)/[ServerFrame](../index.md)/[ConversationUpdated](index.md)

# ConversationUpdated

data class [ConversationUpdated](index.md)(val id: String, val workspaceId: String, val ts: String, val conversation: [WidgetConversation](../../../io.replixa.core.model/-widget-conversation/index.md)) : [ServerFrame.Event](../-event/index.md)

## Constructors

| | |
|---|---|
| [ConversationUpdated](-conversation-updated.md) | constructor(id: String, workspaceId: String, ts: String, conversation: [WidgetConversation](../../../io.replixa.core.model/-widget-conversation/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [conversation](conversation.md) | val [conversation](conversation.md): [WidgetConversation](../../../io.replixa.core.model/-widget-conversation/index.md) |
| [id](id.md) | open override val [id](id.md): String |
| [ts](ts.md) | open override val [ts](ts.md): String |
| [workspaceId](workspace-id.md) | open override val [workspaceId](workspace-id.md): String |