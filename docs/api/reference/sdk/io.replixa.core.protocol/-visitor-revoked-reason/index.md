//[Replixa Android SDK](../../../index.md)/[io.replixa.core.protocol](../index.md)/[VisitorRevokedReason](index.md)

# VisitorRevokedReason

@Serializable

enum class [VisitorRevokedReason](index.md) : Enum&lt;[VisitorRevokedReason](index.md)&gt; 

Reason of an `auth.revoked` event (always followed by close 4410).

## Entries

| | |
|---|---|
| [VISITOR_TOKEN_REVOKED](-v-i-s-i-t-o-r_-t-o-k-e-n_-r-e-v-o-k-e-d/index.md) | @SerialName(value = &quot;visitor_token_revoked&quot;)<br>[VISITOR_TOKEN_REVOKED](-v-i-s-i-t-o-r_-t-o-k-e-n_-r-e-v-o-k-e-d/index.md) |
| [WIDGET_DISABLED](-w-i-d-g-e-t_-d-i-s-a-b-l-e-d/index.md) | @SerialName(value = &quot;widget_disabled&quot;)<br>[WIDGET_DISABLED](-w-i-d-g-e-t_-d-i-s-a-b-l-e-d/index.md) |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | val [entries](entries.md): EnumEntries&lt;[VisitorRevokedReason](index.md)&gt;<br>Returns an immutable kotlin.enums.EnumEntries list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | fun [valueOf](value-of.md)(value: String): [VisitorRevokedReason](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | fun [values](values.md)(): Array&lt;[VisitorRevokedReason](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |