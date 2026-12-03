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

import onlyoffice.docspace.api.sdk.models.AiProjectModelWrapper
import onlyoffice.docspace.api.sdk.models.AiProjectSourcesWrapper
import onlyoffice.docspace.api.sdk.models.AiRoomProjectArrayWrapper
import onlyoffice.docspace.api.sdk.models.AiSkillsWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.FileArrayWrapper
import onlyoffice.docspace.api.sdk.models.LinkAiProjectSourcesRequest
import onlyoffice.docspace.api.sdk.models.SortOrder
import onlyoffice.docspace.api.sdk.models.UnlinkAiProjectSourcesRequest
import onlyoffice.docspace.api.sdk.models.UpdateAiProjectModelRequest

interface AIApi {
    /**
     * GET api/2.0/files/rooms/{id}/model
     * Get the AI project model
     * Returns the AI model selected for the chat of an AI project, as the ID of an AI model profile.  Requires read access to the project. Other callers get 403.  The call is read-only and returns only the project's own choice.  If `profileId` is null, the chat uses the portal-wide model, which this call does not return.  If the ID is not an AI project, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To change the model, use `PUT api/2.0/files/rooms/{id}/model`.
     * Responses:
     *  - 200: The AI model profile selected for the project, or null when none is selected
     *  - 403: The caller may not read the project, or the AI features are turned off on the portal
     *  - 404: No AI project has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for getProjectModel Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-project-model/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [AiProjectModelWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/model")
    suspend fun getProjectModel(@Path("id") id: kotlin.Int): Response<AiProjectModelWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/sources
     * Get the AI project sources
     * Returns the Instructions and Knowledge rooms linked to an AI project as its sources.  Requires read access to the project. Other callers get 403.  The call is read-only and returns the two kinds of rooms in separate lists.  Both lists are empty when nothing is linked.  If the ID is not an AI project, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To link rooms, use `POST api/2.0/files/rooms/{id}/sources`.  To unlink them, use `DELETE api/2.0/files/rooms/{id}/sources`.
     * Responses:
     *  - 200: The Instructions and Knowledge rooms linked to the project
     *  - 403: The caller may not read the project, or the AI features are turned off on the portal
     *  - 404: No AI project has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for getProjectSources Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-project-sources/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [AiProjectSourcesWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/sources")
    suspend fun getProjectSources(@Path("id") id: kotlin.Int): Response<AiProjectSourcesWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/projects
     * Get the AI projects of a room
     * Returns the AI projects that use a Knowledge or an Instructions room as a source, one page at a time.  Requires read access to the room. Other callers get 403.  The call is read-only.  It lists only the projects the caller may read.  A DocSpace admin reads every project.  Other callers read the projects they created or are members of.  So the list can be shorter than `linkedProjectsCount` of the room, which counts every project.  The call sorts the projects by title.  The total in the answer counts the listed projects of all pages.  A room that no listed project uses gives an empty list.  An unknown ID or another kind of room, such as an AI project, returns 404.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To see the rooms that a project uses, use `GET api/2.0/files/rooms/{id}/sources`.
     * Responses:
     *  - 200: One page of the AI projects that use the room and that the caller may read
     *  - 400: `count` is outside its allowed range or `startIndex` is negative
     *  - 403: The caller may not read the room, or the AI features are turned off on the portal
     *  - 404: No Knowledge or Instructions room has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for getRoomProjects Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-projects/
     *
     *
     * @param id ID of the Knowledge or Instructions room. Take it from `GET api/2.0/files/rooms` with `searchArea=AiHub`.
     * @param count The size of the page: the maximum number of projects to return. (optional)
     * @param startIndex The number of projects to skip from the start of the list sorted by title. (optional)
     * @return [AiRoomProjectArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/projects")
    suspend fun getRoomProjects(@Path("id") id: kotlin.Int, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<AiRoomProjectArrayWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/skills
     * Get the skills of an AI room
     * Returns the skills of an Instructions room, or of the Instructions rooms linked to an AI project.  Requires read access to the room or the project. Other callers get 403.  The call is read-only.  For a project, it lists the linked Instructions rooms but no Knowledge rooms.  It sorts the rooms by title, then by ID.  It sorts the skills of a room by file name, then by `id`.  The call lists a room without skills with an empty `skills` list.  A project without linked Instructions rooms gives an empty `rooms` list.  An unknown ID or another kind of room, such as a Knowledge room, returns 404.  It also returns 403 if AI features are turned off on the portal.  To get the skills of several Instructions rooms, use `GET api/2.0/files/rooms/skills`.
     * Responses:
     *  - 200: The Instructions rooms with their skills
     *  - 403: The caller may not read the room, or the AI features are turned off on the portal
     *  - 404: No active Instructions room or AI project has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for getRoomSkills Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-skills/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [AiSkillsWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/skills")
    suspend fun getRoomSkills(@Path("id") id: kotlin.Int): Response<AiSkillsWrapper>

    /**
     * GET api/2.0/files/rooms/skills
     * Get the skills of Instructions rooms
     * Returns the skills of several Instructions rooms.  Any signed-in user can call it.  The call is read-only.  It returns only the Instructions rooms that the caller can read.  It leaves out unknown IDs and other kinds of rooms without an error.  Each room appears once, even if its ID repeats.  A room without skills has an empty `skills` list.  The call returns 400 if `roomIds` is empty or has more than 20 items.  It returns 403 if AI features are turned off on the portal.  To get the skills of one room or of an AI project, use `GET api/2.0/files/rooms/{id}/skills`.
     * Responses:
     *  - 200: The readable Instructions rooms among the requested ones, with their skills
     *  - 400: `roomIds` is empty or longer than 20 items
     *  - 403: The AI features are turned off on the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for getRoomsSkills Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-skills/
     *
     *
     * @param roomIds IDs of the Instructions rooms, one `roomIds` query item per room; 1 to 20 items. (optional)
     * @return [AiSkillsWrapper]
     */
    @GET("api/2.0/files/rooms/skills")
    suspend fun getRoomsSkills(@Query("roomIds") roomIds: @JvmSuppressWildcards kotlin.collections.Set<kotlin.Int>? = null): Response<AiSkillsWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/threads/{threadId}/artifacts
     * Get the AI thread artifacts
     * Returns the artifacts of a thread in an AI project, one page at a time.  They are the files that the chat tools created in the thread.  Requires read access to the project. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no artifacts yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI project or thread.  A thread of another user also returns 404, even to the project owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the user sent with the messages of the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/attachments`.
     * Responses:
     *  - 200: The artifacts of the thread
     *  - 400: `count` is outside its allowed range or `startIndex` is negative
     *  - 403: The caller may not read the project, or the AI features are turned off on the portal
     *  - 404: No AI project has this id, or it has no such thread of the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for getThreadArtifacts Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-artifacts/
     *
     *
     * @param id ID of the AI project the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI projects together with the other AI rooms.
     * @param threadId ID of a thread the caller started in the project. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the project ID.
     * @param count The maximum number of files to return. (optional)
     * @param startIndex The number of files to skip. (optional)
     * @param sortBy The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies. (optional)
     * @param sortOrder The sort order. (optional)
     * @param filterValue The text to search for in the file titles. (optional)
     * @return [FileArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/threads/{threadId}/artifacts")
    suspend fun getThreadArtifacts(@Path("id") id: kotlin.Int, @Path("threadId") threadId: java.util.UUID, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<FileArrayWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/threads/{threadId}/attachments
     * Get the AI thread attachments
     * Returns the attachments of a thread in an AI project, one page at a time.  They are the files that the user sent with the messages of the thread.  Requires read access to the project. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no attachments yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI project or thread.  A thread of another user also returns 404, even to the project owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the chat tools created in the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/artifacts`.
     * Responses:
     *  - 200: The attachments of the thread
     *  - 400: `count` is outside its allowed range or `startIndex` is negative
     *  - 403: The caller may not read the project, or the AI features are turned off on the portal
     *  - 404: No AI project has this id, or it has no such thread of the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for getThreadAttachments Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-attachments/
     *
     *
     * @param id ID of the AI project the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI projects together with the other AI rooms.
     * @param threadId ID of a thread the caller started in the project. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the project ID.
     * @param count The maximum number of files to return. (optional)
     * @param startIndex The number of files to skip. (optional)
     * @param sortBy The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies. (optional)
     * @param sortOrder The sort order. (optional)
     * @param filterValue The text to search for in the file titles. (optional)
     * @return [FileArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/threads/{threadId}/attachments")
    suspend fun getThreadAttachments(@Path("id") id: kotlin.Int, @Path("threadId") threadId: java.util.UUID, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<FileArrayWrapper>

    /**
     * POST api/2.0/files/rooms/{id}/sources
     * Link sources to an AI project
     * Links Instructions and Knowledge rooms to an AI project as its sources.  Every project member then gets read access to these rooms.  A member with a higher role in a room keeps that role.  Requires the right to manage the project. Other callers get 403, including members with read access only.  Each listed room must be an Instructions or Knowledge room the caller can read.  Read access that comes only from a membership of another project does not count.  If any room fails this check, the call returns 400 and links nothing.  The call changes data and skips rooms that are already linked.  So you can repeat it with the same body.  It returns 400 if `roomIds` is empty or too long.  It also returns 400 if the project would hold more than 20 rooms of one kind.  If the ID is not an AI project, the call returns 404.  AI features turned off on the portal also return 403.  To see the linked rooms, use `GET api/2.0/files/rooms/{id}/sources`.
     * Responses:
     *  - 204: The rooms are linked
     *  - 400: `roomIds` is empty or longer than 40 items, a room is not an active Instructions or Knowledge room the caller can read other than through another project, or the project would hold more than 20 rooms of one kind
     *  - 403: The caller may not edit the project, or the AI features are turned off on the portal
     *  - 404: No AI project has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for linkProjectSources Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-project-sources/
     *
     *
     * @param id ID of the project.
     * @param linkAiProjectSourcesRequest The rooms to link.
     * @return [Unit]
     */
    @POST("api/2.0/files/rooms/{id}/sources")
    suspend fun linkProjectSources(@Path("id") id: kotlin.Int, @Body linkAiProjectSourcesRequest: LinkAiProjectSourcesRequest): Response<Unit>

    /**
     * PUT api/2.0/files/rooms/{id}/model
     * Set the AI project model
     * Selects the AI model that answers in the chat of an AI project.  The new choice replaces the previous one for every project member.  Requires the right to manage the project. Other callers get 403, including members with read access only.  The call changes data, and you can repeat it with the same body.  No call clears the selection and returns the project to the portal-wide model.  The call returns 400 for an invalid body or an unknown `profileId`.  It also returns 400 if the profile serves only other tasks, such as image generation.  If the ID is not an AI project, the call returns 404.  AI features turned off on the portal also return 403.
     * Responses:
     *  - 200: The AI model profile now selected for the project
     *  - 400: The request body cannot be read or has no `profileId`, the portal has no AI model profile with this id, or the profile cannot be used for chat
     *  - 403: The caller may not edit the project, or the AI features are turned off on the portal
     *  - 404: No AI project has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for setProjectModel Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-project-model/
     *
     *
     * @param id ID of the project.
     * @param updateAiProjectModelRequest The model to set.
     * @return [AiProjectModelWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/model")
    suspend fun setProjectModel(@Path("id") id: kotlin.Int, @Body updateAiProjectModelRequest: UpdateAiProjectModelRequest): Response<AiProjectModelWrapper>

    /**
     * DELETE api/2.0/files/rooms/{id}/sources
     * Unlink sources from an AI project
     * Unlinks Instructions and Knowledge rooms from an AI project.  Project members then lose the read access that the link gave them.  The rooms themselves do not change.  Requires the right to manage the project. Other callers get 403, even a manager of the listed rooms.  The call does not check rights on the rooms.  The call changes data and ignores IDs that are not linked to the project.  So you can repeat it with the same body.  The call returns 400 if `roomIds` is empty or too long.  If the ID is not an AI project, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To see the linked rooms, use `GET api/2.0/files/rooms/{id}/sources`.
     * Responses:
     *  - 204: The rooms are unlinked
     *  - 400: `roomIds` is empty or longer than 40 items
     *  - 403: The caller may not edit the project, or the AI features are turned off on the portal
     *  - 404: No AI project has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the reverse proxy, response body may be HTML and not JSON.
     *  - 503: Service Unavailable. Returned by the reverse proxy, response body may be HTML and not JSON.
     *
     * REST API Reference for unlinkProjectSources Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-project-sources/
     *
     *
     * @param id ID of the project.
     * @param unlinkAiProjectSourcesRequest The rooms to unlink.
     * @return [Unit]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/rooms/{id}/sources", hasBody = true)
    suspend fun unlinkProjectSources(@Path("id") id: kotlin.Int, @Body unlinkAiProjectSourcesRequest: UnlinkAiProjectSourcesRequest): Response<Unit>

}
