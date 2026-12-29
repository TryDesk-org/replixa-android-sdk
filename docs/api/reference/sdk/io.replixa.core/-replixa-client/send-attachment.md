//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[sendAttachment](send-attachment.md)

# sendAttachment

suspend fun [sendAttachment](send-attachment.md)(attachment: [OutgoingAttachment](../-outgoing-attachment/index.md), caption: String? = null): String

Queues a file (PNG, JPEG, GIF, WebP or PDF, at most `maxAttachmentMb`), with an optional [caption](send-attachment.md). The upload reports progress in [ChatMessage.localAttachments](../-chat-message/local-attachments.md); the file is kept in memory only (after a restart it is gone).

#### Throws

| | |
|---|---|
| [ReplixaAttachmentException](../-replixa-attachment-exception/index.md) | when the workspace refuses files or the file breaks a limit. |