# ReplixaSubscription

```kotlin
package io.replixa.core

public fun interface ReplixaSubscription {
    public fun cancel()
}
```

Returned by [`Replixa.addListener`](Replixa.md#addlistener) and `ReplixaClient.addListener`. The listener stays
active until you call `cancel()`; keep the subscription for as long as you want events and cancel it when the owner
goes away (for example in `onDestroy`), so the listener does not keep your Activity alive.

| Function | Description |
| --- | --- |
| `cancel()` | Removes the listener. Calling it again does nothing. Any thread. |

```kotlin
class MainActivity : ComponentActivity() {
    private var replixaEvents: ReplixaSubscription? = null

    override fun onStart() {
        super.onStart()
        replixaEvents = Replixa.addListener { event ->
            if (event is ReplixaEvent.UnreadChanged) runOnUiThread { updateBadge(event.count) }
        }
    }

    override fun onStop() {
        replixaEvents?.cancel()
        super.onStop()
    }
}
```
