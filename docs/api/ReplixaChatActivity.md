# ReplixaChatActivity

```kotlin
package io.replixa.android

public class ReplixaChatActivity : ComponentActivity()
```

The full-screen chat Activity opened by [`Replixa.openChat(context)`](Replixa.md#openchat). It hosts
[`ReplixaChat`](ReplixaChat.md) edge to edge and resizes with the keyboard. It is declared in the SDK's own manifest
(not exported), so you do not add it to yours.

- While the Activity is started, the chat counts as on screen: `ReplixaEvent.ChatOpened` is sent, messages are
  marked as read and the unread count is 0. When it stops, `ChatClosed` is sent.
- The close button, Back and [`Replixa.closeChat()`](Replixa.md#closechat) finish it.

Start it with `Replixa.openChat(context)` rather than with your own `Intent`; it needs
[`Replixa.configure`](Replixa.md#configure) to have been called, and throws `IllegalStateException` when it starts
otherwise.

```kotlin
findViewById<View>(R.id.help).setOnClickListener { Replixa.openChat(this) }
```
