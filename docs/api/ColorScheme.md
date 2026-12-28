# ColorScheme

```kotlin
package io.replixa.core

public enum class ColorScheme { WORKSPACE, SYSTEM, LIGHT, DARK }
```

How the chat screens pick light or dark. Set it with [`ReplixaOptions.colorScheme`](ReplixaOptions.md).

| Value | Behaviour |
| --- | --- |
| `WORKSPACE` (default) | Follows the mobile colour mode in your workspace's widget settings: follow the device (the default when it is not set), light, dark, or the same mode as the website widget. |
| `SYSTEM` | Follows the device's dark theme setting. |
| `LIGHT` | Always light. |
| `DARK` | Always dark. |

The chat follows a change of the device's dark theme while it is on screen when the result depends on the device.

```kotlin
Replixa.configure(this, "YOUR_WIDGET_KEY", ReplixaOptions(colorScheme = ColorScheme.SYSTEM))
```
