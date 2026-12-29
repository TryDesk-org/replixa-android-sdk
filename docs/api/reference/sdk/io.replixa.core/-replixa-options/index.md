//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaOptions](index.md)

# ReplixaOptions

data class [ReplixaOptions](index.md)(val apiUrl: String = ReplixaClient.DEFAULT_API_URL, val colorScheme: [ColorScheme](../-color-scheme/index.md) = ColorScheme.WORKSPACE, val locale: String? = java.util.Locale.getDefault().toLanguageTag(), val timezone: String? = java.util.TimeZone.getDefault().id, val logLevel: [LogLevel](../-log-level/index.md) = LogLevel.ERROR, val welcomeMessage: String? = null)

Per-workspace options of [ReplixaClient.configure](../-replixa-client/configure.md).

## Constructors

| | |
|---|---|
| [ReplixaOptions](-replixa-options.md) | constructor(apiUrl: String = ReplixaClient.DEFAULT_API_URL, colorScheme: [ColorScheme](../-color-scheme/index.md) = ColorScheme.WORKSPACE, locale: String? = java.util.Locale.getDefault().toLanguageTag(), timezone: String? = java.util.TimeZone.getDefault().id, logLevel: [LogLevel](../-log-level/index.md) = LogLevel.ERROR, welcomeMessage: String? = null) |

## Properties

| Name | Summary |
|---|---|
| [apiUrl](api-url.md) | val [apiUrl](api-url.md): String<br>API base including `/v1`. Default `https://api.replixa.io/v1`. |
| [colorScheme](color-scheme.md) | val [colorScheme](color-scheme.md): [ColorScheme](../-color-scheme/index.md) |
| [locale](locale.md) | val [locale](locale.md): String?<br>BCP 47 locale sent with a new session. |
| [logLevel](log-level.md) | val [logLevel](log-level.md): [LogLevel](../-log-level/index.md) |
| [timezone](timezone.md) | val [timezone](timezone.md): String?<br>IANA time zone sent with a new session. |
| [welcomeMessage](welcome-message.md) | val [welcomeMessage](welcome-message.md): String?<br>Welcome message of the chat: the first agent bubble of the conversation and the second line of the welcome screen. Used only when the workspace has none (its `welcomeMessage` is empty or still the product default); the workspace's own text always wins. Null or blank = the product default (&quot;How can we help you?&quot;). |