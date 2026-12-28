//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetConfig](index.md)

# WidgetConfig

@Serializable

data class [WidgetConfig](index.md)(val accent: String, val headerStyle: [HeaderStyle](../-header-style/index.md), val colorMode: [ColorMode](../-color-mode/index.md), val headerText: String, val welcomeMessage: String, val language: [WidgetLanguage](../-widget-language/index.md), val background: [WidgetBackground](../-widget-background/index.md), val iconUrl: String? = null, val showOperatorFaces: Boolean, val showReplyTime: Boolean, val showOnlineStatus: Boolean, val showAvailabilityTooltip: Boolean, val placeLeft: Boolean, val showHome: Boolean, val defaultSection: [WidgetSection](../-widget-section/index.md), val requireEmail: Boolean, val allowFiles: Boolean, val hideWhenOffline: Boolean, val workspaceName: String, val contactInfo: [WidgetContactInfo](../-widget-contact-info/index.md), val online: Boolean, val onlineStatusHidden: Boolean = false, val operators: List&lt;[WidgetOperator](../-widget-operator/index.md)&gt; = emptyList(), val typicalReplyMinutes: Int? = null, val features: List&lt;String&gt; = emptyList(), val maxAttachmentMb: Int, val chatEnabled: Boolean = true, val botCheck: [WidgetBotCheck](../-widget-bot-check/index.md)? = null, val mobile: [WidgetMobileAppearance](../-widget-mobile-appearance/index.md)? = null)

`GET /v1/widget/config?key=wk_...` (public, cacheable 60 s): look and behaviour of the chat for one workspace. Contains nothing private.

## Constructors

| | |
|---|---|
| [WidgetConfig](-widget-config.md) | constructor(accent: String, headerStyle: [HeaderStyle](../-header-style/index.md), colorMode: [ColorMode](../-color-mode/index.md), headerText: String, welcomeMessage: String, language: [WidgetLanguage](../-widget-language/index.md), background: [WidgetBackground](../-widget-background/index.md), iconUrl: String? = null, showOperatorFaces: Boolean, showReplyTime: Boolean, showOnlineStatus: Boolean, showAvailabilityTooltip: Boolean, placeLeft: Boolean, showHome: Boolean, defaultSection: [WidgetSection](../-widget-section/index.md), requireEmail: Boolean, allowFiles: Boolean, hideWhenOffline: Boolean, workspaceName: String, contactInfo: [WidgetContactInfo](../-widget-contact-info/index.md), online: Boolean, onlineStatusHidden: Boolean = false, operators: List&lt;[WidgetOperator](../-widget-operator/index.md)&gt; = emptyList(), typicalReplyMinutes: Int? = null, features: List&lt;String&gt; = emptyList(), maxAttachmentMb: Int, chatEnabled: Boolean = true, botCheck: [WidgetBotCheck](../-widget-bot-check/index.md)? = null, mobile: [WidgetMobileAppearance](../-widget-mobile-appearance/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [accent](accent.md) | val [accent](accent.md): String |
| [allowFiles](allow-files.md) | val [allowFiles](allow-files.md): Boolean |
| [background](background.md) | val [background](background.md): [WidgetBackground](../-widget-background/index.md) |
| [botCheck](bot-check.md) | val [botCheck](bot-check.md): [WidgetBotCheck](../-widget-bot-check/index.md)?<br>Bot check a NEW visitor must pass. Absent = none needed. PENDING CONTRACT: the backend agent is adding it to `WidgetConfig`; the shape here follows the coordinator's spec (provider, siteKey, nativePageUrl). |
| [chatEnabled](chat-enabled.md) | val [chatEnabled](chat-enabled.md): Boolean<br>False when the workspace cannot take a message right now. Absent = true (older servers). |
| [colorMode](color-mode.md) | val [colorMode](color-mode.md): [ColorMode](../-color-mode/index.md) |
| [contactInfo](contact-info.md) | val [contactInfo](contact-info.md): [WidgetContactInfo](../-widget-contact-info/index.md) |
| [defaultSection](default-section.md) | val [defaultSection](default-section.md): [WidgetSection](../-widget-section/index.md) |
| [features](features.md) | val [features](features.md): List&lt;String&gt;<br>Enabled feature ids (`attachments`, `rating`, `pre_chat`, `identify`, plugin ids). Unknown ids are ignored. |
| [headerStyle](header-style.md) | val [headerStyle](header-style.md): [HeaderStyle](../-header-style/index.md) |
| [headerText](header-text.md) | val [headerText](header-text.md): String |
| [hideWhenOffline](hide-when-offline.md) | val [hideWhenOffline](hide-when-offline.md): Boolean |
| [iconUrl](icon-url.md) | val [iconUrl](icon-url.md): String? |
| [language](language.md) | val [language](language.md): [WidgetLanguage](../-widget-language/index.md) |
| [maxAttachmentMb](max-attachment-mb.md) | val [maxAttachmentMb](max-attachment-mb.md): Int |
| [mobile](mobile.md) | val [mobile](mobile.md): [WidgetMobileAppearance](../-widget-mobile-appearance/index.md)?<br>Mobile app chat settings. Absent = defaults (`system`, `agent`, `full`). |
| [online](online.md) | val [online](online.md): Boolean<br>At least one operator is available right now (always false when [onlineStatusHidden](-widget-config.md)). |
| [onlineStatusHidden](online-status-hidden.md) | val [onlineStatusHidden](online-status-hidden.md): Boolean<br>True when the workspace hides its online status: [online](-widget-config.md) then means &quot;not shown&quot;. Absent = false. |
| [operators](operators.md) | val [operators](operators.md): List&lt;[WidgetOperator](../-widget-operator/index.md)&gt; |
| [placeLeft](place-left.md) | val [placeLeft](place-left.md): Boolean |
| [requireEmail](require-email.md) | val [requireEmail](require-email.md): Boolean |
| [showAvailabilityTooltip](show-availability-tooltip.md) | val [showAvailabilityTooltip](show-availability-tooltip.md): Boolean |
| [showHome](show-home.md) | val [showHome](show-home.md): Boolean |
| [showOnlineStatus](show-online-status.md) | val [showOnlineStatus](show-online-status.md): Boolean |
| [showOperatorFaces](show-operator-faces.md) | val [showOperatorFaces](show-operator-faces.md): Boolean |
| [showReplyTime](show-reply-time.md) | val [showReplyTime](show-reply-time.md): Boolean |
| [typicalReplyMinutes](typical-reply-minutes.md) | val [typicalReplyMinutes](typical-reply-minutes.md): Int?<br>Median first-response time in minutes, null when unknown or hidden. |
| [welcomeMessage](welcome-message.md) | val [welcomeMessage](welcome-message.md): String |
| [workspaceName](workspace-name.md) | val [workspaceName](workspace-name.md): String |