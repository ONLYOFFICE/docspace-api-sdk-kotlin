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

import onlyoffice.docspace.api.sdk.models.ChangeEmailRequest
import onlyoffice.docspace.api.sdk.models.EmployeeFullWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.UpdateMemberRequestDto

interface EmailApi {
    /**
     * PUT api/2.0/people/{userId}/email
     * Change a user email
     * Sets a new email address for an account. This is the last step of an email change. Sign the request with the  confirmation token from the emailed link. An expired token, or the token of an earlier link, returns 401. The  account must be `Active`. Otherwise the call returns 403. Only the portal owner can change the address of the portal owner. If no account  has the ID, the call returns 404. Pass the address in `email`, or encrypted in `encEmail` as the link has it.  The call returns 400 if the address is empty or malformed. The call changes data. You can repeat it with the  same body and token. It saves a new address in lowercase and marks the account `Activated`. An address equal to  the current one changes nothing. To send the link, use `POST api/2.0/people/email`.
     * Responses:
     *  - 200: The profile with its new address
     *  - 400: The user ID is empty, or the address is missing or malformed
     *  - 403: The account is not active, or only its owner may change this address
     *  - 404: No account has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeUserEmail Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-user-email/
     *
     *
     * @param userId The ID of the account whose address is set, taken from the route. It has to match the account the  confirmation token was issued for, and the account has to be active.
     * @param changeEmailRequest The new address, in plain text or in the encrypted form the confirmation link carries.
     * @return [EmployeeFullWrapper]
     */
    @PUT("api/2.0/people/{userId}/email")
    suspend fun changeUserEmail(@Path("userId") userId: java.util.UUID, @Body changeEmailRequest: ChangeEmailRequest): Response<EmployeeFullWrapper>

    /**
     * POST api/2.0/people/email
     * Send instructions to change email
     * Changes the email address of an account, or sends a link that confirms the change. If the caller is not a  DocSpace admin, the call emails a link to the new address. The address changes only when they follow the link  to `PUT api/2.0/people/{userId}/email`. A DocSpace admin changes the address of any account immediately. The  call then marks the account not activated, ends its sessions, and emails it activation instructions. If a  DocSpace admin changes the address back to one that recently got activation instructions, the call sends  nothing. The link of that email still works. Any signed-in user can call it for their own account. Another  account requires a DocSpace admin, and other callers get 403. Only the portal owner can change the address of  the portal owner. The same applies to another DocSpace admin. If the account does not exist, is disabled, or  is a pending invitation, the call returns 404. The call returns 400 if the address is empty or malformed. It  also returns 400 if any account has the address, even this one. The call changes data. A repeated call by a  DocSpace admin returns 400. For other callers, each call emails a new link, and the earlier link stops working.  The portal limits the rate of these calls. It returns a message for the user with the address.
     * Responses:
     *  - 200: The message stating which address the letter was sent to
     *  - 400: The user ID is empty, the address is missing, malformed, already taken, or equal to the current one
     *  - 403: The caller may not change the address of that account
     *  - 404: The account does not exist, is disabled, or is a pending invitation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendEmailChangeInstructions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-email-change-instructions/
     *
     *
     * @param updateMemberRequestDto  (optional)
     * @return [StringWrapper]
     */
    @POST("api/2.0/people/email")
    suspend fun sendEmailChangeInstructions(@Body updateMemberRequestDto: UpdateMemberRequestDto? = null): Response<StringWrapper>

}
