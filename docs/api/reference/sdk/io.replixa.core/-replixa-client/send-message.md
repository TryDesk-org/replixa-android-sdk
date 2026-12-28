//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[sendMessage](send-message.md)

# sendMessage

fun [sendMessage](send-message.md)(text: String, prechat: [Prechat](../../io.replixa.core.model/-prechat/index.md)? = null): String

Queues a text message and returns its client message id. It shows at once as `PENDING`, is stored on disk (survives process death), sent in order when a session and the network are there, retried with backoff after network errors, 408, 429 and 5xx (same id, so never twice), and marked `FAILED` on a permanent error ([retry](retry.md)).