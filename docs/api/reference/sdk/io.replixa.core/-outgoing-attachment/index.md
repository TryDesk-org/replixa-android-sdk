//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[OutgoingAttachment](index.md)

# OutgoingAttachment

class [OutgoingAttachment](index.md)(val name: String, val mimeType: String?, val sizeBytes: Long, val open: () -&gt; InputStream)

A file to send ([ReplixaClient.sendAttachment](../-replixa-client/send-attachment.md)). [open](open.md) may be called more than once (retries).

## Constructors

| | |
|---|---|
| [OutgoingAttachment](-outgoing-attachment.md) | constructor(name: String, mimeType: String?, sizeBytes: Long, open: () -&gt; InputStream) |

## Properties

| Name | Summary |
|---|---|
| [mimeType](mime-type.md) | val [mimeType](mime-type.md): String?<br>Null = guessed from the name's extension. The server judges the bytes anyway. |
| [name](name.md) | val [name](name.md): String |
| [open](open.md) | val [open](open.md): () -&gt; InputStream |
| [sizeBytes](size-bytes.md) | val [sizeBytes](size-bytes.md): Long |