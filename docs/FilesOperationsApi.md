# OperationsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**abortUploadSession**](FilesOperationsApi.md#abortUploadSession) | **DELETE** api/2.0/files/{folderId}/session/{sessionId} | Abort an upload session |
| [**abortUploadSession**](FilesOperationsApi.md#abortUploadSession-thirdparty) | **DELETE** api/2.0/files/{folderId}/session/{sessionId} | Abort an upload session (third-party storage) |
| [**addFavorites**](FilesOperationsApi.md#addFavorites) | **POST** api/2.0/files/favorites | Add favorite files and folders |
| [**bulkDownload**](FilesOperationsApi.md#bulkDownload) | **PUT** api/2.0/files/fileops/bulkdownload | Bulk download |
| [**checkConversionStatus**](FilesOperationsApi.md#checkConversionStatus) | **GET** api/2.0/files/file/{fileId}/checkconversion | Get conversion status |
| [**checkConversionStatus**](FilesOperationsApi.md#checkConversionStatus-thirdparty) | **GET** api/2.0/files/file/{fileId}/checkconversion | Get conversion status (third-party storage) |
| [**checkMoveOrCopyBatchItems**](FilesOperationsApi.md#checkMoveOrCopyBatchItems) | **GET** api/2.0/files/fileops/move | Check move or copy conflicts |
| [**checkMoveOrCopyDestFolder**](FilesOperationsApi.md#checkMoveOrCopyDestFolder) | **GET** api/2.0/files/fileops/checkdestfolder | Check the destination folder |
| [**copyBatchItems**](FilesOperationsApi.md#copyBatchItems) | **PUT** api/2.0/files/fileops/copy | Copy files and folders |
| [**createUploadSession**](FilesOperationsApi.md#createUploadSession) | **POST** api/2.0/files/{folderId}/upload/create_session | Chunked upload |
| [**createUploadSession**](FilesOperationsApi.md#createUploadSession-thirdparty) | **POST** api/2.0/files/{folderId}/upload/create_session | Chunked upload (third-party storage) |
| [**createUploadSessionInFolder**](FilesOperationsApi.md#createUploadSessionInFolder) | **POST** api/2.0/files/{folderId}/session | Create an upload session |
| [**createUploadSessionInFolder**](FilesOperationsApi.md#createUploadSessionInFolder-thirdparty) | **POST** api/2.0/files/{folderId}/session | Create an upload session (third-party storage) |
| [**deleteBatchItems**](FilesOperationsApi.md#deleteBatchItems) | **PUT** api/2.0/files/fileops/delete | Delete files and folders |
| [**deleteFavoritesFromBody**](FilesOperationsApi.md#deleteFavoritesFromBody) | **DELETE** api/2.0/files/favorites | Delete favorite files and folders |
| [**deleteFileVersions**](FilesOperationsApi.md#deleteFileVersions) | **PUT** api/2.0/files/fileops/deleteversion | Delete file versions |
| [**duplicateBatchItems**](FilesOperationsApi.md#duplicateBatchItems) | **PUT** api/2.0/files/fileops/duplicate | Duplicate files and folders |
| [**emptyTrash**](FilesOperationsApi.md#emptyTrash) | **PUT** api/2.0/files/fileops/emptytrash | Empty the Trash folder |
| [**finalizeSession**](FilesOperationsApi.md#finalizeSession) | **PUT** api/2.0/files/{folderId}/session/{sessionId}/finalize | Finalize an upload session |
| [**finalizeSession**](FilesOperationsApi.md#finalizeSession-thirdparty) | **PUT** api/2.0/files/{folderId}/session/{sessionId}/finalize | Finalize an upload session (third-party storage) |
| [**getOperationStatuses**](FilesOperationsApi.md#getOperationStatuses) | **GET** api/2.0/files/fileops | Get active file operations |
| [**getOperationStatusesByType**](FilesOperationsApi.md#getOperationStatusesByType) | **GET** api/2.0/files/fileops/{operationType} | Get file operations by type |
| [**markAsRead**](FilesOperationsApi.md#markAsRead) | **PUT** api/2.0/files/fileops/markasread | Mark files and folders as read |
| [**moveBatchItems**](FilesOperationsApi.md#moveBatchItems) | **PUT** api/2.0/files/fileops/move | Move files and folders |
| [**startFileConversion**](FilesOperationsApi.md#startFileConversion) | **PUT** api/2.0/files/file/{fileId}/checkconversion | Start file conversion |
| [**startFileConversion**](FilesOperationsApi.md#startFileConversion-thirdparty) | **PUT** api/2.0/files/file/{fileId}/checkconversion | Start file conversion (third-party storage) |
| [**terminateTasks**](FilesOperationsApi.md#terminateTasks) | **PUT** api/2.0/files/fileops/terminate/{id} | Cancel file operations |
| [**updateFileComment**](FilesOperationsApi.md#updateFileComment) | **PUT** api/2.0/files/file/{fileId}/comment | Update a comment |
| [**updateFileComment**](FilesOperationsApi.md#updateFileComment-thirdparty) | **PUT** api/2.0/files/file/{fileId}/comment | Update a comment (third-party storage) |
| [**uploadAsyncSession**](FilesOperationsApi.md#uploadAsyncSession) | **POST** api/2.0/files/{folderId}/session/{sessionId}/upload | Upload a numbered chunk |
| [**uploadAsyncSession**](FilesOperationsApi.md#uploadAsyncSession-thirdparty) | **POST** api/2.0/files/{folderId}/session/{sessionId}/upload | Upload a numbered chunk (third-party storage) |
| [**uploadSession**](FilesOperationsApi.md#uploadSession) | **POST** api/2.0/files/{folderId}/session/{sessionId} | Upload the next chunk |
| [**uploadSession**](FilesOperationsApi.md#uploadSession-thirdparty) | **POST** api/2.0/files/{folderId}/session/{sessionId} | Upload the next chunk (third-party storage) |



<a id="abortUploadSession"></a>
# **abortUploadSession**
> void abortUploadSession (kotlin.String sessionId, kotlin.Int folderId)

Deletes a chunked upload session and the parts it has received. The file does not appear in the folder. Only  the account that opened the session can delete it. Other callers get 403. The call cannot be undone, and a  repeated call returns 404. The call returns 404 if the session does not exist, is finalized, has expired, or  was opened for another folder. The response has no body. A session expires 12 hours after it opens or gets its  last part. So an abandoned upload needs no call.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/abort-upload-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sessionId** | **kotlin.String**| The session to cancel, as returned in `id` when it was created: a 32-character hexadecimal string that  identifies the session on its own. | |
| **folderId** | **kotlin.Int**| The folder the session was opened against. Take it from the path the session was created on. | |

### Return type

null (empty response body)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val sessionId : kotlin.String = 9f1c7a2b4d3e4f5a8b6c0d1e2f3a4b5c // kotlin.String | The session to cancel, as returned in `id` when it was created: a 32-character hexadecimal string that  identifies the session on its own.
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the session was opened against. Take it from the path the session was created on.

launch(Dispatchers.IO) {
    webService.abortUploadSession(sessionId, folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="abortUploadSession-thirdparty"></a>
# **abortUploadSession** (third-party storage)
> void abortUploadSession (kotlin.String sessionId, kotlin.String folderId)

Deletes a chunked upload session and the parts it has received. The file does not appear in the folder. Only  the account that opened the session can delete it. Other callers get 403. The call cannot be undone, and a  repeated call returns 404. The call returns 404 if the session does not exist, is finalized, has expired, or  was opened for another folder. The response has no body. A session expires 12 hours after it opens or gets its  last part. So an abandoned upload needs no call.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/abort-upload-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sessionId** | **kotlin.String**| The session to cancel, as returned in `id` when it was created: a 32-character hexadecimal string that  identifies the session on its own. | |
| **folderId** | **kotlin.String**| The folder the session was opened against. Take it from the path the session was created on. | |

### Return type

null (empty response body)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val sessionId : kotlin.String = 9f1c7a2b4d3e4f5a8b6c0d1e2f3a4b5c // kotlin.String | The session to cancel, as returned in `id` when it was created: a 32-character hexadecimal string that  identifies the session on its own.
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the session was opened against. Take it from the path the session was created on.

launch(Dispatchers.IO) {
    webService.abortUploadSession(sessionId, folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="addFavorites"></a>
# **addFavorites**
> BooleanWrapper addFavorites (BaseBatchRequestDto baseBatchRequestDto)

Marks files and folders as favorites of the calling account. Other users do not see the mark, and the entries  stay where they are. Any signed-in user can call it. The call skips unknown ids and items without read access.  It also skips private rooms, their folders and their encrypted files. The call changes data. You can repeat it  with the same body, and a marked item stays listed once. It returns `true` even when it marks nothing. To see  the result, use `GET api/2.0/files/@favorites`. A marked entry in the trash is not listed there until it is  restored. The call reads only `fileIds` and `folderIds` from the body. To delete marks, use `DELETE  api/2.0/files/favorites`. To mark one file, use `GET api/2.0/files/favorites/{fileId}`. A numeric id that is not  a 32-bit integer returns 400. If a string id points to a storage account that is not connected, the call also  returns 400. If it names an unknown storage type, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/add-favorites/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **baseBatchRequestDto** | [**BaseBatchRequestDto**](BaseBatchRequestDto.md)|  | [optional] |

### Return type

[**BooleanWrapper**](BooleanWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val baseBatchRequestDto : BaseBatchRequestDto =  // BaseBatchRequestDto | 

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.addFavorites(baseBatchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="bulkDownload"></a>
# **bulkDownload**
> FileOperationArrayWrapper bulkDownload (DownloadRequestDto downloadRequestDto)

Starts a background job that packs files and folders into one archive. The call converts the files of  `fileConvertIds` before it packs them. Requires the right to download the listed items. If the caller can  download none of them, the call returns 403. A room that forbids downloads denies this right to the Read role.  The settings of an external link can deny it too. The call checks the portal's own items and the items on  third-party storage as two separate groups. Each group with listed items needs one item the caller can  download. The archive skips the items the caller cannot download and the ids that do not exist. A caller who  is not signed in needs an external link to the items. Without one, the call returns 401. The call queues work.  Repeat `GET api/2.0/files/fileops` until `finished` is true. Then take the archive address from `url`. Do not  repeat the call while the job runs. Until it ends, each call of the same caller returns 403, even with an empty  selection. At other times, an empty selection queues nothing and returns the existing operations. The call  returns the download operations of the caller, including the new one. If no listed item of a group exists, the  call returns 404. The call returns 400 if the body cannot be read or an item of `fileConvertIds` has no `key` or  `value`. An empty `value` packs the file without conversion. Any other `value` must be Latin letters and  digits, with an optional leading dot. Otherwise the call returns 400.  Raises the `folder.downloaded` webhook for each listed folder or room when the job packs it, not for the folders inside. Raises the `file.downloaded` webhook for each listed file when the job packs it, not for the files inside listed folders.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/bulk-download/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **downloadRequestDto** | [**DownloadRequestDto**](DownloadRequestDto.md)|  | [optional] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val downloadRequestDto : DownloadRequestDto =  // DownloadRequestDto | 

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.bulkDownload(downloadRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="checkConversionStatus"></a>
# **checkConversionStatus**
> ConversationResultArrayWrapper checkConversionStatus (kotlin.Int fileId, kotlin.Boolean start)

Returns the conversion status of a file as a list with one entry or none. With `start=true`, the call also  starts the conversion with the format from the portal settings and no password. Requires read access to the  file. Other callers get 403. With `start=true`, the call also requires the right to convert, which a room  manager and a content creator have. Without `start`, the call is read-only. With `start=true`, it queues work.  This is the call to poll after `PUT api/2.0/files/file/{fileId}/checkconversion`. Repeat it until `progress`  is 100 or the list is empty. Read the converted file from `file` and the reason of a failure from `error`. The  call returns a finished entry once and then deletes it. It deletes the entry of a stopped conversion a few  minutes later. So an empty list means the result was already returned, the conversion never started, or no  file has this id. If `fileId` is neither a number nor the id of a third-party file, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-conversion-status/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file whose conversion is asked about. | |
| **start** | **kotlin.Boolean**| Whether to start the conversion as well: `true` queues it with the default output format and no password,  `false` only reports what the portal already knows. | [optional] |

### Return type

[**ConversationResultArrayWrapper**](ConversationResultArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val fileId : kotlin.Int = 1 // kotlin.Int | The file whose conversion is asked about.
val start : kotlin.Boolean = false // kotlin.Boolean | Whether to start the conversion as well: `true` queues it with the default output format and no password,  `false` only reports what the portal already knows.

launch(Dispatchers.IO) {
    val result : ConversationResultArrayWrapper = webService.checkConversionStatus(fileId, start)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="checkConversionStatus-thirdparty"></a>
# **checkConversionStatus** (third-party storage)
> ConversationResultArrayWrapper checkConversionStatus (kotlin.String fileId, kotlin.Boolean start)

Returns the conversion status of a file as a list with one entry or none. With `start=true`, the call also  starts the conversion with the format from the portal settings and no password. Requires read access to the  file. Other callers get 403. With `start=true`, the call also requires the right to convert, which a room  manager and a content creator have. Without `start`, the call is read-only. With `start=true`, it queues work.  This is the call to poll after `PUT api/2.0/files/file/{fileId}/checkconversion`. Repeat it until `progress`  is 100 or the list is empty. Read the converted file from `file` and the reason of a failure from `error`. The  call returns a finished entry once and then deletes it. It deletes the entry of a stopped conversion a few  minutes later. So an empty list means the result was already returned, the conversion never started, or no  file has this id. If `fileId` is neither a number nor the id of a third-party file, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-conversion-status/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.String**| The file whose conversion is asked about. | |
| **start** | **kotlin.Boolean**| Whether to start the conversion as well: `true` queues it with the default output format and no password,  `false` only reports what the portal already knows. | [optional] |

### Return type

[**ConversationResultArrayWrapper**](ConversationResultArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val fileId : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The file whose conversion is asked about.
val start : kotlin.Boolean = false // kotlin.Boolean | Whether to start the conversion as well: `true` queues it with the default output format and no password,  `false` only reports what the portal already knows.

launch(Dispatchers.IO) {
    val result : ConversationResultArrayWrapper = webService.checkConversionStatus(fileId, start)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="checkMoveOrCopyBatchItems"></a>
# **checkMoveOrCopyBatchItems**
> FileEntryBaseArrayWrapper checkMoveOrCopyBatchItems (kotlin.Boolean returnSingleOperation, kotlin.collections.List<kotlin.String> folderIds, kotlin.collections.List<kotlin.String> fileIds, kotlin.String destFolderId, FileConflictResolveType conflictResolveType, kotlin.Boolean deleteAfter, kotlin.Boolean content, kotlin.Boolean toFillOut)

Returns the listed files and folders that have a same-named item in `destFolderId`. Use it to settle name  clashes before a move or a copy. With `content` true, the call checks the content of each listed folder  instead of the folder. Requires the right to create content in the destination. Other callers get 403. The  call is read-only, though `PUT api/2.0/files/fileops/move` has the same path. An empty list means no clashes.  The call ignores `conflictResolveType`, encrypted files, and ids that do not exist. It checks only the listed  folders the caller can read. To check that the destination accepts the files, use  `GET api/2.0/files/fileops/checkdestfolder`. The call also returns 403 if the destination is an archived room,  a listed folder, or inside one. A file or a plain folder sent to the Rooms, Forms, or AI agents root also  returns 403. A plain folder sent to a knowledge folder or the archive also returns 403. A room sent anywhere  except the Rooms root or the archive also returns 403. If the destination does not exist, the call  returns 404. Without `destFolderId`, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-move-or-copy-batch-items/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **returnSingleOperation** | **kotlin.Boolean**| Which operations the answer carries: `true` returns the operation this call started and nothing else, `false`  returns every operation of the same kind that the caller has running or unread. When nothing was queued, which  happens for an empty selection, `true` falls back to the full list. | [optional] |
| **folderIds** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The folders to move or copy, by id. A number addresses a folder stored in the portal itself, a string  addresses a folder on a connected third-party account, and both kinds may be sent in one list. | [optional] |
| **fileIds** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The files to move or copy, by id. A number addresses a file stored in the portal itself, a string addresses a  file on a connected third-party account, and both kinds may be sent in one list. | [optional] |
| **destFolderId** | **kotlin.String**| The folder the items go to, by id — a number for a folder stored in the portal itself, a string for a folder  on a connected third-party account. Take it from a folder listing such as `GET api/2.0/files/@root`; the  caller has to be allowed to create items in it, and the id of a room addresses the root of that room. | [optional] |
| **conflictResolveType** | [**FileConflictResolveType**](.md)| What happens to an item whose name is already taken in the destination folder: `skip` leaves it where it is,  `overwrite` replaces the entry at the destination, and `duplicate` places it beside that entry under a name  with a numeric suffix. `GET api/2.0/files/fileops/move` reports which items would clash. | [optional] [enum: Skip, Overwrite, Duplicate] |
| **deleteAfter** | **kotlin.Boolean**| Whether the finished operation is still reported: `false` keeps its final record readable through  `GET api/2.0/files/fileops` until it has been read once, `true` drops the record as soon as the work is done.  It deletes nothing: a move takes the sources away in any case, and a copy always leaves them. | [optional] |
| **content** | **kotlin.Boolean**| What is taken from a listed folder: `false` moves or copies the folder itself, `true` takes only what it  contains, so its files and subfolders land in the destination and the folder is not recreated there. | [optional] |
| **toFillOut** | **kotlin.Boolean**| Marks every copied PDF form as a draft prepared for filling, which is how such a copy reports its filling  status in a virtual data room. Files that are not forms are left unaffected. | [optional] |

### Return type

[**FileEntryBaseArrayWrapper**](FileEntryBaseArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val returnSingleOperation : kotlin.Boolean = false // kotlin.Boolean | Which operations the answer carries: `true` returns the operation this call started and nothing else, `false`  returns every operation of the same kind that the caller has running or unread. When nothing was queued, which  happens for an empty selection, `true` falls back to the full list.
val folderIds : kotlin.collections.List<kotlin.String> = ["1","2","3"] // kotlin.collections.List<kotlin.String> | The folders to move or copy, by id. A number addresses a folder stored in the portal itself, a string  addresses a folder on a connected third-party account, and both kinds may be sent in one list.
val fileIds : kotlin.collections.List<kotlin.String> = ["1","2","3"] // kotlin.collections.List<kotlin.String> | The files to move or copy, by id. A number addresses a file stored in the portal itself, a string addresses a  file on a connected third-party account, and both kinds may be sent in one list.
val destFolderId : kotlin.String = 1 // kotlin.String | The folder the items go to, by id — a number for a folder stored in the portal itself, a string for a folder  on a connected third-party account. Take it from a folder listing such as `GET api/2.0/files/@root`; the  caller has to be allowed to create items in it, and the id of a room addresses the root of that room.
val conflictResolveType : FileConflictResolveType =  // FileConflictResolveType | What happens to an item whose name is already taken in the destination folder: `skip` leaves it where it is,  `overwrite` replaces the entry at the destination, and `duplicate` places it beside that entry under a name  with a numeric suffix. `GET api/2.0/files/fileops/move` reports which items would clash.
val deleteAfter : kotlin.Boolean = false // kotlin.Boolean | Whether the finished operation is still reported: `false` keeps its final record readable through  `GET api/2.0/files/fileops` until it has been read once, `true` drops the record as soon as the work is done.  It deletes nothing: a move takes the sources away in any case, and a copy always leaves them.
val content : kotlin.Boolean = false // kotlin.Boolean | What is taken from a listed folder: `false` moves or copies the folder itself, `true` takes only what it  contains, so its files and subfolders land in the destination and the folder is not recreated there.
val toFillOut : kotlin.Boolean = false // kotlin.Boolean | Marks every copied PDF form as a draft prepared for filling, which is how such a copy reports its filling  status in a virtual data room. Files that are not forms are left unaffected.

launch(Dispatchers.IO) {
    val result : FileEntryBaseArrayWrapper = webService.checkMoveOrCopyBatchItems(returnSingleOperation, folderIds, fileIds, destFolderId, conflictResolveType, deleteAfter, content, toFillOut)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="checkMoveOrCopyDestFolder"></a>
# **checkMoveOrCopyDestFolder**
> CheckDestFolderWrapper checkMoveOrCopyDestFolder (kotlin.Boolean returnSingleOperation, kotlin.collections.List<kotlin.String> folderIds, kotlin.collections.List<kotlin.String> fileIds, kotlin.String destFolderId, FileConflictResolveType conflictResolveType, kotlin.Boolean deleteAfter, kotlin.Boolean content, kotlin.Boolean toFillOut)

Returns whether the destination folder accepts the listed files before a move or a copy. The call reads only  `fileIds` and `destFolderId` from the request. A form-filling room accepts only PDF forms. Every other folder  accepts every file. A file listed twice counts once. Requires the right to create content in the destination.  Other callers get 403. The call also returns 403 for an archived room and for the Rooms, Forms, and AI agents  section roots. The call is read-only. It does not look for name clashes. To find them, use  `GET api/2.0/files/fileops/move`. If the destination does not exist, the call returns 404. Without  `destFolderId`, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-move-or-copy-dest-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **returnSingleOperation** | **kotlin.Boolean**| Which operations the answer carries: `true` returns the operation this call started and nothing else, `false`  returns every operation of the same kind that the caller has running or unread. When nothing was queued, which  happens for an empty selection, `true` falls back to the full list. | [optional] |
| **folderIds** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The folders to move or copy, by id. A number addresses a folder stored in the portal itself, a string  addresses a folder on a connected third-party account, and both kinds may be sent in one list. | [optional] |
| **fileIds** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The files to move or copy, by id. A number addresses a file stored in the portal itself, a string addresses a  file on a connected third-party account, and both kinds may be sent in one list. | [optional] |
| **destFolderId** | **kotlin.String**| The folder the items go to, by id — a number for a folder stored in the portal itself, a string for a folder  on a connected third-party account. Take it from a folder listing such as `GET api/2.0/files/@root`; the  caller has to be allowed to create items in it, and the id of a room addresses the root of that room. | [optional] |
| **conflictResolveType** | [**FileConflictResolveType**](.md)| What happens to an item whose name is already taken in the destination folder: `skip` leaves it where it is,  `overwrite` replaces the entry at the destination, and `duplicate` places it beside that entry under a name  with a numeric suffix. `GET api/2.0/files/fileops/move` reports which items would clash. | [optional] [enum: Skip, Overwrite, Duplicate] |
| **deleteAfter** | **kotlin.Boolean**| Whether the finished operation is still reported: `false` keeps its final record readable through  `GET api/2.0/files/fileops` until it has been read once, `true` drops the record as soon as the work is done.  It deletes nothing: a move takes the sources away in any case, and a copy always leaves them. | [optional] |
| **content** | **kotlin.Boolean**| What is taken from a listed folder: `false` moves or copies the folder itself, `true` takes only what it  contains, so its files and subfolders land in the destination and the folder is not recreated there. | [optional] |
| **toFillOut** | **kotlin.Boolean**| Marks every copied PDF form as a draft prepared for filling, which is how such a copy reports its filling  status in a virtual data room. Files that are not forms are left unaffected. | [optional] |

### Return type

[**CheckDestFolderWrapper**](CheckDestFolderWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val returnSingleOperation : kotlin.Boolean = false // kotlin.Boolean | Which operations the answer carries: `true` returns the operation this call started and nothing else, `false`  returns every operation of the same kind that the caller has running or unread. When nothing was queued, which  happens for an empty selection, `true` falls back to the full list.
val folderIds : kotlin.collections.List<kotlin.String> = [1, 2, 3] // kotlin.collections.List<kotlin.String> | The folders to move or copy, by id. A number addresses a folder stored in the portal itself, a string  addresses a folder on a connected third-party account, and both kinds may be sent in one list.
val fileIds : kotlin.collections.List<kotlin.String> = [1, 2, 3] // kotlin.collections.List<kotlin.String> | The files to move or copy, by id. A number addresses a file stored in the portal itself, a string addresses a  file on a connected third-party account, and both kinds may be sent in one list.
val destFolderId : kotlin.String = 1 // kotlin.String | The folder the items go to, by id — a number for a folder stored in the portal itself, a string for a folder  on a connected third-party account. Take it from a folder listing such as `GET api/2.0/files/@root`; the  caller has to be allowed to create items in it, and the id of a room addresses the root of that room.
val conflictResolveType : FileConflictResolveType =  // FileConflictResolveType | What happens to an item whose name is already taken in the destination folder: `skip` leaves it where it is,  `overwrite` replaces the entry at the destination, and `duplicate` places it beside that entry under a name  with a numeric suffix. `GET api/2.0/files/fileops/move` reports which items would clash.
val deleteAfter : kotlin.Boolean = false // kotlin.Boolean | Whether the finished operation is still reported: `false` keeps its final record readable through  `GET api/2.0/files/fileops` until it has been read once, `true` drops the record as soon as the work is done.  It deletes nothing: a move takes the sources away in any case, and a copy always leaves them.
val content : kotlin.Boolean = false // kotlin.Boolean | What is taken from a listed folder: `false` moves or copies the folder itself, `true` takes only what it  contains, so its files and subfolders land in the destination and the folder is not recreated there.
val toFillOut : kotlin.Boolean = false // kotlin.Boolean | Marks every copied PDF form as a draft prepared for filling, which is how such a copy reports its filling  status in a virtual data room. Files that are not forms are left unaffected.

launch(Dispatchers.IO) {
    val result : CheckDestFolderWrapper = webService.checkMoveOrCopyDestFolder(returnSingleOperation, folderIds, fileIds, destFolderId, conflictResolveType, deleteAfter, content, toFillOut)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="copyBatchItems"></a>
# **copyBatchItems**
> FileOperationArrayWrapper copyBatchItems (BatchRequestDto batchRequestDto)

Starts a background job that copies files and folders into `destFolderId`. With `content` true, the call copies  the content of each listed folder, not the folder. Requires the right to create content in the destination and  to copy every listed item. Other callers get 403. In a room, room managers and content creators can create  content. A room that forbids downloads denies copying to the Read role. Into an AI project, the right to chat  there is enough, and only files can be copied. Each copy is stored there as a new file, whatever  `conflictResolveType` says. A listed folder returns 403 there. A file that is neither a picture nor a document  with readable text returns 415. The call queues work. Repeat `GET  api/2.0/files/fileops` until `finished` is true. Its `files` and `folders` then name the copies. What a repeated  call does depends on `conflictResolveType`. With `Skip`, it skips clashing files, except encrypted files, rooms,  and copies into knowledge folders. With `Overwrite`, it adds a new version to each earlier copy of a file. With  `Duplicate`, it makes new copies under new names. The call returns the copy operations of the caller, including  the new one. An empty selection queues nothing and returns the existing operations. To find name clashes first,  use `GET api/2.0/files/fileops/move`. To check that the destination accepts the files, use `GET  api/2.0/files/fileops/checkdestfolder`. To move the items instead, use `PUT api/2.0/files/fileops/move`. The  call also returns 403 if the destination is inside a listed folder. A listed folder that would exceed a room or  user quota also returns 403. It also returns 403 if a file to overwrite is locked, open for editing, or not  editable by the caller. A file that is not a PDF form sent to a form-filling room also returns 403. A listed  file too large for a knowledge folder also returns 403. If the destination or a listed file or folder does not  exist, the call returns 404. The call returns 415 for a file format the portal does not accept for upload. It  also returns 415 for a format a knowledge folder cannot index. If a number in `folderIds` or `fileIds` is not a  32-bit integer, the call returns 400.  Raises the `folder.copied` webhook for every copied folder, and for its subfolders only within one storage. Raises the `room.copied` webhook for every listed room copied into its own section. Raises the `skillSet.copied` webhook instead for the copy of a skill set. Raises the `knowledgeBase.copied` webhook instead for the copy of a knowledge base. Raises the `file.copied` webhook for every copied file, and for files inside copied folders only within one storage.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/copy-batch-items/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **batchRequestDto** | [**BatchRequestDto**](BatchRequestDto.md)|  | [optional] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val batchRequestDto : BatchRequestDto =  // BatchRequestDto | 

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.copyBatchItems(batchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createUploadSession"></a>
# **createUploadSession**
> ChunkedUploadSessionResultWrapper createUploadSession (kotlin.Int folderId, SessionRequest sessionRequest)

Opens a chunked upload session for a file in the folder and returns it in a success envelope. This call is  deprecated. Use `POST api/2.0/files/{folderId}/session`, which returns the same session without the envelope.  No content is stored yet. Send the parts to `POST api/2.0/files/{folderId}/session/{sessionId}/upload`. Each  part is at most `chunkUploadSize` from `GET api/2.0/files/settings`. Then store the file with  `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. Requires the right to create content in the  folder. Other callers get 403. In a room, its owner, room managers, and content creators have it. A guest has  it there only as a content creator. In My documents, the owner and anyone with read and write access to the  folder have it. A section root, an archived room, and an AI agent root also return 403. In an AI project,  the right to chat in the project is required instead. The file is stored in the project itself, visible to its  uploader only. There, `relativePath` returns 403. A file that is neither a picture nor a document with  readable text returns 400. The call changes data. A repeated call opens another session. It creates the folders of `relativePath` that do not exist  yet. If the folder has a file with this name, `createNewIfExist` true stores a copy with a numeric suffix. With  false, the upload adds a new version to that file if the caller can edit it. A guest never adds a version this  way. A session expires 12 hours after it opens or gets its last part. A missing folder returns 404. The call  returns 400 for a negative `fileSize`. In a private room, it also returns 400 if the name is not a lowercase  UUID with an optional extension. The call returns 402 if `fileSize` is over the limit for chunked uploads or  for a knowledge folder. It returns 403 if a private room gets a file without `encrypted`, or a knowledge folder  gets an unsupported format. It also returns 403 for a `relativePath` into a knowledge folder or an  instructions room. If the installation does not allow uploads with this extension, the call returns 415.  If the folder is in a full Google Drive or OneDrive storage, the call returns 400. This holds for a  `fileSize` of `chunkUploadSize` or more. Box, Dropbox and WebDAV storages refuse later, when the file is  stored. The user has to free up space there first.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-upload-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not. | |
| **sessionRequest** | [**SessionRequest**](SessionRequest.md)| The file the session is opened for, and how a clash with an existing name is settled. | |

### Return type

[**ChunkedUploadSessionResultWrapper**](ChunkedUploadSessionResultWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
val sessionRequest : SessionRequest =  // SessionRequest | The file the session is opened for, and how a clash with an existing name is settled.

launch(Dispatchers.IO) {
    val result : ChunkedUploadSessionResultWrapper = webService.createUploadSession(folderId, sessionRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createUploadSession-thirdparty"></a>
# **createUploadSession** (third-party storage)
> ThirdPartyChunkedUploadSessionResultWrapper createUploadSession (kotlin.String folderId, SessionRequest sessionRequest)

Opens a chunked upload session for a file in the folder and returns it in a success envelope. This call is  deprecated. Use `POST api/2.0/files/{folderId}/session`, which returns the same session without the envelope.  No content is stored yet. Send the parts to `POST api/2.0/files/{folderId}/session/{sessionId}/upload`. Each  part is at most `chunkUploadSize` from `GET api/2.0/files/settings`. Then store the file with  `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. Requires the right to create content in the  folder. Other callers get 403. In a room, its owner, room managers, and content creators have it. A guest has  it there only as a content creator. In My documents, the owner and anyone with read and write access to the  folder have it. A section root, an archived room, and an AI agent root also return 403. In an AI project,  the right to chat in the project is required instead. The file is stored in the project itself, visible to its  uploader only. There, `relativePath` returns 403. A file that is neither a picture nor a document with  readable text returns 400. The call changes data. A repeated call opens another session. It creates the folders of `relativePath` that do not exist  yet. If the folder has a file with this name, `createNewIfExist` true stores a copy with a numeric suffix. With  false, the upload adds a new version to that file if the caller can edit it. A guest never adds a version this  way. A session expires 12 hours after it opens or gets its last part. A missing folder returns 404. The call  returns 400 for a negative `fileSize`. In a private room, it also returns 400 if the name is not a lowercase  UUID with an optional extension. The call returns 402 if `fileSize` is over the limit for chunked uploads or  for a knowledge folder. It returns 403 if a private room gets a file without `encrypted`, or a knowledge folder  gets an unsupported format. It also returns 403 for a `relativePath` into a knowledge folder or an  instructions room. If the installation does not allow uploads with this extension, the call returns 415.  If the folder is in a full Google Drive or OneDrive storage, the call returns 400. This holds for a  `fileSize` of `chunkUploadSize` or more. Box, Dropbox and WebDAV storages refuse later, when the file is  stored. The user has to free up space there first.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-upload-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not. | |
| **sessionRequest** | [**SessionRequest**](SessionRequest.md)| The file the session is opened for, and how a clash with an existing name is settled. | |

### Return type

[**ThirdPartyChunkedUploadSessionResultWrapper**](ThirdPartyChunkedUploadSessionResultWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
val sessionRequest : SessionRequest =  // SessionRequest | The file the session is opened for, and how a clash with an existing name is settled.

launch(Dispatchers.IO) {
    val result : ThirdPartyChunkedUploadSessionResultWrapper = webService.createUploadSession(folderId, sessionRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createUploadSessionInFolder"></a>
# **createUploadSessionInFolder**
> ChunkedUploadSessionWrapper createUploadSessionInFolder (kotlin.Int folderId, SessionRequest sessionRequest)

Opens a chunked upload session for a file in the folder and returns it. If `fileSize` is below  `chunkUploadSize` from `GET api/2.0/files/settings`, send the whole file in one  `POST api/2.0/files/{folderId}/session/{sessionId}`. That call stores the file and returns 201. For a larger  file, send the parts to `POST api/2.0/files/{folderId}/session/{sessionId}/upload`. Then store the file with  `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. Requires the right to create content in the  folder. Other callers get 403. In a room, its owner, room managers, and content creators have it. A guest has  it there only as a content creator. In My documents, the owner and anyone with read and write access to the  folder have it. A section root, an archived room, and an AI agent root also return 403. In an AI project,  the right to chat in the project is required instead. The file is stored in the project itself, visible to its  uploader only. There, `relativePath` returns 403. A file that is neither a picture nor a document with  readable text returns 400. The call changes data. A repeated call opens another session. It creates the folders of `relativePath` that do not exist  yet. If the folder has a file with this name, `createNewIfExist` true stores a copy with a numeric suffix. With  false, the upload adds a new version to that file if the caller can edit it. A guest never adds a version this  way. A session expires 12 hours after it opens or gets its last part. A missing folder returns 404. The call  returns 400 for a negative `fileSize`. In a private room, it also returns 400 if the name is not a lowercase  UUID with an optional extension. The call returns 402 if `fileSize` is over the limit for chunked uploads or  for a knowledge folder. It returns 403 if a private room gets a file without `encrypted`, or a knowledge folder  gets an unsupported format. It also returns 403 for a `relativePath` into a knowledge folder or an  instructions room. If the installation does not allow uploads with this extension, the call returns 415.  If the folder is in a full Google Drive or OneDrive storage, the call returns 400. This holds for a  `fileSize` of `chunkUploadSize` or more. Box, Dropbox and WebDAV storages refuse later, when the file is  stored. The user has to free up space there first.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-upload-session-in-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not. | |
| **sessionRequest** | [**SessionRequest**](SessionRequest.md)| The file the session is opened for, and how a clash with an existing name is settled. | |

### Return type

[**ChunkedUploadSessionWrapper**](ChunkedUploadSessionWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
val sessionRequest : SessionRequest =  // SessionRequest | The file the session is opened for, and how a clash with an existing name is settled.

launch(Dispatchers.IO) {
    val result : ChunkedUploadSessionWrapper = webService.createUploadSessionInFolder(folderId, sessionRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createUploadSessionInFolder-thirdparty"></a>
# **createUploadSessionInFolder** (third-party storage)
> ThirdPartyChunkedUploadSessionWrapper createUploadSessionInFolder (kotlin.String folderId, SessionRequest sessionRequest)

Opens a chunked upload session for a file in the folder and returns it. If `fileSize` is below  `chunkUploadSize` from `GET api/2.0/files/settings`, send the whole file in one  `POST api/2.0/files/{folderId}/session/{sessionId}`. That call stores the file and returns 201. For a larger  file, send the parts to `POST api/2.0/files/{folderId}/session/{sessionId}/upload`. Then store the file with  `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. Requires the right to create content in the  folder. Other callers get 403. In a room, its owner, room managers, and content creators have it. A guest has  it there only as a content creator. In My documents, the owner and anyone with read and write access to the  folder have it. A section root, an archived room, and an AI agent root also return 403. In an AI project,  the right to chat in the project is required instead. The file is stored in the project itself, visible to its  uploader only. There, `relativePath` returns 403. A file that is neither a picture nor a document with  readable text returns 400. The call changes data. A repeated call opens another session. It creates the folders of `relativePath` that do not exist  yet. If the folder has a file with this name, `createNewIfExist` true stores a copy with a numeric suffix. With  false, the upload adds a new version to that file if the caller can edit it. A guest never adds a version this  way. A session expires 12 hours after it opens or gets its last part. A missing folder returns 404. The call  returns 400 for a negative `fileSize`. In a private room, it also returns 400 if the name is not a lowercase  UUID with an optional extension. The call returns 402 if `fileSize` is over the limit for chunked uploads or  for a knowledge folder. It returns 403 if a private room gets a file without `encrypted`, or a knowledge folder  gets an unsupported format. It also returns 403 for a `relativePath` into a knowledge folder or an  instructions room. If the installation does not allow uploads with this extension, the call returns 415.  If the folder is in a full Google Drive or OneDrive storage, the call returns 400. This holds for a  `fileSize` of `chunkUploadSize` or more. Box, Dropbox and WebDAV storages refuse later, when the file is  stored. The user has to free up space there first.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-upload-session-in-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not. | |
| **sessionRequest** | [**SessionRequest**](SessionRequest.md)| The file the session is opened for, and how a clash with an existing name is settled. | |

### Return type

[**ThirdPartyChunkedUploadSessionWrapper**](ThirdPartyChunkedUploadSessionWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
val sessionRequest : SessionRequest =  // SessionRequest | The file the session is opened for, and how a clash with an existing name is settled.

launch(Dispatchers.IO) {
    val result : ThirdPartyChunkedUploadSessionWrapper = webService.createUploadSessionInFolder(folderId, sessionRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteBatchItems"></a>
# **deleteBatchItems**
> FileOperationArrayWrapper deleteBatchItems (DeleteBatchRequestDto deleteBatchRequestDto)

Starts a background job that deletes files and folders. With `immediately` false, the call moves them to the  Trash of the caller. With `immediately` true, it deletes them for good. It always deletes for good the items in  the Trash, in a private room, or on a third-party storage. The call deletes a folder with all its content.  Requires the right to delete each listed item. Other callers get 403. In a room, a room manager can delete any  item, and a content creator only their own. The call queues work, and a deletion for good cannot be undone.  Repeat `GET api/2.0/files/fileops` until `finished` is true. A failure on one item shows in `error`, not as a  status code. Do not repeat the call. A repeat deletes for good the items that the first call moved to the Trash.  It moves the items restored in the meantime to the Trash again. After a deletion for good, a repeated call  returns 404. The call returns the delete operations of the caller, including the new one. An empty selection  queues nothing and returns the existing operations. To empty the Trash, use `PUT  api/2.0/files/fileops/emptytrash`. The call also returns 403 if an item is locked by another user or open for  editing. It also returns 403 for a room when `immediately` is false. If a listed file or folder does not exist,  the call returns 404. If a number in `folderIds` or `fileIds` is not a 32-bit integer, the call returns 400.  Raises the `folder.trashed` webhook for every listed folder moved to the trash, not for the folders inside it. Raises the `folder.deleted` webhook instead for a listed folder deleted for good, not moved to the trash. Raises the `room.deleted` webhook for every listed room. Raises the `agent.deleted` webhook instead for a listed AI agent. Raises the `skillSet.deleted` webhook instead for a listed skill set. Raises the `knowledgeBase.deleted` webhook instead for a listed knowledge base. Raises the `file.trashed` webhook for every listed file moved to the trash, not for the files inside listed folders. Raises the `file.deleted` webhook instead for a listed file deleted for good, not moved to the trash.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-batch-items/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **deleteBatchRequestDto** | [**DeleteBatchRequestDto**](DeleteBatchRequestDto.md)|  | [optional] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val deleteBatchRequestDto : DeleteBatchRequestDto =  // DeleteBatchRequestDto | 

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.deleteBatchItems(deleteBatchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteFavoritesFromBody"></a>
# **deleteFavoritesFromBody**
> BooleanWrapper deleteFavoritesFromBody (BaseBatchRequestDto baseBatchRequestDto)

Deletes the favorite marks of the calling account from files and folders. The entries themselves stay  unchanged and no longer appear in `GET api/2.0/files/@favorites`. Marks of other users stay. Any signed-in  user can call it. The call skips items without read access. The call changes data. You can repeat it with the  same body. It returns `true` even when it deletes nothing. The call reads only `fileIds` and `folderIds` from  the body. The route also accepts them as repeated query parameters, but only in a request without a body. To  delete the entries themselves, use `PUT api/2.0/files/fileops/delete`. To mark entries again, use  `POST api/2.0/files/favorites`. A numeric id that is not a 32-bit integer returns 400. If a string id points to  a storage account that is not connected, the call also returns 400. If it names an unknown storage type, the  call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-favorites-from-body/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **baseBatchRequestDto** | [**BaseBatchRequestDto**](BaseBatchRequestDto.md)|  | [optional] |

### Return type

[**BooleanWrapper**](BooleanWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val baseBatchRequestDto : BaseBatchRequestDto =  // BaseBatchRequestDto | 

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.deleteFavoritesFromBody(baseBatchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteFileVersions"></a>
# **deleteFileVersions**
> FileOperationArrayWrapper deleteFileVersions (DeleteVersionBatchRequestDto deleteVersionBatchRequestDto)

Starts a background job that deletes versions from the history of one file. The file stays with its other  versions. An empty `versions` list deletes the whole file instead. Requires the right to delete the file.  Other callers get 403. A DocSpace admin also gets 403 for a file in the personal documents of another user.  The call queues work, and deleted versions cannot be restored. Repeat `GET api/2.0/files/fileops` until  `finished` is true. A failure during the job shows in `error`, not as a status code. The call skips version  numbers that do not exist, so you can repeat it. The call returns the delete operations of the caller,  including the new one. To delete the file itself, use `PUT api/2.0/files/fileops/delete`. The call also  returns 403 if `versions` includes the current version. It also returns 403 if the file is locked, open for  editing, in an archived room, or in the Trash. If the file does not exist, the call returns 404. The call  returns 400 if the body cannot be read or has no `fileId` or `versions`.  Raises the `file.updated` webhook once for every removed version. Raises the `file.deleted` webhook instead when `versions` is empty, which deletes the whole file for good.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-file-versions/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **deleteVersionBatchRequestDto** | [**DeleteVersionBatchRequestDto**](DeleteVersionBatchRequestDto.md)|  | [optional] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val deleteVersionBatchRequestDto : DeleteVersionBatchRequestDto =  // DeleteVersionBatchRequestDto | 

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.deleteFileVersions(deleteVersionBatchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="duplicateBatchItems"></a>
# **duplicateBatchItems**
> FileOperationArrayWrapper duplicateBatchItems (DuplicateRequestDto duplicateRequestDto)

Starts a background job that copies each listed file and folder into the folder that holds it. A copy gets the  name of the original with a number added. The call copies a folder with its content. Requires the right to  create content in the folder that holds each item. Other callers get 403. In a room, a member with the Editing  or Read role also gets 403. The call queues work. Repeat `GET api/2.0/files/fileops` until `finished` is true.  Do not repeat the call. Each call adds one more copy of every item. The call returns the duplicate operations  of the caller, including the new one. An empty selection queues nothing and returns the existing operations.  To copy items to another folder, use `PUT api/2.0/files/fileops/copy`. The call also returns 403 for an item  in an archived room or in the Trash. If a listed file or folder does not exist, the call returns 404. The call  returns 415 for a file format the portal does not accept for upload. If a number in `folderIds` or `fileIds` is  not a 32-bit integer, the call returns 400.  Raises the `folder.copied` webhook for every duplicated folder, the folders inside it included. Raises the `room.copied` webhook for every listed room. Raises the `skillSet.copied` webhook instead for the copy of a skill set. Raises the `knowledgeBase.copied` webhook instead for the copy of a knowledge base. Raises the `file.copied` webhook for every duplicated file, including the files inside duplicated folders and rooms.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/duplicate-batch-items/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **duplicateRequestDto** | [**DuplicateRequestDto**](DuplicateRequestDto.md)|  | [optional] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val duplicateRequestDto : DuplicateRequestDto =  // DuplicateRequestDto | 

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.duplicateBatchItems(duplicateRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="emptyTrash"></a>
# **emptyTrash**
> FileOperationArrayWrapper emptyTrash (kotlin.Boolean single, kotlin.collections.List<kotlin.Int> folderType)

Starts a background job that deletes for good the content of the Trash of the caller. With `folderType`, the  call deletes only the items that came from sections or rooms of those types. Without it, the call empties the  whole Trash. Any signed-in user can call it. The call queues work, and the deletion cannot be undone. Repeat  `GET api/2.0/files/fileops` until `finished` is true. You can repeat the call. A repeat while a job of this  call still runs can show `error` for the items that job deleted. On an empty Trash, the call queues nothing and  returns the existing operations. The call returns the delete operations of the caller, including the new one.  To move items to the Trash, use `PUT api/2.0/files/fileops/delete`. If `folderType` is not a folder type, the  call returns 400.  Raises the `folder.deleted` webhook for every folder lying directly in the trash. Raises the `file.deleted` webhook for each file directly in the trash, not for the files inside trashed folders.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/empty-trash/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **single** | **kotlin.Boolean**| Which operations the answer carries: `true` returns the operation this call started and nothing else, `false`  returns every delete operation that the caller has running or unread. | [optional] |
| **folderType** | [**kotlin.collections.List&lt;kotlin.Int&gt;**](kotlin.Int.md)| Limits the sweep to the items whose original location was inside a section or a room of one of the named  types, leaving the rest of the Trash untouched; without the parameter the whole Trash is emptied. `5` covers  what was deleted from personal documents, `14` what was deleted from rooms. | [optional] [enum: 0, 1, 2, 3, 5, 6, 8, 10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val single : kotlin.Boolean = false // kotlin.Boolean | Which operations the answer carries: `true` returns the operation this call started and nothing else, `false`  returns every delete operation that the caller has running or unread.
val folderType : kotlin.collections.List<kotlin.Int> = [5] // kotlin.collections.List<kotlin.Int> | Limits the sweep to the items whose original location was inside a section or a room of one of the named  types, leaving the rest of the Trash untouched; without the parameter the whole Trash is emptied. `5` covers  what was deleted from personal documents, `14` what was deleted from rooms.

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.emptyTrash(single, folderType)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="finalizeSession"></a>
# **finalizeSession**
> UploadSessionResponseWrapper finalizeSession (kotlin.Int folderId, kotlin.String sessionId)

Stores the file of a chunked upload session from its parts and closes the session. A session from  `POST api/2.0/files/file/{fileId}/edit_session` replaces the content of that file and keeps its version. A  session for a folder creates a file, or adds a new version to the file with the same name. A PDF form loses  its form-filling state. Only the user who opened the session can call it. Other callers get 403. The call  returns 201 with the file. It changes data and deletes the session with its parts. A repeated call returns 404. If the parts do not  add up to the size of the session, the call returns 400. Then send the missing parts and repeat the call. It  returns 402 if the file is over a quota or size limit. A missing, finalized, or expired session returns 404. If the file is not a PDF and the room is a form-filling room, the call returns 403.  If the target folder is in a full Box, Dropbox or WebDAV storage, the call returns 400. The user has to free up  space there first.  Raises the `file.uploaded` webhook without `file.created`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/finalize-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id. | |
| **sessionId** | **kotlin.String**| The session to assemble, as returned in `id` when it was created: a 32-character hexadecimal string that  identifies the session on its own. | |

### Return type

[**UploadSessionResponseWrapper**](UploadSessionResponseWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id.
val sessionId : kotlin.String = 9f1c7a2b4d3e4f5a8b6c0d1e2f3a4b5c // kotlin.String | The session to assemble, as returned in `id` when it was created: a 32-character hexadecimal string that  identifies the session on its own.

launch(Dispatchers.IO) {
    val result : UploadSessionResponseWrapper = webService.finalizeSession(folderId, sessionId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="finalizeSession-thirdparty"></a>
# **finalizeSession** (third-party storage)
> ThirdPartyUploadSessionResponseWrapper finalizeSession (kotlin.String folderId, kotlin.String sessionId)

Stores the file of a chunked upload session from its parts and closes the session. A session from  `POST api/2.0/files/file/{fileId}/edit_session` replaces the content of that file and keeps its version. A  session for a folder creates a file, or adds a new version to the file with the same name. A PDF form loses  its form-filling state. Only the user who opened the session can call it. Other callers get 403. The call  returns 201 with the file. It changes data and deletes the session with its parts. A repeated call returns 404. If the parts do not  add up to the size of the session, the call returns 400. Then send the missing parts and repeat the call. It  returns 402 if the file is over a quota or size limit. A missing, finalized, or expired session returns 404. If the file is not a PDF and the room is a form-filling room, the call returns 403.  If the target folder is in a full Box, Dropbox or WebDAV storage, the call returns 400. The user has to free up  space there first.  Raises the `file.uploaded` webhook without `file.created`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/finalize-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id. | |
| **sessionId** | **kotlin.String**| The session to assemble, as returned in `id` when it was created: a 32-character hexadecimal string that  identifies the session on its own. | |

### Return type

[**ThirdPartyUploadSessionResponseWrapper**](ThirdPartyUploadSessionResponseWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id.
val sessionId : kotlin.String = 9f1c7a2b4d3e4f5a8b6c0d1e2f3a4b5c // kotlin.String | The session to assemble, as returned in `id` when it was created: a 32-character hexadecimal string that  identifies the session on its own.

launch(Dispatchers.IO) {
    val result : ThirdPartyUploadSessionResponseWrapper = webService.finalizeSession(folderId, sessionId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getOperationStatuses"></a>
# **getOperationStatuses**
> FileOperationArrayWrapper getOperationStatuses (kotlin.String id)

Returns the background file operations of the caller that still run or have an unread result. The list starts  with duplications, then moves and copies, deletions, downloads, mark-as-read jobs, and builder runs. Anyone  can call it without signing in. Each caller sees only their own operations. An anonymous caller sees the  operations of their external link session. This is the call to poll. Repeat it until `finished` is true. A  finished operation appears in one answer only, here or in the answer of the call that started it. So an empty  list means nothing is left to report, not that the work failed. An unknown `id` returns an empty list. To read  one kind of operation, use `GET api/2.0/files/fileops/{operationType}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-operation-statuses/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The operation to report on, as returned in `id` when it was started; without it every operation of the caller  is reported. An id that is not among the caller's operations gives an empty answer rather than an error. | [optional] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val id : kotlin.String = b2f3e9a4-7c15-4d8e-9f60-3a1c5e7d0b42 // kotlin.String | The operation to report on, as returned in `id` when it was started; without it every operation of the caller  is reported. An id that is not among the caller's operations gives an empty answer rather than an error.

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.getOperationStatuses(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getOperationStatusesByType"></a>
# **getOperationStatusesByType**
> FileOperationArrayWrapper getOperationStatusesByType (FileOperationType operationType, kotlin.String id)

Returns the background file operations of the caller of one kind, named by `operationType`. Anyone can call it  without signing in. Each caller sees only their own operations. As in `GET api/2.0/files/fileops`, a finished  operation appears in one answer and then leaves the list. A kind without a queue of its own, such as an import  or a conversion, returns an empty list. To read moves, use `GET api/2.0/files/fileops` and pick the move  records. The path `api/2.0/files/fileops/move` belongs to another operation. If `operationType` is not a known  kind, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-operation-statuses-by-type/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **operationType** | [**FileOperationType**](.md)| The kind of operation the answer is limited to. Only the kinds that have a queue of their own ever carry  records — a copy, a deletion, a download, a mark-as-read and a duplication — and moves cannot be read through  this route at all, because its address belongs to another operation. | [enum: 0, 1, 2, 3, 4, 5, 6, 7, 8] |
| **id** | **kotlin.String**| The operation to report on, as returned in `id` when it was started; without it every operation of the caller  is reported. An id that is not among the caller's operations gives an empty answer rather than an error. | [optional] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val operationType : FileOperationType = 2 // FileOperationType | The kind of operation the answer is limited to. Only the kinds that have a queue of their own ever carry  records — a copy, a deletion, a download, a mark-as-read and a duplication — and moves cannot be read through  this route at all, because its address belongs to another operation.
val id : kotlin.String = b2f3e9a4-7c15-4d8e-9f60-3a1c5e7d0b42 // kotlin.String | The operation to report on, as returned in `id` when it was started; without it every operation of the caller  is reported. An id that is not among the caller's operations gives an empty answer rather than an error.

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.getOperationStatusesByType(operationType, id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="markAsRead"></a>
# **markAsRead**
> FileOperationArrayWrapper markAsRead (BaseBatchRequestDto baseBatchRequestDto)

Starts a background job that clears the new-item badges of files and folders for the caller. Marking a folder  also clears the badges of its content. Other members keep their badges. Any signed-in user can call it. The  call skips the items the caller cannot read and the ids that do not exist, without an error. The call queues  work. Repeat `GET api/2.0/files/fileops` until `finished` is true. You can repeat it with the same body. The  call returns the mark-as-read operations of the caller, including the new one. An empty selection queues  nothing and returns the existing operations. To see new items, use `GET api/2.0/files/{folderId}/news` for a  folder or `GET api/2.0/files/rooms/news` for rooms. If a number in `folderIds` or `fileIds` is not a 32-bit  integer, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/mark-as-read/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **baseBatchRequestDto** | [**BaseBatchRequestDto**](BaseBatchRequestDto.md)|  | [optional] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val baseBatchRequestDto : BaseBatchRequestDto =  // BaseBatchRequestDto | 

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.markAsRead(baseBatchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="moveBatchItems"></a>
# **moveBatchItems**
> FileOperationArrayWrapper moveBatchItems (BatchRequestDto batchRequestDto)

Starts a background job that moves files and folders into `destFolderId`. With `content` true, the call moves  the content of each listed folder, not the folder. Requires the right to create content in the destination and  to remove the items from their source. Other callers get 403. In a room, room managers and content creators  have the right to create content. In a room, a content creator can move only the items they created. The call  queues work. Repeat `GET api/2.0/files/fileops` until `finished` is true. What a repeated call does depends on  `conflictResolveType`. With `Skip`, it changes nothing. With `Overwrite`, it adds to each listed file a new  version of itself. With `Duplicate`, it gives each listed folder a new name and a new id. The call returns the  move operations of the caller, including the new one. An empty selection queues nothing and returns the  existing operations. A room can move only between the Rooms section and the archive. Moving into an AI project  returns 403. To archive a room, use  `PUT api/2.0/files/rooms/{id}/archive`. To find name clashes first, use `GET api/2.0/files/fileops/move`. To  check that the destination accepts the files, use `GET api/2.0/files/fileops/checkdestfolder`. To keep the  originals, use `PUT api/2.0/files/fileops/copy`. The call also returns 403 if the destination is inside a  listed folder. A listed folder that would exceed a room or user quota also returns 403. It also returns 403 if  a listed file is locked or open for editing. A file open for editing inside a listed folder also returns 403.  A file to overwrite that is locked, open for editing, or not editable by the caller also returns 403. A file  that is not a PDF form sent to a form-filling room also returns 403. A folder or several files moved into a  form-filling room from outside also return 403. A listed file too large for a knowledge folder also returns  403. If the destination or a listed file or folder does not exist, the call returns 404. The call returns 415  for a file format the portal does not accept for upload. It also returns 415 for a format a knowledge folder  cannot index. If a number in `folderIds` or `fileIds` is not a 32-bit integer, the call returns 400.  Raises the `folder.moved` webhook for each listed folder, and for subfolders of a merged folder. Raises the `folder.copied` webhook instead for a listed folder merged into an existing one. Raises the `folder.restored` webhook instead for a folder moved out of the trash. Raises the `room.archived` webhook for every listed room moved to the archive. Raises the `room.restored` webhook for every listed room moved out of the archive. Raises the `file.moved` webhook for each listed file, and for files of merged folders. Raises the `file.restored` webhook instead for a file moved out of the trash.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/move-batch-items/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **batchRequestDto** | [**BatchRequestDto**](BatchRequestDto.md)|  | [optional] |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val batchRequestDto : BatchRequestDto =  // BatchRequestDto | 

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.moveBatchItems(batchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="startFileConversion"></a>
# **startFileConversion**
> ConversationResultArrayWrapper startFileConversion (kotlin.Int fileId, CheckConversionRequestDto checkConversionRequestDto)

Starts the conversion of a file into an editable format and returns the conversion entry to poll. You can omit  the whole body. If `outputType` is empty, the call uses the default format for the type of the file. With  `createNewIfExist=true`, the call creates a new file beside the source. With `false`, the default, it replaces  the converted file that already exists. With `sync=true`, the call converts within the request and returns the  finished result. Use it only for small documents. Requires the right to convert the file, which a room manager  and a content creator have. Other callers get 403. Without `sync`, the call queues work. While a queued  conversion runs, a repeated call without `sync` queues nothing. Otherwise, each call converts the file again.  After this call, repeat `GET api/2.0/files/file/{fileId}/checkconversion` until `progress` is 100. Then read the  converted file from `file`. If the format needs no conversion, the call queues nothing and returns the current  status. For a file that needs conversion, an `outputType` it cannot convert to returns 400. To save a PDF copy  in another folder, use `POST api/2.0/files/file/{id}/saveaspdf`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/start-file-conversion/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file to convert. | |
| **checkConversionRequestDto** | [**CheckConversionRequestDto**](CheckConversionRequestDto.md)| The parameters of the conversion. The whole body may be omitted, in which case the defaults of the portal  apply. | [optional] |

### Return type

[**ConversationResultArrayWrapper**](ConversationResultArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val fileId : kotlin.Int = 1 // kotlin.Int | The file to convert.
val checkConversionRequestDto : CheckConversionRequestDto =  // CheckConversionRequestDto | The parameters of the conversion. The whole body may be omitted, in which case the defaults of the portal  apply.

launch(Dispatchers.IO) {
    val result : ConversationResultArrayWrapper = webService.startFileConversion(fileId, checkConversionRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="startFileConversion-thirdparty"></a>
# **startFileConversion** (third-party storage)
> ConversationResultArrayWrapper startFileConversion (kotlin.String fileId, ThirdPartyCheckConversionRequestDto thirdPartyCheckConversionRequestDto)

Starts the conversion of a file into an editable format and returns the conversion entry to poll. You can omit  the whole body. If `outputType` is empty, the call uses the default format for the type of the file. With  `createNewIfExist=true`, the call creates a new file beside the source. With `false`, the default, it replaces  the converted file that already exists. With `sync=true`, the call converts within the request and returns the  finished result. Use it only for small documents. Requires the right to convert the file, which a room manager  and a content creator have. Other callers get 403. Without `sync`, the call queues work. While a queued  conversion runs, a repeated call without `sync` queues nothing. Otherwise, each call converts the file again.  After this call, repeat `GET api/2.0/files/file/{fileId}/checkconversion` until `progress` is 100. Then read the  converted file from `file`. If the format needs no conversion, the call queues nothing and returns the current  status. For a file that needs conversion, an `outputType` it cannot convert to returns 400. To save a PDF copy  in another folder, use `POST api/2.0/files/file/{id}/saveaspdf`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/start-file-conversion/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.String**| The file to convert. | |
| **thirdPartyCheckConversionRequestDto** | [**ThirdPartyCheckConversionRequestDto**](ThirdPartyCheckConversionRequestDto.md)| The parameters of the conversion. The whole body may be omitted, in which case the defaults of the portal  apply. | [optional] |

### Return type

[**ConversationResultArrayWrapper**](ConversationResultArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val fileId : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The file to convert.
val thirdPartyCheckConversionRequestDto : ThirdPartyCheckConversionRequestDto =  // ThirdPartyCheckConversionRequestDto | The parameters of the conversion. The whole body may be omitted, in which case the defaults of the portal  apply.

launch(Dispatchers.IO) {
    val result : ConversationResultArrayWrapper = webService.startFileConversion(fileId, thirdPartyCheckConversionRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="terminateTasks"></a>
# **terminateTasks**
> FileOperationArrayWrapper terminateTasks (kotlin.String id)

Cancels a background file operation of the caller and returns the operations that are left. Without `id`, the  call cancels every running operation of the caller. Anyone can call it without signing in. A caller can cancel  only their own operations. An anonymous caller reaches only the operations of their external link session. The  call stops the job but does not undo it. Items already copied, moved, or deleted stay that way. You can repeat  the call. An unknown `id` cancels nothing and is not an error. The answer is usually empty. After the job  stops, `GET api/2.0/files/fileops` lists it once, finished, with the status `Canceled`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-tasks/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The operation to cancel, as returned in `id` when it was started. A call that leaves the route segment out  cancels every operation of the caller, and an id that is not among their operations cancels nothing without  being an error. | |

### Return type

[**FileOperationArrayWrapper**](FileOperationArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val id : kotlin.String = b2f3e9a4-7c15-4d8e-9f60-3a1c5e7d0b42 // kotlin.String | The operation to cancel, as returned in `id` when it was started. A call that leaves the route segment out  cancels every operation of the caller, and an id that is not among their operations cancels nothing without  being an error.

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.terminateTasks(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="updateFileComment"></a>
# **updateFileComment**
> StringWrapper updateFileComment (kotlin.Int fileId, UpdateCommentRequest updateCommentRequest)

Changes the comment of one version of a file and returns the stored comment. An empty comment clears it.  Requires the right to change the version history, which a room manager and a content creator have. Other  callers get 403, including an editor of another user's file. The call changes data, and you can repeat it with  the same body. If the version does not exist, the call returns 400. If no file has this id, the call  returns 404. A file that another user locked or a file in the trash also returns 403. An encrypted file of a  private room returns 403 for every caller. To read the comments of all versions, use  `GET api/2.0/files/file/{fileId}/edit/history`.  Raises the `file.updated` webhook.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-file-comment/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file whose version comment is replaced. | |
| **updateCommentRequest** | [**UpdateCommentRequest**](UpdateCommentRequest.md)| The version and the comment to store on it. | |

### Return type

[**StringWrapper**](StringWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val fileId : kotlin.Int = 1 // kotlin.Int | The file whose version comment is replaced.
val updateCommentRequest : UpdateCommentRequest =  // UpdateCommentRequest | The version and the comment to store on it.

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.updateFileComment(fileId, updateCommentRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateFileComment-thirdparty"></a>
# **updateFileComment** (third-party storage)
> StringWrapper updateFileComment (kotlin.String fileId, UpdateCommentRequest updateCommentRequest)

Changes the comment of one version of a file and returns the stored comment. An empty comment clears it.  Requires the right to change the version history, which a room manager and a content creator have. Other  callers get 403, including an editor of another user's file. The call changes data, and you can repeat it with  the same body. If the version does not exist, the call returns 400. If no file has this id, the call  returns 404. A file that another user locked or a file in the trash also returns 403. An encrypted file of a  private room returns 403 for every caller. To read the comments of all versions, use  `GET api/2.0/files/file/{fileId}/edit/history`.  Raises the `file.updated` webhook.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-file-comment/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.String**| The file whose version comment is replaced. | |
| **updateCommentRequest** | [**UpdateCommentRequest**](UpdateCommentRequest.md)| The version and the comment to store on it. | |

### Return type

[**StringWrapper**](StringWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val fileId : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The file whose version comment is replaced.
val updateCommentRequest : UpdateCommentRequest =  // UpdateCommentRequest | The version and the comment to store on it.

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.updateFileComment(fileId, updateCommentRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="uploadAsyncSession"></a>
# **uploadAsyncSession**
> ChunkedUploadSessionWrapper uploadAsyncSession (kotlin.Int folderId, kotlin.String sessionId, kotlin.Int chunkNumber, java.io.File file)

Uploads one part of a file to a chunked upload session under the number in `chunkNumber`. The session keeps  parts by number. So you can resend a failed part with the same number. Without `chunkNumber`, the call numbers  parts in the order they arrive. Split the file into parts of at most `chunkUploadSize` from  `GET api/2.0/files/settings`. Only the user who opened the session can call it. Other callers get 403. The  call ignores the folder in the path. It changes data. With `chunkNumber`, a repeated part replaces the part with that number. Without  it, the session stores a repeated part as the next part. Then the file has that part twice, or the session  never stores the file. The call returns the session, not the file. After the last part, store the file with  `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. A session below `chunkUploadSize` stores the file  on this call but still needs that call. In such a session, each repeated call stores the file again and adds a  version. A session from `POST api/2.0/files/file/{fileId}/edit_session` keeps the version instead. To store the  file with the last part, use `POST api/2.0/files/{folderId}/session/{sessionId}`. The call returns 400 if the  request has no `File` part, or `chunkNumber` is below 1. It returns 402 if the part is over `chunkUploadSize`,  or the file is over a quota or size limit. If the session does not exist, is finalized, or has expired, the  call returns 404. If the file is not a PDF and the room is a form-filling room, the call returns 403.  If the target folder is in a full connected storage other than SharePoint, the call can return 400.  The user has to free up space there first.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-async-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id. | |
| **sessionId** | **kotlin.String**| The session this part belongs to, as returned in `id` when it was created; a 32-character hexadecimal string. | |
| **chunkNumber** | **kotlin.Int**| The position of this part in the file, counted from 1. Sending the same number again replaces that part  instead of adding one, which is how a failed part is retried; leaving the number out makes the server count  the parts itself. | [optional] |
| **file** | **java.io.File**| The part of the file to store, sent as the multipart field of the same name. It is kept under the number given  beside it, and a part larger than the portal chunk size is refused. | [optional] |

### Return type

[**ChunkedUploadSessionWrapper**](ChunkedUploadSessionWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id.
val sessionId : kotlin.String = 9f1c7a2b4d3e4f5a8b6c0d1e2f3a4b5c // kotlin.String | The session this part belongs to, as returned in `id` when it was created; a 32-character hexadecimal string.
val chunkNumber : kotlin.Int = 1 // kotlin.Int | The position of this part in the file, counted from 1. Sending the same number again replaces that part  instead of adding one, which is how a failed part is retried; leaving the number out makes the server count  the parts itself.
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The part of the file to store, sent as the multipart field of the same name. It is kept under the number given  beside it, and a part larger than the portal chunk size is refused.

launch(Dispatchers.IO) {
    val result : ChunkedUploadSessionWrapper = webService.uploadAsyncSession(folderId, sessionId, chunkNumber, file)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json


<a id="uploadAsyncSession-thirdparty"></a>
# **uploadAsyncSession** (third-party storage)
> ThirdPartyChunkedUploadSessionWrapper uploadAsyncSession (kotlin.String folderId, kotlin.String sessionId, kotlin.Int chunkNumber, java.io.File file)

Uploads one part of a file to a chunked upload session under the number in `chunkNumber`. The session keeps  parts by number. So you can resend a failed part with the same number. Without `chunkNumber`, the call numbers  parts in the order they arrive. Split the file into parts of at most `chunkUploadSize` from  `GET api/2.0/files/settings`. Only the user who opened the session can call it. Other callers get 403. The  call ignores the folder in the path. It changes data. With `chunkNumber`, a repeated part replaces the part with that number. Without  it, the session stores a repeated part as the next part. Then the file has that part twice, or the session  never stores the file. The call returns the session, not the file. After the last part, store the file with  `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. A session below `chunkUploadSize` stores the file  on this call but still needs that call. In such a session, each repeated call stores the file again and adds a  version. A session from `POST api/2.0/files/file/{fileId}/edit_session` keeps the version instead. To store the  file with the last part, use `POST api/2.0/files/{folderId}/session/{sessionId}`. The call returns 400 if the  request has no `File` part, or `chunkNumber` is below 1. It returns 402 if the part is over `chunkUploadSize`,  or the file is over a quota or size limit. If the session does not exist, is finalized, or has expired, the  call returns 404. If the file is not a PDF and the room is a form-filling room, the call returns 403.  If the target folder is in a full connected storage other than SharePoint, the call can return 400.  The user has to free up space there first.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-async-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id. | |
| **sessionId** | **kotlin.String**| The session this part belongs to, as returned in `id` when it was created; a 32-character hexadecimal string. | |
| **chunkNumber** | **kotlin.Int**| The position of this part in the file, counted from 1. Sending the same number again replaces that part  instead of adding one, which is how a failed part is retried; leaving the number out makes the server count  the parts itself. | [optional] |
| **file** | **java.io.File**| The part of the file to store, sent as the multipart field of the same name. It is kept under the number given  beside it, and a part larger than the portal chunk size is refused. | [optional] |

### Return type

[**ThirdPartyChunkedUploadSessionWrapper**](ThirdPartyChunkedUploadSessionWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id.
val sessionId : kotlin.String = 9f1c7a2b4d3e4f5a8b6c0d1e2f3a4b5c // kotlin.String | The session this part belongs to, as returned in `id` when it was created; a 32-character hexadecimal string.
val chunkNumber : kotlin.Int = 1 // kotlin.Int | The position of this part in the file, counted from 1. Sending the same number again replaces that part  instead of adding one, which is how a failed part is retried; leaving the number out makes the server count  the parts itself.
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The part of the file to store, sent as the multipart field of the same name. It is kept under the number given  beside it, and a part larger than the portal chunk size is refused.

launch(Dispatchers.IO) {
    val result : ThirdPartyChunkedUploadSessionWrapper = webService.uploadAsyncSession(folderId, sessionId, chunkNumber, file)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json


<a id="uploadSession"></a>
# **uploadSession**
> UploadSessionResponseWrapper uploadSession (kotlin.Int folderId, kotlin.String sessionId, java.io.File file)

Uploads the next part of a file to a chunked upload session. Send the part as the multipart `File` field. The  call adds parts in the order they arrive. Do not send two parts to one session at the same time. Only the user  who opened the session can call it. Other callers get 403. The call finds the session by its ID and ignores the  folder in the path.  The call changes data. Do not repeat a part. The session stores a repeated part as the next part. Then the file  has that part twice, or the session never stores the file. While bytes are missing, the response has `uploaded`  false. When the parts reach the size of the session, the call stores the file. It then returns 201, `uploaded`  true, and the file in `file`. A session below `chunkUploadSize` from `GET api/2.0/files/settings` stores the  file on the first call. It needs no `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. After the call  that stores the file, a repeated call returns 404. The call returns 400 if the request has no `File` part. It  returns 402 if the part is over `chunkUploadSize`, or the file is over a quota or size limit. If the session  does not exist, is finalized, or has expired, the call returns 404. If the file is not a PDF and the room is a  form-filling room, the call returns 403.  If the target folder is in a full connected storage other than SharePoint, the call can return 400.  The user has to free up space there first.  Raises the `file.uploaded` webhook on the request that completes the upload, without `file.created`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id. | |
| **sessionId** | **kotlin.String**| The session this part belongs to, as returned in `id` when it was created; the parts of one session must be  sent one after another, not in parallel. | |
| **file** | **java.io.File**| The next part of the file, sent as the multipart field of the same name. Parts are appended in the order they  arrive, and a part larger than the portal chunk size is refused. | [optional] |

### Return type

[**UploadSessionResponseWrapper**](UploadSessionResponseWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id.
val sessionId : kotlin.String = 9f1c7a2b4d3e4f5a8b6c0d1e2f3a4b5c // kotlin.String | The session this part belongs to, as returned in `id` when it was created; the parts of one session must be  sent one after another, not in parallel.
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The next part of the file, sent as the multipart field of the same name. Parts are appended in the order they  arrive, and a part larger than the portal chunk size is refused.

launch(Dispatchers.IO) {
    val result : UploadSessionResponseWrapper = webService.uploadSession(folderId, sessionId, file)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json


<a id="uploadSession-thirdparty"></a>
# **uploadSession** (third-party storage)
> ThirdPartyUploadSessionResponseWrapper uploadSession (kotlin.String folderId, kotlin.String sessionId, java.io.File file)

Uploads the next part of a file to a chunked upload session. Send the part as the multipart `File` field. The  call adds parts in the order they arrive. Do not send two parts to one session at the same time. Only the user  who opened the session can call it. Other callers get 403. The call finds the session by its ID and ignores the  folder in the path.  The call changes data. Do not repeat a part. The session stores a repeated part as the next part. Then the file  has that part twice, or the session never stores the file. While bytes are missing, the response has `uploaded`  false. When the parts reach the size of the session, the call stores the file. It then returns 201, `uploaded`  true, and the file in `file`. A session below `chunkUploadSize` from `GET api/2.0/files/settings` stores the  file on the first call. It needs no `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. After the call  that stores the file, a repeated call returns 404. The call returns 400 if the request has no `File` part. It  returns 402 if the part is over `chunkUploadSize`, or the file is over a quota or size limit. If the session  does not exist, is finalized, or has expired, the call returns 404. If the file is not a PDF and the room is a  form-filling room, the call returns 403.  If the target folder is in a full connected storage other than SharePoint, the call can return 400.  The user has to free up space there first.  Raises the `file.uploaded` webhook on the request that completes the upload, without `file.created`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-session/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id. | |
| **sessionId** | **kotlin.String**| The session this part belongs to, as returned in `id` when it was created; the parts of one session must be  sent one after another, not in parallel. | |
| **file** | **java.io.File**| The next part of the file, sent as the multipart field of the same name. Parts are appended in the order they  arrive, and a part larger than the portal chunk size is refused. | [optional] |

### Return type

[**ThirdPartyUploadSessionResponseWrapper**](ThirdPartyUploadSessionResponseWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(OperationsApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the session was opened against. It is part of the route only and is not matched against the  session, which is found by its own id.
val sessionId : kotlin.String = 9f1c7a2b4d3e4f5a8b6c0d1e2f3a4b5c // kotlin.String | The session this part belongs to, as returned in `id` when it was created; the parts of one session must be  sent one after another, not in parallel.
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The next part of the file, sent as the multipart field of the same name. Parts are appended in the order they  arrive, and a part larger than the portal chunk size is refused.

launch(Dispatchers.IO) {
    val result : ThirdPartyUploadSessionResponseWrapper = webService.uploadSession(folderId, sessionId, file)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

