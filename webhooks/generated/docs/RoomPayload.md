
# RoomPayload

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | [**onlyoffice.docspace.webhooks.sdk.EntryId**](onlyoffice.docspace.webhooks.sdk.EntryId.md) |  |  [optional] |
| **parentId** | [**onlyoffice.docspace.webhooks.sdk.EntryId**](onlyoffice.docspace.webhooks.sdk.EntryId.md) |  |  [optional] |
| **rootFolderId** | [**onlyoffice.docspace.webhooks.sdk.EntryId**](onlyoffice.docspace.webhooks.sdk.EntryId.md) |  |  [optional] |
| **title** | **kotlin.String** | The name of the entry as shown in the portal; for a file it includes the extension. |  [optional] |
| **fileEntryType** | **kotlin.Int** | Tells a folder or room payload (1) from a file payload (2), so a receiver can pick the schema to read the rest of the object with. Flags of &#x60;FileEntryType&#x60;: 1 &#x3D; Folder, 2 &#x3D; File. |  [optional] |
| **created** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | When the entry was created, in UTC. |  [optional] |
| **createdBy** | [**UserSummaryPayload**](UserSummaryPayload.md) |  |  [optional] |
| **updated** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | When the entry was last changed, in UTC; equal to &#x60;created&#x60; for an entry that has not changed since. |  [optional] |
| **updatedBy** | [**UserSummaryPayload**](UserSummaryPayload.md) |  |  [optional] |
| **rootFolderType** | **kotlin.Int** | The kind of top-level section the entry sits in, such as My documents, Rooms, Archive or Trash. Values of &#x60;FolderType&#x60;: 0 &#x3D; DEFAULT, 1 &#x3D; COMMON, 2 &#x3D; BUNCH, 3 &#x3D; TRASH, 5 &#x3D; USER, 6 &#x3D; SHARE, 8 &#x3D; Projects, 10 &#x3D; Favorites, 11 &#x3D; Recent, 12 &#x3D; Templates, 13 &#x3D; Privacy, 14 &#x3D; VirtualRooms, 15 &#x3D; FillingFormsRoom, 16 &#x3D; EditingRoom, 19 &#x3D; CustomRoom, 20 &#x3D; Archive, 21 &#x3D; ThirdpartyBackup, 22 &#x3D; PublicRoom, 25 &#x3D; ReadyFormFolder, 26 &#x3D; InProcessFormFolder, 27 &#x3D; FormFillingFolderDone, 28 &#x3D; FormFillingFolderInProgress, 29 &#x3D; VirtualDataRoom, 30 &#x3D; RoomTemplates, 31 &#x3D; AiRoom, 32 &#x3D; Knowledge, 33 &#x3D; ChatOutputs, 34 &#x3D; AiAgents, 35 &#x3D; DefaultTemplates, 36 &#x3D; Forms, 37 &#x3D; Ai, 38 &#x3D; InstructionsRoom, 39 &#x3D; KnowledgeRoom, 40 &#x3D; AiProjectRoom, 41 &#x3D; AiHub, 42 &#x3D; PrivateRooms. |  [optional] |
| **parentRoomType** | **kotlin.Int** | The type of the room the entry is inside, at any depth; absent for an entry outside rooms. Values of &#x60;FolderType&#x60;: 0 &#x3D; DEFAULT, 1 &#x3D; COMMON, 2 &#x3D; BUNCH, 3 &#x3D; TRASH, 5 &#x3D; USER, 6 &#x3D; SHARE, 8 &#x3D; Projects, 10 &#x3D; Favorites, 11 &#x3D; Recent, 12 &#x3D; Templates, 13 &#x3D; Privacy, 14 &#x3D; VirtualRooms, 15 &#x3D; FillingFormsRoom, 16 &#x3D; EditingRoom, 19 &#x3D; CustomRoom, 20 &#x3D; Archive, 21 &#x3D; ThirdpartyBackup, 22 &#x3D; PublicRoom, 25 &#x3D; ReadyFormFolder, 26 &#x3D; InProcessFormFolder, 27 &#x3D; FormFillingFolderDone, 28 &#x3D; FormFillingFolderInProgress, 29 &#x3D; VirtualDataRoom, 30 &#x3D; RoomTemplates, 31 &#x3D; AiRoom, 32 &#x3D; Knowledge, 33 &#x3D; ChatOutputs, 34 &#x3D; AiAgents, 35 &#x3D; DefaultTemplates, 36 &#x3D; Forms, 37 &#x3D; Ai, 38 &#x3D; InstructionsRoom, 39 &#x3D; KnowledgeRoom, 40 &#x3D; AiProjectRoom, 41 &#x3D; AiHub, 42 &#x3D; PrivateRooms. |  [optional] |
| **originId** | [**onlyoffice.docspace.webhooks.sdk.EntryId**](onlyoffice.docspace.webhooks.sdk.EntryId.md) |  |  [optional] |
| **originRoomId** | [**onlyoffice.docspace.webhooks.sdk.EntryId**](onlyoffice.docspace.webhooks.sdk.EntryId.md) |  |  [optional] |
| **originTitle** | **kotlin.String** | For an entry in the trash, the name of the folder it was deleted from. |  [optional] |
| **originRoomTitle** | **kotlin.String** | For an entry in the trash, the name of the room it was deleted from. |  [optional] |
| **providerItem** | **kotlin.Boolean** | True when the entry lives in a connected third-party storage; absent for the portal&#39;s own storage. |  [optional] |
| **providerKey** | **kotlin.String** | The connected third-party storage the entry lives in; absent for the portal&#39;s own storage. |  [optional] |
| **providerId** | **kotlin.Int** | The ID of the third-party storage connection the entry comes through; absent for the portal&#39;s own storage. |  [optional] |
| **order** | **kotlin.Int** | The position of the entry in a room with indexing turned on; meaningful only inside such a room. |  [optional] |
| **roomType** | **kotlin.Int** | The kind of room, which decides what the room is for and which roles it offers. Values of &#x60;RoomType&#x60;: 1 &#x3D; FillingFormsRoom, 2 &#x3D; EditingRoom, 5 &#x3D; CustomRoom, 6 &#x3D; PublicRoom, 8 &#x3D; VirtualDataRoom, 9 &#x3D; AiRoom, 10 &#x3D; InstructionsRoom, 11 &#x3D; KnowledgeRoom, 12 &#x3D; AiProjectRoom. |  [optional] |
| **type** | **kotlin.Int** | The same kind of room as &#x60;roomType&#x60;, in the numbering the portal uses for folders. Values of &#x60;FolderType&#x60;: 0 &#x3D; DEFAULT, 1 &#x3D; COMMON, 2 &#x3D; BUNCH, 3 &#x3D; TRASH, 5 &#x3D; USER, 6 &#x3D; SHARE, 8 &#x3D; Projects, 10 &#x3D; Favorites, 11 &#x3D; Recent, 12 &#x3D; Templates, 13 &#x3D; Privacy, 14 &#x3D; VirtualRooms, 15 &#x3D; FillingFormsRoom, 16 &#x3D; EditingRoom, 19 &#x3D; CustomRoom, 20 &#x3D; Archive, 21 &#x3D; ThirdpartyBackup, 22 &#x3D; PublicRoom, 25 &#x3D; ReadyFormFolder, 26 &#x3D; InProcessFormFolder, 27 &#x3D; FormFillingFolderDone, 28 &#x3D; FormFillingFolderInProgress, 29 &#x3D; VirtualDataRoom, 30 &#x3D; RoomTemplates, 31 &#x3D; AiRoom, 32 &#x3D; Knowledge, 33 &#x3D; ChatOutputs, 34 &#x3D; AiAgents, 35 &#x3D; DefaultTemplates, 36 &#x3D; Forms, 37 &#x3D; Ai, 38 &#x3D; InstructionsRoom, 39 &#x3D; KnowledgeRoom, 40 &#x3D; AiProjectRoom, 41 &#x3D; AiHub, 42 &#x3D; PrivateRooms. |  [optional] |
| **filesCount** | **kotlin.Int** | The number of files the room directly contains. |  [optional] |
| **foldersCount** | **kotlin.Int** | The number of folders the room directly contains. |  [optional] |
| **&#x60;private&#x60;** | **kotlin.Boolean** | True for a private room, whose files are end-to-end encrypted. |  [optional] |
| **indexing** | **kotlin.Boolean** | True when the room numbers its files and folders in a fixed order; &#x60;order&#x60; on each entry is that number. |  [optional] |
| **denyDownload** | **kotlin.Boolean** | True when downloading, copying and printing the room&#39;s files is restricted for those who may only view them. |  [optional] |
| **quotaLimit** | **kotlin.Long** | The room&#39;s own quota in bytes, -1 for an explicit \&quot;no limit\&quot;. Absent when the room has no quota of its own, so the portal&#39;s default room quota applies, if room quotas are on, and absent as well for a subscription whose creator the REST API would not show a room quota to: one who may neither edit the room nor create in it and is not its editor, or, for a room in the archive, may not delete it. Unlike &#x60;quotaLimit&#x60; of the REST API, it is the stored value whether or not room quotas are turned on and wherever the room lies, the archive included, and it carries no default quota. |  [optional] |
| **usedSpace** | **kotlin.Long** | The space used by the room in bytes. Absent for an AI project when the subscription&#39;s creator may not edit it, as the REST API hides it from them: the files of a project belong to the members who added them. |  [optional] |
| **color** | **kotlin.String** | The background colour of the room icon, as a hex RGB code. |  [optional] |
| **cover** | **kotlin.String** | The name of the cover picture chosen for the room icon; absent when none is chosen. |  [optional] |



