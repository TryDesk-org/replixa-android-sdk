//[Replixa Android SDK](../../../../index.md)/[io.replixa.core.protocol](../../index.md)/[ServerFrame](../index.md)/[Typing](index.md)

# Typing

data class [Typing](index.md)(val id: String, val workspaceId: String, val ts: String, val conversationId: String, val typing: Boolean) : [ServerFrame.Event](../-event/index.md)

An operator is typing (no identity, no preview).

## Constructors

| | |
|---|---|
| [Typing](-typing.md) | constructor(id: String, workspaceId: String, ts: String, conversationId: String, typing: Boolean) |

## Properties

| Name | Summary |
|---|---|
| [conversationId](conversation-id.md) | val [conversationId](conversation-id.md): String |
| [id](id.md) | open override val [id](id.md): String |
| [ts](ts.md) | open override val [ts](ts.md): String |
| [typing](typing.md) | val [typing](typing.md): Boolean |
| [workspaceId](workspace-id.md) | open override val [workspaceId](workspace-id.md): String |