//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaUser](index.md)

# ReplixaUser

data class [ReplixaUser](index.md)(val userId: String? = null, val email: String? = null, val name: String? = null, val phone: String? = null, val avatarUrl: String? = null, val signature: String? = null, val signatureTs: Long? = null)

Who the visitor is, as the host app knows it (`WidgetIdentity`).

Without [signature](signature.md) the data is stored as UNVERIFIED and never merges into a verified contact. The signature is `HMAC-SHA256(secret, "v1\n" + userId + "\n" + email + "\n" + signatureTs)` (hex; trimmed, lower-cased email), computed on the tenant's SERVER: the identity secret must never ship inside an app. Sent as `emailSignature`.

## Constructors

| | |
|---|---|
| [ReplixaUser](-replixa-user.md) | constructor(userId: String? = null, email: String? = null, name: String? = null, phone: String? = null, avatarUrl: String? = null, signature: String? = null, signatureTs: Long? = null) |

## Properties

| Name | Summary |
|---|---|
| [avatarUrl](avatar-url.md) | val [avatarUrl](avatar-url.md): String? |
| [email](email.md) | val [email](email.md): String? |
| [name](name.md) | val [name](name.md): String? |
| [phone](phone.md) | val [phone](phone.md): String? |
| [signature](signature.md) | val [signature](signature.md): String? |
| [signatureTs](signature-ts.md) | val [signatureTs](signature-ts.md): Long?<br>Unix seconds the signature was made at. |
| [userId](user-id.md) | val [userId](user-id.md): String? |