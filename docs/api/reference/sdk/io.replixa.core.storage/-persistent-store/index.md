//[Replixa Android SDK](../../../index.md)/[io.replixa.core.storage](../index.md)/[PersistentStore](index.md)

# PersistentStore

interface [PersistentStore](index.md)

Small per-website-ID key/value storage for what must survive process death: the offline text queue (`outbox`) and the last operator message seen (`lastSeen`). Values are opaque strings (JSON). Implementations MUST keep every website ID apart; [deleteAll](delete-all.md) is called by `reset()`. The Android module encrypts values with the Keystore key.

#### Inheritors

| |
|---|
| [KeystorePersistentStore](../../io.replixa.android/-keystore-persistent-store/index.md) |
| [InMemoryPersistentStore](../-in-memory-persistent-store/index.md) |

## Functions

| Name | Summary |
|---|---|
| [delete](delete.md) | abstract fun [delete](delete.md)(websiteId: String, name: String) |
| [deleteAll](delete-all.md) | abstract fun [deleteAll](delete-all.md)(websiteId: String) |
| [read](read.md) | abstract fun [read](read.md)(websiteId: String, name: String): String? |
| [write](write.md) | abstract fun [write](write.md)(websiteId: String, name: String, value: String) |