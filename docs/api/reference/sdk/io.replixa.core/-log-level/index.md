//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[LogLevel](index.md)

# LogLevel

enum class [LogLevel](index.md) : Enum&lt;[LogLevel](index.md)&gt; 

Verbosity of [ReplixaLogger](../-replixa-logger/index.md). Tokens, signatures and message text are never logged.

## Entries

| | |
|---|---|
| [NONE](-n-o-n-e/index.md) | [NONE](-n-o-n-e/index.md) |
| [ERROR](-e-r-r-o-r/index.md) | [ERROR](-e-r-r-o-r/index.md) |
| [INFO](-i-n-f-o/index.md) | [INFO](-i-n-f-o/index.md) |
| [DEBUG](-d-e-b-u-g/index.md) | [DEBUG](-d-e-b-u-g/index.md) |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | val [entries](entries.md): EnumEntries&lt;[LogLevel](index.md)&gt;<br>Returns an immutable kotlin.enums.EnumEntries list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | fun [valueOf](value-of.md)(value: String): [LogLevel](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | fun [values](values.md)(): Array&lt;[LogLevel](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |