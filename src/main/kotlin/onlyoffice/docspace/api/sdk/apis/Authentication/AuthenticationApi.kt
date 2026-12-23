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


package onlyoffice.docspace.api.sdk.apis.Authentication

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.AuthRequestDto
import onlyoffice.docspace.api.sdk.models.AuthWithCodeRequestDto
import onlyoffice.docspace.api.sdk.models.AuthenticationTokenWrapper
import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.CheckConfirmRequestDto
import onlyoffice.docspace.api.sdk.models.ConfirmWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.MobileRequestDto
import onlyoffice.docspace.api.sdk.models.StringWrapper

interface AuthenticationApi {
    /**
     * POST api/2.0/authentication
     * Authenticate a user
     * Signs a user in to the current portal and returns an authentication token. If the user has a second factor, the  call returns what that factor needs instead. Send `userName` with `password` or `passwordHash`, a confirmation  link in `confirmData`, or a third-party account. Anyone can call it without signing in. The call changes data.  Each successful call opens a new session. You can repeat it with the same password or third-party account. After  a sign-in with a `confirmData` link, a repeated call with this link returns 404. A new `culture` also becomes  the user's language. With SMS codes on, the answer has `sms` and no `token`. Without an activated phone number,  `confirmUrl` holds a phone activation link for `POST api/2.0/authentication/setphone`. Otherwise the call sends  an SMS code. It sends none while an earlier code is still valid. After too many codes for the number, the call  returns 403. With an authenticator app on, the answer has  `tfa` and no `token`. Before the app is connected, the answer also has its setup key in `tfaKey`. To finish such  a sign-in, send the code to `POST api/2.0/authentication/{code}`. The call returns 401 for a wrong password, an  unknown user, or a rejected third-party account. It also returns 401 if the portal does not allow third-party  sign-in. A rejected `confirmData` key or its unknown user returns 404. The call returns 403 for a disabled user,  a wrong CAPTCHA, or too many failed attempts. Failed attempts count per user name and IP address. During a  block, a solved CAPTCHA in `recaptchaResponse` lets the call through. The portal's login settings set the  attempt limit and the block time. If `confirmData.email` is not an email address, the call returns 400.
     * Responses:
     *  - 200: The authentication token, or the second factor that has to be passed before a token is issued
     *  - 400: The request body could not be validated, for example `confirmData.email` is not an email address
     *  - 401: The password, the confirmation key or the third-party profile was rejected, or third-party sign-in is not allowed for this portal
     *  - 403: The user is disabled, too many failed attempts and CAPTCHA failures have blocked further sign-ins for these credentials, or too many SMS codes were sent to the phone number of the user
     *  - 404: No user of this portal matches the credentials in the request body
     *  - 429: The portal rate limiter rejected the call - retry after the interval in the `Retry-After` header
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for authenticateMe Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/authenticate-me/
     *
     *
     * @param authRequestDto  (optional)
     * @return [AuthenticationTokenWrapper]
     */
    @POST("api/2.0/authentication")
    suspend fun authenticateMe(@Body authRequestDto: AuthRequestDto? = null): Response<AuthenticationTokenWrapper>

    /**
     * POST api/2.0/authentication/{code}
     * Authenticate a user by code
     * Finishes a two-factor sign-in with a one-time code and returns the authentication token. Call it after `POST  api/2.0/authentication` returns `sms` or `tfa`. Send the same credentials again, with the code in `code`. With  SMS codes on, the call checks an SMS code. Otherwise it checks an authenticator app code or a backup code.  Anyone can call it without signing in. The call changes data. An SMS code or a backup code works only once, so a  repeated call returns 401. An app code is accepted again for up to 5 minutes, and each call opens a new session.  An accepted SMS code cancels the other codes and activates the phone number. The first accepted app code  connects the app and creates backup codes. A new `culture` also becomes the user's language. The answer has  `token`, and `sms` or `tfa` shows the checked factor. To get a new SMS code, use `POST  api/2.0/authentication/sendsms`. The call returns 401 for a wrong, empty, or expired code. It also returns 401  if the user has no second factor. After too many wrong SMS codes, even a right one returns 401, by default for  up to 10 minutes. More app code attempts than the portal's login attempt limit return 401 until one minute  passes without attempts. A wrong password or an unknown user also returns 401. The call returns 403 for a  disabled user or too many failed password attempts. A rejected key in `confirmData` returns 404. If  `confirmData.email` is not an email address, the call returns 400.
     * Responses:
     *  - 200: The authentication token to send in the `Authorization` header, together with the second factor that was accepted
     *  - 400: The request body could not be validated, for example `confirmData.email` is not an email address
     *  - 401: The credentials were rejected, or the two-factor code is wrong, empty or expired
     *  - 403: The user is disabled, or too many failed attempts have blocked further sign-ins for these credentials
     *  - 404: No user of this portal matches the credentials in the request body
     *  - 429: The portal rate limiter rejected the call - retry after the interval in the `Retry-After` header
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for authenticateMeFromBodyWithCode Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/authenticate-me-from-body-with-code/
     *
     *
     * @param code The two-factor authentication code. Send the same value as the `code` of the request body, which is the one the handler reads.
     * @param authWithCodeRequestDto  (optional)
     * @return [AuthenticationTokenWrapper]
     */
    @POST("api/2.0/authentication/{code}")
    suspend fun authenticateMeFromBodyWithCode(@Path("code") code: kotlin.String, @Body authWithCodeRequestDto: AuthWithCodeRequestDto? = null): Response<AuthenticationTokenWrapper>

    /**
     * POST api/2.0/authentication/confirm
     * Check a confirmation link
     * Checks the key of a confirmation link and returns whether the link can still be used. Links include  invitations, phone activation, password changes, and portal deletion. Take `key`, `type`, and the other values  from the query string of the link. If `key` is empty, the call uses the confirmation cookie of this `type`.  Anyone can call it without signing in, even on an unpaid, suspended, or blocked portal. For a signed-out  caller, the call is read-only. It does not accept an invitation or sign anyone in. A signed-in caller with a  room's shared invitation link joins that room with the link's role. The call also counts one use of that link.  A repeated call changes nothing. For a signed-in caller, a valid invitation link returns `UserExisted` instead  of `Ok`. Follow only an `Ok` result with the action of the link. For an invitation, use `POST api/2.0/people`  with `fromInviteLink`. For a sign-in link, use `POST api/2.0/authentication` with `confirmData`. If the  portal's IP restrictions block the caller, an invitation link returns 403. The call returns 400 if `email` is  not a valid email address.
     * Responses:
     *  - 200: Whether the confirmation link may be used, with the room and the email it was issued for when it is an invitation
     *  - 400: The request body cannot be read, or `email` is sent but empty or not a valid email address
     *  - 403: The portal's IP restrictions do not allow this address to check an invitation link
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for checkConfirm Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-confirm/
     *
     *
     * @param checkConfirmRequestDto  (optional)
     * @return [ConfirmWrapper]
     */
    @POST("api/2.0/authentication/confirm")
    suspend fun checkConfirm(@Body checkConfirmRequestDto: CheckConfirmRequestDto? = null): Response<ConfirmWrapper>

    /**
     * GET api/2.0/authentication
     * Check authentication
     * Returns whether the request carries a valid sign-in to the current portal. The call checks the authentication  cookie or the token in the `Authorization` header. Anyone can call it without signing in. It is read-only and  also works while the portal is unpaid. It returns `true` for a signed-in user and `false` in every other case.  A `false` result gives no reason. The token may be missing, malformed, expired, or revoked. To sign in again,  use `POST api/2.0/authentication`. To learn who the caller is, use `GET api/2.0/people/@self`.
     * Responses:
     *  - 200: `true` when the request carries a valid token or cookie of an active portal user, `false` in every other case
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getIsAuthentificated Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-authentificated/
     *
     *
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/authentication")
    suspend fun getIsAuthentificated(): Response<BooleanWrapper>

    /**
     * POST api/2.0/authentication/logout
     * Log out
     * Ends the session of the authentication cookie that comes with the request. The token of that session stops  working, and the call clears the portal cookies. A token sent only in the `Authorization` header stays valid.  To end such a session, use `PUT api/2.0/security/activeconnections/logout/{loginEventId}`. Anyone can call it  without signing in. Without a session cookie, the call ends nothing. You can repeat it. Other sessions of the  user stay open. To end them, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`. For a user who  signed in through SSO, the call can return a single logout URL. It does so when SSO is on and has an SLO  address. Open this URL to end the session at the identity provider too. For other users, the result is empty.
     * Responses:
     *  - 200: The single logout URL to open when the user signed in through SSO, or an empty result when no further action is needed
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for logout Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/logout/
     *
     *
     * @return [StringWrapper]
     */
    @POST("api/2.0/authentication/logout")
    suspend fun logout(): Response<StringWrapper>

    /**
     * POST api/2.0/authentication/setphone
     * Set a mobile phone
     * Saves the phone number of a user and sends an SMS code to it. Use it when `POST api/2.0/authentication`  returns `sms` with a phone activation link in `confirmUrl`. Sign the request with the confirmation token from  that link. An anonymous call or an invalid or expired link returns 401. An authentication token alone returns  403. The call changes data. It saves the number as not activated. The number becomes activated when  `POST api/2.0/authentication/{code}` accepts a code sent to it. If a code sent to this number is still valid,  the call sends no new SMS. You can repeat it to change a number that is not activated yet. The answer has no  token. To send another code, use `POST api/2.0/authentication/sendsms`. If the number of the account is already  activated, the call returns 409 and changes nothing. A number without digits returns 400. If SMS codes are on  for the user but the portal cannot send them, the call returns 405. It still saves the number but sends no  SMS.
     * Responses:
     *  - 200: The masked phone number the code was sent to and the moment that code expires - no authentication token yet
     *  - 400: The phone number has no digits
     *  - 401: The request carries no confirmation token from a phone activation link, or the link is invalid or expired
     *  - 403: The request is signed with an authentication token instead of the phone activation link
     *  - 405: SMS two-factor is switched on for the user but the portal cannot send SMS codes, for example because its plan does not include them; the number is stored and no code is sent
     *  - 409: The phone number of the account is already activated and cannot be replaced
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveMobilePhone Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-mobile-phone/
     *
     *
     * @param mobileRequestDto  (optional)
     * @return [AuthenticationTokenWrapper]
     */
    @POST("api/2.0/authentication/setphone")
    suspend fun saveMobilePhone(@Body mobileRequestDto: MobileRequestDto? = null): Response<AuthenticationTokenWrapper>

    /**
     * POST api/2.0/authentication/sendsms
     * Send SMS code
     * Sends a new SMS code to the stored phone number of a user. Use it to resend the code after `POST  api/2.0/authentication` returns `sms`. The call checks the credentials in the body as `POST  api/2.0/authentication` does. Anyone can call it without signing in. Each call sends another SMS and counts  toward the SMS usage of the portal. Earlier codes stay valid until they expire, by default after 10 minutes. The  first accepted code cancels every code of the number. By default, a number gets at most 6 codes until its newest  code expires or a code is accepted. You can repeat the call up to this limit. After it, wait until the newest  code expires. The answer has no token. To finish the sign-in, send the code to `POST  api/2.0/authentication/{code}`. The call returns 401 for a wrong password or an unknown user. It returns 403 for  a disabled user or after too many failed attempts. A rejected key in `confirmData` returns 404. If the user has  no stored phone number, the call returns 400. If SMS codes are off on the portal or for the user, it returns  405.
     * Responses:
     *  - 200: The masked phone number the code was sent to and the moment that code expires - no authentication token yet
     *  - 400: The request body could not be validated, for example `confirmData.email` is not an email address
     *  - 401: The password, the confirmation key or the third-party profile was rejected
     *  - 403: The user is disabled, too many failed attempts have blocked further sign-ins for these credentials, or the phone number has been sent too many SMS codes
     *  - 404: No user of this portal matches the credentials in the request body
     *  - 405: SMS two-factor is not available on the portal or not required for this user, so there is no code to send
     *  - 429: The portal rate limiter rejected the call - retry after the interval in the `Retry-After` header
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendSmsCode Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-sms-code/
     *
     *
     * @param authRequestDto  (optional)
     * @return [AuthenticationTokenWrapper]
     */
    @POST("api/2.0/authentication/sendsms")
    suspend fun sendSmsCode(@Body authRequestDto: AuthRequestDto? = null): Response<AuthenticationTokenWrapper>

}
