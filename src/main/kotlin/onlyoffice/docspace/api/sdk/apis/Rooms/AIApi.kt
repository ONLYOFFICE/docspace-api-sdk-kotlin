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
import onlyoffice.docspace.api.sdk.models.CreateKnowledgeBaseFromRoomRequest
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.FileArrayWrapper
import onlyoffice.docspace.api.sdk.models.KnowledgeBaseCreatingStatusArrayWrapper
import onlyoffice.docspace.api.sdk.models.KnowledgeBaseCreatingStatusWrapper
import onlyoffice.docspace.api.sdk.models.KnowledgeBaseSourceSummaryWrapper
import onlyoffice.docspace.api.sdk.models.LinkAiProjectSourcesRequest
import onlyoffice.docspace.api.sdk.models.SortOrder
import onlyoffice.docspace.api.sdk.models.UnlinkAiProjectSourcesRequest
import onlyoffice.docspace.api.sdk.models.UpdateAiProjectModelRequest

interface AIApi {
    /**
     * POST api/2.0/files/rooms/{id}/knowledgebase
     * Create knowledge base from a room
     * Starts a job that makes a knowledge base from a room and returns the progress record of the job.  Requires `security.CreateKnowledgeBase` of the room to be true for the caller. Other callers get 403.  The call queues work. The knowledge base does not exist yet when the response arrives.  Pass `id` of the answer to `GET api/2.0/files/rooms/knowledgebase/status` and repeat it until `isCompleted` is true.  A non-null `error` means that the job failed or stopped. A failed job deletes its copies and the knowledge base.  It keeps the knowledge base if it holds a folder or a file the job did not copy.  The job fails if the room has no eligible file when it runs. It then creates no knowledge base.  The job copies the current version of every eligible file into the root of the knowledge base.  Folders are not kept. A copy whose name is taken gets a free name.  The source room is not changed. Its members, links, tags, logo, and settings are not carried over.  The job skips a file that it cannot copy and counts it in `skippedCount`.  Each copied file is queued for indexing.  Each call starts a new job, even while other jobs of yours are queued or running.  The job checks the AI agent limit again when it creates the knowledge base. Past the limit, it ends with an `error`.  The call returns 400 if the body cannot be read, or if `title` is missing, blank or too long.  It also returns 400 for a protected room without `confirmProtected`.  Call `GET api/2.0/files/rooms/{id}/knowledgebase/summary` first to see whether the room is protected and has eligible files.  It returns 402 if the portal reached the AI agent limit of its plan.  It also returns 402 if the tariff of the portal is restricted.  It also returns 403 if AI features are turned off on the portal.  If no room has this id, the call returns 404.  Raises the `knowledgeBase.created` webhook once the queued job creates the knowledge base. Raises the `file.copied` webhook for each file the queued job copies. Raises the `file.deleted` webhook for each copy a failed job deletes from a knowledge base it keeps. Raises the `knowledgeBase.deleted` webhook when a failed job deletes the knowledge base it created.
     * Responses:
     *  - 200: The progress record of the new job
     *  - 400: The request body cannot be read or has no `title`, `title` is blank or longer than 170 characters, or the room is protected and `confirmProtected` is not true
     *  - 402: The portal has reached the AI agent limit of its pricing plan, or its tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows
     *  - 403: `security.CreateKnowledgeBase` of the room is false for the caller, or the AI features are turned off on the portal
     *  - 404: No room has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createKnowledgeBaseFromRoom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-knowledge-base-from-room/
     *
     *
     * @param id ID of the room to take the files from, as `GET api/2.0/files/rooms` lists it.
     * @param createKnowledgeBaseFromRoomRequest The parameters of the knowledge base.
     * @return [KnowledgeBaseCreatingStatusWrapper]
     */
    @POST("api/2.0/files/rooms/{id}/knowledgebase")
    suspend fun createKnowledgeBaseFromRoom(@Path("id") id: kotlin.Int, @Body createKnowledgeBaseFromRoomRequest: CreateKnowledgeBaseFromRoomRequest): Response<KnowledgeBaseCreatingStatusWrapper>

    /**
     * GET api/2.0/files/rooms/knowledgebase/status
     * Get the knowledge base creation progress
     * Returns the progress of the jobs that `POST api/2.0/files/rooms/{id}/knowledgebase` started for your account.  Pass `id` to read one job. Without it, the call lists all your jobs, oldest first.  Any signed-in user can call it. The call shows only the jobs of your own account.  The call is read-only. This is the call to poll.  Repeat it until `isCompleted` is true. Then pass `roomId` to `GET api/2.0/files/rooms/{id}` to read the room.  A non-null `error` means that the job failed. The job then deletes the knowledge base and sets `roomId` to -1.  If `roomId` still names a room next to an `error`, the job kept that room.  It keeps a room it cannot delete, or one that holds a folder or a file it did not copy.  From a room it keeps, it deletes the copies it can name. A stopped job may leave some copies.  If the job fails while it creates the knowledge base, `roomId` stays -1, even if the room was saved.  If the worker stops before the job ends, the job deletes nothing. Its record is gone within about 11 minutes.  The record is kept for about 11 minutes after the job ends.  A job that waits in the queue for more than 11 minutes is missing from the list until it ends.  Read with its `id`, it is shown again once it starts.  If you have no job, or none with this `id`, the list is empty.  It returns 403 if AI features are turned off on the portal.  It also returns 402 if the tariff of the portal is restricted.
     * Responses:
     *  - 200: The progress records of the caller's jobs, or of the one named by `id`; empty when there is none
     *  - 402: The tariff of the portal is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows
     *  - 403: The AI features are turned off on the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getKnowledgeBaseCreatingStatus Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-knowledge-base-creating-status/
     *
     *
     * @param id The job to report on, as `id` of the answer that started it. Without it, every job of the caller is reported.  An ID that is not among the caller's jobs gives an empty list, not an error. (optional)
     * @return [KnowledgeBaseCreatingStatusArrayWrapper]
     */
    @GET("api/2.0/files/rooms/knowledgebase/status")
    suspend fun getKnowledgeBaseCreatingStatus(@Query("id") id: kotlin.String? = null): Response<KnowledgeBaseCreatingStatusArrayWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/knowledgebase/summary
     * Get the knowledge base source summary
     * Returns what a knowledge base made from a room would take and what it would leave out.  Requires `security.CreateKnowledgeBase` of the room to be true for the caller. Other callers get 403.  The call is read-only. Call it before `POST api/2.0/files/rooms/{id}/knowledgebase`.  It counts the files at every depth of the room.  Files in the form filling folders of a Form filling room or a Virtual Data Room are left out.  Each skipped file is counted under one reason.  A file the caller cannot read is neither counted nor listed.  If the caller may not copy or download files of the room, every readable file counts as `noAccess`.  The call reads no more than 2000 files of the room, for no more than 20 seconds.  If it stops before the last file, `complete` is false and the counts cover only the files it looked at.  The `files` list names at most 1000 of the counted files, those with the lowest IDs.  The numbers describe the room at the moment of the call. The job counts again when it copies.  It also returns 403 if AI features are turned off on the portal.  If no room has this id, the call returns 404.  It returns 402 if the tariff of the portal is restricted.
     * Responses:
     *  - 200: The files a knowledge base would take from the room and those it would leave out
     *  - 402: The tariff of the portal is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows
     *  - 403: `security.CreateKnowledgeBase` of the room is false for the caller, or the AI features are turned off on the portal
     *  - 404: No room has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getKnowledgeBaseSourceSummary Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-knowledge-base-source-summary/
     *
     *
     * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing.
     * @return [KnowledgeBaseSourceSummaryWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/knowledgebase/summary")
    suspend fun getKnowledgeBaseSourceSummary(@Path("id") id: kotlin.Int): Response<KnowledgeBaseSourceSummaryWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/model
     * Get the AI agent model
     * Returns the AI model selected for the chat of an AI agent, as the ID of an AI model profile.  Requires read access to the agent. Other callers get 403.  The call is read-only and returns only the agent's own choice.  If `profileId` is null, the chat uses the portal-wide model, which this call does not return.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To change the model, use `PUT api/2.0/files/rooms/{id}/model`.
     * Responses:
     *  - 200: The AI model profile selected for the agent, or null when none is selected
     *  - 403: The caller may not read the agent, or the AI features are turned off on the portal
     *  - 404: No AI agent has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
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
     * Get the AI agent sources
     * Returns the skill sets and knowledge bases linked to an AI agent as its sources.  Requires read access to the agent. Other callers get 403.  The call is read-only and returns the two kinds of rooms in separate lists.  Both lists are empty when nothing is linked.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To link sources, use `POST api/2.0/files/rooms/{id}/sources`.  To unlink them, use `DELETE api/2.0/files/rooms/{id}/sources`.
     * Responses:
     *  - 200: The skill sets and knowledge bases linked to the agent
     *  - 403: The caller may not read the agent, or the AI features are turned off on the portal
     *  - 404: No AI agent has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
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
     * Get the AI agents of a room
     * Returns the AI agents that use a knowledge base or skill set as a source, one page at a time.  Requires read access to the room. Other callers get 403.  The call is read-only.  It lists only the agents the caller created or is a member of, for a DocSpace admin too.  So the list can be shorter than `linkedProjectsCount` of the room, which counts every agent.  The call sorts the agents by title.  The total in the answer counts the listed agents of all pages.  A room that no listed agent uses gives an empty list.  An unknown ID or another kind of room, such as an AI agent, returns 404.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To see the sources of an agent, use `GET api/2.0/files/rooms/{id}/sources`.
     * Responses:
     *  - 200: One page of the AI agents that use the room and that the caller may read
     *  - 400: `count` is outside its allowed range or `startIndex` is negative
     *  - 403: The caller may not read the room, or the AI features are turned off on the portal
     *  - 404: No knowledge base or skill set has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomProjects Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-projects/
     *
     *
     * @param id ID of the knowledge base or skill set. Take it from `GET api/2.0/files/rooms` with `searchArea=AiHub`.
     * @param count The size of the page: the maximum number of agents to return. (optional)
     * @param startIndex The number of agents to skip from the start of the list sorted by title. (optional)
     * @return [AiRoomProjectArrayWrapper]
     */
    @GET("api/2.0/files/rooms/{id}/projects")
    suspend fun getRoomProjects(@Path("id") id: kotlin.Int, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<AiRoomProjectArrayWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/skills
     * Get the skills of an AI room
     * Returns the skills of a skill set, or of the skill sets linked to an AI agent.  Requires read access to the room or the agent. Other callers get 403.  The call is read-only.  For an agent, it lists the linked skill sets but no knowledge bases.  It sorts the rooms by title, then by ID.  It sorts the skills of a room by file name, then by `id`.  The call lists a room without skills with an empty `skills` list.  An agent without linked skill sets gives an empty `rooms` list.  An unknown ID or another kind of room, such as a knowledge base, returns 404.  It also returns 403 if AI features are turned off on the portal.  To get the skills of several skill sets, use `GET api/2.0/files/rooms/skills`.
     * Responses:
     *  - 200: The skill sets with their skills
     *  - 403: The caller may not read the room, or the AI features are turned off on the portal
     *  - 404: No active skill set or AI agent has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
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
     * Get the skills of skill sets
     * Returns the skills of several skill sets.  Any signed-in user can call it.  The call is read-only.  It returns only the skill sets that the caller can read.  It leaves out unknown IDs and other kinds of rooms without an error.  Each room appears once, even if its ID repeats.  A room without skills has an empty `skills` list.  The call returns 400 if `roomIds` is empty or has more than 20 items.  It returns 403 if AI features are turned off on the portal.  To get the skills of one room or of an AI agent, use `GET api/2.0/files/rooms/{id}/skills`.
     * Responses:
     *  - 200: The readable skill sets among the requested ones, with their skills
     *  - 400: `roomIds` is empty or longer than 20 items
     *  - 403: The AI features are turned off on the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomsSkills Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-skills/
     *
     *
     * @param roomIds IDs of the skill sets, one `roomIds` query item per room; 1 to 20 items. (optional)
     * @return [AiSkillsWrapper]
     */
    @GET("api/2.0/files/rooms/skills")
    suspend fun getRoomsSkills(@Query("roomIds") roomIds: @JvmSuppressWildcards kotlin.collections.Set<kotlin.Int>? = null): Response<AiSkillsWrapper>

    /**
     * GET api/2.0/files/rooms/{id}/threads/{threadId}/artifacts
     * Get the AI thread artifacts
     * Returns the artifacts of a thread of an AI agent, one page at a time.  They are the files that the chat tools created in the thread.  Requires read access to the agent. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no artifacts yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI agent or thread.  A thread of another user also returns 404, even to the agent owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the user sent with the messages of the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/attachments`.
     * Responses:
     *  - 200: The artifacts of the thread
     *  - 400: `count` is outside its allowed range or `startIndex` is negative
     *  - 403: The caller may not read the agent, or the AI features are turned off on the portal
     *  - 404: No AI agent has this id, or it has no such thread of the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getThreadArtifacts Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-artifacts/
     *
     *
     * @param id ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms.
     * @param threadId ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID.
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
     * Returns the attachments of a thread of an AI agent, one page at a time.  They are the files that the user sent with the messages of the thread.  Requires read access to the agent. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no attachments yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI agent or thread.  A thread of another user also returns 404, even to the agent owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the chat tools created in the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/artifacts`.
     * Responses:
     *  - 200: The attachments of the thread
     *  - 400: `count` is outside its allowed range or `startIndex` is negative
     *  - 403: The caller may not read the agent, or the AI features are turned off on the portal
     *  - 404: No AI agent has this id, or it has no such thread of the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getThreadAttachments Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-attachments/
     *
     *
     * @param id ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms.
     * @param threadId ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID.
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
     * Link sources to an AI agent
     * Links skill sets and knowledge bases to an AI agent as its sources.  Every agent member then gets read access to these rooms.  A member with a higher role in a room keeps that role.  Requires the right to manage the agent. Other callers get 403, including members with read access only.  Each listed room must be a skill set or knowledge base the caller can read.  Read access that comes only from a membership of another agent does not count.  If any room fails this check, the call returns 400 and links nothing.  The call changes data and skips rooms that are already linked.  So you can repeat it with the same body.  It returns 400 if `roomIds` is empty or too long.  It also returns 400 if the agent would hold more than 20 rooms of one kind.  If the ID is not an AI agent, the call returns 404.  AI features turned off on the portal also return 403.  To see the linked sources, use `GET api/2.0/files/rooms/{id}/sources`.  Raises the `agent.updated` webhook for the AI agent, only when the call links a new source.
     * Responses:
     *  - 204: The sources are linked
     *  - 400: `roomIds` is empty or longer than 40 items, a room is not an active skill set or knowledge base the caller can read other than through another agent, or the agent would hold more than 20 rooms of one kind
     *  - 403: The caller may not edit the agent, or the AI features are turned off on the portal
     *  - 404: No AI agent has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for linkProjectSources Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-project-sources/
     *
     *
     * @param id ID of the agent.
     * @param linkAiProjectSourcesRequest The rooms to link.
     * @return [Unit]
     */
    @POST("api/2.0/files/rooms/{id}/sources")
    suspend fun linkProjectSources(@Path("id") id: kotlin.Int, @Body linkAiProjectSourcesRequest: LinkAiProjectSourcesRequest): Response<Unit>

    /**
     * PUT api/2.0/files/rooms/{id}/model
     * Set the AI agent model
     * Selects the AI model that answers in the chat of an AI agent.  The new choice replaces the previous one for every agent member.  Requires the right to manage the agent. Other callers get 403, including members with read access only.  The call changes data, and a repeated call with the same body changes nothing.  No call clears the selection and returns the agent to the portal-wide model.  The call returns 400 for an invalid body or an unknown `profileId`.  It also returns 400 if the profile serves only other tasks, such as image generation.  If the ID is not an AI agent, the call returns 404.  AI features turned off on the portal also return 403.  Raises the `agent.updated` webhook for the AI agent, only when the call selects another model.
     * Responses:
     *  - 200: The AI model profile now selected for the agent
     *  - 400: The request body cannot be read or has no `profileId`, the portal has no AI model profile with this id, or the profile cannot be used for chat
     *  - 403: The caller may not edit the agent, or the AI features are turned off on the portal
     *  - 404: No AI agent has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setProjectModel Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-project-model/
     *
     *
     * @param id ID of the agent.
     * @param updateAiProjectModelRequest The model to set.
     * @return [AiProjectModelWrapper]
     */
    @PUT("api/2.0/files/rooms/{id}/model")
    suspend fun setProjectModel(@Path("id") id: kotlin.Int, @Body updateAiProjectModelRequest: UpdateAiProjectModelRequest): Response<AiProjectModelWrapper>

    /**
     * DELETE api/2.0/files/rooms/{id}/sources
     * Unlink sources from an AI agent
     * Unlinks skill sets and knowledge bases from an AI agent.  Agent members then lose the read access that the link gave them.  The rooms themselves do not change.  Requires the right to manage the agent. Other callers get 403, even a manager of the listed rooms.  The call does not check rights on the rooms.  The call changes data and ignores IDs that are not linked to the agent.  So you can repeat it with the same body.  The call returns 400 if `roomIds` is empty or too long.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To see the linked sources, use `GET api/2.0/files/rooms/{id}/sources`.  Raises the `agent.updated` webhook for the AI agent, only when the call unlinks a linked source.
     * Responses:
     *  - 204: The sources are unlinked
     *  - 400: `roomIds` is empty or longer than 40 items
     *  - 403: The caller may not edit the agent, or the AI features are turned off on the portal
     *  - 404: No AI agent has this id
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unlinkProjectSources Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-project-sources/
     *
     *
     * @param id ID of the agent.
     * @param unlinkAiProjectSourcesRequest The rooms to unlink.
     * @return [Unit]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/rooms/{id}/sources", hasBody = true)
    suspend fun unlinkProjectSources(@Path("id") id: kotlin.Int, @Body unlinkAiProjectSourcesRequest: UnlinkAiProjectSourcesRequest): Response<Unit>

}
