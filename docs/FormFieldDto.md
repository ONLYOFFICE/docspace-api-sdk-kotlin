
# FormFieldDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **key** | **kotlin.String** | The key the form author gave the field: the key of its value in the `fields` of a fill. |  |
| **type** | [**FormFieldType**](FormFieldType.md) | What kind of field it is, which decides what value it takes. |  |
| **required** | **kotlin.Boolean** | True when a submission needs a value in the field. |  |
| **fillable** | **kotlin.Boolean** | True when a fill can set the field; false for a picture, a signature, a button, a kind the portal does not know,  a field that a PDF from another editor marks read-only, and a field with a blank key. |  [optional] |
| **role** | **kotlin.String** | The role the field belongs to; null for a field of no role and for every field of a PDF without the ONLYOFFICE  form layer. |  [optional] |
| **mine** | **kotlin.Boolean** | True when the field is the caller's to fill: the form is filled without assigned roles, or the field belongs to  the caller's role whose turn it is. With no turn of the caller's roles, a field of any of them. |  [optional] |
| **tip** | **kotlin.String** | The hint the form author wrote for the field, which tells what to enter; null when there is none. |  [optional] |
| **placeholder** | **kotlin.String** | The text an empty field shows; null when there is none. |  [optional] |
| **options** | **kotlin.collections.List&lt;kotlin.String&gt;** | The names a list or a group of radio buttons offers, one of which is the value; null for other kinds. A PDF  without the ONLYOFFICE form layer lists every item it stores, which may include the hint an empty list shows. |  [optional] |
| **format** | **kotlin.String** | The display format of a date field, such as `dd.MM.yyyy`; null for other kinds. |  [optional] |
| **maxLength** | **kotlin.Int** | The most characters a text field takes; null when it has no limit. |  [optional] |
| **parts** | **kotlin.Int** | The number of parts of a field made of several parts, whose value is the parts joined by dots; null for other  kinds. |  [optional] |
| **&#x60;value&#x60;** | **kotlin.String** | The value the field holds now: text as shown, a date in its display format, `true` or `false` for a check box,  the chosen name for a list or radio buttons. Null when the field is empty, for a picture or a signature, and for  every field when the caller may not copy the file or its room puts a watermark on it. |  [optional] |



