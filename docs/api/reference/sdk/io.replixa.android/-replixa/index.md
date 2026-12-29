//[Replixa Android SDK](../../../index.md)/[io.replixa.android](../index.md)/[Replixa](index.md)

# Replixa

object [Replixa](index.md)

The Replixa SDK for Android. Call [configure](configure.md) once, e.g. in `Application.onCreate`:

```kotlin
Replixa.configure(this, websiteId = "wk_…")
Replixa.openChat(context)
Replixa.unreadCount.collect { badge.text = "$it" }
```

Tokens, the offline queue and the unread marker are stored encrypted with the Android Keystore, per website ID. The socket closes while the app is in the background and reopens (with replay) when it comes back.

## Properties

| Name | Summary |
|---|---|
| [client](client.md) | val [client](client.md): [ReplixaClient](../../io.replixa.core/-replixa-client/index.md)<br>The underlying client (for state, paging, attachments). Throws before [configure](configure.md). |
| [events](events.md) | val [events](events.md): SharedFlow&lt;[ReplixaEvent](../../io.replixa.core/-replixa-event/index.md)&gt;<br>Host events: ready, chat opened/closed, message received, unread changed, error. |
| [unreadCount](unread-count.md) | val [unreadCount](unread-count.md): StateFlow&lt;Int&gt;<br>Unread operator messages (also while the app was closed). |
| [VERSION](-v-e-r-s-i-o-n.md) | const val [VERSION](-v-e-r-s-i-o-n.md): String<br>SDK version. |

## Functions

| Name | Summary |
|---|---|
| [addListener](add-listener.md) | @JvmStatic<br>fun [addListener](add-listener.md)(listener: ([ReplixaEvent](../../io.replixa.core/-replixa-event/index.md)) -&gt; Unit): [ReplixaSubscription](../../io.replixa.core/-replixa-subscription/index.md)<br>Callback form of [events](events.md). |
| [closeChat](close-chat.md) | @JvmStatic<br>fun [closeChat](close-chat.md)()<br>Closes the chat screen if it is open. |
| [configure](configure.md) | fun [configure](configure.md)(context: Context, websiteId: String, options: [ReplixaOptions](../../io.replixa.core/-replixa-options/index.md) = ReplixaOptions())<br>Selects the workspace ([websiteId](configure.md) = `wk_…` from Replixa → Settings → Install), loads its look and resumes a returning visitor. Safe to call again (another website ID switches workspace). |
| [identify](identify.md) | suspend fun [identify](identify.md)(user: [ReplixaUser](../../io.replixa.core/-replixa-user/index.md)): [IdentifyResult](../../io.replixa.core/-identify-result/index.md)<br>Tells Replixa who the visitor is (see [ReplixaUser](../../io.replixa.core/-replixa-user/index.md); the signature comes from YOUR server).<br>@JvmStatic<br>fun [identify](identify.md)(user: [ReplixaUser](../../io.replixa.core/-replixa-user/index.md), callback: (Result&lt;[IdentifyResult](../../io.replixa.core/-identify-result/index.md)&gt;) -&gt; Unit)<br>Callback form of [identify](identify.md) for Java. |
| [openChat](open-chat.md) | @JvmStatic<br>fun [openChat](open-chat.md)(context: Context)<br>Opens the chat screen ([ReplixaChatActivity](../-replixa-chat-activity/index.md)). |
| [reset](reset.md) | @JvmStatic<br>fun [reset](reset.md)()<br>Logout: forgets the visitor, its conversation, unsent messages and stored data of this website ID. |
| [setCustomData](set-custom-data.md) | @JvmStatic<br>fun [setCustomData](set-custom-data.md)(data: Map&lt;String, Any&gt;)<br>Custom contact data: String, Number or Boolean values only. |