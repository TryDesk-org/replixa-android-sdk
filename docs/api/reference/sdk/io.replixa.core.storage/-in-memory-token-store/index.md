//[Replixa Android SDK](../../../index.md)/[io.replixa.core.storage](../index.md)/[InMemoryTokenStore](index.md)

# InMemoryTokenStore

class [InMemoryTokenStore](index.md) : [TokenStore](../-token-store/index.md)

Process-memory [TokenStore](../-token-store/index.md) (tests, or apps that do not want the visitor to survive a restart).

## Constructors

| | |
|---|---|
| [InMemoryTokenStore](-in-memory-token-store.md) | constructor() |

## Functions

| Name | Summary |
|---|---|
| [get](get.md) | open override fun [get](get.md)(websiteId: String): String? |
| [put](put.md) | open override fun [put](put.md)(websiteId: String, token: String) |
| [remove](remove.md) | open override fun [remove](remove.md)(websiteId: String) |