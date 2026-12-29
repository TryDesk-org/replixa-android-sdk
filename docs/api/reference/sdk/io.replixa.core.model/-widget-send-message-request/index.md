//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetSendMessageRequest](index.md)

# WidgetSendMessageRequest

@Serializable

data class [WidgetSendMessageRequest](index.md)(val clientMessageId: String, val body: String = &quot;&quot;, val attachmentIds: List&lt;String&gt; = emptyList(), val prechat: [Prechat](../-prechat/index.md)? = null)

`WidgetSendMessageRequest` (`POST /v1/widget/messages`). [clientMessageId](client-message-id.md) is reused on every retry.

## Constructors

| | |
|---|---|
| [WidgetSendMessageRequest](-widget-send-message-request.md) | constructor(clientMessageId: String, body: String = &quot;&quot;, attachmentIds: List&lt;String&gt; = emptyList(), prechat: [Prechat](../-prechat/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [attachmentIds](attachment-ids.md) | val [attachmentIds](attachment-ids.md): List&lt;String&gt; |
| [body](body.md) | val [body](body.md): String |
| [clientMessageId](client-message-id.md) | val [clientMessageId](client-message-id.md): String |
| [prechat](prechat.md) | val [prechat](prechat.md): [Prechat](../-prechat/index.md)? |