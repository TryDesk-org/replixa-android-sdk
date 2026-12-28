//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetIdentity](index.md)

# WidgetIdentity

@Serializable

data class [WidgetIdentity](index.md)(val userId: String? = null, val email: String? = null, val name: String? = null, val phone: String? = null, val avatarUrl: String? = null, val custom: Map&lt;String, JsonPrimitive&gt;? = null, val signatureTs: Long? = null, val emailSignature: String? = null)

`WidgetIdentity` (`POST /v1/widget/identify`). Built from [io.replixa.core.ReplixaUser](../../io.replixa.core/-replixa-user/index.md) and custom data.

## Constructors

| | |
|---|---|
| [WidgetIdentity](-widget-identity.md) | constructor(userId: String? = null, email: String? = null, name: String? = null, phone: String? = null, avatarUrl: String? = null, custom: Map&lt;String, JsonPrimitive&gt;? = null, signatureTs: Long? = null, emailSignature: String? = null) |

## Properties

| Name | Summary |
|---|---|
| [avatarUrl](avatar-url.md) | val [avatarUrl](avatar-url.md): String? |
| [custom](custom.md) | val [custom](custom.md): Map&lt;String, JsonPrimitive&gt;? |
| [email](email.md) | val [email](email.md): String? |
| [emailSignature](email-signature.md) | val [emailSignature](email-signature.md): String? |
| [name](name.md) | val [name](name.md): String? |
| [phone](phone.md) | val [phone](phone.md): String? |
| [signatureTs](signature-ts.md) | val [signatureTs](signature-ts.md): Long? |
| [userId](user-id.md) | val [userId](user-id.md): String? |