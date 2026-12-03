
# CreateFileRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **title** | **kotlin.String** | The title of the new file. The extension in it decides the format, and one of a known text, spreadsheet or  presentation format is rewritten to the DOCX, XLSX or PPTX of the portal unless `enableExternalExt` says  otherwise; a title with no extension gets DOCX added. |  |
| **templateId** | [**CreateFileRequestTemplateId**](CreateFileRequestTemplateId.md) |  |  [optional] |
| **enableExternalExt** | **kotlin.Boolean** | Whether the extension of the title is kept as it is: `true` stores the title verbatim, `false` rewrites a  known foreign format to the format the portal edits itself. |  [optional] |
| **formId** | **kotlin.Int** | A template of the template gallery of the installation to copy, named by the identifier the gallery reports for  it; 0 means none. |  [optional] |



