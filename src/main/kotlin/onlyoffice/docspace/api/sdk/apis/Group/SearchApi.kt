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


package onlyoffice.docspace.api.sdk.apis.Group

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.GroupArrayWrapper

interface SearchApi {
    /**
     * GET api/2.0/group/file/{id}
     * Search groups for a file
     * Returns the portal groups for sharing the file. The `shared` field tells whether a group already has access. A  group with access to a parent folder also counts. The list also has the system group Everyone. A user or a guest  gets only that group. Requires the right to change access to the file. Other callers get 403. If no file has the  ID, the call returns 404. The call is read-only. It sorts the groups by name and pages them by `count` and  `startIndex`, with a total count. An empty `filterValue` returns every group. Otherwise, the call keeps the groups  whose name contains the value, in any case. With `excludeShared`, the call returns only the groups without access.  The call returns 400 if `count` is outside 1 to 100. To search users and groups together, use `GET  api/2.0/accounts/file/{id}/search`.
     * Responses:
     *  - 200: The matching groups, each with its access state for the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No file has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGroupsWithFilesShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-with-files-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param excludeShared Keeps only the groups that do not have access to the entry yet, which is the set to offer when granting  access. Every returned entry then has `shared` set to false; without the flag every matching group comes back  and `shared` tells them apart. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. (optional)
     * @param filterValue The text to match against the group name. Omit it to get every group the caller may grant access to. (optional)
     * @return [GroupArrayWrapper]
     */
    @GET("api/2.0/group/file/{id}")
    suspend fun getGroupsWithFilesShared(@Path("id") id: kotlin.Int, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<GroupArrayWrapper>

    /**
     * GET api/2.0/group/file/{id}
     * Search groups for a file (third-party storage)
     * Returns the portal groups for sharing the file. The `shared` field tells whether a group already has access. A  group with access to a parent folder also counts. The list also has the system group Everyone. A user or a guest  gets only that group. Requires the right to change access to the file. Other callers get 403. If no file has the  ID, the call returns 404. The call is read-only. It sorts the groups by name and pages them by `count` and  `startIndex`, with a total count. An empty `filterValue` returns every group. Otherwise, the call keeps the groups  whose name contains the value, in any case. With `excludeShared`, the call returns only the groups without access.  The call returns 400 if `count` is outside 1 to 100. To search users and groups together, use `GET  api/2.0/accounts/file/{id}/search`.
     * Responses:
     *  - 200: The matching groups, each with its access state for the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No file has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGroupsWithFilesShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-with-files-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param excludeShared Keeps only the groups that do not have access to the entry yet, which is the set to offer when granting  access. Every returned entry then has `shared` set to false; without the flag every matching group comes back  and `shared` tells them apart. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. (optional)
     * @param filterValue The text to match against the group name. Omit it to get every group the caller may grant access to. (optional)
     * @return [GroupArrayWrapper]
     */
    @GET("api/2.0/group/file/{id}")
    suspend fun getGroupsWithFilesShared(@Path("id") id: kotlin.String, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<GroupArrayWrapper>

    /**
     * GET api/2.0/group/folder/{id}
     * Search groups for a folder
     * Returns the portal groups for sharing the folder. The `shared` field tells whether a group already has access. A  group with access to a parent folder also counts. The list also has the system group Everyone. A user or a guest  gets only that group. Requires the right to change access to the folder. Other callers get 403. If no folder has  the ID, the call returns 404. The call is read-only. It sorts the groups by name and pages them by `count` and  `startIndex`, with a total count. An empty `filterValue` returns every group. Otherwise, the call keeps the groups  whose name contains the value, in any case. With `excludeShared`, the call returns only the groups without access.  The call returns 400 if `count` is outside 1 to 100. To search users and groups together, use `GET  api/2.0/accounts/folder/{id}/search`.
     * Responses:
     *  - 200: The matching groups, each with its access state for the folder
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No folder has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGroupsWithFoldersShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-with-folders-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param excludeShared Keeps only the groups that do not have access to the entry yet, which is the set to offer when granting  access. Every returned entry then has `shared` set to false; without the flag every matching group comes back  and `shared` tells them apart. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. (optional)
     * @param filterValue The text to match against the group name. Omit it to get every group the caller may grant access to. (optional)
     * @return [GroupArrayWrapper]
     */
    @GET("api/2.0/group/folder/{id}")
    suspend fun getGroupsWithFoldersShared(@Path("id") id: kotlin.Int, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<GroupArrayWrapper>

    /**
     * GET api/2.0/group/folder/{id}
     * Search groups for a folder (third-party storage)
     * Returns the portal groups for sharing the folder. The `shared` field tells whether a group already has access. A  group with access to a parent folder also counts. The list also has the system group Everyone. A user or a guest  gets only that group. Requires the right to change access to the folder. Other callers get 403. If no folder has  the ID, the call returns 404. The call is read-only. It sorts the groups by name and pages them by `count` and  `startIndex`, with a total count. An empty `filterValue` returns every group. Otherwise, the call keeps the groups  whose name contains the value, in any case. With `excludeShared`, the call returns only the groups without access.  The call returns 400 if `count` is outside 1 to 100. To search users and groups together, use `GET  api/2.0/accounts/folder/{id}/search`.
     * Responses:
     *  - 200: The matching groups, each with its access state for the folder
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No folder has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGroupsWithFoldersShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-with-folders-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param excludeShared Keeps only the groups that do not have access to the entry yet, which is the set to offer when granting  access. Every returned entry then has `shared` set to false; without the flag every matching group comes back  and `shared` tells them apart. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. (optional)
     * @param filterValue The text to match against the group name. Omit it to get every group the caller may grant access to. (optional)
     * @return [GroupArrayWrapper]
     */
    @GET("api/2.0/group/folder/{id}")
    suspend fun getGroupsWithFoldersShared(@Path("id") id: kotlin.String, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<GroupArrayWrapper>

    /**
     * GET api/2.0/group/room/{id}
     * Search groups for a room
     * Returns the portal groups for sharing the room. The `shared` field tells whether a group already has access. The  list also has the system group Everyone. Requires the right to change access to the room. Other callers get 403.  If no room has the ID, the call returns 404. The call is read-only. It sorts the groups by name and pages them by  `count` and `startIndex`, with a total count. An empty `filterValue` returns every group. Otherwise, the call  keeps the groups whose name contains the value, in any case. With `excludeShared`, the call returns only the  groups without access. The call returns 400 if `count` is outside 1 to 100. To search users and groups together,  use `GET api/2.0/accounts/room/{id}/search`.
     * Responses:
     *  - 200: The matching groups, each with its access state for the room
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No room has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGroupsWithRoomsShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-with-rooms-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param excludeShared Keeps only the groups that do not have access to the entry yet, which is the set to offer when granting  access. Every returned entry then has `shared` set to false; without the flag every matching group comes back  and `shared` tells them apart. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. (optional)
     * @param filterValue The text to match against the group name. Omit it to get every group the caller may grant access to. (optional)
     * @return [GroupArrayWrapper]
     */
    @GET("api/2.0/group/room/{id}")
    suspend fun getGroupsWithRoomsShared(@Path("id") id: kotlin.Int, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<GroupArrayWrapper>

    /**
     * GET api/2.0/group/room/{id}
     * Search groups for a room (third-party storage)
     * Returns the portal groups for sharing the room. The `shared` field tells whether a group already has access. The  list also has the system group Everyone. Requires the right to change access to the room. Other callers get 403.  If no room has the ID, the call returns 404. The call is read-only. It sorts the groups by name and pages them by  `count` and `startIndex`, with a total count. An empty `filterValue` returns every group. Otherwise, the call  keeps the groups whose name contains the value, in any case. With `excludeShared`, the call returns only the  groups without access. The call returns 400 if `count` is outside 1 to 100. To search users and groups together,  use `GET api/2.0/accounts/room/{id}/search`.
     * Responses:
     *  - 200: The matching groups, each with its access state for the room
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No room has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGroupsWithRoomsShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-with-rooms-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param excludeShared Keeps only the groups that do not have access to the entry yet, which is the set to offer when granting  access. Every returned entry then has `shared` set to false; without the flag every matching group comes back  and `shared` tells them apart. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. (optional)
     * @param filterValue The text to match against the group name. Omit it to get every group the caller may grant access to. (optional)
     * @return [GroupArrayWrapper]
     */
    @GET("api/2.0/group/room/{id}")
    suspend fun getGroupsWithRoomsShared(@Path("id") id: kotlin.String, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<GroupArrayWrapper>

}
