//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaApiException](index.md)

# ReplixaApiException

class [ReplixaApiException](index.md)(val code: String, val httpStatus: Int, message: String, val details: JsonObject? = null, val requestId: String? = null) : [ReplixaException](../-replixa-exception/index.md)

The API answered with an `ApiErrorBody`. [code](code.md) is the contract error code (`WIDGET_VISITOR_TOKEN_INVALID`, `WIDGET_REIDENTIFY_REQUIRED`, `RATE_LIMITED`, ...); [details](details.md) carries e.g. `reason: "turnstile_failed"`.

## Constructors

| | |
|---|---|
| [ReplixaApiException](-replixa-api-exception.md) | constructor(code: String, httpStatus: Int, message: String, details: JsonObject? = null, requestId: String? = null) |

## Properties

| Name | Summary |
|---|---|
| [code](code.md) | val [code](code.md): String |
| [details](details.md) | val [details](details.md): JsonObject? |
| [httpStatus](http-status.md) | val [httpStatus](http-status.md): Int |
| [isTransient](is-transient.md) | val [isTransient](is-transient.md): Boolean<br>Worth retrying later with the same idempotency key: rate limits, timeouts and server errors. |
| [reason](reason.md) | val [reason](reason.md): String?<br>`details.reason` when the server sent one. |
| [requestId](request-id.md) | val [requestId](request-id.md): String? |