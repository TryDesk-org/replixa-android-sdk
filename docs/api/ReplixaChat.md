# ReplixaChat

```kotlin
package io.replixa.android

@Composable
public fun ReplixaChat(client: ReplixaClient = Replixa.client, onClose: () -> Unit = {})
```

The Replixa chat as a composable: welcome screen, pre-chat form, the conversation with attachments, and the offline,
reconnecting and error states. Use it when you want to show the chat inside your own Compose navigation instead of
[`Replixa.openChat`](Replixa.md#openchat), which opens [`ReplixaChatActivity`](ReplixaChatActivity.md).

| Parameter | Default | Description |
| --- | --- | --- |
| `client` | `Replixa.client` | The client whose chat is shown. Pass your own [`ReplixaClient`](ReplixaClient.md) only if you do not use the `Replixa` singleton. |
| `onClose` | does nothing | Called when the customer taps the close button. Hide the composable here. |

## Behaviour

- Give it the whole screen. It draws edge to edge (behind the status and navigation bars) and handles the keyboard
  itself; for the keyboard to resize it, your Activity needs `android:windowSoftInputMode="adjustResize"` and
  `enableEdgeToEdge()`.
- Themed from your workspace's widget settings and [`ColorScheme`](ColorScheme.md); follows the device's dark theme,
  font size, TalkBack, "Remove animations" and right-to-left layout.
- While it is in the composition, the chat counts as on screen: `ReplixaEvent.ChatOpened` is sent, messages are
  marked as read and `unreadCount` is 0. When it leaves the composition, `ChatClosed` is sent and new messages count
  as unread again.
- It does not handle Back for you. Add a `BackHandler` that hides it.

## Threading and errors

Main thread (composition). Reading the default `client` throws `IllegalStateException` when
[`Replixa.configure`](Replixa.md#configure) was not called. Loading and sending errors are shown in the chat itself
and reported as [`ReplixaEvent.Error`](ReplixaEvent.md).

## Example

```kotlin
@Composable
fun SupportEntry() {
    var showChat by rememberSaveable { mutableStateOf(false) }
    if (showChat) {
        BackHandler { showChat = false }
        ReplixaChat(onClose = { showChat = false })
    } else {
        val unread by Replixa.unreadCount.collectAsState()
        Button(onClick = { showChat = true }) { Text(if (unread > 0) "Help ($unread)" else "Help") }
    }
}
```
