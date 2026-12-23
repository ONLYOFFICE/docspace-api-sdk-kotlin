# RoomsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addRoomTags**](RoomsApi.md#addRoomTags) | **PUT** api/2.0/files/rooms/{id}/tags | Attach tags to a room |
| [**addRoomTags**](RoomsApi.md#addRoomTags-thirdparty) | **PUT** api/2.0/files/rooms/{id}/tags | Attach tags to a room (third-party storage) |
| [**archiveRoom**](RoomsApi.md#archiveRoom) | **PUT** api/2.0/files/rooms/{id}/archive | Archive a room |
| [**archiveRoom**](RoomsApi.md#archiveRoom-thirdparty) | **PUT** api/2.0/files/rooms/{id}/archive | Archive a room (third-party storage) |
| [**changeRoomCover**](RoomsApi.md#changeRoomCover) | **POST** api/2.0/files/rooms/{id}/cover | Change the room cover |
| [**changeRoomCover**](RoomsApi.md#changeRoomCover-thirdparty) | **POST** api/2.0/files/rooms/{id}/cover | Change the room cover (third-party storage) |
| [**createRoom**](RoomsApi.md#createRoom) | **POST** api/2.0/files/rooms | Create a room |
| [**createRoomFromTemplate**](RoomsApi.md#createRoomFromTemplate) | **POST** api/2.0/files/rooms/fromtemplate | Create a room from the template |
| [**createRoomLogo**](RoomsApi.md#createRoomLogo) | **POST** api/2.0/files/rooms/{id}/logo | Set the room logo |
| [**createRoomLogo**](RoomsApi.md#createRoomLogo-thirdparty) | **POST** api/2.0/files/rooms/{id}/logo | Set the room logo (third-party storage) |
| [**createRoomTag**](RoomsApi.md#createRoomTag) | **POST** api/2.0/files/tags | Create a room tag |
| [**createRoomTemplate**](RoomsApi.md#createRoomTemplate) | **POST** api/2.0/files/roomtemplate | Create a room template |
| [**createRoomThirdParty**](RoomsApi.md#createRoomThirdParty) | **POST** api/2.0/files/rooms/thirdparty/{id} | Create a third-party room |
| [**deleteCustomTags**](RoomsApi.md#deleteCustomTags) | **DELETE** api/2.0/files/tags | Delete the custom room tags |
| [**deleteRoom**](RoomsApi.md#deleteRoom) | **DELETE** api/2.0/files/rooms/{id} | Remove a room |
| [**deleteRoom**](RoomsApi.md#deleteRoom-thirdparty) | **DELETE** api/2.0/files/rooms/{id} | Remove a room (third-party storage) |
| [**deleteRoomLogo**](RoomsApi.md#deleteRoomLogo) | **DELETE** api/2.0/files/rooms/{id}/logo | Remove a room logo |
| [**deleteRoomLogo**](RoomsApi.md#deleteRoomLogo-thirdparty) | **DELETE** api/2.0/files/rooms/{id}/logo | Remove a room logo (third-party storage) |
| [**deleteRoomTags**](RoomsApi.md#deleteRoomTags) | **DELETE** api/2.0/files/rooms/{id}/tags | Detach tags from a room |
| [**deleteRoomTags**](RoomsApi.md#deleteRoomTags-thirdparty) | **DELETE** api/2.0/files/rooms/{id}/tags | Detach tags from a room (third-party storage) |
| [**getExternalDbSyncStatus**](RoomsApi.md#getExternalDbSyncStatus) | **GET** api/2.0/files/rooms/{id}/externaldbsync | Get external DB sync status |
| [**getNewRoomItems**](RoomsApi.md#getNewRoomItems) | **GET** api/2.0/files/rooms/{id}/news | Get new items in a room |
| [**getNewRoomItems**](RoomsApi.md#getNewRoomItems-thirdparty) | **GET** api/2.0/files/rooms/{id}/news | Get new items in a room (third-party storage) |
| [**getPublicSettings**](RoomsApi.md#getPublicSettings) | **GET** api/2.0/files/roomtemplate/{id}/public | Get room template public access |
| [**getRoomAiFolder**](RoomsApi.md#getRoomAiFolder) | **GET** api/2.0/files/rooms/{id}/ai | Get the skills folder of an Instructions room |
| [**getRoomCovers**](RoomsApi.md#getRoomCovers) | **GET** api/2.0/files/rooms/covers | Get room cover gallery |
| [**getRoomCreatingStatus**](RoomsApi.md#getRoomCreatingStatus) | **GET** api/2.0/files/rooms/fromtemplate/status | Get the room creation progress |
| [**getRoomIndexExport**](RoomsApi.md#getRoomIndexExport) | **GET** api/2.0/files/rooms/indexexport | Get the room index export |
| [**getRoomInfo**](RoomsApi.md#getRoomInfo) | **GET** api/2.0/files/rooms/{id} | Get room information |
| [**getRoomInfo**](RoomsApi.md#getRoomInfo-thirdparty) | **GET** api/2.0/files/rooms/{id} | Get room information (third-party storage) |
| [**getRoomLinks**](RoomsApi.md#getRoomLinks) | **GET** api/2.0/files/rooms/{id}/links | Get the room links |
| [**getRoomLinks**](RoomsApi.md#getRoomLinks-thirdparty) | **GET** api/2.0/files/rooms/{id}/links | Get the room links (third-party storage) |
| [**getRoomSecurityInfo**](RoomsApi.md#getRoomSecurityInfo) | **GET** api/2.0/files/rooms/{id}/share | Get the room access rights |
| [**getRoomSecurityInfo**](RoomsApi.md#getRoomSecurityInfo-thirdparty) | **GET** api/2.0/files/rooms/{id}/share | Get the room access rights (third-party storage) |
| [**getRoomTagsInfo**](RoomsApi.md#getRoomTagsInfo) | **GET** api/2.0/files/tags | Get available room tags |
| [**getRoomTemplateCreatingStatus**](RoomsApi.md#getRoomTemplateCreatingStatus) | **GET** api/2.0/files/roomtemplate/status | Get room template creation status |
| [**getRoomsFolder**](RoomsApi.md#getRoomsFolder) | **GET** api/2.0/files/rooms | Get rooms |
| [**getRoomsNewItems**](RoomsApi.md#getRoomsNewItems) | **GET** api/2.0/files/rooms/news | Get new items in all rooms |
| [**getRoomsPrimaryExternalLink**](RoomsApi.md#getRoomsPrimaryExternalLink) | **GET** api/2.0/files/rooms/{id}/link | Get the room primary external link |
| [**getRoomsPrimaryExternalLink**](RoomsApi.md#getRoomsPrimaryExternalLink-thirdparty) | **GET** api/2.0/files/rooms/{id}/link | Get the room primary external link (third-party storage) |
| [**hasTagLinks**](RoomsApi.md#hasTagLinks) | **GET** api/2.0/files/tags/{tagName}/haslinks | Check room tag usage |
| [**pinRoom**](RoomsApi.md#pinRoom) | **PUT** api/2.0/files/rooms/{id}/pin | Pin a room |
| [**pinRoom**](RoomsApi.md#pinRoom-thirdparty) | **PUT** api/2.0/files/rooms/{id}/pin | Pin a room (third-party storage) |
| [**reorderRoom**](RoomsApi.md#reorderRoom) | **PUT** api/2.0/files/rooms/{id}/reorder | Reorder room contents |
| [**reorderRoom**](RoomsApi.md#reorderRoom-thirdparty) | **PUT** api/2.0/files/rooms/{id}/reorder | Reorder room contents (third-party storage) |
| [**resendEmailInvitations**](RoomsApi.md#resendEmailInvitations) | **POST** api/2.0/files/rooms/{id}/resend | Resend the room invitations |
| [**resendEmailInvitations**](RoomsApi.md#resendEmailInvitations-thirdparty) | **POST** api/2.0/files/rooms/{id}/resend | Resend the room invitations (third-party storage) |
| [**searchRooms**](RoomsApi.md#searchRooms) | **POST** api/2.0/files/rooms/search | Search the rooms by metadata |
| [**setPublicSettings**](RoomsApi.md#setPublicSettings) | **PUT** api/2.0/files/roomtemplate/public | Set room template public access |
| [**setRoomLink**](RoomsApi.md#setRoomLink) | **PUT** api/2.0/files/rooms/{id}/links | Set the room external or invitation link |
| [**setRoomLink**](RoomsApi.md#setRoomLink-thirdparty) | **PUT** api/2.0/files/rooms/{id}/links | Set the room external or invitation link (third-party storage) |
| [**setRoomSecurity**](RoomsApi.md#setRoomSecurity) | **PUT** api/2.0/files/rooms/{id}/share | Set the room access rights |
| [**setRoomSecurity**](RoomsApi.md#setRoomSecurity-thirdparty) | **PUT** api/2.0/files/rooms/{id}/share | Set the room access rights (third-party storage) |
| [**startExternalDbSync**](RoomsApi.md#startExternalDbSync) | **POST** api/2.0/files/rooms/{id}/externaldbsync | Start external DB sync |
| [**startRoomIndexExport**](RoomsApi.md#startRoomIndexExport) | **POST** api/2.0/files/rooms/{id}/indexexport | Start the room index export |
| [**terminateRoomIndexExport**](RoomsApi.md#terminateRoomIndexExport) | **DELETE** api/2.0/files/rooms/indexexport | Terminate the room index export |
| [**unarchiveRoom**](RoomsApi.md#unarchiveRoom) | **PUT** api/2.0/files/rooms/{id}/unarchive | Unarchive a room |
| [**unarchiveRoom**](RoomsApi.md#unarchiveRoom-thirdparty) | **PUT** api/2.0/files/rooms/{id}/unarchive | Unarchive a room (third-party storage) |
| [**unpinRoom**](RoomsApi.md#unpinRoom) | **PUT** api/2.0/files/rooms/{id}/unpin | Unpin a room |
| [**unpinRoom**](RoomsApi.md#unpinRoom-thirdparty) | **PUT** api/2.0/files/rooms/{id}/unpin | Unpin a room (third-party storage) |
| [**updateRoom**](RoomsApi.md#updateRoom) | **PUT** api/2.0/files/rooms/{id} | Update a room |
| [**updateRoom**](RoomsApi.md#updateRoom-thirdparty) | **PUT** api/2.0/files/rooms/{id} | Update a room (third-party storage) |
| [**updateRoomTag**](RoomsApi.md#updateRoomTag) | **PUT** api/2.0/files/tags | Rename a room tag |
| [**uploadRoomLogo**](RoomsApi.md#uploadRoomLogo) | **POST** api/2.0/files/logos | Upload a room logo image |



<a id="addRoomTags"></a>
# **addRoomTags**
> FolderWrapper addRoomTags (kotlin.Int id, BatchTagsRequestDto batchTagsRequestDto)

Adds tags to a room and returns the room with all its tags. All rooms of the portal share one set of tags. The  call creates each name that the portal does not have yet. Requires the room manager role in the room, or a  DocSpace admin. Other callers get 403. An archived room also returns 403. The call changes data, and you can  repeat it with the same body. It keeps the tags that the room already has. An empty list changes nothing. A  tag has no ID, so the call finds it by name. To list the existing names, use `GET api/2.0/files/tags`. The  call returns 400 for a null, blank, or too long name. If the room does not exist, the call returns 404. To  remove tags from a room, use `DELETE api/2.0/files/rooms/{id}/tags`. The tags then stay in the portal.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/add-room-tags/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **batchTagsRequestDto** | [**BatchTagsRequestDto**](BatchTagsRequestDto.md)| The names to attach or to detach. | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val batchTagsRequestDto : BatchTagsRequestDto =  // BatchTagsRequestDto | The names to attach or to detach.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.addRoomTags(id, batchTagsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="addRoomTags-thirdparty"></a>
# **addRoomTags** (third-party storage)
> ThirdPartyFolderWrapper addRoomTags (kotlin.String id, BatchTagsRequestDto batchTagsRequestDto)

Adds tags to a room and returns the room with all its tags. All rooms of the portal share one set of tags. The  call creates each name that the portal does not have yet. Requires the room manager role in the room, or a  DocSpace admin. Other callers get 403. An archived room also returns 403. The call changes data, and you can  repeat it with the same body. It keeps the tags that the room already has. An empty list changes nothing. A  tag has no ID, so the call finds it by name. To list the existing names, use `GET api/2.0/files/tags`. The  call returns 400 for a null, blank, or too long name. If the room does not exist, the call returns 404. To  remove tags from a room, use `DELETE api/2.0/files/rooms/{id}/tags`. The tags then stay in the portal.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/add-room-tags/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **batchTagsRequestDto** | [**BatchTagsRequestDto**](BatchTagsRequestDto.md)| The names to attach or to detach. | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val batchTagsRequestDto : BatchTagsRequestDto =  // BatchTagsRequestDto | The names to attach or to detach.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.addRoomTags(id, batchTagsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="archiveRoom"></a>
# **archiveRoom**
> FileOperationWrapper archiveRoom (kotlin.Int id, ArchiveRoomRequest archiveRoomRequest)

Starts a background job that moves a room to the Archive section, and returns the job record. Members can still  read an archived room. Only deleting or unarchiving the room changes it. No one can create, rename, or edit  files in it, or change its settings, tags, logo, or links. Requires the room manager role in the room. Other  callers get 403. A DocSpace admin without an invitation also gets 403. The call queues work. Repeat `GET  api/2.0/files/fileops` until `finished` is true. You can repeat the call on an archived room. The `deleteAfter`  field sets only how long the finished record stays. A room of the AI hub section cannot be archived and returns  403. To remove one, use `DELETE api/2.0/files/rooms/{id}`. A folder that is not a room also returns 403.  A room with a file that is locked or being edited also returns 403. If the room does not exist or is a room  template, the call returns 404. If a string `id` points to a storage account that is not connected, the call  returns 400. To restore the room, use `PUT api/2.0/files/rooms/{id}/unarchive`.  Raises the `room.archived` webhook once the queued operation moves the room to the archive, for an AI agent as well.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/archive-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **archiveRoomRequest** | [**ArchiveRoomRequest**](ArchiveRoomRequest.md)| The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request. | [optional] |

### Return type

[**FileOperationWrapper**](FileOperationWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val archiveRoomRequest : ArchiveRoomRequest =  // ArchiveRoomRequest | The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request.

launch(Dispatchers.IO) {
    val result : FileOperationWrapper = webService.archiveRoom(id, archiveRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="archiveRoom-thirdparty"></a>
# **archiveRoom** (third-party storage)
> FileOperationWrapper archiveRoom (kotlin.String id, ArchiveRoomRequest archiveRoomRequest)

Starts a background job that moves a room to the Archive section, and returns the job record. Members can still  read an archived room. Only deleting or unarchiving the room changes it. No one can create, rename, or edit  files in it, or change its settings, tags, logo, or links. Requires the room manager role in the room. Other  callers get 403. A DocSpace admin without an invitation also gets 403. The call queues work. Repeat `GET  api/2.0/files/fileops` until `finished` is true. You can repeat the call on an archived room. The `deleteAfter`  field sets only how long the finished record stays. A room of the AI hub section cannot be archived and returns  403. To remove one, use `DELETE api/2.0/files/rooms/{id}`. A folder that is not a room also returns 403.  A room with a file that is locked or being edited also returns 403. If the room does not exist or is a room  template, the call returns 404. If a string `id` points to a storage account that is not connected, the call  returns 400. To restore the room, use `PUT api/2.0/files/rooms/{id}/unarchive`.  Raises the `room.archived` webhook once the queued operation moves the room to the archive, for an AI agent as well.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/archive-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **archiveRoomRequest** | [**ArchiveRoomRequest**](ArchiveRoomRequest.md)| The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request. | [optional] |

### Return type

[**FileOperationWrapper**](FileOperationWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val archiveRoomRequest : ArchiveRoomRequest =  // ArchiveRoomRequest | The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request.

launch(Dispatchers.IO) {
    val result : FileOperationWrapper = webService.archiveRoom(id, archiveRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="changeRoomCover"></a>
# **changeRoomCover**
> FolderWrapper changeRoomCover (kotlin.Int id, CoverRequestDto coverRequestDto)

Changes the cover image and the background color of a room, and returns the room. You can send either field  alone. An empty `cover` removes the cover, and an empty `color` restores the default. An empty body changes  nothing. The room shows its cover only while it has no logo. A logo from `POST api/2.0/files/rooms/{id}/logo`  hides the cover but keeps it. Requires the room manager role in the room. Other callers get 403. An archived  room also returns 403. The call changes data, and you can repeat it with the same body. The cover stays after  archiving and unarchiving. The call returns 400 for an unknown `cover` or an invalid `color`. If the room does  not exist or was deleted, the call returns 404.  Raises the `room.updated` webhook when the color or the cover changes. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/change-room-cover/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to change, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **coverRequestDto** | [**CoverRequestDto**](CoverRequestDto.md)| The cover and the colour to apply. Either half may be sent on its own, and an empty object leaves the room as  it is. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to change, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val coverRequestDto : CoverRequestDto =  // CoverRequestDto | The cover and the colour to apply. Either half may be sent on its own, and an empty object leaves the room as  it is.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.changeRoomCover(id, coverRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="changeRoomCover-thirdparty"></a>
# **changeRoomCover** (third-party storage)
> ThirdPartyFolderWrapper changeRoomCover (kotlin.String id, CoverRequestDto coverRequestDto)

Changes the cover image and the background color of a room, and returns the room. You can send either field  alone. An empty `cover` removes the cover, and an empty `color` restores the default. An empty body changes  nothing. The room shows its cover only while it has no logo. A logo from `POST api/2.0/files/rooms/{id}/logo`  hides the cover but keeps it. Requires the room manager role in the room. Other callers get 403. An archived  room also returns 403. The call changes data, and you can repeat it with the same body. The cover stays after  archiving and unarchiving. The call returns 400 for an unknown `cover` or an invalid `color`. If the room does  not exist or was deleted, the call returns 404.  Raises the `room.updated` webhook when the color or the cover changes. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/change-room-cover/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to change, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **coverRequestDto** | [**CoverRequestDto**](CoverRequestDto.md)| The cover and the colour to apply. Either half may be sent on its own, and an empty object leaves the room as  it is. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to change, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val coverRequestDto : CoverRequestDto =  // CoverRequestDto | The cover and the colour to apply. Either half may be sent on its own, and an empty object leaves the room as  it is.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.changeRoomCover(id, coverRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createRoom"></a>
# **createRoom**
> FolderWrapper createRoom (CreateRoomRequestDto createRoomRequestDto)

Creates a room in the Rooms section and returns it. The call creates an Instructions room, a Knowledge room, or  an AI project in the AI rooms section instead. You cannot change `roomType` after this call. Requires a DocSpace  admin or a room admin. Other callers get 403. At the room limit or on a restricted tariff, a user or a guest  gets 402. It comes instead of the 403 for the user type, not of the other 403s. For AI rooms, the AI agent limit  applies instead. The call changes data. Do not repeat it. Each call creates another room. A repeat with the same  `logo` returns 404 but still creates a room. That room has no logo, tags, or primary external link. The call  adds the tag names that the portal does not have yet. A public room and a form filling room get a primary  external link. To invite members, use `PUT api/2.0/files/rooms/{id}/share` after this call. The call returns 400  if `title` is blank, `cover` is unknown, or `share` is not empty. It also returns 400 if `private` is set  together with `indexing`, a lifetime, or a watermark. A private public room, form filling room, or AI agent also  returns 400. Nothing is created then. A room of the AI rooms section also returns 400 with settings that do not  apply to its type. The call returns 402 if the portal reached the room limit of its plan. It also returns 402 if  the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. AI rooms count toward the AI  agent limit instead. A logo that does not fit into the storage quota also returns 402. The call returns 403 if  `quota` is set while room quotas are turned off, or is over the portal limit. For AI rooms, the AI agent quota  decides. It also returns 403 for a public room while the portal forbids external sharing. A private room also  returns 403 if the caller has no encryption keys. It also returns 403 while the end-to-end encrypted rooms app  is off. A Knowledge room returns 403 while vectorization is turned off. An AI project returns 403 while the  portal has no AI service and no AI provider. It also returns 403 while AI features are turned off. If  `logo.tmpFile` names no uploaded picture, or one already used, the call returns 404.  Raises the `room.created` webhook when `roomType` is not `AiRoom`, `AiProjectRoom`, `InstructionsRoom` or `KnowledgeRoom`. Raises the `agent.created` webhook instead when `roomType` is `AiRoom` or `AiProjectRoom`. Raises the `skillSet.created` webhook instead when `roomType` is `InstructionsRoom`. Raises the `knowledgeBase.created` webhook instead when `roomType` is `KnowledgeRoom`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createRoomRequestDto** | [**CreateRoomRequestDto**](CreateRoomRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val createRoomRequestDto : CreateRoomRequestDto =  // CreateRoomRequestDto | 

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.createRoom(createRoomRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createRoomFromTemplate"></a>
# **createRoomFromTemplate**
> RoomFromTemplateStatusWrapper createRoomFromTemplate (CreateRoomFromTemplateDto createRoomFromTemplateDto)

Starts a job that creates a room in the Rooms section from a room template. Requires read access to the template  and the right to create rooms. Other callers get 403. A user or a guest cannot create rooms. The call queues  work and returns the progress record of the job. The room does not exist yet when the response arrives. Repeat  `GET api/2.0/files/rooms/fromtemplate/status` until `isCompleted` is true. Then take `roomId` from it. A  non-empty `error` means that the job failed. The job fails if the template is a public room while the portal  forbids external sharing. It also fails if the portal reached the room limit of its plan. The same holds if the  tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The portal keeps one job record per  account. Starting a new job deletes the record of a finished one. Wait for the running job to end before you  start the next one. Settings that the body leaves out come from the template. With `copyLogo`, the call ignores  `logo`. The call returns 400 if `title` is blank or `private` is true. No private room is made from a template.  It returns 403 if `quota` is set while the quota for this kind of room is turned off. If no room template has  the `templateId`, the call returns 404.  Raises the `room.created` webhook once the queued operation builds the room. Raises the `room.updated` webhook after it when `quota` is given. Raises the `agent.created` webhook instead for a room built from an AI agent template. Raises the `agent.updated` webhook instead for such a room with `quota`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-from-template/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createRoomFromTemplateDto** | [**CreateRoomFromTemplateDto**](CreateRoomFromTemplateDto.md)|  | [optional] |

### Return type

[**RoomFromTemplateStatusWrapper**](RoomFromTemplateStatusWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val createRoomFromTemplateDto : CreateRoomFromTemplateDto =  // CreateRoomFromTemplateDto | 

launch(Dispatchers.IO) {
    val result : RoomFromTemplateStatusWrapper = webService.createRoomFromTemplate(createRoomFromTemplateDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createRoomLogo"></a>
# **createRoomLogo**
> FolderWrapper createRoomLogo (kotlin.Int id, LogoRequest logoRequest)

Sets an uploaded image as the room logo, and returns the room with the URLs of four logo sizes. First,  upload the image with `POST api/2.0/files/logos`. Then pass the returned path in `tmpFile`. An empty `tmpFile`  changes nothing. Use `x`, `y`, `width`, and `height` to crop the image. A position without a size returns 400,  but a size without a position works. The logo hides the cover of the room. If you delete the logo, the room  shows the cover again. Requires the room manager role in the room. Other callers get 403. An archived room  also returns 403. The call changes data. The portal deletes the uploaded image after this call, so a repeated  call returns 404. A path that another account uploaded returns 403. The call returns 400 for a crop outside  the image or a value out of range. If the logo does not fit the portal storage quota, the call returns 402. If  the room does not exist, the call returns 404.  Raises the `room.updated` webhook when a logo is given in `tmpFile`. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-logo/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room the logo is set on. | |
| **logoRequest** | [**LogoRequest**](LogoRequest.md)| The uploaded picture and the piece of it to use. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room the logo is set on.
val logoRequest : LogoRequest =  // LogoRequest | The uploaded picture and the piece of it to use.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.createRoomLogo(id, logoRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createRoomLogo-thirdparty"></a>
# **createRoomLogo** (third-party storage)
> ThirdPartyFolderWrapper createRoomLogo (kotlin.String id, LogoRequest logoRequest)

Sets an uploaded image as the room logo, and returns the room with the URLs of four logo sizes. First,  upload the image with `POST api/2.0/files/logos`. Then pass the returned path in `tmpFile`. An empty `tmpFile`  changes nothing. Use `x`, `y`, `width`, and `height` to crop the image. A position without a size returns 400,  but a size without a position works. The logo hides the cover of the room. If you delete the logo, the room  shows the cover again. Requires the room manager role in the room. Other callers get 403. An archived room  also returns 403. The call changes data. The portal deletes the uploaded image after this call, so a repeated  call returns 404. A path that another account uploaded returns 403. The call returns 400 for a crop outside  the image or a value out of range. If the logo does not fit the portal storage quota, the call returns 402. If  the room does not exist, the call returns 404.  Raises the `room.updated` webhook when a logo is given in `tmpFile`. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-logo/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room the logo is set on. | |
| **logoRequest** | [**LogoRequest**](LogoRequest.md)| The uploaded picture and the piece of it to use. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room the logo is set on.
val logoRequest : LogoRequest =  // LogoRequest | The uploaded picture and the piece of it to use.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.createRoomLogo(id, logoRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createRoomTag"></a>
# **createRoomTag**
> StringWrapper createRoomTag (CreateTagRequestDto createTagRequestDto)

Creates a custom room tag in the portal catalog and returns its name. The tag belongs to the portal, not to the  caller. Requires a DocSpace admin or a room admin. Other callers get 403. The call changes data. If a tag with  this name exists, the call returns that tag and creates nothing. So you can repeat it with the same body. Use  the returned name in the `tags` filter of `GET api/2.0/files/rooms` and in the room tag calls. To attach the  tag to a room, use `PUT api/2.0/files/rooms/{id}/tags`. That call also creates a missing tag. To read the  catalog, use `GET api/2.0/files/tags`. The call returns 400 if the name is missing, empty, has only spaces, or  is too long.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-tag/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createTagRequestDto** | [**CreateTagRequestDto**](CreateTagRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val createTagRequestDto : CreateTagRequestDto =  // CreateTagRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.createRoomTag(createTagRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createRoomTemplate"></a>
# **createRoomTemplate**
> RoomTemplateStatusWrapper createRoomTemplate (RoomTemplateDto roomTemplateDto)

Starts a job that creates a room template from a room, and returns the job state. The portal saves the template  in the Templates section. The template takes the type, indexing, storage limit, lifetime, download, and  watermark settings of the room. The job copies the files and ordinary subfolders of the room, but not its  service subfolders. Requires room manager access to the source room. Other callers get 403, even a DocSpace  admin. The call queues work. Poll `GET api/2.0/files/roomtemplate/status` until `isCompleted` is true, then read  `templateId`. While a job of the caller runs, a repeated call starts nothing and returns its state. After the  job ends, a repeated call creates another template. If `public` is true, the call ignores `share` and `groups`  and shares the template with everyone. If `copyLogo` is true, the call ignores `logo`. If `roomId` is not a  room of the Rooms section, the call returns 404. The call returns 403 if the room is archived or private. It  also returns 403 if `quota` is set while room quotas are turned off. The call returns 400 if `roomId` is  missing, `title` is empty, or a value breaks its limits.  Raises the `room.created` webhook for the new template, once the queued operation builds it. Raises the `room.updated` webhook after it when `quota` is given. Raises the `agent.created` webhook instead for an AI agent template. Raises the `agent.updated` webhook instead for an AI agent template with `quota`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-template/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **roomTemplateDto** | [**RoomTemplateDto**](RoomTemplateDto.md)|  | [optional] |

### Return type

[**RoomTemplateStatusWrapper**](RoomTemplateStatusWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val roomTemplateDto : RoomTemplateDto =  // RoomTemplateDto | 

launch(Dispatchers.IO) {
    val result : RoomTemplateStatusWrapper = webService.createRoomTemplate(roomTemplateDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createRoomThirdParty"></a>
# **createRoomThirdParty**
> ThirdPartyFolderWrapper createRoomThirdParty (kotlin.String id, CreateThirdPartyRoomRequest createThirdPartyRoomRequest)

Creates a room in the Rooms section from a folder of a connected third-party storage account. The files of the  room stay in that storage. First, connect the storage account for rooms with `POST api/2.0/files/thirdparty`.  Requires a DocSpace admin or a room admin who connected this storage account. Other callers get 403. The call  changes data. One storage account backs only one room. So a repeated call returns 403. With `createAsNewFolder`,  the room is a new subfolder named after `title`. Otherwise the folder from the path becomes the room, and the  call ignores `tags` and `logo`. The call ignores `indexing` and `denyDownload` in both modes. A public room and  a form filling room get a primary external link. To read it, use `GET api/2.0/files/rooms/{id}/link`. The call  returns 400 if the storage account is not connected. It returns 402 if the portal reached the room limit of its  plan. It also returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. It  returns 403 if the storage account was not connected for rooms. It also returns 403 for a public room while the  portal forbids external sharing. A room type of the AI rooms section also returns 403. With `createAsNewFolder`,  a subfolder that cannot be created also returns 403. If a storage other than SharePoint is full, the call can  return 400 instead. The user has to free up space there first. If `id` is not a folder of a connected storage  account, the call returns 404.  Raises the `room.created` webhook when `roomType` is not `AiRoom`. Raises the `agent.created` webhook instead when `roomType` is `AiRoom`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-third-party/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The identifier of the folder in the connected third-party storage that becomes the room, or receives it as a  subfolder. Folder identifiers of a connected account are strings and are returned by the folder listings of  that account. | |
| **createThirdPartyRoomRequest** | [**CreateThirdPartyRoomRequest**](CreateThirdPartyRoomRequest.md)| The settings of the room to be created out of the folder. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = box-12-|280143035119 // kotlin.String | The identifier of the folder in the connected third-party storage that becomes the room, or receives it as a  subfolder. Folder identifiers of a connected account are strings and are returned by the folder listings of  that account.
val createThirdPartyRoomRequest : CreateThirdPartyRoomRequest =  // CreateThirdPartyRoomRequest | The settings of the room to be created out of the folder.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.createRoomThirdParty(id, createThirdPartyRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteCustomTags"></a>
# **deleteCustomTags**
> void deleteCustomTags (BatchTagsRequestDto batchTagsRequestDto)

Deletes custom room tags from the portal catalog and removes them from every room. The rooms and their content  stay. Requires a DocSpace admin. Other callers get 403. A room admin can create tags but also gets 403 here. The  call cannot be undone. Creating the name again with `POST api/2.0/files/tags` restores the tag but not its  rooms. The call matches names, ignoring case on MySQL, and skips names that are not in the catalog. An empty  list changes nothing. So a success does not prove that a tag was deleted, and you can repeat the call. To check  a tag first, use `GET api/2.0/files/tags/{tagName}/haslinks`. The response has no body. To remove a tag from one  room only, use `DELETE api/2.0/files/rooms/{id}/tags`. The call returns 400 if `names` is missing, or a name is  empty, has only spaces, or is too long.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-custom-tags/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **batchTagsRequestDto** | [**BatchTagsRequestDto**](BatchTagsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val batchTagsRequestDto : BatchTagsRequestDto =  // BatchTagsRequestDto | 

launch(Dispatchers.IO) {
    webService.deleteCustomTags(batchTagsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteRoom"></a>
# **deleteRoom**
> FileOperationWrapper deleteRoom (kotlin.Int id, DeleteRoomRequest deleteRoomRequest)

Starts a background job that deletes a room with all its contents, and returns the job record. The job does  not move the room to Trash, so the deletion cannot be undone. An archived room is deleted the same way. Requires the right  to delete the room. Other callers get 403. The call checks the right before it queues the job. The job checks  it again, so read the `error` of the finished job. Repeat `GET api/2.0/files/fileops` until `finished` is  true. You can also read the record by its `id`. The portal keeps the record until you read it once after the  job ends. The job ignores `deleteAfter` in the body. If the room does not exist, the call returns 404. A repeat  after the job ends also returns 404. A repeat while the job runs queues a second job. If a string `id` points to  a storage account that is not connected, the call returns 400.  Raises the `room.deleted` webhook once the queued operation deletes the room. Raises the `agent.deleted` webhook instead when the room is an AI agent. Raises the `skillSet.deleted` webhook instead when the room is a skill set. Raises the `knowledgeBase.deleted` webhook instead when the room is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to delete, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **deleteRoomRequest** | [**DeleteRoomRequest**](DeleteRoomRequest.md)| The body of the request. It is required even though the deletion does not depend on what it holds. | |

### Return type

[**FileOperationWrapper**](FileOperationWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 10 // kotlin.Int | The room to delete, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val deleteRoomRequest : DeleteRoomRequest =  // DeleteRoomRequest | The body of the request. It is required even though the deletion does not depend on what it holds.

launch(Dispatchers.IO) {
    val result : FileOperationWrapper = webService.deleteRoom(id, deleteRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteRoom-thirdparty"></a>
# **deleteRoom** (third-party storage)
> FileOperationWrapper deleteRoom (kotlin.String id, DeleteRoomRequest deleteRoomRequest)

Starts a background job that deletes a room with all its contents, and returns the job record. The job does  not move the room to Trash, so the deletion cannot be undone. An archived room is deleted the same way. Requires the right  to delete the room. Other callers get 403. The call checks the right before it queues the job. The job checks  it again, so read the `error` of the finished job. Repeat `GET api/2.0/files/fileops` until `finished` is  true. You can also read the record by its `id`. The portal keeps the record until you read it once after the  job ends. The job ignores `deleteAfter` in the body. If the room does not exist, the call returns 404. A repeat  after the job ends also returns 404. A repeat while the job runs queues a second job. If a string `id` points to  a storage account that is not connected, the call returns 400.  Raises the `room.deleted` webhook once the queued operation deletes the room. Raises the `agent.deleted` webhook instead when the room is an AI agent. Raises the `skillSet.deleted` webhook instead when the room is a skill set. Raises the `knowledgeBase.deleted` webhook instead when the room is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to delete, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **deleteRoomRequest** | [**DeleteRoomRequest**](DeleteRoomRequest.md)| The body of the request. It is required even though the deletion does not depend on what it holds. | |

### Return type

[**FileOperationWrapper**](FileOperationWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to delete, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val deleteRoomRequest : DeleteRoomRequest =  // DeleteRoomRequest | The body of the request. It is required even though the deletion does not depend on what it holds.

launch(Dispatchers.IO) {
    val result : FileOperationWrapper = webService.deleteRoom(id, deleteRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteRoomLogo"></a>
# **deleteRoomLogo**
> FolderWrapper deleteRoomLogo (kotlin.Int id)

Deletes the logo of a room and returns the room with empty logo URLs. The room then shows its cover and color  again. To change the cover, use `POST api/2.0/files/rooms/{id}/cover`. The call changes nothing else in the  room. Requires the room manager role in the room. Other callers get 403. An editor of the room also gets 403.  An archived room also returns 403. The call changes data, and you can repeat it. A room without a logo  returns 200. If the room does not exist or was deleted, the call returns 404. If a string `id` points to a  storage account that is not connected, the call returns 400. To set a new logo, use  `POST api/2.0/files/logos`, then `POST api/2.0/files/rooms/{id}/logo`.  Raises the `room.updated` webhook when the room had a logo. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-logo/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.deleteRoomLogo(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="deleteRoomLogo-thirdparty"></a>
# **deleteRoomLogo** (third-party storage)
> ThirdPartyFolderWrapper deleteRoomLogo (kotlin.String id)

Deletes the logo of a room and returns the room with empty logo URLs. The room then shows its cover and color  again. To change the cover, use `POST api/2.0/files/rooms/{id}/cover`. The call changes nothing else in the  room. Requires the room manager role in the room. Other callers get 403. An editor of the room also gets 403.  An archived room also returns 403. The call changes data, and you can repeat it. A room without a logo  returns 200. If the room does not exist or was deleted, the call returns 404. If a string `id` points to a  storage account that is not connected, the call returns 400. To set a new logo, use  `POST api/2.0/files/logos`, then `POST api/2.0/files/rooms/{id}/logo`.  Raises the `room.updated` webhook when the room had a logo. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-logo/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.deleteRoomLogo(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="deleteRoomTags"></a>
# **deleteRoomTags**
> FolderWrapper deleteRoomTags (kotlin.Int id, BatchTagsRequestDto batchTagsRequestDto)

Removes tags from a room and returns the room with its other tags. The tags stay in the portal and on other  rooms, even a tag that has no rooms left. To delete a tag from the portal, use `DELETE api/2.0/files/tags`.  Requires the room manager role in the room, or a DocSpace admin. Other callers get 403. An archived room also  returns 403. The call changes data, and you can repeat it with the same body. It skips names that the portal  or the room does not have. So check the returned tags to see what changed. An empty list changes nothing. The  call returns 400 for a null, blank, or too long name. If the room does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-tags/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **batchTagsRequestDto** | [**BatchTagsRequestDto**](BatchTagsRequestDto.md)| The names to attach or to detach. | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val batchTagsRequestDto : BatchTagsRequestDto =  // BatchTagsRequestDto | The names to attach or to detach.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.deleteRoomTags(id, batchTagsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteRoomTags-thirdparty"></a>
# **deleteRoomTags** (third-party storage)
> ThirdPartyFolderWrapper deleteRoomTags (kotlin.String id, BatchTagsRequestDto batchTagsRequestDto)

Removes tags from a room and returns the room with its other tags. The tags stay in the portal and on other  rooms, even a tag that has no rooms left. To delete a tag from the portal, use `DELETE api/2.0/files/tags`.  Requires the room manager role in the room, or a DocSpace admin. Other callers get 403. An archived room also  returns 403. The call changes data, and you can repeat it with the same body. It skips names that the portal  or the room does not have. So check the returned tags to see what changed. An empty list changes nothing. The  call returns 400 for a null, blank, or too long name. If the room does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-tags/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **batchTagsRequestDto** | [**BatchTagsRequestDto**](BatchTagsRequestDto.md)| The names to attach or to detach. | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val batchTagsRequestDto : BatchTagsRequestDto =  // BatchTagsRequestDto | The names to attach or to detach.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.deleteRoomTags(id, batchTagsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="getExternalDbSyncStatus"></a>
# **getExternalDbSyncStatus**
> ExternalDbSyncTaskWrapper getExternalDbSyncStatus (kotlin.Int id)

Returns the record of the job that exports form data of a form filling room to the external database. Requires  editing access to a form filling room. Other callers get 403. Any other room also returns 403. The call is  read-only. This is the call to poll after `POST api/2.0/files/rooms/{id}/externaldbsync`. Repeat it until  `isCompleted` is true. Then read the result of each form in `forms`. The body is empty if the room has no job.  The record belongs to the room, so every member with editing access sees the same job. If the room does not  exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-external-db-sync-status/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

### Return type

[**ExternalDbSyncTaskWrapper**](ExternalDbSyncTaskWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : ExternalDbSyncTaskWrapper = webService.getExternalDbSyncStatus(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getNewRoomItems"></a>
# **getNewRoomItems**
> NewItemsFileEntryBaseArrayWrapper getNewRoomItems (kotlin.Int id)

Returns the files of a room that are new for the caller, grouped by the day of the last change. The newest  day comes first, and in each day the newest file comes first. The list has only files, including files in  subfolders at any depth. A new folder is not an entry. Changes of the caller are never new for the caller. A  deleted file leaves the list. Requires read access to the room. Other callers get 403. The call is read-only  and keeps the new-item marks. Opening the room with `GET api/2.0/files/rooms/{id}` clears them, so call this  one first. An empty array means that nothing is new. A folder in Trash returns 403. If the room does not  exist or was deleted, the call returns 404. If a string `id` points to a storage account that is not  connected, the call returns 400. To read the new items of all rooms, use `GET api/2.0/files/rooms/news`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-new-room-items/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

### Return type

[**NewItemsFileEntryBaseArrayWrapper**](NewItemsFileEntryBaseArrayWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : NewItemsFileEntryBaseArrayWrapper = webService.getNewRoomItems(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getNewRoomItems-thirdparty"></a>
# **getNewRoomItems** (third-party storage)
> NewItemsFileEntryBaseArrayWrapper getNewRoomItems (kotlin.String id)

Returns the files of a room that are new for the caller, grouped by the day of the last change. The newest  day comes first, and in each day the newest file comes first. The list has only files, including files in  subfolders at any depth. A new folder is not an entry. Changes of the caller are never new for the caller. A  deleted file leaves the list. Requires read access to the room. Other callers get 403. The call is read-only  and keeps the new-item marks. Opening the room with `GET api/2.0/files/rooms/{id}` clears them, so call this  one first. An empty array means that nothing is new. A folder in Trash returns 403. If the room does not  exist or was deleted, the call returns 404. If a string `id` points to a storage account that is not  connected, the call returns 400. To read the new items of all rooms, use `GET api/2.0/files/rooms/news`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-new-room-items/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

### Return type

[**NewItemsFileEntryBaseArrayWrapper**](NewItemsFileEntryBaseArrayWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : NewItemsFileEntryBaseArrayWrapper = webService.getNewRoomItems(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getPublicSettings"></a>
# **getPublicSettings**
> BooleanWrapper getPublicSettings (kotlin.Int id)

Returns whether a room template is shared with everyone. If `true`, the Everyone group has read access. Then any  user who can create rooms can use the template with `POST api/2.0/files/rooms/fromtemplate`. If `false`, only  the owner of the template and the users it is shared with can use it. Requires read access to the template.  Other callers get 403, even a DocSpace admin. The user types user and guest always get 403. The call is  read-only. It returns 404 if `id` is an ordinary room, a deleted template, or unknown. If `id` is less than 1,  the call returns 400. To change the setting, use `PUT api/2.0/files/roomtemplate/public`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-public-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The identifier of the room template. Take it from `templateId` of `GET api/2.0/files/roomtemplate/status`, or  from the folder list of `GET api/2.0/files/rooms` called with `searchArea` set to 4; an identifier of an  ordinary room is not accepted. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1234 // kotlin.Int | The identifier of the room template. Take it from `templateId` of `GET api/2.0/files/roomtemplate/status`, or  from the folder list of `GET api/2.0/files/rooms` called with `searchArea` set to 4; an identifier of an  ordinary room is not accepted.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.getPublicSettings(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomAiFolder"></a>
# **getRoomAiFolder**
> FolderContentWrapper getRoomAiFolder (kotlin.Int id, FilterType filterType, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue)

Returns one page of the root folder of an Instructions room. Its Markdown files are the skills of the AI chat.  The response has the same shape as `GET api/2.0/files/{folderId}`. Requires read access to the room. Other  callers get 403. The call is read-only. To find Instructions rooms, use the `withAiFolder` filter of  `GET api/2.0/files/rooms`. The call returns 404 if the room does not exist or is not an Instructions room. It  returns 400 if `count` is out of range or `startIndex` is negative.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-ai-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The Instructions room whose skills are listed, named by the identifier that `GET api/2.0/files/rooms` reports  for it. | |
| **filterType** | [**FilterType**](.md)| Narrows the listing to a single kind of entry, such as documents, spreadsheets or images. Omit it to list every  kind the folder holds. | [optional] [enum: 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 17, 20, 22, 23, 24, 25, 26, 27, 28, 29] |
| **count** | **kotlin.Int**| The size of one page of the listing. Pair it with `startIndex` to walk through the result, and compare the two  with `total` in the response to see when the last page has been read. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the entries are ordered by, matched case-insensitively against the file sort fields,  such as `DateAndTime`, `AZ`, `Size` or `Type`. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction in which the `sortBy` field is ordered. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The search string the listing is filtered by: it is matched as a substring of entry titles. Omit it to list  the folder unfiltered. | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The Instructions room whose skills are listed, named by the identifier that `GET api/2.0/files/rooms` reports  for it.
val filterType : FilterType = 1 // FilterType | Narrows the listing to a single kind of entry, such as documents, spreadsheets or images. Omit it to list every  kind the folder holds.
val count : kotlin.Int = 25 // kotlin.Int | The size of one page of the listing. Pair it with `startIndex` to walk through the result, and compare the two  with `total` in the response to see when the last page has been read.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the entries are ordered by, matched case-insensitively against the file sort fields,  such as `DateAndTime`, `AZ`, `Size` or `Type`.
val sortOrder : SortOrder = 1 // SortOrder | The direction in which the `sortBy` field is ordered.
val filterValue : kotlin.String = skill // kotlin.String | The search string the listing is filtered by: it is matched as a substring of entry titles. Omit it to list  the folder unfiltered.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.getRoomAiFolder(id, filterType, count, startIndex, sortBy, sortOrder, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomCovers"></a>
# **getRoomCovers**
> CoversResultArrayWrapper getRoomCovers ()

Returns the built-in cover images for rooms. Each entry has the ID for `POST api/2.0/files/rooms/{id}/cover` and  the image as vector markup. The list is the same for all portals, rooms, accounts, and languages. The IDs do  not change, so you can store them. The images can change between product versions. Any signed-in user can  call it. A guest who has nothing shared on the portal gets 403. The call is read-only. Only the IDs of this  list are valid covers when you create or change a room.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-covers/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**CoversResultArrayWrapper**](CoversResultArrayWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)

launch(Dispatchers.IO) {
    val result : CoversResultArrayWrapper = webService.getRoomCovers()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomCreatingStatus"></a>
# **getRoomCreatingStatus**
> RoomFromTemplateStatusWrapper getRoomCreatingStatus ()

Returns the progress of the job that `POST api/2.0/files/rooms/fromtemplate` started for your account. Any  signed-in user can call it. The call shows only the job of your own account. The call is read-only. This is  the call to poll. Repeat it until `isCompleted` is true. Then pass `roomId` to `GET api/2.0/files/rooms/{id}`  to read the room. The record stays after the job ends, until you start the next job. The body is empty if  your account has no record. It is also empty if the portal cannot read the job queue. So an empty body does  not prove that no job was started.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-creating-status/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**RoomFromTemplateStatusWrapper**](RoomFromTemplateStatusWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)

launch(Dispatchers.IO) {
    val result : RoomFromTemplateStatusWrapper = webService.getRoomCreatingStatus()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomIndexExport"></a>
# **getRoomIndexExport**
> DocumentBuilderTaskWrapper getRoomIndexExport ()

Returns the room index export job of the caller, started with `POST api/2.0/files/rooms/{id}/indexexport`.  Each account has at most one job, whatever room it exports. Any signed-in user can call it. The call is  read-only. This is the call to poll. Repeat it until `isCompleted` is true. The `isCompleted` field is also true  for a failed or cancelled job. So read `status` for the result and `error` for the message. The `percentage`  field changes in large steps and does not show the remaining time. After a successful export, `resultFileId`,  `resultFileName`, and `resultFileUrl` point to the spreadsheet in the My documents section of the caller. If the  account has no job or cancelled it, the response body is null. The job stays after completion until the next  export replaces it.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-index-export/).

### Parameters
This endpoint does not need any parameter.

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
val webService = apiClient.createWebservice(RoomsApi::class.java)

launch(Dispatchers.IO) {
    val result : DocumentBuilderTaskWrapper = webService.getRoomIndexExport()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomInfo"></a>
# **getRoomInfo**
> FolderWrapper getRoomInfo (kotlin.Int id)

Returns one room with its settings and the access level of the caller. Requires read access to the room. Other  callers get 403. A DocSpace admin can read any room without an invitation, except a private room. An anonymous  caller needs a valid external link to the room. Without one, the call returns 401. The call is read-only, except  for the new-item marks. It clears the marks of the caller in this room, so `newForMe` becomes 0. To read the new  items first, use `GET api/2.0/files/rooms/{id}/news`. The call also returns archived rooms. Their root section,  not a flag, shows that they are archived. The call returns 404 for a deleted or unknown room, or a room in a  section the caller cannot see. If a string `id` points to a storage account that is not connected, the call  returns 400. To find room IDs, use `GET api/2.0/files/rooms`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.getRoomInfo(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomInfo-thirdparty"></a>
# **getRoomInfo** (third-party storage)
> ThirdPartyFolderWrapper getRoomInfo (kotlin.String id)

Returns one room with its settings and the access level of the caller. Requires read access to the room. Other  callers get 403. A DocSpace admin can read any room without an invitation, except a private room. An anonymous  caller needs a valid external link to the room. Without one, the call returns 401. The call is read-only, except  for the new-item marks. It clears the marks of the caller in this room, so `newForMe` becomes 0. To read the new  items first, use `GET api/2.0/files/rooms/{id}/news`. The call also returns archived rooms. Their root section,  not a flag, shows that they are archived. The call returns 404 for a deleted or unknown room, or a room in a  section the caller cannot see. If a string `id` points to a storage account that is not connected, the call  returns 400. To find room IDs, use `GET api/2.0/files/rooms`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.getRoomInfo(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomLinks"></a>
# **getRoomLinks**
> FileShareArrayWrapper getRoomLinks (kotlin.Int id, LinkType type)

Returns the links of a room. If `type` is set, the list has only links of this type. Otherwise, it has  invitation and external links together. Each entry has the address, title, access, expiration, and the flag of the primary external link.  Invitation links also show how many uses are left. Public and form-filling rooms get an external link when  they are created. So an empty list there means that the link was revoked. Other rooms start with no links.  Collaboration and virtual data rooms can have only an invitation link. Requires read access to the room.  Other callers get 403. A member without the right to see the links gets an empty list. The call is  read-only. It returns at most the first 100 links and ignores paging parameters. The count in the response is  the number of entries sent. If the room does not exist, the call returns 404. If a string `id` points to a  storage account that is not connected, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-links/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room whose links are listed, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **type** | [**LinkType**](.md)| Narrows the answer to one kind of link: invitation links, which turn whoever opens them into a member, or  external links, which open the room without an account. Leaving it out returns both kinds together. | [optional] [enum: 0, 1] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room whose links are listed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val type : LinkType = 1 // LinkType | Narrows the answer to one kind of link: invitation links, which turn whoever opens them into a member, or  external links, which open the room without an account. Leaving it out returns both kinds together.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getRoomLinks(id, type)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomLinks-thirdparty"></a>
# **getRoomLinks** (third-party storage)
> FileShareArrayWrapper getRoomLinks (kotlin.String id, LinkType type)

Returns the links of a room. If `type` is set, the list has only links of this type. Otherwise, it has  invitation and external links together. Each entry has the address, title, access, expiration, and the flag of the primary external link.  Invitation links also show how many uses are left. Public and form-filling rooms get an external link when  they are created. So an empty list there means that the link was revoked. Other rooms start with no links.  Collaboration and virtual data rooms can have only an invitation link. Requires read access to the room.  Other callers get 403. A member without the right to see the links gets an empty list. The call is  read-only. It returns at most the first 100 links and ignores paging parameters. The count in the response is  the number of entries sent. If the room does not exist, the call returns 404. If a string `id` points to a  storage account that is not connected, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-links/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room whose links are listed, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **type** | [**LinkType**](.md)| Narrows the answer to one kind of link: invitation links, which turn whoever opens them into a member, or  external links, which open the room without an account. Leaving it out returns both kinds together. | [optional] [enum: 0, 1] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room whose links are listed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val type : LinkType = 1 // LinkType | Narrows the answer to one kind of link: invitation links, which turn whoever opens them into a member, or  external links, which open the room without an account. Leaving it out returns both kinds together.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getRoomLinks(id, type)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomSecurityInfo"></a>
# **getRoomSecurityInfo**
> FileShareArrayWrapper getRoomSecurityInfo (kotlin.Int id, ShareFilterType filterType, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterValue)

Returns one page of the members of a room with their access. The list starts with the owner, then room  managers, groups, other members, guests, and pending invitations. Use `filterType` to select what the call  lists. By default, it lists accounts and groups, without links. To read the links, use  `GET api/2.0/files/rooms/{id}/links`. Use `filterValue` to match the display name. A pending invitation  matches by its email. Requires read access to the room. Other callers get 403. A DocSpace admin can read the  list of any room. The call is read-only. Use `startIndex` and `count` to page through the list. The order  stays the same between calls. The response headers carry the total. To list links here, the caller needs the  right to see the links. Without it, the call returns an empty page. A `count` out of range returns 400. If the  room does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room whose access list is read, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **filterType** | [**ShareFilterType**](.md)| What kind of access entries to list. The default covers accounts and groups and leaves the sharing links of  the room out; those are read with `GET api/2.0/files/rooms/{id}/links`. | [optional] [enum: 0, 1, 2, 4, 8, 15, 16, 32] |
| **count** | **kotlin.Int**| How many entries to return in one answer. The total number of matching entries comes back in the response  headers, so it is what tells the caller whether another page is needed. | [optional] |
| **startIndex** | **kotlin.Int**| How many matching entries to skip before the page starts. Together with the page size it walks the list, which  is ordered by role and then by name and is therefore stable between calls. | [optional] |
| **filterValue** | **kotlin.String**| Keeps only the entries whose displayed name contains this text. An invitation that has not been accepted yet  is listed under the email address it was sent to, so that is what has to be searched for. | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room whose access list is read, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val filterType : ShareFilterType = 0 // ShareFilterType | What kind of access entries to list. The default covers accounts and groups and leaves the sharing links of  the room out; those are read with `GET api/2.0/files/rooms/{id}/links`.
val count : kotlin.Int = 25 // kotlin.Int | How many entries to return in one answer. The total number of matching entries comes back in the response  headers, so it is what tells the caller whether another page is needed.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many matching entries to skip before the page starts. Together with the page size it walks the list, which  is ordered by role and then by name and is therefore stable between calls.
val filterValue : kotlin.String = Smith // kotlin.String | Keeps only the entries whose displayed name contains this text. An invitation that has not been accepted yet  is listed under the email address it was sent to, so that is what has to be searched for.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getRoomSecurityInfo(id, filterType, count, startIndex, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomSecurityInfo-thirdparty"></a>
# **getRoomSecurityInfo** (third-party storage)
> FileShareArrayWrapper getRoomSecurityInfo (kotlin.String id, ShareFilterType filterType, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterValue)

Returns one page of the members of a room with their access. The list starts with the owner, then room  managers, groups, other members, guests, and pending invitations. Use `filterType` to select what the call  lists. By default, it lists accounts and groups, without links. To read the links, use  `GET api/2.0/files/rooms/{id}/links`. Use `filterValue` to match the display name. A pending invitation  matches by its email. Requires read access to the room. Other callers get 403. A DocSpace admin can read the  list of any room. The call is read-only. Use `startIndex` and `count` to page through the list. The order  stays the same between calls. The response headers carry the total. To list links here, the caller needs the  right to see the links. Without it, the call returns an empty page. A `count` out of range returns 400. If the  room does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-security-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room whose access list is read, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **filterType** | [**ShareFilterType**](.md)| What kind of access entries to list. The default covers accounts and groups and leaves the sharing links of  the room out; those are read with `GET api/2.0/files/rooms/{id}/links`. | [optional] [enum: 0, 1, 2, 4, 8, 15, 16, 32] |
| **count** | **kotlin.Int**| How many entries to return in one answer. The total number of matching entries comes back in the response  headers, so it is what tells the caller whether another page is needed. | [optional] |
| **startIndex** | **kotlin.Int**| How many matching entries to skip before the page starts. Together with the page size it walks the list, which  is ordered by role and then by name and is therefore stable between calls. | [optional] |
| **filterValue** | **kotlin.String**| Keeps only the entries whose displayed name contains this text. An invitation that has not been accepted yet  is listed under the email address it was sent to, so that is what has to be searched for. | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room whose access list is read, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val filterType : ShareFilterType = 0 // ShareFilterType | What kind of access entries to list. The default covers accounts and groups and leaves the sharing links of  the room out; those are read with `GET api/2.0/files/rooms/{id}/links`.
val count : kotlin.Int = 25 // kotlin.Int | How many entries to return in one answer. The total number of matching entries comes back in the response  headers, so it is what tells the caller whether another page is needed.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many matching entries to skip before the page starts. Together with the page size it walks the list, which  is ordered by role and then by name and is therefore stable between calls.
val filterValue : kotlin.String = Smith // kotlin.String | Keeps only the entries whose displayed name contains this text. An invitation that has not been accepted yet  is listed under the email address it was sent to, so that is what has to be searched for.

launch(Dispatchers.IO) {
    val result : FileShareArrayWrapper = webService.getRoomSecurityInfo(id, filterType, count, startIndex, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomTagsInfo"></a>
# **getRoomTagsInfo**
> StringArrayWrapper getRoomTagsInfo (kotlin.Int count, kotlin.Int startIndex, kotlin.String filterValue)

Returns the names of the custom room tags that the caller can see, as an array of strings. Any signed-in user  can call it. A DocSpace admin gets the whole catalog, including tags that no room has. Any other caller gets  only the tags of the active rooms that it can see, without repeats. So an empty list  means that the caller sees no tagged room. The call is read-only. The list has no total, so a page shorter than  `count` is the last one. Use these names in the `tags` filter of `GET api/2.0/files/rooms` and in the room tag  calls. To create a tag, use `POST api/2.0/files/tags`. To check whether a tag is in use, use  `GET api/2.0/files/tags/{tagName}/haslinks`. The call returns 400 if `count` or `startIndex` is out of range.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-tags-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **count** | **kotlin.Int**| How many tag names one page may carry. The answer reports no total, so a page shorter than this is the sign  that the list is exhausted. | [optional] |
| **startIndex** | **kotlin.Int**| How many tag names to skip before the page begins. Raise it by the number of names already received to read  the next page. | [optional] |
| **filterValue** | **kotlin.String**| Keeps only the tag names that contain this text, ignoring case. It is a substring match, so a fragment from  the middle of a name is enough. | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val count : kotlin.Int = 25 // kotlin.Int | How many tag names one page may carry. The answer reports no total, so a page shorter than this is the sign  that the list is exhausted.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many tag names to skip before the page begins. Raise it by the number of names already received to read  the next page.
val filterValue : kotlin.String = conf // kotlin.String | Keeps only the tag names that contain this text, ignoring case. It is a substring match, so a fragment from  the middle of a name is enough.

launch(Dispatchers.IO) {
    val result : StringArrayWrapper = webService.getRoomTagsInfo(count, startIndex, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomTemplateCreatingStatus"></a>
# **getRoomTemplateCreatingStatus**
> RoomTemplateStatusWrapper getRoomTemplateCreatingStatus ()

Returns the state of the room template job that the caller started with `POST api/2.0/files/roomtemplate`. Any  signed-in user can call it. The call is read-only and reports only the jobs of the caller. If the caller has  started none, the call returns no status object. This is the call to poll. Repeat it until `isCompleted` is  true, then read `templateId`. Use `isCompleted`, not `progress`, as the end signal. After the job ends, the call  returns the same state until the caller starts another job.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-template-creating-status/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**RoomTemplateStatusWrapper**](RoomTemplateStatusWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)

launch(Dispatchers.IO) {
    val result : RoomTemplateStatusWrapper = webService.getRoomTemplateCreatingStatus()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomsFolder"></a>
# **getRoomsFolder**
> FolderContentWrapper getRoomsFolder (kotlin.collections.List<RoomType> type, java.util.UUID subjectId, java.util.UUID subjectOwnerId, SearchArea searchArea, kotlin.Boolean withoutTags, kotlin.String tags, kotlin.Boolean excludeSubject, ProviderFilter provider, QuotaFilter quotaFilter, StorageFilter storageFilter, RoomPrivacyFilter privacyFilter, kotlin.Boolean withAiFolder, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue, kotlin.Int groupId, kotlin.Int metadataTemplateId, kotlin.String metadataFilters, kotlin.Boolean includeHiddenMetadata)

Returns one page of the rooms of a portal section. The `searchArea` parameter picks the section, by default the  active rooms. The other parameters filter the rooms by type, title, tags, member, owner, storage, quota,  privacy, and metadata. A room must match all filters. Any signed-in user can call it. If the caller cannot read  the section, the call returns 403. A caller sees only the rooms they created or were invited to. A DocSpace  admin sees all rooms but the private rooms they are not in. While the encrypted rooms app is off, the list has  no private room. So an empty list means that the caller sees no matching room. The call is read-only, except  that it stores a `sortBy` value as the default sort order of the account. The `CustomOrder` value is not saved.  Without `sortBy`, the call uses the stored order. The rooms come in `folders`, and `files` stays empty. The  `current` field describes the section, and `total` counts all matching rooms before paging. To read one room,  use `GET api/2.0/files/rooms/{id}`. The call returns 400 if `tags` is not a JSON array, `sortBy` is unknown, or  the metadata filter is invalid.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **type** | [**kotlin.collections.List&lt;RoomType&gt;**](RoomType.md)| Keeps only the rooms of the listed kinds. Repeat the parameter to pass more than one value; they are combined  with OR, and omitting it returns the rooms of every kind. | [optional] |
| **subjectId** | **java.util.UUID**| Keeps only the rooms this account or group has access to, which is how the rooms of one member are listed. The  identifier comes from the portal people and group listings, and the exclude flag turns the filter into its  opposite. | [optional] |
| **subjectOwnerId** | **java.util.UUID**| Keeps only the rooms created by this account, regardless of who else was invited to them. The identifier comes  from the portal people listing, and the exclude flag turns the filter into its opposite. | [optional] |
| **searchArea** | [**SearchArea**](.md)| The section to list. Every section is a separate root and a room belongs to exactly one of them at a time, so  archiving a room moves it out of the active section. The default is the active section, which leaves the  form-filling rooms to their own value. | [optional] [enum: Active, Archive, Any, RecentByLinks, Templates, Knowledge, ResultStorage, AiAgents, Forms, FormTemplates, AiHub, PrivateRooms] |
| **withoutTags** | **kotlin.Boolean**| When true, keeps only the rooms that carry no tag at all, which is the complement of the tag filter. When  false or omitted, tags play no part in the selection. | [optional] |
| **tags** | **kotlin.String**| A JSON array of tag names serialized into a single query value, for example [Important,Legal]. A room  matches when it carries any one of them. Take the names from `GET api/2.0/files/tags`; a name that is not in  the catalog simply matches nothing. | [optional] |
| **excludeSubject** | **kotlin.Boolean**| Inverts the two subject filters: when true, the rooms of the named account are the ones left out of the answer  instead of the only ones kept. It does nothing on its own. | [optional] |
| **provider** | [**ProviderFilter**](.md)| Keeps only the rooms whose content lives in the named third-party service, for portals where rooms may be  connected to external storage. The default keeps rooms of every origin. | [optional] [enum: 0, 1, 2, 3, 4, 5, 6, 7, 8, 9] |
| **quotaFilter** | [**QuotaFilter**](.md)| Splits the rooms by whether a storage quota was set on the room itself or it follows the portal default, which  is how rooms with a custom limit are found. | [optional] [enum: 0, 1, 2] |
| **storageFilter** | [**StorageFilter**](.md)| Splits the rooms by where their content is stored, in the portal itself or in a connected third-party account.  It is the coarse form of the provider filter. | [optional] [enum: 0, 1, 2] |
| **privacyFilter** | [**RoomPrivacyFilter**](.md)| Splits the rooms by whether they are private, that is encrypted rooms whose content the portal cannot read.  Omitting it returns both kinds, except in the active rooms, which leave private rooms out. | [optional] [enum: 0, 1, 2] |
| **withAiFolder** | **kotlin.Boolean**| Keeps only the rooms that provide skills to the AI chat: Instructions rooms, whose Markdown files are read  with `GET api/2.0/files/rooms/{id}/ai`. Omitting it returns rooms of every type. | [optional] |
| **count** | **kotlin.Int**| How many rooms one page may carry. Ask for the next page by raising the start index by the number of rooms  already received. | [optional] |
| **startIndex** | **kotlin.Int**| How many matching rooms to skip before the page begins. Page through the answer until the skip plus the rooms  received reaches the total it reports. | [optional] |
| **sortBy** | **kotlin.String**| The field to order the rooms by, named as in the file listings: `AZ` for the title, `DateAndTime` for the last  change, `DateAndTimeCreation`, `Author`, `Size`, `Type`, `RoomType`, `Tags`, `UsedSpace`, `LastOpened`. The  name is matched ignoring case, an unknown one is rejected rather than ignored, and the accepted one, other  than `CustomOrder`, also becomes this account's stored order. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction of the order chosen by the sort field. It has no effect when no sort field is given and the  stored order of the account is used. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| Keeps only the rooms whose title contains this text, ignoring case. It is a substring match over the title  alone: room content and tags are not searched. | [optional] |
| **groupId** | **kotlin.Int**| Keeps only the rooms that belong to this room group. The identifier comes from `GET api/2.0/files/group`; the  groups of portal members are a different concept and their identifiers do not match here. | [optional] |
| **metadataTemplateId** | **kotlin.Int**| The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to. | [optional] |
| **metadataFilters** | **kotlin.String**| The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq (the whole value) or contains (a part of it); a number or a date field takes range with inclusive bounds,  or gt, gte, lt, lte with the single bound in value; a choice field takes in. A date-only bound covers the whole day,  so to:2026-06-30 includes the values stored on 30 June and gt:2026-06-30 starts after it.  A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.  The same filter is taken as a typed request body by POST api/2.0/files/rooms/search. | [optional] |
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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val type : kotlin.collections.List<RoomType> = 1 // kotlin.collections.List<RoomType> | Keeps only the rooms of the listed kinds. Repeat the parameter to pass more than one value; they are combined  with OR, and omitting it returns the rooms of every kind.
val subjectId : java.util.UUID = 9a1b2c3d-4e5f-6071-8293-a4b5c6d7e8f9 // java.util.UUID | Keeps only the rooms this account or group has access to, which is how the rooms of one member are listed. The  identifier comes from the portal people and group listings, and the exclude flag turns the filter into its  opposite.
val subjectOwnerId : java.util.UUID = 9a1b2c3d-4e5f-6071-8293-a4b5c6d7e8f9 // java.util.UUID | Keeps only the rooms created by this account, regardless of who else was invited to them. The identifier comes  from the portal people listing, and the exclude flag turns the filter into its opposite.
val searchArea : SearchArea = 1 // SearchArea | The section to list. Every section is a separate root and a room belongs to exactly one of them at a time, so  archiving a room moves it out of the active section. The default is the active section, which leaves the  form-filling rooms to their own value.
val withoutTags : kotlin.Boolean = false // kotlin.Boolean | When true, keeps only the rooms that carry no tag at all, which is the complement of the tag filter. When  false or omitted, tags play no part in the selection.
val tags : kotlin.String = ["Important"] // kotlin.String | A JSON array of tag names serialized into a single query value, for example [Important,Legal]. A room  matches when it carries any one of them. Take the names from `GET api/2.0/files/tags`; a name that is not in  the catalog simply matches nothing.
val excludeSubject : kotlin.Boolean = false // kotlin.Boolean | Inverts the two subject filters: when true, the rooms of the named account are the ones left out of the answer  instead of the only ones kept. It does nothing on its own.
val provider : ProviderFilter = 1 // ProviderFilter | Keeps only the rooms whose content lives in the named third-party service, for portals where rooms may be  connected to external storage. The default keeps rooms of every origin.
val quotaFilter : QuotaFilter = 1 // QuotaFilter | Splits the rooms by whether a storage quota was set on the room itself or it follows the portal default, which  is how rooms with a custom limit are found.
val storageFilter : StorageFilter = 1 // StorageFilter | Splits the rooms by where their content is stored, in the portal itself or in a connected third-party account.  It is the coarse form of the provider filter.
val privacyFilter : RoomPrivacyFilter = 1 // RoomPrivacyFilter | Splits the rooms by whether they are private, that is encrypted rooms whose content the portal cannot read.  Omitting it returns both kinds, except in the active rooms, which leave private rooms out.
val withAiFolder : kotlin.Boolean = true // kotlin.Boolean | Keeps only the rooms that provide skills to the AI chat: Instructions rooms, whose Markdown files are read  with `GET api/2.0/files/rooms/{id}/ai`. Omitting it returns rooms of every type.
val count : kotlin.Int = 25 // kotlin.Int | How many rooms one page may carry. Ask for the next page by raising the start index by the number of rooms  already received.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many matching rooms to skip before the page begins. Page through the answer until the skip plus the rooms  received reaches the total it reports.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The field to order the rooms by, named as in the file listings: `AZ` for the title, `DateAndTime` for the last  change, `DateAndTimeCreation`, `Author`, `Size`, `Type`, `RoomType`, `Tags`, `UsedSpace`, `LastOpened`. The  name is matched ignoring case, an unknown one is rejected rather than ignored, and the accepted one, other  than `CustomOrder`, also becomes this account's stored order.
val sortOrder : SortOrder = 1 // SortOrder | The direction of the order chosen by the sort field. It has no effect when no sort field is given and the  stored order of the account is used.
val filterValue : kotlin.String = Sales // kotlin.String | Keeps only the rooms whose title contains this text, ignoring case. It is a substring match over the title  alone: room content and tags are not searched.
val groupId : kotlin.Int = 1 // kotlin.Int | Keeps only the rooms that belong to this room group. The identifier comes from `GET api/2.0/files/group`; the  groups of portal members are a different concept and their identifiers do not match here.
val metadataTemplateId : kotlin.Int = 1 // kotlin.Int | The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.
val metadataFilters : kotlin.String = [{"fieldId":1,"op":"eq","value":"ACME"}] // kotlin.String | The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq (the whole value) or contains (a part of it); a number or a date field takes range with inclusive bounds,  or gt, gte, lt, lte with the single bound in value; a choice field takes in. A date-only bound covers the whole day,  so to:2026-06-30 includes the values stored on 30 June and gt:2026-06-30 starts after it.  A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.  The same filter is taken as a typed request body by POST api/2.0/files/rooms/search.
val includeHiddenMetadata : kotlin.Boolean = false // kotlin.Boolean | Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way.

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.getRoomsFolder(type, subjectId, subjectOwnerId, searchArea, withoutTags, tags, excludeSubject, provider, quotaFilter, storageFilter, privacyFilter, withAiFolder, count, startIndex, sortBy, sortOrder, filterValue, groupId, metadataTemplateId, metadataFilters, includeHiddenMetadata)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomsNewItems"></a>
# **getRoomsNewItems**
> NewItemsRoomNewItemsArrayWrapper getRoomsNewItems ()

Returns the items marked as new for the caller in all active rooms. The list is grouped by the day of the  change, then by room. Any signed-in user can call it. An item is new when another user creates or changes it in  a room that the caller has opened. So the list never has the caller's own changes. The list has only files,  including files in subfolders at any depth. A new subfolder is not an item. Days come newest first. Inside a  day, rooms and files follow the same order by change time. The call is read-only and does not clear the marks.  Opening the room with `GET api/2.0/files/rooms/{id}` clears them. An empty array means that the caller has  nothing new. To get the new items of one room, use `GET api/2.0/files/rooms/{id}/news`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-new-items/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**NewItemsRoomNewItemsArrayWrapper**](NewItemsRoomNewItemsArrayWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)

launch(Dispatchers.IO) {
    val result : NewItemsRoomNewItemsArrayWrapper = webService.getRoomsNewItems()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomsPrimaryExternalLink"></a>
# **getRoomsPrimaryExternalLink**
> FileShareWrapper getRoomsPrimaryExternalLink (kotlin.Int id)

Returns the primary external link of a room, the address for people outside the portal. Public and form-filling  rooms get this link when they are created. If the room has no primary link yet, the call creates one. Requires  read access to the room. Other callers get 403. To create the link, the caller also needs the right to manage  the links of the room. Without it, the call returns 403. The call is read-only, except when it creates the link.  A repeated call returns the same link. An archived public room still returns its link to room managers. Other  members get 403. The entry is the same as in `GET api/2.0/files/rooms/{id}/links`, with the primary flag set. It  includes the request token that must go with the address. The call also returns 403 if the room type takes no  external links. An admin rule that allows external links only in public rooms also returns 403. If the link was  revoked, the call returns 404 and creates no new link. If the room does not exist, the call also returns 404. If  a string `id` points to a storage account that is not connected, the call returns 400. For a private room, the  call returns 403 and creates no link.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-primary-external-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.getRoomsPrimaryExternalLink(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomsPrimaryExternalLink-thirdparty"></a>
# **getRoomsPrimaryExternalLink** (third-party storage)
> FileShareWrapper getRoomsPrimaryExternalLink (kotlin.String id)

Returns the primary external link of a room, the address for people outside the portal. Public and form-filling  rooms get this link when they are created. If the room has no primary link yet, the call creates one. Requires  read access to the room. Other callers get 403. To create the link, the caller also needs the right to manage  the links of the room. Without it, the call returns 403. The call is read-only, except when it creates the link.  A repeated call returns the same link. An archived public room still returns its link to room managers. Other  members get 403. The entry is the same as in `GET api/2.0/files/rooms/{id}/links`, with the primary flag set. It  includes the request token that must go with the address. The call also returns 403 if the room type takes no  external links. An admin rule that allows external links only in public rooms also returns 403. If the link was  revoked, the call returns 404 and creates no new link. If the room does not exist, the call also returns 404. If  a string `id` points to a storage account that is not connected, the call returns 400. For a private room, the  call returns 403 and creates no link.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-primary-external-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.getRoomsPrimaryExternalLink(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="hasTagLinks"></a>
# **hasTagLinks**
> BooleanWrapper hasTagLinks (kotlin.String tagName2, kotlin.String tagName)

Returns whether any room still has the named tag. Run it before you delete the tag from the catalog. Requires a  DocSpace admin. Other callers get 403. The call is read-only. It returns `true` if at least one active or  archived room has the tag. Then `DELETE api/2.0/files/tags` would remove the tag from those rooms. After you  remove the tag from its last room, the call returns `false`. If the last room with the tag is deleted, the  portal deletes the tag too. Then the call returns 404. Send the name in the path and also as the `tagName` query  parameter. The call reads only the query value. On MySQL, the name match ignores case. If no tag has this name,  or the query has no `tagName`, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/has-tag-links/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tagName2** | **kotlin.String**| The tag being checked. Send the same value as the `tagName` query parameter, which is the one the handler reads. | |
| **tagName** | **kotlin.String**| The tag to check, spelled exactly as it is stored in the catalog. This query value is the one the handler  reads, so the path segment of the same name has to repeat it. | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val tagName2 : kotlin.String = tagName_example // kotlin.String | The tag being checked. Send the same value as the `tagName` query parameter, which is the one the handler reads.
val tagName : kotlin.String = Important // kotlin.String | The tag to check, spelled exactly as it is stored in the catalog. This query value is the one the handler  reads, so the path segment of the same name has to repeat it.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.hasTagLinks(tagName2, tagName)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="pinRoom"></a>
# **pinRoom**
> FolderWrapper pinRoom (kotlin.Int id)

Pins a room to the top of the room list of the caller, and returns the room. Other members do not see the pin.  Pinned rooms stay above other rooms with any sort or filter. Their order among themselves stays the same.  Archiving removes the pin, so pin an unarchived room again. Requires read access to the room. Other callers  get 403. A guest and a DocSpace admin without an invitation can also pin it. The call changes data, and you can  repeat it. By default, an account can pin up to 10 rooms. AI agents and AI rooms have their own limits. Over  the limit, the call returns 403. To free a place, use `PUT api/2.0/files/rooms/{id}/unpin`. An archived room  or a folder that is not a room also returns 403. If the room does not exist, the call returns 404. If a  string `id` points to a storage account that is not connected, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/pin-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.pinRoom(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="pinRoom-thirdparty"></a>
# **pinRoom** (third-party storage)
> ThirdPartyFolderWrapper pinRoom (kotlin.String id)

Pins a room to the top of the room list of the caller, and returns the room. Other members do not see the pin.  Pinned rooms stay above other rooms with any sort or filter. Their order among themselves stays the same.  Archiving removes the pin, so pin an unarchived room again. Requires read access to the room. Other callers  get 403. A guest and a DocSpace admin without an invitation can also pin it. The call changes data, and you can  repeat it. By default, an account can pin up to 10 rooms. AI agents and AI rooms have their own limits. Over  the limit, the call returns 403. To free a place, use `PUT api/2.0/files/rooms/{id}/unpin`. An archived room  or a folder that is not a room also returns 403. If the room does not exist, the call returns 404. If a  string `id` points to a storage account that is not connected, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/pin-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.pinRoom(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="reorderRoom"></a>
# **reorderRoom**
> FolderWrapper reorderRoom (kotlin.Int id)

Renumbers the items directly in a room from 1, without gaps or repeats, and returns the room. The items keep  their order. The call moves, renames, copies, or deletes nothing. Files and folders share one sequence. The  call does not change the numbers inside subfolders. The call is meant for rooms with `indexing` turned on,  where lists follow this order. A room without indexing also accepts it. Requires the room manager role in the  room. Other callers get 403. An archived room also returns 403. The call changes data, and you can repeat it.  A second call changes nothing. If the room does not exist or was deleted, the call returns 404. If a string  `id` points to a storage account that is not connected, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/reorder-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.reorderRoom(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="reorderRoom-thirdparty"></a>
# **reorderRoom** (third-party storage)
> ThirdPartyFolderWrapper reorderRoom (kotlin.String id)

Renumbers the items directly in a room from 1, without gaps or repeats, and returns the room. The items keep  their order. The call moves, renames, copies, or deletes nothing. Files and folders share one sequence. The  call does not change the numbers inside subfolders. The call is meant for rooms with `indexing` turned on,  where lists follow this order. A room without indexing also accepts it. Requires the room manager role in the  room. Other callers get 403. An archived room also returns 403. The call changes data, and you can repeat it.  A second call changes nothing. If the room does not exist or was deleted, the call returns 404. If a string  `id` points to a storage account that is not connected, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/reorder-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.reorderRoom(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="resendEmailInvitations"></a>
# **resendEmailInvitations**
> void resendEmailInvitations (kotlin.Int id, UserInvitation userInvitation)

Sends the room invitation email again to invited members. If `resendAll` is true, the call sends it to every  pending invitation of the room and ignores `usersIds`. Otherwise, it sends it only to the accounts in  `usersIds`. The call skips accounts that are not room members or that the caller cannot see. If `resendAll` is  false and `usersIds` is empty, the call does nothing. So a 200 does not prove that an email was sent. Requires  the room manager role in the room. Other callers get 403. An archived room also returns 403. The call changes no  data. Do not repeat it. By default, a member who got this invitation in the last 10 minutes gets no new email.  After that, each call sends the email again. The link in the earlier email stays valid. The response has no  body. A body that cannot be read returns 400. If the room does not exist or is a room template, the call returns  404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/resend-email-invitations/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room whose invitations are resent, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **userInvitation** | [**UserInvitation**](UserInvitation.md)| Which pending invitations to send again. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room whose invitations are resent, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val userInvitation : UserInvitation =  // UserInvitation | Which pending invitations to send again.

launch(Dispatchers.IO) {
    webService.resendEmailInvitations(id, userInvitation)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="resendEmailInvitations-thirdparty"></a>
# **resendEmailInvitations** (third-party storage)
> void resendEmailInvitations (kotlin.String id, UserInvitation userInvitation)

Sends the room invitation email again to invited members. If `resendAll` is true, the call sends it to every  pending invitation of the room and ignores `usersIds`. Otherwise, it sends it only to the accounts in  `usersIds`. The call skips accounts that are not room members or that the caller cannot see. If `resendAll` is  false and `usersIds` is empty, the call does nothing. So a 200 does not prove that an email was sent. Requires  the room manager role in the room. Other callers get 403. An archived room also returns 403. The call changes no  data. Do not repeat it. By default, a member who got this invitation in the last 10 minutes gets no new email.  After that, each call sends the email again. The link in the earlier email stays valid. The response has no  body. A body that cannot be read returns 400. If the room does not exist or is a room template, the call returns  404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/resend-email-invitations/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room whose invitations are resent, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **userInvitation** | [**UserInvitation**](UserInvitation.md)| Which pending invitations to send again. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room whose invitations are resent, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val userInvitation : UserInvitation =  // UserInvitation | Which pending invitations to send again.

launch(Dispatchers.IO) {
    webService.resendEmailInvitations(id, userInvitation)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="searchRooms"></a>
# **searchRooms**
> FolderContentWrapper searchRooms (RoomsMetadataSearchRequestDto roomsMetadataSearchRequestDto)

Returns one page of the rooms of a portal section that match a metadata filter. The `searchArea` field picks  the section, by default the active rooms, and `type` limits the room types. The `searchArea` field can also  pick the private rooms section. The active rooms do not include private rooms. With only `metadataTemplateId`,  the call keeps the rooms that have this template. A room must match every condition of `metadataFilters`. The  call searches the `filterValue` text in room titles and metadata values. All given filters combine, and a body  without them lists the whole section. Take the template and field IDs from  `GET api/2.0/files/metadata/templates`. Any signed-in user can call it. If the caller cannot read the section,  the call returns 403. A caller sees only the rooms they created or were invited to. A DocSpace admin sees all  rooms. So an empty list means that the caller sees no matching room. The call is read-only, except that it  stores a `sortBy` value as the default sort order of the account. The `CustomOrder` value is not saved. Without  `sortBy`, the call uses the stored order. You can repeat it with the same body. The rooms come in `folders`, and  `files` stays empty. The `total` field counts all matching rooms before paging. To filter by tags, member,  owner, storage, quota, or privacy, use `GET api/2.0/files/rooms`. The call returns 400 for an unknown template  or field, a field outside the template, or more than 20 conditions. It also returns 400 for an unknown `sortBy`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/search-rooms/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **roomsMetadataSearchRequestDto** | [**RoomsMetadataSearchRequestDto**](RoomsMetadataSearchRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val roomsMetadataSearchRequestDto : RoomsMetadataSearchRequestDto =  // RoomsMetadataSearchRequestDto | 

launch(Dispatchers.IO) {
    val result : FolderContentWrapper = webService.searchRooms(roomsMetadataSearchRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setPublicSettings"></a>
# **setPublicSettings**
> void setPublicSettings (SetPublicDto setPublicDto)

Changes whether a room template is shared with everyone. If `public` is true, the Everyone group gets read  access. Then any user who can create rooms can use the template with `POST api/2.0/files/rooms/fromtemplate`.  If `public` is false, the Everyone group loses access. In both cases, the call removes access for all other  users and groups of the template. This includes the users from `share` at creation. So you cannot add one  recipient with this call. Only the owner of the template can call it. Other callers get 403, even the portal  owner. The call changes data and returns nothing. You can repeat it with the same body. The call returns 404 if  `id` is an ordinary room or unknown. It returns 400 if the body has no `id` or `id` is less than 1. To read the  setting, use `GET api/2.0/files/roomtemplate/{id}/public`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-public-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **setPublicDto** | [**SetPublicDto**](SetPublicDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val setPublicDto : SetPublicDto =  // SetPublicDto | 

launch(Dispatchers.IO) {
    webService.setPublicSettings(setPublicDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setRoomLink"></a>
# **setRoomLink**
> FileShareWrapper setRoomLink (kotlin.Int id, RoomLinkRequest roomLinkRequest)

Sets one link of a room and returns it. The call creates, changes, or deletes the link. The `linkType` field  selects the type. An invitation link makes each person who opens it a member with `access`. An external link  opens the room without an account. Without `linkId`, the call creates a link. With the ID of a link, it changes  that link. An unknown ID creates a link with this ID. A change replaces all settings, so send every field to  keep. A change keeps the link type. An `access` of `None` deletes the link. Deleting the primary external link  of a public or form-filling room creates and returns a new one. After any other deletion, the body is empty.  Requires the right to manage the links of the room. Other callers get 403. The call changes data. You can repeat  a call with `linkId`, but each call without it creates another link. The `password`, `denyDownload`, and  `internal` fields apply only to external links, and `maxUseCount` only to invitation links. Without `linkId`, an  `internal` of false gives the portal default. In a public room, external links are never internal. There, a  change with `internal` true saves nothing. A past `expirationDate` of an external link leaves its date as it is.  It ignores the date for the primary link of a public or form-filling room. For an invitation link, a past date  returns 400. Only custom, public, and form-filling rooms take external links, and a form-filling room only its  primary one. A room has at most one invitation link, and a second one returns 403. While an admin restricts  external links, the call makes each external link it sets internal. Then, setting an external link in a public  room or deleting its primary link returns 403. Deleting the primary link of a form-filling room also returns 403  if that link is not internal. The call also returns 403 for an invitation link of a private room, a room  template, or too many links. It also returns 403 for a link type or access level the room does not take. The  call returns 400 for a too long title or password, a weak password, or an invalid `maxUseCount` or  `expirationDate`. It also returns 400 if the `linkId` of an invitation link is the ID of an account. If the room  does not exist, the call returns 404. On an item of a private room, a new link needs `linkPublicKey`,  `linkPrivateKeyEnc`, and `linkProofHash`. A change of a link may leave them out. It may send only  `linkSecretWraps`, to add a manager's wrap of the link's secret. A new password sends a new `linkPrivateKeyEnc`  and `linkProofHash` with the same `linkPublicKey`. Such a link reads only and takes `passwordRequired` instead  of `password`. A new link without `passwordRequired` asks for a password. A changed link keeps its value, and  only new key fields may change it. Only a file link with `expirationDate` may set `passwordRequired` to false.  On other items, the call ignores `passwordRequired`, `linkSecretWraps`, and the key fields. A visitor opens such  a link only with its proof, through `POST api/2.0/files/share/{key}/password`. In a private room, only the room  owner and room managers set and revoke links. Other callers get 403. A new such link without key fields also  returns 403. One with other access or with `denyDownload` also returns 403. It also returns 403 if  `passwordRequired` is false on any other link. Such links are closed while the portal setting for them or the  encrypted rooms app is off. An archived room and a Virtual Data Room that restricts downloading also close them.  Then setting a link returns 403. Revoking returns 403 too in an archived room and while the app is off. It  returns 400 if `linkPublicKey` or `linkProofHash` is not base64 of 32 bytes. An empty or too long  `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A wrap in `linkSecretWraps` for  anybody but the room owner and room managers also returns 400. A new `linkId` that belongs to a user, a group,  or another link also returns 400. A changed link with another `linkPublicKey` also returns 400. A changed  `passwordRequired` without new key fields also returns 400. A change that meets a revocation of the link under  way returns 404. A change sent after the revocation sets a new link under that id.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-room-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room the link belongs to, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **roomLinkRequest** | [**RoomLinkRequest**](RoomLinkRequest.md)| The link to create, change or revoke. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room the link belongs to, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val roomLinkRequest : RoomLinkRequest =  // RoomLinkRequest | The link to create, change or revoke.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.setRoomLink(id, roomLinkRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setRoomLink-thirdparty"></a>
# **setRoomLink** (third-party storage)
> FileShareWrapper setRoomLink (kotlin.String id, RoomLinkRequest roomLinkRequest)

Sets one link of a room and returns it. The call creates, changes, or deletes the link. The `linkType` field  selects the type. An invitation link makes each person who opens it a member with `access`. An external link  opens the room without an account. Without `linkId`, the call creates a link. With the ID of a link, it changes  that link. An unknown ID creates a link with this ID. A change replaces all settings, so send every field to  keep. A change keeps the link type. An `access` of `None` deletes the link. Deleting the primary external link  of a public or form-filling room creates and returns a new one. After any other deletion, the body is empty.  Requires the right to manage the links of the room. Other callers get 403. The call changes data. You can repeat  a call with `linkId`, but each call without it creates another link. The `password`, `denyDownload`, and  `internal` fields apply only to external links, and `maxUseCount` only to invitation links. Without `linkId`, an  `internal` of false gives the portal default. In a public room, external links are never internal. There, a  change with `internal` true saves nothing. A past `expirationDate` of an external link leaves its date as it is.  It ignores the date for the primary link of a public or form-filling room. For an invitation link, a past date  returns 400. Only custom, public, and form-filling rooms take external links, and a form-filling room only its  primary one. A room has at most one invitation link, and a second one returns 403. While an admin restricts  external links, the call makes each external link it sets internal. Then, setting an external link in a public  room or deleting its primary link returns 403. Deleting the primary link of a form-filling room also returns 403  if that link is not internal. The call also returns 403 for an invitation link of a private room, a room  template, or too many links. It also returns 403 for a link type or access level the room does not take. The  call returns 400 for a too long title or password, a weak password, or an invalid `maxUseCount` or  `expirationDate`. It also returns 400 if the `linkId` of an invitation link is the ID of an account. If the room  does not exist, the call returns 404. On an item of a private room, a new link needs `linkPublicKey`,  `linkPrivateKeyEnc`, and `linkProofHash`. A change of a link may leave them out. It may send only  `linkSecretWraps`, to add a manager's wrap of the link's secret. A new password sends a new `linkPrivateKeyEnc`  and `linkProofHash` with the same `linkPublicKey`. Such a link reads only and takes `passwordRequired` instead  of `password`. A new link without `passwordRequired` asks for a password. A changed link keeps its value, and  only new key fields may change it. Only a file link with `expirationDate` may set `passwordRequired` to false.  On other items, the call ignores `passwordRequired`, `linkSecretWraps`, and the key fields. A visitor opens such  a link only with its proof, through `POST api/2.0/files/share/{key}/password`. In a private room, only the room  owner and room managers set and revoke links. Other callers get 403. A new such link without key fields also  returns 403. One with other access or with `denyDownload` also returns 403. It also returns 403 if  `passwordRequired` is false on any other link. Such links are closed while the portal setting for them or the  encrypted rooms app is off. An archived room and a Virtual Data Room that restricts downloading also close them.  Then setting a link returns 403. Revoking returns 403 too in an archived room and while the app is off. It  returns 400 if `linkPublicKey` or `linkProofHash` is not base64 of 32 bytes. An empty or too long  `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A wrap in `linkSecretWraps` for  anybody but the room owner and room managers also returns 400. A new `linkId` that belongs to a user, a group,  or another link also returns 400. A changed link with another `linkPublicKey` also returns 400. A changed  `passwordRequired` without new key fields also returns 400. A change that meets a revocation of the link under  way returns 404. A change sent after the revocation sets a new link under that id.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-room-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room the link belongs to, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **roomLinkRequest** | [**RoomLinkRequest**](RoomLinkRequest.md)| The link to create, change or revoke. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room the link belongs to, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val roomLinkRequest : RoomLinkRequest =  // RoomLinkRequest | The link to create, change or revoke.

launch(Dispatchers.IO) {
    val result : FileShareWrapper = webService.setRoomLink(id, roomLinkRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setRoomSecurity"></a>
# **setRoomSecurity**
> RoomSecurityWrapper setRoomSecurity (kotlin.Int id, RoomInvitationRequest roomInvitationRequest)

Changes the members of a room in one call, and returns the access of the listed subjects. The call can add,  change, and remove members. Each entry names an account, a group, or the email of a person without an account.  An `access` of `None` removes the subject from the room. A member removed from an AI project also loses the chat  threads they created there, with their files. Requires the room manager role in the room. Other  callers get 403. The call changes data, and you can repeat it with the same body. It skips a subject that  already has the listed access, so a repeat sends no email. If `notify` is true, the portal emails the invitation  with `message`. A person who got the same invitation or access email for this room recently gets no new one. A  new `message` does not change this. The call ignores an entry without an access level. If a subject is listed  twice, the last level wins. An empty list changes nothing. The call skips subjects that the caller cannot see,  except current members that the room owner changes. So compare the answer with the request. Without `force`, the  call does not remove a member who has a form role. It reports this in `error` instead. The answer can also carry  a `warning`. The call returns 400 for an invalid or too long `email`, too many email invitations, or an invalid  `culture`. It returns 403 if an entry has an email and the portal forbids guest invitations. It also returns 403  if a subject cannot get the access, such as a user or guest as room manager. In a private room, a new member  without encryption keys also returns 403. A group also returns 403 there, but removing a group works. Such a  refusal changes nothing. If the room does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-room-security/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room whose membership changes, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **roomInvitationRequest** | [**RoomInvitationRequest**](RoomInvitationRequest.md)| The membership changes to apply, together with how the people concerned are notified. | |

### Return type

[**RoomSecurityWrapper**](RoomSecurityWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room whose membership changes, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val roomInvitationRequest : RoomInvitationRequest =  // RoomInvitationRequest | The membership changes to apply, together with how the people concerned are notified.

launch(Dispatchers.IO) {
    val result : RoomSecurityWrapper = webService.setRoomSecurity(id, roomInvitationRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setRoomSecurity-thirdparty"></a>
# **setRoomSecurity** (third-party storage)
> RoomSecurityWrapper setRoomSecurity (kotlin.String id, RoomInvitationRequest roomInvitationRequest)

Changes the members of a room in one call, and returns the access of the listed subjects. The call can add,  change, and remove members. Each entry names an account, a group, or the email of a person without an account.  An `access` of `None` removes the subject from the room. A member removed from an AI project also loses the chat  threads they created there, with their files. Requires the room manager role in the room. Other  callers get 403. The call changes data, and you can repeat it with the same body. It skips a subject that  already has the listed access, so a repeat sends no email. If `notify` is true, the portal emails the invitation  with `message`. A person who got the same invitation or access email for this room recently gets no new one. A  new `message` does not change this. The call ignores an entry without an access level. If a subject is listed  twice, the last level wins. An empty list changes nothing. The call skips subjects that the caller cannot see,  except current members that the room owner changes. So compare the answer with the request. Without `force`, the  call does not remove a member who has a form role. It reports this in `error` instead. The answer can also carry  a `warning`. The call returns 400 for an invalid or too long `email`, too many email invitations, or an invalid  `culture`. It returns 403 if an entry has an email and the portal forbids guest invitations. It also returns 403  if a subject cannot get the access, such as a user or guest as room manager. In a private room, a new member  without encryption keys also returns 403. A group also returns 403 there, but removing a group works. Such a  refusal changes nothing. If the room does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-room-security/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room whose membership changes, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **roomInvitationRequest** | [**RoomInvitationRequest**](RoomInvitationRequest.md)| The membership changes to apply, together with how the people concerned are notified. | |

### Return type

[**RoomSecurityWrapper**](RoomSecurityWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room whose membership changes, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val roomInvitationRequest : RoomInvitationRequest =  // RoomInvitationRequest | The membership changes to apply, together with how the people concerned are notified.

launch(Dispatchers.IO) {
    val result : RoomSecurityWrapper = webService.setRoomSecurity(id, roomInvitationRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="startExternalDbSync"></a>
# **startExternalDbSync**
> ExternalDbSyncTaskWrapper startExternalDbSync (kotlin.Int id)

Starts a job that exports the data of all original forms of a form filling room to the external  database. Requires editing access to a form filling room. Other callers get 403. Any other room also  returns 403. The call queues work and returns the job record. Repeat  `GET api/2.0/files/rooms/{id}/externaldbsync` until `isCompleted` is true. Then read `forms` for the result of each form. A form that fails does not stop  the others. It gets `success` false and its own `error`. While a job runs, a new call returns that job and  starts no second one. So you can repeat the call. After a job ends, a new call starts a new job. The new job  exports only the form data that the database does not have yet. The room keeps one job record. If no external  database is configured, the call returns 400 and queues nothing. If the room does not exist, the call returns  404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/start-external-db-sync/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

### Return type

[**ExternalDbSyncTaskWrapper**](ExternalDbSyncTaskWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : ExternalDbSyncTaskWrapper = webService.startExternalDbSync(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="startRoomIndexExport"></a>
# **startRoomIndexExport**
> DocumentBuilderTaskWrapper startRoomIndexExport (kotlin.Int id)

Starts a background job that exports the index of a room to a spreadsheet, and returns the job. The room must  have indexing turned on. Requires a DocSpace admin or the room role room manager in this room. Other callers  get 403. It also returns 403 if the folder is not a room, the room is archived, or indexing is turned off. The  call queues work. Each account has one export job. If an earlier job still runs, the call returns that job and  starts nothing. So a repeated call during the export changes nothing. After the job ends, a new call replaces it  with a new job, which saves another spreadsheet. Repeat `GET api/2.0/files/rooms/indexexport` until  `isCompleted` is true. Then read `status` to tell success from failure or cancellation. The portal saves the  spreadsheet in the My documents section of the caller, not in the room. The `resultFileId` and `resultFileUrl`  fields of the job point to it. To cancel the job, use `DELETE api/2.0/files/rooms/indexexport`. If the room does  not exist or is a room template, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/start-room-index-export/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : DocumentBuilderTaskWrapper = webService.startRoomIndexExport(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="terminateRoomIndexExport"></a>
# **terminateRoomIndexExport**
> void terminateRoomIndexExport ()

Cancels the room index export job of the caller and deletes the job. Any signed-in user can call it. The call  acts only on the caller's own job, so you cannot stop the job of another account. The call changes data. If the  caller has no job, the call changes nothing, so you can repeat it. The cancellation is asynchronous. A job that  is already saving the file may still finish. A spreadsheet saved before the cancellation stays in the My  documents section of the caller. After this call, `GET api/2.0/files/rooms/indexexport` returns an empty body  until a new export starts. The response has no body and does not say whether a job was running.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-room-index-export/).

### Parameters
This endpoint does not need any parameter.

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
val webService = apiClient.createWebservice(RoomsApi::class.java)

launch(Dispatchers.IO) {
    webService.terminateRoomIndexExport()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="unarchiveRoom"></a>
# **unarchiveRoom**
> FileOperationWrapper unarchiveRoom (kotlin.Int id, ArchiveRoomRequest archiveRoomRequest)

Starts a background job that moves a room from the Archive section back to Rooms, and returns the job record.  The room becomes writable again with its members, tags, logo, and links. The job does not restore the pins of  the members. To pin the room again, use `PUT api/2.0/files/rooms/{id}/pin`. Requires the room manager role in  the room. Other callers get 403. The call queues work. Repeat `GET api/2.0/files/fileops` until `finished` is  true. The room may leave the archive before `finished` becomes true. You can repeat the call. A room that is not  archived stays where it is. The `deleteAfter` field sets only how long the finished record stays. A folder that  is not a room returns 403. A room with a file that is locked or being edited also returns 403. The call returns  404 if the room does not exist, was deleted, or is a room template. If a string `id` points to a storage account  that is not connected, the call returns 400.  Raises the `room.restored` webhook once the queued operation moves the room out of the archive, for AI agents too.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/unarchive-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **archiveRoomRequest** | [**ArchiveRoomRequest**](ArchiveRoomRequest.md)| The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request. | [optional] |

### Return type

[**FileOperationWrapper**](FileOperationWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val archiveRoomRequest : ArchiveRoomRequest =  // ArchiveRoomRequest | The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request.

launch(Dispatchers.IO) {
    val result : FileOperationWrapper = webService.unarchiveRoom(id, archiveRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="unarchiveRoom-thirdparty"></a>
# **unarchiveRoom** (third-party storage)
> FileOperationWrapper unarchiveRoom (kotlin.String id, ArchiveRoomRequest archiveRoomRequest)

Starts a background job that moves a room from the Archive section back to Rooms, and returns the job record.  The room becomes writable again with its members, tags, logo, and links. The job does not restore the pins of  the members. To pin the room again, use `PUT api/2.0/files/rooms/{id}/pin`. Requires the room manager role in  the room. Other callers get 403. The call queues work. Repeat `GET api/2.0/files/fileops` until `finished` is  true. The room may leave the archive before `finished` becomes true. You can repeat the call. A room that is not  archived stays where it is. The `deleteAfter` field sets only how long the finished record stays. A folder that  is not a room returns 403. A room with a file that is locked or being edited also returns 403. The call returns  404 if the room does not exist, was deleted, or is a room template. If a string `id` points to a storage account  that is not connected, the call returns 400.  Raises the `room.restored` webhook once the queued operation moves the room out of the archive, for AI agents too.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/unarchive-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **archiveRoomRequest** | [**ArchiveRoomRequest**](ArchiveRoomRequest.md)| The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request. | [optional] |

### Return type

[**FileOperationWrapper**](FileOperationWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val archiveRoomRequest : ArchiveRoomRequest =  // ArchiveRoomRequest | The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request.

launch(Dispatchers.IO) {
    val result : FileOperationWrapper = webService.unarchiveRoom(id, archiveRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="unpinRoom"></a>
# **unpinRoom**
> FolderWrapper unpinRoom (kotlin.Int id)

Unpins a room for the caller and returns the room. The call changes only the order of the room list of the  caller. The room, its members, and its contents stay the same. Unpinning frees a pin place of the account. AI  rooms have their own places. So use this call when `PUT api/2.0/files/rooms/{id}/pin` returns 403 for the  limit. Requires read access to the room. Other callers get 403. The call changes data, and you can repeat it.  A room that is not pinned returns 200 and changes nothing. So the answer does not show that the room was  pinned. An archived room or a folder that is not a room returns 403. If the room does not exist or was  deleted, the call returns 404. If a string `id` points to a storage account that is not connected, the call  returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/unpin-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.unpinRoom(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="unpinRoom-thirdparty"></a>
# **unpinRoom** (third-party storage)
> ThirdPartyFolderWrapper unpinRoom (kotlin.String id)

Unpins a room for the caller and returns the room. The call changes only the order of the room list of the  caller. The room, its members, and its contents stay the same. Unpinning frees a pin place of the account. AI  rooms have their own places. So use this call when `PUT api/2.0/files/rooms/{id}/pin` returns 403 for the  limit. Requires read access to the room. Other callers get 403. The call changes data, and you can repeat it.  A room that is not pinned returns 200 and changes nothing. So the answer does not show that the room was  pinned. An archived room or a folder that is not a room returns 403. If the room does not exist or was  deleted, the call returns 404. If a string `id` points to a storage account that is not connected, the call  returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/unpin-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.unpinRoom(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="updateRoom"></a>
# **updateRoom**
> FolderWrapper updateRoom (kotlin.Int id, UpdateRoomRequest updateRoomRequest)

Changes the settings of a room and returns the whole room. The call changes only the fields in the body. An  empty body changes nothing. Requires the room manager role in the room. Other callers get 403. A DocSpace  admin without an invitation also gets 403. The call changes data, and you can repeat it with the same body.  The portal deletes an uploaded image after use. So a repeated `logo` or uploaded `watermark.imageUrl` returns  404. After each call with `lifetime`, the portal waits 6 hours by default before it deletes expired files. The  call trims a `title` and cleans it as at room creation. A blank `title` changes nothing. The `tags` array  replaces all tags of the room, and an empty array removes them. An empty `color` restores the default color. An  empty `cover` removes the cover. A `quota` of `-1` removes the custom limit. Any other negative `quota` restores  the portal default. A positive `quota` works only while the room quota feature is turned on. If you turn on  `indexing`, the call renumbers the room contents. The call returns 400 if the body has a property that the room  update does not define. It also returns 400 for `chatSettings` in a room that is not an AI room. A private room  with `indexing`, `lifetime`, or `watermark` also returns 400. If a new logo or watermark image does not fit the  portal storage quota, the call returns 402. It returns 403 for a room in Trash or in the archive, or a `quota`  over the portal limit. It also returns 403 if `logo.tmpFile` is not an image the caller uploaded. If the room or  the uploaded image does not exist, the call returns 404. To crop and set only a logo, use  `POST api/2.0/files/rooms/{id}/logo`.  Raises the `room.updated` webhook on every successful call, even one that changes nothing. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base. Raises the `folder.updated` webhook instead when the ID is a folder inside the room, not the room itself.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to update, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **updateRoomRequest** | [**UpdateRoomRequest**](UpdateRoomRequest.md)| The fields to change. Only the properties present in the object are applied, and a property that the object  does not define is rejected instead of being ignored. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to update, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val updateRoomRequest : UpdateRoomRequest =  // UpdateRoomRequest | The fields to change. Only the properties present in the object are applied, and a property that the object  does not define is rejected instead of being ignored.

launch(Dispatchers.IO) {
    val result : FolderWrapper = webService.updateRoom(id, updateRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateRoom-thirdparty"></a>
# **updateRoom** (third-party storage)
> ThirdPartyFolderWrapper updateRoom (kotlin.String id, UpdateRoomRequest updateRoomRequest)

Changes the settings of a room and returns the whole room. The call changes only the fields in the body. An  empty body changes nothing. Requires the room manager role in the room. Other callers get 403. A DocSpace  admin without an invitation also gets 403. The call changes data, and you can repeat it with the same body.  The portal deletes an uploaded image after use. So a repeated `logo` or uploaded `watermark.imageUrl` returns  404. After each call with `lifetime`, the portal waits 6 hours by default before it deletes expired files. The  call trims a `title` and cleans it as at room creation. A blank `title` changes nothing. The `tags` array  replaces all tags of the room, and an empty array removes them. An empty `color` restores the default color. An  empty `cover` removes the cover. A `quota` of `-1` removes the custom limit. Any other negative `quota` restores  the portal default. A positive `quota` works only while the room quota feature is turned on. If you turn on  `indexing`, the call renumbers the room contents. The call returns 400 if the body has a property that the room  update does not define. It also returns 400 for `chatSettings` in a room that is not an AI room. A private room  with `indexing`, `lifetime`, or `watermark` also returns 400. If a new logo or watermark image does not fit the  portal storage quota, the call returns 402. It returns 403 for a room in Trash or in the archive, or a `quota`  over the portal limit. It also returns 403 if `logo.tmpFile` is not an image the caller uploaded. If the room or  the uploaded image does not exist, the call returns 404. To crop and set only a logo, use  `POST api/2.0/files/rooms/{id}/logo`.  Raises the `room.updated` webhook on every successful call, even one that changes nothing. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base. Raises the `folder.updated` webhook instead when the ID is a folder inside the room, not the room itself.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The room to update, named by the identifier that `GET api/2.0/files/rooms` reports for it. | |
| **updateRoomRequest** | [**UpdateRoomRequest**](UpdateRoomRequest.md)| The fields to change. Only the properties present in the object are applied, and a property that the object  does not define is rejected instead of being ignored. | |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The room to update, named by the identifier that `GET api/2.0/files/rooms` reports for it.
val updateRoomRequest : UpdateRoomRequest =  // UpdateRoomRequest | The fields to change. Only the properties present in the object are applied, and a property that the object  does not define is rejected instead of being ignored.

launch(Dispatchers.IO) {
    val result : ThirdPartyFolderWrapper = webService.updateRoom(id, updateRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateRoomTag"></a>
# **updateRoomTag**
> StringWrapper updateRoomTag (UpdateTagRequestDto updateTagRequestDto)

Renames a custom room tag of the portal. Every room with this tag then shows the new name. Use the old name  exactly as `GET api/2.0/files/tags` returns it. Requires a DocSpace admin. Other callers get 403. A room admin  can create tags but also gets 403 here. The call changes data, and a repeated call returns 404. It returns the  new name. After the rename, a `tags` filter of `GET api/2.0/files/rooms` with the old name finds no rooms. If  no tag has the old name, the call returns 404. The call returns 400 if a name is empty, has only spaces, or is  too long. It also returns 400 if any tag already has the new name, even this tag. So you cannot merge two tags.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-room-tag/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **updateTagRequestDto** | [**UpdateTagRequestDto**](UpdateTagRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val updateTagRequestDto : UpdateTagRequestDto =  // UpdateTagRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.updateRoomTag(updateTagRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="uploadRoomLogo"></a>
# **uploadRoomLogo**
> UploadResultWrapper uploadRoomLogo (java.io.File file)

Saves an image in temporary storage and returns its path. This is the first step of setting a room logo, and  no room changes. Then pass the path as `tmpFile` to `POST api/2.0/files/rooms/{id}/logo` with the crop area.  Requires a DocSpace admin or a room admin. Other callers get 403. The call changes data in temporary storage  only, and each call creates a new path. So you can repeat it. Send the image as multipart form data. The call  uses the first file and ignores other parts. It converts the image to PNG and scales it down to fit 1280 by 1280  pixels. The call returns 400 if the request is not a multipart form or has no file. It also returns 400 if the  image is empty, over the size limit, or not a readable PNG or JPEG.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-room-logo/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **file** | **java.io.File**| The image data. | [optional] |

### Return type

[**UploadResultWrapper**](UploadResultWrapper.md)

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
val webService = apiClient.createWebservice(RoomsApi::class.java)
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The image data.

launch(Dispatchers.IO) {
    val result : UploadResultWrapper = webService.uploadRoomLogo(file)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

