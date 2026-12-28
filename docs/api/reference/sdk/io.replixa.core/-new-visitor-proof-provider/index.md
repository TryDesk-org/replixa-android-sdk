//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[NewVisitorProofProvider](index.md)

# NewVisitorProofProvider

fun interface [NewVisitorProofProvider](index.md)

Proof that a NEW visitor is a person, as headers for `POST /v1/widget/sessions`. Asked only when a new visitor is created, never on resume. Overrides the built-in bot check; mostly for tests and custom setups.

## Functions

| Name | Summary |
|---|---|
| [headers](headers.md) | abstract suspend fun [headers](headers.md)(): Map&lt;String, String&gt;<br>A fresh, single-use proof per call. |