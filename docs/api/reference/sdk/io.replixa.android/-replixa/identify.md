//[Replixa Android SDK](../../../index.md)/[io.replixa.android](../index.md)/[Replixa](index.md)/[identify](identify.md)

# identify

suspend fun [identify](identify.md)(user: [ReplixaUser](../../io.replixa.core/-replixa-user/index.md)): [IdentifyResult](../../io.replixa.core/-identify-result/index.md)

Tells Replixa who the visitor is (see [ReplixaUser](../../io.replixa.core/-replixa-user/index.md); the signature comes from YOUR server).


@JvmStatic

fun [identify](identify.md)(user: [ReplixaUser](../../io.replixa.core/-replixa-user/index.md), callback: (Result&lt;[IdentifyResult](../../io.replixa.core/-identify-result/index.md)&gt;) -&gt; Unit)

Callback form of [identify](identify.md) for Java.