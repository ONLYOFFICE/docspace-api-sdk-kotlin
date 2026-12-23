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

import onlyoffice.docspace.api.sdk.models.ChangePasswordRequest
import onlyoffice.docspace.api.sdk.models.EmailMemberRequestDto
import onlyoffice.docspace.api.sdk.models.EmployeeFullWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringWrapper

interface PasswordApi {
    /**
     * PUT api/2.0/people/{userId}/password
     * Change a user password
     * Sets a new password for an account. This is the last step of a password change or a password recovery. Sign the  request with the confirmation token from the emailed link. An expired or used token returns 401. The account  must be `Active`. Otherwise the call returns 403. Only the portal owner can set the password of the portal  owner. If no account has the ID, the call returns 404. Send `passwordHash`, or a plain `password` that the call  checks against the password policy. The call returns 400 if both are missing or the policy rejects the password.  The call changes data. A repeated call with the token of a password change link returns 401. With the token of  an activation link, a repeat with the same password returns 400. It ends the other sessions of the account and  emails it a notice about the change. To get the recovery link, use `POST api/2.0/people/password`.
     * Responses:
     *  - 200: The profile whose password was changed
     *  - 400: The user ID is empty, no password was sent or it has only spaces, the password does not meet the portal policy, or it is the current password
     *  - 403: The account is not active, or only its owner may change this password
     *  - 404: No account has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeUserPassword Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-user-password/
     *
     *
     * @param userId The ID of the account whose password is set, taken from the route. It has to match the account the  confirmation token was issued for, and the account has to be active.
     * @param changePasswordRequest The new password, sent either in plain text or already hashed. Exactly one of the two fields is needed.
     * @return [EmployeeFullWrapper]
     */
    @PUT("api/2.0/people/{userId}/password")
    suspend fun changeUserPassword(@Path("userId") userId: java.util.UUID, @Body changePasswordRequest: ChangePasswordRequest): Response<EmployeeFullWrapper>

    /**
     * POST api/2.0/people/password
     * Remind a user password
     * Emails a password recovery link for an account. Anyone can call it without signing in. If the portal has a  CAPTCHA, a request without sign-in must pass it. Otherwise the call returns 403. Without sign-in, the call  returns the same message whether or not the address has an account. A signed-in caller can ask for their own  account. A DocSpace admin can also ask for other accounts, except the portal owner. Only the portal owner can  ask for another DocSpace admin. Other signed-in callers get 403. A signed-in caller also gets 403 if the account  is missing or disabled. The same applies to an LDAP or SSO account, or one with a generated email. If `email` is  missing, malformed, or too long, the call returns 400. The call changes data, but not the password. Do not  repeat it. Each call sends the email again, and the earlier recovery link stops working. The portal limits the  rate of these calls. The link leads to `PUT api/2.0/people/{userId}/password`, which sets the new password. The  email never contains a password.
     * Responses:
     *  - 200: The message stating that the recovery link was sent to the address
     *  - 400: The request body cannot be read or has no `email`, or the email is not a valid address or is longer than 255 characters
     *  - 403: The CAPTCHA was not passed, an authenticated caller may not ask for that account, or, for an authenticated caller, the account does not exist, is disabled, comes from LDAP or SSO, or has an auto-generated email
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendUserPassword Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-user-password/
     *
     *
     * @param emailMemberRequestDto  (optional)
     * @return [StringWrapper]
     */
    @POST("api/2.0/people/password")
    suspend fun sendUserPassword(@Body emailMemberRequestDto: EmailMemberRequestDto? = null): Response<StringWrapper>

}
