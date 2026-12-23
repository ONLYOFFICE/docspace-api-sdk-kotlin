# QuotaApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**resetRoomQuota**](FilesQuotaApi.md#resetRoomQuota) | **PUT** api/2.0/files/rooms/resetquota | Reset the room quota limit |
| [**updateRoomsQuota**](FilesQuotaApi.md#updateRoomsQuota) | **PUT** api/2.0/files/rooms/roomquota | Change the room quota limit |



<a id="resetRoomQuota"></a>
# **resetRoomQuota**
> FolderArrayWrapper resetRoomQuota (UpdateRoomsRoomIdsRequestDto updateRoomsRoomIdsRequestDto)

Restores the default room quota of the portal on each listed room. AI projects, Knowledge rooms and  Instructions rooms get the default AI agent quota instead. It returns the updated rooms in the order of  `roomIds`. This does not remove the limit. The room then follows the portal default, which a  DocSpace admin can change at any time. Requires the room manager role in each room. Other callers get 403.  The call changes data, and you can repeat it with the same body. The call skips unknown rooms and rooms in  third-party storage. The call is not atomic. If a room fails, the rooms before it keep the default, and the  rest keep their limit. It returns 403 if the room quota feature is off, or a room is in Trash or the archive.  For AI projects, Knowledge rooms and Instructions rooms, it checks the AI agent quota feature instead. To give  the rooms their own value, use `PUT api/2.0/files/rooms/roomquota`. To remove the custom limit, send a  `quota` of `-1` to `PUT api/2.0/files/rooms/{id}`. If a number in  `roomIds` is not a 32-bit integer, the call returns 400.  Raises the `room.updated` webhook for every listed room, even when its quota does not change. Raises the `agent.updated` webhook instead for a listed AI agent. Raises the `skillSet.updated` webhook instead for a listed skill set. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base. Raises the `folder.updated` webhook instead for a listed ID that is a folder, not a room.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-room-quota/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **updateRoomsRoomIdsRequestDto** | [**UpdateRoomsRoomIdsRequestDto**](UpdateRoomsRoomIdsRequestDto.md)|  | [optional] |

### Return type

[**FolderArrayWrapper**](FolderArrayWrapper.md)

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
val webService = apiClient.createWebservice(QuotaApi::class.java)
val updateRoomsRoomIdsRequestDto : UpdateRoomsRoomIdsRequestDto =  // UpdateRoomsRoomIdsRequestDto | 

launch(Dispatchers.IO) {
    val result : FolderArrayWrapper = webService.resetRoomQuota(updateRoomsRoomIdsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateRoomsQuota"></a>
# **updateRoomsQuota**
> FolderArrayWrapper updateRoomsQuota (UpdateRoomsQuotaRequestDto updateRoomsQuotaRequestDto)

Sets one custom storage limit, in bytes, on each listed room. It returns the updated rooms in the order of  `roomIds`. Requires the room manager role in each room. Other callers get 403. The call changes data, and you  can repeat it with the same body. A room that already has this limit stays the same and is still returned.  The call skips unknown rooms and rooms in third-party storage. The call is not atomic. If a room fails, the  rooms before it keep the new limit. So check each room after a failed call. The call returns 403 if the room  quota feature is turned off, or `quota` exceeds the portal storage limit. For AI projects, Knowledge rooms  and Instructions rooms, it checks the AI agent quota feature instead. It also returns 403 for a room in Trash  or in the archive. To restore the portal default, use `PUT api/2.0/files/rooms/resetquota`. To remove the  custom limit, send a `quota` of `-1` to `PUT api/2.0/files/rooms/{id}`. If a number in  `roomIds` is not a 32-bit integer, the call returns 400.  Raises the `room.updated` webhook for every listed room, even when its quota does not change. Raises the `agent.updated` webhook instead for a listed AI agent. Raises the `skillSet.updated` webhook instead for a listed skill set. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base. Raises the `folder.updated` webhook instead for a listed ID that is a folder, not a room.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-rooms-quota/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **updateRoomsQuotaRequestDto** | [**UpdateRoomsQuotaRequestDto**](UpdateRoomsQuotaRequestDto.md)|  | [optional] |

### Return type

[**FolderArrayWrapper**](FolderArrayWrapper.md)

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
val webService = apiClient.createWebservice(QuotaApi::class.java)
val updateRoomsQuotaRequestDto : UpdateRoomsQuotaRequestDto =  // UpdateRoomsQuotaRequestDto | 

launch(Dispatchers.IO) {
    val result : FolderArrayWrapper = webService.updateRoomsQuota(updateRoomsQuotaRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

