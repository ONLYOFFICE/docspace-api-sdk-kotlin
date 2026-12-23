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


package onlyoffice.docspace.api.sdk.apis.Files

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.FolderArrayWrapper
import onlyoffice.docspace.api.sdk.models.UpdateRoomsQuotaRequestDto
import onlyoffice.docspace.api.sdk.models.UpdateRoomsRoomIdsRequestDto

interface QuotaApi {
    /**
     * PUT api/2.0/files/rooms/resetquota
     * Reset the room quota limit
     * Restores the default room quota of the portal on each listed room. AI projects, Knowledge rooms and  Instructions rooms get the default AI agent quota instead. It returns the updated rooms in the order of  `roomIds`. This does not remove the limit. The room then follows the portal default, which a  DocSpace admin can change at any time. Requires the room manager role in each room. Other callers get 403.  The call changes data, and you can repeat it with the same body. The call skips unknown rooms and rooms in  third-party storage. The call is not atomic. If a room fails, the rooms before it keep the default, and the  rest keep their limit. It returns 403 if the room quota feature is off, or a room is in Trash or the archive.  For AI projects, Knowledge rooms and Instructions rooms, it checks the AI agent quota feature instead. To give  the rooms their own value, use `PUT api/2.0/files/rooms/roomquota`. To remove the custom limit, send a  `quota` of `-1` to `PUT api/2.0/files/rooms/{id}`. If a number in  `roomIds` is not a 32-bit integer, the call returns 400.  Raises the `room.updated` webhook for every listed room, even when its quota does not change. Raises the `agent.updated` webhook instead for a listed AI agent. Raises the `skillSet.updated` webhook instead for a listed skill set. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base. Raises the `folder.updated` webhook instead for a listed ID that is a folder, not a room.
     * Responses:
     *  - 200: The rooms as they are after the default limit was restored
     *  - 400: The request body cannot be read, or a number in `roomIds` is not a 32-bit integer
     *  - 403: The storage quota for rooms (for an AI project, a Knowledge room or an Instructions room, for AI agents) is turned off, or the caller may not edit a listed room or it lies in Trash or in the archive
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for resetRoomQuota Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-room-quota/
     *
     *
     * @param updateRoomsRoomIdsRequestDto  (optional)
     * @return [FolderArrayWrapper]
     */
    @PUT("api/2.0/files/rooms/resetquota")
    suspend fun resetRoomQuota(@Body updateRoomsRoomIdsRequestDto: UpdateRoomsRoomIdsRequestDto? = null): Response<FolderArrayWrapper>

    /**
     * PUT api/2.0/files/rooms/roomquota
     * Change the room quota limit
     * Sets one custom storage limit, in bytes, on each listed room. It returns the updated rooms in the order of  `roomIds`. Requires the room manager role in each room. Other callers get 403. The call changes data, and you  can repeat it with the same body. A room that already has this limit stays the same and is still returned.  The call skips unknown rooms and rooms in third-party storage. The call is not atomic. If a room fails, the  rooms before it keep the new limit. So check each room after a failed call. The call returns 403 if the room  quota feature is turned off, or `quota` exceeds the portal storage limit. For AI projects, Knowledge rooms  and Instructions rooms, it checks the AI agent quota feature instead. It also returns 403 for a room in Trash  or in the archive. To restore the portal default, use `PUT api/2.0/files/rooms/resetquota`. To remove the  custom limit, send a `quota` of `-1` to `PUT api/2.0/files/rooms/{id}`. If a number in  `roomIds` is not a 32-bit integer, the call returns 400.  Raises the `room.updated` webhook for every listed room, even when its quota does not change. Raises the `agent.updated` webhook instead for a listed AI agent. Raises the `skillSet.updated` webhook instead for a listed skill set. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base. Raises the `folder.updated` webhook instead for a listed ID that is a folder, not a room.
     * Responses:
     *  - 200: The rooms as they are after the new limit was applied
     *  - 400: The request body cannot be read, or a number in `roomIds` is not a 32-bit integer
     *  - 403: The storage quota for rooms (for an AI project, a Knowledge room or an Instructions room, for AI agents) is turned off, `quota` exceeds the storage limit of the portal, or the caller may not edit a listed room or it lies in Trash or in the archive
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateRoomsQuota Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-rooms-quota/
     *
     *
     * @param updateRoomsQuotaRequestDto  (optional)
     * @return [FolderArrayWrapper]
     */
    @PUT("api/2.0/files/rooms/roomquota")
    suspend fun updateRoomsQuota(@Body updateRoomsQuotaRequestDto: UpdateRoomsQuotaRequestDto? = null): Response<FolderArrayWrapper>

}
