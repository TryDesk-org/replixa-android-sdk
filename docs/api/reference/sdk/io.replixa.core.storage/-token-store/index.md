//[Replixa Android SDK](../../../index.md)/[io.replixa.core.storage](../index.md)/[TokenStore](index.md)

# TokenStore

interface [TokenStore](index.md)

Where the visitor token of each website ID is kept between launches. Implementations MUST key every value by website ID: a token (or anything else) of one website is never returned for another. The Android module adds a Keystore-backed implementation; [InMemoryTokenStore](../-in-memory-token-store/index.md) keeps tokens for the life of the process only.

#### Inheritors

| |
|---|
| [KeystoreTokenStore](../../io.replixa.android/-keystore-token-store/index.md) |
| [InMemoryTokenStore](../-in-memory-token-store/index.md) |

## Functions

| Name | Summary |
|---|---|
| [get](get.md) | abstract fun [get](get.md)(websiteId: String): String? |
| [put](put.md) | abstract fun [put](put.md)(websiteId: String, token: String) |
| [remove](remove.md) | abstract fun [remove](remove.md)(websiteId: String) |