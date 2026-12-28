# ChatMessage

```kotlin
package io.replixa.core

public data class ChatMessage(
    public val key: String,
    public val serverId: String?,
    public val clientMessageId: String?,
    public val direction: MessageDirection,
    public val body: String,
    public val bodyFormat: BodyFormat,
    public val senderName: String?,
    public val senderAvatarUrl: String?,
    public val attachments: List<Attachment>,
    public val status: MessageStatus,
    public val aiAssistant: Boolean,
    public val createdAt: String,
    public val isLocal: Boolean,
    public val localAttachments: List<LocalAttachment> = emptyList(),
    public val error: SendError? = null,
)
```

One message in [`ReplixaState.messages`](ReplixaState.md) and in `ReplixaEvent.MessageReceived`: a message from the
server, or a local send the server has not accepted yet.

| Property | Description |
| --- | --- |
| `key` | Stable ID for lists: the client message ID for the customer's own messages, so it does not change when the server accepts the message. |
| `serverId` | Server message ID; `null` while local. |
| `clientMessageId` | ID returned by `sendMessage` / `sendAttachment` (the customer's messages only). |
| `direction` | `MessageDirection.IN` = from the customer, `OUT` = from your team or your AI agent, `SYSTEM` = a system note. |
| `body` | Text. `bodyFormat` is `TEXT` or `MARKDOWN` (rendered by the chat with a restricted renderer, never HTML). |
| `senderName`, `senderAvatarUrl` | Your team member's name and photo (team messages). |
| `attachments` | Uploaded files (`Attachment`: `name`, `mime`, `sizeBytes`, `kind`, `width` / `height` for images); download them with `ReplixaClient.downloadAttachment`. |
| `status` | `MessageStatus`: `PENDING`, `SENT`, `DELIVERED` or `FAILED`. |
| `aiAssistant` | Written by your AI agent. |
| `createdAt` | ISO 8601 time. |
| `isLocal` | Not accepted by the server yet (`PENDING` or `FAILED`). |
| `localAttachments` | Files of a local message, with upload progress. |
| `error` | Why a local message is `FAILED`. |

## LocalAttachment

```kotlin
public data class LocalAttachment(
    public val name: String,
    public val mimeType: String,
    public val sizeBytes: Long,
    public val progress: Float,
    public val uploaded: Boolean,
)
```

A file of a message that is not sent yet. `progress` goes from 0 to 1 while uploading. Kept in memory only.

## SendError

```kotlin
public data class SendError(public val code: String, public val httpStatus: Int?, public val reason: String?)
```

`code` is the API error code (for example `ATTACHMENT_TOO_LARGE`) or `BOT_CHECK`; `httpStatus` and `reason` when the
server sent them. Use `ReplixaClient.retry(clientMessageId)` or `remove(clientMessageId)`.
