//[Replixa Android SDK](../../index.md)/[io.replixa.core.storage](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [InMemoryPersistentStore](-in-memory-persistent-store/index.md) | class [InMemoryPersistentStore](-in-memory-persistent-store/index.md) : [PersistentStore](-persistent-store/index.md)<br>Process-memory [PersistentStore](-persistent-store/index.md). |
| [InMemoryTokenStore](-in-memory-token-store/index.md) | class [InMemoryTokenStore](-in-memory-token-store/index.md) : [TokenStore](-token-store/index.md)<br>Process-memory [TokenStore](-token-store/index.md) (tests, or apps that do not want the visitor to survive a restart). |
| [PersistentStore](-persistent-store/index.md) | interface [PersistentStore](-persistent-store/index.md)<br>Small per-website-ID key/value storage for what must survive process death: the offline text queue (`outbox`) and the last operator message seen (`lastSeen`). Values are opaque strings (JSON). Implementations MUST keep every website ID apart; [deleteAll](-persistent-store/delete-all.md) is called by `reset()`. The Android module encrypts values with the Keystore key. |
| [TokenStore](-token-store/index.md) | interface [TokenStore](-token-store/index.md)<br>Where the visitor token of each website ID is kept between launches. Implementations MUST key every value by website ID: a token (or anything else) of one website is never returned for another. The Android module adds a Keystore-backed implementation; [InMemoryTokenStore](-in-memory-token-store/index.md) keeps tokens for the life of the process only. |