//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaTuning](index.md)

# ReplixaTuning

data class [ReplixaTuning](index.md)(val reconnect: [BackoffPolicy](../-backoff-policy/index.md) = BackoffPolicy(), val sendRetry: [BackoffPolicy](../-backoff-policy/index.md) = BackoffPolicy(), val botCheckTimeoutMs: Long, val random: Random = kotlin.random.Random.Default)

Timing knobs; the defaults are the contract values. Tests shorten them.

## Constructors

| | |
|---|---|
| [ReplixaTuning](-replixa-tuning.md) | constructor(reconnect: [BackoffPolicy](../-backoff-policy/index.md) = BackoffPolicy(), sendRetry: [BackoffPolicy](../-backoff-policy/index.md) = BackoffPolicy(), botCheckTimeoutMs: Long, random: Random = kotlin.random.Random.Default) |

## Properties

| Name | Summary |
|---|---|
| [botCheckTimeoutMs](bot-check-timeout-ms.md) | val [botCheckTimeoutMs](bot-check-timeout-ms.md): Long<br>A bot check page that has not answered by then counts as `unavailable`. |
| [random](random.md) | val [random](random.md): Random |
| [reconnect](reconnect.md) | val [reconnect](reconnect.md): [BackoffPolicy](../-backoff-policy/index.md) |
| [sendRetry](send-retry.md) | val [sendRetry](send-retry.md): [BackoffPolicy](../-backoff-policy/index.md)<br>Backoff of queued sends after a network error, 408, 429 or 5xx (same idempotency key on every retry). |