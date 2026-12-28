//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[Attachment](index.md)

# Attachment

@Serializable

data class [Attachment](index.md)(val id: String, val name: String, val mime: String, val sizeBytes: Long, val kind: [AttachmentKind](../-attachment-kind/index.md), val width: Int? = null, val height: Int? = null, val url: String, val createdAt: String)

`Attachment`. [url](url.md) is relative to the API origin (`/v1/widget/attachments/:id`) and needs the visitor token as a Bearer header; it is never a public URL.

## Constructors

| | |
|---|---|
| [Attachment](-attachment.md) | constructor(id: String, name: String, mime: String, sizeBytes: Long, kind: [AttachmentKind](../-attachment-kind/index.md), width: Int? = null, height: Int? = null, url: String, createdAt: String) |

## Properties

| Name | Summary |
|---|---|
| [createdAt](created-at.md) | val [createdAt](created-at.md): String |
| [height](height.md) | val [height](height.md): Int? |
| [id](id.md) | val [id](id.md): String |
| [kind](kind.md) | val [kind](kind.md): [AttachmentKind](../-attachment-kind/index.md) |
| [mime](mime.md) | val [mime](mime.md): String<br>Sniffed MIME type (`ATTACHMENT_MIME_ALLOWLIST`). Kept as a string so a widened list never breaks decoding. |
| [name](name.md) | val [name](name.md): String |
| [sizeBytes](size-bytes.md) | val [sizeBytes](size-bytes.md): Long |
| [url](url.md) | val [url](url.md): String |
| [width](width.md) | val [width](width.md): Int? |