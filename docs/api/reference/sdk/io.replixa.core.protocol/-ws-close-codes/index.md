//[Replixa Android SDK](../../../index.md)/[io.replixa.core.protocol](../index.md)/[WsCloseCodes](index.md)

# WsCloseCodes

object [WsCloseCodes](index.md)

Application close codes (`WS_CLOSE_CODES`).

## Properties

| Name | Summary |
|---|---|
| [AUTH_REVOKED](-a-u-t-h_-r-e-v-o-k-e-d.md) | const val [AUTH_REVOKED](-a-u-t-h_-r-e-v-o-k-e-d.md): Int = 4410<br>Visitor token invalid or revoked: never reconnect with that token. |
| [FORBIDDEN](-f-o-r-b-i-d-d-e-n.md) | const val [FORBIDDEN](-f-o-r-b-i-d-d-e-n.md): Int = 4403<br>Origin not allowed: never reconnect. |
| [HEARTBEAT_TIMEOUT](-h-e-a-r-t-b-e-a-t_-t-i-m-e-o-u-t.md) | const val [HEARTBEAT_TIMEOUT](-h-e-a-r-t-b-e-a-t_-t-i-m-e-o-u-t.md): Int = 4408 |
| [RATE_LIMITED](-r-a-t-e_-l-i-m-i-t-e-d.md) | const val [RATE_LIMITED](-r-a-t-e_-l-i-m-i-t-e-d.md): Int = 4429<br>Too many sockets: reconnect at the backoff cap. |
| [SERVICE_RESTART](-s-e-r-v-i-c-e_-r-e-s-t-a-r-t.md) | const val [SERVICE_RESTART](-s-e-r-v-i-c-e_-r-e-s-t-a-r-t.md): Int = 4503 |
| [UNAUTHENTICATED](-u-n-a-u-t-h-e-n-t-i-c-a-t-e-d.md) | const val [UNAUTHENTICATED](-u-n-a-u-t-h-e-n-t-i-c-a-t-e-d.md): Int = 4401 |