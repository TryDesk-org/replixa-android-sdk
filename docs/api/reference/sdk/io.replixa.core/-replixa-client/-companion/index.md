//[Replixa Android SDK](../../../../index.md)/[io.replixa.core](../../index.md)/[ReplixaClient](../index.md)/[Companion](index.md)

# Companion

object [Companion](index.md)

## Properties

| Name | Summary |
|---|---|
| [DEFAULT_API_URL](-d-e-f-a-u-l-t_-a-p-i_-u-r-l.md) | const val [DEFAULT_API_URL](-d-e-f-a-u-l-t_-a-p-i_-u-r-l.md): String<br>Replixa API.  |
| [VERSION](-v-e-r-s-i-o-n.md) | const val [VERSION](-v-e-r-s-i-o-n.md): String<br>SDK version (semver). |

## Functions

| Name | Summary |
|---|---|
| [create](create.md) | fun [create](create.md)(okHttpClient: OkHttpClient = OkHttpClient(), tokenStore: [TokenStore](../../../io.replixa.core.storage/-token-store/index.md) = InMemoryTokenStore(), store: [PersistentStore](../../../io.replixa.core.storage/-persistent-store/index.md) = InMemoryPersistentStore(), environment: [ReplixaEnvironment](../../-replixa-environment/index.md) = ReplixaEnvironment(), botCheck: [BotCheckRunner](../../-bot-check-runner/index.md)? = null): [ReplixaClient](../index.md)<br>A client on OkHttp. Pass your app's OkHttpClient to share its connection pool. |