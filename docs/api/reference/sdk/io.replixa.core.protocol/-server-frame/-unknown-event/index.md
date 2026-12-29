//[Replixa Android SDK](../../../../index.md)/[io.replixa.core.protocol](../../index.md)/[ServerFrame](../index.md)/[UnknownEvent](index.md)

# UnknownEvent

data class [UnknownEvent](index.md)(val id: String, val workspaceId: String, val ts: String, val type: String) : [ServerFrame.Event](../-event/index.md)

An event type (or payload) this SDK version cannot read; ignored but still advances the replay cursor.

## Constructors

| | |
|---|---|
| [UnknownEvent](-unknown-event.md) | constructor(id: String, workspaceId: String, ts: String, type: String) |

## Properties

| Name | Summary |
|---|---|
| [id](id.md) | open override val [id](id.md): String |
| [ts](ts.md) | open override val [ts](ts.md): String |
| [type](type.md) | val [type](type.md): String |
| [workspaceId](workspace-id.md) | open override val [workspaceId](workspace-id.md): String |