//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[retry](retry.md)

# retry

fun [retry](retry.md)(clientMessageId: String): Boolean

Sends a `FAILED` message again (same client message id). Returns false when there is no such failed message.