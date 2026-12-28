//[Replixa Android SDK](../../index.md)/[io.replixa.android](index.md)/[ReplixaChat](-replixa-chat.md)

# ReplixaChat


@Composable

fun [ReplixaChat](-replixa-chat.md)(client: [ReplixaClient](../io.replixa.core/-replixa-client/index.md) = Replixa.client, onClose: () -&gt; Unit = {})

The Replixa chat as a Composable: welcome, pre-chat, the conversation with attachments, offline and reconnecting states. Themed from the workspace's widget settings; follows the device's dark mode, font size, TalkBack, &quot;remove animations&quot; and right-to-left layout. [onClose](-replixa-chat.md) runs when the visitor taps the close button.

Put it full screen; it draws behind the status and navigation bars (edge to edge) and handles the keyboard itself. [ReplixaChatActivity](-replixa-chat-activity/index.md) hosts it for [Replixa.openChat](-replixa/open-chat.md).