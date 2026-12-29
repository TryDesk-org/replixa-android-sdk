//[Replixa Android SDK](../../../index.md)/[io.replixa.core.transport](../index.md)/[WebSocketListener](index.md)

# WebSocketListener

interface [WebSocketListener](index.md)

Socket events. Exactly one of [onClosed](on-closed.md) or [onFailure](on-failure.md) ends a socket.

## Functions

| Name | Summary |
|---|---|
| [onClosed](on-closed.md) | abstract fun [onClosed](on-closed.md)(code: Int, reason: String) |
| [onFailure](on-failure.md) | abstract fun [onFailure](on-failure.md)(error: Throwable) |
| [onMessage](on-message.md) | abstract fun [onMessage](on-message.md)(text: String) |
| [onOpen](on-open.md) | abstract fun [onOpen](on-open.md)() |