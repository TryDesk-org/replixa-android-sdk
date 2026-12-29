//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[start](start.md)

# start

suspend fun [start](start.md)()

Loads the workspace look ([ReplixaState.config](../-replixa-state/config.md)) and resumes a stored visitor (with its conversation and the socket). Never creates a new visitor: that happens on the first message or on [identify](identify.md). Emits [ReplixaEvent.Ready](../-replixa-event/-ready/index.md) when the config is loaded.