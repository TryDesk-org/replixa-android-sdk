//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaTuning](index.md)/[sendRetry](send-retry.md)

# sendRetry

val [sendRetry](send-retry.md): [BackoffPolicy](../-backoff-policy/index.md)

Backoff of queued sends after a network error, 408, 429 or 5xx (same idempotency key on every retry).