//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetMessage](index.md)

# WidgetMessage

@Serializable

data class [WidgetMessage](index.md)(val id: String, val direction: [MessageDirection](../-message-direction/index.md), val senderName: String? = null, val senderAvatarUrl: String? = null, val body: String, val bodyFormat: [BodyFormat](../-body-format/index.md), val attachments: List&lt;[Attachment](../-attachment/index.md)&gt; = emptyList(), val status: [MessageStatus](../-message-status/index.md), val clientMessageId: String? = null, val aiAssistant: Boolean = false, val createdAt: String)

`WidgetMessage`: what a visitor may see of a message (no notes, no member ids).

## Constructors

| | |
|---|---|
| [WidgetMessage](-widget-message.md) | constructor(id: String, direction: [MessageDirection](../-message-direction/index.md), senderName: String? = null, senderAvatarUrl: String? = null, body: String, bodyFormat: [BodyFormat](../-body-format/index.md), attachments: List&lt;[Attachment](../-attachment/index.md)&gt; = emptyList(), status: [MessageStatus](../-message-status/index.md), clientMessageId: String? = null, aiAssistant: Boolean = false, createdAt: String) |

## Properties

| Name | Summary |
|---|---|
| [aiAssistant](ai-assistant.md) | val [aiAssistant](ai-assistant.md): Boolean<br>True on an AI agent reply when the workspace shows the AI label. |
| [attachments](attachments.md) | val [attachments](attachments.md): List&lt;[Attachment](../-attachment/index.md)&gt; |
| [body](body.md) | val [body](body.md): String |
| [bodyFormat](body-format.md) | val [bodyFormat](body-format.md): [BodyFormat](../-body-format/index.md) |
| [clientMessageId](client-message-id.md) | val [clientMessageId](client-message-id.md): String? |
| [createdAt](created-at.md) | val [createdAt](created-at.md): String |
| [direction](direction.md) | val [direction](direction.md): [MessageDirection](../-message-direction/index.md) |
| [id](id.md) | val [id](id.md): String |
| [senderAvatarUrl](sender-avatar-url.md) | val [senderAvatarUrl](sender-avatar-url.md): String? |
| [senderName](sender-name.md) | val [senderName](sender-name.md): String? |
| [status](status.md) | val [status](status.md): [MessageStatus](../-message-status/index.md) |