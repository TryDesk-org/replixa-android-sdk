//[Replixa Android SDK](../../../../index.md)/[io.replixa.core](../../index.md)/[ReplixaClient](../index.md)/[Companion](index.md)/[create](create.md)

# create

fun [create](create.md)(okHttpClient: OkHttpClient = OkHttpClient(), tokenStore: [TokenStore](../../../io.replixa.core.storage/-token-store/index.md) = InMemoryTokenStore(), store: [PersistentStore](../../../io.replixa.core.storage/-persistent-store/index.md) = InMemoryPersistentStore(), environment: [ReplixaEnvironment](../../-replixa-environment/index.md) = ReplixaEnvironment(), botCheck: [BotCheckRunner](../../-bot-check-runner/index.md)? = null): [ReplixaClient](../index.md)

A client on OkHttp. Pass your app's OkHttpClient to share its connection pool.