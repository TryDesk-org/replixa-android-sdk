//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[BackoffPolicy](index.md)

# BackoffPolicy

data class [BackoffPolicy](index.md)(val minMs: Long = RealtimeConstants.RECONNECT_MIN_MS, val maxMs: Long = RealtimeConstants.RECONNECT_MAX_MS, val factor: Double = RealtimeConstants.RECONNECT_FACTOR)

Full-jitter reconnect / retry backoff: random in 0, min(maxMs, minMs * factor^attempt).

## Constructors

| | |
|---|---|
| [BackoffPolicy](-backoff-policy.md) | constructor(minMs: Long = RealtimeConstants.RECONNECT_MIN_MS, maxMs: Long = RealtimeConstants.RECONNECT_MAX_MS, factor: Double = RealtimeConstants.RECONNECT_FACTOR) |

## Properties

| Name | Summary |
|---|---|
| [factor](factor.md) | val [factor](factor.md): Double |
| [maxMs](max-ms.md) | val [maxMs](max-ms.md): Long |
| [minMs](min-ms.md) | val [minMs](min-ms.md): Long |