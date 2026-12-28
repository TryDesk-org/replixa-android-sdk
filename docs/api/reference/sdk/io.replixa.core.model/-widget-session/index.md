//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetSession](index.md)

# WidgetSession

@Serializable

data class [WidgetSession](index.md)(val visitorToken: String, val visitorId: String, val resumed: Boolean, val expiresAt: String)

`WidgetSession`: the visitor credential. [visitorToken](visitor-token.md) is `vt_` + 43 base64url characters.

## Constructors

| | |
|---|---|
| [WidgetSession](-widget-session.md) | constructor(visitorToken: String, visitorId: String, resumed: Boolean, expiresAt: String) |

## Properties

| Name | Summary |
|---|---|
| [expiresAt](expires-at.md) | val [expiresAt](expires-at.md): String<br>Sliding expiry (ISO 8601). |
| [resumed](resumed.md) | val [resumed](resumed.md): Boolean<br>False when a new visitor was created (the stored token was unknown, expired or absent). |
| [visitorId](visitor-id.md) | val [visitorId](visitor-id.md): String |
| [visitorToken](visitor-token.md) | val [visitorToken](visitor-token.md): String |