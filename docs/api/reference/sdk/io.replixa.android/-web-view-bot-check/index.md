//[Replixa Android SDK](../../../index.md)/[io.replixa.android](../index.md)/[WebViewBotCheck](index.md)

# WebViewBotCheck

class [WebViewBotCheck](index.md)(context: Context) : [BotCheckRunner](../../io.replixa.core/-bot-check-runner/index.md)

Runs the native Turnstile page (`turnstile-native.html`) in an OFF-SCREEN WebView that is never attached to a window, takes its single answer through the androidx.webkit listener `replixa` (allowed origin: the widget CDN only, never `*`) and destroys the view. The core applies the 30 s timeout and the retry.

## Constructors

| | |
|---|---|
| [WebViewBotCheck](-web-view-bot-check.md) | constructor(context: Context) |

## Functions

| Name | Summary |
|---|---|
| [run](run.md) | open suspend override fun [run](run.md)(request: [BotCheckRequest](../../io.replixa.core/-bot-check-request/index.md)): [BotCheckResult](../../io.replixa.core/-bot-check-result/index.md) |