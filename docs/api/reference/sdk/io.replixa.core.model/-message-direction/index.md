//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[MessageDirection](index.md)

# MessageDirection

@Serializable

enum class [MessageDirection](index.md) : Enum&lt;[MessageDirection](index.md)&gt; 

`WidgetMessage.direction`: `in` = from the visitor, `out` = from an operator or the AI agent.

## Entries

| | |
|---|---|
| [IN](-i-n/index.md) | @SerialName(value = &quot;in&quot;)<br>[IN](-i-n/index.md) |
| [OUT](-o-u-t/index.md) | @SerialName(value = &quot;out&quot;)<br>[OUT](-o-u-t/index.md) |
| [SYSTEM](-s-y-s-t-e-m/index.md) | @SerialName(value = &quot;system&quot;)<br>[SYSTEM](-s-y-s-t-e-m/index.md) |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | val [entries](entries.md): EnumEntries&lt;[MessageDirection](index.md)&gt;<br>Returns an immutable kotlin.enums.EnumEntries list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | fun [valueOf](value-of.md)(value: String): [MessageDirection](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | fun [values](values.md)(): Array&lt;[MessageDirection](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |