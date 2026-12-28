//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetMessagePage](index.md)

# WidgetMessagePage

@Serializable

data class [WidgetMessagePage](index.md)(val items: List&lt;[WidgetMessage](../-widget-message/index.md)&gt;, val nextCursor: String? = null)

`WidgetMessagePage`: newest first; [nextCursor](next-cursor.md) goes to older messages, null on the last page.

## Constructors

| | |
|---|---|
| [WidgetMessagePage](-widget-message-page.md) | constructor(items: List&lt;[WidgetMessage](../-widget-message/index.md)&gt;, nextCursor: String? = null) |

## Properties

| Name | Summary |
|---|---|
| [items](items.md) | val [items](items.md): List&lt;[WidgetMessage](../-widget-message/index.md)&gt; |
| [nextCursor](next-cursor.md) | val [nextCursor](next-cursor.md): String? |