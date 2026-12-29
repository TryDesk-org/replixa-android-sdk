//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[BodyFormat](index.md)

# BodyFormat

@Serializable

enum class [BodyFormat](index.md) : Enum&lt;[BodyFormat](index.md)&gt; 

`WidgetMessage.bodyFormat`. Markdown is a restricted subset; never render raw HTML.

## Entries

| | |
|---|---|
| [TEXT](-t-e-x-t/index.md) | @SerialName(value = &quot;text&quot;)<br>[TEXT](-t-e-x-t/index.md) |
| [MARKDOWN](-m-a-r-k-d-o-w-n/index.md) | @SerialName(value = &quot;markdown&quot;)<br>[MARKDOWN](-m-a-r-k-d-o-w-n/index.md) |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | val [entries](entries.md): EnumEntries&lt;[BodyFormat](index.md)&gt;<br>Returns an immutable kotlin.enums.EnumEntries list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | fun [valueOf](value-of.md)(value: String): [BodyFormat](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | fun [values](values.md)(): Array&lt;[BodyFormat](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |