//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[BotCheckRequest](index.md)

# BotCheckRequest

class [BotCheckRequest](index.md)(val pageUrl: String, val allowedOrigin: String, val dark: Boolean)

What the core asks a [BotCheckRunner](../-bot-check-runner/index.md) to load: the native Turnstile page.

## Constructors

| | |
|---|---|
| [BotCheckRequest](-bot-check-request.md) | constructor(pageUrl: String, allowedOrigin: String, dark: Boolean) |

## Properties

| Name | Summary |
|---|---|
| [allowedOrigin](allowed-origin.md) | val [allowedOrigin](allowed-origin.md): String<br>The only origin the page's messages may come from (scheme://host:port of the page). |
| [dark](dark.md) | val [dark](dark.md): Boolean |
| [pageUrl](page-url.md) | val [pageUrl](page-url.md): String<br>`nativePageUrl#k=<site key>` (plus `&th=dark`). The fragment never reaches the server. |