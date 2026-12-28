# Welcome message

When the customer opens the chat, the conversation starts with a welcome message from your team, shown as the first
bubble. The same text is the second line of the welcome screen.

The bubble is drawn on the device. It is not sent as a message, does not create a conversation and does not count
as unread.

## Where the text comes from

1. **Your workspace's welcome message**, set in the widget settings of the Replixa dashboard. It always wins when it
   is set, so you can change it for all apps and the website at once.
2. **`ReplixaOptions.welcomeMessage`**, used only when the workspace has no welcome message of its own (empty or
   still the product default).
3. **"How can we help you?"** when neither is set.

```kotlin
Replixa.configure(
    this,
    websiteId = "YOUR_WIDGET_KEY",
    options = ReplixaOptions(welcomeMessage = "Hi! Ask us anything about your order."),
)
```

The text is plain text and is shown as is: it is not translated. If your app supports several languages, pass the
text in the user's language from your string resources:

```kotlin
Replixa.configure(
    this,
    websiteId = "YOUR_WIDGET_KEY",
    options = ReplixaOptions(welcomeMessage = getString(R.string.support_welcome)),
)
```

## How it looks

- It sits under the first day separator of the conversation (or "Today" in an empty conversation).
- It shows with the first operator's avatar and has no time.
- It appears once the whole history is loaded, so it is always the first bubble.
- TalkBack reads it as one item: "Welcome message from" your workspace, followed by the text.
