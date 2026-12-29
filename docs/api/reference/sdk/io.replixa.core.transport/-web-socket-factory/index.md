//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[WebSocketFactory](index.md)

# WebSocketFactory

fun interface [WebSocketFactory](index.md)

Opens WebSockets. Callbacks may arrive on any thread.

#### Inheritors

| |
|---|
| [OkHttpWebSocketFactory](../-ok-http-web-socket-factory/index.md) |

## Functions

| Name | Summary |
|---|---|
| [open](open.md) | abstract fun [open](open.md)(url: String, headers: Map&lt;String, String&gt;, listener: [WebSocketListener](../-web-socket-listener/index.md)): [WebSocketConnection](../-web-socket-connection/index.md) |