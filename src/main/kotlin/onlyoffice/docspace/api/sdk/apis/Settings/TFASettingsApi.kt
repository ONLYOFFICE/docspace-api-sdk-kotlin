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

import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.TfaAppCodeArrayWrapper
import onlyoffice.docspace.api.sdk.models.TfaConfirmDataWrapper
import onlyoffice.docspace.api.sdk.models.TfaRequestDto
import onlyoffice.docspace.api.sdk.models.TfaSettingsArrayWrapper
import onlyoffice.docspace.api.sdk.models.TfaSetupCodeWrapper
import onlyoffice.docspace.api.sdk.models.TfaValidateRequestDto

interface TFASettingsApi {
    /**
     * GET api/2.0/settings/tfaappcodes
     * Get the TFA backup codes
     * Returns the backup codes of the current user's authenticator app, including the spent ones. At sign-in, each  backup code can replace a code from the app once. Any signed-in user can call it, always for their own account.  There is no way to read the codes of another account. If the authenticator method is unavailable or off on the  portal, or no app is linked, the call returns 405. To link an app, use `GET api/2.0/settings/tfaapp/confirm` and  then `POST api/2.0/settings/tfaapp/validate`. The call is read-only. The portal generates the codes when the app  is first linked. To replace the whole set, use `PUT api/2.0/settings/tfaappnewcodes`. By default, there are five  codes of six characters. The installation can set another number and length.
     * Responses:
     *  - 200: The caller's backup codes, each with the flag showing whether it has already been used
     *  - 405: The authenticator method is not enabled on this portal, or the caller has no application linked
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTfaAppCodes Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tfa-app-codes/
     *
     *
     * @return [TfaAppCodeArrayWrapper]
     */
    @GET("api/2.0/settings/tfaappcodes")
    suspend fun getTfaAppCodes(): Response<TfaAppCodeArrayWrapper>

    /**
     * GET api/2.0/settings/tfaapp/confirm
     * Get TFA confirmation data
     * Returns the confirmation link that the current user follows to pass the portal two-factor step. Any signed-in  user can call it, always for their own account. If the portal policy does not require TFA from the caller, the  response body is empty. With the SMS method, the call is read-only and fills only `url`. The link activates a  phone while the account has no activated number. After that, it authorizes the phone. With the authenticator  method, the call changes data. It issues a new confirmation key and sets it as a cookie. Earlier keys stay valid  for one hour by default. The link activates an app while none is linked. Once one is linked, it verifies a code.  If the portal last turned TFA off and the app was linked over a day ago, the call unlinks it. To send the code  from that flow, use `POST api/2.0/settings/tfaapp/validate`. To read the portal policy, use  `GET api/2.0/settings/tfaapp`.
     * Responses:
     *  - 200: The confirmation link for the caller's TFA step, with the cookie filled in for the authenticator method
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTfaConfirmData Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tfa-confirm-data/
     *
     *
     * @return [TfaConfirmDataWrapper]
     */
    @GET("api/2.0/settings/tfaapp/confirm")
    suspend fun getTfaConfirmData(): Response<TfaConfirmDataWrapper>

    /**
     * GET api/2.0/settings/tfaapp
     * Get the TFA settings
     * Returns the two-factor authentication methods the portal offers, with the portal-wide state of each. The list  has at most two entries, `sms` and `app`. Each entry appears only if the installation offers its method. Its  `available` field says if the portal can turn it on. An empty list means the portal offers neither method. Any  signed-in user can call it. The call is read-only. It returns the portal policy, not the caller's own linked  app. To change the policy, use `PUT api/2.0/settings/tfaapp`. To read your own backup codes, use `GET  api/2.0/settings/tfaappcodes`.
     * Responses:
     *  - 200: The TFA methods the portal offers, with the portal-wide state of each
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTfaSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tfa-settings/
     *
     *
     * @return [TfaSettingsArrayWrapper]
     */
    @GET("api/2.0/settings/tfaapp")
    suspend fun getTfaSettings(): Response<TfaSettingsArrayWrapper>

    /**
     * GET api/2.0/settings/tfaapp/setup
     * Generate the TFA setup code
     * Returns the secret that the current user enters in an authenticator app, as a QR code and a key. Sign the  request with the confirmation token of a `TfaActivation` link. With an ordinary sign-in token, the call returns  403. The sign-in flow or `GET api/2.0/settings/tfaapp/confirm` issues that link. The  authenticator method must be the current portal policy, and the account must have no app linked. Otherwise, the  call returns 405. To replace a linked app, first unlink it with `PUT api/2.0/settings/tfaappnewapp`. The first  call changes data and creates the secret. Later calls return the same secret until the app is unlinked. To  finish the setup, send a code from the app to `POST api/2.0/settings/tfaapp/validate`. The call works even when  the portal payment is overdue.
     * Responses:
     *  - 200: The account label, the manual entry key and the QR-code image for linking an authenticator application
     *  - 403: The request is signed with an ordinary sign-in token, not with the confirmation token of a TfaActivation link
     *  - 405: The authenticator method is not enabled on this portal, or the account already has an application linked
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for tfaAppGenerateSetupCode Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/tfa-app-generate-setup-code/
     *
     *
     * @return [TfaSetupCodeWrapper]
     */
    @GET("api/2.0/settings/tfaapp/setup")
    suspend fun tfaAppGenerateSetupCode(): Response<TfaSetupCodeWrapper>

    /**
     * POST api/2.0/settings/tfaapp/validate
     * Validate the TFA code
     * Checks a two-factor code for the account of the confirmation link. Then it completes the pending TFA step. Sign  the request with the confirmation token of a `TfaActivation` or `TfaAuth` link. The sign-in flow or  `GET api/2.0/settings/tfaapp/confirm` issues that link. With an ordinary sign-in token, the call returns 403. It  accepts a code from the app or an unused backup code, which it spends. The call changes data and signs the  account in. It clears the confirmation cookie, but the key stays valid for one hour by default. A repeat with  that key accepts the same app code for 5 minutes. It signs in again and returns `false`. For a `TfaAuth` link,  send the repeat without the new session cookie. A repeat with a spent backup code returns 400. On the first  activation, it also generates the backup codes. It returns `true` for the first activation, and `false` if an  app was already linked. If the authenticator method is off on the portal, the call checks no code and returns  `false`. If the code is wrong, the call returns 400. If the account exceeds the portal login attempt limit  within a minute, the call returns 403. The call works even when the portal payment is overdue.
     * Responses:
     *  - 200: `true` when the code completed a first activation and backup codes were generated, `false` when an application was already linked
     *  - 400: The request body cannot be read or has no `code`, or the code matches neither the authenticator application nor an unused backup code
     *  - 403: The account the confirmation link was issued for has used up the portal's login attempt limit for TFA codes
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for tfaValidateAuthCode Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/tfa-validate-auth-code/
     *
     *
     * @param tfaValidateRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/settings/tfaapp/validate")
    suspend fun tfaValidateAuthCode(@Body tfaValidateRequestDto: TfaValidateRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/settings/tfaappnewapp
     * Unlink the TFA application
     * Unlinks the authenticator app from an account. While the portal requires TFA, the account must link a new app at  its next sign-in. To reset your own app, pass your own ID in `id`. Only the portal owner can reset the app of  another account. Other callers get 403, including DocSpace admins. The call also returns 403 for a missing or  unknown `id`, the empty GUID, or a terminated account. If the authenticator method is unavailable on the portal  or the account has no app linked, the call returns 405. The call changes data and cannot be undone. It deletes  the app and the backup codes of the account. It also signs out all sessions of the account. For your own  account, it then sets a new session cookie. A repeated call returns 405. For your own account, the call returns  the activation link to follow next and sets its confirmation cookie. For another account, the call returns an  empty string and emails its user about the reset. The portal policy does not change. The account links a new app  through `GET api/2.0/settings/tfaapp/confirm`. To turn TFA off for everyone, use `PUT api/2.0/settings/tfaapp`.  The call returns 400 if a body field is unreadable, such as an `id` that is not a GUID.
     * Responses:
     *  - 200: The activation link when the caller reset their own application, or an empty string when another member's was reset
     *  - 400: The request body cannot be read, `type` is `null`, an empty string or a string that is neither a number nor built from the names `None`, `Sms` and `App`, or a `trustedIps` entry is not a single address, an inclusive range or a CIDR block, although this call reads only `id`
     *  - 403: The caller is not the portal owner, the account cannot be resolved from `id`, or the account is terminated
     *  - 405: The authenticator method is not enabled on this portal, or the account has no application linked
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unlinkTfaApp Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-tfa-app/
     *
     *
     * @param tfaRequestDto  (optional)
     * @return [StringWrapper]
     */
    @PUT("api/2.0/settings/tfaappnewapp")
    suspend fun unlinkTfaApp(@Body tfaRequestDto: TfaRequestDto? = null): Response<StringWrapper>

    /**
     * PUT api/2.0/settings/tfaappnewcodes
     * Regenerate the TFA backup codes
     * Replaces the current user's backup codes with a new set and returns it. Use it after the old codes are spent or  may have leaked. Any signed-in user can call it, always for their own account. If the authenticator method is  unavailable on the portal or no app is linked, the call returns 405. The call changes data, and the old codes  stop working immediately. Store the new codes before you leave the response. Do not repeat it. Each call creates  another set and discards the previous one, so a retry returns different codes. The new codes are unused. By  default, there are five codes of six characters. The installation can set another number and length. The secret  of the linked app does not change, so the app keeps working. To read the current set without a change, use  `GET api/2.0/settings/tfaappcodes`.
     * Responses:
     *  - 200: The newly generated backup codes, all unused, replacing the caller's previous set
     *  - 405: The authenticator method is not enabled on this portal, or the caller has no application linked
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateTfaAppCodes Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tfa-app-codes/
     *
     *
     * @return [TfaAppCodeArrayWrapper]
     */
    @PUT("api/2.0/settings/tfaappnewcodes")
    suspend fun updateTfaAppCodes(): Response<TfaAppCodeArrayWrapper>

    /**
     * PUT api/2.0/settings/tfaapp
     * Update the TFA settings
     * Sets the portal-wide two-factor authentication policy. With `type` `1`, it switches on the SMS method, and with  `2`, the authenticator app. With `0`, it turns TFA off. Switching one method on switches the  other off. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. If `id` or `mandatoryUsers` names the portal owner while `id` is not the caller, the call  returns 403. The call changes data and replaces the trusted and mandatory lists. Switching a method on signs out  every session on the portal, including the caller's. With `type` `1` or `2`, a repeated call saves the same  policy and signs everyone out again. You can repeat a call that turns TFA off. It returns `true` if it switched  a method on. It returns `false` if it turned TFA off. To also get the caller's own confirmation link, use  `PUT api/2.0/settings/tfaappwithlink`. If the method is unavailable on the portal or SMS has no provider, the  call returns 405. The call returns 400 for a missing, unreadable or unknown `type`, or a malformed ID. It also  returns 400 if a `trustedIps` entry is not an address, range, or CIDR block. Then the policy stays as it was. It  works even when the portal payment is overdue.
     * Responses:
     *  - 200: `true` when the SMS or the authenticator method was switched on, `false` when TFA was turned off
     *  - 400: The request body cannot be read, `type` is missing, `null`, an empty string, a string that is neither a number nor names a method (`None`, `Sms`, `App`), or a value other than 0, 1 and 2, or a `trustedIps` entry is not a single address, an inclusive range or a CIDR block
     *  - 403: The caller has no portal-settings right, or names the owner's account in `id` or `mandatoryUsers` while `id` is not the caller's own
     *  - 405: The requested method is not enabled on this portal, or the SMS method has no configured provider
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateTfaSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tfa-settings/
     *
     *
     * @param tfaRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/settings/tfaapp")
    suspend fun updateTfaSettings(@Body tfaRequestDto: TfaRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/settings/tfaappwithlink
     * Update TFA settings with a link
     * Sets the portal-wide two-factor policy as `PUT api/2.0/settings/tfaapp` does. It also returns the caller's own  confirmation link. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. If `id` or `mandatoryUsers` names the portal owner while `id` is not the caller, the call  returns 403. With `type` `0`, the call turns TFA off. The call changes data. Switching a method on signs  out every session on the portal. With `type` `1` or `2`, a repeated call signs everyone out again and returns a  new link. You can repeat a call that turns TFA off. The call returns an empty string if it turned TFA off or the  caller is exempt. Usually, the caller is exempt through their own address in `trustedIps`. For the authenticator  method, the call sets the link's cookie but does not return its value. To get the value, use  `GET api/2.0/settings/tfaapp/confirm`, which issues a new link. If the method is unavailable on the portal or  SMS has no provider, the call returns 405. A missing, unreadable or unknown `type` returns 400. A malformed  ID returns 400 too. A `trustedIps` entry that is not an address, range, or CIDR block returns 400 as well.
     * Responses:
     *  - 200: The caller's own confirmation link, or an empty string when TFA was turned off or the caller is exempt
     *  - 400: The request body cannot be read, `type` is missing, `null`, an empty string, a string that is neither a number nor names a method (`None`, `Sms`, `App`), or a value other than 0, 1 and 2, or a `trustedIps` entry is not a single address, an inclusive range or a CIDR block
     *  - 403: The caller has no portal-settings right, or names the owner's account in `id` or `mandatoryUsers` while `id` is not the caller's own
     *  - 405: The requested method is not enabled on this portal, or the SMS method has no configured provider
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateTfaSettingsLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tfa-settings-link/
     *
     *
     * @param tfaRequestDto  (optional)
     * @return [StringWrapper]
     */
    @PUT("api/2.0/settings/tfaappwithlink")
    suspend fun updateTfaSettingsLink(@Body tfaRequestDto: TfaRequestDto? = null): Response<StringWrapper>

}
