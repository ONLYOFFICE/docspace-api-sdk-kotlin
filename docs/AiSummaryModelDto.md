
# AiSummaryModelDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **profileId** | [**java.util.UUID**](java.util.UUID.md) | ID of the AI profile of the model, the one `GET api/2.0/files/rooms/{id}/model` reports for the project. |  [optional] |
| **name** | **kotlin.String** | The display name of the model. Null when the list of available models could not be read, because of an error  or no answer within the wait; the profile ID is reported all the same. |  [optional] |



