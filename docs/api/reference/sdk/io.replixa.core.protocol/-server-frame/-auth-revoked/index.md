//[Replixa Android SDK](../../../../index.md)/[io.replixa.core.protocol](../../index.md)/[ServerFrame](../index.md)/[AuthRevoked](index.md)

# AuthRevoked

data class [AuthRevoked](index.md)(val id: String, val workspaceId: String, val ts: String, val reason: [VisitorRevokedReason](../../-visitor-revoked-reason/index.md)) : [ServerFrame.Event](../-event/index.md)

## Constructors

| | |
|---|---|
| [AuthRevoked](-auth-revoked.md) | constructor(id: String, workspaceId: String, ts: String, reason: [VisitorRevokedReason](../../-visitor-revoked-reason/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [id](id.md) | open override val [id](id.md): String |
| [reason](reason.md) | val [reason](reason.md): [VisitorRevokedReason](../../-visitor-revoked-reason/index.md) |
| [ts](ts.md) | open override val [ts](ts.md): String |
| [workspaceId](workspace-id.md) | open override val [workspaceId](workspace-id.md): String |