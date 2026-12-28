# IdentifyResult

```kotlin
package io.replixa.core

public data class IdentifyResult(
    public val verified: Boolean,
)
```

Result of [`Replixa.identify`](Replixa.md#identify).

| Property | Description |
| --- | --- |
| `verified` | `true` only when your server's signature matched and the contact is verified. `false` when no signature was sent, it did not match, or it was too old. |

When `verified` is `false` the details are still saved, as unverified. See
[Troubleshooting](../guides/troubleshooting.md#identify-returns-verified--false).

```kotlin
if (!Replixa.identify(user).verified) Log.w("MyApp", "Replixa: identity not verified, check the signature")
```
