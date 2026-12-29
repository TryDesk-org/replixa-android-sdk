//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[BotCheckResult](index.md)

# BotCheckResult

sealed interface [BotCheckResult](index.md)

One answer of the native page.

#### Inheritors

| |
|---|
| [Token](-token/index.md) |
| [Error](-error/index.md) |

## Types

| Name | Summary |
|---|---|
| [Error](-error/index.md) | class [Error](-error/index.md)(val reason: String) : [BotCheckResult](index.md)<br>[reason](-error/reason.md) is `failed`, `unavailable` or `config`. |
| [Token](-token/index.md) | class [Token](-token/index.md)(val token: String) : [BotCheckResult](index.md) |