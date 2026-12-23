
# KnowledgeBaseSourceFileDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** | The ID of the file in the room. |  |
| **title** | **kotlin.String** | The title of the file, with its extension. |  |
| **reason** | [**KnowledgeBaseSkipReason**](KnowledgeBaseSkipReason.md) | `None` when the knowledge base would take the file; otherwise the one reason it would leave the file out,  the first that applies in this order: `NoAccess` (the calling account may read it but may not copy or download  files of the room), `UnsupportedFormat` (a knowledge base does not index the format), `TooLarge` (over the size  limit of a knowledge base). |  |



