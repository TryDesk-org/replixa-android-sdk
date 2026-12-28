//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[setCustomData](set-custom-data.md)

# setCustomData

fun [setCustomData](set-custom-data.md)(data: Map&lt;String, Any&gt;)

Custom contact data (String up to 500 chars, Number, Boolean; keys 1 to 64 chars; other values are dropped). Sent with the identity; merged with earlier calls. Errors arrive as [ReplixaEvent.Error](../-replixa-event/-error/index.md).