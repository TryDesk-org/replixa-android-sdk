//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[setTyping](set-typing.md)

# setTyping

fun [setTyping](set-typing.md)(typing: Boolean, preview: String? = null)

Visitor typing signal. `true` is sent at most every 3 s; [preview](set-typing.md) (max 200 chars) is the live text operators see, pass null to send none.