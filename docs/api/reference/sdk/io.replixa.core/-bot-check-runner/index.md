//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[BotCheckRunner](index.md)

# BotCheckRunner

fun interface [BotCheckRunner](index.md)

Runs the native bot check page and returns its single answer. The Android module implements it with an off-screen WebView and the androidx.webkit `replixa` listener restricted to [BotCheckRequest.allowedOrigin](../-bot-check-request/allowed-origin.md). The core applies the 30 s timeout and the one retry after `failed`.

#### Inheritors

| |
|---|
| [WebViewBotCheck](../../io.replixa.android/-web-view-bot-check/index.md) |

## Functions

| Name | Summary |
|---|---|
| [run](run.md) | abstract suspend fun [run](run.md)(request: [BotCheckRequest](../-bot-check-request/index.md)): [BotCheckResult](../-bot-check-result/index.md) |