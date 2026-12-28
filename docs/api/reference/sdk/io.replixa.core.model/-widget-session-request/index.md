//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetSessionRequest](index.md)

# WidgetSessionRequest

@Serializable

data class [WidgetSessionRequest](index.md)(val key: String, val visitorToken: String? = null, val pageUrl: String? = null, val referrer: String? = null, val locale: String? = null, val timezone: String? = null)

`WidgetSessionRequest` (`POST /v1/widget/sessions`).

## Constructors

| | |
|---|---|
| [WidgetSessionRequest](-widget-session-request.md) | constructor(key: String, visitorToken: String? = null, pageUrl: String? = null, referrer: String? = null, locale: String? = null, timezone: String? = null) |

## Properties

| Name | Summary |
|---|---|
| [key](key.md) | val [key](key.md): String |
| [locale](locale.md) | val [locale](locale.md): String? |
| [pageUrl](page-url.md) | val [pageUrl](page-url.md): String? |
| [referrer](referrer.md) | val [referrer](referrer.md): String? |
| [timezone](timezone.md) | val [timezone](timezone.md): String? |
| [visitorToken](visitor-token.md) | val [visitorToken](visitor-token.md): String? |