
# FillFormRequestDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int** | The id of the form, as reported by a listing of its folder such as `GET api/2.0/files/{folderId}`. In a form  filling room, the form the room offers or the caller's own draft of it in the In progress folder. |  |
| **fields** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String?&gt;** | Values keyed by the key of each field, as the form author set it. Text as it should appear; a date as  `yyyy-MM-dd` or an ISO 8601 date and time, read in the time zone of the document service when it has no offset; a list item or a radio button by its name; a check box as `true` or  `false`; a field made of several parts as one text per part, as many as it has, joined by dots, with no dot  inside a part, or an empty text for none. |  |
| **submit** | **kotlin.Boolean** | True submits the filled form, as the Submit button of the editor does; false only saves the values. |  [optional] |



