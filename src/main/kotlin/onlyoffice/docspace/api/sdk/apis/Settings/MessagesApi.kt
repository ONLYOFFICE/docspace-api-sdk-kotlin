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


package onlyoffice.docspace.api.sdk.apis.Settings

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.AdminMessageBaseSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.AdminMessageSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.TurnOnAdminMessageSettingsRequestDto

interface MessagesApi {
    /**
     * POST api/2.0/settings/messagesettings
     * Enable or disable administrator messages
     * Turns on or off the contact form of the sign-in page for visitors who cannot get into the portal. The form  sends their message to the DocSpace admins. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. Send `turnOn` as `true` to show the form, or `false` to hide  it. The change covers the whole portal and applies to the next sign-in page. The call changes data, and you  can repeat it with the same body. It returns a localized confirmation message, not the stored flag. To read  the flag without signing in, use `GET api/2.0/settings` and its `enableAdmMess` field. That field is also  `true` while the portal's payment has lapsed, even if the form is turned off here. The form sends messages  with `POST api/2.0/settings/sendadmmail`. This setting does not change the notifications that admins get as  portal members. To subscribe to those, use `POST api/2.0/settings/notification`.
     * Responses:
     *  - 200: A localized message confirming that the administrator message setting has been saved
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for enableAdminMessageSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/enable-admin-message-settings/
     *
     *
     * @param turnOnAdminMessageSettingsRequestDto  (optional)
     * @return [StringWrapper]
     */
    @POST("api/2.0/settings/messagesettings")
    suspend fun enableAdminMessageSettings(@Body turnOnAdminMessageSettingsRequestDto: TurnOnAdminMessageSettingsRequestDto? = null): Response<StringWrapper>

    /**
     * POST api/2.0/settings/sendadmmail
     * Send a message to the administrator
     * Sends a message to the DocSpace admins from someone who cannot get into the portal. This is the contact form  of the sign-in page. First, turn the form on with `POST api/2.0/settings/messagesettings`. While the portal's  payment has lapsed, the form works without that. The `enableAdmMess` field of `GET api/2.0/settings` shows  whether the form works. If the form is off, the call returns 405. Anyone can call it without signing in. The  call returns 400 if `email` is not a valid address or `message` is empty without its markup.  If the caller is not signed in and the installation has a CAPTCHA, `recaptchaResponse` must carry a solved  challenge. If it is missing or not accepted, the call returns 403. The call queues the letter to the admins  subscribed to admin notifications. So a success means that the portal accepted the message, not that anyone  read it. It returns a localized confirmation message. Do not repeat it, since each call sends another letter.  The portal limits attempts per network address. More attempts return 429.
     * Responses:
     *  - 200: A localized message confirming that the message has been queued for the portal administrators
     *  - 400: The request body cannot be read or has no `email` or `message`, the email address is malformed or longer than 255 characters, or the message is longer than 255 characters or empty once its markup is stripped
     *  - 403: The caller is not signed in, the installation has a CAPTCHA configured, and `recaptchaResponse` is missing or not accepted
     *  - 405: The contact form for administrators is turned off on the portal
     *  - 429: Too many contact attempts came from the same address within the rate-limit window
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendAdminMail Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-admin-mail/
     *
     *
     * @param adminMessageSettingsRequestDto  (optional)
     * @return [StringWrapper]
     */
    @POST("api/2.0/settings/sendadmmail")
    suspend fun sendAdminMail(@Body adminMessageSettingsRequestDto: AdminMessageSettingsRequestDto? = null): Response<StringWrapper>

    /**
     * POST api/2.0/settings/sendjoininvite
     * Send an invitation email
     * Sends an email with a join link to the address in the request. This is the self-registration behind the  register link of the sign-in page. First, the portal needs a trusted-domain policy, which  `POST api/2.0/settings/maildomainsettings` saves. Without one, the call returns 405 to every caller. The  `enabledJoin` field of `GET api/2.0/settings` shows whether the portal has such a policy. Anyone can call it  without signing in. The call returns 400 if `email` is not a valid ASCII address or already belongs to a  member. It also returns 400 if the address is outside the trusted domains of the policy. The invitee becomes a  member only after following the link. The trusted-domain settings make the new member a user or a room admin.  When the portal's paid places are taken, the new member is always a user. If the installation limits  invitations, each sent email spends one of `invitationLimit`. A success returns a localized confirmation  message. Do not repeat the call. Each call sends another email. After 11 calls from one network address, each  less than 2 minutes after the one before, the call returns 429.
     * Responses:
     *  - 200: A localized message confirming that the invitation with the join link has been sent
     *  - 400: The request body cannot be read or has no `email`, the email address is malformed, internationalized or longer than 255 characters, lies outside the trusted domains, or already belongs to a member of the portal
     *  - 405: The portal publishes no trusted-domain policy, so it has nothing to join
     *  - 429: The IP address of the caller has already sent 11 of these requests, each less than 2 minutes after the one before; the count ends 2 minutes after the last counted request
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendJoinInviteMail Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-join-invite-mail/
     *
     *
     * @param adminMessageBaseSettingsRequestDto  (optional)
     * @return [StringWrapper]
     */
    @POST("api/2.0/settings/sendjoininvite")
    suspend fun sendJoinInviteMail(@Body adminMessageBaseSettingsRequestDto: AdminMessageBaseSettingsRequestDto? = null): Response<StringWrapper>

}
