//[Replixa Android SDK](../../../index.md)/[io.replixa.android](../index.md)/[KeystorePersistentStore](index.md)

# KeystorePersistentStore

class [KeystorePersistentStore](index.md) : [PersistentStore](../../io.replixa.core.storage/-persistent-store/index.md)

Offline queue and unread marker in the same encrypted vault (`<name>:<websiteId>`).

## Constructors

| | |
|---|---|
| [KeystorePersistentStore](-keystore-persistent-store.md) | constructor(context: Context) |

## Functions

| Name | Summary |
|---|---|
| [delete](delete.md) | open override fun [delete](delete.md)(websiteId: String, name: String) |
| [deleteAll](delete-all.md) | open override fun [deleteAll](delete-all.md)(websiteId: String) |
| [read](read.md) | open override fun [read](read.md)(websiteId: String, name: String): String? |
| [write](write.md) | open override fun [write](write.md)(websiteId: String, name: String, value: String) |