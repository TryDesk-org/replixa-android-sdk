//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ChatMessage](index.md)

# ChatMessage

data class [ChatMessage](index.md)(val key: String, val serverId: String?, val clientMessageId: String?, val direction: [MessageDirection](../../io.replixa.core.model/-message-direction/index.md), val body: String, val bodyFormat: [BodyFormat](../../io.replixa.core.model/-body-format/index.md), val senderName: String?, val senderAvatarUrl: String?, val attachments: List&lt;[Attachment](../../io.replixa.core.model/-attachment/index.md)&gt;, val status: [MessageStatus](../../io.replixa.core.model/-message-status/index.md), val aiAssistant: Boolean, val createdAt: String, val isLocal: Boolean, val localAttachments: List&lt;[LocalAttachment](../-local-attachment/index.md)&gt; = emptyList(), val error: [SendError](../-send-error/index.md)? = null)

One message on screen: a server [WidgetMessage](../../io.replixa.core.model/-widget-message/index.md) or a local send that the server has not accepted yet ([isLocal](is-local.md), [status](status.md)`PENDING` or `FAILED`). [key](key.md) is stable across the local -> server switch (the client message id for own messages), so lists can animate correctly.

## Constructors

| | |
|---|---|
| [ChatMessage](-chat-message.md) | constructor(key: String, serverId: String?, clientMessageId: String?, direction: [MessageDirection](../../io.replixa.core.model/-message-direction/index.md), body: String, bodyFormat: [BodyFormat](../../io.replixa.core.model/-body-format/index.md), senderName: String?, senderAvatarUrl: String?, attachments: List&lt;[Attachment](../../io.replixa.core.model/-attachment/index.md)&gt;, status: [MessageStatus](../../io.replixa.core.model/-message-status/index.md), aiAssistant: Boolean, createdAt: String, isLocal: Boolean, localAttachments: List&lt;[LocalAttachment](../-local-attachment/index.md)&gt; = emptyList(), error: [SendError](../-send-error/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [aiAssistant](ai-assistant.md) | val [aiAssistant](ai-assistant.md): Boolean |
| [attachments](attachments.md) | val [attachments](attachments.md): List&lt;[Attachment](../../io.replixa.core.model/-attachment/index.md)&gt; |
| [body](body.md) | val [body](body.md): String |
| [bodyFormat](body-format.md) | val [bodyFormat](body-format.md): [BodyFormat](../../io.replixa.core.model/-body-format/index.md) |
| [clientMessageId](client-message-id.md) | val [clientMessageId](client-message-id.md): String? |
| [createdAt](created-at.md) | val [createdAt](created-at.md): String<br>ISO 8601. |
| [direction](direction.md) | val [direction](direction.md): [MessageDirection](../../io.replixa.core.model/-message-direction/index.md) |
| [error](error.md) | val [error](error.md): [SendError](../-send-error/index.md)? |
| [isLocal](is-local.md) | val [isLocal](is-local.md): Boolean |
| [key](key.md) | val [key](key.md): String |
| [localAttachments](local-attachments.md) | val [localAttachments](local-attachments.md): List&lt;[LocalAttachment](../-local-attachment/index.md)&gt; |
| [senderAvatarUrl](sender-avatar-url.md) | val [senderAvatarUrl](sender-avatar-url.md): String? |
| [senderName](sender-name.md) | val [senderName](sender-name.md): String? |
| [serverId](server-id.md) | val [serverId](server-id.md): String? |
| [status](status.md) | val [status](status.md): [MessageStatus](../../io.replixa.core.model/-message-status/index.md) |