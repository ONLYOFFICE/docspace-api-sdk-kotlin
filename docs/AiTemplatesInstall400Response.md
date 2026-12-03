
# AiTemplatesInstall400Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **error** | **kotlin.String** | The error message, ready to be shown to the caller. |  |
| **skillSets** | [**kotlin.collections.List&lt;AiTemplatesInstall400ResponseAnyOfSkillSetsInner&gt;**](AiTemplatesInstall400ResponseAnyOfSkillSetsInner.md) | The Instructions rooms made before the failure, for skill sets. |  |
| **knowledgeBases** | [**kotlin.collections.List&lt;AiTemplatesInstall400ResponseAnyOfSkillSetsInner&gt;**](AiTemplatesInstall400ResponseAnyOfSkillSetsInner.md) | The Knowledge rooms made before the failure, for knowledge bases. |  |
| **warning** | [**inline**](#Warning) | `installIncomplete`: the rooms listed exist and were not undone, and the `unconfirmed` room may exist. |  |
| **agent** | [**AiTemplatesInstall400ResponseAnyOfAgent**](AiTemplatesInstall400ResponseAnyOfAgent.md) |  |  [optional] |
| **unconfirmed** | [**AiTemplatesInstall400ResponseAnyOfUnconfirmed**](AiTemplatesInstall400ResponseAnyOfUnconfirmed.md) |  |  [optional] |


<a id="Warning"></a>
## Enum: warning
| Name | Value |
| ---- | ----- |
| warning | installIncomplete |



