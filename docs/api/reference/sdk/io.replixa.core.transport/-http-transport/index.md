//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[HttpTransport](index.md)

# HttpTransport

interface [HttpTransport](index.md)

Executes HTTP requests. Every method throws (any exception) when there is no answer at all.

#### Inheritors

| |
|---|
| [OkHttpTransport](../-ok-http-transport/index.md) |

## Functions

| Name | Summary |
|---|---|
| [download](download.md) | abstract suspend fun [download](download.md)(request: [HttpRequest](../-http-request/index.md)): [HttpBinaryResponse](../-http-binary-response/index.md)<br>GET returning raw bytes. |
| [execute](execute.md) | abstract suspend fun [execute](execute.md)(request: [HttpRequest](../-http-request/index.md)): [HttpResponse](../-http-response/index.md) |
| [upload](upload.md) | abstract suspend fun [upload](upload.md)(request: [HttpRequest](../-http-request/index.md), file: [UploadFile](../-upload-file/index.md), onProgress: (Long, Long) -&gt; Unit): [HttpResponse](../-http-response/index.md)<br>`multipart/form-data` POST with one part named `file`. [onProgress](upload.md) gets (sent, total) bytes while the body is written; it may be called on any thread. |