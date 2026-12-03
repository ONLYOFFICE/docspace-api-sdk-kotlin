
# AiTemplatesList200ResponseSkillSetsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The template's id: its path in the catalog. |  |
| **kind** | [**inline**](#Kind) |  |  |
| **name** | **kotlin.String** |  |  |
| **description** | **kotlin.String** |  |  |
| **category** | **kotlin.String** | The category the template is listed under. |  |
| **files** | **kotlin.collections.List&lt;kotlin.String&gt;** | The names of the files the template holds, in the order they are uploaded. |  |
| **color** | **kotlin.String** | The colour the room is drawn in, six hexadecimal digits without `#`, as `POST api/2.0/files/rooms` takes it. |  [optional] |
| **cover** | **kotlin.String** | The id of the built-in room cover drawn on the room, one of `GET api/2.0/files/rooms/covers`. |  [optional] |


<a id="Kind"></a>
## Enum: kind
| Name | Value |
| ---- | ----- |
| kind | skillSet, knowledgeBase |



