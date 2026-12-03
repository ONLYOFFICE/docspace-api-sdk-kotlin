# AIApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getProjectModel**](RoomsAIApi.md#getProjectModel) | **GET** api/2.0/files/rooms/{id}/model | Get the AI project model |
| [**getProjectSources**](RoomsAIApi.md#getProjectSources) | **GET** api/2.0/files/rooms/{id}/sources | Get the AI project sources |
| [**getRoomProjects**](RoomsAIApi.md#getRoomProjects) | **GET** api/2.0/files/rooms/{id}/projects | Get the AI projects of a room |
| [**getRoomSkills**](RoomsAIApi.md#getRoomSkills) | **GET** api/2.0/files/rooms/{id}/skills | Get the skills of an AI room |
| [**getRoomsSkills**](RoomsAIApi.md#getRoomsSkills) | **GET** api/2.0/files/rooms/skills | Get the skills of Instructions rooms |
| [**getThreadArtifacts**](RoomsAIApi.md#getThreadArtifacts) | **GET** api/2.0/files/rooms/{id}/threads/{threadId}/artifacts | Get the AI thread artifacts |
| [**getThreadAttachments**](RoomsAIApi.md#getThreadAttachments) | **GET** api/2.0/files/rooms/{id}/threads/{threadId}/attachments | Get the AI thread attachments |
| [**linkProjectSources**](RoomsAIApi.md#linkProjectSources) | **POST** api/2.0/files/rooms/{id}/sources | Link sources to an AI project |
| [**setProjectModel**](RoomsAIApi.md#setProjectModel) | **PUT** api/2.0/files/rooms/{id}/model | Set the AI project model |
| [**unlinkProjectSources**](RoomsAIApi.md#unlinkProjectSources) | **DELETE** api/2.0/files/rooms/{id}/sources | Unlink sources from an AI project |



<a id="getProjectModel"></a>
# **getProjectModel**
> AiProjectModelWrapper getProjectModel (kotlin.Int id)

Returns the AI model selected for the chat of an AI project, as the ID of an AI model profile.  Requires read access to the project. Other callers get 403.  The call is read-only and returns only the project's own choice.  If `profileId` is null, the chat uses the portal-wide model, which this call does not return.  If the ID is not an AI project, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To change the model, use `PUT api/2.0/files/rooms/{id}/model`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-project-model/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

### Return type

[**AiProjectModelWrapper**](AiProjectModelWrapper.md)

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
val webService = apiClient.createWebservice(AIApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : AiProjectModelWrapper = webService.getProjectModel(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getProjectSources"></a>
# **getProjectSources**
> AiProjectSourcesWrapper getProjectSources (kotlin.Int id)

Returns the Instructions and Knowledge rooms linked to an AI project as its sources.  Requires read access to the project. Other callers get 403.  The call is read-only and returns the two kinds of rooms in separate lists.  Both lists are empty when nothing is linked.  If the ID is not an AI project, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To link rooms, use `POST api/2.0/files/rooms/{id}/sources`.  To unlink them, use `DELETE api/2.0/files/rooms/{id}/sources`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-project-sources/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

### Return type

[**AiProjectSourcesWrapper**](AiProjectSourcesWrapper.md)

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
val webService = apiClient.createWebservice(AIApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : AiProjectSourcesWrapper = webService.getProjectSources(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomProjects"></a>
# **getRoomProjects**
> AiRoomProjectArrayWrapper getRoomProjects (kotlin.Int id, kotlin.Int count, kotlin.Int startIndex)

Returns the AI projects that use a Knowledge or an Instructions room as a source, one page at a time.  Requires read access to the room. Other callers get 403.  The call is read-only.  It lists only the projects the caller may read.  A DocSpace admin reads every project.  Other callers read the projects they created or are members of.  So the list can be shorter than `linkedProjectsCount` of the room, which counts every project.  The call sorts the projects by title.  The total in the answer counts the listed projects of all pages.  A room that no listed project uses gives an empty list.  An unknown ID or another kind of room, such as an AI project, returns 404.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To see the rooms that a project uses, use `GET api/2.0/files/rooms/{id}/sources`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-projects/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the Knowledge or Instructions room. Take it from `GET api/2.0/files/rooms` with `searchArea=AiHub`. | |
| **count** | **kotlin.Int**| The size of the page: the maximum number of projects to return. | [optional] |
| **startIndex** | **kotlin.Int**| The number of projects to skip from the start of the list sorted by title. | [optional] |

### Return type

[**AiRoomProjectArrayWrapper**](AiRoomProjectArrayWrapper.md)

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
val webService = apiClient.createWebservice(AIApi::class.java)
val id : kotlin.Int = 17001 // kotlin.Int | ID of the Knowledge or Instructions room. Take it from `GET api/2.0/files/rooms` with `searchArea=AiHub`.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page: the maximum number of projects to return.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of projects to skip from the start of the list sorted by title.

launch(Dispatchers.IO) {
    val result : AiRoomProjectArrayWrapper = webService.getRoomProjects(id, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomSkills"></a>
# **getRoomSkills**
> AiSkillsWrapper getRoomSkills (kotlin.Int id)

Returns the skills of an Instructions room, or of the Instructions rooms linked to an AI project.  Requires read access to the room or the project. Other callers get 403.  The call is read-only.  For a project, it lists the linked Instructions rooms but no Knowledge rooms.  It sorts the rooms by title, then by ID.  It sorts the skills of a room by file name, then by `id`.  The call lists a room without skills with an empty `skills` list.  A project without linked Instructions rooms gives an empty `rooms` list.  An unknown ID or another kind of room, such as a Knowledge room, returns 404.  It also returns 403 if AI features are turned off on the portal.  To get the skills of several Instructions rooms, use `GET api/2.0/files/rooms/skills`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-skills/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

### Return type

[**AiSkillsWrapper**](AiSkillsWrapper.md)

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
val webService = apiClient.createWebservice(AIApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.

launch(Dispatchers.IO) {
    val result : AiSkillsWrapper = webService.getRoomSkills(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomsSkills"></a>
# **getRoomsSkills**
> AiSkillsWrapper getRoomsSkills (kotlin.collections.Set<kotlin.Int> roomIds)

Returns the skills of several Instructions rooms.  Any signed-in user can call it.  The call is read-only.  It returns only the Instructions rooms that the caller can read.  It leaves out unknown IDs and other kinds of rooms without an error.  Each room appears once, even if its ID repeats.  A room without skills has an empty `skills` list.  The call returns 400 if `roomIds` is empty or has more than 20 items.  It returns 403 if AI features are turned off on the portal.  To get the skills of one room or of an AI project, use `GET api/2.0/files/rooms/{id}/skills`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-skills/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **roomIds** | [**kotlin.collections.Set&lt;kotlin.Int&gt;**](kotlin.Int.md)| IDs of the Instructions rooms, one `roomIds` query item per room; 1 to 20 items. | [optional] |

### Return type

[**AiSkillsWrapper**](AiSkillsWrapper.md)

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
val webService = apiClient.createWebservice(AIApi::class.java)
val roomIds : kotlin.collections.Set<kotlin.Int> = [17001,17002] // kotlin.collections.Set<kotlin.Int> | IDs of the Instructions rooms, one `roomIds` query item per room; 1 to 20 items.

launch(Dispatchers.IO) {
    val result : AiSkillsWrapper = webService.getRoomsSkills(roomIds)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getThreadArtifacts"></a>
# **getThreadArtifacts**
> FileArrayWrapper getThreadArtifacts (kotlin.Int id, java.util.UUID threadId, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue)

Returns the artifacts of a thread in an AI project, one page at a time.  They are the files that the chat tools created in the thread.  Requires read access to the project. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no artifacts yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI project or thread.  A thread of another user also returns 404, even to the project owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the user sent with the messages of the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/attachments`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-artifacts/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the AI project the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI projects together with the other AI rooms. | |
| **threadId** | **java.util.UUID**| ID of a thread the caller started in the project. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the project ID. | |
| **count** | **kotlin.Int**| The maximum number of files to return. | [optional] |
| **startIndex** | **kotlin.Int**| The number of files to skip. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The sort order. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The text to search for in the file titles. | [optional] |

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
val webService = apiClient.createWebservice(AIApi::class.java)
val id : kotlin.Int = 18432 // kotlin.Int | ID of the AI project the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI projects together with the other AI rooms.
val threadId : java.util.UUID = 0198c3f4-6a2e-7c41-9b8d-2f5e7a1c3d90 // java.util.UUID | ID of a thread the caller started in the project. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the project ID.
val count : kotlin.Int = 25 // kotlin.Int | The maximum number of files to return.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of files to skip.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies.
val sortOrder : SortOrder = 1 // SortOrder | The sort order.
val filterValue : kotlin.String = report // kotlin.String | The text to search for in the file titles.

launch(Dispatchers.IO) {
    val result : FileArrayWrapper = webService.getThreadArtifacts(id, threadId, count, startIndex, sortBy, sortOrder, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getThreadAttachments"></a>
# **getThreadAttachments**
> FileArrayWrapper getThreadAttachments (kotlin.Int id, java.util.UUID threadId, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue)

Returns the attachments of a thread in an AI project, one page at a time.  They are the files that the user sent with the messages of the thread.  Requires read access to the project. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no attachments yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI project or thread.  A thread of another user also returns 404, even to the project owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the chat tools created in the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/artifacts`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-attachments/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the AI project the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI projects together with the other AI rooms. | |
| **threadId** | **java.util.UUID**| ID of a thread the caller started in the project. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the project ID. | |
| **count** | **kotlin.Int**| The maximum number of files to return. | [optional] |
| **startIndex** | **kotlin.Int**| The number of files to skip. | [optional] |
| **sortBy** | **kotlin.String**| The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The sort order. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The text to search for in the file titles. | [optional] |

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
val webService = apiClient.createWebservice(AIApi::class.java)
val id : kotlin.Int = 18432 // kotlin.Int | ID of the AI project the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI projects together with the other AI rooms.
val threadId : java.util.UUID = 0198c3f4-6a2e-7c41-9b8d-2f5e7a1c3d90 // java.util.UUID | ID of a thread the caller started in the project. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the project ID.
val count : kotlin.Int = 25 // kotlin.Int | The maximum number of files to return.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of files to skip.
val sortBy : kotlin.String = DateAndTime // kotlin.String | The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies.
val sortOrder : SortOrder = 1 // SortOrder | The sort order.
val filterValue : kotlin.String = report // kotlin.String | The text to search for in the file titles.

launch(Dispatchers.IO) {
    val result : FileArrayWrapper = webService.getThreadAttachments(id, threadId, count, startIndex, sortBy, sortOrder, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="linkProjectSources"></a>
# **linkProjectSources**
> void linkProjectSources (kotlin.Int id, LinkAiProjectSourcesRequest linkAiProjectSourcesRequest)

Links Instructions and Knowledge rooms to an AI project as its sources.  Every project member then gets read access to these rooms.  A member with a higher role in a room keeps that role.  Requires the right to manage the project. Other callers get 403, including members with read access only.  Each listed room must be an Instructions or Knowledge room the caller can read.  Read access that comes only from a membership of another project does not count.  If any room fails this check, the call returns 400 and links nothing.  The call changes data and skips rooms that are already linked.  So you can repeat it with the same body.  It returns 400 if `roomIds` is empty or too long.  It also returns 400 if the project would hold more than 20 rooms of one kind.  If the ID is not an AI project, the call returns 404.  AI features turned off on the portal also return 403.  To see the linked rooms, use `GET api/2.0/files/rooms/{id}/sources`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/link-project-sources/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the project. | |
| **linkAiProjectSourcesRequest** | [**LinkAiProjectSourcesRequest**](LinkAiProjectSourcesRequest.md)| The rooms to link. | |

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
val webService = apiClient.createWebservice(AIApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | ID of the project.
val linkAiProjectSourcesRequest : LinkAiProjectSourcesRequest =  // LinkAiProjectSourcesRequest | The rooms to link.

launch(Dispatchers.IO) {
    webService.linkProjectSources(id, linkAiProjectSourcesRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setProjectModel"></a>
# **setProjectModel**
> AiProjectModelWrapper setProjectModel (kotlin.Int id, UpdateAiProjectModelRequest updateAiProjectModelRequest)

Selects the AI model that answers in the chat of an AI project.  The new choice replaces the previous one for every project member.  Requires the right to manage the project. Other callers get 403, including members with read access only.  The call changes data, and you can repeat it with the same body.  No call clears the selection and returns the project to the portal-wide model.  The call returns 400 for an invalid body or an unknown `profileId`.  It also returns 400 if the profile serves only other tasks, such as image generation.  If the ID is not an AI project, the call returns 404.  AI features turned off on the portal also return 403.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-project-model/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the project. | |
| **updateAiProjectModelRequest** | [**UpdateAiProjectModelRequest**](UpdateAiProjectModelRequest.md)| The model to set. | |

### Return type

[**AiProjectModelWrapper**](AiProjectModelWrapper.md)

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
val webService = apiClient.createWebservice(AIApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | ID of the project.
val updateAiProjectModelRequest : UpdateAiProjectModelRequest =  // UpdateAiProjectModelRequest | The model to set.

launch(Dispatchers.IO) {
    val result : AiProjectModelWrapper = webService.setProjectModel(id, updateAiProjectModelRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="unlinkProjectSources"></a>
# **unlinkProjectSources**
> void unlinkProjectSources (kotlin.Int id, UnlinkAiProjectSourcesRequest unlinkAiProjectSourcesRequest)

Unlinks Instructions and Knowledge rooms from an AI project.  Project members then lose the read access that the link gave them.  The rooms themselves do not change.  Requires the right to manage the project. Other callers get 403, even a manager of the listed rooms.  The call does not check rights on the rooms.  The call changes data and ignores IDs that are not linked to the project.  So you can repeat it with the same body.  The call returns 400 if `roomIds` is empty or too long.  If the ID is not an AI project, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To see the linked rooms, use `GET api/2.0/files/rooms/{id}/sources`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-project-sources/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the project. | |
| **unlinkAiProjectSourcesRequest** | [**UnlinkAiProjectSourcesRequest**](UnlinkAiProjectSourcesRequest.md)| The rooms to unlink. | |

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
val webService = apiClient.createWebservice(AIApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | ID of the project.
val unlinkAiProjectSourcesRequest : UnlinkAiProjectSourcesRequest =  // UnlinkAiProjectSourcesRequest | The rooms to unlink.

launch(Dispatchers.IO) {
    webService.unlinkProjectSources(id, unlinkAiProjectSourcesRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

