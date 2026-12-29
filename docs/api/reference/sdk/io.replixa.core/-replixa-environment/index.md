//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaEnvironment](index.md)

# ReplixaEnvironment

data class [ReplixaEnvironment](index.md)(val appId: String? = null, val platform: String = &quot;JVM &quot;, val isSystemDark: () -&gt; Boolean = { false }, val logger: [ReplixaLogger](../-replixa-logger/index.md) = ReplixaLogger { _, _ -&gt; }, val clock: () -&gt; Long = { System.currentTimeMillis() })

What the host platform tells the core. The Android module fills it from the `Context`; on a plain JVM it is mostly empty. [appId](app-id.md) is sent as `X-Replixa-App` (the workspace's mobile app allow-list).

## Constructors

| | |
|---|---|
| [ReplixaEnvironment](-replixa-environment.md) | constructor(appId: String? = null, platform: String = &quot;JVM &quot;, isSystemDark: () -&gt; Boolean = { false }, logger: [ReplixaLogger](../-replixa-logger/index.md) = ReplixaLogger { _, _ -&gt; }, clock: () -&gt; Long = { System.currentTimeMillis() }) |

## Properties

| Name | Summary |
|---|---|
| [appId](app-id.md) | val [appId](app-id.md): String?<br>Android application id (`Context.packageName`). |
| [clock](clock.md) | val [clock](clock.md): () -&gt; Long<br>Wall clock in epoch ms (tests replace it). |
| [isSystemDark](is-system-dark.md) | val [isSystemDark](is-system-dark.md): () -&gt; Boolean<br>Whether the device is in dark mode right now (for [ColorScheme.SYSTEM](../-color-scheme/-s-y-s-t-e-m/index.md) and `colorMode: auto`). |
| [logger](logger.md) | val [logger](logger.md): [ReplixaLogger](../-replixa-logger/index.md) |
| [platform](platform.md) | val [platform](platform.md): String<br>Inside the User-Agent parentheses, e.g. `Android 17; API 37`. |