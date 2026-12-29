//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)/[configure](configure.md)

# configure

fun [configure](configure.md)(websiteId: String, options: [ReplixaOptions](../-replixa-options/index.md) = ReplixaOptions())

Selects the workspace. [websiteId](configure.md) is the public widget key (`wk_` + 8 to 32 hex) from Install. The API URL is https only (plain http for loopback hosts in tests). Calling it again with the same values does nothing; with another website ID everything in memory is dropped and the stored queue of that ID is loaded.