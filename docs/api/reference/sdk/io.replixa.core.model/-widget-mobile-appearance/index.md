//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetMobileAppearance](index.md)

# WidgetMobileAppearance

@Serializable

data class [WidgetMobileAppearance](index.md)(val colorMode: String? = null, val conversationHeader: String? = null, val notificationPreview: String? = null)

`WidgetConfig.mobile`. Values are kept as strings so an unknown value never breaks decoding; the UI maps unknown values to the defaults.

## Constructors

| | |
|---|---|
| [WidgetMobileAppearance](-widget-mobile-appearance.md) | constructor(colorMode: String? = null, conversationHeader: String? = null, notificationPreview: String? = null) |

## Properties

| Name | Summary |
|---|---|
| [colorMode](color-mode.md) | val [colorMode](color-mode.md): String?<br>`system` (default) | `light` | `dark` | `web` (use the web `colorMode`). |
| [conversationHeader](conversation-header.md) | val [conversationHeader](conversation-header.md): String?<br>`agent` (default: the person answering) | `workspace` (icon and name). |
| [notificationPreview](notification-preview.md) | val [notificationPreview](notification-preview.md): String?<br>`full` (default) | `hidden`: push only, SDK 1.1. Ignored in 1.0. |