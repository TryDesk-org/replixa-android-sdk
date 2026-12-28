//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[SendError](index.md)

# SendError

data class [SendError](index.md)(val code: String, val httpStatus: Int?, val reason: String?)

Why a local message is `FAILED`. [code](code.md) is the API error code (`ATTACHMENT_TOO_LARGE`, ...) or `BOT_CHECK`.

## Constructors

| | |
|---|---|
| [SendError](-send-error.md) | constructor(code: String, httpStatus: Int?, reason: String?) |

## Properties

| Name | Summary |
|---|---|
| [code](code.md) | val [code](code.md): String |
| [httpStatus](http-status.md) | val [httpStatus](http-status.md): Int? |
| [reason](reason.md) | val [reason](reason.md): String? |