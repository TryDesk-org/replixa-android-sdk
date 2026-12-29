//[Replixa Android SDK](../../index.md)/[io.replixa.core.transport](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [HttpBinaryResponse](-http-binary-response/index.md) | class [HttpBinaryResponse](-http-binary-response/index.md)(val status: Int, val bytes: ByteArray, val headers: Map&lt;String, String&gt; = emptyMap())<br>A binary HTTP answer (attachment download). |
| [HttpRequest](-http-request/index.md) | class [HttpRequest](-http-request/index.md)(val method: String, val url: String, val headers: Map&lt;String, String&gt; = emptyMap(), val body: String? = null)<br>One HTTP request. [body](-http-request/body.md) is UTF-8 JSON when present. |
| [HttpResponse](-http-response/index.md) | class [HttpResponse](-http-response/index.md)(val status: Int, val body: String, val headers: Map&lt;String, String&gt; = emptyMap())<br>One HTTP answer, whatever the status. [body](-http-response/body.md) is the UTF-8 text (empty for 204). |
| [HttpTransport](-http-transport/index.md) | interface [HttpTransport](-http-transport/index.md)<br>Executes HTTP requests. Every method throws (any exception) when there is no answer at all. |
| [OkHttpTransport](-ok-http-transport/index.md) | class [OkHttpTransport](-ok-http-transport/index.md)(client: OkHttpClient) : [HttpTransport](-http-transport/index.md)<br>[HttpTransport](-http-transport/index.md) on OkHttp. Cancelling the coroutine cancels the call. |
| [OkHttpWebSocketFactory](-ok-http-web-socket-factory/index.md) | class [OkHttpWebSocketFactory](-ok-http-web-socket-factory/index.md)(client: OkHttpClient) : [WebSocketFactory](-web-socket-factory/index.md)<br>[WebSocketFactory](-web-socket-factory/index.md) on OkHttp. Set `pingInterval` on the client to answer server protocol pings faster. |
| [UploadFile](-upload-file/index.md) | class [UploadFile](-upload-file/index.md)(val fileName: String, val mimeType: String, val sizeBytes: Long, val open: () -&gt; InputStream)<br>The single `file` part of a multipart upload. [open](-upload-file/open.md) is called once per attempt and the stream is closed after. |
| [WebSocketConnection](-web-socket-connection/index.md) | interface [WebSocketConnection](-web-socket-connection/index.md)<br>An open (or opening) socket. |
| [WebSocketFactory](-web-socket-factory/index.md) | fun interface [WebSocketFactory](-web-socket-factory/index.md)<br>Opens WebSockets. Callbacks may arrive on any thread. |
| [WebSocketListener](-web-socket-listener/index.md) | interface [WebSocketListener](-web-socket-listener/index.md)<br>Socket events. Exactly one of [onClosed](-web-socket-listener/on-closed.md) or [onFailure](-web-socket-listener/on-failure.md) ends a socket. |