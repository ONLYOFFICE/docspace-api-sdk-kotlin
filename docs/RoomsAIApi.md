# AIApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createKnowledgeBaseFromRoom**](RoomsAIApi.md#createKnowledgeBaseFromRoom) | **POST** api/2.0/files/rooms/{id}/knowledgebase | Create knowledge base from a room |
| [**getKnowledgeBaseCreatingStatus**](RoomsAIApi.md#getKnowledgeBaseCreatingStatus) | **GET** api/2.0/files/rooms/knowledgebase/status | Get the knowledge base creation progress |
| [**getKnowledgeBaseSourceSummary**](RoomsAIApi.md#getKnowledgeBaseSourceSummary) | **GET** api/2.0/files/rooms/{id}/knowledgebase/summary | Get the knowledge base source summary |
| [**getProjectModel**](RoomsAIApi.md#getProjectModel) | **GET** api/2.0/files/rooms/{id}/model | Get the AI agent model |
| [**getProjectSources**](RoomsAIApi.md#getProjectSources) | **GET** api/2.0/files/rooms/{id}/sources | Get the AI agent sources |
| [**getRoomProjects**](RoomsAIApi.md#getRoomProjects) | **GET** api/2.0/files/rooms/{id}/projects | Get the AI agents of a room |
| [**getRoomSkills**](RoomsAIApi.md#getRoomSkills) | **GET** api/2.0/files/rooms/{id}/skills | Get the skills of an AI room |
| [**getRoomsSkills**](RoomsAIApi.md#getRoomsSkills) | **GET** api/2.0/files/rooms/skills | Get the skills of skill sets |
| [**getThreadArtifacts**](RoomsAIApi.md#getThreadArtifacts) | **GET** api/2.0/files/rooms/{id}/threads/{threadId}/artifacts | Get the AI thread artifacts |
| [**getThreadAttachments**](RoomsAIApi.md#getThreadAttachments) | **GET** api/2.0/files/rooms/{id}/threads/{threadId}/attachments | Get the AI thread attachments |
| [**linkProjectSources**](RoomsAIApi.md#linkProjectSources) | **POST** api/2.0/files/rooms/{id}/sources | Link sources to an AI agent |
| [**setProjectModel**](RoomsAIApi.md#setProjectModel) | **PUT** api/2.0/files/rooms/{id}/model | Set the AI agent model |
| [**unlinkProjectSources**](RoomsAIApi.md#unlinkProjectSources) | **DELETE** api/2.0/files/rooms/{id}/sources | Unlink sources from an AI agent |



<a id="createKnowledgeBaseFromRoom"></a>
# **createKnowledgeBaseFromRoom**
> KnowledgeBaseCreatingStatusWrapper createKnowledgeBaseFromRoom (kotlin.Int id, CreateKnowledgeBaseFromRoomRequest createKnowledgeBaseFromRoomRequest)

Starts a job that makes a knowledge base from a room and returns the progress record of the job.  Requires `security.CreateKnowledgeBase` of the room to be true for the caller. Other callers get 403.  The call queues work. The knowledge base does not exist yet when the response arrives.  Pass `id` of the answer to `GET api/2.0/files/rooms/knowledgebase/status` and repeat it until `isCompleted` is true.  A non-null `error` means that the job failed or stopped. A failed job deletes its copies and the knowledge base.  It keeps the knowledge base if it holds a folder or a file the job did not copy.  The job fails if the room has no eligible file when it runs. It then creates no knowledge base.  The job copies the current version of every eligible file into the root of the knowledge base.  Folders are not kept. A copy whose name is taken gets a free name.  The source room is not changed. Its members, links, tags, logo, and settings are not carried over.  The job skips a file that it cannot copy and counts it in `skippedCount`.  Each copied file is queued for indexing.  Each call starts a new job, even while other jobs of yours are queued or running.  The job checks the AI agent limit again when it creates the knowledge base. Past the limit, it ends with an `error`.  The call returns 400 if the body cannot be read, or if `title` is missing, blank or too long.  It also returns 400 for a protected room without `confirmProtected`.  Call `GET api/2.0/files/rooms/{id}/knowledgebase/summary` first to see whether the room is protected and has eligible files.  It returns 402 if the portal reached the AI agent limit of its plan.  It also returns 402 if the tariff of the portal is restricted.  It also returns 403 if AI features are turned off on the portal.  If no room has this id, the call returns 404.  Raises the `knowledgeBase.created` webhook once the queued job creates the knowledge base. Raises the `file.copied` webhook for each file the queued job copies. Raises the `file.deleted` webhook for each copy a failed job deletes from a knowledge base it keeps. Raises the `knowledgeBase.deleted` webhook when a failed job deletes the knowledge base it created.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-knowledge-base-from-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the room to take the files from, as `GET api/2.0/files/rooms` lists it. | |
| **createKnowledgeBaseFromRoomRequest** | [**CreateKnowledgeBaseFromRoomRequest**](CreateKnowledgeBaseFromRoomRequest.md)| The parameters of the knowledge base. | |

### Return type

[**KnowledgeBaseCreatingStatusWrapper**](KnowledgeBaseCreatingStatusWrapper.md)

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
val id : kotlin.Int = 1234 // kotlin.Int | ID of the room to take the files from, as `GET api/2.0/files/rooms` lists it.
val createKnowledgeBaseFromRoomRequest : CreateKnowledgeBaseFromRoomRequest =  // CreateKnowledgeBaseFromRoomRequest | The parameters of the knowledge base.

launch(Dispatchers.IO) {
    val result : KnowledgeBaseCreatingStatusWrapper = webService.createKnowledgeBaseFromRoom(id, createKnowledgeBaseFromRoomRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="getKnowledgeBaseCreatingStatus"></a>
# **getKnowledgeBaseCreatingStatus**
> KnowledgeBaseCreatingStatusArrayWrapper getKnowledgeBaseCreatingStatus (kotlin.String id)

Returns the progress of the jobs that `POST api/2.0/files/rooms/{id}/knowledgebase` started for your account.  Pass `id` to read one job. Without it, the call lists all your jobs, oldest first.  Any signed-in user can call it. The call shows only the jobs of your own account.  The call is read-only. This is the call to poll.  Repeat it until `isCompleted` is true. Then pass `roomId` to `GET api/2.0/files/rooms/{id}` to read the room.  A non-null `error` means that the job failed. The job then deletes the knowledge base and sets `roomId` to -1.  If `roomId` still names a room next to an `error`, the job kept that room.  It keeps a room it cannot delete, or one that holds a folder or a file it did not copy.  From a room it keeps, it deletes the copies it can name. A stopped job may leave some copies.  If the job fails while it creates the knowledge base, `roomId` stays -1, even if the room was saved.  If the worker stops before the job ends, the job deletes nothing. Its record is gone within about 11 minutes.  The record is kept for about 11 minutes after the job ends.  A job that waits in the queue for more than 11 minutes is missing from the list until it ends.  Read with its `id`, it is shown again once it starts.  If you have no job, or none with this `id`, the list is empty.  It returns 403 if AI features are turned off on the portal.  It also returns 402 if the tariff of the portal is restricted.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-knowledge-base-creating-status/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The job to report on, as `id` of the answer that started it. Without it, every job of the caller is reported.  An ID that is not among the caller's jobs gives an empty list, not an error. | [optional] |

### Return type

[**KnowledgeBaseCreatingStatusArrayWrapper**](KnowledgeBaseCreatingStatusArrayWrapper.md)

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
val id : kotlin.String = 3f2a9c1e5b7d4e8fa0c6b1d2e3f4a5b6 // kotlin.String | The job to report on, as `id` of the answer that started it. Without it, every job of the caller is reported.  An ID that is not among the caller's jobs gives an empty list, not an error.

launch(Dispatchers.IO) {
    val result : KnowledgeBaseCreatingStatusArrayWrapper = webService.getKnowledgeBaseCreatingStatus(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getKnowledgeBaseSourceSummary"></a>
# **getKnowledgeBaseSourceSummary**
> KnowledgeBaseSourceSummaryWrapper getKnowledgeBaseSourceSummary (kotlin.Int id)

Returns what a knowledge base made from a room would take and what it would leave out.  Requires `security.CreateKnowledgeBase` of the room to be true for the caller. Other callers get 403.  The call is read-only. Call it before `POST api/2.0/files/rooms/{id}/knowledgebase`.  It counts the files at every depth of the room.  Files in the form filling folders of a Form filling room or a Virtual Data Room are left out.  Each skipped file is counted under one reason.  A file the caller cannot read is neither counted nor listed.  If the caller may not copy or download files of the room, every readable file counts as `noAccess`.  The call reads no more than 2000 files of the room, for no more than 20 seconds.  If it stops before the last file, `complete` is false and the counts cover only the files it looked at.  The `files` list names at most 1000 of the counted files, those with the lowest IDs.  The numbers describe the room at the moment of the call. The job counts again when it copies.  It also returns 403 if AI features are turned off on the portal.  If no room has this id, the call returns 404.  It returns 402 if the tariff of the portal is restricted.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-knowledge-base-source-summary/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. | |

### Return type

[**KnowledgeBaseSourceSummaryWrapper**](KnowledgeBaseSourceSummaryWrapper.md)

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
    val result : KnowledgeBaseSourceSummaryWrapper = webService.getKnowledgeBaseSourceSummary(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getProjectModel"></a>
# **getProjectModel**
> AiProjectModelWrapper getProjectModel (kotlin.Int id)

Returns the AI model selected for the chat of an AI agent, as the ID of an AI model profile.  Requires read access to the agent. Other callers get 403.  The call is read-only and returns only the agent's own choice.  If `profileId` is null, the chat uses the portal-wide model, which this call does not return.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To change the model, use `PUT api/2.0/files/rooms/{id}/model`.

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

Returns the skill sets and knowledge bases linked to an AI agent as its sources.  Requires read access to the agent. Other callers get 403.  The call is read-only and returns the two kinds of rooms in separate lists.  Both lists are empty when nothing is linked.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To link sources, use `POST api/2.0/files/rooms/{id}/sources`.  To unlink them, use `DELETE api/2.0/files/rooms/{id}/sources`.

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

Returns the AI agents that use a knowledge base or skill set as a source, one page at a time.  Requires read access to the room. Other callers get 403.  The call is read-only.  It lists only the agents the caller created or is a member of, for a DocSpace admin too.  So the list can be shorter than `linkedProjectsCount` of the room, which counts every agent.  The call sorts the agents by title.  The total in the answer counts the listed agents of all pages.  A room that no listed agent uses gives an empty list.  An unknown ID or another kind of room, such as an AI agent, returns 404.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To see the sources of an agent, use `GET api/2.0/files/rooms/{id}/sources`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-projects/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the knowledge base or skill set. Take it from `GET api/2.0/files/rooms` with `searchArea=AiHub`. | |
| **count** | **kotlin.Int**| The size of the page: the maximum number of agents to return. | [optional] |
| **startIndex** | **kotlin.Int**| The number of agents to skip from the start of the list sorted by title. | [optional] |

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
val id : kotlin.Int = 17001 // kotlin.Int | ID of the knowledge base or skill set. Take it from `GET api/2.0/files/rooms` with `searchArea=AiHub`.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page: the maximum number of agents to return.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of agents to skip from the start of the list sorted by title.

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

Returns the skills of a skill set, or of the skill sets linked to an AI agent.  Requires read access to the room or the agent. Other callers get 403.  The call is read-only.  For an agent, it lists the linked skill sets but no knowledge bases.  It sorts the rooms by title, then by ID.  It sorts the skills of a room by file name, then by `id`.  The call lists a room without skills with an empty `skills` list.  An agent without linked skill sets gives an empty `rooms` list.  An unknown ID or another kind of room, such as a knowledge base, returns 404.  It also returns 403 if AI features are turned off on the portal.  To get the skills of several skill sets, use `GET api/2.0/files/rooms/skills`.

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

Returns the skills of several skill sets.  Any signed-in user can call it.  The call is read-only.  It returns only the skill sets that the caller can read.  It leaves out unknown IDs and other kinds of rooms without an error.  Each room appears once, even if its ID repeats.  A room without skills has an empty `skills` list.  The call returns 400 if `roomIds` is empty or has more than 20 items.  It returns 403 if AI features are turned off on the portal.  To get the skills of one room or of an AI agent, use `GET api/2.0/files/rooms/{id}/skills`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-skills/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **roomIds** | [**kotlin.collections.Set&lt;kotlin.Int&gt;**](kotlin.Int.md)| IDs of the skill sets, one `roomIds` query item per room; 1 to 20 items. | [optional] |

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
val roomIds : kotlin.collections.Set<kotlin.Int> = [17001,17002] // kotlin.collections.Set<kotlin.Int> | IDs of the skill sets, one `roomIds` query item per room; 1 to 20 items.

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

Returns the artifacts of a thread of an AI agent, one page at a time.  They are the files that the chat tools created in the thread.  Requires read access to the agent. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no artifacts yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI agent or thread.  A thread of another user also returns 404, even to the agent owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the user sent with the messages of the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/attachments`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-artifacts/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms. | |
| **threadId** | **java.util.UUID**| ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID. | |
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
val id : kotlin.Int = 18432 // kotlin.Int | ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms.
val threadId : java.util.UUID = 0198c3f4-6a2e-7c41-9b8d-2f5e7a1c3d90 // java.util.UUID | ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID.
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

Returns the attachments of a thread of an AI agent, one page at a time.  They are the files that the user sent with the messages of the thread.  Requires read access to the agent. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no attachments yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI agent or thread.  A thread of another user also returns 404, even to the agent owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the chat tools created in the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/artifacts`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-attachments/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms. | |
| **threadId** | **java.util.UUID**| ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID. | |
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
val id : kotlin.Int = 18432 // kotlin.Int | ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms.
val threadId : java.util.UUID = 0198c3f4-6a2e-7c41-9b8d-2f5e7a1c3d90 // java.util.UUID | ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID.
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

Links skill sets and knowledge bases to an AI agent as its sources.  Every agent member then gets read access to these rooms.  A member with a higher role in a room keeps that role.  Requires the right to manage the agent. Other callers get 403, including members with read access only.  Each listed room must be a skill set or knowledge base the caller can read.  Read access that comes only from a membership of another agent does not count.  If any room fails this check, the call returns 400 and links nothing.  The call changes data and skips rooms that are already linked.  So you can repeat it with the same body.  It returns 400 if `roomIds` is empty or too long.  It also returns 400 if the agent would hold more than 20 rooms of one kind.  If the ID is not an AI agent, the call returns 404.  AI features turned off on the portal also return 403.  To see the linked sources, use `GET api/2.0/files/rooms/{id}/sources`.  Raises the `agent.updated` webhook for the AI agent, only when the call links a new source.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/link-project-sources/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the agent. | |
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
val id : kotlin.Int = 1 // kotlin.Int | ID of the agent.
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

Selects the AI model that answers in the chat of an AI agent.  The new choice replaces the previous one for every agent member.  Requires the right to manage the agent. Other callers get 403, including members with read access only.  The call changes data, and a repeated call with the same body changes nothing.  No call clears the selection and returns the agent to the portal-wide model.  The call returns 400 for an invalid body or an unknown `profileId`.  It also returns 400 if the profile serves only other tasks, such as image generation.  If the ID is not an AI agent, the call returns 404.  AI features turned off on the portal also return 403.  Raises the `agent.updated` webhook for the AI agent, only when the call selects another model.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-project-model/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the agent. | |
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
val id : kotlin.Int = 1 // kotlin.Int | ID of the agent.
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

Unlinks skill sets and knowledge bases from an AI agent.  Agent members then lose the read access that the link gave them.  The rooms themselves do not change.  Requires the right to manage the agent. Other callers get 403, even a manager of the listed rooms.  The call does not check rights on the rooms.  The call changes data and ignores IDs that are not linked to the agent.  So you can repeat it with the same body.  The call returns 400 if `roomIds` is empty or too long.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To see the linked sources, use `GET api/2.0/files/rooms/{id}/sources`.  Raises the `agent.updated` webhook for the AI agent, only when the call unlinks a linked source.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-project-sources/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| ID of the agent. | |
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
val id : kotlin.Int = 1 // kotlin.Int | ID of the agent.
val unlinkAiProjectSourcesRequest : UnlinkAiProjectSourcesRequest =  // UnlinkAiProjectSourcesRequest | The rooms to unlink.

launch(Dispatchers.IO) {
    webService.unlinkProjectSources(id, unlinkAiProjectSourcesRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

