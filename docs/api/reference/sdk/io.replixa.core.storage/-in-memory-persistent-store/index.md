//[Replixa Android SDK](../../../index.md)/[io.replixa.core.storage](../index.md)/[InMemoryPersistentStore](index.md)

# InMemoryPersistentStore

class [InMemoryPersistentStore](index.md) : [PersistentStore](../-persistent-store/index.md)

Process-memory [PersistentStore](../-persistent-store/index.md).

## Constructors

| | |
|---|---|
| [InMemoryPersistentStore](-in-memory-persistent-store.md) | constructor() |

## Functions

| Name | Summary |
|---|---|
| [delete](delete.md) | open override fun [delete](delete.md)(websiteId: String, name: String) |
| [deleteAll](delete-all.md) | open override fun [deleteAll](delete-all.md)(websiteId: String) |
| [read](read.md) | open override fun [read](read.md)(websiteId: String, name: String): String? |
| [write](write.md) | open override fun [write](write.md)(websiteId: String, name: String, value: String) |