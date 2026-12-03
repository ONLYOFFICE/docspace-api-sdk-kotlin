
# AuthKeyDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** | The authorization key name. |  |
| **&#x60;value&#x60;** | **kotlin.String** | The authorization key value. |  |
| **title** | **kotlin.String** | The authorization key title. |  [optional] |
| **type** | **kotlin.String** | The field type: text, password, select, toggle. |  [optional] |
| **options** | **kotlin.collections.List&lt;kotlin.String&gt;** | The list of options for select type fields. |  [optional] |
| **dependsOn** | **kotlin.String** | The name of another key of the same form this field depends on for visibility; null when the field is always shown. |  [optional] |
| **dependsOnValue** | **kotlin.String** | The first of `dependsOnValues`, kept for clients that read a single value; null when the field is always shown. |  [optional] |
| **dependsOnValues** | **kotlin.collections.List&lt;kotlin.String&gt;** | Every value of the `dependsOn` key that makes this field visible; null when the field is always shown. Read this  list rather than `dependsOnValue`, which holds only its first value. |  [optional] |



