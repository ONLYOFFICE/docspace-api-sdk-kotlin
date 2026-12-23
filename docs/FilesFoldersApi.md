# FoldersApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**checkUpload**](FilesFoldersApi.md#checkUpload) | **POST** api/2.0/files/{folderId}/upload/check | Check for upload conflicts |
| [**checkUpload**](FilesFoldersApi.md#checkUpload-thirdparty) | **POST** api/2.0/files/{folderId}/upload/check | Check for upload conflicts (third-party storage) |
| [**createFolder**](FilesFoldersApi.md#createFolder) | **POST** api/2.0/files/folder/{folderId} | Create a folder |
| [**createFolder**](FilesFoldersApi.md#createFolder-thirdparty) | **POST** api/2.0/files/folder/{folderId} | Create a folder (third-party storage) |
| [**createFolderPrimaryExternalLink**](FilesFoldersApi.md#createFolderPrimaryExternalLink) | **POST** api/2.0/files/folder/{id}/link | Create the folder primary external link |
| [**createFolderPrimaryExternalLink**](FilesFoldersApi.md#createFolderPrimaryExternalLink-thirdparty) | **POST** api/2.0/files/folder/{id}/link | Create the folder primary external link (third-party storage) |
| [**createReportFolderHistory**](FilesFoldersApi.md#createReportFolderHistory) | **POST** api/2.0/files/folder/{folderId}/log/report | Start the folder history report generation |
| [**deleteFolder**](FilesFoldersApi.md#deleteFolder) | **DELETE** api/2.0/files/folder/{folderId} | Delete a folder |
| [**deleteFolder**](FilesFoldersApi.md#deleteFolder-thirdparty) | **DELETE** api/2.0/files/folder/{folderId} | Delete a folder (third-party storage) |
| [**generateXlsxByFolder**](FilesFoldersApi.md#generateXlsxByFolder) | **POST** api/2.0/files/folder/{folderId}/xlsx | Generate XLSX report by folder |
| [**getFavoritesFolder**](FilesFoldersApi.md#getFavoritesFolder) | **GET** api/2.0/files/@favorites | Get the Favorites section |
| [**getFilesUsedSpace**](FilesFoldersApi.md#getFilesUsedSpace) | **GET** api/2.0/files/filesusedspace | Get used space of files |
| [**getFolder**](FilesFoldersApi.md#getFolder) | **GET** api/2.0/files/{folderId}/formfilter | Get folder form filter |
| [**getFolderByFolderId**](FilesFoldersApi.md#getFolderByFolderId) | **GET** api/2.0/files/{folderId} | Get a folder by ID |
| [**getFolderByFolderId**](FilesFoldersApi.md#getFolderByFolderId-thirdparty) | **GET** api/2.0/files/{folderId} | Get a folder by ID (third-party storage) |
| [**getFolderHistory**](FilesFoldersApi.md#getFolderHistory) | **GET** api/2.0/files/folder/{folderId}/log | Get folder history |
| [**getFolderInfo**](FilesFoldersApi.md#getFolderInfo) | **GET** api/2.0/files/folder/{folderId} | Get folder information |
| [**getFolderInfo**](FilesFoldersApi.md#getFolderInfo-thirdparty) | **GET** api/2.0/files/folder/{folderId} | Get folder information (third-party storage) |
| [**getFolderLinks**](FilesFoldersApi.md#getFolderLinks) | **GET** api/2.0/files/folder/{id}/links | Get folder external links |
| [**getFolderLinks**](FilesFoldersApi.md#getFolderLinks-thirdparty) | **GET** api/2.0/files/folder/{id}/links | Get folder external links (third-party storage) |
| [**getFolderPath**](FilesFoldersApi.md#getFolderPath) | **GET** api/2.0/files/folder/{folderId}/path | Get the folder path |
| [**getFolderPath**](FilesFoldersApi.md#getFolderPath-thirdparty) | **GET** api/2.0/files/folder/{folderId}/path | Get the folder path (third-party storage) |
| [**getFolderPrimaryExternalLink**](FilesFoldersApi.md#getFolderPrimaryExternalLink) | **GET** api/2.0/files/folder/{id}/link | Get the folder primary external link |
| [**getFolderPrimaryExternalLink**](FilesFoldersApi.md#getFolderPrimaryExternalLink-thirdparty) | **GET** api/2.0/files/folder/{id}/link | Get the folder primary external link (third-party storage) |
| [**getFolders**](FilesFoldersApi.md#getFolders) | **GET** api/2.0/files/{folderId}/subfolders | Get subfolders |
| [**getFolders**](FilesFoldersApi.md#getFolders-thirdparty) | **GET** api/2.0/files/{folderId}/subfolders | Get subfolders (third-party storage) |
| [**getFormsFolder**](FilesFoldersApi.md#getFormsFolder) | **GET** api/2.0/files/@forms | Get the Forms section |
| [**getMyFolder**](FilesFoldersApi.md#getMyFolder) | **GET** api/2.0/files/@my | Get the My documents section |
| [**getNewFolderItems**](FilesFoldersApi.md#getNewFolderItems) | **GET** api/2.0/files/{folderId}/news | Get new folder items |
| [**getNewFolderItems**](FilesFoldersApi.md#getNewFolderItems-thirdparty) | **GET** api/2.0/files/{folderId}/news | Get new folder items (third-party storage) |
| [**getPrivateRoomsFolder**](FilesFoldersApi.md#getPrivateRoomsFolder) | **GET** api/2.0/files/@encrypted | Get the private rooms section |
| [**getRecentFolder**](FilesFoldersApi.md#getRecentFolder) | **GET** api/2.0/files/recent | Get the Recent section |
| [**getReportFolderHistory**](FilesFoldersApi.md#getReportFolderHistory) | **GET** api/2.0/files/folder/{folderId}/log/report | Get the folder history report generation status |
| [**getRootFolders**](FilesFoldersApi.md#getRootFolders) | **GET** api/2.0/files/@root | Get filtered sections |
| [**getTrashFolder**](FilesFoldersApi.md#getTrashFolder) | **GET** api/2.0/files/@trash | Get the Trash section |
| [**insertFile**](FilesFoldersApi.md#insertFile) | **POST** api/2.0/files/{folderId}/insert | Insert a file |
| [**insertFile**](FilesFoldersApi.md#insertFile-thirdparty) | **POST** api/2.0/files/{folderId}/insert | Insert a file (third-party storage) |
| [**insertFileToMyFromBody**](FilesFoldersApi.md#insertFileToMyFromBody) | **POST** api/2.0/files/@my/insert | Insert a file into My documents |
| [**renameFolder**](FilesFoldersApi.md#renameFolder) | **PUT** api/2.0/files/folder/{folderId} | Rename a folder |
| [**renameFolder**](FilesFoldersApi.md#renameFolder-thirdparty) | **PUT** api/2.0/files/folder/{folderId} | Rename a folder (third-party storage) |
| [**searchFolder**](FilesFoldersApi.md#searchFolder) | **POST** api/2.0/files/{folderId}/search | Search a folder by metadata |
| [**searchFolder**](FilesFoldersApi.md#searchFolder-thirdparty) | **POST** api/2.0/files/{folderId}/search | Search a folder by metadata (third-party storage) |
| [**setFolderOrder**](FilesFoldersApi.md#setFolderOrder) | **PUT** api/2.0/files/folder/{folderId}/order | Set folder order |
| [**setFolderOrder**](FilesFoldersApi.md#setFolderOrder-thirdparty) | **PUT** api/2.0/files/folder/{folderId}/order | Set folder order (third-party storage) |
| [**setFolderPrimaryExternalLink**](FilesFoldersApi.md#setFolderPrimaryExternalLink) | **PUT** api/2.0/files/folder/{id}/links | Set the folder external link |
| [**setFolderPrimaryExternalLink**](FilesFoldersApi.md#setFolderPrimaryExternalLink-thirdparty) | **PUT** api/2.0/files/folder/{id}/links | Set the folder external link (third-party storage) |
| [**terminateReportFolderHistory**](FilesFoldersApi.md#terminateReportFolderHistory) | **DELETE** api/2.0/files/folder/{folderId}/log/report | Terminate the folder history report generation |
| [**uploadFile**](FilesFoldersApi.md#uploadFile) | **POST** api/2.0/files/{folderId}/upload | Upload a file |
| [**uploadFile**](FilesFoldersApi.md#uploadFile-thirdparty) | **POST** api/2.0/files/{folderId}/upload | Upload a file (third-party storage) |
| [**uploadFileToMy**](FilesFoldersApi.md#uploadFileToMy) | **POST** api/2.0/files/@my/upload | Upload a file to My documents |



<a id="checkUpload"></a>
# **checkUpload**
> StringArrayWrapper checkUpload (kotlin.Int folderId, CheckUploadRequest checkUploadRequest)

Returns the names from `filesTitle` that a file in the folder already has. Use it before an upload to choose  between a new version and another name. The match ignores case. The call skips encrypted files, since an  upload cannot replace them. Requires the right to create content in the folder. Other callers get 403. In a  room, its owner, room managers, and content creators have it. A guest has it there only as a content creator.  In My documents, the owner and anyone with read and write access to the folder have it. An archived room, the  Archive or room templates root, and an AI agent or AI project root also return 403. The call is read-only. The  list has no repeats and no order. An empty list means that every name is free. A missing folder returns 404.  The call returns 400 if `filesTitle` is missing. An empty `filesTitle` returns an empty list. In a form-filling  room template, a name without the `.pdf` extension returns 403.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-upload/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder whose contents the names are tested against; take the id from a listing such as  `GET api/2.0/files/@root`. | |
| **checkUploadRequest** | [**CheckUploadRequest**](CheckUploadRequest.md)| The names to test against the files the folder already holds. | |

### Return type

[**StringArrayWrapper**](StringArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder whose contents the names are tested against; take the id from a listing such as  `GET api/2.0/files/@root`.
val checkUploadRequest : CheckUploadRequest =  // CheckUploadRequest | The names to test against the files the folder already holds.

launch(Dispatchers.IO) {
    val result : StringArrayWrapper = webService.checkUpload(folderId, checkUploadRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="checkUpload-thirdparty"></a>
# **checkUpload** (third-party storage)
> StringArrayWrapper checkUpload (kotlin.String folderId, CheckUploadRequest checkUploadRequest)

Returns the names from `filesTitle` that a file in the folder already has. Use it before an upload to choose  between a new version and another name. The match ignores case. The call skips encrypted files, since an  upload cannot replace them. Requires the right to create content in the folder. Other callers get 403. In a  room, its owner, room managers, and content creators have it. A guest has it there only as a content creator.  In My documents, the owner and anyone with read and write access to the folder have it. An archived room, the  Archive or room templates root, and an AI agent or AI project root also return 403. The call is read-only. The  list has no repeats and no order. An empty list means that every name is free. A missing folder returns 404.  The call returns 400 if `filesTitle` is missing. An empty `filesTitle` returns an empty list. In a form-filling  room template, a name without the `.pdf` extension returns 403.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-upload/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder whose contents the names are tested against; take the id from a listing such as  `GET api/2.0/files/@root`. | |
| **checkUploadRequest** | [**CheckUploadRequest**](CheckUploadRequest.md)| The names to test against the files the folder already holds. | |

### Return type

[**StringArrayWrapper**](StringArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder whose contents the names are tested against; take the id from a listing such as  `GET api/2.0/files/@root`.
val checkUploadRequest : CheckUploadRequest =  // CheckUploadRequest | The names to test against the files the folder already holds.

launch(Dispatchers.IO) {
    val result : StringArrayWrapper = webService.checkUpload(folderId, checkUploadRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createFolder"></a>
# **createFolder**
> FolderWrapper createFolder (kotlin.Int folderId, CreateFolderRequest createFolderRequest)

Creates a folder in the parent folder named in the path. Requires the right to create content in the parent  folder. Other callers get 403. The room manager, a content creator, and the owner of a personal section have  this right. The call changes data. Do not repeat it. Each call creates one more folder. In portal storage, every  new folder has the same title. In a connected storage, a taken title gets a free name instead. The portal  notifies the room members about each new folder. Take the ID of the new folder from `id`. To upload files into  it, use `POST api/2.0/files/{folderId}/upload`. To create a room, use `POST api/2.0/files/rooms`. The call  returns 400 if the title is empty, has only spaces, or is too long. It returns 403 if the parent does not exist  or is in the archive. It also returns 403 in the Rooms, Forms, and AI agents section roots, which hold only  rooms. For a string ID that is not a folder of a connected storage, the call returns 404.  If the folder is in a full connected storage other than SharePoint, the call can return 400.  The user has to free up space there first.  Raises the `folder.created` webhook.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title. | |
| **createFolderRequest** | [**CreateFolderRequest**](CreateFolderRequest.md)| The title carried by the request body. | |

### Return type

[**FolderWrapper**](FolderWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title.
val createFolderRequest : CreateFolderRequest =  // CreateFolderRequest | The title carried by the request body.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.createFolder(folderId, createFolderRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createFolder-thirdparty"></a>
# **createFolder** (third-party storage)
> ThirdPartyFolderWrapper createFolder (kotlin.String folderId, CreateFolderRequest createFolderRequest)

Creates a folder in the parent folder named in the path. Requires the right to create content in the parent  folder. Other callers get 403. The room manager, a content creator, and the owner of a personal section have  this right. The call changes data. Do not repeat it. Each call creates one more folder. In portal storage, every  new folder has the same title. In a connected storage, a taken title gets a free name instead. The portal  notifies the room members about each new folder. Take the ID of the new folder from `id`. To upload files into  it, use `POST api/2.0/files/{folderId}/upload`. To create a room, use `POST api/2.0/files/rooms`. The call  returns 400 if the title is empty, has only spaces, or is too long. It returns 403 if the parent does not exist  or is in the archive. It also returns 403 in the Rooms, Forms, and AI agents section roots, which hold only  rooms. For a string ID that is not a folder of a connected storage, the call returns 404.  If the folder is in a full connected storage other than SharePoint, the call can return 400.  The user has to free up space there first.  Raises the `folder.created` webhook.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title. | |
| **createFolderRequest** | [**CreateFolderRequest**](CreateFolderRequest.md)| The title carried by the request body. | |

### Return type

[**ThirdPartyFolderWrapper**](ThirdPartyFolderWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title.
val createFolderRequest : CreateFolderRequest =  // CreateFolderRequest | The title carried by the request body.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.createFolder(folderId, createFolderRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createFolderPrimaryExternalLink"></a>
# **createFolderPrimaryExternalLink**
> FileShareWrapper createFolderPrimaryExternalLink (kotlin.Int id, FolderLinkRequest folderLinkRequest)

Returns the primary external link of a folder or a room, and creates it if it does not exist. The call uses the body  only when it creates the link. If the link exists, the call returns it unchanged. Requires the right to manage the  links of the folder. Other callers get 403. The room manager has this right, but a content creator does not. The  call changes data only when it creates the link. You can repeat it, and later calls return the same link. To change  a link, use `PUT api/2.0/files/folder/{id}/links`. If `access` grants nothing, the call creates no link and returns  an empty response. Read the address from `sharedTo.shareLink`. The call returns 400 if the title or password is too  long, or the password breaks the portal policy. It also returns 400 if `expirationDate` is more than 10 years ahead.  It also returns 403 if folder links cannot have this access level. The link limit and a ban on external links  outside public rooms also return 403. If the folder does not exist, the call returns 404. If the primary link was  revoked, the call creates a new one with a new ID. Until then, `GET api/2.0/files/folder/{id}/link` returns 404. On  an item of a private room, a link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. It may also carry  `linkSecretWraps`, the link's secret wrapped for the room owner and room managers. Such a link reads only and takes  `passwordRequired` instead of `password`. A new link without `passwordRequired` asks for a password. Only a file  link with `expirationDate` may set `passwordRequired` to false. On other items, the call ignores `passwordRequired`,  `linkSecretWraps`, and the key fields. A visitor opens such a link only with its proof, through `POST  api/2.0/files/share/{key}/password`. In a private room, only the room owner and room managers create links. Other  callers get 403. Such a link without key fields also returns 403. One with other access or with `denyDownload` also  returns 403. It also returns 403 if `passwordRequired` is false on any other link. Such links are closed while the  portal setting for them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts  downloading also close them. Then the call returns 403. It returns 400 if `linkPublicKey` or `linkProofHash` is not  base64 of 32 bytes. An empty or too long `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A  wrap in `linkSecretWraps` for anybody but the room owner and room managers also returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-folder-primary-external-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The folder or room the link belongs to. | |
| **folderLinkRequest** | [**FolderLinkRequest**](FolderLinkRequest.md)| The link and the way it is to be shaped. | |

### Return type

[**FileShareWrapper**](FileShareWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The folder or room the link belongs to.
val folderLinkRequest : FolderLinkRequest =  // FolderLinkRequest | The link and the way it is to be shaped.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.createFolderPrimaryExternalLink(id, folderLinkRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createFolderPrimaryExternalLink-thirdparty"></a>
# **createFolderPrimaryExternalLink** (third-party storage)
> FileShareWrapper createFolderPrimaryExternalLink (kotlin.String id, FolderLinkRequest folderLinkRequest)

Returns the primary external link of a folder or a room, and creates it if it does not exist. The call uses the body  only when it creates the link. If the link exists, the call returns it unchanged. Requires the right to manage the  links of the folder. Other callers get 403. The room manager has this right, but a content creator does not. The  call changes data only when it creates the link. You can repeat it, and later calls return the same link. To change  a link, use `PUT api/2.0/files/folder/{id}/links`. If `access` grants nothing, the call creates no link and returns  an empty response. Read the address from `sharedTo.shareLink`. The call returns 400 if the title or password is too  long, or the password breaks the portal policy. It also returns 400 if `expirationDate` is more than 10 years ahead.  It also returns 403 if folder links cannot have this access level. The link limit and a ban on external links  outside public rooms also return 403. If the folder does not exist, the call returns 404. If the primary link was  revoked, the call creates a new one with a new ID. Until then, `GET api/2.0/files/folder/{id}/link` returns 404. On  an item of a private room, a link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. It may also carry  `linkSecretWraps`, the link's secret wrapped for the room owner and room managers. Such a link reads only and takes  `passwordRequired` instead of `password`. A new link without `passwordRequired` asks for a password. Only a file  link with `expirationDate` may set `passwordRequired` to false. On other items, the call ignores `passwordRequired`,  `linkSecretWraps`, and the key fields. A visitor opens such a link only with its proof, through `POST  api/2.0/files/share/{key}/password`. In a private room, only the room owner and room managers create links. Other  callers get 403. Such a link without key fields also returns 403. One with other access or with `denyDownload` also  returns 403. It also returns 403 if `passwordRequired` is false on any other link. Such links are closed while the  portal setting for them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts  downloading also close them. Then the call returns 403. It returns 400 if `linkPublicKey` or `linkProofHash` is not  base64 of 32 bytes. An empty or too long `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A  wrap in `linkSecretWraps` for anybody but the room owner and room managers also returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-folder-primary-external-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The folder or room the link belongs to. | |
| **folderLinkRequest** | [**FolderLinkRequest**](FolderLinkRequest.md)| The link and the way it is to be shaped. | |

### Return type

[**FileShareWrapper**](FileShareWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The folder or room the link belongs to.
val folderLinkRequest : FolderLinkRequest =  // FolderLinkRequest | The link and the way it is to be shaped.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.createFolderPrimaryExternalLink(id, folderLinkRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createReportFolderHistory"></a>
# **createReportFolderHistory**
> DocumentBuilderTaskWrapper createReportFolderHistory (kotlin.Int folderId, AuditReportFormat format, java.time.OffsetDateTime from, java.time.OffsetDateTime to)

Starts a job that saves the history of a folder as a report file in the caller's My documents. The file is  an XLSX spreadsheet, or a CSV file if `format` is `Csv`. If both `from` and `to` are left out, the report  covers the whole history. Any user with read access to the folder can call it, except a guest. Other callers  get 403. An AI project and the folders inside it have no history, so the call returns 403 for them. The call  queues work and returns the task, not the report. Repeat  `GET api/2.0/files/folder/{folderId}/log/report` until `isCompleted` is true. Then take the file from  `resultFileId` and `resultFileUrl`. For a CSV file too large for the editor, the URL downloads the file. You can  repeat the call. While a report of the same folder and caller runs, the call returns that task. It starts no  second report. After the report ends, a repeat starts a new report and saves one more file. An XLSX report keeps  at most the 200,000 most recent events by default, and fewer for long events. Its header says how many events it  left out. A CSV report has every event of the period. Only a DocSpace admin gets the IP address, browser, and  platform columns. To stop a running report, use `DELETE api/2.0/files/folder/{folderId}/log/report`. If the  folder does not exist, the call returns 404. It returns 402 only if the login history and audit trail section is  turned off for the portal.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-report-folder-history/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder whose history is exported; the report covers the folder itself and the entries inside it. | |
| **format** | [**AuditReportFormat**](.md)| The file format of the report: `Xlsx` for a spreadsheet, or `Csv` for a comma-separated text file. | [optional] [enum: 0, 1] |
| **from** | **java.time.OffsetDateTime**| The earliest moment an exported entry may have, read in the time zone of the portal; left out, the report  starts at the oldest entry the portal still keeps. | [optional] |
| **to** | **java.time.OffsetDateTime**| The latest moment an exported entry may have, read in the time zone of the portal; left out, the report ends  at the newest entry. | [optional] |

### Return type

[**DocumentBuilderTaskWrapper**](DocumentBuilderTaskWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder whose history is exported; the report covers the folder itself and the entries inside it.
val format : AuditReportFormat = Xlsx // AuditReportFormat | The file format of the report: `Xlsx` for a spreadsheet, or `Csv` for a comma-separated text file.
val from : java.time.OffsetDateTime = 2025-01-01T00:00:00 // java.time.OffsetDateTime | The earliest moment an exported entry may have, read in the time zone of the portal; left out, the report  starts at the oldest entry the portal still keeps.
val to : java.time.OffsetDateTime = 2025-12-31T23:59:59 // java.time.OffsetDateTime | The latest moment an exported entry may have, read in the time zone of the portal; left out, the report ends  at the newest entry.

launch(Dispatchers.IO) {
    val result : DocumentBuilderTaskWrapper = webService.createReportFolderHistory(folderId, format, from, to)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="deleteFolder"></a>
# **deleteFolder**
> FileOperationArrayWrapper deleteFolder (kotlin.Int folderId, DeleteFolderRequest deleteFolderRequest)

Queues a job that deletes a folder with all its contents. It returns the file operations of the caller,  including the new job. Requires the right to delete the folder. Other callers get 403. The room manager and a  content creator who owns the folder have this right. Editing access is not enough, and a guest also gets 403.  The call queues work and changes data. Do not repeat it. A repeat deletes for good the folder that the first  call moved to the trash. After a deletion for good, a repeated call returns 404. The folder may still exist when  the response arrives. Repeat `GET api/2.0/files/fileops` until the job has `finished` set to true. Then read its  `error` to see if the deletion failed. If `deleteAfter` is true, `GET api/2.0/files/fileops` does not list the  job after it finishes. By default, the job moves the folder to the trash, where you can restore it. If  `immediately` is true, the deletion is final. The deletion is always final in the trash and for a private room  itself. Its subfolders go to the trash. The same applies to the root folder of a connected storage. If a file  inside is blocked, for example open for editing, the job deletes nothing. The call also returns 403 for a room  if `immediately` is not true. If the folder does not exist, the call returns 404. To delete several items in one  call, use `PUT api/2.0/files/fileops/delete`.  Raises the `folder.trashed` webhook for the folder only, when the queued job moves it to the trash. Raises the `folder.deleted` webhook instead when the job deletes the folder for good. Raises the `room.deleted` webhook instead when the folder is a room. Raises the `agent.deleted` webhook instead when it is an AI agent. Raises the `skillSet.deleted` webhook instead when it is a skill set. Raises the `knowledgeBase.deleted` webhook instead when it is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder to delete, together with everything it holds. | |
| **deleteFolderRequest** | [**DeleteFolderRequest**](DeleteFolderRequest.md)| How the deletion is to be carried out. | |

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 10 // kotlin.Int | The folder to delete, together with everything it holds.
val deleteFolderRequest : DeleteFolderRequest =  // DeleteFolderRequest | How the deletion is to be carried out.

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.deleteFolder(folderId, deleteFolderRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteFolder-thirdparty"></a>
# **deleteFolder** (third-party storage)
> FileOperationArrayWrapper deleteFolder (kotlin.String folderId, DeleteFolderRequest deleteFolderRequest)

Queues a job that deletes a folder with all its contents. It returns the file operations of the caller,  including the new job. Requires the right to delete the folder. Other callers get 403. The room manager and a  content creator who owns the folder have this right. Editing access is not enough, and a guest also gets 403.  The call queues work and changes data. Do not repeat it. A repeat deletes for good the folder that the first  call moved to the trash. After a deletion for good, a repeated call returns 404. The folder may still exist when  the response arrives. Repeat `GET api/2.0/files/fileops` until the job has `finished` set to true. Then read its  `error` to see if the deletion failed. If `deleteAfter` is true, `GET api/2.0/files/fileops` does not list the  job after it finishes. By default, the job moves the folder to the trash, where you can restore it. If  `immediately` is true, the deletion is final. The deletion is always final in the trash and for a private room  itself. Its subfolders go to the trash. The same applies to the root folder of a connected storage. If a file  inside is blocked, for example open for editing, the job deletes nothing. The call also returns 403 for a room  if `immediately` is not true. If the folder does not exist, the call returns 404. To delete several items in one  call, use `PUT api/2.0/files/fileops/delete`.  Raises the `folder.trashed` webhook for the folder only, when the queued job moves it to the trash. Raises the `folder.deleted` webhook instead when the job deletes the folder for good. Raises the `room.deleted` webhook instead when the folder is a room. Raises the `agent.deleted` webhook instead when it is an AI agent. Raises the `skillSet.deleted` webhook instead when it is a skill set. Raises the `knowledgeBase.deleted` webhook instead when it is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder to delete, together with everything it holds. | |
| **deleteFolderRequest** | [**DeleteFolderRequest**](DeleteFolderRequest.md)| How the deletion is to be carried out. | |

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder to delete, together with everything it holds.
val deleteFolderRequest : DeleteFolderRequest =  // DeleteFolderRequest | How the deletion is to be carried out.

launch(Dispatchers.IO) {
    val result : FileOperationArrayWrapper = webService.deleteFolder(folderId, deleteFolderRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="generateXlsxByFolder"></a>
# **generateXlsxByFolder**
> XlsxReportResponseWrapper generateXlsxByFolder (kotlin.Int folderId)

Rebuilds the spreadsheet with the answers to a form from the Complete folder of a form-filling room. Requires  the right to update the results of the form, which a room manager has. Other callers get 403. The call changes  data and queues work. You can repeat it. A repeat during a run returns that run. A later repeat rewrites the same  spreadsheet. If that spreadsheet was deleted or moved, it creates a new one. The call returns the original form  and the queued job in `task`. In `isNewFile`, it says whether it creates a new spreadsheet or rewrites the  existing one. The file is not ready yet. Repeat `GET api/2.0/files/file/{fileId}/xlsx` with the ID of the form  until the task is completed. The call returns 404 if the folder does not exist, holds no completed form, or the  original form is deleted. It also returns 403 for another kind of folder or room, or a form whose filling is not  started.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/generate-xlsx-by-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

### Return type

[**XlsxReportResponseWrapper**](XlsxReportResponseWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : XlsxReportResponseWrapper = webService.generateXlsxByFolder(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFavoritesFolder"></a>
# **getFavoritesFolder**
> FolderContentWrapper getFavoritesFolder (java.util.UUID userIdOrGroupId, FilterType filterType, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue, kotlin.Int metadataTemplateId, kotlin.String metadataFilters, kotlin.Boolean includeHiddenMetadata)

Returns one page of the files and folders that the caller marked as favorite. Each account has its own  favorites, so the marks of other members do not show here. Any signed-in user can call it. The call is  read-only, but a valid `sortBy` becomes the account's default order. The `CustomOrder` value is not saved. The  list shows folders first, then files, each in the `sortBy` order or the saved default. The `total` field counts  all matching entries. The list skips entries in the trash and entries that the caller can no longer read. Their  favorite marks stay. The call returns 400 if `metadataTemplateId` or `metadataFilters` names an unknown template  or field, or has a malformed condition. To add or remove favorites, use `POST api/2.0/files/favorites` or  `DELETE api/2.0/files/favorites`. To mark one file, you can also use `GET api/2.0/files/favorites/{fileId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-favorites-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userIdOrGroupId** | **java.util.UUID**| Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. | [optional] |
| **filterType** | [**FilterType**](.md)| Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **count** | **kotlin.Int**| The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The search string the section is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the section unfiltered. | [optional] |
| **metadataTemplateId** | **kotlin.Int**| The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. | [optional] |
| **metadataFilters** | **kotlin.String**| The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. | [optional] |
| **includeHiddenMetadata** | **kotlin.Boolean**| Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. | [optional] |

### Return type

[**FolderContentWrapper**](FolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val userIdOrGroupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read.
val filterType : FilterType = 1 // FilterType | Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds.
val count : kotlin.Int = 25 // kotlin.Int | The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered.
val filterValue : kotlin.String = My Document // kotlin.String | The search string the section is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the section unfiltered.
val metadataTemplateId : kotlin.Int = 1 // kotlin.Int | The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set.
val metadataFilters : kotlin.String = [{"fieldId":1,"op":"eq","value":"ACME"}] // kotlin.String | The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.
val includeHiddenMetadata : kotlin.Boolean = false // kotlin.Boolean | Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.getFavoritesFolder(userIdOrGroupId, filterType, count, startIndex, sortBy, sortOrder, filterValue, metadataTemplateId, metadataFilters, includeHiddenMetadata)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFilesUsedSpace"></a>
# **getFilesUsedSpace**
> FilesStatisticsResultWrapper getFilesUsedSpace ()

Returns the storage space that documents take in each section of the portal, in bytes. The sections are My  documents, Trash, Rooms, Archive, and AI agents if that feature is on. They come in a fixed order. The  figures cover the whole portal, not the account of the caller. A file in the trash still takes space until the  trash is emptied. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call is read-only. The response does not include the portal quota or storage  outside documents.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-files-used-space/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**FilesStatisticsResultWrapper**](FilesStatisticsResultWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)

launch(Dispatchers.IO) {
    val result : FilesStatisticsResultWrapper = webService.getFilesUsedSpace()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolder"></a>
# **getFolder**
> FormsItemArrayWrapper getFolder (kotlin.Int folderId)

Returns the fields of the completed forms in the Complete folder of a form-filling room. Each field has a  key and a value type. To filter by a field, pass a pair as `formsItemKey` and `formsItemType`  of `GET api/2.0/files/{folderId}`. That call then keeps only the completed forms whose field has a value.  Anyone can call it without signing in. The call is read-only. It reads the fields from the search index of  one completed form. So the list fills only after the portal indexes the first submitted form. For any other  folder, an unknown folder, or a folder without completed forms, the call returns an empty list.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

### Return type

[**FormsItemArrayWrapper**](FormsItemArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : FormsItemArrayWrapper = webService.getFolder(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderByFolderId"></a>
# **getFolderByFolderId**
> FolderContentWrapper getFolderByFolderId (kotlin.Int folderId, java.util.UUID userIdOrGroupId, java.util.UUID sharedBy, FilterType filterType, kotlin.Int roomId, kotlin.collections.List<kotlin.Int> folderType, kotlin.Boolean excludeSubject, ApplyFilterOption applyFilterOption, kotlin.Boolean withSubFolders, kotlin.String extension, SearchArea searchArea, kotlin.String formsItemKey, kotlin.String formsItemType, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue, RequestLocation location, kotlin.Int metadataTemplateId, kotlin.String metadataFilters, kotlin.Boolean includeHiddenMetadata)

Returns one page of the contents of a folder. The response has the subfolders in `folders`, the files in  `files`, and the folder itself in `current`. The chain of parent folders is in `pathParts`. Requires read access  to the folder. Other callers get 403. Without signing in, a caller needs an external link to the folder. The  call changes data of the caller only. It clears the new-item marks of the folder. It also saves a valid `sortBy`  and `sortOrder` as the default order of the account. The `CustomOrder` value is not saved. It sorts by title  outside a room with indexing. You can repeat the call.  With a filter, the call searches the whole subtree by default. The AI rooms root, and the rooms root with  `searchArea` AiHub, list rooms only. An AI project lists no files or folders, with a `total` of 0. The text  filter also searches indexed document content. Indexing runs in the background, so a new file can be missing  from the results at first. Use `count` and `startIndex` to page through the result. The `total` field counts all  matching entries. To filter by metadata with a typed body, use `POST api/2.0/files/{folderId}/search`. The call  returns 400 for a wrong parameter type, a `count` out of range, or a negative `startIndex`. An invalid metadata  filter also returns 400. It also returns 400 if `roomId` is not a number but the folder ID is. It also returns  403 for a folder in the trash. If the folder does not exist, the call returns 404. For an anonymous caller, it  returns 403 instead. While the end-to-end encrypted rooms app is off, a private room and its items also return  404. If the connected storage of the folder does not answer or fails, the call returns 502.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-by-folder-id/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder whose contents are listed. Each section root has an operation of its own, such as  `GET api/2.0/files/@my`, and every other folder is opened by the identifier a listing gave for it. | |
| **userIdOrGroupId** | **java.util.UUID**| Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. | [optional] |
| **sharedBy** | **java.util.UUID**| Restricts the listing to the entries this member shared, which narrows a shared listing down to what one  person handed out. | [optional] |
| **filterType** | [**FilterType**](.md)| Narrows the listing to a single kind of entry, such as documents, spreadsheets, images or one type of room.  Omit it to list every kind the folder holds. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **roomId** | **kotlin.Int**| Keeps only the entries that lie in this room, which matters when the listing being read gathers entries from  more than one of them. | [optional] |
| **folderType** | [**kotlin.collections.List&lt;kotlin.Int&gt;**](kotlin.Int.md)| Keeps only the folders of these kinds, each given as the number of a folder type; it is how a listing is  narrowed down to, say, the form-filling folders of a room. | [optional] [enum: 0, 1, 2, 3, 5, 6, 8, 10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42] |
| **excludeSubject** | **kotlin.Boolean**| Turns `userIdOrGroupId` around: with true the entries of that member or group are the ones left out, with  false they are the only ones kept. | [optional] |
| **applyFilterOption** | [**ApplyFilterOption**](.md)| Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered. | [optional] [enum: 0, 1, 2] |
| **withSubFolders** | **kotlin.Boolean**| Whether a narrowed request reaches into the subfolders: with true, which is what an omitted parameter means,  matching entries are gathered from the whole subtree, with false only the top level is read. It makes a  difference only once `filterType`, `userIdOrGroupId` or `filterValue` narrows the request, because an  unfiltered listing always shows the top level alone. | [optional] |
| **extension** | **kotlin.String**| Keeps only the files carrying one of these extensions, several of them separated by commas; the leading dot is  optional. | [optional] |
| **searchArea** | [**SearchArea**](.md)| Which area a listing that spans several of them is taken from - the active rooms, the archive, the room  templates or the form-filling rooms. A folder that belongs to one area only settles the area itself and  ignores the parameter. | [optional] [enum: Active, Archive, Any, RecentByLinks, Templates, Knowledge, ResultStorage, AiAgents, Forms, FormTemplates, AiHub, PrivateRooms] |
| **formsItemKey** | **kotlin.String**| Keeps only the completed forms whose form field of this name holds a value. Take the name from  `GET api/2.0/files/{folderId}/formfilter`, and use it in the folder that gathers the completed copies of a  form-filling room. | [optional] |
| **formsItemType** | **kotlin.String**| The kind of the form field named by `formsItemKey`, taken from the same list; the two are sent together. | [optional] |
| **count** | **kotlin.Int**| The size of one page of the listing. Pair it with `startIndex` to walk through the result, and compare the two  with `total` in the response to see when the last page has been read. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. A recognized value other than `CustomOrder` is also saved as  the default order of the account and reused by later listings that omit the parameter. `CustomOrder` and a  value matching none of the fields leave that saved order in place. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. It is saved together with `sortBy` as the default order  of the account, unless `sortBy` is `CustomOrder`. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The search string the listing is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the folder unfiltered. | [optional] |
| **location** | [**RequestLocation**](.md)| Where the entries of a tag-based listing have to live to be kept: `Room` keeps what lies in a room,  `Documents` what lies in a personal section, and `Link` what was reached through an external link that is  still valid. It shapes the Favorites and Recent listings and does nothing in an ordinary folder. | [optional] [enum: 1, 2, 3] |
| **metadataTemplateId** | **kotlin.Int**| The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  Supported for the rooms, the trash, the regular folders and the Shared with me, Recent and Favorites sections  (the third-party entries never carry metadata and are left out); the Templates and Private sections reject it with 400. | [optional] |
| **metadataFilters** | **kotlin.String**| The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq (the whole value) or contains (a part of it); a number or a date field takes range with inclusive bounds,  or gt, gte, lt, lte with the single bound in value; a choice field takes in. A date-only bound covers the whole day,  so to:2026-06-30 includes the values stored on 30 June and gt:2026-06-30 starts after it.  A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.  The same filter is taken as a typed request body by POST api/2.0/files/{folderId}/search. | [optional] |
| **includeHiddenMetadata** | **kotlin.Boolean**| Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. | [optional] |

### Return type

[**FolderContentWrapper**](FolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder whose contents are listed. Each section root has an operation of its own, such as  `GET api/2.0/files/@my`, and every other folder is opened by the identifier a listing gave for it.
val userIdOrGroupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read.
val sharedBy : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries this member shared, which narrows a shared listing down to what one  person handed out.
val filterType : FilterType = 1 // FilterType | Narrows the listing to a single kind of entry, such as documents, spreadsheets, images or one type of room.  Omit it to list every kind the folder holds.
val roomId : kotlin.Int = 1 // kotlin.Int | Keeps only the entries that lie in this room, which matters when the listing being read gathers entries from  more than one of them.
val folderType : kotlin.collections.List<kotlin.Int> = [2] // kotlin.collections.List<kotlin.Int> | Keeps only the folders of these kinds, each given as the number of a folder type; it is how a listing is  narrowed down to, say, the form-filling folders of a room.
val excludeSubject : kotlin.Boolean = false // kotlin.Boolean | Turns `userIdOrGroupId` around: with true the entries of that member or group are the ones left out, with  false they are the only ones kept.
val applyFilterOption : ApplyFilterOption = 1 // ApplyFilterOption | Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered.
val withSubFolders : kotlin.Boolean = true // kotlin.Boolean | Whether a narrowed request reaches into the subfolders: with true, which is what an omitted parameter means,  matching entries are gathered from the whole subtree, with false only the top level is read. It makes a  difference only once `filterType`, `userIdOrGroupId` or `filterValue` narrows the request, because an  unfiltered listing always shows the top level alone.
val extension : kotlin.String = docx,pdf // kotlin.String | Keeps only the files carrying one of these extensions, several of them separated by commas; the leading dot is  optional.
val searchArea : SearchArea = 1 // SearchArea | Which area a listing that spans several of them is taken from - the active rooms, the archive, the room  templates or the form-filling rooms. A folder that belongs to one area only settles the area itself and  ignores the parameter.
val formsItemKey : kotlin.String = first_name // kotlin.String | Keeps only the completed forms whose form field of this name holds a value. Take the name from  `GET api/2.0/files/{folderId}/formfilter`, and use it in the folder that gathers the completed copies of a  form-filling room.
val formsItemType : kotlin.String = text // kotlin.String | The kind of the form field named by `formsItemKey`, taken from the same list; the two are sent together.
val count : kotlin.Int = 25 // kotlin.Int | The size of one page of the listing. Pair it with `startIndex` to walk through the result, and compare the two  with `total` in the response to see when the last page has been read.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. A recognized value other than `CustomOrder` is also saved as  the default order of the account and reused by later listings that omit the parameter. `CustomOrder` and a  value matching none of the fields leave that saved order in place.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered. It is saved together with `sortBy` as the default order  of the account, unless `sortBy` is `CustomOrder`.
val filterValue : kotlin.String = My Document // kotlin.String | The search string the listing is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the folder unfiltered.
val location : RequestLocation = 1 // RequestLocation | Where the entries of a tag-based listing have to live to be kept: `Room` keeps what lies in a room,  `Documents` what lies in a personal section, and `Link` what was reached through an external link that is  still valid. It shapes the Favorites and Recent listings and does nothing in an ordinary folder.
val metadataTemplateId : kotlin.Int = 1 // kotlin.Int | The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  Supported for the rooms, the trash, the regular folders and the Shared with me, Recent and Favorites sections  (the third-party entries never carry metadata and are left out); the Templates and Private sections reject it with 400.
val metadataFilters : kotlin.String = [{"fieldId":1,"op":"eq","value":"ACME"}] // kotlin.String | The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq (the whole value) or contains (a part of it); a number or a date field takes range with inclusive bounds,  or gt, gte, lt, lte with the single bound in value; a choice field takes in. A date-only bound covers the whole day,  so to:2026-06-30 includes the values stored on 30 June and gt:2026-06-30 starts after it.  A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.  The same filter is taken as a typed request body by POST api/2.0/files/{folderId}/search.
val includeHiddenMetadata : kotlin.Boolean = false // kotlin.Boolean | Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.getFolderByFolderId(folderId, userIdOrGroupId, sharedBy, filterType, roomId, folderType, excludeSubject, applyFilterOption, withSubFolders, extension, searchArea, formsItemKey, formsItemType, count, startIndex, sortBy, sortOrder, filterValue, location, metadataTemplateId, metadataFilters, includeHiddenMetadata)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderByFolderId-thirdparty"></a>
# **getFolderByFolderId** (third-party storage)
> ThirdPartyFolderContentWrapper getFolderByFolderId (kotlin.String folderId, java.util.UUID userIdOrGroupId, java.util.UUID sharedBy, FilterType filterType, kotlin.String roomId, kotlin.collections.List<kotlin.Int> folderType, kotlin.Boolean excludeSubject, ApplyFilterOption applyFilterOption, kotlin.Boolean withSubFolders, kotlin.String extension, SearchArea searchArea, kotlin.String formsItemKey, kotlin.String formsItemType, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue, RequestLocation location, kotlin.Int metadataTemplateId, kotlin.String metadataFilters, kotlin.Boolean includeHiddenMetadata)

Returns one page of the contents of a folder. The response has the subfolders in `folders`, the files in  `files`, and the folder itself in `current`. The chain of parent folders is in `pathParts`. Requires read access  to the folder. Other callers get 403. Without signing in, a caller needs an external link to the folder. The  call changes data of the caller only. It clears the new-item marks of the folder. It also saves a valid `sortBy`  and `sortOrder` as the default order of the account. The `CustomOrder` value is not saved. It sorts by title  outside a room with indexing. You can repeat the call.  With a filter, the call searches the whole subtree by default. The AI rooms root, and the rooms root with  `searchArea` AiHub, list rooms only. An AI project lists no files or folders, with a `total` of 0. The text  filter also searches indexed document content. Indexing runs in the background, so a new file can be missing  from the results at first. Use `count` and `startIndex` to page through the result. The `total` field counts all  matching entries. To filter by metadata with a typed body, use `POST api/2.0/files/{folderId}/search`. The call  returns 400 for a wrong parameter type, a `count` out of range, or a negative `startIndex`. An invalid metadata  filter also returns 400. It also returns 400 if `roomId` is not a number but the folder ID is. It also returns  403 for a folder in the trash. If the folder does not exist, the call returns 404. For an anonymous caller, it  returns 403 instead. While the end-to-end encrypted rooms app is off, a private room and its items also return  404. If the connected storage of the folder does not answer or fails, the call returns 502.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-by-folder-id/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder whose contents are listed. Each section root has an operation of its own, such as  `GET api/2.0/files/@my`, and every other folder is opened by the identifier a listing gave for it. | |
| **userIdOrGroupId** | **java.util.UUID**| Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. | [optional] |
| **sharedBy** | **java.util.UUID**| Restricts the listing to the entries this member shared, which narrows a shared listing down to what one  person handed out. | [optional] |
| **filterType** | [**FilterType**](.md)| Narrows the listing to a single kind of entry, such as documents, spreadsheets, images or one type of room.  Omit it to list every kind the folder holds. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **roomId** | **kotlin.String**| Keeps only the entries that lie in this room, which matters when the listing being read gathers entries from  more than one of them. | [optional] |
| **folderType** | [**kotlin.collections.List&lt;kotlin.Int&gt;**](kotlin.Int.md)| Keeps only the folders of these kinds, each given as the number of a folder type; it is how a listing is  narrowed down to, say, the form-filling folders of a room. | [optional] [enum: 0, 1, 2, 3, 5, 6, 8, 10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42] |
| **excludeSubject** | **kotlin.Boolean**| Turns `userIdOrGroupId` around: with true the entries of that member or group are the ones left out, with  false they are the only ones kept. | [optional] |
| **applyFilterOption** | [**ApplyFilterOption**](.md)| Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered. | [optional] [enum: 0, 1, 2] |
| **withSubFolders** | **kotlin.Boolean**| Whether a narrowed request reaches into the subfolders: with true, which is what an omitted parameter means,  matching entries are gathered from the whole subtree, with false only the top level is read. It makes a  difference only once `filterType`, `userIdOrGroupId` or `filterValue` narrows the request, because an  unfiltered listing always shows the top level alone. | [optional] |
| **extension** | **kotlin.String**| Keeps only the files carrying one of these extensions, several of them separated by commas; the leading dot is  optional. | [optional] |
| **searchArea** | [**SearchArea**](.md)| Which area a listing that spans several of them is taken from - the active rooms, the archive, the room  templates or the form-filling rooms. A folder that belongs to one area only settles the area itself and  ignores the parameter. | [optional] [enum: Active, Archive, Any, RecentByLinks, Templates, Knowledge, ResultStorage, AiAgents, Forms, FormTemplates, AiHub, PrivateRooms] |
| **formsItemKey** | **kotlin.String**| Keeps only the completed forms whose form field of this name holds a value. Take the name from  `GET api/2.0/files/{folderId}/formfilter`, and use it in the folder that gathers the completed copies of a  form-filling room. | [optional] |
| **formsItemType** | **kotlin.String**| The kind of the form field named by `formsItemKey`, taken from the same list; the two are sent together. | [optional] |
| **count** | **kotlin.Int**| The size of one page of the listing. Pair it with `startIndex` to walk through the result, and compare the two  with `total` in the response to see when the last page has been read. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. A recognized value other than `CustomOrder` is also saved as  the default order of the account and reused by later listings that omit the parameter. `CustomOrder` and a  value matching none of the fields leave that saved order in place. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. It is saved together with `sortBy` as the default order  of the account, unless `sortBy` is `CustomOrder`. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The search string the listing is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the folder unfiltered. | [optional] |
| **location** | [**RequestLocation**](.md)| Where the entries of a tag-based listing have to live to be kept: `Room` keeps what lies in a room,  `Documents` what lies in a personal section, and `Link` what was reached through an external link that is  still valid. It shapes the Favorites and Recent listings and does nothing in an ordinary folder. | [optional] [enum: 1, 2, 3] |
| **metadataTemplateId** | **kotlin.Int**| The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  Supported for the rooms, the trash, the regular folders and the Shared with me, Recent and Favorites sections  (the third-party entries never carry metadata and are left out); the Templates and Private sections reject it with 400. | [optional] |
| **metadataFilters** | **kotlin.String**| The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq (the whole value) or contains (a part of it); a number or a date field takes range with inclusive bounds,  or gt, gte, lt, lte with the single bound in value; a choice field takes in. A date-only bound covers the whole day,  so to:2026-06-30 includes the values stored on 30 June and gt:2026-06-30 starts after it.  A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.  The same filter is taken as a typed request body by POST api/2.0/files/{folderId}/search. | [optional] |
| **includeHiddenMetadata** | **kotlin.Boolean**| Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. | [optional] |

### Return type

[**ThirdPartyFolderContentWrapper**](ThirdPartyFolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder whose contents are listed. Each section root has an operation of its own, such as  `GET api/2.0/files/@my`, and every other folder is opened by the identifier a listing gave for it.
val userIdOrGroupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read.
val sharedBy : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries this member shared, which narrows a shared listing down to what one  person handed out.
val filterType : FilterType = 1 // FilterType | Narrows the listing to a single kind of entry, such as documents, spreadsheets, images or one type of room.  Omit it to list every kind the folder holds.
val roomId : kotlin.String = sbox-42 // kotlin.String | Keeps only the entries that lie in this room, which matters when the listing being read gathers entries from  more than one of them.
val folderType : kotlin.collections.List<kotlin.Int> = [2] // kotlin.collections.List<kotlin.Int> | Keeps only the folders of these kinds, each given as the number of a folder type; it is how a listing is  narrowed down to, say, the form-filling folders of a room.
val excludeSubject : kotlin.Boolean = false // kotlin.Boolean | Turns `userIdOrGroupId` around: with true the entries of that member or group are the ones left out, with  false they are the only ones kept.
val applyFilterOption : ApplyFilterOption = 1 // ApplyFilterOption | Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered.
val withSubFolders : kotlin.Boolean = true // kotlin.Boolean | Whether a narrowed request reaches into the subfolders: with true, which is what an omitted parameter means,  matching entries are gathered from the whole subtree, with false only the top level is read. It makes a  difference only once `filterType`, `userIdOrGroupId` or `filterValue` narrows the request, because an  unfiltered listing always shows the top level alone.
val extension : kotlin.String = docx,pdf // kotlin.String | Keeps only the files carrying one of these extensions, several of them separated by commas; the leading dot is  optional.
val searchArea : SearchArea = 1 // SearchArea | Which area a listing that spans several of them is taken from - the active rooms, the archive, the room  templates or the form-filling rooms. A folder that belongs to one area only settles the area itself and  ignores the parameter.
val formsItemKey : kotlin.String = first_name // kotlin.String | Keeps only the completed forms whose form field of this name holds a value. Take the name from  `GET api/2.0/files/{folderId}/formfilter`, and use it in the folder that gathers the completed copies of a  form-filling room.
val formsItemType : kotlin.String = text // kotlin.String | The kind of the form field named by `formsItemKey`, taken from the same list; the two are sent together.
val count : kotlin.Int = 25 // kotlin.Int | The size of one page of the listing. Pair it with `startIndex` to walk through the result, and compare the two  with `total` in the response to see when the last page has been read.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. A recognized value other than `CustomOrder` is also saved as  the default order of the account and reused by later listings that omit the parameter. `CustomOrder` and a  value matching none of the fields leave that saved order in place.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered. It is saved together with `sortBy` as the default order  of the account, unless `sortBy` is `CustomOrder`.
val filterValue : kotlin.String = My Document // kotlin.String | The search string the listing is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the folder unfiltered.
val location : RequestLocation = 1 // RequestLocation | Where the entries of a tag-based listing have to live to be kept: `Room` keeps what lies in a room,  `Documents` what lies in a personal section, and `Link` what was reached through an external link that is  still valid. It shapes the Favorites and Recent listings and does nothing in an ordinary folder.
val metadataTemplateId : kotlin.Int = 1 // kotlin.Int | The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  Supported for the rooms, the trash, the regular folders and the Shared with me, Recent and Favorites sections  (the third-party entries never carry metadata and are left out); the Templates and Private sections reject it with 400.
val metadataFilters : kotlin.String = [{"fieldId":1,"op":"eq","value":"ACME"}] // kotlin.String | The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq (the whole value) or contains (a part of it); a number or a date field takes range with inclusive bounds,  or gt, gte, lt, lte with the single bound in value; a choice field takes in. A date-only bound covers the whole day,  so to:2026-06-30 includes the values stored on 30 June and gt:2026-06-30 starts after it.  A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.  The same filter is taken as a typed request body by POST api/2.0/files/{folderId}/search.
val includeHiddenMetadata : kotlin.Boolean = false // kotlin.Boolean | Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderContentWrapper = webService.getFolderByFolderId(folderId, userIdOrGroupId, sharedBy, filterType, roomId, folderType, excludeSubject, applyFilterOption, withSubFolders, extension, searchArea, formsItemKey, formsItemType, count, startIndex, sortBy, sortOrder, filterValue, location, metadataTemplateId, metadataFilters, includeHiddenMetadata)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderHistory"></a>
# **getFolderHistory**
> HistoryArrayWrapper getFolderHistory (kotlin.Int folderId, java.time.OffsetDateTime fromDate, java.time.OffsetDateTime toDate, kotlin.Int count, kotlin.Int startIndex)

Returns the history of a folder and of the entries inside it. Each record names the action, its time, and the  user who did it. The records of one action form one entry, and its other records are in `related`. The list  starts with the most recent entry. Paging with `startIndex` and `count` counts records, so a page can hold  fewer entries. The response headers carry the total number of records, and the body does not. Requires read  access to the folder. Other callers get 403. An AI project and the folders inside it have no history. For them  the call returns 403 to everyone. A caller who only fills forms in a form-filling folder sees only  the entries available to them. The call is read-only. If the folder does not exist,  the call returns 404. The call returns 400 if `count` is out of range or a date has a wrong format. To get  the history as a file, use `POST api/2.0/files/folder/{folderId}/log/report`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-history/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder whose activity log is read; the log covers the folder itself and the entries inside it. | |
| **fromDate** | **java.time.OffsetDateTime**| The earliest moment an entry may have, read in the time zone of the portal; left out, the log starts at the  oldest entry the portal still keeps. | [optional] |
| **toDate** | **java.time.OffsetDateTime**| The latest moment an entry may have, read in the time zone of the portal; left out, the log ends at the newest  entry. | [optional] |
| **count** | **kotlin.Int**| How many history records one page covers. | [optional] |
| **startIndex** | **kotlin.Int**| How many history records to skip before the page begins, counted from the newest one. To take the next page,  add the page size to it. | [optional] |

### Return type

[**HistoryArrayWrapper**](HistoryArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder whose activity log is read; the log covers the folder itself and the entries inside it.
val fromDate : java.time.OffsetDateTime = 2025-01-01T00:00:00.0000000Z // java.time.OffsetDateTime | The earliest moment an entry may have, read in the time zone of the portal; left out, the log starts at the  oldest entry the portal still keeps.
val toDate : java.time.OffsetDateTime = 2025-12-31T23:59:59.0000000Z // java.time.OffsetDateTime | The latest moment an entry may have, read in the time zone of the portal; left out, the log ends at the newest  entry.
val count : kotlin.Int = 25 // kotlin.Int | How many history records one page covers.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many history records to skip before the page begins, counted from the newest one. To take the next page,  add the page size to it.

launch(Dispatchers.IO) {
    val result : HistoryArrayWrapper = webService.getFolderHistory(folderId, fromDate, toDate, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderInfo"></a>
# **getFolderInfo**
> FolderWrapper getFolderInfo (kotlin.Int folderId)

Returns the properties of one folder or room, without its contents. Requires read access to the folder. Other  callers get 403. Without signing in, a caller needs an external link to the folder. Without such a link, the  call returns 401. The call is read-only. It does not clear the new-item marks of the folder. If the folder does  not exist, the call returns 404. To list the contents, use `GET api/2.0/files/{folderId}`. To get the chain of  parent folders, use `GET api/2.0/files/folder/{folderId}/path`. While the end-to-end encrypted rooms app is off,  a private room and its items also return 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

### Return type

[**FolderWrapper**](FolderWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.getFolderInfo(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderInfo-thirdparty"></a>
# **getFolderInfo** (third-party storage)
> ThirdPartyFolderWrapper getFolderInfo (kotlin.String folderId)

Returns the properties of one folder or room, without its contents. Requires read access to the folder. Other  callers get 403. Without signing in, a caller needs an external link to the folder. Without such a link, the  call returns 401. The call is read-only. It does not clear the new-item marks of the folder. If the folder does  not exist, the call returns 404. To list the contents, use `GET api/2.0/files/{folderId}`. To get the chain of  parent folders, use `GET api/2.0/files/folder/{folderId}/path`. While the end-to-end encrypted rooms app is off,  a private room and its items also return 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

### Return type

[**ThirdPartyFolderWrapper**](ThirdPartyFolderWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.getFolderInfo(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderLinks"></a>
# **getFolderLinks**
> FileShareArrayWrapper getFolderLinks (kotlin.Int id)

Returns the external links of a folder or a room, including the primary link. The call returns at most the first  100 links, without paging. Requires read access if the folder is a room. Other callers get 403. A caller who can  read the room but may not see its links gets an empty list. In other folders, a caller who cannot manage links  gets an empty list. In a public room, an unreadable folder returns 403. So an empty list does not prove that the  folder has no links. The call is read-only. If the folder does not exist, the call returns 404. To change or  revoke a link, pass its ID to `PUT api/2.0/files/folder/{id}/links`. To get only the primary link, use `GET  api/2.0/files/folder/{id}/link`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-links/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The folder or room whose external links are listed. | |

### Return type

[**FileShareArrayWrapper**](FileShareArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The folder or room whose external links are listed.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getFolderLinks(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderLinks-thirdparty"></a>
# **getFolderLinks** (third-party storage)
> FileShareArrayWrapper getFolderLinks (kotlin.String id)

Returns the external links of a folder or a room, including the primary link. The call returns at most the first  100 links, without paging. Requires read access if the folder is a room. Other callers get 403. A caller who can  read the room but may not see its links gets an empty list. In other folders, a caller who cannot manage links  gets an empty list. In a public room, an unreadable folder returns 403. So an empty list does not prove that the  folder has no links. The call is read-only. If the folder does not exist, the call returns 404. To change or  revoke a link, pass its ID to `PUT api/2.0/files/folder/{id}/links`. To get only the primary link, use `GET  api/2.0/files/folder/{id}/link`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-links/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The folder or room whose external links are listed. | |

### Return type

[**FileShareArrayWrapper**](FileShareArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The folder or room whose external links are listed.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getFolderLinks(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderPath"></a>
# **getFolderPath**
> FileEntryBaseArrayWrapper getFolderPath (kotlin.Int folderId)

Returns the chain of folders from the section root down to the given folder. The folder itself is the last  entry. Use it for a breadcrumb trail or to find the section of a folder. Requires read access to the folder.  Other callers get 403. The call is read-only. The chain has only the folders that the caller can see. So a user  with access to a deep folder gets a shorter chain than the room manager. The call returns the whole chain,  without paging. If the folder does not exist, the call returns 404. To list the contents of a folder, use  `GET api/2.0/files/{folderId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-path/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : FileEntryBaseArrayWrapper = webService.getFolderPath(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderPath-thirdparty"></a>
# **getFolderPath** (third-party storage)
> FileEntryBaseArrayWrapper getFolderPath (kotlin.String folderId)

Returns the chain of folders from the section root down to the given folder. The folder itself is the last  entry. Use it for a breadcrumb trail or to find the section of a folder. Requires read access to the folder.  Other callers get 403. The call is read-only. The chain has only the folders that the caller can see. So a user  with access to a deep folder gets a shorter chain than the room manager. The call returns the whole chain,  without paging. If the folder does not exist, the call returns 404. To list the contents of a folder, use  `GET api/2.0/files/{folderId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-path/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : FileEntryBaseArrayWrapper = webService.getFolderPath(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderPrimaryExternalLink"></a>
# **getFolderPrimaryExternalLink**
> FileShareWrapper getFolderPrimaryExternalLink (kotlin.Int id, kotlin.Int count, kotlin.Int startIndex)

Returns the primary external link of a folder or a room, and creates it if the folder has none. A new link gives  read access, with no password and no expiry. Read the address from `sharedTo.shareLink`. Requires the right to  manage the links of the folder. Other callers get 403. The room manager has this right, but a user with read  access does not. In a private room, the call never creates a link and returns 403 if the folder has none. A  caller who is not signed in and has no external link gets 401. The first call can change data. Later calls are  read-only and return the same link. If the primary link was revoked, the call returns 404 and creates no new  one. If the folder does not exist, the call also returns 404. If a string `id` points to a storage account that  is not connected, the call returns 400. To list all external links of the folder, use `GET  api/2.0/files/folder/{id}/links`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-primary-external-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. | |
| **count** | **kotlin.Int**| How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. | [optional] |
| **startIndex** | **kotlin.Int**| How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. | [optional] |

### Return type

[**FileShareWrapper**](FileShareWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val id : kotlin.Int = 10 // kotlin.Int | The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
val count : kotlin.Int = 25 // kotlin.Int | How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.getFolderPrimaryExternalLink(id, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderPrimaryExternalLink-thirdparty"></a>
# **getFolderPrimaryExternalLink** (third-party storage)
> FileShareWrapper getFolderPrimaryExternalLink (kotlin.String id, kotlin.Int count, kotlin.Int startIndex)

Returns the primary external link of a folder or a room, and creates it if the folder has none. A new link gives  read access, with no password and no expiry. Read the address from `sharedTo.shareLink`. Requires the right to  manage the links of the folder. Other callers get 403. The room manager has this right, but a user with read  access does not. In a private room, the call never creates a link and returns 403 if the folder has none. A  caller who is not signed in and has no external link gets 401. The first call can change data. Later calls are  read-only and return the same link. If the primary link was revoked, the call returns 404 and creates no new  one. If the folder does not exist, the call also returns 404. If a string `id` points to a storage account that  is not connected, the call returns 400. To list all external links of the folder, use `GET  api/2.0/files/folder/{id}/links`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-primary-external-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. | |
| **count** | **kotlin.Int**| How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. | [optional] |
| **startIndex** | **kotlin.Int**| How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. | [optional] |

### Return type

[**FileShareWrapper**](FileShareWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
val count : kotlin.Int = 25 // kotlin.Int | How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.getFolderPrimaryExternalLink(id, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolders"></a>
# **getFolders**
> FileEntryBaseArrayWrapper getFolders (kotlin.Int folderId)

Returns the subfolders directly inside a folder, ordered by title. The list has no files and no contents of the  subfolders. Requires read access to the folder. Other callers get 403. The call is read-only, and it does not  clear the new-item marks. The list has only the subfolders that the caller can see. The call returns the  whole list in one response, without paging and filters. If the folder does not exist or was deleted for good, the call  returns 404. To page, filter, or get the files too, use `GET api/2.0/files/{folderId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folders/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : FileEntryBaseArrayWrapper = webService.getFolders(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolders-thirdparty"></a>
# **getFolders** (third-party storage)
> FileEntryBaseArrayWrapper getFolders (kotlin.String folderId)

Returns the subfolders directly inside a folder, ordered by title. The list has no files and no contents of the  subfolders. Requires read access to the folder. Other callers get 403. The call is read-only, and it does not  clear the new-item marks. The list has only the subfolders that the caller can see. The call returns the  whole list in one response, without paging and filters. If the folder does not exist or was deleted for good, the call  returns 404. To page, filter, or get the files too, use `GET api/2.0/files/{folderId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folders/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : FileEntryBaseArrayWrapper = webService.getFolders(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFormsFolder"></a>
# **getFormsFolder**
> FolderContentWrapper getFormsFolder (java.util.UUID userIdOrGroupId, FilterType filterType, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue, kotlin.Int metadataTemplateId, kotlin.String metadataFilters, kotlin.Boolean includeHiddenMetadata)

Returns one page of the Forms section, the list of form-filling rooms that the caller can read. The  call does not open the rooms, so `files` is empty. To read a room, use `GET api/2.0/files/{folderId}` with  its ID. Any signed-in user can call it. The call is read-only, but a valid `sortBy` becomes the  account's default order. The `CustomOrder` value is not saved. The `total` field counts all matching rooms. The  call returns 400 if `metadataTemplateId` or `metadataFilters` names an unknown template or field, or has a  malformed condition. In `GET api/2.0/files/rooms`, these rooms show only when `searchArea` is `Forms`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-forms-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userIdOrGroupId** | **java.util.UUID**| Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. | [optional] |
| **filterType** | [**FilterType**](.md)| Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **count** | **kotlin.Int**| The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The search string the section is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the section unfiltered. | [optional] |
| **metadataTemplateId** | **kotlin.Int**| The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. | [optional] |
| **metadataFilters** | **kotlin.String**| The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. | [optional] |
| **includeHiddenMetadata** | **kotlin.Boolean**| Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. | [optional] |

### Return type

[**FolderContentWrapper**](FolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val userIdOrGroupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read.
val filterType : FilterType = 1 // FilterType | Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds.
val count : kotlin.Int = 25 // kotlin.Int | The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered.
val filterValue : kotlin.String = My Document // kotlin.String | The search string the section is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the section unfiltered.
val metadataTemplateId : kotlin.Int = 1 // kotlin.Int | The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set.
val metadataFilters : kotlin.String = [{"fieldId":1,"op":"eq","value":"ACME"}] // kotlin.String | The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.
val includeHiddenMetadata : kotlin.Boolean = false // kotlin.Boolean | Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.getFormsFolder(userIdOrGroupId, filterType, count, startIndex, sortBy, sortOrder, filterValue, metadataTemplateId, metadataFilters, includeHiddenMetadata)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getMyFolder"></a>
# **getMyFolder**
> FolderContentWrapper getMyFolder (java.util.UUID userIdOrGroupId, FilterType filterType, ApplyFilterOption applyFilterOption, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue, kotlin.Int metadataTemplateId, kotlin.String metadataFilters, kotlin.Boolean includeHiddenMetadata)

Returns one page of the caller's personal My documents section. Other members  do not see its entries until the owner shares them. Any signed-in user can call it. A guest usually has no  personal section, and the call then returns 404. The call is read-only, but a valid `sortBy` becomes  the account's default order. The `CustomOrder` value is not saved. Without filters, the call lists only the top  level of the section. With `filterType`, `userIdOrGroupId`, `filterValue`, or a metadata filter, it searches the  whole section. It matches `filterValue` against titles and indexed document content. A new file can be missing  from that search until the portal indexes it. The `total` field counts all matching entries. The call returns  400 if `metadataTemplateId` or `metadataFilters` names an unknown template or field, or has a malformed  condition. To open a folder of the section, use `GET api/2.0/files/{folderId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-my-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userIdOrGroupId** | **java.util.UUID**| Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. | [optional] |
| **filterType** | [**FilterType**](.md)| Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **applyFilterOption** | [**ApplyFilterOption**](.md)| Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered. | [optional] [enum: 0, 1, 2] |
| **count** | **kotlin.Int**| The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The text to search for in the section. Omit it to list the section unfiltered. | [optional] |
| **metadataTemplateId** | **kotlin.Int**| The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. | [optional] |
| **metadataFilters** | **kotlin.String**| The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. | [optional] |
| **includeHiddenMetadata** | **kotlin.Boolean**| Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. | [optional] |

### Return type

[**FolderContentWrapper**](FolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val userIdOrGroupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read.
val filterType : FilterType = 1 // FilterType | Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds.
val applyFilterOption : ApplyFilterOption = 1 // ApplyFilterOption | Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered.
val count : kotlin.Int = 25 // kotlin.Int | The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered.
val filterValue : kotlin.String = My Document // kotlin.String | The text to search for in the section. Omit it to list the section unfiltered.
val metadataTemplateId : kotlin.Int = 1 // kotlin.Int | The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set.
val metadataFilters : kotlin.String = [{"fieldId":1,"op":"eq","value":"ACME"}] // kotlin.String | The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.
val includeHiddenMetadata : kotlin.Boolean = false // kotlin.Boolean | Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.getMyFolder(userIdOrGroupId, filterType, applyFilterOption, count, startIndex, sortBy, sortOrder, filterValue, metadataTemplateId, metadataFilters, includeHiddenMetadata)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getNewFolderItems"></a>
# **getNewFolderItems**
> FileEntryBaseArrayWrapper getNewFolderItems (kotlin.Int folderId)

Returns the entries of a folder that are new for the caller. These are files and folders created or changed  since the caller last opened the folder. The list starts with the most recently changed entry. Each user gets  their own list. Requires read access to the folder. Other callers get 403. The call is read-only. It does not  clear the new-item marks, so a repeated call returns the same entries. To clear them, open the folder with  `GET api/2.0/files/{folderId}`. A mark disappears when its entry is deleted or moved out of reach. The call  returns the whole list in one response, without paging and filters. It also returns 403 for a folder in the trash. If  the folder does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-new-folder-items/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : FileEntryBaseArrayWrapper = webService.getNewFolderItems(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getNewFolderItems-thirdparty"></a>
# **getNewFolderItems** (third-party storage)
> FileEntryBaseArrayWrapper getNewFolderItems (kotlin.String folderId)

Returns the entries of a folder that are new for the caller. These are files and folders created or changed  since the caller last opened the folder. The list starts with the most recently changed entry. Each user gets  their own list. Requires read access to the folder. Other callers get 403. The call is read-only. It does not  clear the new-item marks, so a repeated call returns the same entries. To clear them, open the folder with  `GET api/2.0/files/{folderId}`. A mark disappears when its entry is deleted or moved out of reach. The call  returns the whole list in one response, without paging and filters. It also returns 403 for a folder in the trash. If  the folder does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-new-folder-items/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : FileEntryBaseArrayWrapper = webService.getNewFolderItems(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getPrivateRoomsFolder"></a>
# **getPrivateRoomsFolder**
> FolderContentWrapper getPrivateRoomsFolder (java.util.UUID userIdOrGroupId, FilterType filterType, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue, kotlin.Int metadataTemplateId, kotlin.String metadataFilters, kotlin.Boolean includeHiddenMetadata)

Returns the private rooms section: the flat list of end-to-end encrypted rooms the caller is a member of. Such  rooms are stored under the Rooms tree but are surfaced only here, so `GET api/2.0/files/rooms` leaves them out of  the active area and lists them when `searchArea` names the private rooms area instead. An administrator who is not  a member does not see a private room here either. The section is not expanded into room content, so `folders`  carries the rooms while `files` comes back empty; to read what is inside one of them, call  `GET api/2.0/files/{folderId}` with the room identifier. Nothing is modified, though passing `sortBy` saves the  requested order as the default order for this account. The `CustomOrder` value is not saved. `filterType`,  `filterValue`, `userIdOrGroupId` and the sorting parameters narrow and order the room list, `metadataTemplateId`  and `metadataFilters` keep only the rooms carrying the template and matching the conditions, `count` and  `startIndex` page through it, `total` reports how many rooms match the request in full, and `current` describes  the section folder itself. Archived private rooms stay in the archive area; narrow it with `privacyFilter` of  `GET api/2.0/files/rooms`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-private-rooms-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userIdOrGroupId** | **java.util.UUID**| Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. | [optional] |
| **filterType** | [**FilterType**](.md)| Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **count** | **kotlin.Int**| The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The search string the section is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the section unfiltered. | [optional] |
| **metadataTemplateId** | **kotlin.Int**| The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. | [optional] |
| **metadataFilters** | **kotlin.String**| The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. | [optional] |
| **includeHiddenMetadata** | **kotlin.Boolean**| Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. | [optional] |

### Return type

[**FolderContentWrapper**](FolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val userIdOrGroupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read.
val filterType : FilterType = 1 // FilterType | Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds.
val count : kotlin.Int = 25 // kotlin.Int | The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered.
val filterValue : kotlin.String = My Document // kotlin.String | The search string the section is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the section unfiltered.
val metadataTemplateId : kotlin.Int = 1 // kotlin.Int | The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set.
val metadataFilters : kotlin.String = [{"fieldId":1,"op":"eq","value":"ACME"}] // kotlin.String | The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.
val includeHiddenMetadata : kotlin.Boolean = false // kotlin.Boolean | Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.getPrivateRoomsFolder(userIdOrGroupId, filterType, count, startIndex, sortBy, sortOrder, filterValue, metadataTemplateId, metadataFilters, includeHiddenMetadata)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRecentFolder"></a>
# **getRecentFolder**
> FolderContentWrapper getRecentFolder (java.util.UUID userIdOrGroupId, FilterType filterType, kotlin.Boolean excludeSubject, ApplyFilterOption applyFilterOption, SearchArea searchArea, kotlin.collections.List<kotlin.String> extension, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue, kotlin.Int metadataTemplateId, kotlin.String metadataFilters, kotlin.Boolean includeHiddenMetadata)

Returns one page of the files that the caller opened recently. Each account has its own history, and the  section holds files only, so `folders` is empty. Any signed-in user can call it. The call is read-only, but  a valid `sortBy` becomes the account's default order. The `CustomOrder` value is not saved. The call always  sorts the list by the last opening time, newest first. So `sortBy` and `sortOrder` do not change the order here.  Without `searchArea`, or with `Active`, the call lists files from personal sections and rooms, except  form-filling rooms. With `searchArea` set to `Forms`, it lists only files from form-filling rooms. If  `searchArea` is `PrivateRooms`, the call returns 400. Any other `searchArea` value lists all recent files. The  call ignores `applyFilterOption`. The `total` field counts all matching files. The call also returns 400 if  `metadataTemplateId` or `metadataFilters` names an unknown template or field, or has a malformed condition. The  portal adds a file to the section when the caller opens it. To add a file without opening it, use `POST  api/2.0/files/file/{fileId}/recent`. To clear the history, use `DELETE api/2.0/files/recent`. This call works  whether `PUT api/2.0/files/displayrecent` shows or hides the section.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-recent-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userIdOrGroupId** | **java.util.UUID**| Restricts the listing to the files authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list the whole history. | [optional] |
| **filterType** | [**FilterType**](.md)| Narrows the listing to a single kind of file, such as documents, spreadsheets or images. Omit it to list every  kind the history holds. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **excludeSubject** | **kotlin.Boolean**| Inverts `userIdOrGroupId`: with `true` the files of that member or group are the ones left out of the listing  instead of the only ones kept. | [optional] |
| **applyFilterOption** | [**ApplyFilterOption**](.md)| Accepted for compatibility with the other folder listings and ignored: the Recent section holds files only. | [optional] [enum: 0, 1, 2] |
| **searchArea** | [**SearchArea**](.md)| The section of the portal that the recent files must come from. `Active`, which is what an omitted parameter  means, stands for the personal sections and the rooms other than form-filling rooms; `Forms` stands for the  form-filling rooms. | [optional] [enum: Active, Archive, Any, RecentByLinks, Templates, Knowledge, ResultStorage, AiAgents, Forms, FormTemplates, AiHub, PrivateRooms] |
| **extension** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The file extensions the listing is limited to, matched against the end of the file name. The leading dot is  optional, and the parameter is repeated once per extension. | [optional] |
| **count** | **kotlin.Int**| The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The search string the history is filtered by: it is matched as a substring of file titles and against the  indexed document content as well. Omit it to list the whole history. | [optional] |
| **metadataTemplateId** | **kotlin.Int**| The ID of the metadata template the recent files must be assigned to. On its own it narrows the listing to the files  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party files never carry metadata and are left out when the filter is set. | [optional] |
| **metadataFilters** | **kotlin.String**| The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. | [optional] |
| **includeHiddenMetadata** | **kotlin.Boolean**| Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. | [optional] |

### Return type

[**FolderContentWrapper**](FolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val userIdOrGroupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the files authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list the whole history.
val filterType : FilterType = 1 // FilterType | Narrows the listing to a single kind of file, such as documents, spreadsheets or images. Omit it to list every  kind the history holds.
val excludeSubject : kotlin.Boolean = false // kotlin.Boolean | Inverts `userIdOrGroupId`: with `true` the files of that member or group are the ones left out of the listing  instead of the only ones kept.
val applyFilterOption : ApplyFilterOption = 1 // ApplyFilterOption | Accepted for compatibility with the other folder listings and ignored: the Recent section holds files only.
val searchArea : SearchArea = 8 // SearchArea | The section of the portal that the recent files must come from. `Active`, which is what an omitted parameter  means, stands for the personal sections and the rooms other than form-filling rooms; `Forms` stands for the  form-filling rooms.
val extension : kotlin.collections.List<kotlin.String> = .docx // kotlin.collections.List<kotlin.String> | The file extensions the listing is limited to, matched against the end of the file name. The leading dot is  optional, and the parameter is repeated once per extension.
val count : kotlin.Int = 25 // kotlin.Int | The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered.
val filterValue : kotlin.String = My Document // kotlin.String | The search string the history is filtered by: it is matched as a substring of file titles and against the  indexed document content as well. Omit it to list the whole history.
val metadataTemplateId : kotlin.Int = 1 // kotlin.Int | The ID of the metadata template the recent files must be assigned to. On its own it narrows the listing to the files  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party files never carry metadata and are left out when the filter is set.
val metadataFilters : kotlin.String = [{"fieldId":1,"op":"eq","value":"ACME"}] // kotlin.String | The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.
val includeHiddenMetadata : kotlin.Boolean = false // kotlin.Boolean | Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.getRecentFolder(userIdOrGroupId, filterType, excludeSubject, applyFilterOption, searchArea, extension, count, startIndex, sortBy, sortOrder, filterValue, metadataTemplateId, metadataFilters, includeHiddenMetadata)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getReportFolderHistory"></a>
# **getReportFolderHistory**
> DocumentBuilderTaskWrapper getReportFolderHistory (kotlin.Int folderId)

Returns the state of the history report that the caller started for a folder. Each caller sees only their own  report. Any user with read access to the folder can call it, except a guest. Other callers get 403. For an AI  project and the folders inside it, the call returns 403. The call is read-only. This is the call to poll  after `POST api/2.0/files/folder/{folderId}/log/report`. Repeat it  until `isCompleted` is true. It becomes true however the job ends. If the job fails, `error` gives the reason.  After a success, `resultFileId`, `resultFileName`, and `resultFileUrl` name the file in My  documents. If the caller has no report for this folder, the response is empty. If the folder does not exist,  the call returns 404. It returns 402 if the login history and audit trail section is turned off for the  portal.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-report-folder-history/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The ID of the folder that was passed to              `POST api/2.0/files/folder/{folderId}/log/report`. | |

### Return type

[**DocumentBuilderTaskWrapper**](DocumentBuilderTaskWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 56 // kotlin.Int | The ID of the folder that was passed to              `POST api/2.0/files/folder/{folderId}/log/report`.

launch(Dispatchers.IO) {
    val result : DocumentBuilderTaskWrapper = webService.getReportFolderHistory(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRootFolders"></a>
# **getRootFolders**
> FolderContentArrayWrapper getRootFolders (java.util.UUID userIdOrGroupId, FilterType filterType, kotlin.Boolean withoutTrash, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue)

Returns every top-level section that the caller can see, each with its first page of content. Sections come  in this order: Favorites, Recent, Shared with me, My documents, Trash, Rooms, Forms, and  Archive. While the private rooms app is on, Private rooms comes before Archive. While AI access is on for  the portal, the AI agents and AI hub sections follow. AI hub lists at most five AI projects that the caller  created or was invited to. Pinned projects come first, then the others. Each group is sorted by `updated`,  newest first. The list has  Recent only after `PUT api/2.0/files/displayrecent` turns it on. It skips My documents if the account has  none, which is usual for a guest. To skip Trash, set `withoutTrash` to `true`. Any signed-in user can call  it. The call is read-only, but a valid `sortBy` becomes the account's default order. The `CustomOrder` value is  not saved. It does not clear new-item marks. The filters, `count`, and `startIndex` apply to each section except  AI hub. So `count=1` returns one entry per other section, each with its own `total`. For AI hub, `total` is the  number of listed projects. This is the most expensive listing of the module. When you need one section, read it  directly, for example with `GET api/2.0/files/@my`. The call returns 400 if `count` is outside its allowed  range.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-root-folders/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userIdOrGroupId** | **java.util.UUID**| Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. | [optional] |
| **filterType** | [**FilterType**](.md)| Narrows the content listed inside every returned section to a single kind of entry, such as documents, images  or one type of room. Omit it to list every kind the sections hold. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **withoutTrash** | **kotlin.Boolean**| Set it to `true` to leave the Trash section out of the returned set of sections; with `false`, or when the  parameter is omitted, the section is returned whenever the account has one of its own. | [optional] |
| **count** | **kotlin.Int**| The size of the content page returned for each section separately, so a value of 1 yields one entry per  section rather than one entry in total. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries skipped in each section before its page begins; add `count` to it to ask for  the next page of every section. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The search string the content of every section is filtered by: it is matched as a substring of entry titles  and, for files, against the indexed document content as well. Omit it to list the sections unfiltered. | [optional] |

### Return type

[**FolderContentArrayWrapper**](FolderContentArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val userIdOrGroupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read.
val filterType : FilterType = 1 // FilterType | Narrows the content listed inside every returned section to a single kind of entry, such as documents, images  or one type of room. Omit it to list every kind the sections hold.
val withoutTrash : kotlin.Boolean = false // kotlin.Boolean | Set it to `true` to leave the Trash section out of the returned set of sections; with `false`, or when the  parameter is omitted, the section is returned whenever the account has one of its own.
val count : kotlin.Int = 25 // kotlin.Int | The size of the content page returned for each section separately, so a value of 1 yields one entry per  section rather than one entry in total.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries skipped in each section before its page begins; add `count` to it to ask for  the next page of every section.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered.
val filterValue : kotlin.String = My Document // kotlin.String | The search string the content of every section is filtered by: it is matched as a substring of entry titles  and, for files, against the indexed document content as well. Omit it to list the sections unfiltered.

launch(Dispatchers.IO) {
    val result : FolderContentArrayWrapper = webService.getRootFolders(userIdOrGroupId, filterType, withoutTrash, count, startIndex, sortBy, sortOrder, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getTrashFolder"></a>
# **getTrashFolder**
> FolderContentWrapper getTrashFolder (java.util.UUID userIdOrGroupId, FilterType filterType, ApplyFilterOption applyFilterOption, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue, kotlin.Int metadataTemplateId, kotlin.String metadataFilters, kotlin.Boolean includeHiddenMetadata)

Returns one page of the caller's Trash section, which holds the entries that this account deleted. Each  account has its own trash. Any signed-in user can call it. An account without its own trash gets 404. The call  is read-only, but a valid `sortBy` becomes the account's default order. The `CustomOrder` value is not saved.  The call lists only the top level, so it does not expand deleted folders. It matches `filterValue` against  titles only, not document content. The `total` field counts all matching entries. The call returns 400 if  `metadataTemplateId` or `metadataFilters` names an unknown template or field, or has a malformed condition. To  restore an entry, move it with `PUT api/2.0/files/fileops/move`. To delete all entries for good, use `PUT  api/2.0/files/fileops/emptytrash`. Both calls start a background job. Then repeat `GET api/2.0/files/fileops`  until `finished` is true.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-trash-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userIdOrGroupId** | **java.util.UUID**| Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. | [optional] |
| **filterType** | [**FilterType**](.md)| Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **applyFilterOption** | [**ApplyFilterOption**](.md)| Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered. | [optional] [enum: 0, 1, 2] |
| **count** | **kotlin.Int**| The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The text to search for in the section. Omit it to list the section unfiltered. | [optional] |
| **metadataTemplateId** | **kotlin.Int**| The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. | [optional] |
| **metadataFilters** | **kotlin.String**| The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. | [optional] |
| **includeHiddenMetadata** | **kotlin.Boolean**| Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. | [optional] |

### Return type

[**FolderContentWrapper**](FolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val userIdOrGroupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read.
val filterType : FilterType = 1 // FilterType | Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds.
val applyFilterOption : ApplyFilterOption = 1 // ApplyFilterOption | Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered.
val count : kotlin.Int = 25 // kotlin.Int | The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered.
val filterValue : kotlin.String = My Document // kotlin.String | The text to search for in the section. Omit it to list the section unfiltered.
val metadataTemplateId : kotlin.Int = 1 // kotlin.Int | The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set.
val metadataFilters : kotlin.String = [{"fieldId":1,"op":"eq","value":"ACME"}] // kotlin.String | The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.
val includeHiddenMetadata : kotlin.Boolean = false // kotlin.Boolean | Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.getTrashFolder(userIdOrGroupId, filterType, applyFilterOption, count, startIndex, sortBy, sortOrder, filterValue, metadataTemplateId, metadataFilters, includeHiddenMetadata)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="insertFile"></a>
# **insertFile**
> FileWrapper insertFile (kotlin.Int folderId, java.io.File insertFileFile, kotlin.String insertFileTitle, kotlin.Boolean insertFileCreateNewIfExist, kotlin.Boolean insertFileKeepConvertStatus, kotlin.Boolean insertFileStreamCanRead, kotlin.Boolean insertFileStreamCanWrite, kotlin.Boolean insertFileStreamCanSeek, kotlin.Boolean insertFileStreamCanTimeout, kotlin.Long insertFileStreamLength, kotlin.Long insertFileStreamPosition, kotlin.Int insertFileStreamReadTimeout, kotlin.Int insertFileStreamWriteTimeout)

Uploads a file to the folder in one request and names it by `title`. The content can be a multipart part or  the raw request body. To name the file by the uploaded part, use `POST api/2.0/files/{folderId}/upload`.  Requires the right to create content in the folder. Other callers get 403. In a room, its owner, room managers,  and content creators have it. A guest has it there only as a content creator. In My documents, the owner and  anyone with read and write access to the folder have it. A section root, an archived or private room, and an  AI agent or AI project root also return 403. The call changes data. It removes characters that a title cannot  have and shortens a long name. If the folder has a file with this name, `createNewIfExist` true stores a copy  with a numeric suffix. With false, the call adds a new version to that file if the caller can edit it.  Otherwise, it stores a second file with the same name. A guest never adds a version this way. So a repeated  call adds another version or another file. A `version` above 1 in the response means that the call added a  version. The portal converts some formats in the background after the upload. To read that result with  `GET api/2.0/files/file/{fileId}/checkconversion`, pass `keepConvertStatus`. A missing folder returns 404.  The call returns 402 if the file is over the upload limit or a storage quota. If the installation does not  allow uploads with this extension, the call returns 415. If the file is not a PDF and the room is a  form-filling room, the call returns 403. To upload a large file, use `POST api/2.0/files/{folderId}/session`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/insert-file/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not. | |
| **insertFileFile** | **java.io.File**| The content to store, sent as a `multipart/form-data` part. The same content may instead be sent as the raw  request body, which is what a client that cannot build a form does; when both are present the form part wins. | [optional] |
| **insertFileTitle** | **kotlin.String**| The name to store the file under, extension included. It wins over the name of the uploaded part, which is the  reason to choose this operation over the plain upload, and it is the only name available when the content  arrives as a raw body. Characters a title cannot hold are replaced with underscores and the name is cut to 170  characters before the file is stored. | [optional] |
| **insertFileCreateNewIfExist** | **kotlin.Boolean**| Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. | [optional] |
| **insertFileKeepConvertStatus** | **kotlin.Boolean**| Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. | [optional] |
| **insertFileStreamCanRead** | **kotlin.Boolean**|  | [optional] |
| **insertFileStreamCanWrite** | **kotlin.Boolean**|  | [optional] |
| **insertFileStreamCanSeek** | **kotlin.Boolean**|  | [optional] |
| **insertFileStreamCanTimeout** | **kotlin.Boolean**|  | [optional] |
| **insertFileStreamLength** | **kotlin.Long**|  | [optional] |
| **insertFileStreamPosition** | **kotlin.Long**|  | [optional] |
| **insertFileStreamReadTimeout** | **kotlin.Int**|  | [optional] |
| **insertFileStreamWriteTimeout** | **kotlin.Int**|  | [optional] |

### Return type

[**FileWrapper**](FileWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
val insertFileFile : java.io.File = BINARY_DATA_HERE // java.io.File | The content to store, sent as a `multipart/form-data` part. The same content may instead be sent as the raw  request body, which is what a client that cannot build a form does; when both are present the form part wins.
val insertFileTitle : kotlin.String = insertFileTitle_example // kotlin.String | The name to store the file under, extension included. It wins over the name of the uploaded part, which is the  reason to choose this operation over the plain upload, and it is the only name available when the content  arrives as a raw body. Characters a title cannot hold are replaced with underscores and the name is cut to 170  characters before the file is stored.
val insertFileCreateNewIfExist : kotlin.Boolean = true // kotlin.Boolean | Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title.
val insertFileKeepConvertStatus : kotlin.Boolean = true // kotlin.Boolean | Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing.
val insertFileStreamCanRead : kotlin.Boolean = true // kotlin.Boolean | 
val insertFileStreamCanWrite : kotlin.Boolean = true // kotlin.Boolean | 
val insertFileStreamCanSeek : kotlin.Boolean = true // kotlin.Boolean | 
val insertFileStreamCanTimeout : kotlin.Boolean = true // kotlin.Boolean | 
val insertFileStreamLength : kotlin.Long = 789 // kotlin.Long | 
val insertFileStreamPosition : kotlin.Long = 789 // kotlin.Long | 
val insertFileStreamReadTimeout : kotlin.Int = 56 // kotlin.Int | 
val insertFileStreamWriteTimeout : kotlin.Int = 56 // kotlin.Int | 

launch(Dispatchers.IO) {
    val result : FileWrapper = webService.insertFile(folderId, insertFileFile, insertFileTitle, insertFileCreateNewIfExist, insertFileKeepConvertStatus, insertFileStreamCanRead, insertFileStreamCanWrite, insertFileStreamCanSeek, insertFileStreamCanTimeout, insertFileStreamLength, insertFileStreamPosition, insertFileStreamReadTimeout, insertFileStreamWriteTimeout)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json


<a id="insertFile-thirdparty"></a>
# **insertFile** (third-party storage)
> ThirdPartyFileWrapper insertFile (kotlin.String folderId, java.io.File insertFileFile, kotlin.String insertFileTitle, kotlin.Boolean insertFileCreateNewIfExist, kotlin.Boolean insertFileKeepConvertStatus, kotlin.Boolean insertFileStreamCanRead, kotlin.Boolean insertFileStreamCanWrite, kotlin.Boolean insertFileStreamCanSeek, kotlin.Boolean insertFileStreamCanTimeout, kotlin.Long insertFileStreamLength, kotlin.Long insertFileStreamPosition, kotlin.Int insertFileStreamReadTimeout, kotlin.Int insertFileStreamWriteTimeout)

Uploads a file to the folder in one request and names it by `title`. The content can be a multipart part or  the raw request body. To name the file by the uploaded part, use `POST api/2.0/files/{folderId}/upload`.  Requires the right to create content in the folder. Other callers get 403. In a room, its owner, room managers,  and content creators have it. A guest has it there only as a content creator. In My documents, the owner and  anyone with read and write access to the folder have it. A section root, an archived or private room, and an  AI agent or AI project root also return 403. The call changes data. It removes characters that a title cannot  have and shortens a long name. If the folder has a file with this name, `createNewIfExist` true stores a copy  with a numeric suffix. With false, the call adds a new version to that file if the caller can edit it.  Otherwise, it stores a second file with the same name. A guest never adds a version this way. So a repeated  call adds another version or another file. A `version` above 1 in the response means that the call added a  version. The portal converts some formats in the background after the upload. To read that result with  `GET api/2.0/files/file/{fileId}/checkconversion`, pass `keepConvertStatus`. A missing folder returns 404.  The call returns 402 if the file is over the upload limit or a storage quota. If the installation does not  allow uploads with this extension, the call returns 415. If the file is not a PDF and the room is a  form-filling room, the call returns 403. To upload a large file, use `POST api/2.0/files/{folderId}/session`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/insert-file/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not. | |
| **insertFileFile** | **java.io.File**| The content to store, sent as a `multipart/form-data` part. The same content may instead be sent as the raw  request body, which is what a client that cannot build a form does; when both are present the form part wins. | [optional] |
| **insertFileTitle** | **kotlin.String**| The name to store the file under, extension included. It wins over the name of the uploaded part, which is the  reason to choose this operation over the plain upload, and it is the only name available when the content  arrives as a raw body. Characters a title cannot hold are replaced with underscores and the name is cut to 170  characters before the file is stored. | [optional] |
| **insertFileCreateNewIfExist** | **kotlin.Boolean**| Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. | [optional] |
| **insertFileKeepConvertStatus** | **kotlin.Boolean**| Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. | [optional] |
| **insertFileStreamCanRead** | **kotlin.Boolean**|  | [optional] |
| **insertFileStreamCanWrite** | **kotlin.Boolean**|  | [optional] |
| **insertFileStreamCanSeek** | **kotlin.Boolean**|  | [optional] |
| **insertFileStreamCanTimeout** | **kotlin.Boolean**|  | [optional] |
| **insertFileStreamLength** | **kotlin.Long**|  | [optional] |
| **insertFileStreamPosition** | **kotlin.Long**|  | [optional] |
| **insertFileStreamReadTimeout** | **kotlin.Int**|  | [optional] |
| **insertFileStreamWriteTimeout** | **kotlin.Int**|  | [optional] |

### Return type

[**ThirdPartyFileWrapper**](ThirdPartyFileWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
val insertFileFile : java.io.File = BINARY_DATA_HERE // java.io.File | The content to store, sent as a `multipart/form-data` part. The same content may instead be sent as the raw  request body, which is what a client that cannot build a form does; when both are present the form part wins.
val insertFileTitle : kotlin.String = insertFileTitle_example // kotlin.String | The name to store the file under, extension included. It wins over the name of the uploaded part, which is the  reason to choose this operation over the plain upload, and it is the only name available when the content  arrives as a raw body. Characters a title cannot hold are replaced with underscores and the name is cut to 170  characters before the file is stored.
val insertFileCreateNewIfExist : kotlin.Boolean = true // kotlin.Boolean | Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title.
val insertFileKeepConvertStatus : kotlin.Boolean = true // kotlin.Boolean | Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing.
val insertFileStreamCanRead : kotlin.Boolean = true // kotlin.Boolean | 
val insertFileStreamCanWrite : kotlin.Boolean = true // kotlin.Boolean | 
val insertFileStreamCanSeek : kotlin.Boolean = true // kotlin.Boolean | 
val insertFileStreamCanTimeout : kotlin.Boolean = true // kotlin.Boolean | 
val insertFileStreamLength : kotlin.Long = 789 // kotlin.Long | 
val insertFileStreamPosition : kotlin.Long = 789 // kotlin.Long | 
val insertFileStreamReadTimeout : kotlin.Int = 56 // kotlin.Int | 
val insertFileStreamWriteTimeout : kotlin.Int = 56 // kotlin.Int | 

launch(Dispatchers.IO) {
    val result : ThirdPartyFileWrapper = webService.insertFile(folderId, insertFileFile, insertFileTitle, insertFileCreateNewIfExist, insertFileKeepConvertStatus, insertFileStreamCanRead, insertFileStreamCanWrite, insertFileStreamCanSeek, insertFileStreamCanTimeout, insertFileStreamLength, insertFileStreamPosition, insertFileStreamReadTimeout, insertFileStreamWriteTimeout)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json


<a id="insertFileToMyFromBody"></a>
# **insertFileToMyFromBody**
> FileWrapper insertFileToMyFromBody (java.io.File file, kotlin.String title, kotlin.Boolean createNewIfExist, kotlin.Boolean keepConvertStatus, kotlin.Boolean streamCanRead, kotlin.Boolean streamCanWrite, kotlin.Boolean streamCanSeek, kotlin.Boolean streamCanTimeout, kotlin.Long streamLength, kotlin.Long streamPosition, kotlin.Int streamReadTimeout, kotlin.Int streamWriteTimeout)

Stores one file in My documents of the caller and returns it. Send the content as a `multipart/form-data` part  or as the raw request body. The call names the file by `title`, not by the name of the part. Any signed-in  user can call it, except a guest. A guest has no My documents, so the call returns 404. If the account cannot  create files there, the call returns 403. The call changes data. By default, a file with the same title gets a  new version. If that file is locked or open in the editor, the call stores a second file with the same title.  With `createNewIfExist` set to true, the call adds a numeric suffix to the new title. Do not repeat the call.  Each call adds a version or a file. The portal queues the conversion of the formats in `extsMustConvert` of  `GET api/2.0/files/settings`. The call returns 402 if the file is over the size limit of one request or the  storage quota. Send a large file through `POST api/2.0/files/{folderId}/upload/create_session`. If the  installation does not allow the file extension, the call returns 415. To store a file in another folder, use  `POST api/2.0/files/{folderId}/insert`.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/insert-file-to-my-from-body/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **file** | **java.io.File**| The content to store, sent as a `multipart/form-data` part. The same content may instead be sent as the raw  request body, which is what a client that cannot build a form does; when both are present the form part wins. | [optional] |
| **title** | **kotlin.String**| The name to store the file under, extension included. It wins over the name of the uploaded part, which is the  reason to choose this operation over the plain upload, and it is the only name available when the content  arrives as a raw body. Characters a title cannot hold are replaced with underscores and the name is cut to 170  characters before the file is stored. | [optional] |
| **createNewIfExist** | **kotlin.Boolean**| Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. | [optional] |
| **keepConvertStatus** | **kotlin.Boolean**| Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. | [optional] |
| **streamCanRead** | **kotlin.Boolean**|  | [optional] |
| **streamCanWrite** | **kotlin.Boolean**|  | [optional] |
| **streamCanSeek** | **kotlin.Boolean**|  | [optional] |
| **streamCanTimeout** | **kotlin.Boolean**|  | [optional] |
| **streamLength** | **kotlin.Long**|  | [optional] |
| **streamPosition** | **kotlin.Long**|  | [optional] |
| **streamReadTimeout** | **kotlin.Int**|  | [optional] |
| **streamWriteTimeout** | **kotlin.Int**|  | [optional] |

### Return type

[**FileWrapper**](FileWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The content to store, sent as a `multipart/form-data` part. The same content may instead be sent as the raw  request body, which is what a client that cannot build a form does; when both are present the form part wins.
val title : kotlin.String = title_example // kotlin.String | The name to store the file under, extension included. It wins over the name of the uploaded part, which is the  reason to choose this operation over the plain upload, and it is the only name available when the content  arrives as a raw body. Characters a title cannot hold are replaced with underscores and the name is cut to 170  characters before the file is stored.
val createNewIfExist : kotlin.Boolean = true // kotlin.Boolean | Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title.
val keepConvertStatus : kotlin.Boolean = true // kotlin.Boolean | Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing.
val streamCanRead : kotlin.Boolean = true // kotlin.Boolean | 
val streamCanWrite : kotlin.Boolean = true // kotlin.Boolean | 
val streamCanSeek : kotlin.Boolean = true // kotlin.Boolean | 
val streamCanTimeout : kotlin.Boolean = true // kotlin.Boolean | 
val streamLength : kotlin.Long = 789 // kotlin.Long | 
val streamPosition : kotlin.Long = 789 // kotlin.Long | 
val streamReadTimeout : kotlin.Int = 56 // kotlin.Int | 
val streamWriteTimeout : kotlin.Int = 56 // kotlin.Int | 

launch(Dispatchers.IO) {
    val result : FileWrapper = webService.insertFileToMyFromBody(file, title, createNewIfExist, keepConvertStatus, streamCanRead, streamCanWrite, streamCanSeek, streamCanTimeout, streamLength, streamPosition, streamReadTimeout, streamWriteTimeout)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json


<a id="renameFolder"></a>
# **renameFolder**
> FolderWrapper renameFolder (kotlin.Int folderId, CreateFolderRequest createFolderRequest)

Renames a folder or a room. Requires the right to rename the folder. Other callers get 403. The room manager, a  content creator who owns the folder, and the owner of a personal section have this right. For a room, the  call requires the right to edit the room. A guest gets 403 in any case. The call changes data. If the title is  the same as the current one, the call changes nothing, so you can repeat it. In a connected storage, the  folder ID can change with the title. So take the ID from the response. The call returns 400 if the title is  empty, has only spaces, or is too long. It also returns 403 for a folder in the trash or in the archive. If  the folder does not exist, the call returns 404. To change the other settings of a room, use  `PUT api/2.0/files/rooms/{id}`. If the folder is in a full connected storage other than SharePoint, the call  can return 400. The user has to free up space there first.  Raises the `folder.updated` webhook when the title changes. Raises the `room.updated` webhook instead when the folder is a room. Raises the `agent.updated` webhook instead when it is an AI agent. Raises the `skillSet.updated` webhook instead when it is a skill set. Raises the `knowledgeBase.updated` webhook instead when it is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/rename-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title. | |
| **createFolderRequest** | [**CreateFolderRequest**](CreateFolderRequest.md)| The title carried by the request body. | |

### Return type

[**FolderWrapper**](FolderWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title.
val createFolderRequest : CreateFolderRequest =  // CreateFolderRequest | The title carried by the request body.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.renameFolder(folderId, createFolderRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="renameFolder-thirdparty"></a>
# **renameFolder** (third-party storage)
> ThirdPartyFolderWrapper renameFolder (kotlin.String folderId, CreateFolderRequest createFolderRequest)

Renames a folder or a room. Requires the right to rename the folder. Other callers get 403. The room manager, a  content creator who owns the folder, and the owner of a personal section have this right. For a room, the  call requires the right to edit the room. A guest gets 403 in any case. The call changes data. If the title is  the same as the current one, the call changes nothing, so you can repeat it. In a connected storage, the  folder ID can change with the title. So take the ID from the response. The call returns 400 if the title is  empty, has only spaces, or is too long. It also returns 403 for a folder in the trash or in the archive. If  the folder does not exist, the call returns 404. To change the other settings of a room, use  `PUT api/2.0/files/rooms/{id}`. If the folder is in a full connected storage other than SharePoint, the call  can return 400. The user has to free up space there first.  Raises the `folder.updated` webhook when the title changes. Raises the `room.updated` webhook instead when the folder is a room. Raises the `agent.updated` webhook instead when it is an AI agent. Raises the `skillSet.updated` webhook instead when it is a skill set. Raises the `knowledgeBase.updated` webhook instead when it is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/rename-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title. | |
| **createFolderRequest** | [**CreateFolderRequest**](CreateFolderRequest.md)| The title carried by the request body. | |

### Return type

[**ThirdPartyFolderWrapper**](ThirdPartyFolderWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title.
val createFolderRequest : CreateFolderRequest =  // CreateFolderRequest | The title carried by the request body.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.renameFolder(folderId, createFolderRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="searchFolder"></a>
# **searchFolder**
> FolderContentWrapper searchFolder (kotlin.Int folderId, FolderMetadataSearch folderMetadataSearch)

Returns one page of the contents of a folder, filtered by metadata. The response has the same shape as for  `GET api/2.0/files/{folderId}`. Requires read access to the folder. Other callers get 403. The call changes  data of the caller only. It clears the new-item marks of the folder. It also saves a valid `sortBy` as the  default order of the account. The `CustomOrder` value is not saved. The call ignores an unknown `sortBy`. You  can repeat it. All conditions of `metadataFilters` must match. Without a template, conditions, and  `filterValue`, the call lists the folder unfiltered. By default, the search covers the whole subtree. The AI  rooms root lists rooms only. Use `count` and `startIndex` to page through the result. The `total` field counts  all matches. Take the template and field IDs from `GET api/2.0/files/metadata/templates`. A folder of a  connected storage has no metadata, so a filter there returns an empty page. The call returns 400 for an unknown  template or field, or a field outside the named template. It also returns 400 for more than 20 conditions or a  filter in the Templates or Private section. If the folder does not exist, the call returns 404. To combine  metadata with the user, extension, or form filters, use `GET api/2.0/files/{folderId}`. If the connected storage  of the folder does not answer or fails, the call returns 502.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/search-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder or room to search in; take the id from a listing such as `GET api/2.0/files/@root`. A numeric id  addresses a folder of the portal, a string one a folder in a connected third-party storage. | |
| **folderMetadataSearch** | [**FolderMetadataSearch**](FolderMetadataSearch.md)| The search parameters. | |

### Return type

[**FolderContentWrapper**](FolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder or room to search in; take the id from a listing such as `GET api/2.0/files/@root`. A numeric id  addresses a folder of the portal, a string one a folder in a connected third-party storage.
val folderMetadataSearch : FolderMetadataSearch =  // FolderMetadataSearch | The search parameters.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.searchFolder(folderId, folderMetadataSearch)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="searchFolder-thirdparty"></a>
# **searchFolder** (third-party storage)
> ThirdPartyFolderContentWrapper searchFolder (kotlin.String folderId, FolderMetadataSearch folderMetadataSearch)

Returns one page of the contents of a folder, filtered by metadata. The response has the same shape as for  `GET api/2.0/files/{folderId}`. Requires read access to the folder. Other callers get 403. The call changes  data of the caller only. It clears the new-item marks of the folder. It also saves a valid `sortBy` as the  default order of the account. The `CustomOrder` value is not saved. The call ignores an unknown `sortBy`. You  can repeat it. All conditions of `metadataFilters` must match. Without a template, conditions, and  `filterValue`, the call lists the folder unfiltered. By default, the search covers the whole subtree. The AI  rooms root lists rooms only. Use `count` and `startIndex` to page through the result. The `total` field counts  all matches. Take the template and field IDs from `GET api/2.0/files/metadata/templates`. A folder of a  connected storage has no metadata, so a filter there returns an empty page. The call returns 400 for an unknown  template or field, or a field outside the named template. It also returns 400 for more than 20 conditions or a  filter in the Templates or Private section. If the folder does not exist, the call returns 404. To combine  metadata with the user, extension, or form filters, use `GET api/2.0/files/{folderId}`. If the connected storage  of the folder does not answer or fails, the call returns 502.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/search-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder or room to search in; take the id from a listing such as `GET api/2.0/files/@root`. A numeric id  addresses a folder of the portal, a string one a folder in a connected third-party storage. | |
| **folderMetadataSearch** | [**FolderMetadataSearch**](FolderMetadataSearch.md)| The search parameters. | |

### Return type

[**ThirdPartyFolderContentWrapper**](ThirdPartyFolderContentWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder or room to search in; take the id from a listing such as `GET api/2.0/files/@root`. A numeric id  addresses a folder of the portal, a string one a folder in a connected third-party storage.
val folderMetadataSearch : FolderMetadataSearch =  // FolderMetadataSearch | The search parameters.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderContentWrapper = webService.searchFolder(folderId, folderMetadataSearch)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFolderOrder"></a>
# **setFolderOrder**
> FolderWrapper setFolderOrder (kotlin.Int folderId, OrderRequestDto orderRequestDto)

Moves a folder to a position among the entries of its parent folder. Requires editing access to the folder.  Other callers get 403. The room manager and content creators have this access. The call changes data. You can  repeat it with the same body. The entry at that position and all entries after it move down by one. A  position after the end puts the folder last. The order matters only in rooms with indexing turned on.  Elsewhere the call saves it, but nothing uses it. The response has the new position in `order`. The call  returns 400 if `order` is below 1 or has a wrong format. If the folder does not exist, the call returns 404.  To move several entries in one call, use `PUT api/2.0/files/order`.  Raises the `folder.updated` webhook when the order changes.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-order/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder to move. | |
| **orderRequestDto** | [**OrderRequestDto**](OrderRequestDto.md)| The position the folder is to take. | [optional] |

### Return type

[**FolderWrapper**](FolderWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder to move.
val orderRequestDto : OrderRequestDto =  // OrderRequestDto | The position the folder is to take.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.setFolderOrder(folderId, orderRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFolderOrder-thirdparty"></a>
# **setFolderOrder** (third-party storage)
> ThirdPartyFolderWrapper setFolderOrder (kotlin.String folderId, OrderRequestDto orderRequestDto)

Moves a folder to a position among the entries of its parent folder. Requires editing access to the folder.  Other callers get 403. The room manager and content creators have this access. The call changes data. You can  repeat it with the same body. The entry at that position and all entries after it move down by one. A  position after the end puts the folder last. The order matters only in rooms with indexing turned on.  Elsewhere the call saves it, but nothing uses it. The response has the new position in `order`. The call  returns 400 if `order` is below 1 or has a wrong format. If the folder does not exist, the call returns 404.  To move several entries in one call, use `PUT api/2.0/files/order`.  Raises the `folder.updated` webhook when the order changes.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-order/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder to move. | |
| **orderRequestDto** | [**OrderRequestDto**](OrderRequestDto.md)| The position the folder is to take. | [optional] |

### Return type

[**ThirdPartyFolderWrapper**](ThirdPartyFolderWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder to move.
val orderRequestDto : OrderRequestDto =  // OrderRequestDto | The position the folder is to take.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.setFolderOrder(folderId, orderRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFolderPrimaryExternalLink"></a>
# **setFolderPrimaryExternalLink**
> FileShareWrapper setFolderPrimaryExternalLink (kotlin.Int id, FolderLinkRequest folderLinkRequest)

Creates or changes an external link of a folder or a room, or revokes it. The `linkId` field selects the link. A  new or empty ID creates a link, and an existing ID changes that link. The call applies all fields every time, so  a missing field gets its default value. Requires the right to manage the links of the folder. Other callers get  403. The room manager has this right. The call changes data. A repeated call with an existing `linkId` changes  nothing. A repeated call with an empty `linkId` creates one more link. If `access` grants nothing, the call  revokes the link and returns an empty response. A later read does not recreate a revoked primary link. In a  public room or a form-filling room, revoking the primary link creates a new one with default settings. The call  then returns the new link. A repeated revocation finds no link and returns an empty response. If the link limit  is reached, it returns 403 instead. The call returns 400 if the title or password is too long, or the password  breaks the portal policy. It also returns 400 if `expirationDate` is more than 10 years ahead. A past  `expirationDate` leaves the date of the link as it is. It also returns 403 if folder links cannot have this access level or the link limit is reached. The admin's restriction on  external links can also return 403. If the folder does not exist, the call returns 404. On an item of a private  room, a new link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. A change of a link may leave  them out. It may send only `linkSecretWraps`, to add a manager's wrap of the link's secret. A new password sends  a new `linkPrivateKeyEnc` and `linkProofHash` with the same `linkPublicKey`. Such a link reads only and takes  `passwordRequired` instead of `password`. A new link without `passwordRequired` asks for a password. A changed  link keeps its value, and only new key fields may change it. Only a file link with `expirationDate` may set  `passwordRequired` to false. On other items, the call ignores `passwordRequired`, `linkSecretWraps`, and the key  fields. A visitor opens such a link only with its proof, through `POST api/2.0/files/share/{key}/password`. In a  private room, only the room owner and room managers set and revoke links. Other callers get 403. A new such link  without key fields also returns 403. One with other access or with `denyDownload` also returns 403. It also  returns 403 if `passwordRequired` is false on any other link. Such links are closed while the portal setting for  them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts downloading also  close them. Then setting a link returns 403. Revoking returns 403 too in an archived room and while the app is  off. It returns 400 if `linkPublicKey` or `linkProofHash` is not base64 of 32 bytes. An empty or too long  `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A wrap in `linkSecretWraps` for  anybody but the room owner and room managers also returns 400. A new `linkId` that belongs to a user, a group,  or another link also returns 400. A changed link with another `linkPublicKey` also returns 400. A changed  `passwordRequired` without new key fields also returns 400. A change that meets a revocation of the link under  way returns 404. A change sent after the revocation sets a new link under that id.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-primary-external-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The folder or room the link belongs to. | |
| **folderLinkRequest** | [**FolderLinkRequest**](FolderLinkRequest.md)| The link and the way it is to be shaped. | |

### Return type

[**FileShareWrapper**](FileShareWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The folder or room the link belongs to.
val folderLinkRequest : FolderLinkRequest =  // FolderLinkRequest | The link and the way it is to be shaped.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.setFolderPrimaryExternalLink(id, folderLinkRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFolderPrimaryExternalLink-thirdparty"></a>
# **setFolderPrimaryExternalLink** (third-party storage)
> FileShareWrapper setFolderPrimaryExternalLink (kotlin.String id, FolderLinkRequest folderLinkRequest)

Creates or changes an external link of a folder or a room, or revokes it. The `linkId` field selects the link. A  new or empty ID creates a link, and an existing ID changes that link. The call applies all fields every time, so  a missing field gets its default value. Requires the right to manage the links of the folder. Other callers get  403. The room manager has this right. The call changes data. A repeated call with an existing `linkId` changes  nothing. A repeated call with an empty `linkId` creates one more link. If `access` grants nothing, the call  revokes the link and returns an empty response. A later read does not recreate a revoked primary link. In a  public room or a form-filling room, revoking the primary link creates a new one with default settings. The call  then returns the new link. A repeated revocation finds no link and returns an empty response. If the link limit  is reached, it returns 403 instead. The call returns 400 if the title or password is too long, or the password  breaks the portal policy. It also returns 400 if `expirationDate` is more than 10 years ahead. A past  `expirationDate` leaves the date of the link as it is. It also returns 403 if folder links cannot have this access level or the link limit is reached. The admin's restriction on  external links can also return 403. If the folder does not exist, the call returns 404. On an item of a private  room, a new link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. A change of a link may leave  them out. It may send only `linkSecretWraps`, to add a manager's wrap of the link's secret. A new password sends  a new `linkPrivateKeyEnc` and `linkProofHash` with the same `linkPublicKey`. Such a link reads only and takes  `passwordRequired` instead of `password`. A new link without `passwordRequired` asks for a password. A changed  link keeps its value, and only new key fields may change it. Only a file link with `expirationDate` may set  `passwordRequired` to false. On other items, the call ignores `passwordRequired`, `linkSecretWraps`, and the key  fields. A visitor opens such a link only with its proof, through `POST api/2.0/files/share/{key}/password`. In a  private room, only the room owner and room managers set and revoke links. Other callers get 403. A new such link  without key fields also returns 403. One with other access or with `denyDownload` also returns 403. It also  returns 403 if `passwordRequired` is false on any other link. Such links are closed while the portal setting for  them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts downloading also  close them. Then setting a link returns 403. Revoking returns 403 too in an archived room and while the app is  off. It returns 400 if `linkPublicKey` or `linkProofHash` is not base64 of 32 bytes. An empty or too long  `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A wrap in `linkSecretWraps` for  anybody but the room owner and room managers also returns 400. A new `linkId` that belongs to a user, a group,  or another link also returns 400. A changed link with another `linkPublicKey` also returns 400. A changed  `passwordRequired` without new key fields also returns 400. A change that meets a revocation of the link under  way returns 404. A change sent after the revocation sets a new link under that id.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-primary-external-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The folder or room the link belongs to. | |
| **folderLinkRequest** | [**FolderLinkRequest**](FolderLinkRequest.md)| The link and the way it is to be shaped. | |

### Return type

[**FileShareWrapper**](FileShareWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The folder or room the link belongs to.
val folderLinkRequest : FolderLinkRequest =  // FolderLinkRequest | The link and the way it is to be shaped.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.setFolderPrimaryExternalLink(id, folderLinkRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="terminateReportFolderHistory"></a>
# **terminateReportFolderHistory**
> void terminateReportFolderHistory (kotlin.Int folderId)

Stops the history report that the caller started for a folder with  `POST api/2.0/files/folder/{folderId}/log/report`. Each caller can stop only their own report. Any user with  read access to the folder can call it, except a guest. Other callers get 403. For an AI project and the  folders inside it, the call returns 403. The call only queues a request to stop the job and returns no body. To see the task end as cancelled, use  `GET api/2.0/files/folder/{folderId}/log/report`. If no report runs, the call changes nothing, so you can  repeat it. A finished report stays, and its file remains in My documents. If the folder does not exist, the  call returns 404. It returns 402 if the login history and audit trail section is turned off for the portal.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-report-folder-history/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The ID of the folder that was passed to              `POST api/2.0/files/folder/{folderId}/log/report`. | |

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 56 // kotlin.Int | The ID of the folder that was passed to              `POST api/2.0/files/folder/{folderId}/log/report`.

launch(Dispatchers.IO) {
    webService.terminateReportFolderHistory(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="uploadFile"></a>
# **uploadFile**
> FileArrayWrapper uploadFile (kotlin.Int folderId, kotlin.Boolean createNewIfExist, kotlin.Boolean storeOriginalFile, kotlin.Boolean keepConvertStatus, java.io.File file)

Uploads a file to the folder in one multipart request and names it by the uploaded part. To give the name  separately or send a raw body, use `POST api/2.0/files/{folderId}/insert`. Requires the right to create  content in the folder. Other callers get 403. In a room, its owner, room managers, and content creators have  it. A guest has it there only as a content creator. In My documents, the owner and anyone with read and write  access to the folder have it. A section root, an archived or private room, and an AI agent or AI project root  also return 403. The call changes data. If the folder has a file with this name, `createNewIfExist` true stores  a copy with a numeric suffix. With false, the call adds a new version to that file if the caller can edit it.  Otherwise, it stores a second file with the same name. A guest never adds a version this way. So a repeated  call adds another version or another file. The response is a list with exactly one file. The call saves  `storeOriginalFile` as a setting of the caller, like `PUT api/2.0/files/storeoriginal`. It saves the setting  even when the upload then fails. Later uploads use it too. The call returns 400 if the request has no file  part. A missing folder returns 404. It returns 402 if the file is over the upload limit or a storage quota. If  the installation does not allow uploads with this extension, the call returns 415. If the file is not a PDF  and the room is a form-filling room, the call returns 403.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-file/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not. | |
| **createNewIfExist** | **kotlin.Boolean**| Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. | [optional] |
| **storeOriginalFile** | **kotlin.Boolean**| Reaches further than this request: it writes a setting on the calling account, the same one  `PUT api/2.0/files/storeoriginal` writes, and it stays in force for later uploads. True keeps both the  uploaded file and the copy the portal converts it into, false replaces the uploaded file with the converted  one, and leaving it out keeps whatever the account already has. | [optional] |
| **keepConvertStatus** | **kotlin.Boolean**| Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. | [optional] |
| **file** | **java.io.File**| The content to store, sent as a `multipart/form-data` part; the name of that part becomes the title of the  stored file, with characters a title cannot hold replaced and the name cut to 170 characters. A request  without it is rejected as invalid. | [optional] |

### Return type

[**FileArrayWrapper**](FileArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
val createNewIfExist : kotlin.Boolean = true // kotlin.Boolean | Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title.
val storeOriginalFile : kotlin.Boolean = true // kotlin.Boolean | Reaches further than this request: it writes a setting on the calling account, the same one  `PUT api/2.0/files/storeoriginal` writes, and it stays in force for later uploads. True keeps both the  uploaded file and the copy the portal converts it into, false replaces the uploaded file with the converted  one, and leaving it out keeps whatever the account already has.
val keepConvertStatus : kotlin.Boolean = true // kotlin.Boolean | Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing.
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The content to store, sent as a `multipart/form-data` part; the name of that part becomes the title of the  stored file, with characters a title cannot hold replaced and the name cut to 170 characters. A request  without it is rejected as invalid.

launch(Dispatchers.IO) {
    val result : FileArrayWrapper = webService.uploadFile(folderId, createNewIfExist, storeOriginalFile, keepConvertStatus, file)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json


<a id="uploadFile-thirdparty"></a>
# **uploadFile** (third-party storage)
> ThirdPartyFileArrayWrapper uploadFile (kotlin.String folderId, kotlin.Boolean createNewIfExist, kotlin.Boolean storeOriginalFile, kotlin.Boolean keepConvertStatus, java.io.File file)

Uploads a file to the folder in one multipart request and names it by the uploaded part. To give the name  separately or send a raw body, use `POST api/2.0/files/{folderId}/insert`. Requires the right to create  content in the folder. Other callers get 403. In a room, its owner, room managers, and content creators have  it. A guest has it there only as a content creator. In My documents, the owner and anyone with read and write  access to the folder have it. A section root, an archived or private room, and an AI agent or AI project root  also return 403. The call changes data. If the folder has a file with this name, `createNewIfExist` true stores  a copy with a numeric suffix. With false, the call adds a new version to that file if the caller can edit it.  Otherwise, it stores a second file with the same name. A guest never adds a version this way. So a repeated  call adds another version or another file. The response is a list with exactly one file. The call saves  `storeOriginalFile` as a setting of the caller, like `PUT api/2.0/files/storeoriginal`. It saves the setting  even when the upload then fails. Later uploads use it too. The call returns 400 if the request has no file  part. A missing folder returns 404. It returns 402 if the file is over the upload limit or a storage quota. If  the installation does not allow uploads with this extension, the call returns 415. If the file is not a PDF  and the room is a form-filling room, the call returns 403.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-file/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not. | |
| **createNewIfExist** | **kotlin.Boolean**| Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. | [optional] |
| **storeOriginalFile** | **kotlin.Boolean**| Reaches further than this request: it writes a setting on the calling account, the same one  `PUT api/2.0/files/storeoriginal` writes, and it stays in force for later uploads. True keeps both the  uploaded file and the copy the portal converts it into, false replaces the uploaded file with the converted  one, and leaving it out keeps whatever the account already has. | [optional] |
| **keepConvertStatus** | **kotlin.Boolean**| Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. | [optional] |
| **file** | **java.io.File**| The content to store, sent as a `multipart/form-data` part; the name of that part becomes the title of the  stored file, with characters a title cannot hold replaced and the name cut to 170 characters. A request  without it is rejected as invalid. | [optional] |

### Return type

[**ThirdPartyFileArrayWrapper**](ThirdPartyFileArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
val createNewIfExist : kotlin.Boolean = true // kotlin.Boolean | Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title.
val storeOriginalFile : kotlin.Boolean = true // kotlin.Boolean | Reaches further than this request: it writes a setting on the calling account, the same one  `PUT api/2.0/files/storeoriginal` writes, and it stays in force for later uploads. True keeps both the  uploaded file and the copy the portal converts it into, false replaces the uploaded file with the converted  one, and leaving it out keeps whatever the account already has.
val keepConvertStatus : kotlin.Boolean = true // kotlin.Boolean | Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing.
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The content to store, sent as a `multipart/form-data` part; the name of that part becomes the title of the  stored file, with characters a title cannot hold replaced and the name cut to 170 characters. A request  without it is rejected as invalid.

launch(Dispatchers.IO) {
    val result : ThirdPartyFileArrayWrapper = webService.uploadFile(folderId, createNewIfExist, storeOriginalFile, keepConvertStatus, file)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json


<a id="uploadFileToMy"></a>
# **uploadFileToMy**
> FileArrayWrapper uploadFileToMy (kotlin.Boolean createNewIfExist, kotlin.Boolean storeOriginalFile, kotlin.Boolean keepConvertStatus, java.io.File file)

Uploads one file to My documents of the caller and returns it in an array with one item. Send it as a  `multipart/form-data` part. The file takes the name of the part. To set another name, use  `POST api/2.0/files/@my/insert`. Any signed-in user can call it, except a guest. A guest has no My documents,  so the call returns 404. If the account cannot create files there, the call returns 403. The call changes  data. By default, a file with the same title gets a new version. If that file is locked or open in the editor,  the call stores a second file with the same title. With `createNewIfExist` set to true, the call adds a  numeric suffix to the new title. Do not repeat the call. Each call adds a version or a file. The  `storeOriginalFile` flag also changes an account setting for later uploads, like  `PUT api/2.0/files/storeoriginal`. The portal queues the conversion of the formats in `extsMustConvert` of  `GET api/2.0/files/settings`. If the request has no file part, the call returns 400. The call returns 402 if  the file is over the size limit of one request or the storage quota. Send a large file through  `POST api/2.0/files/{folderId}/upload/create_session`. If the installation does not allow the file extension,  the call returns 415.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-file-to-my/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createNewIfExist** | **kotlin.Boolean**| Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. | [optional] |
| **storeOriginalFile** | **kotlin.Boolean**| Reaches further than this request: it writes a setting on the calling account, the same one  `PUT api/2.0/files/storeoriginal` writes, and it stays in force for later uploads. True keeps both the  uploaded file and the copy the portal converts it into, false replaces the uploaded file with the converted  one, and leaving it out keeps whatever the account already has. | [optional] |
| **keepConvertStatus** | **kotlin.Boolean**| Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. | [optional] |
| **file** | **java.io.File**| The content to store, sent as a `multipart/form-data` part; the name of that part becomes the title of the  stored file, with characters a title cannot hold replaced and the name cut to 170 characters. A request  without it is rejected as invalid. | [optional] |

### Return type

[**FileArrayWrapper**](FileArrayWrapper.md)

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
val webService = apiClient.createWebservice(FoldersApi::class.java)
val createNewIfExist : kotlin.Boolean = true // kotlin.Boolean | Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title.
val storeOriginalFile : kotlin.Boolean = true // kotlin.Boolean | Reaches further than this request: it writes a setting on the calling account, the same one  `PUT api/2.0/files/storeoriginal` writes, and it stays in force for later uploads. True keeps both the  uploaded file and the copy the portal converts it into, false replaces the uploaded file with the converted  one, and leaving it out keeps whatever the account already has.
val keepConvertStatus : kotlin.Boolean = true // kotlin.Boolean | Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing.
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The content to store, sent as a `multipart/form-data` part; the name of that part becomes the title of the  stored file, with characters a title cannot hold replaced and the name cut to 170 characters. A request  without it is rejected as invalid.

launch(Dispatchers.IO) {
    val result : FileArrayWrapper = webService.uploadFileToMy(createNewIfExist, storeOriginalFile, keepConvertStatus, file)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

