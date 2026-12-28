//[Replixa Android SDK](../../../index.md)/[io.replixa.android](../index.md)/[Replixa](index.md)/[configure](configure.md)

# configure

fun [configure](configure.md)(context: Context, websiteId: String, options: [ReplixaOptions](../../io.replixa.core/-replixa-options/index.md) = ReplixaOptions())

Selects the workspace ([websiteId](configure.md) = `wk_…` from Replixa → Settings → Install), loads its look and resumes a returning visitor. Safe to call again (another website ID switches workspace).