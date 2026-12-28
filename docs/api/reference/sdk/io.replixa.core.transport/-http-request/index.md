//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[HttpRequest](index.md)

# HttpRequest

class [HttpRequest](index.md)(val method: String, val url: String, val headers: Map&lt;String, String&gt; = emptyMap(), val body: String? = null)

One HTTP request. [body](body.md) is UTF-8 JSON when present.

## Constructors

| | |
|---|---|
| [HttpRequest](-http-request.md) | constructor(method: String, url: String, headers: Map&lt;String, String&gt; = emptyMap(), body: String? = null) |

## Properties

| Name | Summary |
|---|---|
| [body](body.md) | val [body](body.md): String? |
| [headers](headers.md) | val [headers](headers.md): Map&lt;String, String&gt; |
| [method](method.md) | val [method](method.md): String |
| [url](url.md) | val [url](url.md): String |