//[Replixa Android SDK](../../../index.md)/[io.replixa.android](../index.md)/[KeystoreTokenStore](index.md)

# KeystoreTokenStore

class [KeystoreTokenStore](index.md) : [TokenStore](../../io.replixa.core.storage/-token-store/index.md)

Visitor tokens in the Android Keystore vault (`vt:<websiteId>`).

## Constructors

| | |
|---|---|
| [KeystoreTokenStore](-keystore-token-store.md) | constructor(context: Context) |

## Functions

| Name | Summary |
|---|---|
| [get](get.md) | open override fun [get](get.md)(websiteId: String): String? |
| [put](put.md) | open override fun [put](put.md)(websiteId: String, token: String) |
| [remove](remove.md) | open override fun [remove](remove.md)(websiteId: String) |