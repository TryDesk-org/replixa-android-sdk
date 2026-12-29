# OutgoingAttachment

```kotlin
package io.replixa.core

public class OutgoingAttachment(
    public val name: String,
    public val mimeType: String?,
    public val sizeBytes: Long,
    public val open: () -> InputStream,
)
```

A file to send with [`ReplixaClient.sendAttachment`](ReplixaClient.md#sendattachment). The built-in chat creates
these from the photo picker, the file picker and the camera; you need this class only to send a file from your own
code.

| Property | Description |
| --- | --- |
| `name` | File name shown in the chat. Path separators and control characters are removed; at most 200 characters. |
| `mimeType` | `image/png`, `image/jpeg`, `image/gif`, `image/webp` or `application/pdf`. `null` = guessed from the name's extension. The server checks the bytes too. |
| `sizeBytes` | Size, checked against the workspace limit before the upload. |
| `open` | Opens the bytes. May be called more than once (retries); return a new stream each time. The SDK closes it. |

## Errors

`sendAttachment` throws [`ReplixaAttachmentException`](ReplixaException.md#replixaattachmentexception) with
`DISABLED`, `TOO_LARGE`, `TYPE_NOT_ALLOWED` or `EMPTY` before anything is uploaded.

## Example

```kotlin
val uri: Uri = /* a content:// URI your app has access to */
val attachment = OutgoingAttachment(
    name = "receipt.pdf",
    mimeType = "application/pdf",
    sizeBytes = fileSize,
    open = { context.contentResolver.openInputStream(uri) ?: error("cannot open $uri") },
)
lifecycleScope.launch {
    try {
        Replixa.client.sendAttachment(attachment, caption = "My receipt")
    } catch (e: ReplixaAttachmentException) {
        Toast.makeText(context, "File not accepted: ${e.rejection}", Toast.LENGTH_SHORT).show()
    }
}
```
