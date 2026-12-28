//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaAttachmentException](index.md)

# ReplixaAttachmentException

class [ReplixaAttachmentException](index.md)(val rejection: [AttachmentRejection](../-attachment-rejection/index.md)) : [ReplixaException](../-replixa-exception/index.md)

Thrown by [ReplixaClient.sendAttachment](../-replixa-client/send-attachment.md) when the file breaks a limit from the workspace config.

## Constructors

| | |
|---|---|
| [ReplixaAttachmentException](-replixa-attachment-exception.md) | constructor(rejection: [AttachmentRejection](../-attachment-rejection/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [rejection](rejection.md) | val [rejection](rejection.md): [AttachmentRejection](../-attachment-rejection/index.md) |