# ReplixaUser

```kotlin
package io.replixa.core

public data class ReplixaUser(
    public val userId: String? = null,
    public val email: String? = null,
    public val name: String? = null,
    public val phone: String? = null,
    public val avatarUrl: String? = null,
    public val signature: String? = null,
    public val signatureTs: Long? = null,
)
```

The signed-in user of your app, passed to [`Replixa.identify`](Replixa.md#identify). Every field is optional.

## Properties

| Property | Rules | Description |
| --- | --- | --- |
| `userId` | 1 to 200 characters, one line | Your own ID for the user. Part of the signed payload. |
| `email` | a valid email, up to 254 characters; trimmed and lower-cased | The user's email. Required for a verified identity. |
| `name` | up to 120 characters, trimmed | Shown to your team and in the chat's greeting. |
| `phone` | up to 40 characters, trimmed | Shown to your team. |
| `avatarUrl` | `https://` or `http://` URL (the chat shows `https` photos only) | The user's photo. |
| `signature` | 64 lower-case hex characters | `HMAC-SHA256(identitySecret, "v1\n" + userId + "\n" + email + "\n" + signatureTs)`, computed on **your server**. Sent as `emailSignature`. |
| `signatureTs` | Unix seconds, > 0 | When your server made the signature. |

Fields that break a rule are dropped, never thrown. A signature without a valid email, and a timestamp without a
signature, are dropped too. Without a valid signature the details are stored as **unverified** and never merged
into a verified contact.

**Never put the identity secret in your app.** See [Identifying users](../guides/identifying-users.md).

## Example

```kotlin
val result = Replixa.identify(
    ReplixaUser(
        userId = profile.id,
        email = profile.email,
        name = profile.displayName,
        signature = profile.replixaSignature,
        signatureTs = profile.replixaSignedAt,
    ),
)
```
