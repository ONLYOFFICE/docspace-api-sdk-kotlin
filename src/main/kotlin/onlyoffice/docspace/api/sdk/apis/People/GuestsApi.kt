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


package onlyoffice.docspace.api.sdk.apis.People

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.EmailMemberRequestDto
import onlyoffice.docspace.api.sdk.models.EmployeeFullWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.UpdateMembersRequestDto

interface GuestsApi {
    /**
     * POST api/2.0/people/guests/share/approve
     * Approve a guest sharing link
     * Adds a shared guest to the guest list of the caller. Sign the request with the confirmation token from the link  of `GET api/2.0/people/guests/{userId}/share`. An expired or used token returns 401. The call takes all data  from the token and ignores the body. Requires a room admin or a DocSpace admin. Other callers get 403. If the  account of the token no longer exists, the call returns 404. If it is no longer a guest, the call returns 400.  The call changes data. You can repeat it, and the call returns the guest again. It returns the full profile of  the guest.
     * Responses:
     *  - 200: The full profile of the guest now linked to the caller
     *  - 400: The account named by the token is not a guest
     *  - 403: The caller is a member or a guest
     *  - 404: The account named by the token no longer exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for approveGuestShareLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/approve-guest-share-link/
     *
     *
     * @param emailMemberRequestDto  (optional)
     * @return [EmployeeFullWrapper]
     */
    @POST("api/2.0/people/guests/share/approve")
    suspend fun approveGuestShareLink(@Body emailMemberRequestDto: EmailMemberRequestDto? = null): Response<EmployeeFullWrapper>

    /**
     * DELETE api/2.0/people/guests
     * Remove guest relations
     * Removes the listed guests from the guest list of the caller. The call also deletes the shares that the caller  gave them. It does not delete the accounts. Each guest keeps its profile and the access that other users gave  it. Requires a room admin or a DocSpace admin. Other callers get 403. Each listed account must exist, be an  active guest, and be a guest of the caller. Otherwise the call returns 403 and changes nothing. The call changes  data, and a repeated call returns 403. If `userIds` is missing, the call returns 400. It returns no body. To see  the remaining guests, use `GET api/2.0/people/filter` with `area` set to `Guests`. To delete a guest account,  disable it, then use `DELETE api/2.0/people/{userId}`.
     * Responses:
     *  - 200: The guests are no longer linked to the caller. No content is returned
     *  - 400: The userIds field is missing
     *  - 403: The caller is not an admin, or an entry is not an active guest of the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteGuests Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-guests/
     *
     *
     * @param updateMembersRequestDto  (optional)
     * @return [Unit]
     */
    @HTTP(method = "DELETE", path = "api/2.0/people/guests", hasBody = true)
    suspend fun deleteGuests(@Body updateMembersRequestDto: UpdateMembersRequestDto? = null): Response<Unit>

}
