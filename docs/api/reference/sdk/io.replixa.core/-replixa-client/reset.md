//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[reset](reset.md)

# reset

fun [reset](reset.md)()

Forgets the visitor of the current website ID (call on logout): deletes the stored token, the stored queue and unread marker, closes the socket and drops the conversation, the identity, custom data and unsent messages. The next message starts a new, anonymous visitor.