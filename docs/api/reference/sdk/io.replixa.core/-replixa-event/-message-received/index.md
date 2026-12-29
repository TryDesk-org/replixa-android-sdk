//[Replixa Android SDK](../../../../index.md)/[io.replixa.core](../../index.md)/[ReplixaEvent](../index.md)/[MessageReceived](index.md)

# MessageReceived

data class [MessageReceived](index.md)(val preview: String, val message: [ChatMessage](../../-chat-message/index.md)) : [ReplixaEvent](../index.md)

An operator (or the AI agent) wrote. [preview](preview.md) is at most 120 characters of the text.

## Constructors

| | |
|---|---|
| [MessageReceived](-message-received.md) | constructor(preview: String, message: [ChatMessage](../../-chat-message/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [message](message.md) | val [message](message.md): [ChatMessage](../../-chat-message/index.md) |
| [preview](preview.md) | val [preview](preview.md): String |