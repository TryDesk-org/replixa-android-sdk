//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[WebSocketConnection](index.md)

# WebSocketConnection

interface [WebSocketConnection](index.md)

An open (or opening) socket.

## Functions

| Name | Summary |
|---|---|
| [close](close.md) | abstract fun [close](close.md)(code: Int, reason: String?)<br>Starts a graceful close. |
| [send](send.md) | abstract fun [send](send.md)(text: String): Boolean<br>Queues a text frame; false when the socket is closing or closed. |