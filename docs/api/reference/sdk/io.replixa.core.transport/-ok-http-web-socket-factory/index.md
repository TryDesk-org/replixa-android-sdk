//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[OkHttpWebSocketFactory](index.md)

# OkHttpWebSocketFactory

class [OkHttpWebSocketFactory](index.md)(client: OkHttpClient) : [WebSocketFactory](../-web-socket-factory/index.md)

[WebSocketFactory](../-web-socket-factory/index.md) on OkHttp. Set `pingInterval` on the client to answer server protocol pings faster.

## Constructors

| | |
|---|---|
| [OkHttpWebSocketFactory](-ok-http-web-socket-factory.md) | constructor(client: OkHttpClient) |

## Functions

| Name | Summary |
|---|---|
| [open](open.md) | open override fun [open](open.md)(url: String, headers: Map&lt;String, String&gt;, listener: [WebSocketListener](../-web-socket-listener/index.md)): [WebSocketConnection](../-web-socket-connection/index.md) |