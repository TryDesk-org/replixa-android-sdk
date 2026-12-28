# ReplixaException

```kotlin
package io.replixa.core

public sealed class ReplixaException(message: String, cause: Throwable? = null) : Exception(message, cause)
```

Base class of every error the SDK reports: thrown by suspending functions such as
[`Replixa.identify`](Replixa.md#identify) and delivered in [`ReplixaEvent.Error`](ReplixaEvent.md) for background
work. Catch `ReplixaException` to handle all of them. Wrong arguments (a malformed widget key, an `http` API URL, an
empty message) are programming errors and throw `IllegalArgumentException` instead; calls before `configure` throw
`IllegalStateException` from the `Replixa` facade.

## Subclasses

### ReplixaNetworkException

```kotlin
public class ReplixaNetworkException(message: String, cause: Throwable? = null) : ReplixaException
```

The request never got an HTTP answer: offline, DNS, TLS or timeout. `cause` is the underlying `IOException`. Queued
messages stay queued and are retried automatically.

### ReplixaApiException

```kotlin
public class ReplixaApiException(
    public val code: String,
    public val httpStatus: Int,
    message: String,
    public val details: JsonObject? = null,
    public val requestId: String? = null,
) : ReplixaException
```

The Replixa API answered with an error.

| Property | Description |
| --- | --- |
| `code` | The API error code, for example `WIDGET_ORIGIN_NOT_ALLOWED` (this app is not in the workspace's mobile apps), `WIDGET_VISITOR_TOKEN_INVALID`, `WIDGET_REIDENTIFY_REQUIRED`, `RATE_LIMITED`, `ATTACHMENT_TOO_LARGE`. |
| `httpStatus` | HTTP status code. |
| `details` | Extra fields from the server, as JSON, when it sent any. |
| `reason` | `details.reason` when it is a string, for example `app_not_allowed`. |
| `requestId` | The request ID of the answer; quote it when you contact support. |
| `isTransient` | `true` for 408, 429 and 5xx: worth retrying later. |

### ReplixaBotCheckException

```kotlin
public class ReplixaBotCheckException(public val reason: String) : ReplixaException
```

A **new** visitor must pass an invisible bot check before its first message; it did not. `reason`: `failed` (refused
twice), `unavailable` (the check page did not load, the device has no WebView, or 30 seconds passed) or `config`
(the workspace's bot check settings are wrong). Returning visitors never run the check.

### ReplixaNotConfiguredException

```kotlin
public class ReplixaNotConfiguredException : ReplixaException
```

A `ReplixaClient` function that needs a workspace was called before `ReplixaClient.configure`. (The `Replixa`
facade throws `IllegalStateException` earlier, when `Replixa.client` is read.)

### ReplixaAttachmentException

```kotlin
public class ReplixaAttachmentException(public val rejection: AttachmentRejection) : ReplixaException
```

Thrown by [`ReplixaClient.sendAttachment`](ReplixaClient.md#sendattachment) before anything is uploaded, when the
file breaks a limit of your workspace.

## AttachmentRejection

```kotlin
public enum class AttachmentRejection { DISABLED, TOO_LARGE, TYPE_NOT_ALLOWED, EMPTY }
```

| Value | Meaning |
| --- | --- |
| `DISABLED` | The workspace does not accept files from customers. |
| `TOO_LARGE` | Larger than the workspace's maximum attachment size. |
| `TYPE_NOT_ALLOWED` | Not PNG, JPEG, GIF, WebP or PDF. |
| `EMPTY` | The file is empty. |

## Example

```kotlin
try {
    Replixa.identify(user)
} catch (e: ReplixaApiException) {
    Log.w("MyApp", "Replixa refused identify: ${e.code} (request ${e.requestId})")
} catch (e: ReplixaException) {
    Log.w("MyApp", "Replixa identify failed", e)
}
```
