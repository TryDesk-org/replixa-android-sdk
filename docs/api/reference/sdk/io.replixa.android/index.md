//[Replixa Android SDK](../../index.md)/[io.replixa.android](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [KeystorePersistentStore](-keystore-persistent-store/index.md) | class [KeystorePersistentStore](-keystore-persistent-store/index.md) : [PersistentStore](../io.replixa.core.storage/-persistent-store/index.md)<br>Offline queue and unread marker in the same encrypted vault (`<name>:<websiteId>`). |
| [KeystoreTokenStore](-keystore-token-store/index.md) | class [KeystoreTokenStore](-keystore-token-store/index.md) : [TokenStore](../io.replixa.core.storage/-token-store/index.md)<br>Visitor tokens in the Android Keystore vault (`vt:<websiteId>`). |
| [Replixa](-replixa/index.md) | object [Replixa](-replixa/index.md)<br>The Replixa SDK for Android. Call [configure](-replixa/configure.md) once, e.g. in `Application.onCreate`: |
| [ReplixaChatActivity](-replixa-chat-activity/index.md) | class [ReplixaChatActivity](-replixa-chat-activity/index.md) : ComponentActivity<br>Hosts [ReplixaChat](-replixa-chat.md) full screen, edge to edge, resizing with the keyboard. Opened by [Replixa.openChat](-replixa/open-chat.md); while it is started the chat counts as visible (unread 0). |
| [WebViewBotCheck](-web-view-bot-check/index.md) | class [WebViewBotCheck](-web-view-bot-check/index.md)(context: Context) : [BotCheckRunner](../io.replixa.core/-bot-check-runner/index.md)<br>Runs the native Turnstile page (`turnstile-native.html`) in an OFF-SCREEN WebView that is never attached to a window, takes its single answer through the androidx.webkit listener `replixa` (allowed origin: the widget CDN only, never `*`) and destroys the view. The core applies the 30 s timeout and the retry. |

## Functions

| Name | Summary |
|---|---|
| [ReplixaChat](-replixa-chat.md) | @Composable<br>fun [ReplixaChat](-replixa-chat.md)(client: [ReplixaClient](../io.replixa.core/-replixa-client/index.md) = Replixa.client, onClose: () -&gt; Unit = {})<br>The Replixa chat as a Composable: welcome, pre-chat, the conversation with attachments, offline and reconnecting states. Themed from the workspace's widget settings; follows the device's dark mode, font size, TalkBack, &quot;remove animations&quot; and right-to-left layout. [onClose](-replixa-chat.md) runs when the visitor taps the close button. |