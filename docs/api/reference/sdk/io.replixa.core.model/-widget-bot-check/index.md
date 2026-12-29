//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetBotCheck](index.md)

# WidgetBotCheck

@Serializable

data class [WidgetBotCheck](index.md)(val provider: String, val siteKey: String, val nativePageUrl: String)

`WidgetConfig.botCheck`: the provider (`turnstile` today), its public site key and the native page to load it in.

## Constructors

| | |
|---|---|
| [WidgetBotCheck](-widget-bot-check.md) | constructor(provider: String, siteKey: String, nativePageUrl: String) |

## Properties

| Name | Summary |
|---|---|
| [nativePageUrl](native-page-url.md) | val [nativePageUrl](native-page-url.md): String<br>`<widget CDN>/v/<version>/turnstile-native.html`; https only. |
| [provider](provider.md) | val [provider](provider.md): String |
| [siteKey](site-key.md) | val [siteKey](site-key.md): String |