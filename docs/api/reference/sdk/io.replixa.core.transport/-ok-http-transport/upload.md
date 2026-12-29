//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[OkHttpTransport](index.md)/[upload](upload.md)

# upload

open suspend override fun [upload](upload.md)(request: [HttpRequest](../-http-request/index.md), file: [UploadFile](../-upload-file/index.md), onProgress: (Long, Long) -&gt; Unit): [HttpResponse](../-http-response/index.md)

`multipart/form-data` POST with one part named `file`. [onProgress](../-http-transport/upload.md) gets (sent, total) bytes while the body is written; it may be called on any thread.