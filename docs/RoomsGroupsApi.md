# GroupsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addRoomGroup**](RoomsGroupsApi.md#addRoomGroup) | **POST** api/2.0/files/group | Add a new room group |
| [**changeRoomGroupIcon**](RoomsGroupsApi.md#changeRoomGroupIcon) | **POST** api/2.0/files/group/{id}/icon | Change room group icon |
| [**deleteRoomGroup**](RoomsGroupsApi.md#deleteRoomGroup) | **DELETE** api/2.0/files/group/{id} | Delete a room group |
| [**getRoomGroupInfo**](RoomsGroupsApi.md#getRoomGroupInfo) | **GET** api/2.0/files/group/{id} | Get room group info |
| [**getRoomGroups**](RoomsGroupsApi.md#getRoomGroups) | **GET** api/2.0/files/group | List room groups |
| [**updateRoomGroup**](RoomsGroupsApi.md#updateRoomGroup) | **PUT** api/2.0/files/group/{id} | Update room group |



<a id="addRoomGroup"></a>
# **addRoomGroup**
> RoomGroupWrapper addRoomGroup (RoomGroupRequestDto roomGroupRequestDto)

Creates a room group, a personal collection of rooms with a name and an icon. Other members of the portal never  see the group. Any signed-in user can call it, including a guest. The call checks read access to each listed  room. It changes data. Do not repeat it. Each call creates another group. The call returns 400 for a blank or  too long name, or an unknown icon. It also returns 400 if `searchArea` is not `Active`, `Forms`, or  `PrivateRooms`. It also returns 400 for a malformed room identifier or a disconnected storage account. An empty  `rooms` list returns 403. If no listed room can be added, the call creates no group. It returns 403 if a listed  identifier exists but is not a room the caller can read. If all existing rooms are readable but in the other  section, it returns 400. If no listed room exists, it returns 404. A string identifier that names no third-party  storage also returns 404. If only some rooms can be added, the call creates the group with them but returns 403.  So read `GET api/2.0/files/group` before you retry.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/add-room-group/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **roomGroupRequestDto** | [**RoomGroupRequestDto**](RoomGroupRequestDto.md)|  | [optional] |

### Return type

[**RoomGroupWrapper**](RoomGroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupsApi::class.java)
val roomGroupRequestDto : RoomGroupRequestDto =  // RoomGroupRequestDto | 

launch(Dispatchers.IO) {
    val result : RoomGroupWrapper = webService.addRoomGroup(roomGroupRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="changeRoomGroupIcon"></a>
# **changeRoomGroupIcon**
> RoomGroupWrapper changeRoomGroupIcon (kotlin.Int id, IconRequest iconRequest)

Changes the icon of a room group of the caller. Any signed-in user can call it, including a guest. A missing  group or a group of another account returns 404, even for a DocSpace admin. The call changes data. You can repeat it with the same body. An empty `icon` removes the icon, and a null or missing  `icon` changes nothing. The call returns 400 if `icon` is neither a built-in cover nor an empty string. It  also returns 400 if the body is missing or is not JSON.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/change-room-group-icon/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room group to re-icon, identified by the value `GET api/2.0/files/group` reports for it. A group of  another account cannot be addressed and reads as missing. | |
| **iconRequest** | [**IconRequest**](IconRequest.md)| The icon to give the group. A body that leaves the icon out is accepted and changes nothing. | [optional] |

### Return type

[**RoomGroupWrapper**](RoomGroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupsApi::class.java)
val id : kotlin.Int = 42 // kotlin.Int | The room group to re-icon, identified by the value `GET api/2.0/files/group` reports for it. A group of  another account cannot be addressed and reads as missing.
val iconRequest : IconRequest =  // IconRequest | The icon to give the group. A body that leaves the icon out is accepted and changes nothing.

launch(Dispatchers.IO) {
    val result : RoomGroupWrapper = webService.changeRoomGroupIcon(id, iconRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteRoomGroup"></a>
# **deleteRoomGroup**
> void deleteRoomGroup (kotlin.Int id, kotlin.Boolean includeMembers)

Deletes a room group of the caller. The rooms of the group, their content, and their shares stay unchanged.  Any signed-in user can call it, including a guest. If the group belongs to another account, the call returns  403, even for a DocSpace admin. The call cannot be undone, and a repeated call returns 404. If the group does  not exist, the call returns 404. The response body is empty. The call ignores `includeMembers`. To keep the  list of rooms, read the group first with `GET api/2.0/files/group/{id}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-group/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room group to act on, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing. | |
| **includeMembers** | **kotlin.Boolean**| Whether the rooms of the group are listed in the answer: true fills the `rooms` array, false leaves it out and  reports only how many there are in `totalRooms`. | [optional] |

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
val webService = apiClient.createWebservice(GroupsApi::class.java)
val id : kotlin.Int = 42 // kotlin.Int | The room group to act on, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing.
val includeMembers : kotlin.Boolean = true // kotlin.Boolean | Whether the rooms of the group are listed in the answer: true fills the `rooms` array, false leaves it out and  reports only how many there are in `totalRooms`.

launch(Dispatchers.IO) {
    webService.deleteRoomGroup(id, includeMembers)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomGroupInfo"></a>
# **getRoomGroupInfo**
> RoomGroupWrapper getRoomGroupInfo (kotlin.Int id, kotlin.Boolean includeMembers)

Returns one room group of the caller with its rooms. Any signed-in user can call it, including a guest. A  missing group or a group of another account returns 404, even for a DocSpace admin. The call is read-only. With `includeMembers` set to false, `rooms` is null, but `totalRooms` is still filled. The  `rooms` list skips archived rooms, rooms of the other section, and rooms the caller can no longer read. The  `totalRooms` count uses the same rule. A skipped room returns after it leaves the archive or the caller gets  access again. Rooms stored in the portal come before rooms of third-party storages.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-group-info/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room group to act on, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing. | |
| **includeMembers** | **kotlin.Boolean**| Whether the rooms of the group are listed in the answer: true fills the `rooms` array, false leaves it out and  reports only how many there are in `totalRooms`. | [optional] |

### Return type

[**RoomGroupWrapper**](RoomGroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupsApi::class.java)
val id : kotlin.Int = 42 // kotlin.Int | The room group to act on, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing.
val includeMembers : kotlin.Boolean = true // kotlin.Boolean | Whether the rooms of the group are listed in the answer: true fills the `rooms` array, false leaves it out and  reports only how many there are in `totalRooms`.

launch(Dispatchers.IO) {
    val result : RoomGroupWrapper = webService.getRoomGroupInfo(id, includeMembers)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomGroups"></a>
# **getRoomGroups**
> RoomGroupArrayWrapper getRoomGroups (kotlin.Boolean includeMembers, SearchArea searchArea)

Returns the room groups of the caller in the section of `searchArea`, each with its rooms. Groups  of other members never appear, even for a DocSpace admin. Any signed-in user can call it, including a guest. The  call is read-only. The list has no paging or total, and its order is not fixed. An empty array means the caller  has no groups in this section. With `includeMembers` set to false, `rooms` is null in every entry, but  `totalRooms` is still filled. Each `rooms` list skips archived rooms, rooms of the other section, and rooms the  caller can no longer read. The `totalRooms` count uses the same rule. A skipped room returns after it leaves the  archive or the caller gets access again. If `searchArea` is not `Active`, `Forms`, or `PrivateRooms`, the call  returns 400. To get one group, use `GET api/2.0/files/group/{id}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-groups/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **includeMembers** | **kotlin.Boolean**| Whether the rooms of each group are listed in the answer: true fills the `rooms` array of every entry, false  leaves it out and reports only how many there are in `totalRooms`. | [optional] |
| **searchArea** | [**SearchArea**](.md)| The section to list the groups of: Active for Rooms and Forms for Forms. Active when omitted. | [optional] [enum: Active, Archive, Any, RecentByLinks, Templates, Knowledge, ResultStorage, AiAgents, Forms, FormTemplates, AiHub, PrivateRooms] |

### Return type

[**RoomGroupArrayWrapper**](RoomGroupArrayWrapper.md)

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
val webService = apiClient.createWebservice(GroupsApi::class.java)
val includeMembers : kotlin.Boolean = true // kotlin.Boolean | Whether the rooms of each group are listed in the answer: true fills the `rooms` array of every entry, false  leaves it out and reports only how many there are in `totalRooms`.
val searchArea : SearchArea = Active // SearchArea | The section to list the groups of: Active for Rooms and Forms for Forms. Active when omitted.

launch(Dispatchers.IO) {
    val result : RoomGroupArrayWrapper = webService.getRoomGroups(includeMembers, searchArea)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="updateRoomGroup"></a>
# **updateRoomGroup**
> RoomGroupWrapper updateRoomGroup (kotlin.Int id, UpdateRoomGroupRequest updateRoomGroupRequest)

Updates a room group of the caller. It can rename the group, add rooms, and remove rooms in one call. Any  signed-in user can call it, including a guest. A missing group or a group of another account returns 404, even  for a DocSpace admin. The call changes data. You can repeat it with the same body. It applies the name first,  then `roomsToAdd`, then `roomsToRemove`. A later failure does not undo the earlier steps. An empty body changes  nothing. If every field the body sends is null, the call returns 400. The call removes a linked room even  without access, unless an earlier step of the call fails. If no room of `roomsToAdd` can be added, the call  fails. It returns 403 if a listed identifier exists but is not a room the caller can read. If all existing rooms  are readable but in the other section, it returns 400. If no listed room exists, it returns 404. These rules  also apply to the identifiers of `roomsToRemove` that are not in the group, without the section check. If only  some rooms can be applied, the call applies them but returns 403. A string identifier that names no third-party  storage also returns 404. The call returns 400 for a blank or too long name, a malformed room identifier, or a  disconnected storage account.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-room-group/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room group to change, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing. | |
| **updateRoomGroupRequest** | [**UpdateRoomGroupRequest**](UpdateRoomGroupRequest.md)| The changes to apply. Carrying none of them leaves the group as it is, and each of them may be sent on its own  or together with the others. | |

### Return type

[**RoomGroupWrapper**](RoomGroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupsApi::class.java)
val id : kotlin.Int = 42 // kotlin.Int | The room group to change, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing.
val updateRoomGroupRequest : UpdateRoomGroupRequest =  // UpdateRoomGroupRequest | The changes to apply. Carrying none of them leaves the group as it is, and each of them may be sent on its own  or together with the others.

launch(Dispatchers.IO) {
    val result : RoomGroupWrapper = webService.updateRoomGroup(id, updateRoomGroupRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

