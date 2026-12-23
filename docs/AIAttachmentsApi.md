# AIAttachmentsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**aiAttachmentsDelete**](AIAttachmentsApi.md#aiAttachmentsDelete) | **DELETE** api/2.0/ai/attachments/delete | Delete one attachment |
| [**aiAttachmentsDeleteMany**](AIAttachmentsApi.md#aiAttachmentsDeleteMany) | **DELETE** api/2.0/ai/attachments/delete-many | Delete many |
| [**aiAttachmentsGet**](AIAttachmentsApi.md#aiAttachmentsGet) | **POST** api/2.0/ai/attachments/get | Get one attachment |
| [**aiAttachmentsGetMany**](AIAttachmentsApi.md#aiAttachmentsGetMany) | **POST** api/2.0/ai/attachments/get-many | Get many |
| [**aiAttachmentsGetSuggestedQuestions**](AIAttachmentsApi.md#aiAttachmentsGetSuggestedQuestions) | **POST** api/2.0/ai/attachments/suggested-questions | Get suggested questions |
| [**aiAttachmentsLinkToMessage**](AIAttachmentsApi.md#aiAttachmentsLinkToMessage) | **POST** api/2.0/ai/attachments/link-to-message | Link to message |
| [**aiAttachmentsSaveFile**](AIAttachmentsApi.md#aiAttachmentsSaveFile) | **POST** api/2.0/ai/attachments/save-file | Save file |
| [**aiAttachmentsSaveFilesMany**](AIAttachmentsApi.md#aiAttachmentsSaveFilesMany) | **POST** api/2.0/ai/attachments/save-files-many | Save files many |



<a id="aiAttachmentsDelete"></a>
# **aiAttachmentsDelete**
> AiSuccessResponse aiAttachmentsDelete (kotlin.String aiAttachmentsDeleteRequest)

Hands one of the caller's own drafts to the background cleanup, which removes it at its next pass (every 15 minutes by default); until then the draft can still be read and linked to a message. When the draft was made from a file uploaded or copied into an AI project and not sent yet, that file is deleted immediately, past the trash, and its size is returned to the project; if that fails, the background pass deletes it. An attachment already bound to a message is left as it is, and so is a file outside a project. The ID has to be present; its form is not validated here, so a malformed one surfaces as an error relayed from storage, and an ID that does not exist or belongs to another user answers success without changing anything. Once the pass has run, the deletion cannot be undone.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-delete/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiAttachmentsDeleteRequest** | **kotlin.String**| The ID of the attachment to delete, as a bare JSON string. | |

### Return type

[**AiSuccessResponse**](AiSuccessResponse.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIAttachmentsApi::class.java)
val aiAttachmentsDeleteRequest : kotlin.String = aiAttachmentsDeleteRequest_example // kotlin.String | The ID of the attachment to delete, as a bare JSON string.

launch(Dispatchers.IO) {
    val result : AiSuccessResponse = webService.aiAttachmentsDelete(aiAttachmentsDeleteRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiAttachmentsDeleteMany"></a>
# **aiAttachmentsDeleteMany**
> AiSuccessResponse aiAttachmentsDeleteMany (kotlin.collections.List<kotlin.String> aiAttachmentsDeleteManyRequest)

Hands several of the caller's own drafts to the background cleanup in one round trip; the cleanup removes them at its next pass (every 15 minutes by default), and until then they can still be read and linked to a message. The file of a draft made from a file uploaded or copied into an AI project and not sent yet is deleted immediately, past the trash, and its size is returned to the project; if that fails, the background pass deletes it. Attachments already bound to a message are left as they are, and so are files outside a project. `ids` is optional and an absent value is treated as an empty list, so a malformed request quietly changes nothing instead of failing. IDs that do not exist or belong to another user are skipped without being reported, so the answer confirms only that the call was accepted. Once the pass has run, the deletions cannot be undone.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-delete-many/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiAttachmentsDeleteManyRequest** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The IDs of the attachments to delete, as a bare JSON array of strings. | |

### Return type

[**AiSuccessResponse**](AiSuccessResponse.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIAttachmentsApi::class.java)
val aiAttachmentsDeleteManyRequest : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The IDs of the attachments to delete, as a bare JSON array of strings.

launch(Dispatchers.IO) {
    val result : AiSuccessResponse = webService.aiAttachmentsDeleteMany(aiAttachmentsDeleteManyRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiAttachmentsGet"></a>
# **aiAttachmentsGet**
> AiAttachment aiAttachmentsGet (kotlin.String aiAttachmentsGetRequest)

Returns one attachment by its ID, whether it is still a draft or already bound to a message. The ID is required and has to be a non-empty string. An ID that no longer exists is not reported as 404: the answer is a null body with status 200, so treat a missing payload as no such attachment. Use `POST api/2.0/ai/attachments/get-many` to read several at once.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-get/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiAttachmentsGetRequest** | **kotlin.String**| The ID of the attachment to read, as a bare JSON string. | |

### Return type

[**AiAttachment**](AiAttachment.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIAttachmentsApi::class.java)
val aiAttachmentsGetRequest : kotlin.String = aiAttachmentsGetRequest_example // kotlin.String | The ID of the attachment to read, as a bare JSON string.

launch(Dispatchers.IO) {
    val result : AiAttachment = webService.aiAttachmentsGet(aiAttachmentsGetRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiAttachmentsGetMany"></a>
# **aiAttachmentsGetMany**
> kotlin.collections.List&lt;AiAttachment?&gt; aiAttachmentsGetMany (kotlin.collections.List<kotlin.String> aiAttachmentsGetManyRequest)

Returns several attachments in one call, aligned by position with the `ids` that were sent, so the answer can be zipped straight onto the request. An ID that no longer exists leaves its slot empty rather than shortening the list, which is how a caller tells which of them are gone. `ids` has to be present and non-empty - an empty batch is rejected rather than answered with an empty list - and names at most 100 attachments. Nothing is changed by the call.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-get-many/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiAttachmentsGetManyRequest** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The IDs of the attachments to read, as a bare JSON array of strings. The answer is aligned with this array by position. | |

### Return type

[**kotlin.collections.List&lt;AiAttachment?&gt;**](AiAttachment.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIAttachmentsApi::class.java)
val aiAttachmentsGetManyRequest : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The IDs of the attachments to read, as a bare JSON array of strings. The answer is aligned with this array by position.

launch(Dispatchers.IO) {
    val result : kotlin.collections.List<AiAttachment?> = webService.aiAttachmentsGetMany(aiAttachmentsGetManyRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiAttachmentsGetSuggestedQuestions"></a>
# **aiAttachmentsGetSuggestedQuestions**
> AiSuggestedQuestionsResult aiAttachmentsGetSuggestedQuestions (kotlin.String aiAttachmentsGetSuggestedQuestionsRequest)

Returns the starter questions proposed for a form attached to a chat. The body is the attachment ID itself, as a bare JSON string. The questions are generated by the model of the `FormAnalysis` slot, or of the `Default` slot when that one is empty. The first call answers `status: pending` with no questions and starts the generation in the background; once it succeeds the questions are stored, pushed over the socket as the `form-suggested-questions` event to the room `{tenant}-form-analysis-{attachmentId}`, and every later call answers `status: ready` with up to four questions, each with the prompt sent when the user picks it. `status: unavailable` means the attachment is not a form that can be analysed, and asking again does not change it. A generation that finds no model, fails, or returns no usable question stores nothing, so the next call answers `pending` again and starts a new generation - a model call each time, and with no model configured the answer stays `pending` for good. Wait for the socket event rather than polling, and give up after a timeout.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-get-suggested-questions/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiAttachmentsGetSuggestedQuestionsRequest** | **kotlin.String**| The ID of the attachment the form was attached under, as a bare JSON string. `{ id: ... }` is accepted as well. | |

### Return type

[**AiSuggestedQuestionsResult**](AiSuggestedQuestionsResult.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIAttachmentsApi::class.java)
val aiAttachmentsGetSuggestedQuestionsRequest : kotlin.String = aiAttachmentsGetSuggestedQuestionsRequest_example // kotlin.String | The ID of the attachment the form was attached under, as a bare JSON string. `{ id: ... }` is accepted as well.

launch(Dispatchers.IO) {
    val result : AiSuggestedQuestionsResult = webService.aiAttachmentsGetSuggestedQuestions(aiAttachmentsGetSuggestedQuestionsRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiAttachmentsLinkToMessage"></a>
# **aiAttachmentsLinkToMessage**
> AiSuccessResponse aiAttachmentsLinkToMessage (AiAttachmentsLinkToMessageRequest aiAttachmentsLinkToMessageRequest)

Binds draft attachments to the chat message that owns them, after that message has been persisted, so that deleting the message removes them too. All three of `ids`, `messageId` and `threadId` are required, `ids` names at most 100 attachments, and the references are verified rather than trusted: an unknown message answers 404, a message that belongs to a different thread answers 400, and attachments that no longer exist answer 404 naming each missing ID. That verification exists because the underlying binding call skips unknown IDs silently, which used to report success for a link that had not happened. Drafts stay unbound until this succeeds.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-link-to-message/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiAttachmentsLinkToMessageRequest** | [**AiAttachmentsLinkToMessageRequest**](AiAttachmentsLinkToMessageRequest.md)|  | |

### Return type

[**AiSuccessResponse**](AiSuccessResponse.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIAttachmentsApi::class.java)
val aiAttachmentsLinkToMessageRequest : AiAttachmentsLinkToMessageRequest =  // AiAttachmentsLinkToMessageRequest | 

launch(Dispatchers.IO) {
    val result : AiSuccessResponse = webService.aiAttachmentsLinkToMessage(aiAttachmentsLinkToMessageRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiAttachmentsSaveFile"></a>
# **aiAttachmentsSaveFile**
> AiAttachment aiAttachmentsSaveFile (AiAttachmentsSaveFileRequest aiAttachmentsSaveFileRequest)

Stores one file attachment as a draft and returns it, so its ID can be attached to a message later. `input` carries the host `path` - the DocSpace entry ID the AI backend resolves server-side - a `content` that is required and discarded, the ONLYOFFICE numeric file `type`, and optionally a `title`. The text the model reads is extracted from the file by the portal: a `.txt`, `.md`, `.json` or `.csv` file is read as UTF-8, a byte order mark honoured, so a file in a single-byte encoding comes back with U+FFFD in place of each byte that is not UTF-8; such a file is refused when its first 8192 characters hold a C0 control character (U+0000 to U+001F) other than tab, line feed, vertical tab, form feed, carriage return, Ctrl-Z or escape, which also refuses a document renamed to `.txt`. A file with no text to extract is refused, and so are archives, whatever their declared name says. Drafts are not bound to a conversation until `POST api/2.0/ai/attachments/link-to-message` is called, so an unlinked draft outlives the round that created it.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-save-file/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiAttachmentsSaveFileRequest** | [**AiAttachmentsSaveFileRequest**](AiAttachmentsSaveFileRequest.md)|  | |

### Return type

[**AiAttachment**](AiAttachment.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIAttachmentsApi::class.java)
val aiAttachmentsSaveFileRequest : AiAttachmentsSaveFileRequest =  // AiAttachmentsSaveFileRequest | 

launch(Dispatchers.IO) {
    val result : AiAttachment = webService.aiAttachmentsSaveFile(aiAttachmentsSaveFileRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiAttachmentsSaveFilesMany"></a>
# **aiAttachmentsSaveFilesMany**
> kotlin.collections.List&lt;AiAttachment&gt; aiAttachmentsSaveFilesMany (AiAttachmentsSaveFilesManyRequest aiAttachmentsSaveFilesManyRequest)

Stores several file attachments as drafts in one round trip and returns them in the order they were sent. Each entry is validated exactly as the single-file operation validates its `input`, and the first bad one rejects the whole batch with its index named in the message - nothing is stored. `inputs` has to be present and an array: an absent or null value is a malformed request rather than an empty batch, and only an explicit empty array means no files. A batch names at most 100 files. Follow up with `POST api/2.0/ai/attachments/link-to-message` to bind the drafts to a message.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-save-files-many/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiAttachmentsSaveFilesManyRequest** | [**AiAttachmentsSaveFilesManyRequest**](AiAttachmentsSaveFilesManyRequest.md)|  | |

### Return type

[**kotlin.collections.List&lt;AiAttachment&gt;**](AiAttachment.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIAttachmentsApi::class.java)
val aiAttachmentsSaveFilesManyRequest : AiAttachmentsSaveFilesManyRequest =  // AiAttachmentsSaveFilesManyRequest | 

launch(Dispatchers.IO) {
    val result : kotlin.collections.List<AiAttachment> = webService.aiAttachmentsSaveFilesMany(aiAttachmentsSaveFilesManyRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain

