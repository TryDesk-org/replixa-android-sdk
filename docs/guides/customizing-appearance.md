# Customizing appearance

The chat takes its look from your workspace's **widget settings** in the Replixa dashboard, so your app and your
website widget match without code. Changes in the dashboard reach apps on their next launch or when they come back
to the foreground; you do not need to ship a new build.

## From the dashboard

| Setting | Effect in the app |
| --- | --- |
| Accent colour | Buttons, the send button, your customer's bubbles and highlights. The text colour on the accent is chosen automatically for a contrast of at least 4.5:1. |
| Header style | Coloured, minimal or glass header on the welcome screen. |
| Conversation header (mobile) | Shows the agent who replies (default) or always your workspace's name and logo. |
| Logo and team | Workspace logo on the welcome screen; operator photos or initials. |
| Greeting and welcome message | The welcome screen's texts and the first bubble of the conversation. See [Welcome message](welcome-message.md). |
| Reply time and online status | The "We typically reply in..." line and the online dot. |
| Require email | Shows the pre-chat form (name, email, question) before the first message. |
| Allow files | Shows or hides the attach button. See [Attachments](attachments.md). |
| Colour mode (mobile) | Follow the device (default), light, dark, or the same as the website widget. |
| Language | Arabic lays the chat out right to left. |

## Light and dark mode from code

`ReplixaOptions.colorScheme` decides the colours of the chat:

```kotlin
Replixa.configure(this, "YOUR_WIDGET_KEY", ReplixaOptions(colorScheme = ColorScheme.SYSTEM))
```

| Value | Result |
| --- | --- |
| `ColorScheme.WORKSPACE` (default) | Uses the mobile colour mode in your widget settings. |
| `ColorScheme.SYSTEM` | Follows the device's dark theme, like most Android apps. |
| `ColorScheme.LIGHT` / `ColorScheme.DARK` | Always light / always dark, for apps with a fixed appearance. |

If your app lets users pick a theme, map it to `LIGHT`, `DARK` or `SYSTEM` and call `configure` again with the same
widget key; the session is kept and the new option is used the next time the chat is shown.

## Presentation

- `Replixa.openChat(context)` opens the chat as a full-screen Activity with its own header and close button. Back
  and the close button finish it.
- `ReplixaChat(onClose = ...)` shows the same chat inside your own Compose UI. Give it the whole screen; pass
  `onClose` to control what the close button does and add a `BackHandler`.
- Both draw edge to edge (behind the status and navigation bars) and keep the message field above the keyboard.

## Accessibility

Built in, nothing to configure:

- **Font size**: all text is in `sp` and scales with the system font size.
- **TalkBack**: every control and message has a label; each message is read as one item (sender, text, files,
  delivery state in words); failed messages offer Retry and Remove as TalkBack actions; connection changes are
  announced.
- **Touch targets**: at least 48 by 48 dp.
- **Remove animations**: when animations are off in the system settings, every animation of the chat stops.
- **Right-to-left**: the layout uses start and end edges and mirrors directional icons.

## Fonts

The chat uses the Inter typeface, bundled in the SDK for its own screens only. It does not change your app's fonts.
Characters that Inter does not cover (for example Arabic) use the system font.

## Not customizable in 1.0

Individual colours, corner radii and fonts beyond the accent colour and colour mode cannot be changed from code.
