# SharingApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**applyExternalSharePassword**](FilesSharingApi.md#applyExternalSharePassword) | **POST** api/2.0/files/share/{key}/password | Unlock a password-protected link |
| [**changeFileOwner**](FilesSharingApi.md#changeFileOwner) | **POST** api/2.0/files/owner | Change the room or file owner |
| [**getEncryptionAccess**](FilesSharingApi.md#getEncryptionAccess) | **GET** api/2.0/files/file/{fileId}/publickeys | Get file encryption keys |
| [**getEncryptionAccess**](FilesSharingApi.md#getEncryptionAccess-thirdparty) | **GET** api/2.0/files/file/{fileId}/publickeys | Get file encryption keys (third-party storage) |
| [**getExternalShareData**](FilesSharingApi.md#getExternalShareData) | **GET** api/2.0/files/share/{key} | Resolve an external share link |
| [**getFileSecurityInfo**](FilesSharingApi.md#getFileSecurityInfo) | **GET** api/2.0/files/file/{id}/share | Get file sharing rights |
| [**getFileSecurityInfo**](FilesSharingApi.md#getFileSecurityInfo-thirdparty) | **GET** api/2.0/files/file/{id}/share | Get file sharing rights (third-party storage) |
| [**getFolderSecurityInfo**](FilesSharingApi.md#getFolderSecurityInfo) | **GET** api/2.0/files/folder/{id}/share | Get folder sharing rights |
| [**getFolderSecurityInfo**](FilesSharingApi.md#getFolderSecurityInfo-thirdparty) | **GET** api/2.0/files/folder/{id}/share | Get folder sharing rights (third-party storage) |
| [**getGroupsMembersWithFileSecurity**](FilesSharingApi.md#getGroupsMembersWithFileSecurity) | **GET** api/2.0/files/file/{fileId}/group/{groupId}/share | Get file access of group members |
| [**getGroupsMembersWithFileSecurity**](FilesSharingApi.md#getGroupsMembersWithFileSecurity-thirdparty) | **GET** api/2.0/files/file/{fileId}/group/{groupId}/share | Get file access of group members (third-party storage) |
| [**getGroupsMembersWithFolderSecurity**](FilesSharingApi.md#getGroupsMembersWithFolderSecurity) | **GET** api/2.0/files/folder/{folderId}/group/{groupId}/share | Get folder access of group members |
| [**getGroupsMembersWithFolderSecurity**](FilesSharingApi.md#getGroupsMembersWithFolderSecurity-thirdparty) | **GET** api/2.0/files/folder/{folderId}/group/{groupId}/share | Get folder access of group members (third-party storage) |
| [**getSecurityInfo**](FilesSharingApi.md#getSecurityInfo) | **POST** api/2.0/files/share | Get sharing rights in batch |
| [**getSharedUsers**](FilesSharingApi.md#getSharedUsers) | **GET** api/2.0/files/file/{fileId}/sharedusers | Get users to mention in a file |
| [**getSharedUsers**](FilesSharingApi.md#getSharedUsers-thirdparty) | **GET** api/2.0/files/file/{fileId}/sharedusers | Get users to mention in a file (third-party storage) |
| [**removeSecurityInfo**](FilesSharingApi.md#removeSecurityInfo) | **DELETE** api/2.0/files/share | Remove sharing rights in batch |
| [**sendEditorNotify**](FilesSharingApi.md#sendEditorNotify) | **POST** api/2.0/files/file/{fileId}/sendeditornotify | Notify mentioned users |
| [**sendEditorNotify**](FilesSharingApi.md#sendEditorNotify-thirdparty) | **POST** api/2.0/files/file/{fileId}/sendeditornotify | Notify mentioned users (third-party storage) |
| [**setFileSecurityInfo**](FilesSharingApi.md#setFileSecurityInfo) | **PUT** api/2.0/files/file/{id}/share | Share a file |
| [**setFileSecurityInfo**](FilesSharingApi.md#setFileSecurityInfo-thirdparty) | **PUT** api/2.0/files/file/{id}/share | Share a file (third-party storage) |
| [**setFolderSecurityInfo**](FilesSharingApi.md#setFolderSecurityInfo) | **PUT** api/2.0/files/folder/{id}/share | Share a folder |
| [**setFolderSecurityInfo**](FilesSharingApi.md#setFolderSecurityInfo-thirdparty) | **PUT** api/2.0/files/folder/{id}/share | Share a folder (third-party storage) |
| [**setSecurityInfo**](FilesSharingApi.md#setSecurityInfo) | **PUT** api/2.0/files/share | Set sharing rights in batch |



<a id="applyExternalSharePassword"></a>
# **applyExternalSharePassword**
> ExternalShareWrapper applyExternalSharePassword (kotlin.String key, ExternalShareRequestParam externalShareRequestParam)

Checks the password of a protected external share link, and returns the same data as `GET  api/2.0/files/share/{key}`. Call it after that operation reports that the link requires a password. Anyone can  call it without signing in. A signed-in caller who can read the room does not need the password. The call  changes data but not the entry. The portal remembers a correct password for the caller, so later requests with  the token skip it. The portal counts only wrong passwords for each link and calling address. So you can repeat  the call with the correct password. A wrong password gives an invalid-password `status`, not an HTTP error. The  portal then forgets the remembered password. After too many attempts, the call returns 403 until the block  expires, even with the correct password. A link of an item in a private room takes `proof` instead of `password`  and ignores a password. The call compares SHA-256 of the 32 decoded bytes of `proof` with the link's stored  hash. A proof that does not decode to 32 bytes is wrong. Other links ignore `proof`. A correct proof also  returns the sealed key of the link in `linkPrivateKeyEnc`. Wrong proofs count as wrong passwords. A new password  or a revoked link ends the remembered proof.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/apply-external-share-password/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **key** | **kotlin.String**| The token of the external share link, taken verbatim from the `requestToken` of a link returned by the link  operations of an entry, such as `GET api/2.0/files/rooms/{id}/link`. It is an opaque URL-safe string that  carries the link's own identifier, so it cannot be assembled by hand. | |
| **externalShareRequestParam** | [**ExternalShareRequestParam**](ExternalShareRequestParam.md)| The body of the request, holding the password to check. | |

### Return type

[**ExternalShareWrapper**](ExternalShareWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val key : kotlin.String = q7Ry8cQ1lZ0dP3sK2mXfA9tBnV6hJ4uE8wCz5oLg // kotlin.String | The token of the external share link, taken verbatim from the `requestToken` of a link returned by the link  operations of an entry, such as `GET api/2.0/files/rooms/{id}/link`. It is an opaque URL-safe string that  carries the link's own identifier, so it cannot be assembled by hand.
val externalShareRequestParam : ExternalShareRequestParam =  // ExternalShareRequestParam | The body of the request, holding the password to check.

launch(Dispatchers.IO) {
    val result : ExternalShareWrapper = webService.applyExternalSharePassword(key, externalShareRequestParam)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="changeFileOwner"></a>
# **changeFileOwner**
> FileEntryBaseArrayWrapper changeFileOwner (ChangeOwnerRequestDto changeOwnerRequestDto)

Changes the owner of the listed rooms and files to one account. Requires the owner of each listed entry, or a  DocSpace admin. Other callers get 403. In a private room, a DocSpace admin must also be a member. Any role  works. The call changes data, one entry at a time. It stops at the first entry it may not change, and earlier  entries stay changed. An entry that the account already owns stays unchanged, so you can repeat the call. The  previous owner stays in a transferred room as its room manager. A transferred file gets a new version by the new  owner. The call skips third-party files. The call returns 403 if the new owner is not an active DocSpace admin  or room admin. It also returns 403 for a private room if the new owner has no encryption keys. It also returns  403 for a folder that is not a room, or a file outside the common section. A file that is locked or being edited  also returns 403. If the new owner lacks keys to some encrypted files of a private room, the call returns 409.  To find these files, use `GET api/2.0/privacyroom/{roomId}/access/missing`. After their keys are added, repeat  the call. Without `userId`, the call returns 400. It also returns 400 for a numeric id that is not a 32-bit  integer. A string file id that points to a storage account that is not connected also returns 400.  Raises the `room.updated` webhook for every listed room whose owner changes. Raises the `agent.updated` webhook instead for a listed AI agent whose owner changes. Raises the `skillSet.updated` webhook instead for a listed skill set whose owner changes. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base whose owner changes. Raises the `file.updated` webhook for every file whose owner changes.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/change-file-owner/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **changeOwnerRequestDto** | [**ChangeOwnerRequestDto**](ChangeOwnerRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val changeOwnerRequestDto : ChangeOwnerRequestDto =  // ChangeOwnerRequestDto | 

launch(Dispatchers.IO) {
    val result : FileEntryBaseArrayWrapper = webService.changeFileOwner(changeOwnerRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="getEncryptionAccess"></a>
# **getEncryptionAccess**
> EncryptionKeyArrayWrapper getEncryptionAccess (kotlin.Int fileId)

Returns the encryption keys that open a file in a private room. The list has the public keys of each member who  has access to the file and has keys. The caller's own entries also have the encrypted private key. The entries  of other members have no private key. The call skips members without keys and members who have access only  through a group. A member without keys cannot open the file. They add keys with `POST api/2.0/privacyroom/keys`,  then someone issues their file key. Requires read access to the file. Other callers get 403. The call is  read-only. Members can add or change keys at any time. So request the keys again before each use. If the file  does not exist, the call returns 404. If the file is outside a private room and the encrypted section, the call  returns 415. A visitor of an external link who is not a room member first opens the link with `POST  api/2.0/files/share/{key}/password`. The visitor may be signed in or not. Send the link token in the  `Request-Token` header. The visitor gets one entry with `isLink` true. It holds the public key of the link and,  in `fileKeyEnc`, the file key wrapped for it. The visitor also gets the public keys of the room members, to find  the member who made the wrap. A null `fileKeyEnc` means that no member has wrapped the key for the link yet. For  a file the link does not open, the call returns 403.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-encryption-access/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. | |

### Return type

[**EncryptionKeyArrayWrapper**](EncryptionKeyArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val fileId : kotlin.Int = 10 // kotlin.Int | The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.

launch(Dispatchers.IO) {
    val result : EncryptionKeyArrayWrapper = webService.getEncryptionAccess(fileId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getEncryptionAccess-thirdparty"></a>
# **getEncryptionAccess** (third-party storage)
> EncryptionKeyArrayWrapper getEncryptionAccess (kotlin.String fileId)

Returns the encryption keys that open a file in a private room. The list has the public keys of each member who  has access to the file and has keys. The caller's own entries also have the encrypted private key. The entries  of other members have no private key. The call skips members without keys and members who have access only  through a group. A member without keys cannot open the file. They add keys with `POST api/2.0/privacyroom/keys`,  then someone issues their file key. Requires read access to the file. Other callers get 403. The call is  read-only. Members can add or change keys at any time. So request the keys again before each use. If the file  does not exist, the call returns 404. If the file is outside a private room and the encrypted section, the call  returns 415. A visitor of an external link who is not a room member first opens the link with `POST  api/2.0/files/share/{key}/password`. The visitor may be signed in or not. Send the link token in the  `Request-Token` header. The visitor gets one entry with `isLink` true. It holds the public key of the link and,  in `fileKeyEnc`, the file key wrapped for it. The visitor also gets the public keys of the room members, to find  the member who made the wrap. A null `fileKeyEnc` means that no member has wrapped the key for the link yet. For  a file the link does not open, the call returns 403.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-encryption-access/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.String**| The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. | |

### Return type

[**EncryptionKeyArrayWrapper**](EncryptionKeyArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val fileId : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.

launch(Dispatchers.IO) {
    val result : EncryptionKeyArrayWrapper = webService.getEncryptionAccess(fileId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getExternalShareData"></a>
# **getExternalShareData**
> ExternalShareWrapper getExternalShareData (kotlin.String key, kotlin.String fileId, kotlin.String folderId)

Returns the room or file that an external share link points at, and the link status. Anyone can call it  without signing in. The call changes data, and you can repeat it. For a signed-in caller, the first valid call  adds the entry to their lists. For a visitor, it opens an anonymous session that later requests with  the same token reuse. The call reports a refused link in `status`, not with an HTTP error code. So read  `status` first. The status is invalid for an unknown token, and for a link to an archived or trashed entry. It  is expired for a link past its expiration date. For a protected link, the status asks for a password. To send  it, use `POST api/2.0/files/share/{key}/password`. A signed-in caller who can read the room gets no password  request. If the portal forbids sharing outside it, a public link is denied to an anonymous visitor. A link of an  item in a private room has `isPrivate` true. It asks for a proof until the visitor sends one, with or without a  password. Until then, only room members get its ids and titles.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-external-share-data/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **key** | **kotlin.String**| The token of the external share link, taken verbatim from the `requestToken` of a link returned by the link  operations of an entry, such as `GET api/2.0/files/rooms/{id}/link`. It is an opaque URL-safe string that  carries the link's own identifier, so it cannot be assembled by hand. | |
| **fileId** | **kotlin.String**| A file inside the room the link points at, echoed back in the answer's entity fields so a client can show what  was opened. The value is ignored when the file does not sit under the link's target, and passing it together  with a folder has no effect - the file wins. | [optional] |
| **folderId** | **kotlin.String**| A folder inside the room the link points at, echoed back in the answer's entity fields. It is ignored when the  folder does not sit under the link's target, and when a file is passed as well. | [optional] |

### Return type

[**ExternalShareWrapper**](ExternalShareWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val key : kotlin.String = q7Ry8cQ1lZ0dP3sK2mXfA9tBnV6hJ4uE8wCz5oLg // kotlin.String | The token of the external share link, taken verbatim from the `requestToken` of a link returned by the link  operations of an entry, such as `GET api/2.0/files/rooms/{id}/link`. It is an opaque URL-safe string that  carries the link's own identifier, so it cannot be assembled by hand.
val fileId : kotlin.String = 9 // kotlin.String | A file inside the room the link points at, echoed back in the answer's entity fields so a client can show what  was opened. The value is ignored when the file does not sit under the link's target, and passing it together  with a folder has no effect - the file wins.
val folderId : kotlin.String = 3 // kotlin.String | A folder inside the room the link points at, echoed back in the answer's entity fields. It is ignored when the  folder does not sit under the link's target, and when a file is passed as well.

launch(Dispatchers.IO) {
    val result : ExternalShareWrapper = webService.getExternalShareData(key, fileId, folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFileSecurityInfo"></a>
# **getFileSecurityInfo**
> FileShareArrayWrapper getFileSecurityInfo (kotlin.Int id, kotlin.Int count, kotlin.Int startIndex)

Returns the accounts and groups that have access to a file, with the access level of each. The owner comes  first, and accounts that have not accepted their invitation come last. The list has no external links of the  file. To read them, use `GET api/2.0/files/file/{id}/links`. The list of a PDF form in a form-filling room  ends with the room's external link, if any. Any signed-in user can call it, except a guest. A guest gets 403.  A caller who cannot read the file also gets 403. A caller who can read the file but not change its access  gets an empty list. The total in the response headers still counts the hidden entries. Inside a public room,  read access is enough. The call is read-only. Use `startIndex` and `count` to page through the list. The  response headers carry the total. A `count` out of range returns 400. If the file does not exist, the call  returns 404. To read several entries in one call, use `POST api/2.0/files/share`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. | |
| **count** | **kotlin.Int**| How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. | [optional] |
| **startIndex** | **kotlin.Int**| How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. | [optional] |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val id : kotlin.Int = 10 // kotlin.Int | The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
val count : kotlin.Int = 25 // kotlin.Int | How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getFileSecurityInfo(id, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFileSecurityInfo-thirdparty"></a>
# **getFileSecurityInfo** (third-party storage)
> FileShareArrayWrapper getFileSecurityInfo (kotlin.String id, kotlin.Int count, kotlin.Int startIndex)

Returns the accounts and groups that have access to a file, with the access level of each. The owner comes  first, and accounts that have not accepted their invitation come last. The list has no external links of the  file. To read them, use `GET api/2.0/files/file/{id}/links`. The list of a PDF form in a form-filling room  ends with the room's external link, if any. Any signed-in user can call it, except a guest. A guest gets 403.  A caller who cannot read the file also gets 403. A caller who can read the file but not change its access  gets an empty list. The total in the response headers still counts the hidden entries. Inside a public room,  read access is enough. The call is read-only. Use `startIndex` and `count` to page through the list. The  response headers carry the total. A `count` out of range returns 400. If the file does not exist, the call  returns 404. To read several entries in one call, use `POST api/2.0/files/share`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. | |
| **count** | **kotlin.Int**| How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. | [optional] |
| **startIndex** | **kotlin.Int**| How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. | [optional] |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val id : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
val count : kotlin.Int = 25 // kotlin.Int | How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getFileSecurityInfo(id, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderSecurityInfo"></a>
# **getFolderSecurityInfo**
> FileShareArrayWrapper getFolderSecurityInfo (kotlin.Int id, kotlin.Int count, kotlin.Int startIndex)

Returns the accounts and groups that have access to a folder or room, with the access level of each. The  owner comes first, and accounts that have not accepted their invitation come last. The list has no external  links. To read them, use `GET api/2.0/files/folder/{id}/links`. Any signed-in user can call it, except a  guest. A guest gets 403. A caller who cannot read the folder also gets 403. For a room or a folder in a public  room, read access is enough. Any other folder requires the right to change its access. A caller who can only  read such a folder gets an empty list. The total in the response headers still counts the hidden entries.  The call is read-only. Use `startIndex` and `count` to page through the list. The response headers carry the  total. A `count` out of range returns 400. If the folder does not exist, the call returns 404. For a room, use  `GET api/2.0/files/rooms/{id}/share`, which also filters by kind and name.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. | |
| **count** | **kotlin.Int**| How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. | [optional] |
| **startIndex** | **kotlin.Int**| How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. | [optional] |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val id : kotlin.Int = 10 // kotlin.Int | The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
val count : kotlin.Int = 25 // kotlin.Int | How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getFolderSecurityInfo(id, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderSecurityInfo-thirdparty"></a>
# **getFolderSecurityInfo** (third-party storage)
> FileShareArrayWrapper getFolderSecurityInfo (kotlin.String id, kotlin.Int count, kotlin.Int startIndex)

Returns the accounts and groups that have access to a folder or room, with the access level of each. The  owner comes first, and accounts that have not accepted their invitation come last. The list has no external  links. To read them, use `GET api/2.0/files/folder/{id}/links`. Any signed-in user can call it, except a  guest. A guest gets 403. A caller who cannot read the folder also gets 403. For a room or a folder in a public  room, read access is enough. Any other folder requires the right to change its access. A caller who can only  read such a folder gets an empty list. The total in the response headers still counts the hidden entries.  The call is read-only. Use `startIndex` and `count` to page through the list. The response headers carry the  total. A `count` out of range returns 400. If the folder does not exist, the call returns 404. For a room, use  `GET api/2.0/files/rooms/{id}/share`, which also filters by kind and name.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. | |
| **count** | **kotlin.Int**| How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. | [optional] |
| **startIndex** | **kotlin.Int**| How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. | [optional] |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
val count : kotlin.Int = 25 // kotlin.Int | How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getFolderSecurityInfo(id, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getGroupsMembersWithFileSecurity"></a>
# **getGroupsMembersWithFileSecurity**
> GroupMemberSecurityArrayWrapper getGroupsMembersWithFileSecurity (kotlin.Int fileId, java.util.UUID groupId, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterValue)

Returns the members of a group with their access to a file that the group has access to. Any signed-in user can  call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the file, or an unknown file. It also  returns an empty list if the caller cannot read the file. It also returns an empty list to a caller who cannot  change the access of the file. In these cases the total is 0. So an empty list does not mean that the group has no  members. A user gets no contacts, phone, location, or notes of the other members.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-file-security/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file whose access is being read. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. | |
| **groupId** | **java.util.UUID**| The group whose members are listed. Take it from the entries of `GET api/2.0/files/file/{id}/share` that stand  for a group; a group that holds no rights on this file is answered with an empty list. | |
| **count** | **kotlin.Int**| How many members at most to answer with. | [optional] |
| **startIndex** | **kotlin.Int**| How many members to skip before answering, used together with `count` to page through a large group. | [optional] |
| **filterValue** | **kotlin.String**| Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. | [optional] |

### Return type

[**GroupMemberSecurityArrayWrapper**](GroupMemberSecurityArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val fileId : kotlin.Int = 10 // kotlin.Int | The file whose access is being read. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string.
val groupId : java.util.UUID = 9924256a-739c-462b-af15-e652a3b1b6eb // java.util.UUID | The group whose members are listed. Take it from the entries of `GET api/2.0/files/file/{id}/share` that stand  for a group; a group that holds no rights on this file is answered with an empty list.
val count : kotlin.Int = 25 // kotlin.Int | How many members at most to answer with.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many members to skip before answering, used together with `count` to page through a large group.
val filterValue : kotlin.String = john // kotlin.String | Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing.

launch(Dispatchers.IO) {
    val result : GroupMemberSecurityArrayWrapper = webService.getGroupsMembersWithFileSecurity(fileId, groupId, count, startIndex, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getGroupsMembersWithFileSecurity-thirdparty"></a>
# **getGroupsMembersWithFileSecurity** (third-party storage)
> GroupMemberSecurityArrayWrapper getGroupsMembersWithFileSecurity (kotlin.String fileId, java.util.UUID groupId, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterValue)

Returns the members of a group with their access to a file that the group has access to. Any signed-in user can  call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the file, or an unknown file. It also  returns an empty list if the caller cannot read the file. It also returns an empty list to a caller who cannot  change the access of the file. In these cases the total is 0. So an empty list does not mean that the group has no  members. A user gets no contacts, phone, location, or notes of the other members.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-file-security/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.String**| The file whose access is being read. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. | |
| **groupId** | **java.util.UUID**| The group whose members are listed. Take it from the entries of `GET api/2.0/files/file/{id}/share` that stand  for a group; a group that holds no rights on this file is answered with an empty list. | |
| **count** | **kotlin.Int**| How many members at most to answer with. | [optional] |
| **startIndex** | **kotlin.Int**| How many members to skip before answering, used together with `count` to page through a large group. | [optional] |
| **filterValue** | **kotlin.String**| Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. | [optional] |

### Return type

[**GroupMemberSecurityArrayWrapper**](GroupMemberSecurityArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val fileId : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The file whose access is being read. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string.
val groupId : java.util.UUID = 9924256a-739c-462b-af15-e652a3b1b6eb // java.util.UUID | The group whose members are listed. Take it from the entries of `GET api/2.0/files/file/{id}/share` that stand  for a group; a group that holds no rights on this file is answered with an empty list.
val count : kotlin.Int = 25 // kotlin.Int | How many members at most to answer with.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many members to skip before answering, used together with `count` to page through a large group.
val filterValue : kotlin.String = john // kotlin.String | Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing.

launch(Dispatchers.IO) {
    val result : GroupMemberSecurityArrayWrapper = webService.getGroupsMembersWithFileSecurity(fileId, groupId, count, startIndex, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getGroupsMembersWithFolderSecurity"></a>
# **getGroupsMembersWithFolderSecurity**
> GroupMemberSecurityArrayWrapper getGroupsMembersWithFolderSecurity (kotlin.Int folderId, java.util.UUID groupId, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterValue)

Returns the members of a group with their access to a folder or room that the group has access to. Any signed-in  user can call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the folder, or an unknown folder. It  also returns an empty list if the caller cannot read the folder. If the folder is not a room, a caller who cannot  change its access also gets an empty list. In these cases the total is 0. So an empty list does not mean that the  group has no members. A user gets no contacts, phone, location, or notes of the other members.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-folder-security/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder or room whose access is being read. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. | |
| **groupId** | **java.util.UUID**| The group whose members are listed. Take it from the entries of `GET api/2.0/files/folder/{id}/share` that  stand for a group; a group that holds no rights on this folder is answered with an empty list. | |
| **count** | **kotlin.Int**| How many members at most to answer with. | [optional] |
| **startIndex** | **kotlin.Int**| How many members to skip before answering, used together with `count` to page through a large group. | [optional] |
| **filterValue** | **kotlin.String**| Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. | [optional] |

### Return type

[**GroupMemberSecurityArrayWrapper**](GroupMemberSecurityArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val folderId : kotlin.Int = 10 // kotlin.Int | The folder or room whose access is being read. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
val groupId : java.util.UUID = 9924256a-739c-462b-af15-e652a3b1b6eb // java.util.UUID | The group whose members are listed. Take it from the entries of `GET api/2.0/files/folder/{id}/share` that  stand for a group; a group that holds no rights on this folder is answered with an empty list.
val count : kotlin.Int = 25 // kotlin.Int | How many members at most to answer with.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many members to skip before answering, used together with `count` to page through a large group.
val filterValue : kotlin.String = john // kotlin.String | Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing.

launch(Dispatchers.IO) {
    val result : GroupMemberSecurityArrayWrapper = webService.getGroupsMembersWithFolderSecurity(folderId, groupId, count, startIndex, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getGroupsMembersWithFolderSecurity-thirdparty"></a>
# **getGroupsMembersWithFolderSecurity** (third-party storage)
> GroupMemberSecurityArrayWrapper getGroupsMembersWithFolderSecurity (kotlin.String folderId, java.util.UUID groupId, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterValue)

Returns the members of a group with their access to a folder or room that the group has access to. Any signed-in  user can call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the folder, or an unknown folder. It  also returns an empty list if the caller cannot read the folder. If the folder is not a room, a caller who cannot  change its access also gets an empty list. In these cases the total is 0. So an empty list does not mean that the  group has no members. A user gets no contacts, phone, location, or notes of the other members.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-folder-security/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.String**| The folder or room whose access is being read. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. | |
| **groupId** | **java.util.UUID**| The group whose members are listed. Take it from the entries of `GET api/2.0/files/folder/{id}/share` that  stand for a group; a group that holds no rights on this folder is answered with an empty list. | |
| **count** | **kotlin.Int**| How many members at most to answer with. | [optional] |
| **startIndex** | **kotlin.Int**| How many members to skip before answering, used together with `count` to page through a large group. | [optional] |
| **filterValue** | **kotlin.String**| Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. | [optional] |

### Return type

[**GroupMemberSecurityArrayWrapper**](GroupMemberSecurityArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val folderId : kotlin.String = sbox-42 // kotlin.String | The folder or room whose access is being read. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
val groupId : java.util.UUID = 9924256a-739c-462b-af15-e652a3b1b6eb // java.util.UUID | The group whose members are listed. Take it from the entries of `GET api/2.0/files/folder/{id}/share` that  stand for a group; a group that holds no rights on this folder is answered with an empty list.
val count : kotlin.Int = 25 // kotlin.Int | How many members at most to answer with.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many members to skip before answering, used together with `count` to page through a large group.
val filterValue : kotlin.String = john // kotlin.String | Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing.

launch(Dispatchers.IO) {
    val result : GroupMemberSecurityArrayWrapper = webService.getGroupsMembersWithFolderSecurity(folderId, groupId, count, startIndex, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSecurityInfo"></a>
# **getSecurityInfo**
> FileShareArrayWrapper getSecurityInfo (BaseBatchRequestDto baseBatchRequestDto)

Returns who has access to the listed files and folders, merged into one list. Each account or group appears  once. To read the rights of one entry, use `GET api/2.0/files/file/{id}/share` or  `GET api/2.0/files/rooms/{id}/share`. Requires read access to every listed entry. If the caller cannot read  one entry, the whole call returns 403. So filter the list first. The call is read-only. It skips IDs that  match nothing. An empty list gives an empty answer. The caller's own record comes first, then the owner's  record, then the rest by display name. If a subject has different rights on the entries, or none on some, its  access is `Varies`. To see the difference, read the entries one by one. It shows external links only to a  caller who may read them. If a number in `folderIds` or `fileIds` is not a 32-bit integer, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **baseBatchRequestDto** | [**BaseBatchRequestDto**](BaseBatchRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val baseBatchRequestDto : BaseBatchRequestDto =  // BaseBatchRequestDto | 

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getSecurityInfo(baseBatchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="getSharedUsers"></a>
# **getSharedUsers**
> MentionArrayWrapper getSharedUsers (kotlin.Int fileId)

Returns the portal members who can read the file, for mentions in the editor. The list has the readers of the  file, the portal owner, the DocSpace admins, and the file author. It excludes the caller, external links, and  deactivated accounts. The list is sorted by display name. A guest gets only the file owner. Requires read  access to the file. Other callers get 403. The call is read-only. A caller who opened the file through an  external link without an account gets an empty response. If the file does not exist, the call returns 404. To  get the users for document protection, use `GET api/2.0/files/file/{fileId}/protectusers`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-shared-users/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. | |

### Return type

[**MentionArrayWrapper**](MentionArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val fileId : kotlin.Int = 10 // kotlin.Int | The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.

launch(Dispatchers.IO) {
    val result : MentionArrayWrapper = webService.getSharedUsers(fileId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSharedUsers-thirdparty"></a>
# **getSharedUsers** (third-party storage)
> MentionArrayWrapper getSharedUsers (kotlin.String fileId)

Returns the portal members who can read the file, for mentions in the editor. The list has the readers of the  file, the portal owner, the DocSpace admins, and the file author. It excludes the caller, external links, and  deactivated accounts. The list is sorted by display name. A guest gets only the file owner. Requires read  access to the file. Other callers get 403. The call is read-only. A caller who opened the file through an  external link without an account gets an empty response. If the file does not exist, the call returns 404. To  get the users for document protection, use `GET api/2.0/files/file/{fileId}/protectusers`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-shared-users/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.String**| The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. | |

### Return type

[**MentionArrayWrapper**](MentionArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val fileId : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.

launch(Dispatchers.IO) {
    val result : MentionArrayWrapper = webService.getSharedUsers(fileId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="removeSecurityInfo"></a>
# **removeSecurityInfo**
> BooleanWrapper removeSecurityInfo (BaseBatchRequestDto baseBatchRequestDto)

Deletes all sharing rights on the listed files and folders, or removes them from the caller's own list. The  owner's record and external links stay. To delete external links, use the link operations of the entry.  Requires read access to each entry. Other callers get 403. Only a caller who may manage access, or a DocSpace  admin outside a private room, deletes the rights. Any other caller only removes the entry from their own list.  For a room member, this means leaving the room. On an AI project, every member the call removes also loses the  chat threads they created there. The call changes data, and you can repeat it. It stops at the  first entry it may not change, and earlier entries stay changed. In both modes, it clears the caller's  favorite, recent, and new marks on the entry. In a private room, every account  that loses access also loses its file keys. The call always returns `true` and skips IDs that match nothing.  To check the result, use `POST api/2.0/files/share`. To delete the rights of one account, use  `PUT api/2.0/files/share` with the access `None`. If a number in `folderIds` or `fileIds` is not a 32-bit  integer, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-security-info/).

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val baseBatchRequestDto : BaseBatchRequestDto =  // BaseBatchRequestDto | 

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.removeSecurityInfo(baseBatchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="sendEditorNotify"></a>
# **sendEditorNotify**
> AceShortArrayWrapper sendEditorNotify (kotlin.Int fileId, MentionMessageRequest mentionMessageRequest)

Sends an email to the accounts mentioned in a file, with a link to the file. The call skips addresses that  belong to no account. Requires the right to comment on the file. Other callers get 403. The call queues emails.  Do not repeat it. Each call sends the emails again. It returns one entry per mentioned account, with the  access of that account to the file. An account without access is in the list too. To give access, use  `PUT api/2.0/files/file/{id}/share`. If sending fails, the call still returns 200. The call is rate-limited.  The call returns 400 if `emails` is missing or `message` is too long. If the file does not exist, the call  returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-editor-notify/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file the mention was made in. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. | |
| **mentionMessageRequest** | [**MentionMessageRequest**](MentionMessageRequest.md)| The notification to send. | [optional] |

### Return type

[**AceShortArrayWrapper**](AceShortArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val fileId : kotlin.Int = 10 // kotlin.Int | The file the mention was made in. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string.
val mentionMessageRequest : MentionMessageRequest =  // MentionMessageRequest | The notification to send.

launch(Dispatchers.IO) {
    val result : AceShortArrayWrapper = webService.sendEditorNotify(fileId, mentionMessageRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="sendEditorNotify-thirdparty"></a>
# **sendEditorNotify** (third-party storage)
> AceShortArrayWrapper sendEditorNotify (kotlin.String fileId, MentionMessageRequest mentionMessageRequest)

Sends an email to the accounts mentioned in a file, with a link to the file. The call skips addresses that  belong to no account. Requires the right to comment on the file. Other callers get 403. The call queues emails.  Do not repeat it. Each call sends the emails again. It returns one entry per mentioned account, with the  access of that account to the file. An account without access is in the list too. To give access, use  `PUT api/2.0/files/file/{id}/share`. If sending fails, the call still returns 200. The call is rate-limited.  The call returns 400 if `emails` is missing or `message` is too long. If the file does not exist, the call  returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-editor-notify/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.String**| The file the mention was made in. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. | |
| **mentionMessageRequest** | [**MentionMessageRequest**](MentionMessageRequest.md)| The notification to send. | [optional] |

### Return type

[**AceShortArrayWrapper**](AceShortArrayWrapper.md)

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val fileId : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The file the mention was made in. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string.
val mentionMessageRequest : MentionMessageRequest =  // MentionMessageRequest | The notification to send.

launch(Dispatchers.IO) {
    val result : AceShortArrayWrapper = webService.sendEditorNotify(fileId, mentionMessageRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFileSecurityInfo"></a>
# **setFileSecurityInfo**
> FileShareArrayWrapper setFileSecurityInfo (kotlin.Int id, SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto)

Changes the access of accounts and groups to a file. The access `None` deletes the rights. Requires the right to  manage access to the file. Other callers get 403. The call changes data, and you can repeat it with the same  body. It skips subjects the caller may not share with. It also skips deactivated accounts, deleted groups, and  files outside My documents and rooms. If `notify` is true, the portal emails the accounts about the change. An  account that got an email about the same access to this file recently gets no new one. A new `sharingMessage`  does not change this. The call returns the new rights of the listed subjects. A repeat skips subjects that  already have the listed access, so it sends no email. A repeated `None` changes nothing but returns the rights  of the other listed subjects. An empty `share` or an unknown file changes nothing and returns an empty list. To  change several entries in one call, use `PUT api/2.0/files/share`. The call returns 400 for an invalid or too  long `email`, too many email invitations, or a too long `sharingMessage`. It also returns 403 if a subject  cannot get the access.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The file whose sharing is being changed. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. | |
| **securityInfoSimpleRequestDto** | [**SecurityInfoSimpleRequestDto**](SecurityInfoSimpleRequestDto.md)| The rights to apply to the file, and whether to announce them by mail. | |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val id : kotlin.Int = 10 // kotlin.Int | The file whose sharing is being changed. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string.
val securityInfoSimpleRequestDto : SecurityInfoSimpleRequestDto =  // SecurityInfoSimpleRequestDto | The rights to apply to the file, and whether to announce them by mail.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.setFileSecurityInfo(id, securityInfoSimpleRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFileSecurityInfo-thirdparty"></a>
# **setFileSecurityInfo** (third-party storage)
> FileShareArrayWrapper setFileSecurityInfo (kotlin.String id, SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto)

Changes the access of accounts and groups to a file. The access `None` deletes the rights. Requires the right to  manage access to the file. Other callers get 403. The call changes data, and you can repeat it with the same  body. It skips subjects the caller may not share with. It also skips deactivated accounts, deleted groups, and  files outside My documents and rooms. If `notify` is true, the portal emails the accounts about the change. An  account that got an email about the same access to this file recently gets no new one. A new `sharingMessage`  does not change this. The call returns the new rights of the listed subjects. A repeat skips subjects that  already have the listed access, so it sends no email. A repeated `None` changes nothing but returns the rights  of the other listed subjects. An empty `share` or an unknown file changes nothing and returns an empty list. To  change several entries in one call, use `PUT api/2.0/files/share`. The call returns 400 for an invalid or too  long `email`, too many email invitations, or a too long `sharingMessage`. It also returns 403 if a subject  cannot get the access.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The file whose sharing is being changed. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. | |
| **securityInfoSimpleRequestDto** | [**SecurityInfoSimpleRequestDto**](SecurityInfoSimpleRequestDto.md)| The rights to apply to the file, and whether to announce them by mail. | |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val id : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The file whose sharing is being changed. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string.
val securityInfoSimpleRequestDto : SecurityInfoSimpleRequestDto =  // SecurityInfoSimpleRequestDto | The rights to apply to the file, and whether to announce them by mail.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.setFileSecurityInfo(id, securityInfoSimpleRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFolderSecurityInfo"></a>
# **setFolderSecurityInfo**
> FileShareArrayWrapper setFolderSecurityInfo (kotlin.Int id, SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto)

Changes the access of accounts and groups to a folder. The access `None` deletes the rights. Requires the right  to manage access to the folder. Other callers get 403. The call changes data, and you can repeat it with the  same body. It skips subjects the caller may not share with. It also skips deactivated accounts and deleted  groups. If `notify` is true, the portal emails the accounts about the change. An account that got an email about  the same access to this folder recently gets no new one. A new `sharingMessage` does not change this. The call  returns the new rights of the listed subjects. A repeat skips subjects that already have the listed access, so  it sends no email. A repeated `None` changes nothing but returns the rights of the other listed subjects. In a  room, a repeated `None` for an account emails a room invitation if `notify` is true. An empty `share` or an  unknown folder changes nothing and returns an empty list. For a room, use `PUT api/2.0/files/rooms/{id}/share`,  which also invites people by email. The call returns 400 for an invalid or too long `email`, too many email  invitations, or a too long `sharingMessage`. It also returns 403 if a subject cannot get the access. In a  private room, a new member without encryption keys or a group also returns 403. Removing a group works.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The folder whose sharing is being changed. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. | |
| **securityInfoSimpleRequestDto** | [**SecurityInfoSimpleRequestDto**](SecurityInfoSimpleRequestDto.md)| The rights to apply to the folder, and whether to announce them by mail. | |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val id : kotlin.Int = 10 // kotlin.Int | The folder whose sharing is being changed. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
val securityInfoSimpleRequestDto : SecurityInfoSimpleRequestDto =  // SecurityInfoSimpleRequestDto | The rights to apply to the folder, and whether to announce them by mail.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.setFolderSecurityInfo(id, securityInfoSimpleRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFolderSecurityInfo-thirdparty"></a>
# **setFolderSecurityInfo** (third-party storage)
> FileShareArrayWrapper setFolderSecurityInfo (kotlin.String id, SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto)

Changes the access of accounts and groups to a folder. The access `None` deletes the rights. Requires the right  to manage access to the folder. Other callers get 403. The call changes data, and you can repeat it with the  same body. It skips subjects the caller may not share with. It also skips deactivated accounts and deleted  groups. If `notify` is true, the portal emails the accounts about the change. An account that got an email about  the same access to this folder recently gets no new one. A new `sharingMessage` does not change this. The call  returns the new rights of the listed subjects. A repeat skips subjects that already have the listed access, so  it sends no email. A repeated `None` changes nothing but returns the rights of the other listed subjects. In a  room, a repeated `None` for an account emails a room invitation if `notify` is true. An empty `share` or an  unknown folder changes nothing and returns an empty list. For a room, use `PUT api/2.0/files/rooms/{id}/share`,  which also invites people by email. The call returns 400 for an invalid or too long `email`, too many email  invitations, or a too long `sharingMessage`. It also returns 403 if a subject cannot get the access. In a  private room, a new member without encryption keys or a group also returns 403. Removing a group works.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The folder whose sharing is being changed. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. | |
| **securityInfoSimpleRequestDto** | [**SecurityInfoSimpleRequestDto**](SecurityInfoSimpleRequestDto.md)| The rights to apply to the folder, and whether to announce them by mail. | |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The folder whose sharing is being changed. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
val securityInfoSimpleRequestDto : SecurityInfoSimpleRequestDto =  // SecurityInfoSimpleRequestDto | The rights to apply to the folder, and whether to announce them by mail.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.setFolderSecurityInfo(id, securityInfoSimpleRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setSecurityInfo"></a>
# **setSecurityInfo**
> FileShareArrayWrapper setSecurityInfo (SecurityInfoRequestDto securityInfoRequestDto)

Changes the access of accounts and groups to the listed files and folders. The access `None` deletes the rights.  Requires the right to manage access to each entry. Other callers get 403. The call changes data, one entry at a  time. You can repeat it with the same body. It stops at the first entry it may not change. Earlier entries stay  changed. It skips subjects the caller may not share with, such as another user's guest. It also skips  deactivated accounts, deleted groups, and files outside My documents and rooms. If `notify` is true, the portal  emails the accounts about the change. It returns the new rights of these subjects on each changed entry. A  skipped subject or entry is not in the answer. An empty `share` changes nothing and returns an empty list. A  repeat skips subjects that already have the listed access, so it sends no email. A repeated `None` changes  nothing but returns the rights of the other listed subjects on that entry. In a listed room, a repeated `None`  for an account emails a room invitation if `notify` is true. For one room, use  `PUT api/2.0/files/rooms/{id}/share`. The call returns 400 for an invalid or too long `email`, too many email  invitations, or a too long `sharingMessage`. It also returns 400 for a numeric id that is not a 32-bit integer.  It returns 403 if a subject cannot get the access. In a private room, a new member without encryption keys or a  group also returns 403. Removing a group works.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **securityInfoRequestDto** | [**SecurityInfoRequestDto**](SecurityInfoRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(SharingApi::class.java)
val securityInfoRequestDto : SecurityInfoRequestDto =  // SecurityInfoRequestDto | 

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.setSecurityInfo(securityInfoRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

