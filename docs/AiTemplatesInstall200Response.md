
# AiTemplatesInstall200Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **kind** | [**inline**](#Kind) |  |  |
| **skillSets** | [**kotlin.collections.List&lt;AiTemplatesInstall200ResponseSkillSetsInner&gt;**](AiTemplatesInstall200ResponseSkillSetsInner.md) | The Instructions rooms made for an agent's skill sets; empty for the other kinds. |  |
| **knowledgeBases** | [**kotlin.collections.List&lt;AiTemplatesInstall200ResponseSkillSetsInner&gt;**](AiTemplatesInstall200ResponseSkillSetsInner.md) | The Knowledge rooms made for an agent's knowledge bases; empty for the other kinds. |  |
| **warnings** | **kotlin.collections.List&lt;kotlin.String&gt;** | What was skipped: `modelNotSaved` when the agent could not be given the portal's chat model, `modelUnconfirmed` when the write of that model got no usable answer (a timeout, a dropped connection, a 5xx) and the model may be stored, `instructionsNotSaved` for every agent, as its instructions are not installed yet. |  |
| **templateId** | **kotlin.String** | The id of the template the room was made from. |  |
| **id** | **kotlin.String** | The ID of the new room. |  |
| **title** | **kotlin.String** | The title the room was created with. |  |


<a id="Kind"></a>
## Enum: kind
| Name | Value |
| ---- | ----- |
| kind | agent, skillSet, knowledgeBase |



