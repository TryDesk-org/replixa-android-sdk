//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetConversation](index.md)

# WidgetConversation

@Serializable

data class [WidgetConversation](index.md)(val id: String, val status: [ConversationStatus](../-conversation-status/index.md), val rating: [ConversationRating](../-conversation-rating/index.md)? = null, val createdAt: String)

`WidgetConversation`: the visitor's current conversation.

## Constructors

| | |
|---|---|
| [WidgetConversation](-widget-conversation.md) | constructor(id: String, status: [ConversationStatus](../-conversation-status/index.md), rating: [ConversationRating](../-conversation-rating/index.md)? = null, createdAt: String) |

## Properties

| Name | Summary |
|---|---|
| [createdAt](created-at.md) | val [createdAt](created-at.md): String |
| [id](id.md) | val [id](id.md): String |
| [rating](rating.md) | val [rating](rating.md): [ConversationRating](../-conversation-rating/index.md)? |
| [status](status.md) | val [status](status.md): [ConversationStatus](../-conversation-status/index.md) |