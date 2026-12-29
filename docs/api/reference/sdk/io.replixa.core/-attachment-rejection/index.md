//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[AttachmentRejection](index.md)

# AttachmentRejection

enum class [AttachmentRejection](index.md) : Enum&lt;[AttachmentRejection](index.md)&gt; 

Why an attachment was refused before upload.

## Entries

| | |
|---|---|
| [DISABLED](-d-i-s-a-b-l-e-d/index.md) | [DISABLED](-d-i-s-a-b-l-e-d/index.md)<br>The workspace does not accept files (`allowFiles` off or no `attachments` feature). |
| [TOO_LARGE](-t-o-o_-l-a-r-g-e/index.md) | [TOO_LARGE](-t-o-o_-l-a-r-g-e/index.md)<br>Larger than `maxAttachmentMb`. |
| [TYPE_NOT_ALLOWED](-t-y-p-e_-n-o-t_-a-l-l-o-w-e-d/index.md) | [TYPE_NOT_ALLOWED](-t-y-p-e_-n-o-t_-a-l-l-o-w-e-d/index.md)<br>Visitors may send PNG, JPEG, GIF, WebP and PDF only. |
| [EMPTY](-e-m-p-t-y/index.md) | [EMPTY](-e-m-p-t-y/index.md)<br>Empty file. |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | val [entries](entries.md): EnumEntries&lt;[AttachmentRejection](index.md)&gt;<br>Returns an immutable kotlin.enums.EnumEntries list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | fun [valueOf](value-of.md)(value: String): [AttachmentRejection](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | fun [values](values.md)(): Array&lt;[AttachmentRejection](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |