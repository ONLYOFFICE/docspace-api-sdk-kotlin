
# SetFormFieldChangesRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **renames** | [**kotlin.collections.List&lt;FormFieldKeyChangeRequest&gt;**](FormFieldKeyChangeRequest.md) | Every field whose key the user changed since the editor opened the form, told apart by the field id the editor  keeps, with the key it had in the opened version and the key it has now; empty when no key changed. |  |
| **version** | **kotlin.Int** | The version of the form the editor opened; the old keys are the keys of that version. |  [optional] |
| **sequence** | **kotlin.Long** | The number of this report within the editor session, growing with each one, such as the time it was taken in  milliseconds. |  [optional] |
| **sessionId** | **kotlin.String** | The editor session the report comes from: an id the editor makes up once each time it opens the form, such as a  GUID, of letters, digits, hyphens and underscores. |  [optional] |



