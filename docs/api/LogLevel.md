# LogLevel

```kotlin
package io.replixa.core

public enum class LogLevel { NONE, ERROR, INFO, DEBUG }
```

Verbosity of the SDK's log. Set it with [`ReplixaOptions.logLevel`](ReplixaOptions.md). The `Replixa` facade writes
to Logcat with the tag `Replixa` (`Log.e`, `Log.i`, `Log.d`).

| Value | Logs |
| --- | --- |
| `NONE` | Nothing. |
| `ERROR` (default) | Errors only. |
| `INFO` | Errors and informational lines, such as the outcome of the bot check for a new visitor. |
| `DEBUG` | Everything, including retries of queued messages. For development. |

Tokens, signatures and message text are never logged at any level.

```kotlin
ReplixaOptions(logLevel = if (BuildConfig.DEBUG) LogLevel.DEBUG else LogLevel.ERROR)
```
