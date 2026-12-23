
# CreateFileRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **title** | **kotlin.String** | The title of the new file. The extension in it decides the format, and one of a known text, spreadsheet or  presentation format is rewritten to the DOCX, XLSX or PPTX of the portal unless `enableExternalExt` says  otherwise; a title with no extension gets DOCX added. |  |
| **templateId** | [**CreateFileRequestTemplateId**](CreateFileRequestTemplateId.md) |  |  [optional] |
| **enableExternalExt** | **kotlin.Boolean** | Whether the extension of the title is kept as it is: `true` stores the title verbatim, `false` rewrites a  known foreign format to the format the portal edits itself. |  [optional] |
| **formUrl** | **kotlin.String** | The absolute address of a template file of the template gallery of the installation. It comes from the  gallery's catalog, which names it when a template is picked there. |  [optional] |
| **formId** | **kotlin.Int** | Not used: the id of a template of the template gallery, which older versions took. A value other than 0  returns 400; send the address of the template file in `formUrl` instead. |  [optional] |



