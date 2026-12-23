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


package onlyoffice.docspace.api.sdk.apis.Portal

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.EmployeeType
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.Int64Wrapper
import onlyoffice.docspace.api.sdk.models.InvitationLinkCreateRequestDto
import onlyoffice.docspace.api.sdk.models.InvitationLinkDeleteRequestDto
import onlyoffice.docspace.api.sdk.models.InvitationLinkUpdateRequestDto
import onlyoffice.docspace.api.sdk.models.InvitationLinkWrapper
import onlyoffice.docspace.api.sdk.models.PortalUserWrapper
import onlyoffice.docspace.api.sdk.models.StringWrapper

interface UsersApi {
    /**
     * POST api/2.0/portal/users/invitationlink
     * Create an invitation link
     * Creates the invitation link of the portal for one role and returns it with the URL to share. If inviting members  is turned off in `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can create a  link for any role. A DocSpace admin can create the `RoomAdmin` and `User` links, and a room admin only the  `User` link. Other callers get 403. The call changes data. A role has at most one link, so a repeated call  returns 400. To change an existing link, use `PUT api/2.0/portal/users/invitationlink`. Without `expiration`,  the link never expires. Without `maxUseCount`, it has no use limit. The answer has the `id` that the update and  delete calls need. The call returns 400 for another role, an `expiration` in the past, or a `maxUseCount` out of  range. For a `RoomAdmin` or `DocSpaceAdmin` link, it returns 402 if no paid seat is free. It also returns 402  for such a link if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows.
     * Responses:
     *  - 200: The invitation link as it was created, with the `id` to address it later and the `url` to share
     *  - 400: The request body cannot be read, the role is not `DocSpaceAdmin`, `RoomAdmin` or `User`, the use limit is outside 1-1000, the deadline is in the past, or the role already has a link
     *  - 402: The link is for a paying role, and the portal quota has no free paid seat left or the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows
     *  - 403: Inviting members is disabled for the portal, the caller has no right to add users of that role, or a non-owner asks for the DocSpace administrator link
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createInvitationLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-invitation-link/
     *
     *
     * @param invitationLinkCreateRequestDto  (optional)
     * @return [InvitationLinkWrapper]
     */
    @POST("api/2.0/portal/users/invitationlink")
    suspend fun createInvitationLink(@Body invitationLinkCreateRequestDto: InvitationLinkCreateRequestDto? = null): Response<InvitationLinkWrapper>

    /**
     * DELETE api/2.0/portal/users/invitationlink
     * Delete an invitation link
     * Deletes an invitation link of the portal by its `id`. Its URL then stops letting anyone join, and the accounts  that joined through it stay. If inviting members is turned off in `GET api/2.0/settings/invitationsettings`,  the call returns 403. The portal owner can delete every link. A DocSpace admin can delete the `RoomAdmin` and  `User` links, and a room admin only the `User` link. Other callers get 403. The call cannot be undone. A  repeated call or an unknown `id` returns 404. A body without `id` returns 400. A new link for the role gets a  new `id` and URL, and its use count starts from zero. To create it, use  `POST api/2.0/portal/users/invitationlink`. To stop invitations and keep the links, turn inviting off with  `PUT api/2.0/settings/invitationsettings`. The links then stop working until you turn it on again.
     * Responses:
     *  - 200: The invitation link is deleted and its URL no longer lets anyone join the portal
     *  - 400: The request body cannot be read or has no `id`
     *  - 403: Inviting members is disabled for the portal, the caller has no right to add users of the link's role, or a non-owner tries to delete the DocSpace administrator link
     *  - 404: No invitation link with this ID exists on the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteInvitationLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-invitation-link/
     *
     *
     * @param invitationLinkDeleteRequestDto  (optional)
     * @return [StringWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/portal/users/invitationlink", hasBody = true)
    suspend fun deleteInvitationLink(@Body invitationLinkDeleteRequestDto: InvitationLinkDeleteRequestDto? = null): Response<StringWrapper>

    /**
     * GET api/2.0/portal/users/invite/{employeeType}
     * Get a legacy invitation link
     * Returns an invitation URL for the role in `employeeType`, and is deprecated. Use  `POST api/2.0/portal/users/invitationlink` and the other operations under that path instead. Anyone who opens  the URL can join the portal with that role. The portal does not store the link, so you cannot list or revoke  it later. If inviting members is turned off in `GET api/2.0/settings/invitationsettings`, the call  returns 403. The caller needs the right to add users of that role. Only the portal owner gets a DocSpace admin  link. Other callers get an empty string instead of an error. The call is read-only, and you can repeat it.  Each call returns an equivalent link as a bare string. The link is signed for the calling account and has no  use limit. It expires with the email key lifetime of the portal, by default after 7 days.
     * Responses:
     *  - 200: The invitation URL to hand to the invited person, or an empty string when the caller may not invite that role
     *  - 403: Inviting members is disabled for the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getInvitationLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-invitation-link/
     *
     *
     * @param employeeType The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it.
     * @return [StringWrapper]
     */
    @Deprecated("This api was deprecated")
    @GET("api/2.0/portal/users/invite/{employeeType}")
    suspend fun getInvitationLink(@Path("employeeType") employeeType: EmployeeType): Response<StringWrapper>

    /**
     * GET api/2.0/portal/users/invitationlink/{employeeType}
     * Get an invitation link by role
     * Returns the invitation link of the portal for one role, with its URL, deadline, and use count. If inviting  members is turned off in `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can  read every link. A DocSpace admin can read the `RoomAdmin` and `User` links, and a room admin only the `User`  link. Other callers get 403. The call is read-only. If the role has no link yet, the call returns 200 with no  link. To create one, use `POST api/2.0/portal/users/invitationlink`. The call returns 400 for a role other than  `DocSpaceAdmin`, `RoomAdmin`, or `User`. For a `RoomAdmin` or `DocSpaceAdmin` link, it returns 402 if no paid  seat is free. It also returns 402 for such a link if the tariff is restricted, as `restricted` of  `GET api/2.0/portal/tariff` shows. It returns 402 even when the role has no link.
     * Responses:
     *  - 200: The invitation link of that role, or an empty body when the portal has no link for it
     *  - 400: The role is not `DocSpaceAdmin`, `RoomAdmin` or `User`
     *  - 402: The role is a paying one, and the portal quota has no free paid seat left or the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows, whether or not the role has a link
     *  - 403: Inviting members is disabled for the portal, the caller has no right to add users of that role, or a non-owner asks for the DocSpace administrator link
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getInvitationLinkByEmployeeType Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-invitation-link-by-employee-type/
     *
     *
     * @param employeeType The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it.
     * @return [InvitationLinkWrapper]
     */
    @GET("api/2.0/portal/users/invitationlink/{employeeType}")
    suspend fun getInvitationLinkByEmployeeType(@Path("employeeType") employeeType: EmployeeType): Response<InvitationLinkWrapper>

    /**
     * GET api/2.0/portal/userscount
     * Get a number of portal users
     * Returns how many accounts of the portal have the active status, of every user type. Disabled and deleted  accounts are not counted. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call is read-only. The answer is a number, not an object. To compare  it with the allowance, use `countUser` and `countPaidUser` of `GET api/2.0/portal/quota`. To list the accounts  or filter them by type, group, or status, use `GET api/2.0/people/filter`.
     * Responses:
     *  - 200: The number of accounts of this portal that are in the active state
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortalUsersCount Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-users-count/
     *
     *
     * @return [Int64Wrapper]
     */
    @GET("api/2.0/portal/userscount")
    suspend fun getPortalUsersCount(): Response<Int64Wrapper>

    /**
     * GET api/2.0/portal/users/{userId}
     * Get a portal user
     * Returns an account of the current portal by its ID, in the internal user format. Any signed-in user can read  their own profile. A DocSpace admin can read any account. A room admin can read any account except a guest  they have no relation with. A user or a guest can read only their own profile. Other callers get 403, even for  an ID that does not exist. The call is read-only. It returns 404 for an unknown ID or a system account. To  read your own profile, use `GET api/2.0/people/@self`. To get the account in the People format, with groups,  quota, and access data, use `GET api/2.0/people/{userId}`.
     * Responses:
     *  - 200: The account of this portal, in the internal user format
     *  - 403: The caller is not allowed to view this account: a user or a guest gets it for any ID but their own, whether the account exists or not, and a room administrator gets it for a guest they have no relation with
     *  - 404: No account with this ID exists on the portal, or the ID belongs to a system account
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getUserById Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-by-id/
     *
     *
     * @param userId The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. An ID belonging to  no account of this portal and an ID of an internal system account are both answered as not found.
     * @return [PortalUserWrapper]
     */
    @GET("api/2.0/portal/users/{userId}")
    suspend fun getUserById(@Path("userId") userId: java.util.UUID): Response<PortalUserWrapper>

    /**
     * POST api/2.0/portal/present/mark
     * Mark a gift message as read
     * Marks the open-source gift message as read for the calling user, so the app stops showing it. Any signed-in  user can call it. The portal saves the flag per user, so other accounts still see the message. The call  changes data, and you can repeat it. It returns success even if saving fails. In that case, it only writes the  error to the portal log. So a success does not prove that the portal saved the flag. No operation reads the  flag or clears it again.
     * Responses:
     *  - 200: The gift message is marked as read for the calling user; the same answer is returned when saving the flag failed, because the error is only written to the portal log. The response carries no content
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for markGiftMessageAsRead Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/mark-gift-message-as-read/
     *
     *
     * @return [Unit]
     */
    @POST("api/2.0/portal/present/mark")
    suspend fun markGiftMessageAsRead(): Response<Unit>

    /**
     * POST api/2.0/portal/sendcongratulations
     * Send congratulations
     * Sends the welcome email of a newly registered portal to its owner, named in `userid`. Anyone can call it  without signing in. Instead of a token, `key` must be the confirmation key of the sign-in link for that account.  The key works for one hour. The call returns 403 for another account, or a wrong, foreign, or expired key, and  then sends nothing. The call changes data. Call it once, right after registration. Each repeated call with a  valid key sends the emails again. On a hosted portal, the password link of the earlier email then stops  working. If the installation requires SMS or an authenticator app after registration, the call turns that  method on for the portal. It skips this step for an internal test address. On a hosted portal in custom mode,  the call also sends the registration data to the sales address. The call returns no data.
     * Responses:
     *  - 200: The welcome letters were sent and the configured second factor was switched on for the portal
     *  - 403: `userid` is not the portal owner, or the confirmation key does not match the user or is older than one hour
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendCongratulations Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-congratulations/
     *
     *
     * @param userid The account the welcome letter is addressed to, by portal user ID. The key in `key` has to have been issued  for this same account, so the pair is what authorises the call.
     * @param key The confirmation key from the sign-in link the portal issued for that account, which stands in for a token  here. It is accepted for one hour after it was created; a wrong, foreign or expired key answers 403 and sends  nothing.
     * @return [Unit]
     */
    @POST("api/2.0/portal/sendcongratulations")
    suspend fun sendCongratulations(@Query("userid") userid: java.util.UUID, @Query("key") key: kotlin.String): Response<Unit>

    /**
     * PUT api/2.0/portal/users/invitationlink
     * Update an invitation link
     * Changes the deadline and the use limit of an invitation link by its `id`. The call applies the whole body. So a  missing `expiration` removes the deadline, and a missing `maxUseCount` removes the use limit. You cannot change  the role of a link. To do this, delete the link and create a new one. If inviting members is turned off in  `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can change every link. A  DocSpace admin can change the `RoomAdmin` and `User` links, and a room admin only the `User` link. Other  callers get 403. The call changes data, and you can repeat it with the same body. It keeps the use count of the  link. After `expiration` passes, a repeated call returns 400. The call returns the whole link as it now stands.  If no link has this `id`, the call returns 404. The call returns 400 for an `expiration` in the past or a  `maxUseCount` out of range. It also returns 400 if `maxUseCount` is lower than the `currentUseCount` of the  link.
     * Responses:
     *  - 200: The invitation link as it now stands, with the deadline and the use limit that were applied
     *  - 400: The request body cannot be read or has no `id`, the use limit is outside 1-1000 or lower than the number of uses the link already has, or the deadline is in the past
     *  - 403: Inviting members is disabled for the portal, the caller has no right to add users of the link's role, or a non-owner tries to change the DocSpace administrator link
     *  - 404: No invitation link with this ID exists on the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateInvitationLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-invitation-link/
     *
     *
     * @param invitationLinkUpdateRequestDto  (optional)
     * @return [InvitationLinkWrapper]
     */
    @PUT("api/2.0/portal/users/invitationlink")
    suspend fun updateInvitationLink(@Body invitationLinkUpdateRequestDto: InvitationLinkUpdateRequestDto? = null): Response<InvitationLinkWrapper>

}
