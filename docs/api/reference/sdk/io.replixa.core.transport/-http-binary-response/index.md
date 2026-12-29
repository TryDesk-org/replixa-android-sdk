//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[HttpBinaryResponse](index.md)

# HttpBinaryResponse

class [HttpBinaryResponse](index.md)(val status: Int, val bytes: ByteArray, val headers: Map&lt;String, String&gt; = emptyMap())

A binary HTTP answer (attachment download).

## Constructors

| | |
|---|---|
| [HttpBinaryResponse](-http-binary-response.md) | constructor(status: Int, bytes: ByteArray, headers: Map&lt;String, String&gt; = emptyMap()) |

## Properties

| Name | Summary |
|---|---|
| [bytes](bytes.md) | val [bytes](bytes.md): ByteArray |
| [headers](headers.md) | val [headers](headers.md): Map&lt;String, String&gt;<br>Lower-case header names. |
| [status](status.md) | val [status](status.md): Int |