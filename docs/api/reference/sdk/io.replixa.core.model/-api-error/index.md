//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[ApiError](index.md)

# ApiError

@Serializable

data class [ApiError](index.md)(val code: String, val message: String, val details: JsonObject? = null, val requestId: String? = null)

Inner object of [ApiErrorBody](../-api-error-body/index.md). [code](code.md) is one of `ERROR_CODES`; kept as a string for forward compatibility.

## Constructors

| | |
|---|---|
| [ApiError](-api-error.md) | constructor(code: String, message: String, details: JsonObject? = null, requestId: String? = null) |

## Properties

| Name | Summary |
|---|---|
| [code](code.md) | val [code](code.md): String |
| [details](details.md) | val [details](details.md): JsonObject? |
| [message](message.md) | val [message](message.md): String |
| [requestId](request-id.md) | val [requestId](request-id.md): String? |