//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[remove](remove.md)

# remove

fun [remove](remove.md)(clientMessageId: String): Boolean

Removes a local message that is not sent (failed or still queued). A file whose upload is running is cancelled; once its upload finished the send cannot be taken back. Returns false when there is none.