//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[LocalAttachment](index.md)

# LocalAttachment

data class [LocalAttachment](index.md)(val name: String, val mimeType: String, val sizeBytes: Long, val progress: Float, val uploaded: Boolean)

A file of a local message that is not sent yet (in memory only; after a restart it is gone).

## Constructors

| | |
|---|---|
| [LocalAttachment](-local-attachment.md) | constructor(name: String, mimeType: String, sizeBytes: Long, progress: Float, uploaded: Boolean) |

## Properties

| Name | Summary |
|---|---|
| [mimeType](mime-type.md) | val [mimeType](mime-type.md): String |
| [name](name.md) | val [name](name.md): String |
| [progress](progress.md) | val [progress](progress.md): Float<br>0 to 1 while uploading. |
| [sizeBytes](size-bytes.md) | val [sizeBytes](size-bytes.md): Long |
| [uploaded](uploaded.md) | val [uploaded](uploaded.md): Boolean |