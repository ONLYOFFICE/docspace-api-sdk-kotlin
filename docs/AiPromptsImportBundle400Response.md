
# AiPromptsImportBundle400Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **success** | **kotlin.Boolean** | True when the whole bundle was imported. |  |
| **error** | **kotlin.String** | The error message, ready to be shown to the caller. |  |
| **imported** | [**AiImportResultImported**](AiImportResultImported.md) |  |  [optional] |
| **errors** | [**kotlin.collections.List&lt;AiImportError&gt;**](AiImportError.md) | What was rejected, per entry. Present on failure - and then nothing was imported. |  [optional] |



