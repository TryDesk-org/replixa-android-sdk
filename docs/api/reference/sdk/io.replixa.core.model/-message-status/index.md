//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[MessageStatus](index.md)

# MessageStatus

@Serializable

enum class [MessageStatus](index.md) : Enum&lt;[MessageStatus](index.md)&gt; 

Delivery state. `PENDING` and `FAILED` are also used for local, not yet accepted sends.

## Entries

| | |
|---|---|
| [PENDING](-p-e-n-d-i-n-g/index.md) | @SerialName(value = &quot;pending&quot;)<br>[PENDING](-p-e-n-d-i-n-g/index.md) |
| [SENT](-s-e-n-t/index.md) | @SerialName(value = &quot;sent&quot;)<br>[SENT](-s-e-n-t/index.md) |
| [DELIVERED](-d-e-l-i-v-e-r-e-d/index.md) | @SerialName(value = &quot;delivered&quot;)<br>[DELIVERED](-d-e-l-i-v-e-r-e-d/index.md) |
| [FAILED](-f-a-i-l-e-d/index.md) | @SerialName(value = &quot;failed&quot;)<br>[FAILED](-f-a-i-l-e-d/index.md) |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | val [entries](entries.md): EnumEntries&lt;[MessageStatus](index.md)&gt;<br>Returns an immutable kotlin.enums.EnumEntries list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | fun [valueOf](value-of.md)(value: String): [MessageStatus](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | fun [values](values.md)(): Array&lt;[MessageStatus](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |