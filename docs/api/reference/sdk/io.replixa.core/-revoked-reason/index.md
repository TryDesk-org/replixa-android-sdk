//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[RevokedReason](index.md)

# RevokedReason

enum class [RevokedReason](index.md) : Enum&lt;[RevokedReason](index.md)&gt; 

Why the visitor lost access.

## Entries

| | |
|---|---|
| [SESSION](-s-e-s-s-i-o-n/index.md) | [SESSION](-s-e-s-s-i-o-n/index.md)<br>The visitor token is gone (expired, rotated, revoked): the next message starts a new visitor. |
| [DISABLED](-d-i-s-a-b-l-e-d/index.md) | [DISABLED](-d-i-s-a-b-l-e-d/index.md)<br>The widget was switched off for this workspace, or this app is no longer allowed. |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | val [entries](entries.md): EnumEntries&lt;[RevokedReason](index.md)&gt;<br>Returns an immutable kotlin.enums.EnumEntries list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | fun [valueOf](value-of.md)(value: String): [RevokedReason](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | fun [values](values.md)(): Array&lt;[RevokedReason](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |