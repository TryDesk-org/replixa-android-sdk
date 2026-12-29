//[Replixa Android SDK](../../../../index.md)/[io.replixa.core.protocol](../../index.md)/[ServerFrame](../index.md)/[Presence](index.md)

# Presence

data class [Presence](index.md)(val id: String, val workspaceId: String, val ts: String, val online: Boolean) : [ServerFrame.Event](../-event/index.md)

## Constructors

| | |
|---|---|
| [Presence](-presence.md) | constructor(id: String, workspaceId: String, ts: String, online: Boolean) |

## Properties

| Name | Summary |
|---|---|
| [id](id.md) | open override val [id](id.md): String |
| [online](online.md) | val [online](online.md): Boolean |
| [ts](ts.md) | open override val [ts](ts.md): String |
| [workspaceId](workspace-id.md) | open override val [workspaceId](workspace-id.md): String |