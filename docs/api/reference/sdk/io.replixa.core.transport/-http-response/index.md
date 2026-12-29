//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[HttpResponse](index.md)

# HttpResponse

class [HttpResponse](index.md)(val status: Int, val body: String, val headers: Map&lt;String, String&gt; = emptyMap())

One HTTP answer, whatever the status. [body](body.md) is the UTF-8 text (empty for 204).

## Constructors

| | |
|---|---|
| [HttpResponse](-http-response.md) | constructor(status: Int, body: String, headers: Map&lt;String, String&gt; = emptyMap()) |

## Properties

| Name | Summary |
|---|---|
| [body](body.md) | val [body](body.md): String |
| [headers](headers.md) | val [headers](headers.md): Map&lt;String, String&gt; |
| [status](status.md) | val [status](status.md): Int |