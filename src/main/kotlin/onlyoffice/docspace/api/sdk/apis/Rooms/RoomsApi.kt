 /*
 * (c) Copyright Ascensio System SIA 2026
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package onlyoffice.docspace.api.sdk.apis.Rooms

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ArchiveRoomRequest
import onlyoffice.docspace.api.sdk.models.BatchTagsRequestDto
import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.CoverRequestDto
import onlyoffice.docspace.api.sdk.models.CoversResultArrayWrapper
import onlyoffice.docspace.api.sdk.models.CreateRoomFromTemplateDto
import onlyoffice.docspace.api.sdk.models.CreateRoomRequestDto
import onlyoffice.docspace.api.sdk.models.CreateTagRequestDto
import onlyoffice.docspace.api.sdk.models.CreateThirdPartyRoomRequest
import onlyoffice.docspace.api.sdk.models.DeleteRoomRequest
import onlyoffice.docspace.api.sdk.models.DocumentBuilderTaskWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.ExternalDbSyncTaskWrapper
import onlyoffice.docspace.api.sdk.models.FileOperationWrapper
import onlyoffice.docspace.api.sdk.models.FileShareArrayWrapper
import onlyoffice.docspace.api.sdk.models.FileShareWrapper
import onlyoffice.docspace.api.sdk.models.FilterType
import onlyoffice.docspace.api.sdk.models.FolderContentWrapper
import onlyoffice.docspace.api.sdk.models.FolderWrapper
import onlyoffice.docspace.api.sdk.models.LinkType
import onlyoffice.docspace.api.sdk.models.LogoRequest
import onlyoffice.docspace.api.sdk.models.NewItemsFileEntryBaseArrayWrapper
import onlyoffice.docspace.api.sdk.models.NewItemsRoomNewItemsArrayWrapper
import onlyoffice.docspace.api.sdk.models.ProviderFilter
import onlyoffice.docspace.api.sdk.models.QuotaFilter
import onlyoffice.docspace.api.sdk.models.RoomFromTemplateStatusWrapper
import onlyoffice.docspace.api.sdk.models.RoomInvitationRequest
import onlyoffice.docspace.api.sdk.models.RoomLinkRequest
import onlyoffice.docspace.api.sdk.models.RoomPrivacyFilter
import onlyoffice.docspace.api.sdk.models.RoomSecurityWrapper
import onlyoffice.docspace.api.sdk.models.RoomTemplateDto
import onlyoffice.docspace.api.sdk.models.RoomTemplateStatusWrapper
import onlyoffice.docspace.api.sdk.models.RoomType
import onlyoffice.docspace.api.sdk.models.RoomsMetadataSearchRequestDto
import onlyoffice.docspace.api.sdk.models.SearchArea
import onlyoffice.docspace.api.sdk.models.SetPublicDto
import onlyoffice.docspace.api.sdk.models.ShareFilterType
import onlyoffice.docspace.api.sdk.models.SortOrder
import onlyoffice.docspace.api.sdk.models.StorageFilter
import onlyoffice.docspace.api.sdk.models.StringArrayWrapper
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyFolderWrapper
import onlyoffice.docspace.api.sdk.models.UpdateRoomRequest
import onlyoffice.docspace.api.sdk.models.UpdateTagRequestDto
import onlyoffice.docspace.api.sdk.models.UploadResultWrapper
import onlyoffice.docspace.api.sdk.models.UserInvitation

import okhttp3.MultipartBody

interface RoomsApi {
    /**
     * PUT api/2.0/files/rooms/{id}/tags
     * Attach tags to a room
     * Adds tags to a room and returns the room with all its tags. All rooms of the portal share one set of tags. The  call creates each name that the portal does not have yet. Requires the room manager role in the room, or a  DocSpace admin. Other callers get 403. An archived room also returns 403. The call changes data, and you can  repeat it with the same body. It keeps the tags that the room already has. An empty list changes nothing. A  tag has no ID, so the call finds it by name. To list the existing names, use `GET api/2.0/files/tags`. The  call returns 400 for a null, blank, or too long name. If the room does not exist, the call returns 404. To  remove tags from a room, use `DELETE api/2.0/files/rooms/{id}/tags`. The tags then stay in the portal.
     * Responses:
     *  - 200: The room with its tag set after the change
     *  - 400: The request body cannot be read or has no `names`, a name is null, blank or longer than 255 characters, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not edit this room, or the room is archived
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for addRoomTags Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-room-tags/
     *
     *
     * @param id The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param batchTagsRequestDto The names to attach or to detach. (optional)
     * @return [FolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/tags")
    suspend fun addRoomTags(@Path("id") id: kotlin.Int, @Body batchTagsRequestDto: BatchTagsRequestDto? = null): Response<FolderWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/tags
     * Attach tags to a room (third-party storage)
     * Adds tags to a room and returns the room with all its tags. All rooms of the portal share one set of tags. The  call creates each name that the portal does not have yet. Requires the room manager role in the room, or a  DocSpace admin. Other callers get 403. An archived room also returns 403. The call changes data, and you can  repeat it with the same body. It keeps the tags that the room already has. An empty list changes nothing. A  tag has no ID, so the call finds it by name. To list the existing names, use `GET api/2.0/files/tags`. The  call returns 400 for a null, blank, or too long name. If the room does not exist, the call returns 404. To  remove tags from a room, use `DELETE api/2.0/files/rooms/{id}/tags`. The tags then stay in the portal.
     * Responses:
     *  - 200: The room with its tag set after the change
     *  - 400: The request body cannot be read or has no `names`, a name is null, blank or longer than 255 characters, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not edit this room, or the room is archived
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for addRoomTags Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-room-tags/
     *
     *
     * @param id The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param batchTagsRequestDto The names to attach or to detach. (optional)
     * @return [ThirdPartyFolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/tags")
    suspend fun addRoomTags(@Path("id") id: kotlin.String, @Body batchTagsRequestDto: BatchTagsRequestDto? = null): Response<ThirdPartyFolderWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/archive
     * Archive a room
     * Starts a background job that moves a room to the Archive section, and returns the job record. Members can still  read an archived room. Only deleting or unarchiving the room changes it. No one can create, rename, or edit  files in it, or change its settings, tags, logo, or links. Requires the room manager role in the room. Other  callers get 403. A DocSpace admin without an invitation also gets 403. The call queues work. Repeat `GET  api/2.0/files/fileops` until `finished` is true. You can repeat the call on an archived room. The `deleteAfter`  field sets only how long the finished record stays. A room of the AI hub section cannot be archived and returns  403. To remove one, use `DELETE api/2.0/files/rooms/{id}`. A folder that is not a room also returns 403.  A room with a file that is locked or being edited also returns 403. If the room does not exist or is a room  template, the call returns 404. If a string `id` points to a storage account that is not connected, the call  returns 400. To restore the room, use `PUT api/2.0/files/rooms/{id}/unarchive`.  Raises the `room.archived` webhook once the queued operation moves the room to the archive, for an AI agent as well.
     * Responses:
     *  - 200: The queued archive operation to poll
     *  - 400: The request body cannot be read, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read or archive this room, the id names a folder that is not a room, the room is in the AI hub section, whose rooms are never archived, or a file in the room is locked or being edited
     *  - 404: The room does not exist or is a room template, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for archiveRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/archive-room/
     *
     *
     * @param id The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param archiveRoomRequest The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request. (optional)
     * @return [FileOperationWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/archive")
    suspend fun archiveRoom(@Path("id") id: kotlin.Int, @Body archiveRoomRequest: ArchiveRoomRequest? = null): Response<FileOperationWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/archive
     * Archive a room (third-party storage)
     * Starts a background job that moves a room to the Archive section, and returns the job record. Members can still  read an archived room. Only deleting or unarchiving the room changes it. No one can create, rename, or edit  files in it, or change its settings, tags, logo, or links. Requires the room manager role in the room. Other  callers get 403. A DocSpace admin without an invitation also gets 403. The call queues work. Repeat `GET  api/2.0/files/fileops` until `finished` is true. You can repeat the call on an archived room. The `deleteAfter`  field sets only how long the finished record stays. A room of the AI hub section cannot be archived and returns  403. To remove one, use `DELETE api/2.0/files/rooms/{id}`. A folder that is not a room also returns 403.  A room with a file that is locked or being edited also returns 403. If the room does not exist or is a room  template, the call returns 404. If a string `id` points to a storage account that is not connected, the call  returns 400. To restore the room, use `PUT api/2.0/files/rooms/{id}/unarchive`.  Raises the `room.archived` webhook once the queued operation moves the room to the archive, for an AI agent as well.
     * Responses:
     *  - 200: The queued archive operation to poll
     *  - 400: The request body cannot be read, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read or archive this room, the id names a folder that is not a room, the room is in the AI hub section, whose rooms are never archived, or a file in the room is locked or being edited
     *  - 404: The room does not exist or is a room template, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for archiveRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/archive-room/
     *
     *
     * @param id The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param archiveRoomRequest The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request. (optional)
     * @return [FileOperationWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/archive")
    suspend fun archiveRoom(@Path("id") id: kotlin.String, @Body archiveRoomRequest: ArchiveRoomRequest? = null): Response<FileOperationWrapper>

    /**
     * POST api/2.0/files/rooms/{id}/cover
     * Change the room cover
     * Changes the cover image and the background color of a room, and returns the room. You can send either field  alone. An empty `cover` removes the cover, and an empty `color` restores the default. An empty body changes  nothing. The room shows its cover only while it has no logo. A logo from `POST api/2.0/files/rooms/{id}/logo`  hides the cover but keeps it. Requires the room manager role in the room. Other callers get 403. An archived  room also returns 403. The call changes data, and you can repeat it with the same body. The cover stays after  archiving and unarchiving. The call returns 400 for an unknown `cover` or an invalid `color`. If the room does  not exist or was deleted, the call returns 404.  Raises the `room.updated` webhook when the color or the cover changes. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.
     * Responses:
     *  - 200: The room as it is after the cover change
     *  - 400: The request body cannot be read, `color` is not six hexadecimal digits, `cover` is not an identifier from the cover gallery, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not edit this room, or the room is archived
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeRoomCover Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-room-cover/
     *
     *
     * @param id The room to change, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param coverRequestDto The cover and the colour to apply. Either half may be sent on its own, and an empty object leaves the room as  it is.
     * @return [FolderWrapper]
     */
    @POST("api/2.0/files/rooms/{id}/cover")
    suspend fun changeRoomCover(@Path("id") id: kotlin.Int, @Body coverRequestDto: CoverRequestDto): Response<FolderWrapper>

    /**
     * POST api/2.0/files/rooms/{id}/cover
     * Change the room cover (third-party storage)
     * Changes the cover image and the background color of a room, and returns the room. You can send either field  alone. An empty `cover` removes the cover, and an empty `color` restores the default. An empty body changes  nothing. The room shows its cover only while it has no logo. A logo from `POST api/2.0/files/rooms/{id}/logo`  hides the cover but keeps it. Requires the room manager role in the room. Other callers get 403. An archived  room also returns 403. The call changes data, and you can repeat it with the same body. The cover stays after  archiving and unarchiving. The call returns 400 for an unknown `cover` or an invalid `color`. If the room does  not exist or was deleted, the call returns 404.  Raises the `room.updated` webhook when the color or the cover changes. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.
     * Responses:
     *  - 200: The room as it is after the cover change
     *  - 400: The request body cannot be read, `color` is not six hexadecimal digits, `cover` is not an identifier from the cover gallery, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not edit this room, or the room is archived
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeRoomCover Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-room-cover/
     *
     *
     * @param id The room to change, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param coverRequestDto The cover and the colour to apply. Either half may be sent on its own, and an empty object leaves the room as  it is.
     * @return [ThirdPartyFolderWrapper]
     */
    @POST("api/2.0/files/rooms/{id}/cover")
    suspend fun changeRoomCover(@Path("id") id: kotlin.String, @Body coverRequestDto: CoverRequestDto): Response<ThirdPartyFolderWrapper>

    /**
     * POST api/2.0/files/rooms
     * Create a room
     * Creates a room in the Rooms section and returns it. The call creates an Instructions room, a Knowledge room, or  an AI project in the AI rooms section instead. You cannot change `roomType` after this call. Requires a DocSpace  admin or a room admin. Other callers get 403. At the room limit or on a restricted tariff, a user or a guest  gets 402. It comes instead of the 403 for the user type, not of the other 403s. For AI rooms, the AI agent limit  applies instead. The call changes data. Do not repeat it. Each call creates another room. A repeat with the same  `logo` returns 404 but still creates a room. That room has no logo, tags, or primary external link. The call  adds the tag names that the portal does not have yet. A public room and a form filling room get a primary  external link. To invite members, use `PUT api/2.0/files/rooms/{id}/share` after this call. The call returns 400  if `title` is blank, `cover` is unknown, or `share` is not empty. It also returns 400 if `private` is set  together with `indexing`, a lifetime, or a watermark. A private public room, form filling room, or AI agent also  returns 400. Nothing is created then. A room of the AI rooms section also returns 400 with settings that do not  apply to its type. The call returns 402 if the portal reached the room limit of its plan. It also returns 402 if  the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. AI rooms count toward the AI  agent limit instead. A logo that does not fit into the storage quota also returns 402. The call returns 403 if  `quota` is set while room quotas are turned off, or is over the portal limit. For AI rooms, the AI agent quota  decides. It also returns 403 for a public room while the portal forbids external sharing. A private room also  returns 403 if the caller has no encryption keys. It also returns 403 while the end-to-end encrypted rooms app  is off. A Knowledge room returns 403 while vectorization is turned off. An AI project returns 403 while the  portal has no AI service and no AI provider. It also returns 403 while AI features are turned off. If  `logo.tmpFile` names no uploaded picture, or one already used, the call returns 404.  Raises the `room.created` webhook when `roomType` is not `AiRoom`, `AiProjectRoom`, `InstructionsRoom` or `KnowledgeRoom`. Raises the `agent.created` webhook instead when `roomType` is `AiRoom` or `AiProjectRoom`. Raises the `skillSet.created` webhook instead when `roomType` is `InstructionsRoom`. Raises the `knowledgeBase.created` webhook instead when `roomType` is `KnowledgeRoom`.
     * Responses:
     *  - 200: The created room with its id, type, settings, logo and tags
     *  - 400: The request body cannot be read or has no `title` or `roomType`, `private` is set together with `indexing`, an enabled `lifetime` or an enabled `watermark`, or for a public room, a form filling room or an AI agent, `title` is blank or longer than 170 characters, `roomType` is not a known room type, `color` is not six hexadecimal digits, `cover` is longer than 50 characters or not a known cover, `share` is not empty, `lifetime` has an unknown `period` or a `value` outside 1-999, the `watermark` text is longer than 255 characters, `logo` has no `tmpFile`, a position outside 0-1280, a size outside 1-1280 or a position outside the uploaded picture, or a tag name is empty
     *  - 402: The portal has reached the room limit of its pricing plan (for a room of the AI rooms section, the AI agent limit), its tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows, or the logo does not fit into the portal storage quota
     *  - 403: The caller is a user or a guest, `roomType` is a public room while the portal forbids external sharing, `private` is set while the caller has no encryption keys, the connected document server cannot work with encrypted files or the end-to-end encrypted rooms app is off, `quota` is set while the storage quota for rooms (for a room of the AI rooms section, for AI agents) is turned off or exceeds the portal storage limit, `roomType` is a Knowledge room while vectorization is turned off, `roomType` is an AI project while the portal has no AI service and no AI provider or while AI features are turned off, or `logo.tmpFile` is not a picture the caller uploaded
     *  - 404: `logo.tmpFile` names no uploaded picture, or one already used
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room/
     *
     *
     * @param createRoomRequestDto  (optional)
     * @return [FolderWrapper]
     */
    @POST("api/2.0/files/rooms")
    suspend fun createRoom(@Body createRoomRequestDto: CreateRoomRequestDto? = null): Response<FolderWrapper>

    /**
     * POST api/2.0/files/rooms/fromtemplate
     * Create a room from the template
     * Starts a job that creates a room in the Rooms section from a room template. Requires read access to the template  and the right to create rooms. Other callers get 403. A user or a guest cannot create rooms. The call queues  work and returns the progress record of the job. The room does not exist yet when the response arrives. Repeat  `GET api/2.0/files/rooms/fromtemplate/status` until `isCompleted` is true. Then take `roomId` from it. A  non-empty `error` means that the job failed. The job fails if the template is a public room while the portal  forbids external sharing. It also fails if the portal reached the room limit of its plan. The same holds if the  tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The portal keeps one job record per  account. Starting a new job deletes the record of a finished one. Wait for the running job to end before you  start the next one. Settings that the body leaves out come from the template. With `copyLogo`, the call ignores  `logo`. The call returns 400 if `title` is blank or `private` is true. No private room is made from a template.  It returns 403 if `quota` is set while the quota for this kind of room is turned off. If no room template has  the `templateId`, the call returns 404.  Raises the `room.created` webhook once the queued operation builds the room. Raises the `room.updated` webhook after it when `quota` is given. Raises the `agent.created` webhook instead for a room built from an AI agent template. Raises the `agent.updated` webhook instead for such a room with `quota`.
     * Responses:
     *  - 200: The progress record of the room creation job
     *  - 400: The request body cannot be read or has no `templateId` or `title`, `title` is blank or longer than 170 characters, `color` is longer than 6 or `cover` longer than 50 characters, `logo` has no `tmpFile`, a position outside 0-1280 or a size outside 1-1280, `lifetime` has an unknown `period` or a `value` outside 1-999, the `watermark` text is longer than 255 characters, or `private` is true
     *  - 403: The caller cannot read the template or is a user or a guest, or `quota` is set while the storage quota for rooms (for an AI agent template, for agents) is turned off
     *  - 404: No room template with `templateId` exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createRoomFromTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-from-template/
     *
     *
     * @param createRoomFromTemplateDto  (optional)
     * @return [RoomFromTemplateStatusWrapper]
     */
    @POST("api/2.0/files/rooms/fromtemplate")
    suspend fun createRoomFromTemplate(@Body createRoomFromTemplateDto: CreateRoomFromTemplateDto? = null): Response<RoomFromTemplateStatusWrapper>

    /**
     * POST api/2.0/files/rooms/{id}/logo
     * Set the room logo
     * Sets an uploaded image as the room logo, and returns the room with the URLs of four logo sizes. First,  upload the image with `POST api/2.0/files/logos`. Then pass the returned path in `tmpFile`. An empty `tmpFile`  changes nothing. Use `x`, `y`, `width`, and `height` to crop the image. A position without a size returns 400,  but a size without a position works. The logo hides the cover of the room. If you delete the logo, the room  shows the cover again. Requires the room manager role in the room. Other callers get 403. An archived room  also returns 403. The call changes data. The portal deletes the uploaded image after this call, so a repeated  call returns 404. A path that another account uploaded returns 403. The call returns 400 for a crop outside  the image or a value out of range. If the logo does not fit the portal storage quota, the call returns 402. If  the room does not exist, the call returns 404.  Raises the `room.updated` webhook when a logo is given in `tmpFile`. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.
     * Responses:
     *  - 200: The room with the addresses of its new logo
     *  - 400: The request body cannot be read or has no `tmpFile`, `x` or `y` is outside 0-1280, `width` or `height` is missing or outside 1-1280, the crop position lies outside the uploaded picture, or a third-party identifier refers to a storage account that is not connected
     *  - 402: The logo does not fit into the portal storage quota
     *  - 403: The caller may not edit this room, the room is archived, or `tmpFile` is not a picture the caller uploaded
     *  - 404: No room with this ID exists, `tmpFile` names no uploaded picture or one already used, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createRoomLogo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-logo/
     *
     *
     * @param id The room the logo is set on.
     * @param logoRequest The uploaded picture and the piece of it to use.
     * @return [FolderWrapper]
     */
    @POST("api/2.0/files/rooms/{id}/logo")
    suspend fun createRoomLogo(@Path("id") id: kotlin.Int, @Body logoRequest: LogoRequest): Response<FolderWrapper>

    /**
     * POST api/2.0/files/rooms/{id}/logo
     * Set the room logo (third-party storage)
     * Sets an uploaded image as the room logo, and returns the room with the URLs of four logo sizes. First,  upload the image with `POST api/2.0/files/logos`. Then pass the returned path in `tmpFile`. An empty `tmpFile`  changes nothing. Use `x`, `y`, `width`, and `height` to crop the image. A position without a size returns 400,  but a size without a position works. The logo hides the cover of the room. If you delete the logo, the room  shows the cover again. Requires the room manager role in the room. Other callers get 403. An archived room  also returns 403. The call changes data. The portal deletes the uploaded image after this call, so a repeated  call returns 404. A path that another account uploaded returns 403. The call returns 400 for a crop outside  the image or a value out of range. If the logo does not fit the portal storage quota, the call returns 402. If  the room does not exist, the call returns 404.  Raises the `room.updated` webhook when a logo is given in `tmpFile`. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.
     * Responses:
     *  - 200: The room with the addresses of its new logo
     *  - 400: The request body cannot be read or has no `tmpFile`, `x` or `y` is outside 0-1280, `width` or `height` is missing or outside 1-1280, the crop position lies outside the uploaded picture, or a third-party identifier refers to a storage account that is not connected
     *  - 402: The logo does not fit into the portal storage quota
     *  - 403: The caller may not edit this room, the room is archived, or `tmpFile` is not a picture the caller uploaded
     *  - 404: No room with this ID exists, `tmpFile` names no uploaded picture or one already used, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createRoomLogo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-logo/
     *
     *
     * @param id The room the logo is set on.
     * @param logoRequest The uploaded picture and the piece of it to use.
     * @return [ThirdPartyFolderWrapper]
     */
    @POST("api/2.0/files/rooms/{id}/logo")
    suspend fun createRoomLogo(@Path("id") id: kotlin.String, @Body logoRequest: LogoRequest): Response<ThirdPartyFolderWrapper>

    /**
     * POST api/2.0/files/tags
     * Create a room tag
     * Creates a custom room tag in the portal catalog and returns its name. The tag belongs to the portal, not to the  caller. Requires a DocSpace admin or a room admin. Other callers get 403. The call changes data. If a tag with  this name exists, the call returns that tag and creates nothing. So you can repeat it with the same body. Use  the returned name in the `tags` filter of `GET api/2.0/files/rooms` and in the room tag calls. To attach the  tag to a room, use `PUT api/2.0/files/rooms/{id}/tags`. That call also creates a missing tag. To read the  catalog, use `GET api/2.0/files/tags`. The call returns 400 if the name is missing, empty, has only spaces, or  is too long.
     * Responses:
     *  - 200: The name of the created tag, or of the tag that already carried this name
     *  - 400: The request body cannot be read or has no `name`, or the name is empty, blank or longer than 255 characters
     *  - 403: Only a room manager or a portal administrator can create tags
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createRoomTag Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-tag/
     *
     *
     * @param createTagRequestDto  (optional)
     * @return [StringWrapper]
     */
    @POST("api/2.0/files/tags")
    suspend fun createRoomTag(@Body createTagRequestDto: CreateTagRequestDto? = null): Response<StringWrapper>

    /**
     * POST api/2.0/files/roomtemplate
     * Create a room template
     * Starts a job that creates a room template from a room, and returns the job state. The portal saves the template  in the Templates section. The template takes the type, indexing, storage limit, lifetime, download, and  watermark settings of the room. The job copies the files and ordinary subfolders of the room, but not its  service subfolders. Requires room manager access to the source room. Other callers get 403, even a DocSpace  admin. The call queues work. Poll `GET api/2.0/files/roomtemplate/status` until `isCompleted` is true, then read  `templateId`. While a job of the caller runs, a repeated call starts nothing and returns its state. After the  job ends, a repeated call creates another template. If `public` is true, the call ignores `share` and `groups`  and shares the template with everyone. If `copyLogo` is true, the call ignores `logo`. If `roomId` is not a  room of the Rooms section, the call returns 404. The call returns 403 if the room is archived or private. It  also returns 403 if `quota` is set while room quotas are turned off. The call returns 400 if `roomId` is  missing, `title` is empty, or a value breaks its limits.  Raises the `room.created` webhook for the new template, once the queued operation builds it. Raises the `room.updated` webhook after it when `quota` is given. Raises the `agent.created` webhook instead for an AI agent template. Raises the `agent.updated` webhook instead for an AI agent template with `quota`.
     * Responses:
     *  - 200: The state of the template creation just queued: `isCompleted` is still false, so the job has to be polled for its result
     *  - 400: The request body cannot be read or has no `roomId`, `title` is empty or longer than 400 characters, `color` is longer than 6 or `cover` longer than 50 characters, or `logo` has no `tmpFile` or a position or size outside 0-1280
     *  - 403: The source room is archived or private, the caller cannot edit it, or `quota` is set while the storage quota for rooms (for an AI agent, for agents) is turned off
     *  - 404: No room with `roomId` exists in the Rooms section
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createRoomTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-template/
     *
     *
     * @param roomTemplateDto  (optional)
     * @return [RoomTemplateStatusWrapper]
     */
    @POST("api/2.0/files/roomtemplate")
    suspend fun createRoomTemplate(@Body roomTemplateDto: RoomTemplateDto? = null): Response<RoomTemplateStatusWrapper>

    /**
     * POST api/2.0/files/rooms/thirdparty/{id}
     * Create a third-party room
     * Creates a room in the Rooms section from a folder of a connected third-party storage account. The files of the  room stay in that storage. First, connect the storage account for rooms with `POST api/2.0/files/thirdparty`.  Requires a DocSpace admin or a room admin who connected this storage account. Other callers get 403. The call  changes data. One storage account backs only one room. So a repeated call returns 403. With `createAsNewFolder`,  the room is a new subfolder named after `title`. Otherwise the folder from the path becomes the room, and the  call ignores `tags` and `logo`. The call ignores `indexing` and `denyDownload` in both modes. A public room and  a form filling room get a primary external link. To read it, use `GET api/2.0/files/rooms/{id}/link`. The call  returns 400 if the storage account is not connected. It returns 402 if the portal reached the room limit of its  plan. It also returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. It  returns 403 if the storage account was not connected for rooms. It also returns 403 for a public room while the  portal forbids external sharing. A room type of the AI rooms section also returns 403. With `createAsNewFolder`,  a subfolder that cannot be created also returns 403. If a storage other than SharePoint is full, the call can  return 400 instead. The user has to free up space there first. If `id` is not a folder of a connected storage  account, the call returns 404.  Raises the `room.created` webhook when `roomType` is not `AiRoom`. Raises the `agent.created` webhook instead when `roomType` is `AiRoom`.
     * Responses:
     *  - 200: The room created out of the third-party folder, with string identifiers
     *  - 400: The request body cannot be read or has no `title` or `roomType`, `private` is set, which a third-party storage does not support, `roomType` is not a known room type, `logo` has no `tmpFile`, a position outside 0-1280 or a size outside 1-1280, or the identifier refers to a storage account that is not connected, or, with `createAsNewFolder`, the connected storage, other than SharePoint, has no free space left in its own account for the subfolder; free up space there and repeat the call
     *  - 402: The portal has reached the room limit of its pricing plan, or its tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows
     *  - 403: The caller is not the account that connected the storage or may not create rooms, the storage account was not connected for room storage or already backs a room, the room would be public while the portal forbids external sharing, or, with `createAsNewFolder`, the subfolder cannot be created, as when `title` is blank, `cover` is not a known cover, a tag name is empty or the logo cannot be applied
     *  - 404: `id` is not a folder of a connected third-party storage: a plain number, an identifier with a storage type the portal does not know, or a folder the storage does not have
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createRoomThirdParty Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-room-third-party/
     *
     *
     * @param id The identifier of the folder in the connected third-party storage that becomes the room, or receives it as a  subfolder. Folder identifiers of a connected account are strings and are returned by the folder listings of  that account.
     * @param createThirdPartyRoomRequest The settings of the room to be created out of the folder.
     * @return [ThirdPartyFolderWrapper]
     */
    @POST("api/2.0/files/rooms/thirdparty/{id}")
    suspend fun createRoomThirdParty(@Path("id") id: kotlin.String, @Body createThirdPartyRoomRequest: CreateThirdPartyRoomRequest): Response<ThirdPartyFolderWrapper>

    /**
     * DELETE api/2.0/files/tags
     * Delete the custom room tags
     * Deletes custom room tags from the portal catalog and removes them from every room. The rooms and their content  stay. Requires a DocSpace admin. Other callers get 403. A room admin can create tags but also gets 403 here. The  call cannot be undone. Creating the name again with `POST api/2.0/files/tags` restores the tag but not its  rooms. The call matches names, ignoring case on MySQL, and skips names that are not in the catalog. An empty  list changes nothing. So a success does not prove that a tag was deleted, and you can repeat the call. To check  a tag first, use `GET api/2.0/files/tags/{tagName}/haslinks`. The response has no body. To remove a tag from one  room only, use `DELETE api/2.0/files/rooms/{id}/tags`. The call returns 400 if `names` is missing, or a name is  empty, has only spaces, or is too long.
     * Responses:
     *  - 200: The tags were removed from the catalog and from every room
     *  - 400: The request body cannot be read or has no `names`, or a name is empty, blank or longer than 255 characters
     *  - 403: Only a portal administrator can delete tags
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteCustomTags Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-custom-tags/
     *
     *
     * @param batchTagsRequestDto  (optional)
     * @return [Unit]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/tags", hasBody = true)
    suspend fun deleteCustomTags(@Body batchTagsRequestDto: BatchTagsRequestDto? = null): Response<Unit>

    /**
     * DELETE api/2.0/files/rooms/{id}
     * Remove a room
     * Starts a background job that deletes a room with all its contents, and returns the job record. The job does  not move the room to Trash, so the deletion cannot be undone. An archived room is deleted the same way. Requires the right  to delete the room. Other callers get 403. The call checks the right before it queues the job. The job checks  it again, so read the `error` of the finished job. Repeat `GET api/2.0/files/fileops` until `finished` is  true. You can also read the record by its `id`. The portal keeps the record until you read it once after the  job ends. The job ignores `deleteAfter` in the body. If the room does not exist, the call returns 404. A repeat  after the job ends also returns 404. A repeat while the job runs queues a second job. If a string `id` points to  a storage account that is not connected, the call returns 400.  Raises the `room.deleted` webhook once the queued operation deletes the room. Raises the `agent.deleted` webhook instead when the room is an AI agent. Raises the `skillSet.deleted` webhook instead when the room is a skill set. Raises the `knowledgeBase.deleted` webhook instead when the room is a knowledge base.
     * Responses:
     *  - 200: The queued delete operation to poll
     *  - 400: The request body cannot be read, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not delete this room
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room/
     *
     *
     * @param id The room to delete, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param deleteRoomRequest The body of the request. It is required even though the deletion does not depend on what it holds.
     * @return [FileOperationWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/rooms/{id}", hasBody = true)
    suspend fun deleteRoom(@Path("id") id: kotlin.Int, @Body deleteRoomRequest: DeleteRoomRequest): Response<FileOperationWrapper>

    /**
     * DELETE api/2.0/files/rooms/{id}
     * Remove a room (third-party storage)
     * Starts a background job that deletes a room with all its contents, and returns the job record. The job does  not move the room to Trash, so the deletion cannot be undone. An archived room is deleted the same way. Requires the right  to delete the room. Other callers get 403. The call checks the right before it queues the job. The job checks  it again, so read the `error` of the finished job. Repeat `GET api/2.0/files/fileops` until `finished` is  true. You can also read the record by its `id`. The portal keeps the record until you read it once after the  job ends. The job ignores `deleteAfter` in the body. If the room does not exist, the call returns 404. A repeat  after the job ends also returns 404. A repeat while the job runs queues a second job. If a string `id` points to  a storage account that is not connected, the call returns 400.  Raises the `room.deleted` webhook once the queued operation deletes the room. Raises the `agent.deleted` webhook instead when the room is an AI agent. Raises the `skillSet.deleted` webhook instead when the room is a skill set. Raises the `knowledgeBase.deleted` webhook instead when the room is a knowledge base.
     * Responses:
     *  - 200: The queued delete operation to poll
     *  - 400: The request body cannot be read, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not delete this room
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room/
     *
     *
     * @param id The room to delete, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param deleteRoomRequest The body of the request. It is required even though the deletion does not depend on what it holds.
     * @return [FileOperationWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/rooms/{id}", hasBody = true)
    suspend fun deleteRoom(@Path("id") id: kotlin.String, @Body deleteRoomRequest: DeleteRoomRequest): Response<FileOperationWrapper>

    /**
     * DELETE api/2.0/files/rooms/{id}/logo
     * Remove a room logo
     * Deletes the logo of a room and returns the room with empty logo URLs. The room then shows its cover and color  again. To change the cover, use `POST api/2.0/files/rooms/{id}/cover`. The call changes nothing else in the  room. Requires the room manager role in the room. Other callers get 403. An editor of the room also gets 403.  An archived room also returns 403. The call changes data, and you can repeat it. A room without a logo  returns 200. If the room does not exist or was deleted, the call returns 404. If a string `id` points to a  storage account that is not connected, the call returns 400. To set a new logo, use  `POST api/2.0/files/logos`, then `POST api/2.0/files/rooms/{id}/logo`.  Raises the `room.updated` webhook when the room had a logo. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.
     * Responses:
     *  - 200: The room with its logo removed
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The room has a logo and the caller may not edit it, or the room is archived
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteRoomLogo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-logo/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [FolderWrapper]
     */
    @DELETE("api/2.0/files/rooms/{id}/logo")
    suspend fun deleteRoomLogo(@Path("id") id: kotlin.Int): Response<FolderWrapper>

    /**
     * DELETE api/2.0/files/rooms/{id}/logo
     * Remove a room logo (third-party storage)
     * Deletes the logo of a room and returns the room with empty logo URLs. The room then shows its cover and color  again. To change the cover, use `POST api/2.0/files/rooms/{id}/cover`. The call changes nothing else in the  room. Requires the room manager role in the room. Other callers get 403. An editor of the room also gets 403.  An archived room also returns 403. The call changes data, and you can repeat it. A room without a logo  returns 200. If the room does not exist or was deleted, the call returns 404. If a string `id` points to a  storage account that is not connected, the call returns 400. To set a new logo, use  `POST api/2.0/files/logos`, then `POST api/2.0/files/rooms/{id}/logo`.  Raises the `room.updated` webhook when the room had a logo. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base.
     * Responses:
     *  - 200: The room with its logo removed
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The room has a logo and the caller may not edit it, or the room is archived
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteRoomLogo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-logo/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [ThirdPartyFolderWrapper]
     */
    @DELETE("api/2.0/files/rooms/{id}/logo")
    suspend fun deleteRoomLogo(@Path("id") id: kotlin.String): Response<ThirdPartyFolderWrapper>

    /**
     * DELETE api/2.0/files/rooms/{id}/tags
     * Detach tags from a room
     * Removes tags from a room and returns the room with its other tags. The tags stay in the portal and on other  rooms, even a tag that has no rooms left. To delete a tag from the portal, use `DELETE api/2.0/files/tags`.  Requires the room manager role in the room, or a DocSpace admin. Other callers get 403. An archived room also  returns 403. The call changes data, and you can repeat it with the same body. It skips names that the portal  or the room does not have. So check the returned tags to see what changed. An empty list changes nothing. The  call returns 400 for a null, blank, or too long name. If the room does not exist, the call returns 404.
     * Responses:
     *  - 200: The room with its tag set after the change
     *  - 400: The request body cannot be read or has no `names`, a name is null, blank or longer than 255 characters, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not edit this room, or the room is archived
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteRoomTags Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-tags/
     *
     *
     * @param id The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param batchTagsRequestDto The names to attach or to detach. (optional)
     * @return [FolderWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/rooms/{id}/tags", hasBody = true)
    suspend fun deleteRoomTags(@Path("id") id: kotlin.Int, @Body batchTagsRequestDto: BatchTagsRequestDto? = null): Response<FolderWrapper>

    /**
     * DELETE api/2.0/files/rooms/{id}/tags
     * Detach tags from a room (third-party storage)
     * Removes tags from a room and returns the room with its other tags. The tags stay in the portal and on other  rooms, even a tag that has no rooms left. To delete a tag from the portal, use `DELETE api/2.0/files/tags`.  Requires the room manager role in the room, or a DocSpace admin. Other callers get 403. An archived room also  returns 403. The call changes data, and you can repeat it with the same body. It skips names that the portal  or the room does not have. So check the returned tags to see what changed. An empty list changes nothing. The  call returns 400 for a null, blank, or too long name. If the room does not exist, the call returns 404.
     * Responses:
     *  - 200: The room with its tag set after the change
     *  - 400: The request body cannot be read or has no `names`, a name is null, blank or longer than 255 characters, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not edit this room, or the room is archived
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteRoomTags Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-tags/
     *
     *
     * @param id The room whose tags are changed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param batchTagsRequestDto The names to attach or to detach. (optional)
     * @return [ThirdPartyFolderWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/rooms/{id}/tags", hasBody = true)
    suspend fun deleteRoomTags(@Path("id") id: kotlin.String, @Body batchTagsRequestDto: BatchTagsRequestDto? = null): Response<ThirdPartyFolderWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/externaldbsync
     * Get external DB sync status
     * Returns the record of the job that exports form data of a form filling room to the external database. Requires  editing access to a form filling room. Other callers get 403. Any other room also returns 403. The call is  read-only. This is the call to poll after `POST api/2.0/files/rooms/{id}/externaldbsync`. Repeat it until  `isCompleted` is true. Then read the result of each form in `forms`. The body is empty if the room has no job.  The record belongs to the room, so every member with editing access sees the same job. If the room does not  exist, the call returns 404.
     * Responses:
     *  - 200: The synchronization job record, or an empty body when the room has no job
     *  - 403: The room is not a form filling room, or the caller cannot edit it
     *  - 404: No folder with this ID exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getExternalDbSyncStatus Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-external-db-sync-status/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [ExternalDbSyncTaskWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/externaldbsync")
    suspend fun getExternalDbSyncStatus(@Path("id") id: kotlin.Int): Response<ExternalDbSyncTaskWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/news
     * Get new items in a room
     * Returns the files of a room that are new for the caller, grouped by the day of the last change. The newest  day comes first, and in each day the newest file comes first. The list has only files, including files in  subfolders at any depth. A new folder is not an entry. Changes of the caller are never new for the caller. A  deleted file leaves the list. Requires read access to the room. Other callers get 403. The call is read-only  and keeps the new-item marks. Opening the room with `GET api/2.0/files/rooms/{id}` clears them, so call this  one first. An empty array means that nothing is new. A folder in Trash returns 403. If the room does not  exist or was deleted, the call returns 404. If a string `id` points to a storage account that is not  connected, the call returns 400. To read the new items of all rooms, use `GET api/2.0/files/rooms/news`.
     * Responses:
     *  - 200: The new files of the room, grouped by day
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller cannot read this room, or the id names a folder in the Trash
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getNewRoomItems Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-new-room-items/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [NewItemsFileEntryBaseArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/news")
    suspend fun getNewRoomItems(@Path("id") id: kotlin.Int): Response<NewItemsFileEntryBaseArrayWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/news
     * Get new items in a room (third-party storage)
     * Returns the files of a room that are new for the caller, grouped by the day of the last change. The newest  day comes first, and in each day the newest file comes first. The list has only files, including files in  subfolders at any depth. A new folder is not an entry. Changes of the caller are never new for the caller. A  deleted file leaves the list. Requires read access to the room. Other callers get 403. The call is read-only  and keeps the new-item marks. Opening the room with `GET api/2.0/files/rooms/{id}` clears them, so call this  one first. An empty array means that nothing is new. A folder in Trash returns 403. If the room does not  exist or was deleted, the call returns 404. If a string `id` points to a storage account that is not  connected, the call returns 400. To read the new items of all rooms, use `GET api/2.0/files/rooms/news`.
     * Responses:
     *  - 200: The new files of the room, grouped by day
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller cannot read this room, or the id names a folder in the Trash
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getNewRoomItems Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-new-room-items/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [NewItemsFileEntryBaseArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/news")
    suspend fun getNewRoomItems(@Path("id") id: kotlin.String): Response<NewItemsFileEntryBaseArrayWrapper>

    /**
     * GET api/2.0/files/roomtemplate/{id}/public
     * Get room template public access
     * Returns whether a room template is shared with everyone. If `true`, the Everyone group has read access. Then any  user who can create rooms can use the template with `POST api/2.0/files/rooms/fromtemplate`. If `false`, only  the owner of the template and the users it is shared with can use it. Requires read access to the template.  Other callers get 403, even a DocSpace admin. The user types user and guest always get 403. The call is  read-only. It returns 404 if `id` is an ordinary room, a deleted template, or unknown. If `id` is less than 1,  the call returns 400. To change the setting, use `PUT api/2.0/files/roomtemplate/public`.
     * Responses:
     *  - 200: True when the template is shared with everyone, false when only its owner and the accounts it was shared with can reach it
     *  - 400: A parameter has the wrong type, or `id` is less than 1
     *  - 403: The caller has no read access to the template
     *  - 404: `id` does not identify a room template
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPublicSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-public-settings/
     *
     *
     * @param id The identifier of the room template. Take it from `templateId` of `GET api/2.0/files/roomtemplate/status`, or  from the folder list of `GET api/2.0/files/rooms` called with `searchArea` set to 4; an identifier of an  ordinary room is not accepted.
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/files/roomtemplate/{id}/public")
    suspend fun getPublicSettings(@Path("id") id: kotlin.Int): Response<BooleanWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/ai
     * Get the skills folder of an Instructions room
     * Returns one page of the root folder of an Instructions room. Its Markdown files are the skills of the AI chat.  The response has the same shape as `GET api/2.0/files/{folderId}`. Requires read access to the room. Other  callers get 403. The call is read-only. To find Instructions rooms, use the `withAiFolder` filter of  `GET api/2.0/files/rooms`. The call returns 404 if the room does not exist or is not an Instructions room. It  returns 400 if `count` is out of range or `startIndex` is negative.
     * Responses:
     *  - 200: One page of the Instructions room root, with the room itself and the chain of its parents
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or the `startIndex` is negative
     *  - 403: The caller may not read this room
     *  - 404: The room does not exist or is not an Instructions room
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomAiFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-ai-folder/
     *
     *
     * @param id The Instructions room whose skills are listed, named by the identifier that `GET api/2.0/files/rooms` reports  for it.
     * @param filterType Narrows the listing to a single kind of entry, such as documents, spreadsheets or images. Omit it to list every  kind the folder holds. (optional)
     * @param count The size of one page of the listing. Pair it with `startIndex` to walk through the result, and compare the two  with `total` in the response to see when the last page has been read. (optional)
     * @param startIndex The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields,  such as `DateAndTime`, `AZ`, `Size` or `Type`. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. (optional)
     * @param filterValue The search string the listing is filtered by: it is matched as a substring of entry titles. Omit it to list  the folder unfiltered. (optional)
     * @return [FolderContentWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/ai")
    suspend fun getRoomAiFolder(@Path("id") id: kotlin.Int, @Query("filterType") filterType: FilterType? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<FolderContentWrapper>

    /**
     * GET api/2.0/files/rooms/covers
     * Get room cover gallery
     * Returns the built-in cover images for rooms. Each entry has the ID for `POST api/2.0/files/rooms/{id}/cover` and  the image as vector markup. The list is the same for all portals, rooms, accounts, and languages. The IDs do  not change, so you can store them. The images can change between product versions. Any signed-in user can  call it. A guest who has nothing shared on the portal gets 403. The call is read-only. Only the IDs of this  list are valid covers when you create or change a room.
     * Responses:
     *  - 200: The built-in room covers with their identifiers and vector markup
     *  - 403: The caller is a guest with whom nothing on the portal has been shared
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomCovers Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-covers/
     *
     *
     * @return [CoversResultArrayWrapper]
     */
    @GET("api/2.0/files/rooms/covers")
    suspend fun getRoomCovers(): Response<CoversResultArrayWrapper>

    /**
     * GET api/2.0/files/rooms/fromtemplate/status
     * Get the room creation progress
     * Returns the progress of the job that `POST api/2.0/files/rooms/fromtemplate` started for your account. Any  signed-in user can call it. The call shows only the job of your own account. The call is read-only. This is  the call to poll. Repeat it until `isCompleted` is true. Then pass `roomId` to `GET api/2.0/files/rooms/{id}`  to read the room. The record stays after the job ends, until you start the next job. The body is empty if  your account has no record. It is also empty if the portal cannot read the job queue. So an empty body does  not prove that no job was started.
     * Responses:
     *  - 200: The progress record of the caller room creation job, or an empty body when there is none
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomCreatingStatus Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-creating-status/
     *
     *
     * @return [RoomFromTemplateStatusWrapper]
     */
    @GET("api/2.0/files/rooms/fromtemplate/status")
    suspend fun getRoomCreatingStatus(): Response<RoomFromTemplateStatusWrapper>

    /**
     * GET api/2.0/files/rooms/indexexport
     * Get the room index export
     * Returns the room index export job of the caller, started with `POST api/2.0/files/rooms/{id}/indexexport`.  Each account has at most one job, whatever room it exports. Any signed-in user can call it. The call is  read-only. This is the call to poll. Repeat it until `isCompleted` is true. The `isCompleted` field is also true  for a failed or cancelled job. So read `status` for the result and `error` for the message. The `percentage`  field changes in large steps and does not show the remaining time. After a successful export, `resultFileId`,  `resultFileName`, and `resultFileUrl` point to the spreadsheet in the My documents section of the caller. If the  account has no job or cancelled it, the response body is null. The job stays after completion until the next  export replaces it.
     * Responses:
     *  - 200: The state of the export, or null when the account has none
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomIndexExport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-index-export/
     *
     *
     * @return [DocumentBuilderTaskWrapper]
     */
    @GET("api/2.0/files/rooms/indexexport")
    suspend fun getRoomIndexExport(): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/files/rooms/{id}
     * Get room information
     * Returns one room with its settings and the access level of the caller. Requires read access to the room. Other  callers get 403. A DocSpace admin can read any room without an invitation, except a private room. An anonymous  caller needs a valid external link to the room. Without one, the call returns 401. The call is read-only, except  for the new-item marks. It clears the marks of the caller in this room, so `newForMe` becomes 0. To read the new  items first, use `GET api/2.0/files/rooms/{id}/news`. The call also returns archived rooms. Their root section,  not a flag, shows that they are archived. The call returns 404 for a deleted or unknown room, or a room in a  section the caller cannot see. If a string `id` points to a storage account that is not connected, the call  returns 400. To find room IDs, use `GET api/2.0/files/rooms`.
     * Responses:
     *  - 200: The room with its settings and the access level of the caller
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 401: An anonymous caller has no external link that grants access to the room
     *  - 403: The caller may not read this room
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-info/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [FolderWrapper]
     */
    @GET("api/2.0/files/rooms/{id}")
    suspend fun getRoomInfo(@Path("id") id: kotlin.Int): Response<FolderWrapper>

    /**
     * GET api/2.0/files/rooms/{id}
     * Get room information (third-party storage)
     * Returns one room with its settings and the access level of the caller. Requires read access to the room. Other  callers get 403. A DocSpace admin can read any room without an invitation, except a private room. An anonymous  caller needs a valid external link to the room. Without one, the call returns 401. The call is read-only, except  for the new-item marks. It clears the marks of the caller in this room, so `newForMe` becomes 0. To read the new  items first, use `GET api/2.0/files/rooms/{id}/news`. The call also returns archived rooms. Their root section,  not a flag, shows that they are archived. The call returns 404 for a deleted or unknown room, or a room in a  section the caller cannot see. If a string `id` points to a storage account that is not connected, the call  returns 400. To find room IDs, use `GET api/2.0/files/rooms`.
     * Responses:
     *  - 200: The room with its settings and the access level of the caller
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 401: An anonymous caller has no external link that grants access to the room
     *  - 403: The caller may not read this room
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-info/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [ThirdPartyFolderWrapper]
     */
    @GET("api/2.0/files/rooms/{id}")
    suspend fun getRoomInfo(@Path("id") id: kotlin.String): Response<ThirdPartyFolderWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/links
     * Get the room links
     * Returns the links of a room. If `type` is set, the list has only links of this type. Otherwise, it has  invitation and external links together. Each entry has the address, title, access, expiration, and the flag of the primary external link.  Invitation links also show how many uses are left. Public and form-filling rooms get an external link when  they are created. So an empty list there means that the link was revoked. Other rooms start with no links.  Collaboration and virtual data rooms can have only an invitation link. Requires read access to the room.  Other callers get 403. A member without the right to see the links gets an empty list. The call is  read-only. It returns at most the first 100 links and ignores paging parameters. The count in the response is  the number of entries sent. If the room does not exist, the call returns 404. If a string `id` points to a  storage account that is not connected, the call returns 400.
     * Responses:
     *  - 200: The sharing links of the room
     *  - 400: A parameter has the wrong type, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read the room
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomLinks Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-links/
     *
     *
     * @param id The room whose links are listed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param type Narrows the answer to one kind of link: invitation links, which turn whoever opens them into a member, or  external links, which open the room without an account. Leaving it out returns both kinds together. (optional)
     * @return [FileShareArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/links")
    suspend fun getRoomLinks(@Path("id") id: kotlin.Int, @Query("type") type: LinkType? = null): Response<FileShareArrayWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/links
     * Get the room links (third-party storage)
     * Returns the links of a room. If `type` is set, the list has only links of this type. Otherwise, it has  invitation and external links together. Each entry has the address, title, access, expiration, and the flag of the primary external link.  Invitation links also show how many uses are left. Public and form-filling rooms get an external link when  they are created. So an empty list there means that the link was revoked. Other rooms start with no links.  Collaboration and virtual data rooms can have only an invitation link. Requires read access to the room.  Other callers get 403. A member without the right to see the links gets an empty list. The call is  read-only. It returns at most the first 100 links and ignores paging parameters. The count in the response is  the number of entries sent. If the room does not exist, the call returns 404. If a string `id` points to a  storage account that is not connected, the call returns 400.
     * Responses:
     *  - 200: The sharing links of the room
     *  - 400: A parameter has the wrong type, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read the room
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomLinks Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-links/
     *
     *
     * @param id The room whose links are listed, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param type Narrows the answer to one kind of link: invitation links, which turn whoever opens them into a member, or  external links, which open the room without an account. Leaving it out returns both kinds together. (optional)
     * @return [FileShareArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/links")
    suspend fun getRoomLinks(@Path("id") id: kotlin.String, @Query("type") type: LinkType? = null): Response<FileShareArrayWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/share
     * Get the room access rights
     * Returns one page of the members of a room with their access. The list starts with the owner, then room  managers, groups, other members, guests, and pending invitations. Use `filterType` to select what the call  lists. By default, it lists accounts and groups, without links. To read the links, use  `GET api/2.0/files/rooms/{id}/links`. Use `filterValue` to match the display name. A pending invitation  matches by its email. Requires read access to the room. Other callers get 403. A DocSpace admin can read the  list of any room. The call is read-only. Use `startIndex` and `count` to page through the list. The order  stays the same between calls. The response headers carry the total. To list links here, the caller needs the  right to see the links. Without it, the call returns an empty page. A `count` out of range returns 400. If the  room does not exist, the call returns 404.
     * Responses:
     *  - 200: One page of the room access entries, ordered by role and then by name
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read the room
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomSecurityInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-security-info/
     *
     *
     * @param id The room whose access list is read, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param filterType What kind of access entries to list. The default covers accounts and groups and leaves the sharing links of  the room out; those are read with `GET api/2.0/files/rooms/{id}/links`. (optional)
     * @param count How many entries to return in one answer. The total number of matching entries comes back in the response  headers, so it is what tells the caller whether another page is needed. (optional)
     * @param startIndex How many matching entries to skip before the page starts. Together with the page size it walks the list, which  is ordered by role and then by name and is therefore stable between calls. (optional)
     * @param filterValue Keeps only the entries whose displayed name contains this text. An invitation that has not been accepted yet  is listed under the email address it was sent to, so that is what has to be searched for. (optional)
     * @return [FileShareArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/share")
    suspend fun getRoomSecurityInfo(@Path("id") id: kotlin.Int, @Query("filterType") filterType: ShareFilterType? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<FileShareArrayWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/share
     * Get the room access rights (third-party storage)
     * Returns one page of the members of a room with their access. The list starts with the owner, then room  managers, groups, other members, guests, and pending invitations. Use `filterType` to select what the call  lists. By default, it lists accounts and groups, without links. To read the links, use  `GET api/2.0/files/rooms/{id}/links`. Use `filterValue` to match the display name. A pending invitation  matches by its email. Requires read access to the room. Other callers get 403. A DocSpace admin can read the  list of any room. The call is read-only. Use `startIndex` and `count` to page through the list. The order  stays the same between calls. The response headers carry the total. To list links here, the caller needs the  right to see the links. Without it, the call returns an empty page. A `count` out of range returns 400. If the  room does not exist, the call returns 404.
     * Responses:
     *  - 200: One page of the room access entries, ordered by role and then by name
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read the room
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomSecurityInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-security-info/
     *
     *
     * @param id The room whose access list is read, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param filterType What kind of access entries to list. The default covers accounts and groups and leaves the sharing links of  the room out; those are read with `GET api/2.0/files/rooms/{id}/links`. (optional)
     * @param count How many entries to return in one answer. The total number of matching entries comes back in the response  headers, so it is what tells the caller whether another page is needed. (optional)
     * @param startIndex How many matching entries to skip before the page starts. Together with the page size it walks the list, which  is ordered by role and then by name and is therefore stable between calls. (optional)
     * @param filterValue Keeps only the entries whose displayed name contains this text. An invitation that has not been accepted yet  is listed under the email address it was sent to, so that is what has to be searched for. (optional)
     * @return [FileShareArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/share")
    suspend fun getRoomSecurityInfo(@Path("id") id: kotlin.String, @Query("filterType") filterType: ShareFilterType? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<FileShareArrayWrapper>

    /**
     * GET api/2.0/files/tags
     * Get available room tags
     * Returns the names of the custom room tags that the caller can see, as an array of strings. Any signed-in user  can call it. A DocSpace admin gets the whole catalog, including tags that no room has. Any other caller gets  only the tags of the active rooms that it can see, without repeats. So an empty list  means that the caller sees no tagged room. The call is read-only. The list has no total, so a page shorter than  `count` is the last one. Use these names in the `tags` filter of `GET api/2.0/files/rooms` and in the room tag  calls. To create a tag, use `POST api/2.0/files/tags`. To check whether a tag is in use, use  `GET api/2.0/files/tags/{tagName}/haslinks`. The call returns 400 if `count` or `startIndex` is out of range.
     * Responses:
     *  - 200: The tag names available to the caller
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or the `startIndex` is negative
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomTagsInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-tags-info/
     *
     *
     * @param count How many tag names one page may carry. The answer reports no total, so a page shorter than this is the sign  that the list is exhausted. (optional)
     * @param startIndex How many tag names to skip before the page begins. Raise it by the number of names already received to read  the next page. (optional)
     * @param filterValue Keeps only the tag names that contain this text, ignoring case. It is a substring match, so a fragment from  the middle of a name is enough. (optional)
     * @return [StringArrayWrapper]
     */
    @GET("api/2.0/files/tags")
    suspend fun getRoomTagsInfo(@Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<StringArrayWrapper>

    /**
     * GET api/2.0/files/roomtemplate/status
     * Get room template creation status
     * Returns the state of the room template job that the caller started with `POST api/2.0/files/roomtemplate`. Any  signed-in user can call it. The call is read-only and reports only the jobs of the caller. If the caller has  started none, the call returns no status object. This is the call to poll. Repeat it until `isCompleted` is  true, then read `templateId`. Use `isCompleted`, not `progress`, as the end signal. After the job ends, the call  returns the same state until the caller starts another job.
     * Responses:
     *  - 200: The state of the caller's latest template creation, or an empty body when this account has started none
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomTemplateCreatingStatus Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-template-creating-status/
     *
     *
     * @return [RoomTemplateStatusWrapper]
     */
    @GET("api/2.0/files/roomtemplate/status")
    suspend fun getRoomTemplateCreatingStatus(): Response<RoomTemplateStatusWrapper>

    /**
     * GET api/2.0/files/rooms
     * Get rooms
     * Returns one page of the rooms of a portal section. The `searchArea` parameter picks the section, by default the  active rooms. The other parameters filter the rooms by type, title, tags, member, owner, storage, quota,  privacy, and metadata. A room must match all filters. Any signed-in user can call it. If the caller cannot read  the section, the call returns 403. A caller sees only the rooms they created or were invited to. A DocSpace  admin sees all rooms but the private rooms they are not in. While the encrypted rooms app is off, the list has  no private room. So an empty list means that the caller sees no matching room. The call is read-only, except  that it stores a `sortBy` value as the default sort order of the account. The `CustomOrder` value is not saved.  Without `sortBy`, the call uses the stored order. The rooms come in `folders`, and `files` stays empty. The  `current` field describes the section, and `total` counts all matching rooms before paging. To read one room,  use `GET api/2.0/files/rooms/{id}`. The call returns 400 if `tags` is not a JSON array, `sortBy` is unknown, or  the metadata filter is invalid.
     * Responses:
     *  - 200: The rooms of the selected section with the paging counters
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, the `startIndex` is negative, or `tags` is not a JSON array of strings
     *  - 403: The caller cannot read the selected section
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomsFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-folder/
     *
     *
     * @param type Keeps only the rooms of the listed kinds. Repeat the parameter to pass more than one value; they are combined  with OR, and omitting it returns the rooms of every kind. (optional)
     * @param subjectId Keeps only the rooms this account or group has access to, which is how the rooms of one member are listed. The  identifier comes from the portal people and group listings, and the exclude flag turns the filter into its  opposite. (optional)
     * @param subjectOwnerId Keeps only the rooms created by this account, regardless of who else was invited to them. The identifier comes  from the portal people listing, and the exclude flag turns the filter into its opposite. (optional)
     * @param searchArea The section to list. Every section is a separate root and a room belongs to exactly one of them at a time, so  archiving a room moves it out of the active section. The default is the active section, which leaves the  form-filling rooms to their own value. (optional)
     * @param withoutTags When true, keeps only the rooms that carry no tag at all, which is the complement of the tag filter. When  false or omitted, tags play no part in the selection. (optional)
     * @param tags A JSON array of tag names serialized into a single query value, for example [Important,Legal]. A room  matches when it carries any one of them. Take the names from `GET api/2.0/files/tags`; a name that is not in  the catalog simply matches nothing. (optional)
     * @param excludeSubject Inverts the two subject filters: when true, the rooms of the named account are the ones left out of the answer  instead of the only ones kept. It does nothing on its own. (optional)
     * @param provider Keeps only the rooms whose content lives in the named third-party service, for portals where rooms may be  connected to external storage. The default keeps rooms of every origin. (optional)
     * @param quotaFilter Splits the rooms by whether a storage quota was set on the room itself or it follows the portal default, which  is how rooms with a custom limit are found. (optional)
     * @param storageFilter Splits the rooms by where their content is stored, in the portal itself or in a connected third-party account.  It is the coarse form of the provider filter. (optional)
     * @param privacyFilter Splits the rooms by whether they are private, that is encrypted rooms whose content the portal cannot read.  Omitting it returns both kinds, except in the active rooms, which leave private rooms out. (optional)
     * @param withAiFolder Keeps only the rooms that provide skills to the AI chat: Instructions rooms, whose Markdown files are read  with `GET api/2.0/files/rooms/{id}/ai`. Omitting it returns rooms of every type. (optional)
     * @param count How many rooms one page may carry. Ask for the next page by raising the start index by the number of rooms  already received. (optional)
     * @param startIndex How many matching rooms to skip before the page begins. Page through the answer until the skip plus the rooms  received reaches the total it reports. (optional)
     * @param sortBy The field to order the rooms by, named as in the file listings: `AZ` for the title, `DateAndTime` for the last  change, `DateAndTimeCreation`, `Author`, `Size`, `Type`, `RoomType`, `Tags`, `UsedSpace`, `LastOpened`. The  name is matched ignoring case, an unknown one is rejected rather than ignored, and the accepted one, other  than `CustomOrder`, also becomes this account's stored order. (optional)
     * @param sortOrder The direction of the order chosen by the sort field. It has no effect when no sort field is given and the  stored order of the account is used. (optional)
     * @param filterValue Keeps only the rooms whose title contains this text, ignoring case. It is a substring match over the title  alone: room content and tags are not searched. (optional)
     * @param groupId Keeps only the rooms that belong to this room group. The identifier comes from `GET api/2.0/files/group`; the  groups of portal members are a different concept and their identifiers do not match here. (optional)
     * @param metadataTemplateId The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to. (optional)
     * @param metadataFilters The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq (the whole value) or contains (a part of it); a number or a date field takes range with inclusive bounds,  or gt, gte, lt, lte with the single bound in value; a choice field takes in. A date-only bound covers the whole day,  so to:2026-06-30 includes the values stored on 30 June and gt:2026-06-30 starts after it.  A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.  The same filter is taken as a typed request body by POST api/2.0/files/rooms/search. (optional)
     * @param includeHiddenMetadata Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. (optional)
     * @return [FolderContentWrapper]
     */
    @GET("api/2.0/files/rooms")
    suspend fun getRoomsFolder(@Query("type") type: @JvmSuppressWildcards kotlin.collections.List<RoomType>? = null, @Query("subjectId") subjectId: java.util.UUID? = null, @Query("subjectOwnerId") subjectOwnerId: java.util.UUID? = null, @Query("searchArea") searchArea: SearchArea? = null, @Query("withoutTags") withoutTags: kotlin.Boolean? = null, @Query("tags") tags: kotlin.String? = null, @Query("excludeSubject") excludeSubject: kotlin.Boolean? = null, @Query("provider") provider: ProviderFilter? = null, @Query("quotaFilter") quotaFilter: QuotaFilter? = null, @Query("storageFilter") storageFilter: StorageFilter? = null, @Query("privacyFilter") privacyFilter: RoomPrivacyFilter? = null, @Query("withAiFolder") withAiFolder: kotlin.Boolean? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null, @Query("groupId") groupId: kotlin.Int? = null, @Query("metadataTemplateId") metadataTemplateId: kotlin.Int? = null, @Query("metadataFilters") metadataFilters: kotlin.String? = null, @Query("includeHiddenMetadata") includeHiddenMetadata: kotlin.Boolean? = null): Response<FolderContentWrapper>

    /**
     * GET api/2.0/files/rooms/news
     * Get new items in all rooms
     * Returns the items marked as new for the caller in all active rooms. The list is grouped by the day of the  change, then by room. Any signed-in user can call it. An item is new when another user creates or changes it in  a room that the caller has opened. So the list never has the caller's own changes. The list has only files,  including files in subfolders at any depth. A new subfolder is not an item. Days come newest first. Inside a  day, rooms and files follow the same order by change time. The call is read-only and does not clear the marks.  Opening the room with `GET api/2.0/files/rooms/{id}` clears them. An empty array means that the caller has  nothing new. To get the new items of one room, use `GET api/2.0/files/rooms/{id}/news`.
     * Responses:
     *  - 200: The new entries of every active room, grouped by day and by room
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomsNewItems Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-new-items/
     *
     *
     * @return [NewItemsRoomNewItemsArrayWrapper]
     */
    @GET("api/2.0/files/rooms/news")
    suspend fun getRoomsNewItems(): Response<NewItemsRoomNewItemsArrayWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/link
     * Get the room primary external link
     * Returns the primary external link of a room, the address for people outside the portal. Public and form-filling  rooms get this link when they are created. If the room has no primary link yet, the call creates one. Requires  read access to the room. Other callers get 403. To create the link, the caller also needs the right to manage  the links of the room. Without it, the call returns 403. The call is read-only, except when it creates the link.  A repeated call returns the same link. An archived public room still returns its link to room managers. Other  members get 403. The entry is the same as in `GET api/2.0/files/rooms/{id}/links`, with the primary flag set. It  includes the request token that must go with the address. The call also returns 403 if the room type takes no  external links. An admin rule that allows external links only in public rooms also returns 403. If the link was  revoked, the call returns 404 and creates no new link. If the room does not exist, the call also returns 404. If  a string `id` points to a storage account that is not connected, the call returns 400. For a private room, the  call returns 403 and creates no link.
     * Responses:
     *  - 200: The primary external link of the room
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read the room, or the room has no primary link yet and the caller may not manage its links, its type takes no external links, or the admin restricts external links to public rooms, or the room is private, where no primary link exists
     *  - 404: The room does not exist or its primary link was revoked, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomsPrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-primary-external-link/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [FileShareWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/link")
    suspend fun getRoomsPrimaryExternalLink(@Path("id") id: kotlin.Int): Response<FileShareWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/link
     * Get the room primary external link (third-party storage)
     * Returns the primary external link of a room, the address for people outside the portal. Public and form-filling  rooms get this link when they are created. If the room has no primary link yet, the call creates one. Requires  read access to the room. Other callers get 403. To create the link, the caller also needs the right to manage  the links of the room. Without it, the call returns 403. The call is read-only, except when it creates the link.  A repeated call returns the same link. An archived public room still returns its link to room managers. Other  members get 403. The entry is the same as in `GET api/2.0/files/rooms/{id}/links`, with the primary flag set. It  includes the request token that must go with the address. The call also returns 403 if the room type takes no  external links. An admin rule that allows external links only in public rooms also returns 403. If the link was  revoked, the call returns 404 and creates no new link. If the room does not exist, the call also returns 404. If  a string `id` points to a storage account that is not connected, the call returns 400. For a private room, the  call returns 403 and creates no link.
     * Responses:
     *  - 200: The primary external link of the room
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read the room, or the room has no primary link yet and the caller may not manage its links, its type takes no external links, or the admin restricts external links to public rooms, or the room is private, where no primary link exists
     *  - 404: The room does not exist or its primary link was revoked, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomsPrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-primary-external-link/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [FileShareWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/link")
    suspend fun getRoomsPrimaryExternalLink(@Path("id") id: kotlin.String): Response<FileShareWrapper>

    /**
     * GET api/2.0/files/tags/{tagName}/haslinks
     * Check room tag usage
     * Returns whether any room still has the named tag. Run it before you delete the tag from the catalog. Requires a  DocSpace admin. Other callers get 403. The call is read-only. It returns `true` if at least one active or  archived room has the tag. Then `DELETE api/2.0/files/tags` would remove the tag from those rooms. After you  remove the tag from its last room, the call returns `false`. If the last room with the tag is deleted, the  portal deletes the tag too. Then the call returns 404. Send the name in the path and also as the `tagName` query  parameter. The call reads only the query value. On MySQL, the name match ignores case. If no tag has this name,  or the query has no `tagName`, the call returns 404.
     * Responses:
     *  - 200: True when at least one room still carries the tag
     *  - 403: Only a portal administrator can check tag usage
     *  - 404: No tag with this name exists in the catalog, or the `tagName` query parameter is missing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for hasTagLinks Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/has-tag-links/
     *
     *
     * @param tagName2 The tag being checked. Send the same value as the `tagName` query parameter, which is the one the handler reads.
     * @param tagName The tag to check, spelled exactly as it is stored in the catalog. This query value is the one the handler  reads, so the path segment of the same name has to repeat it. (optional)
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/files/tags/{tagName}/haslinks")
    suspend fun hasTagLinks(@Path("tagName") tagName2: kotlin.String, @Query("tagName") tagName: kotlin.String? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/pin
     * Pin a room
     * Pins a room to the top of the room list of the caller, and returns the room. Other members do not see the pin.  Pinned rooms stay above other rooms with any sort or filter. Their order among themselves stays the same.  Archiving removes the pin, so pin an unarchived room again. Requires read access to the room. Other callers  get 403. A guest and a DocSpace admin without an invitation can also pin it. The call changes data, and you can  repeat it. By default, an account can pin up to 10 rooms. AI agents and AI rooms have their own limits. Over  the limit, the call returns 403. To free a place, use `PUT api/2.0/files/rooms/{id}/unpin`. An archived room  or a folder that is not a room also returns 403. If the room does not exist, the call returns 404. If a  string `id` points to a storage account that is not connected, the call returns 400.
     * Responses:
     *  - 200: The room with its pinned flag set for the caller
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller cannot read this room, the room is archived or is not a room, or the caller already has the maximum number of pinned rooms (AI agents and AI rooms are counted separately)
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for pinRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/pin-room/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [FolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/pin")
    suspend fun pinRoom(@Path("id") id: kotlin.Int): Response<FolderWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/pin
     * Pin a room (third-party storage)
     * Pins a room to the top of the room list of the caller, and returns the room. Other members do not see the pin.  Pinned rooms stay above other rooms with any sort or filter. Their order among themselves stays the same.  Archiving removes the pin, so pin an unarchived room again. Requires read access to the room. Other callers  get 403. A guest and a DocSpace admin without an invitation can also pin it. The call changes data, and you can  repeat it. By default, an account can pin up to 10 rooms. AI agents and AI rooms have their own limits. Over  the limit, the call returns 403. To free a place, use `PUT api/2.0/files/rooms/{id}/unpin`. An archived room  or a folder that is not a room also returns 403. If the room does not exist, the call returns 404. If a  string `id` points to a storage account that is not connected, the call returns 400.
     * Responses:
     *  - 200: The room with its pinned flag set for the caller
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller cannot read this room, the room is archived or is not a room, or the caller already has the maximum number of pinned rooms (AI agents and AI rooms are counted separately)
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for pinRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/pin-room/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [ThirdPartyFolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/pin")
    suspend fun pinRoom(@Path("id") id: kotlin.String): Response<ThirdPartyFolderWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/reorder
     * Reorder room contents
     * Renumbers the items directly in a room from 1, without gaps or repeats, and returns the room. The items keep  their order. The call moves, renames, copies, or deletes nothing. Files and folders share one sequence. The  call does not change the numbers inside subfolders. The call is meant for rooms with `indexing` turned on,  where lists follow this order. A room without indexing also accepts it. Requires the room manager role in the  room. Other callers get 403. An archived room also returns 403. The call changes data, and you can repeat it.  A second call changes nothing. If the room does not exist or was deleted, the call returns 404. If a string  `id` points to a storage account that is not connected, the call returns 400.
     * Responses:
     *  - 200: The room whose contents were renumbered
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not edit this room, or the room is archived
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for reorderRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reorder-room/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [FolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/reorder")
    suspend fun reorderRoom(@Path("id") id: kotlin.Int): Response<FolderWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/reorder
     * Reorder room contents (third-party storage)
     * Renumbers the items directly in a room from 1, without gaps or repeats, and returns the room. The items keep  their order. The call moves, renames, copies, or deletes nothing. Files and folders share one sequence. The  call does not change the numbers inside subfolders. The call is meant for rooms with `indexing` turned on,  where lists follow this order. A room without indexing also accepts it. Requires the room manager role in the  room. Other callers get 403. An archived room also returns 403. The call changes data, and you can repeat it.  A second call changes nothing. If the room does not exist or was deleted, the call returns 404. If a string  `id` points to a storage account that is not connected, the call returns 400.
     * Responses:
     *  - 200: The room whose contents were renumbered
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not edit this room, or the room is archived
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for reorderRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reorder-room/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [ThirdPartyFolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/reorder")
    suspend fun reorderRoom(@Path("id") id: kotlin.String): Response<ThirdPartyFolderWrapper>

    /**
     * POST api/2.0/files/rooms/{id}/resend
     * Resend the room invitations
     * Sends the room invitation email again to invited members. If `resendAll` is true, the call sends it to every  pending invitation of the room and ignores `usersIds`. Otherwise, it sends it only to the accounts in  `usersIds`. The call skips accounts that are not room members or that the caller cannot see. If `resendAll` is  false and `usersIds` is empty, the call does nothing. So a 200 does not prove that an email was sent. Requires  the room manager role in the room. Other callers get 403. An archived room also returns 403. The call changes no  data. Do not repeat it. By default, a member who got this invitation in the last 10 minutes gets no new email.  After that, each call sends the email again. The link in the earlier email stays valid. The response has no  body. A body that cannot be read returns 400. If the room does not exist or is a room template, the call returns  404.
     * Responses:
     *  - 200: The request is accepted; the pending members it covers are mailed again, except those who already got this invitation within the repeat period
     *  - 400: The request body cannot be read, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller is not a manager of the room, or the room is archived
     *  - 404: The room does not exist or is a room template, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for resendEmailInvitations Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/resend-email-invitations/
     *
     *
     * @param id The room whose invitations are resent, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param userInvitation Which pending invitations to send again.
     * @return [Unit]
     */
    @POST("api/2.0/files/rooms/{id}/resend")
    suspend fun resendEmailInvitations(@Path("id") id: kotlin.Int, @Body userInvitation: UserInvitation): Response<Unit>

    /**
     * POST api/2.0/files/rooms/{id}/resend
     * Resend the room invitations (third-party storage)
     * Sends the room invitation email again to invited members. If `resendAll` is true, the call sends it to every  pending invitation of the room and ignores `usersIds`. Otherwise, it sends it only to the accounts in  `usersIds`. The call skips accounts that are not room members or that the caller cannot see. If `resendAll` is  false and `usersIds` is empty, the call does nothing. So a 200 does not prove that an email was sent. Requires  the room manager role in the room. Other callers get 403. An archived room also returns 403. The call changes no  data. Do not repeat it. By default, a member who got this invitation in the last 10 minutes gets no new email.  After that, each call sends the email again. The link in the earlier email stays valid. The response has no  body. A body that cannot be read returns 400. If the room does not exist or is a room template, the call returns  404.
     * Responses:
     *  - 200: The request is accepted; the pending members it covers are mailed again, except those who already got this invitation within the repeat period
     *  - 400: The request body cannot be read, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller is not a manager of the room, or the room is archived
     *  - 404: The room does not exist or is a room template, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for resendEmailInvitations Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/resend-email-invitations/
     *
     *
     * @param id The room whose invitations are resent, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param userInvitation Which pending invitations to send again.
     * @return [Unit]
     */
    @POST("api/2.0/files/rooms/{id}/resend")
    suspend fun resendEmailInvitations(@Path("id") id: kotlin.String, @Body userInvitation: UserInvitation): Response<Unit>

    /**
     * POST api/2.0/files/rooms/search
     * Search the rooms by metadata
     * Returns one page of the rooms of a portal section that match a metadata filter. The `searchArea` field picks  the section, by default the active rooms, and `type` limits the room types. The `searchArea` field can also  pick the private rooms section. The active rooms do not include private rooms. With only `metadataTemplateId`,  the call keeps the rooms that have this template. A room must match every condition of `metadataFilters`. The  call searches the `filterValue` text in room titles and metadata values. All given filters combine, and a body  without them lists the whole section. Take the template and field IDs from  `GET api/2.0/files/metadata/templates`. Any signed-in user can call it. If the caller cannot read the section,  the call returns 403. A caller sees only the rooms they created or were invited to. A DocSpace admin sees all  rooms. So an empty list means that the caller sees no matching room. The call is read-only, except that it  stores a `sortBy` value as the default sort order of the account. The `CustomOrder` value is not saved. Without  `sortBy`, the call uses the stored order. You can repeat it with the same body. The rooms come in `folders`, and  `files` stays empty. The `total` field counts all matching rooms before paging. To filter by tags, member,  owner, storage, quota, or privacy, use `GET api/2.0/files/rooms`. The call returns 400 for an unknown template  or field, a field outside the template, or more than 20 conditions. It also returns 400 for an unknown `sortBy`.
     * Responses:
     *  - 200: Returns the matching rooms of the section
     *  - 400: An unknown metadata template or field, a field outside the named template, more than 20 conditions, an unrecognised `sortBy` or a `count` out of range
     *  - 403: You don't have enough permission to view the room content
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for searchRooms Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-rooms/
     *
     *
     * @param roomsMetadataSearchRequestDto  (optional)
     * @return [FolderContentWrapper]
     */
    @POST("api/2.0/files/rooms/search")
    suspend fun searchRooms(@Body roomsMetadataSearchRequestDto: RoomsMetadataSearchRequestDto? = null): Response<FolderContentWrapper>

    /**
     * PUT api/2.0/files/roomtemplate/public
     * Set room template public access
     * Changes whether a room template is shared with everyone. If `public` is true, the Everyone group gets read  access. Then any user who can create rooms can use the template with `POST api/2.0/files/rooms/fromtemplate`.  If `public` is false, the Everyone group loses access. In both cases, the call removes access for all other  users and groups of the template. This includes the users from `share` at creation. So you cannot add one  recipient with this call. Only the owner of the template can call it. Other callers get 403, even the portal  owner. The call changes data and returns nothing. You can repeat it with the same body. The call returns 404 if  `id` is an ordinary room or unknown. It returns 400 if the body has no `id` or `id` is less than 1. To read the  setting, use `GET api/2.0/files/roomtemplate/{id}/public`.
     * Responses:
     *  - 200: The recipient list of the template has been rewritten to match the requested access; nothing is returned
     *  - 400: The request body cannot be read or has no `id`, or `id` is less than 1
     *  - 403: The caller is not allowed to change who the template is shared with
     *  - 404: `id` does not identify a room template
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setPublicSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-public-settings/
     *
     *
     * @param setPublicDto  (optional)
     * @return [Unit]
     */
    @PUT("api/2.0/files/roomtemplate/public")
    suspend fun setPublicSettings(@Body setPublicDto: SetPublicDto? = null): Response<Unit>

    /**
     * PUT api/2.0/files/rooms/{id}/links
     * Set the room external or invitation link
     * Sets one link of a room and returns it. The call creates, changes, or deletes the link. The `linkType` field  selects the type. An invitation link makes each person who opens it a member with `access`. An external link  opens the room without an account. Without `linkId`, the call creates a link. With the ID of a link, it changes  that link. An unknown ID creates a link with this ID. A change replaces all settings, so send every field to  keep. A change keeps the link type. An `access` of `None` deletes the link. Deleting the primary external link  of a public or form-filling room creates and returns a new one. After any other deletion, the body is empty.  Requires the right to manage the links of the room. Other callers get 403. The call changes data. You can repeat  a call with `linkId`, but each call without it creates another link. The `password`, `denyDownload`, and  `internal` fields apply only to external links, and `maxUseCount` only to invitation links. Without `linkId`, an  `internal` of false gives the portal default. In a public room, external links are never internal. There, a  change with `internal` true saves nothing. A past `expirationDate` of an external link leaves its date as it is.  It ignores the date for the primary link of a public or form-filling room. For an invitation link, a past date  returns 400. Only custom, public, and form-filling rooms take external links, and a form-filling room only its  primary one. A room has at most one invitation link, and a second one returns 403. While an admin restricts  external links, the call makes each external link it sets internal. Then, setting an external link in a public  room or deleting its primary link returns 403. Deleting the primary link of a form-filling room also returns 403  if that link is not internal. The call also returns 403 for an invitation link of a private room, a room  template, or too many links. It also returns 403 for a link type or access level the room does not take. The  call returns 400 for a too long title or password, a weak password, or an invalid `maxUseCount` or  `expirationDate`. It also returns 400 if the `linkId` of an invitation link is the ID of an account. If the room  does not exist, the call returns 404. On an item of a private room, a new link needs `linkPublicKey`,  `linkPrivateKeyEnc`, and `linkProofHash`. A change of a link may leave them out. It may send only  `linkSecretWraps`, to add a manager's wrap of the link's secret. A new password sends a new `linkPrivateKeyEnc`  and `linkProofHash` with the same `linkPublicKey`. Such a link reads only and takes `passwordRequired` instead  of `password`. A new link without `passwordRequired` asks for a password. A changed link keeps its value, and  only new key fields may change it. Only a file link with `expirationDate` may set `passwordRequired` to false.  On other items, the call ignores `passwordRequired`, `linkSecretWraps`, and the key fields. A visitor opens such  a link only with its proof, through `POST api/2.0/files/share/{key}/password`. In a private room, only the room  owner and room managers set and revoke links. Other callers get 403. A new such link without key fields also  returns 403. One with other access or with `denyDownload` also returns 403. It also returns 403 if  `passwordRequired` is false on any other link. Such links are closed while the portal setting for them or the  encrypted rooms app is off. An archived room and a Virtual Data Room that restricts downloading also close them.  Then setting a link returns 403. Revoking returns 403 too in an archived room and while the app is off. It  returns 400 if `linkPublicKey` or `linkProofHash` is not base64 of 32 bytes. An empty or too long  `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A wrap in `linkSecretWraps` for  anybody but the room owner and room managers also returns 400. A new `linkId` that belongs to a user, a group,  or another link also returns 400. A changed link with another `linkPublicKey` also returns 400. A changed  `passwordRequired` without new key fields also returns 400. A change that meets a revocation of the link under  way returns 404. A change sent after the revocation sets a new link under that id.
     * Responses:
     *  - 200: The link as it is after the call, the new primary link that replaced a deleted one, or an empty body after any other deletion
     *  - 400: The request body cannot be read, `linkType` or `access` is not a known value, the title or password is longer than 255 characters, `maxUseCount` is outside 1-1000 or below the number of times the invitation link was already used, the password does not meet the portal password policy, `expirationDate` lies more than 10 years ahead or, for an invitation link, in the past, the `linkId` of an invitation link is the ID of an account, a third-party identifier refers to a storage account that is not connected, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, `linkSecretWraps` names anybody but the room owner and room managers, or a new `linkId` belongs to a user, a group, or another link
     *  - 403: The caller may not manage the links of this room, the room is a room template, an invitation link is requested on a private room, the room does not take this kind of link or this access level, the room already has its invitation link or the link limit is reached, or the admin's restriction on external links forbids the change in a public or form-filling room, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type, or a revocation of the link took effect while the change was under way
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setRoomLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-room-link/
     *
     *
     * @param id The room the link belongs to, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param roomLinkRequest The link to create, change or revoke.
     * @return [FileShareWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/links")
    suspend fun setRoomLink(@Path("id") id: kotlin.Int, @Body roomLinkRequest: RoomLinkRequest): Response<FileShareWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/links
     * Set the room external or invitation link (third-party storage)
     * Sets one link of a room and returns it. The call creates, changes, or deletes the link. The `linkType` field  selects the type. An invitation link makes each person who opens it a member with `access`. An external link  opens the room without an account. Without `linkId`, the call creates a link. With the ID of a link, it changes  that link. An unknown ID creates a link with this ID. A change replaces all settings, so send every field to  keep. A change keeps the link type. An `access` of `None` deletes the link. Deleting the primary external link  of a public or form-filling room creates and returns a new one. After any other deletion, the body is empty.  Requires the right to manage the links of the room. Other callers get 403. The call changes data. You can repeat  a call with `linkId`, but each call without it creates another link. The `password`, `denyDownload`, and  `internal` fields apply only to external links, and `maxUseCount` only to invitation links. Without `linkId`, an  `internal` of false gives the portal default. In a public room, external links are never internal. There, a  change with `internal` true saves nothing. A past `expirationDate` of an external link leaves its date as it is.  It ignores the date for the primary link of a public or form-filling room. For an invitation link, a past date  returns 400. Only custom, public, and form-filling rooms take external links, and a form-filling room only its  primary one. A room has at most one invitation link, and a second one returns 403. While an admin restricts  external links, the call makes each external link it sets internal. Then, setting an external link in a public  room or deleting its primary link returns 403. Deleting the primary link of a form-filling room also returns 403  if that link is not internal. The call also returns 403 for an invitation link of a private room, a room  template, or too many links. It also returns 403 for a link type or access level the room does not take. The  call returns 400 for a too long title or password, a weak password, or an invalid `maxUseCount` or  `expirationDate`. It also returns 400 if the `linkId` of an invitation link is the ID of an account. If the room  does not exist, the call returns 404. On an item of a private room, a new link needs `linkPublicKey`,  `linkPrivateKeyEnc`, and `linkProofHash`. A change of a link may leave them out. It may send only  `linkSecretWraps`, to add a manager's wrap of the link's secret. A new password sends a new `linkPrivateKeyEnc`  and `linkProofHash` with the same `linkPublicKey`. Such a link reads only and takes `passwordRequired` instead  of `password`. A new link without `passwordRequired` asks for a password. A changed link keeps its value, and  only new key fields may change it. Only a file link with `expirationDate` may set `passwordRequired` to false.  On other items, the call ignores `passwordRequired`, `linkSecretWraps`, and the key fields. A visitor opens such  a link only with its proof, through `POST api/2.0/files/share/{key}/password`. In a private room, only the room  owner and room managers set and revoke links. Other callers get 403. A new such link without key fields also  returns 403. One with other access or with `denyDownload` also returns 403. It also returns 403 if  `passwordRequired` is false on any other link. Such links are closed while the portal setting for them or the  encrypted rooms app is off. An archived room and a Virtual Data Room that restricts downloading also close them.  Then setting a link returns 403. Revoking returns 403 too in an archived room and while the app is off. It  returns 400 if `linkPublicKey` or `linkProofHash` is not base64 of 32 bytes. An empty or too long  `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A wrap in `linkSecretWraps` for  anybody but the room owner and room managers also returns 400. A new `linkId` that belongs to a user, a group,  or another link also returns 400. A changed link with another `linkPublicKey` also returns 400. A changed  `passwordRequired` without new key fields also returns 400. A change that meets a revocation of the link under  way returns 404. A change sent after the revocation sets a new link under that id.
     * Responses:
     *  - 200: The link as it is after the call, the new primary link that replaced a deleted one, or an empty body after any other deletion
     *  - 400: The request body cannot be read, `linkType` or `access` is not a known value, the title or password is longer than 255 characters, `maxUseCount` is outside 1-1000 or below the number of times the invitation link was already used, the password does not meet the portal password policy, `expirationDate` lies more than 10 years ahead or, for an invitation link, in the past, the `linkId` of an invitation link is the ID of an account, a third-party identifier refers to a storage account that is not connected, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, `linkSecretWraps` names anybody but the room owner and room managers, or a new `linkId` belongs to a user, a group, or another link
     *  - 403: The caller may not manage the links of this room, the room is a room template, an invitation link is requested on a private room, the room does not take this kind of link or this access level, the room already has its invitation link or the link limit is reached, or the admin's restriction on external links forbids the change in a public or form-filling room, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type, or a revocation of the link took effect while the change was under way
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setRoomLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-room-link/
     *
     *
     * @param id The room the link belongs to, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param roomLinkRequest The link to create, change or revoke.
     * @return [FileShareWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/links")
    suspend fun setRoomLink(@Path("id") id: kotlin.String, @Body roomLinkRequest: RoomLinkRequest): Response<FileShareWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/share
     * Set the room access rights
     * Changes the members of a room in one call, and returns the access of the listed subjects. The call can add,  change, and remove members. Each entry names an account, a group, or the email of a person without an account.  An `access` of `None` removes the subject from the room. A member removed from an AI project also loses the chat  threads they created there, with their files. Requires the room manager role in the room. Other  callers get 403. The call changes data, and you can repeat it with the same body. It skips a subject that  already has the listed access, so a repeat sends no email. If `notify` is true, the portal emails the invitation  with `message`. A person who got the same invitation or access email for this room recently gets no new one. A  new `message` does not change this. The call ignores an entry without an access level. If a subject is listed  twice, the last level wins. An empty list changes nothing. The call skips subjects that the caller cannot see,  except current members that the room owner changes. So compare the answer with the request. Without `force`, the  call does not remove a member who has a form role. It reports this in `error` instead. The answer can also carry  a `warning`. The call returns 400 for an invalid or too long `email`, too many email invitations, or an invalid  `culture`. It returns 403 if an entry has an email and the portal forbids guest invitations. It also returns 403  if a subject cannot get the access, such as a user or guest as room manager. In a private room, a new member  without encryption keys also returns 403. A group also returns 403 there, but removing a group works. Such a  refusal changes nothing. If the room does not exist, the call returns 404.
     * Responses:
     *  - 200: The access entries of the named subjects, plus a warning or an error when something was not applied
     *  - 400: The request body cannot be read, an `email` in `invitations` is malformed or longer than 255 characters, `invitations` invites more addresses by email than the portal allows at once, `culture` is not a valid culture name while an invitation email is sent, or a third-party identifier refers to a storage account that is not connected
     *  - 403: Email invitations are sent while the portal forbids inviting guests, the caller may not read the room or change its members, a listed subject cannot be given the requested access in this room, or the room is private and a listed account or invited address gets access for the first time without encryption keys or a listed group is given access
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setRoomSecurity Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-room-security/
     *
     *
     * @param id The room whose membership changes, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param roomInvitationRequest The membership changes to apply, together with how the people concerned are notified.
     * @return [RoomSecurityWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/share")
    suspend fun setRoomSecurity(@Path("id") id: kotlin.Int, @Body roomInvitationRequest: RoomInvitationRequest): Response<RoomSecurityWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/share
     * Set the room access rights (third-party storage)
     * Changes the members of a room in one call, and returns the access of the listed subjects. The call can add,  change, and remove members. Each entry names an account, a group, or the email of a person without an account.  An `access` of `None` removes the subject from the room. A member removed from an AI project also loses the chat  threads they created there, with their files. Requires the room manager role in the room. Other  callers get 403. The call changes data, and you can repeat it with the same body. It skips a subject that  already has the listed access, so a repeat sends no email. If `notify` is true, the portal emails the invitation  with `message`. A person who got the same invitation or access email for this room recently gets no new one. A  new `message` does not change this. The call ignores an entry without an access level. If a subject is listed  twice, the last level wins. An empty list changes nothing. The call skips subjects that the caller cannot see,  except current members that the room owner changes. So compare the answer with the request. Without `force`, the  call does not remove a member who has a form role. It reports this in `error` instead. The answer can also carry  a `warning`. The call returns 400 for an invalid or too long `email`, too many email invitations, or an invalid  `culture`. It returns 403 if an entry has an email and the portal forbids guest invitations. It also returns 403  if a subject cannot get the access, such as a user or guest as room manager. In a private room, a new member  without encryption keys also returns 403. A group also returns 403 there, but removing a group works. Such a  refusal changes nothing. If the room does not exist, the call returns 404.
     * Responses:
     *  - 200: The access entries of the named subjects, plus a warning or an error when something was not applied
     *  - 400: The request body cannot be read, an `email` in `invitations` is malformed or longer than 255 characters, `invitations` invites more addresses by email than the portal allows at once, `culture` is not a valid culture name while an invitation email is sent, or a third-party identifier refers to a storage account that is not connected
     *  - 403: Email invitations are sent while the portal forbids inviting guests, the caller may not read the room or change its members, a listed subject cannot be given the requested access in this room, or the room is private and a listed account or invited address gets access for the first time without encryption keys or a listed group is given access
     *  - 404: The room does not exist, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setRoomSecurity Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-room-security/
     *
     *
     * @param id The room whose membership changes, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param roomInvitationRequest The membership changes to apply, together with how the people concerned are notified.
     * @return [RoomSecurityWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/share")
    suspend fun setRoomSecurity(@Path("id") id: kotlin.String, @Body roomInvitationRequest: RoomInvitationRequest): Response<RoomSecurityWrapper>

    /**
     * POST api/2.0/files/rooms/{id}/externaldbsync
     * Start external DB sync
     * Starts a job that exports the data of all original forms of a form filling room to the external  database. Requires editing access to a form filling room. Other callers get 403. Any other room also  returns 403. The call queues work and returns the job record. Repeat  `GET api/2.0/files/rooms/{id}/externaldbsync` until `isCompleted` is true. Then read `forms` for the result of each form. A form that fails does not stop  the others. It gets `success` false and its own `error`. While a job runs, a new call returns that job and  starts no second one. So you can repeat the call. After a job ends, a new call starts a new job. The new job  exports only the form data that the database does not have yet. The room keeps one job record. If no external  database is configured, the call returns 400 and queues nothing. If the room does not exist, the call returns  404.
     * Responses:
     *  - 200: The synchronization job record to poll
     *  - 400: The portal has no external database configured
     *  - 403: The room is not a form filling room, or the caller cannot edit it
     *  - 404: No folder with this ID exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startExternalDbSync Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-external-db-sync/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [ExternalDbSyncTaskWrapper]
     */
    @POST("api/2.0/files/rooms/{id}/externaldbsync")
    suspend fun startExternalDbSync(@Path("id") id: kotlin.Int): Response<ExternalDbSyncTaskWrapper>

    /**
     * POST api/2.0/files/rooms/{id}/indexexport
     * Start the room index export
     * Starts a background job that exports the index of a room to a spreadsheet, and returns the job. The room must  have indexing turned on. Requires a DocSpace admin or the room role room manager in this room. Other callers  get 403. It also returns 403 if the folder is not a room, the room is archived, or indexing is turned off. The  call queues work. Each account has one export job. If an earlier job still runs, the call returns that job and  starts nothing. So a repeated call during the export changes nothing. After the job ends, a new call replaces it  with a new job, which saves another spreadsheet. Repeat `GET api/2.0/files/rooms/indexexport` until  `isCompleted` is true. Then read `status` to tell success from failure or cancellation. The portal saves the  spreadsheet in the My documents section of the caller, not in the room. The `resultFileId` and `resultFileUrl`  fields of the job point to it. To cancel the job, use `DELETE api/2.0/files/rooms/indexexport`. If the room does  not exist or is a room template, the call returns 404.
     * Responses:
     *  - 200: The queued export job to poll
     *  - 403: The caller may not read the folder, the folder lies in the archive or is not a room with indexing turned on, or the caller is neither its room manager nor a portal administrator
     *  - 404: The folder does not exist or lies in the room templates section
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startRoomIndexExport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-room-index-export/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [DocumentBuilderTaskWrapper]
     */
    @POST("api/2.0/files/rooms/{id}/indexexport")
    suspend fun startRoomIndexExport(@Path("id") id: kotlin.Int): Response<DocumentBuilderTaskWrapper>

    /**
     * DELETE api/2.0/files/rooms/indexexport
     * Terminate the room index export
     * Cancels the room index export job of the caller and deletes the job. Any signed-in user can call it. The call  acts only on the caller's own job, so you cannot stop the job of another account. The call changes data. If the  caller has no job, the call changes nothing, so you can repeat it. The cancellation is asynchronous. A job that  is already saving the file may still finish. A spreadsheet saved before the cancellation stays in the My  documents section of the caller. After this call, `GET api/2.0/files/rooms/indexexport` returns an empty body  until a new export starts. The response has no body and does not say whether a job was running.
     * Responses:
     *  - 200: The export of the calling account was cancelled, if there was one
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateRoomIndexExport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-room-index-export/
     *
     *
     * @return [Unit]
     */
    @DELETE("api/2.0/files/rooms/indexexport")
    suspend fun terminateRoomIndexExport(): Response<Unit>

    /**
     * PUT api/2.0/files/rooms/{id}/unarchive
     * Unarchive a room
     * Starts a background job that moves a room from the Archive section back to Rooms, and returns the job record.  The room becomes writable again with its members, tags, logo, and links. The job does not restore the pins of  the members. To pin the room again, use `PUT api/2.0/files/rooms/{id}/pin`. Requires the room manager role in  the room. Other callers get 403. The call queues work. Repeat `GET api/2.0/files/fileops` until `finished` is  true. The room may leave the archive before `finished` becomes true. You can repeat the call. A room that is not  archived stays where it is. The `deleteAfter` field sets only how long the finished record stays. A folder that  is not a room returns 403. A room with a file that is locked or being edited also returns 403. The call returns  404 if the room does not exist, was deleted, or is a room template. If a string `id` points to a storage account  that is not connected, the call returns 400.  Raises the `room.restored` webhook once the queued operation moves the room out of the archive, for AI agents too.
     * Responses:
     *  - 200: The queued unarchive operation to poll
     *  - 400: The request body cannot be read, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read or unarchive this room, the id names a folder that is not a room, or a file in the room is locked or being edited
     *  - 404: The room does not exist or is a room template, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unarchiveRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unarchive-room/
     *
     *
     * @param id The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param archiveRoomRequest The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request. (optional)
     * @return [FileOperationWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/unarchive")
    suspend fun unarchiveRoom(@Path("id") id: kotlin.Int, @Body archiveRoomRequest: ArchiveRoomRequest? = null): Response<FileOperationWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/unarchive
     * Unarchive a room (third-party storage)
     * Starts a background job that moves a room from the Archive section back to Rooms, and returns the job record.  The room becomes writable again with its members, tags, logo, and links. The job does not restore the pins of  the members. To pin the room again, use `PUT api/2.0/files/rooms/{id}/pin`. Requires the room manager role in  the room. Other callers get 403. The call queues work. Repeat `GET api/2.0/files/fileops` until `finished` is  true. The room may leave the archive before `finished` becomes true. You can repeat the call. A room that is not  archived stays where it is. The `deleteAfter` field sets only how long the finished record stays. A folder that  is not a room returns 403. A room with a file that is locked or being edited also returns 403. The call returns  404 if the room does not exist, was deleted, or is a room template. If a string `id` points to a storage account  that is not connected, the call returns 400.  Raises the `room.restored` webhook once the queued operation moves the room out of the archive, for AI agents too.
     * Responses:
     *  - 200: The queued unarchive operation to poll
     *  - 400: The request body cannot be read, or a third-party identifier refers to a storage account that is not connected
     *  - 403: The caller may not read or unarchive this room, the id names a folder that is not a room, or a file in the room is locked or being edited
     *  - 404: The room does not exist or is a room template, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unarchiveRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unarchive-room/
     *
     *
     * @param id The room to move, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param archiveRoomRequest The body of the request. It carries only the lifetime of the job record, so an empty object is a normal  request. (optional)
     * @return [FileOperationWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/unarchive")
    suspend fun unarchiveRoom(@Path("id") id: kotlin.String, @Body archiveRoomRequest: ArchiveRoomRequest? = null): Response<FileOperationWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/unpin
     * Unpin a room
     * Unpins a room for the caller and returns the room. The call changes only the order of the room list of the  caller. The room, its members, and its contents stay the same. Unpinning frees a pin place of the account. AI  rooms have their own places. So use this call when `PUT api/2.0/files/rooms/{id}/pin` returns 403 for the  limit. Requires read access to the room. Other callers get 403. The call changes data, and you can repeat it.  A room that is not pinned returns 200 and changes nothing. So the answer does not show that the room was  pinned. An archived room or a folder that is not a room returns 403. If the room does not exist or was  deleted, the call returns 404. If a string `id` points to a storage account that is not connected, the call  returns 400.
     * Responses:
     *  - 200: The room with its pinned flag cleared for the caller
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller cannot read this room, or the room is archived or is not a room
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unpinRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unpin-room/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [FolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/unpin")
    suspend fun unpinRoom(@Path("id") id: kotlin.Int): Response<FolderWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}/unpin
     * Unpin a room (third-party storage)
     * Unpins a room for the caller and returns the room. The call changes only the order of the room list of the  caller. The room, its members, and its contents stay the same. Unpinning frees a pin place of the account. AI  rooms have their own places. So use this call when `PUT api/2.0/files/rooms/{id}/pin` returns 403 for the  limit. Requires read access to the room. Other callers get 403. The call changes data, and you can repeat it.  A room that is not pinned returns 200 and changes nothing. So the answer does not show that the room was  pinned. An archived room or a folder that is not a room returns 403. If the room does not exist or was  deleted, the call returns 404. If a string `id` points to a storage account that is not connected, the call  returns 400.
     * Responses:
     *  - 200: The room with its pinned flag cleared for the caller
     *  - 400: A third-party identifier refers to a storage account that is not connected
     *  - 403: The caller cannot read this room, or the room is archived or is not a room
     *  - 404: No room with this ID exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unpinRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unpin-room/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [ThirdPartyFolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/unpin")
    suspend fun unpinRoom(@Path("id") id: kotlin.String): Response<ThirdPartyFolderWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}
     * Update a room
     * Changes the settings of a room and returns the whole room. The call changes only the fields in the body. An  empty body changes nothing. Requires the room manager role in the room. Other callers get 403. A DocSpace  admin without an invitation also gets 403. The call changes data, and you can repeat it with the same body.  The portal deletes an uploaded image after use. So a repeated `logo` or uploaded `watermark.imageUrl` returns  404. After each call with `lifetime`, the portal waits 6 hours by default before it deletes expired files. The  call trims a `title` and cleans it as at room creation. A blank `title` changes nothing. The `tags` array  replaces all tags of the room, and an empty array removes them. An empty `color` restores the default color. An  empty `cover` removes the cover. A `quota` of `-1` removes the custom limit. Any other negative `quota` restores  the portal default. A positive `quota` works only while the room quota feature is turned on. If you turn on  `indexing`, the call renumbers the room contents. The call returns 400 if the body has a property that the room  update does not define. It also returns 400 for `chatSettings` in a room that is not an AI room. A private room  with `indexing`, `lifetime`, or `watermark` also returns 400. If a new logo or watermark image does not fit the  portal storage quota, the call returns 402. It returns 403 for a room in Trash or in the archive, or a `quota`  over the portal limit. It also returns 403 if `logo.tmpFile` is not an image the caller uploaded. If the room or  the uploaded image does not exist, the call returns 404. To crop and set only a logo, use  `POST api/2.0/files/rooms/{id}/logo`.  Raises the `room.updated` webhook on every successful call, even one that changes nothing. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base. Raises the `folder.updated` webhook instead when the ID is a folder inside the room, not the room itself.
     * Responses:
     *  - 200: The room as it is after the update
     *  - 400: The request body cannot be read or holds a property the room update does not define, a private room is given `indexing`, an enabled `lifetime` or an enabled `watermark`, `title` is longer than 170 characters, `color` is not six hexadecimal digits, `cover` is longer than 50 characters or not a known cover, `lifetime` has an unknown `period` or a `value` outside 1-999, `logo` has no `tmpFile`, a position outside 0-1280, a size outside 1-1280 or a position outside the uploaded picture, the `watermark` text is longer than 255 characters, a tag name is empty, `chatSettings` is sent for a room that is not an AI room, or a third-party identifier refers to a storage account that is not connected
     *  - 402: The new logo or watermark image does not fit into the portal storage quota
     *  - 403: The caller may not edit this room, the room lies in Trash or in the archive, `quota` exceeds the storage limit of the portal, or `logo.tmpFile` or a relative `watermark.imageUrl` is not an image the caller uploaded
     *  - 404: No room has this id, the uploaded image named by `logo.tmpFile` or `watermark.imageUrl` no longer exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-room/
     *
     *
     * @param id The room to update, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param updateRoomRequest The fields to change. Only the properties present in the object are applied, and a property that the object  does not define is rejected instead of being ignored.
     * @return [FolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}")
    suspend fun updateRoom(@Path("id") id: kotlin.Int, @Body updateRoomRequest: UpdateRoomRequest): Response<FolderWrapper>

    /**
     * PUT api/2.0/files/rooms/{id}
     * Update a room (third-party storage)
     * Changes the settings of a room and returns the whole room. The call changes only the fields in the body. An  empty body changes nothing. Requires the room manager role in the room. Other callers get 403. A DocSpace  admin without an invitation also gets 403. The call changes data, and you can repeat it with the same body.  The portal deletes an uploaded image after use. So a repeated `logo` or uploaded `watermark.imageUrl` returns  404. After each call with `lifetime`, the portal waits 6 hours by default before it deletes expired files. The  call trims a `title` and cleans it as at room creation. A blank `title` changes nothing. The `tags` array  replaces all tags of the room, and an empty array removes them. An empty `color` restores the default color. An  empty `cover` removes the cover. A `quota` of `-1` removes the custom limit. Any other negative `quota` restores  the portal default. A positive `quota` works only while the room quota feature is turned on. If you turn on  `indexing`, the call renumbers the room contents. The call returns 400 if the body has a property that the room  update does not define. It also returns 400 for `chatSettings` in a room that is not an AI room. A private room  with `indexing`, `lifetime`, or `watermark` also returns 400. If a new logo or watermark image does not fit the  portal storage quota, the call returns 402. It returns 403 for a room in Trash or in the archive, or a `quota`  over the portal limit. It also returns 403 if `logo.tmpFile` is not an image the caller uploaded. If the room or  the uploaded image does not exist, the call returns 404. To crop and set only a logo, use  `POST api/2.0/files/rooms/{id}/logo`.  Raises the `room.updated` webhook on every successful call, even one that changes nothing. Raises the `agent.updated` webhook instead when the room is an AI agent. Raises the `skillSet.updated` webhook instead when the room is a skill set. Raises the `knowledgeBase.updated` webhook instead when the room is a knowledge base. Raises the `folder.updated` webhook instead when the ID is a folder inside the room, not the room itself.
     * Responses:
     *  - 200: The room as it is after the update
     *  - 400: The request body cannot be read or holds a property the room update does not define, a private room is given `indexing`, an enabled `lifetime` or an enabled `watermark`, `title` is longer than 170 characters, `color` is not six hexadecimal digits, `cover` is longer than 50 characters or not a known cover, `lifetime` has an unknown `period` or a `value` outside 1-999, `logo` has no `tmpFile`, a position outside 0-1280, a size outside 1-1280 or a position outside the uploaded picture, the `watermark` text is longer than 255 characters, a tag name is empty, `chatSettings` is sent for a room that is not an AI room, or a third-party identifier refers to a storage account that is not connected
     *  - 402: The new logo or watermark image does not fit into the portal storage quota
     *  - 403: The caller may not edit this room, the room lies in Trash or in the archive, `quota` exceeds the storage limit of the portal, or `logo.tmpFile` or a relative `watermark.imageUrl` is not an image the caller uploaded
     *  - 404: No room has this id, the uploaded image named by `logo.tmpFile` or `watermark.imageUrl` no longer exists, or the id is neither a 32-bit number nor a third-party identifier of a known storage type
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-room/
     *
     *
     * @param id The room to update, named by the identifier that `GET api/2.0/files/rooms` reports for it.
     * @param updateRoomRequest The fields to change. Only the properties present in the object are applied, and a property that the object  does not define is rejected instead of being ignored.
     * @return [ThirdPartyFolderWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}")
    suspend fun updateRoom(@Path("id") id: kotlin.String, @Body updateRoomRequest: UpdateRoomRequest): Response<ThirdPartyFolderWrapper>

    /**
     * PUT api/2.0/files/tags
     * Rename a room tag
     * Renames a custom room tag of the portal. Every room with this tag then shows the new name. Use the old name  exactly as `GET api/2.0/files/tags` returns it. Requires a DocSpace admin. Other callers get 403. A room admin  can create tags but also gets 403 here. The call changes data, and a repeated call returns 404. It returns the  new name. After the rename, a `tags` filter of `GET api/2.0/files/rooms` with the old name finds no rooms. If  no tag has the old name, the call returns 404. The call returns 400 if a name is empty, has only spaces, or is  too long. It also returns 400 if any tag already has the new name, even this tag. So you cannot merge two tags.
     * Responses:
     *  - 200: The new name of the renamed tag
     *  - 400: The request body cannot be read or has no `oldName` or `newName`, a name is empty, blank or longer than 255 characters, or a tag with the new name already exists
     *  - 403: Only a portal administrator can rename a tag
     *  - 404: No tag with the old name exists in the catalog
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateRoomTag Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-room-tag/
     *
     *
     * @param updateTagRequestDto  (optional)
     * @return [StringWrapper]
     */
    @PUT("api/2.0/files/tags")
    suspend fun updateRoomTag(@Body updateTagRequestDto: UpdateTagRequestDto? = null): Response<StringWrapper>

    /**
     * POST api/2.0/files/logos
     * Upload a room logo image
     * Saves an image in temporary storage and returns its path. This is the first step of setting a room logo, and  no room changes. Then pass the path as `tmpFile` to `POST api/2.0/files/rooms/{id}/logo` with the crop area.  Requires a DocSpace admin or a room admin. Other callers get 403. The call changes data in temporary storage  only, and each call creates a new path. So you can repeat it. Send the image as multipart form data. The call  uses the first file and ignores other parts. It converts the image to PNG and scales it down to fit 1280 by 1280  pixels. The call returns 400 if the request is not a multipart form or has no file. It also returns 400 if the  image is empty, over the size limit, or not a readable PNG or JPEG.
     * Responses:
     *  - 200: The path of the stored temporary image
     *  - 400: The request is not a multipart form or carries no file, or the first file is empty, larger than the portal limit for uploaded images, or not a readable PNG or JPEG image
     *  - 403: Only a room manager or a portal administrator can upload a logo
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for uploadRoomLogo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-room-logo/
     *
     *
     * @param file The image data. (optional)
     * @return [UploadResultWrapper]
     */
    @Multipart
    @POST("api/2.0/files/logos")
    suspend fun uploadRoomLogo(@Part file: MultipartBody.Part? = null): Response<UploadResultWrapper>

}
