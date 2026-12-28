//[Replixa Android SDK](../../../index.md)/[io.replixa.core](../index.md)/[ReplixaClient](index.md)

# ReplixaClient

class [ReplixaClient](index.md)(http: [HttpTransport](../../io.replixa.core.transport/-http-transport/index.md), webSockets: [WebSocketFactory](../../io.replixa.core.transport/-web-socket-factory/index.md), tokenStore: [TokenStore](../../io.replixa.core.storage/-token-store/index.md) = InMemoryTokenStore(), store: [PersistentStore](../../io.replixa.core.storage/-persistent-store/index.md) = InMemoryPersistentStore(), environment: [ReplixaEnvironment](../-replixa-environment/index.md) = ReplixaEnvironment(), botCheck: [BotCheckRunner](../-bot-check-runner/index.md)? = null, newVisitorProof: [NewVisitorProofProvider](../-new-visitor-proof-provider/index.md)? = null, tuning: [ReplixaTuning](../-replixa-tuning/index.md) = ReplixaTuning(), dispatcher: CoroutineDispatcher = Dispatchers.Default) : AutoCloseable

The Replixa visitor client: session, identity, messages, attachments, realtime, unread count, events. One instance per app; safe to call from any thread. All data belongs to the website ID passed to [configure](configure.md): another website ID drops everything in memory, and storage is keyed by website ID, so nothing crosses workspaces.

Mirrors the web widget: a visitor is created lazily (first message or [identify](identify.md)), [start](start.md) only resumes a stored visitor, and every send carries a client message id reused on retry (idempotent). Requests identify themselves as a native client (`X-Replixa-Client`, `X-Replixa-App`) and never send an `Origin`.

## Constructors

| | |
|---|---|
| [ReplixaClient](-replixa-client.md) | constructor(http: [HttpTransport](../../io.replixa.core.transport/-http-transport/index.md), webSockets: [WebSocketFactory](../../io.replixa.core.transport/-web-socket-factory/index.md), tokenStore: [TokenStore](../../io.replixa.core.storage/-token-store/index.md) = InMemoryTokenStore(), store: [PersistentStore](../../io.replixa.core.storage/-persistent-store/index.md) = InMemoryPersistentStore(), environment: [ReplixaEnvironment](../-replixa-environment/index.md) = ReplixaEnvironment(), botCheck: [BotCheckRunner](../-bot-check-runner/index.md)? = null, newVisitorProof: [NewVisitorProofProvider](../-new-visitor-proof-provider/index.md)? = null, tuning: [ReplixaTuning](../-replixa-tuning/index.md) = ReplixaTuning(), dispatcher: CoroutineDispatcher = Dispatchers.Default) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [events](events.md) | val [events](events.md): SharedFlow&lt;[ReplixaEvent](../-replixa-event/index.md)&gt;<br>Host events. Hot: subscribe before the action you want to observe. |
| [state](state.md) | val [state](state.md): StateFlow&lt;[ReplixaState](../-replixa-state/index.md)&gt;<br>Everything the UI shows. Empty until [configure](configure.md). |
| [unreadCount](unread-count.md) | val [unreadCount](unread-count.md): StateFlow&lt;Int&gt;<br>Operator messages newer than the last one seen with the chat open (kept across launches). |

## Functions

| Name | Summary |
|---|---|
| [addListener](add-listener.md) | fun [addListener](add-listener.md)(listener: ([ReplixaEvent](../-replixa-event/index.md)) -&gt; Unit): [ReplixaSubscription](../-replixa-subscription/index.md)<br>Callback form of [events](events.md) (Java and non-coroutine callers). Called on the client's dispatcher. |
| [close](close.md) | open override fun [close](close.md)()<br>Stops everything. The instance cannot be used afterwards. Stored data stays. |
| [closeChat](close-chat.md) | fun [closeChat](close-chat.md)()<br>The chat left the screen: new operator messages count as unread again. |
| [configure](configure.md) | fun [configure](configure.md)(websiteId: String, options: [ReplixaOptions](../-replixa-options/index.md) = ReplixaOptions())<br>Selects the workspace. [websiteId](configure.md) is the public widget key (`wk_` + 8 to 32 hex) from Install. The API URL is https only (plain http for loopback hosts in tests). Calling it again with the same values does nothing; with another website ID everything in memory is dropped and the stored queue of that ID is loaded. |
| [downloadAttachment](download-attachment.md) | suspend fun [downloadAttachment](download-attachment.md)(attachment: [Attachment](../../io.replixa.core.model/-attachment/index.md)): ByteArray<br>Bytes of an attachment (needs the visitor token; `Attachment.url` is never a public URL). |
| [identify](identify.md) | suspend fun [identify](identify.md)(user: [ReplixaUser](../-replixa-user/index.md)): [IdentifyResult](../-identify-result/index.md)<br>Tells Replixa who the visitor is (creates the visitor if needed). Invalid fields are dropped. When the stored visitor is already verified as someone else (`409 WIDGET_REIDENTIFY_REQUIRED`) a new visitor is started and identified once more.<br>fun [identify](identify.md)(user: [ReplixaUser](../-replixa-user/index.md), callback: (Result&lt;[IdentifyResult](../-identify-result/index.md)&gt;) -&gt; Unit)<br>Callback form of [identify](identify.md) for Java callers. [callback](identify.md) runs on the client's dispatcher. |
| [loadOlderMessages](load-older-messages.md) | suspend fun [loadOlderMessages](load-older-messages.md)(): Boolean<br>Loads the next page of older messages. Returns false when there is nothing older. |
| [markRead](mark-read.md) | fun [markRead](mark-read.md)()<br>Marks every operator message as seen without opening the chat. |
| [notifyNetworkAvailable](notify-network-available.md) | fun [notifyNetworkAvailable](notify-network-available.md)()<br>Call when the device regains connectivity: queued sends and the socket are retried at once. |
| [openChat](open-chat.md) | fun [openChat](open-chat.md)()<br>The chat is on screen: operator messages count as seen and the unread count goes to 0. |
| [pause](pause.md) | fun [pause](pause.md)()<br>The app went to the background: closes the socket (the session and the queue stay). |
| [rate](rate.md) | suspend fun [rate](rate.md)(score: Int, comment: String? = null)<br>Rates the current conversation (only once it is resolved; a second call within 24 h replaces it). |
| [reconnectNow](reconnect-now.md) | fun [reconnectNow](reconnect-now.md)()<br>&quot;Retry now&quot;: skips the reconnect wait of the socket and of queued sends. |
| [refresh](refresh.md) | suspend fun [refresh](refresh.md)()<br>Refetches the conversation and the newest messages (also done after a realtime gap). |
| [remove](remove.md) | fun [remove](remove.md)(clientMessageId: String): Boolean<br>Removes a local message that is not sent (failed or still queued). A file whose upload is running is cancelled; once its upload finished the send cannot be taken back. Returns false when there is none. |
| [reset](reset.md) | fun [reset](reset.md)()<br>Forgets the visitor of the current website ID (call on logout): deletes the stored token, the stored queue and unread marker, closes the socket and drops the conversation, the identity, custom data and unsent messages. The next message starts a new, anonymous visitor. |
| [resume](resume.md) | fun [resume](resume.md)()<br>The app is in the foreground again: reopens the socket (replaying missed events), refetches the config and retries queued sends. Errors arrive as [ReplixaEvent.Error](../-replixa-event/-error/index.md). |
| [retry](retry.md) | fun [retry](retry.md)(clientMessageId: String): Boolean<br>Sends a `FAILED` message again (same client message id). Returns false when there is no such failed message. |
| [sendAttachment](send-attachment.md) | suspend fun [sendAttachment](send-attachment.md)(attachment: [OutgoingAttachment](../-outgoing-attachment/index.md), caption: String? = null): String<br>Queues a file (PNG, JPEG, GIF, WebP or PDF, at most `maxAttachmentMb`), with an optional [caption](send-attachment.md). The upload reports progress in [ChatMessage.localAttachments](../-chat-message/local-attachments.md); the file is kept in memory only (after a restart it is gone). |
| [sendMessage](send-message.md) | fun [sendMessage](send-message.md)(text: String, prechat: [Prechat](../../io.replixa.core.model/-prechat/index.md)? = null): String<br>Queues a text message and returns its client message id. It shows at once as `PENDING`, is stored on disk (survives process death), sent in order when a session and the network are there, retried with backoff after network errors, 408, 429 and 5xx (same id, so never twice), and marked `FAILED` on a permanent error ([retry](retry.md)). |
| [setCustomData](set-custom-data.md) | fun [setCustomData](set-custom-data.md)(data: Map&lt;String, Any&gt;)<br>Custom contact data (String up to 500 chars, Number, Boolean; keys 1 to 64 chars; other values are dropped). Sent with the identity; merged with earlier calls. Errors arrive as [ReplixaEvent.Error](../-replixa-event/-error/index.md). |
| [setTyping](set-typing.md) | fun [setTyping](set-typing.md)(typing: Boolean, preview: String? = null)<br>Visitor typing signal. `true` is sent at most every 3 s; [preview](set-typing.md) (max 200 chars) is the live text operators see, pass null to send none. |
| [start](start.md) | suspend fun [start](start.md)()<br>Loads the workspace look ([ReplixaState.config](../-replixa-state/config.md)) and resumes a stored visitor (with its conversation and the socket). Never creates a new visitor: that happens on the first message or on [identify](identify.md). Emits [ReplixaEvent.Ready](../-replixa-event/-ready/index.md) when the config is loaded. |