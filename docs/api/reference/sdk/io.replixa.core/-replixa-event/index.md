//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaEvent](index.md)

# ReplixaEvent

sealed interface [ReplixaEvent](index.md)

Host events (the first five mirror the web widget's `on(event)`).

#### Inheritors

| |
|---|
| [Ready](-ready/index.md) |
| [ChatOpened](-chat-opened/index.md) |
| [ChatClosed](-chat-closed/index.md) |
| [MessageReceived](-message-received/index.md) |
| [UnreadChanged](-unread-changed/index.md) |
| [Error](-error/index.md) |

## Types

| Name | Summary |
|---|---|
| [ChatClosed](-chat-closed/index.md) | data object [ChatClosed](-chat-closed/index.md) : [ReplixaEvent](index.md) |
| [ChatOpened](-chat-opened/index.md) | data object [ChatOpened](-chat-opened/index.md) : [ReplixaEvent](index.md) |
| [Error](-error/index.md) | data class [Error](-error/index.md)(val error: [ReplixaException](../-replixa-exception/index.md)) : [ReplixaEvent](index.md)<br>A background operation failed (a send, the bot check, a resync). |
| [MessageReceived](-message-received/index.md) | data class [MessageReceived](-message-received/index.md)(val preview: String, val message: [ChatMessage](../-chat-message/index.md)) : [ReplixaEvent](index.md)<br>An operator (or the AI agent) wrote. [preview](-message-received/preview.md) is at most 120 characters of the text. |
| [Ready](-ready/index.md) | data object [Ready](-ready/index.md) : [ReplixaEvent](index.md)<br>The workspace config is loaded ([ReplixaClient.start](../-replixa-client/start.md)). |
| [UnreadChanged](-unread-changed/index.md) | data class [UnreadChanged](-unread-changed/index.md)(val count: Int) : [ReplixaEvent](index.md) |