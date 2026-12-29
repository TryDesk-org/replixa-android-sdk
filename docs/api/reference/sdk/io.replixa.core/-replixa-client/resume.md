//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[resume](resume.md)

# resume

fun [resume](resume.md)()

The app is in the foreground again: reopens the socket (replaying missed events), refetches the config and retries queued sends. Errors arrive as [ReplixaEvent.Error](../-replixa-event/-error/index.md).