//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[UploadFile](index.md)

# UploadFile

class [UploadFile](index.md)(val fileName: String, val mimeType: String, val sizeBytes: Long, val open: () -&gt; InputStream)

The single `file` part of a multipart upload. [open](open.md) is called once per attempt and the stream is closed after.

## Constructors

| | |
|---|---|
| [UploadFile](-upload-file.md) | constructor(fileName: String, mimeType: String, sizeBytes: Long, open: () -&gt; InputStream) |

## Properties

| Name | Summary |
|---|---|
| [fileName](file-name.md) | val [fileName](file-name.md): String |
| [mimeType](mime-type.md) | val [mimeType](mime-type.md): String |
| [open](open.md) | val [open](open.md): () -&gt; InputStream |
| [sizeBytes](size-bytes.md) | val [sizeBytes](size-bytes.md): Long |