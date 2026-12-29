//[Replixa Android SDK](../../../index.md)/[io.replixa.core.model](../index.md)/[WidgetRatingRequest](index.md)

# WidgetRatingRequest

@Serializable

data class [WidgetRatingRequest](index.md)(val score: Int, val comment: String? = null)

`WidgetRatingRequest` (`POST /v1/widget/conversation/rating`, only on a resolved conversation).

## Constructors

| | |
|---|---|
| [WidgetRatingRequest](-widget-rating-request.md) | constructor(score: Int, comment: String? = null) |

## Properties

| Name | Summary |
|---|---|
| [comment](comment.md) | val [comment](comment.md): String? |
| [score](score.md) | val [score](score.md): Int |