//[Replixa Android SDK](../../index.md)/[io.replixa.core.protocol](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [RealtimeConstants](-realtime-constants/index.md) | object [RealtimeConstants](-realtime-constants/index.md)<br>Timing constants shared with the server (`REALTIME`). |
| [ServerFrame](-server-frame/index.md) | sealed interface [ServerFrame](-server-frame/index.md)<br>Server -> client frames of the visitor socket: realtime events (`type`) and control frames (`op`). |
| [VisitorRevokedReason](-visitor-revoked-reason/index.md) | @Serializable<br>enum class [VisitorRevokedReason](-visitor-revoked-reason/index.md) : Enum&lt;[VisitorRevokedReason](-visitor-revoked-reason/index.md)&gt; <br>Reason of an `auth.revoked` event (always followed by close 4410). |
| [WsCloseCodes](-ws-close-codes/index.md) | object [WsCloseCodes](-ws-close-codes/index.md)<br>Application close codes (`WS_CLOSE_CODES`). |