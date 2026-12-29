//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[identify](identify.md)

# identify

suspend fun [identify](identify.md)(user: [ReplixaUser](../-replixa-user/index.md)): [IdentifyResult](../-identify-result/index.md)

Tells Replixa who the visitor is (creates the visitor if needed). Invalid fields are dropped. When the stored visitor is already verified as someone else (`409 WIDGET_REIDENTIFY_REQUIRED`) a new visitor is started and identified once more.

fun [identify](identify.md)(user: [ReplixaUser](../-replixa-user/index.md), callback: (Result&lt;[IdentifyResult](../-identify-result/index.md)&gt;) -&gt; Unit)

Callback form of [identify](identify.md) for Java callers. [callback](identify.md) runs on the client's dispatcher.