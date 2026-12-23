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


package onlyoffice.docspace.api.sdk.apis.Security

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.SmtpOperationStatusWrapper
import onlyoffice.docspace.api.sdk.models.SmtpSettingsDto
import onlyoffice.docspace.api.sdk.models.SmtpSettingsWrapper

interface SMTPSettingsApi {
    /**
     * GET api/2.0/smtpsettings/smtp/test/status
     * Get SMTP test status
     * Returns the state of the SMTP test email that `GET api/2.0/smtpsettings/smtp/test` started for the portal.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. If the SMTP settings section is turned off for the portal, the call returns 402. This is the call to  poll. Repeat it until `completed` is true. The call changes data only once. The first answer with `completed`  true deletes the finished job. So keep `error` from that answer. If `error` is empty, the mail server accepted the email. An empty answer  means that no test was started, or its result was already returned.
     * Responses:
     *  - 200: The state of the test message of the portal, or an empty answer when no test is on record
     *  - 402: The SMTP settings section is not enabled for this portal
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getSmtpOperationStatus Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-smtp-operation-status/
     *
     *
     * @return [SmtpOperationStatusWrapper]
     */
    @GET("api/2.0/smtpsettings/smtp/test/status")
    suspend fun getSmtpOperationStatus(): Response<SmtpOperationStatusWrapper>

    /**
     * GET api/2.0/smtpsettings/smtp
     * Get SMTP settings
     * Returns the SMTP settings that the portal sends its mail through. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. If the SMTP settings section is turned  off for the portal, the call returns 402. The call is read-only. If `isDefaultSettings` is true, the portal has  no settings of its own and uses those of the installation. A standalone installation then returns its values,  and a cloud portal returns empty fields. The password in `credentialsUserPassword` is always empty. So ask the  user for it before you save the settings again. To check that the mail server accepts mail, use  `GET api/2.0/smtpsettings/smtp/test`.
     * Responses:
     *  - 200: The SMTP settings stored for the portal, with an empty password and `isDefaultSettings` telling whether the configuration of the installation is in use
     *  - 402: The SMTP settings section is not enabled for this portal
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getSmtpSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-smtp-settings/
     *
     *
     * @return [SmtpSettingsWrapper]
     */
    @GET("api/2.0/smtpsettings/smtp")
    suspend fun getSmtpSettings(): Response<SmtpSettingsWrapper>

    /**
     * DELETE api/2.0/smtpsettings/smtp
     * Reset SMTP settings
     * Deletes the SMTP settings of the portal. After this call, the portal uses the mail settings of the  installation. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. If the SMTP settings section is turned off for the portal, the call returns 402. The  call cannot be undone. To use the deleted settings again, save them with `POST api/2.0/smtpsettings/smtp`.  You can repeat the call. If the portal has no settings of its own, it changes nothing. The call returns the  settings now in use, with `isDefaultSettings` true. A standalone installation returns its values, and a cloud  portal returns empty fields. The password is always empty.
     * Responses:
     *  - 200: The settings in force after the reset - the configuration of the installation, or an empty settings object in a cloud portal
     *  - 402: The SMTP settings section is not enabled for this portal
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for resetSmtpSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-smtp-settings/
     *
     *
     * @return [SmtpSettingsWrapper]
     */
    @DELETE("api/2.0/smtpsettings/smtp")
    suspend fun resetSmtpSettings(): Response<SmtpSettingsWrapper>

    /**
     * POST api/2.0/smtpsettings/smtp
     * Save SMTP settings
     * Saves the SMTP settings of the portal and replaces the saved ones or the settings of the installation.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. If the SMTP settings section is turned off for the portal, the call returns 402. The call changes  data. You can repeat it with the same body. The portal uses the new settings for its next email. The call does not  connect to `host` or check the settings. To check them, use `GET api/2.0/smtpsettings/smtp/test` after this  call. If `port` is omitted, the portal saves `25`. If `enableAuth` is false, the portal saves `useNtlm` as false.  It returns the saved settings with an empty password. The call returns 400 if `host` or  `senderAddress` is empty, or `senderDisplayName` is missing. It also returns 400 if `enableAuth` is true and  `credentialsUserName` or `credentialsUserPassword` is empty. It also returns 400 if a text field is too long or  `port` is out of range. Nothing is saved after a 400. To return to the settings of the installation, use  `DELETE api/2.0/smtpsettings/smtp`.
     * Responses:
     *  - 200: The SMTP settings now stored for the portal, with an empty password
     *  - 400: The request body cannot be read, `host` or `senderAddress` is empty, `senderDisplayName` is missing, `enableAuth` is true without `credentialsUserName` or `credentialsUserPassword`, a text field is longer than 255 characters, or `port` is outside 1-65535
     *  - 402: The SMTP settings section is not enabled for this portal
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveSmtpSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-smtp-settings/
     *
     *
     * @param smtpSettingsDto  (optional)
     * @return [SmtpSettingsWrapper]
     */
    @POST("api/2.0/smtpsettings/smtp")
    suspend fun saveSmtpSettings(@Body smtpSettingsDto: SmtpSettingsDto? = null): Response<SmtpSettingsWrapper>

    /**
     * GET api/2.0/smtpsettings/smtp/test
     * Test SMTP settings
     * Starts a job that sends a test email through the saved SMTP settings of the portal. The portal sends it to the  email address of the caller. First, save the settings with `POST api/2.0/smtpsettings/smtp`. Without them, the  job uses the settings of the installation. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. If the SMTP settings section is turned off for the portal, the  call returns 402. The call queues work and sends an email. While a test runs, a repeated call returns the same  job. After the test ends, each call sends another email. The call returns before the email is sent. Repeat  `GET api/2.0/smtpsettings/smtp/test/status` until `completed` is true. Then an empty `error` means that the  mail server accepted the email. Otherwise, `error` holds the reason. A failed test does not make the request  fail. By default, the limit is 5 calls in 15 minutes per user. More calls return 429.
     * Responses:
     *  - 200: The state of the queued test message, to be polled until `completed` is true
     *  - 402: The SMTP settings section is not enabled for this portal
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for testSmtpSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/test-smtp-settings/
     *
     *
     * @return [SmtpOperationStatusWrapper]
     */
    @GET("api/2.0/smtpsettings/smtp/test")
    suspend fun testSmtpSettings(): Response<SmtpOperationStatusWrapper>

}
