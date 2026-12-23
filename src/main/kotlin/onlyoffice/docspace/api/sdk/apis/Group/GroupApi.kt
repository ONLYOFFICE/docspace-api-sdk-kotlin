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
import onlyoffice.docspace.api.sdk.models.GroupRequestDto
import onlyoffice.docspace.api.sdk.models.GroupSummaryArrayWrapper
import onlyoffice.docspace.api.sdk.models.GroupWrapper
import onlyoffice.docspace.api.sdk.models.MembersRequest
import onlyoffice.docspace.api.sdk.models.SetManagerRequest
import onlyoffice.docspace.api.sdk.models.SortOrder
import onlyoffice.docspace.api.sdk.models.UpdateGroupRequest

interface GroupApi {
    /**
     * POST api/2.0/group
     * Add a new group
     * Creates a group with a name and, optionally, a manager and members. The manager also becomes a member.  Requires a DocSpace admin. Other callers get 403. A room admin can read groups but also gets 403 here. The  call changes data. Do not repeat it. Group names are not unique, so each call creates another group. The  response is the new group with its members. The call returns 400 if the name is missing, blank, or too long.  It also returns 400 if the manager or any member is a guest, a disabled account, or an unknown ID. In that  case, the call creates nothing.  Raises the `group.created` webhook once for the new group, without `user.*` webhooks for its members.
     * Responses:
     *  - 200: The new group, with its members
     *  - 400: The request body cannot be read or has no `groupName`, the group name is `null`, blank or longer than 128 characters, or one of the listed members or the manager is a guest, is disabled or does not exist
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for addGroup Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-group/
     *
     *
     * @param groupRequestDto  (optional)
     * @return [GroupWrapper]
     */
    @POST("api/2.0/group")
    suspend fun addGroup(@Body groupRequestDto: GroupRequestDto? = null): Response<GroupWrapper>

    /**
     * PUT api/2.0/group/{id}/members
     * Add group members
     * Adds the listed accounts to a group and keeps its current members. Requires a DocSpace admin. Other callers  get 403. A room admin can read groups but also gets 403 here. The call changes data. You can repeat it with  the same body. The call skips a guest, a disabled account, an unknown ID, and a current member. An empty list  changes nothing. The response is the group with its members after the call. If no group has this ID, the call  returns 404. This call does not change the manager. To set the manager, use  `PUT api/2.0/group/{id}/manager`. To replace all members, use `POST api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the call adds an account, without `user.*` webhooks for it.
     * Responses:
     *  - 200: The group with its members after the addition
     *  - 403: No permissions to perform this action
     *  - 404: No group has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for addMembersTo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-members-to/
     *
     *
     * @param id The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404.
     * @param membersRequest The accounts to add, replace with, or remove.
     * @return [GroupWrapper]
     */
    @PUT("api/2.0/group/{id}/members")
    suspend fun addMembersTo(@Path("id") id: java.util.UUID, @Body membersRequest: MembersRequest): Response<GroupWrapper>

    /**
     * DELETE api/2.0/group/{id}
     * Delete a group
     * Deletes a group and removes its access to rooms, folders, and files. Members who had access only through the  group lose it. The call keeps the accounts of the members. Requires a DocSpace admin. Other callers get 403.  The deletion cannot be undone. A repeated call returns 404. The call returns 204 with no body. If no group  has this ID, the call returns 404. To empty a group without deleting it, use  `DELETE api/2.0/group/{id}/members`.  Raises the `group.deleted` webhook once for the deleted group, without `user.*` webhooks for its former members.
     * Responses:
     *  - 204: The group is deleted. No content is returned
     *  - 403: No permissions to perform this action
     *  - 404: No group has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteGroup Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-group/
     *
     *
     * @param id The ID of the group to delete, taken from the route. It has to be a group that has not been deleted already,  otherwise the operation answers 404.
     * @return [Unit]
     */
    @DELETE("api/2.0/group/{id}")
    suspend fun deleteGroup(@Path("id") id: java.util.UUID): Response<Unit>

    /**
     * GET api/2.0/group/{id}
     * Get a group
     * Returns one group by its ID, with its name, its manager, and its members. Requires a DocSpace admin or a room  admin. Other callers get 403. The call is read-only. Set `includeMembers` to false to leave out the members  of a large group. If no group has this ID or the group is deleted, the call returns 404. To find a group by  name, use `GET api/2.0/group`.
     * Responses:
     *  - 200: The group, with its members when includeMembers was set
     *  - 403: No permissions to perform this action
     *  - 404: No group has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGroup Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-group/
     *
     *
     * @param id The ID of the group to read, taken from the route. It has to be a group that has not been deleted, otherwise  the operation answers 404.
     * @param includeMembers Whether to fill in the member list of the group. It defaults to true, so set it to false when only the name  and the manager are needed and the group may be large. (optional)
     * @return [GroupWrapper]
     */
    @GET("api/2.0/group/{id}")
    suspend fun getGroup(@Path("id") id: java.util.UUID, @Query("includeMembers") includeMembers: kotlin.Boolean? = null): Response<GroupWrapper>

    /**
     * GET api/2.0/group/user/{userId}
     * Get user groups
     * Returns all groups that an account belongs to, as ID and name pairs. Requires a DocSpace admin or a room  admin. Other callers get 403, even for their own groups. The call is read-only and does not page the list.  The entries have no manager and no members. An empty list means the account is in no group or does not  exist. To read one group in full, use `GET api/2.0/group/{id}`.
     * Responses:
     *  - 200: The groups the account belongs to, as ID and name pairs
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGroupByUserId Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-group-by-user-id/
     *
     *
     * @param userId The ID of the account whose groups are listed, taken from the route. An ID that matches no account yields an  empty list rather than 404.
     * @return [GroupSummaryArrayWrapper]
     */
    @GET("api/2.0/group/user/{userId}")
    suspend fun getGroupByUserId(@Path("userId") userId: java.util.UUID): Response<GroupSummaryArrayWrapper>

    /**
     * GET api/2.0/group
     * Get groups
     * Returns the groups of the portal, one page at a time. Each entry has the ID, the name, and the manager, but no  members. Requires a DocSpace admin or a room admin. Other callers get 403. The call is read-only. The  response reports the total number of matching groups, so you can page with `count` and `startIndex`. The  call matches `filterValue` against any part of the group name and ignores case. With `userId`, it keeps only  the groups of that account. With `manager` set to true, it keeps only the groups that account manages. An  unknown `sortBy` value orders the groups by title. The call returns 400 if `count` is out of range or a  parameter has the wrong type. To read the members of one group, use `GET api/2.0/group/{id}`.
     * Responses:
     *  - 200: The matching groups, with their summary information
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGroups Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups/
     *
     *
     * @param userId Keeps only the groups the account with this ID takes part in. Omit it to search every group of the portal. (optional)
     * @param manager Narrows `userId` down to the groups that account manages, instead of every group it belongs to. It has no  effect on its own and defaults to false. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. (optional)
     * @param sortBy What to order the groups by: `Title`, `Manager` or `MembersCount`, compared without regard to case. Any other  value, and omitting the field, orders by title. (optional)
     * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
     * @param filterValue The text to match against the group name. Omit it to get every group. (optional)
     * @return [GroupArrayWrapper]
     */
    @GET("api/2.0/group")
    suspend fun getGroups(@Query("userId") userId: java.util.UUID? = null, @Query("manager") manager: kotlin.Boolean? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<GroupArrayWrapper>

    /**
     * PUT api/2.0/group/{fromId}/members/{toId}
     * Move group members
     * Moves the members of one group to another group. The source group stays, without these members. Requires a  DocSpace admin. Other callers get 403. A room admin can read groups but also gets 403 here. The call changes  data, and you can repeat it. If both IDs are the same, the call changes nothing. The destination group keeps  its manager. If the manager of the source group leaves it, the source group has no manager after the call.  The call skips disabled members, so they stay in the source group. A guest member leaves the source group  but does not join the destination. The response is the destination group with its members. If no group has  one of the IDs, the call returns 404. To move only some members, use `PUT api/2.0/group/{id}/members` and  `DELETE api/2.0/group/{id}/members`. To delete the source group, use `DELETE api/2.0/group/{id}`.  Raises the `group.updated` webhook for the source group if the two IDs differ and the source has enabled members. Raises the `group.updated` webhook for the destination group only when its members change, without `user.*` webhooks.
     * Responses:
     *  - 200: The destination group with its members
     *  - 403: No permissions to perform this action
     *  - 404: No group has one of the specified IDs
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for moveMembersTo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/move-members-to/
     *
     *
     * @param fromId The ID of the group the members are taken from. It is emptied but not deleted, and it has to be a group that  has not been deleted already.
     * @param toId The ID of the group the members are moved into. It is the group the answer describes, and it has to be a  group that has not been deleted already.
     * @return [GroupWrapper]
     */
    @PUT("api/2.0/group/{fromId}/members/{toId}")
    suspend fun moveMembersTo(@Path("fromId") fromId: java.util.UUID, @Path("toId") toId: java.util.UUID): Response<GroupWrapper>

    /**
     * DELETE api/2.0/group/{id}/members
     * Remove group members
     * Removes the listed accounts from a group and keeps the other members. The accounts stay, but they lose the  access they had through the group. Requires a DocSpace admin. Other callers get 403. A room admin can read  groups but also gets 403 here. The call changes data. You can repeat it with the same body. The call skips  an ID that is not a member or matches no account. If the list includes the manager, the group is left without  one. An empty list changes nothing. The response is the group  with the remaining members. If no group has this ID, the call returns 404. To remove all members, list them  all here.  Raises the `group.updated` webhook only when the call removes a member, without `user.*` webhooks for it.
     * Responses:
     *  - 200: The group with the members that remain
     *  - 403: No permissions to perform this action
     *  - 404: No group has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for removeMembersFrom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-members-from/
     *
     *
     * @param id The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404.
     * @param membersRequest The accounts to add, replace with, or remove.
     * @return [GroupWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/group/{id}/members", hasBody = true)
    suspend fun removeMembersFrom(@Path("id") id: java.util.UUID, @Body membersRequest: MembersRequest): Response<GroupWrapper>

    /**
     * PUT api/2.0/group/{id}/manager
     * Set a group manager
     * Makes an account the manager of a group and replaces the previous manager. The account also becomes a member.  The previous manager stays a member. Requires a DocSpace admin. Other callers get 403. A room admin can read  groups but also gets 403 here. The call changes data. You can repeat it with the same body. If the account is  a guest or disabled, the call changes nothing. The response is the group with its manager. The call returns  404 if no group has this ID or no account has `userId`. It also returns 400 if `userId` is missing. To  change the members, use `PUT api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the manager or the members change, without `user.*` webhooks for them.
     * Responses:
     *  - 200: The group with its new manager
     *  - 400: The request body cannot be read or has no `userId`
     *  - 403: No permissions to perform this action
     *  - 404: No group has the specified ID, or no account has the specified userId
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setGroupManager Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-group-manager/
     *
     *
     * @param id The ID of the group whose manager is set, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404.
     * @param setManagerRequest The account to make the manager of the group.
     * @return [GroupWrapper]
     */
    @PUT("api/2.0/group/{id}/manager")
    suspend fun setGroupManager(@Path("id") id: java.util.UUID, @Body setManagerRequest: SetManagerRequest): Response<GroupWrapper>

    /**
     * POST api/2.0/group/{id}/members
     * Replace group members
     * Replaces the members of a group with the listed accounts. Requires a DocSpace admin. Other callers get 403. A  room admin can read groups but also gets 403 here. The call changes data. You can repeat it with the same  body. First, the call removes the current members, except disabled ones. Then it adds the listed accounts. It  skips a guest, a disabled account, or an unknown ID. These two steps are not atomic. So a failure between  them can leave the group empty. The response is the group with the members it ends up with. If no group has  this ID, the call returns 404. The call returns 400 if the list is missing, empty, or has no account that can  be a member. In that case, the group does not change. To add or remove a few accounts, use  `PUT api/2.0/group/{id}/members` or `DELETE api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the members or the manager change, without `user.*` webhooks for them.
     * Responses:
     *  - 200: The group with the members it ends up with
     *  - 400: The request body cannot be read or has no `members` list, or none of the listed accounts can be a group member
     *  - 403: No permissions to perform this action
     *  - 404: No group has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setMembersTo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-members-to/
     *
     *
     * @param id The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404.
     * @param membersRequest The accounts to add, replace with, or remove.
     * @return [GroupWrapper]
     */
    @POST("api/2.0/group/{id}/members")
    suspend fun setMembersTo(@Path("id") id: java.util.UUID, @Body membersRequest: MembersRequest): Response<GroupWrapper>

    /**
     * PUT api/2.0/group/{id}
     * Update a group
     * Changes the name and the manager of a group, and adds or removes members, in one call. Requires a DocSpace  admin. Other callers get 403. A room admin can read groups but also gets 403 here. The call changes data. You  can repeat it with the same body. A field that you leave out keeps its current value. The call cannot clear the  manager through `groupManager`. If `membersToRemove` lists the manager, the group is left without one. It skips  a guest, a disabled account, or an unknown ID in `groupManager` and `membersToAdd`. It also skips an ID in  `membersToRemove` that is not a member. The call adds members first and then removes them. So an account in both  lists ends up removed. The response is the group after the update. Compare it with the request to see what the  call skipped. If no group has this ID, the call returns 404. The call returns 400 if `groupName` is too long.  Raises the `group.updated` webhook only when the name, the manager, or the members change, without `user.*` webhooks.
     * Responses:
     *  - 200: The group as it is after the update
     *  - 400: The request body cannot be read, or `groupName` is longer than 128 characters
     *  - 403: No permissions to perform this action
     *  - 404: No group has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateGroup Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-group/
     *
     *
     * @param id The ID of the group to update, taken from the route. It has to be a group that has not been deleted,  otherwise the operation answers 404.
     * @param updateGroupRequest The fields to change. Every field is optional and the ones that are left out keep their current values, so an  empty object changes nothing.
     * @return [GroupWrapper]
     */
    @PUT("api/2.0/group/{id}")
    suspend fun updateGroup(@Path("id") id: java.util.UUID, @Body updateGroupRequest: UpdateGroupRequest): Response<GroupWrapper>

}
