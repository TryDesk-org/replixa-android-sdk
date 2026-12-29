//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[OkHttpTransport](index.md)

# OkHttpTransport

class [OkHttpTransport](index.md)(client: OkHttpClient) : [HttpTransport](../-http-transport/index.md)

[HttpTransport](../-http-transport/index.md) on OkHttp. Cancelling the coroutine cancels the call.

## Constructors

| | |
|---|---|
| [OkHttpTransport](-ok-http-transport.md) | constructor(client: OkHttpClient) |

## Functions

| Name | Summary |
|---|---|
| [download](download.md) | open suspend override fun [download](download.md)(request: [HttpRequest](../-http-request/index.md)): [HttpBinaryResponse](../-http-binary-response/index.md)<br>GET returning raw bytes. |
| [execute](execute.md) | open suspend override fun [execute](execute.md)(request: [HttpRequest](../-http-request/index.md)): [HttpResponse](../-http-response/index.md) |
| [upload](upload.md) | open suspend override fun [upload](upload.md)(request: [HttpRequest](../-http-request/index.md), file: [UploadFile](../-upload-file/index.md), onProgress: (Long, Long) -&gt; Unit): [HttpResponse](../-http-response/index.md)<br>`multipart/form-data` POST with one part named `file`. [onProgress](../-http-transport/upload.md) gets (sent, total) bytes while the body is written; it may be called on any thread. |