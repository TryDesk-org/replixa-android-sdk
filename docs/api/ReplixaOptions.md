# ReplixaOptions

```kotlin
package io.replixa.core

public data class ReplixaOptions(
    public val apiUrl: String = ReplixaClient.DEFAULT_API_URL,
    public val colorScheme: ColorScheme = ColorScheme.WORKSPACE,
    public val locale: String? = java.util.Locale.getDefault().toLanguageTag(),
    public val timezone: String? = java.util.TimeZone.getDefault().id,
    public val logLevel: LogLevel = LogLevel.ERROR,
    public val welcomeMessage: String? = null,
)
```

Options of [`Replixa.configure`](Replixa.md#configure) and [`ReplixaClient.configure`](ReplixaClient.md). A plain
data class: build it with named arguments and change it with `copy(...)`.

## Properties

| Property | Default | Description |
| --- | --- | --- |
| `apiUrl` | `ReplixaClient.DEFAULT_API_URL` (`https://api.replixa.io/v1`) | Base URL of the Replixa API, including `/v1`. HTTPS only. You normally leave it as is. |
| `colorScheme` | `ColorScheme.WORKSPACE` | Light or dark: see [`ColorScheme`](ColorScheme.md). |
| `locale` | the device locale (`Locale.getDefault().toLanguageTag()`) | BCP 47 language tag sent when a new visitor session starts. `null` sends none. |
| `timezone` | the device time zone (`TimeZone.getDefault().id`) | IANA time zone sent when a new visitor session starts, so your team sees the customer's local time. `null` sends none. |
| `logLevel` | `LogLevel.ERROR` | How much the SDK writes to Logcat (tag `Replixa`); see [`LogLevel`](LogLevel.md). |
| `welcomeMessage` | `null` | Text of the welcome bubble and the welcome screen's second line, used only when your workspace has no welcome message of its own. `null` or blank: the product default "How can we help you?". See [Welcome message](../guides/welcome-message.md). |

`locale` and `timezone` are read when the options object is created, so build it in `Application.onCreate`.

## Errors

`configure` throws `IllegalArgumentException` when `apiUrl` is not a URL, has no host, does not use `https`, or its
path is not exactly `/v1`.

## Example

```kotlin
Replixa.configure(
    this,
    websiteId = "YOUR_WIDGET_KEY",
    options = ReplixaOptions(
        colorScheme = ColorScheme.SYSTEM,
        logLevel = if (BuildConfig.DEBUG) LogLevel.DEBUG else LogLevel.ERROR,
        welcomeMessage = getString(R.string.support_welcome),
    ),
)
```
