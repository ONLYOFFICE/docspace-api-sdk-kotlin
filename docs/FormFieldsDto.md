
# FormFieldsDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **canFill** | **kotlin.Boolean** | True when `POST api/2.0/docs/fillForm` without `submit` would accept this form from the caller now; false when it  would refuse it, for example when the caller has no right to fill it, another role has the turn, the filling is  stopped or done, the form is locked or open in the editor, or the form is a PDF from another editor whose roles the  fill cannot tell apart. |  |
| **fields** | [**kotlin.collections.List&lt;FormFieldDto&gt;**](FormFieldDto.md) | The fields in the order the form lays them out; empty for a PDF without form fields. |  |
| **yourRoles** | **kotlin.collections.List&lt;kotlin.String&gt;** | The roles of the form assigned to the caller in a virtual data room, whatever their turn. Empty when the form  has roles and none is the caller's; null when the form is filled without assigned roles, so every field is the  caller's. |  [optional] |



