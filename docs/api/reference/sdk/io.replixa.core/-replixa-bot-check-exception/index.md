//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaBotCheckException](index.md)

# ReplixaBotCheckException

class [ReplixaBotCheckException](index.md)(val reason: String) : [ReplixaException](../-replixa-exception/index.md)

The bot check for a new visitor did not produce a token. [reason](reason.md): `failed` (refused or timed out twice), `unavailable` (page did not load, no WebView support, 30 s timeout), `config` (bad site key or page URL).

## Constructors

| | |
|---|---|
| [ReplixaBotCheckException](-replixa-bot-check-exception.md) | constructor(reason: String) |

## Properties

| Name | Summary |
|---|---|
| [reason](reason.md) | val [reason](reason.md): String |