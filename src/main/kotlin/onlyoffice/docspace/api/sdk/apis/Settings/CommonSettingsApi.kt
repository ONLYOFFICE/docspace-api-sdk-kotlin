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

import onlyoffice.docspace.api.sdk.models.CustomColorThemesSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.CustomColorThemesSettingsWrapper
import onlyoffice.docspace.api.sdk.models.DeepLinkConfigurationRequestDto
import onlyoffice.docspace.api.sdk.models.DefaultProductRequestDto
import onlyoffice.docspace.api.sdk.models.DnsSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.EmailActivationSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.EmailActivationSettingsWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.MailDomainSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.PaymentSettingsWrapper
import onlyoffice.docspace.api.sdk.models.SettingsWrapper
import onlyoffice.docspace.api.sdk.models.SocketSettingsWrapper
import onlyoffice.docspace.api.sdk.models.StringArrayWrapper
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.StudioDefaultPageSettingsWrapper
import onlyoffice.docspace.api.sdk.models.TenantAiAccessSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.TenantAiAccessSettingsWrapper
import onlyoffice.docspace.api.sdk.models.TenantDeepLinkSettingsWrapper
import onlyoffice.docspace.api.sdk.models.TenantUserInvitationSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.TenantUserInvitationSettingsWrapper
import onlyoffice.docspace.api.sdk.models.TimezoneArrayWrapper
import onlyoffice.docspace.api.sdk.models.WizardRequestDto
import onlyoffice.docspace.api.sdk.models.WizardSettingsWrapper

interface CommonSettingsApi {
    /**
     * PUT api/2.0/settings/closeadminhelper
     * Close the admin helper
     * Hides the admin helper tip for the calling account. It does not hide the tip for other admins. Requires a  DocSpace admin on a Standalone installation outside custom mode. In other cases, the call returns 415. The  call changes data, and you can repeat it. It returns no data.
     * Responses:
     *  - 200: The admin helper tip was dismissed for the caller
     *  - 415: The caller is not a DocSpace administrator, or the portal is on SaaS, custom mode, or not Standalone
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for closeAdminHelper Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/close-admin-helper/
     *
     *
     * @return [Unit]
     */
    @PUT("api/2.0/settings/closeadminhelper")
    suspend fun closeAdminHelper(): Response<Unit>

    /**
     * PUT api/2.0/settings/wizard/complete
     * Complete the Wizard settings
     * Completes the first setup of the portal. It sets the email and password of the portal owner, the language, and  the time zone. It also applies the license if the installation needs one. An Enterprise installation may have no  license file while its editing service runs a trial. Then the call puts the portal's trial in force instead.  That trial ends by the day the editing service's trial ends. The license then counts as accepted. If the  portal's own trial already ended, a license file is still required. A license file activated later replaces the  trial.  If the editing service does not answer at that moment, the portal keeps its own trial and its end. Then a  license file is still required if that trial is not in force or already ended. It is also required if the  editing service last said it has no trial, or that its trial ended. Without a required file, the call returns 400  and does not complete the wizard. Sign the request with the confirmation token of the setup wizard, whose account  also needs the EditPortalSettings permission. Other callers get 403. Take the token from `wizardToken` of  `GET api/2.0/settings` before setup is complete. The call changes data. A repeated call returns 409. If the  email changes, the owner must confirm the new address. It returns the wizard settings with `completed` set. The  call returns 400 if `email` or `passwordHash` is missing, or the email is malformed. It also returns 400 if the  new password is the owner's current password. A license that is invalid or starts later also returns 400.
     * Responses:
     *  - 200: Resulting wizard settings, including the completed flag
     *  - 400: The request body cannot be read or has no `email` or `passwordHash`, the email address is empty or malformed, the new password is the current password of the owner, or the license is missing, invalid or starts in the future
     *  - 403: The account the confirmation link was issued for has no portal-settings right
     *  - 409: The setup wizard has already been completed
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for completeWizard Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/complete-wizard/
     *
     *
     * @param wizardRequestDto  (optional)
     * @return [WizardSettingsWrapper]
     */
    @PUT("api/2.0/settings/wizard/complete")
    suspend fun completeWizard(@Body wizardRequestDto: WizardRequestDto? = null): Response<WizardSettingsWrapper>

    /**
     * POST api/2.0/settings/deeplink
     * Configure the deep link settings
     * Sets how mobile devices open portal links: in the browser, in the app, or by asking the user. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. You can repeat it with the same body. It returns the saved settings. To read them without  signing in, use `GET api/2.0/settings/deeplink`. Without `deepLinkSettings` or with an undefined mode, the  call returns 400 and saves nothing.
     * Responses:
     *  - 200: Saved deep link handling settings
     *  - 400: The body has no `deepLinkSettings`, or the handling mode is not one of the supported deep link handling values
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for configureDeepLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/configure-deep-link/
     *
     *
     * @param deepLinkConfigurationRequestDto  (optional)
     * @return [TenantDeepLinkSettingsWrapper]
     */
    @POST("api/2.0/settings/deeplink")
    suspend fun configureDeepLink(@Body deepLinkConfigurationRequestDto: DeepLinkConfigurationRequestDto? = null): Response<TenantDeepLinkSettingsWrapper>

    /**
     * DELETE api/2.0/settings/colortheme
     * Delete a color theme
     * Deletes a custom color theme of the portal by its ID. Requires the EditPortalSettings permission, which the  portal owner and DocSpace admins have. Other callers get 403. The call changes data, and you can repeat it.  For the ID of a built-in or a deleted theme, it changes nothing and returns no error. If the deleted theme was  selected, the portal selects the theme with the lowest remaining ID. It returns all remaining themes and the  selected one.
     * Responses:
     *  - 200: Updated color theme configuration: saved themes, selected theme, and plan limit
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deletePortalColorTheme Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-portal-color-theme/
     *
     *
     * @param id The theme to remove, by theme ID. An ID belonging to a built-in theme leaves the list untouched, and so does  one that is already gone - neither is reported as an error. Removing the theme currently in use moves the  portal to the remaining theme with the lowest ID.
     * @return [CustomColorThemesSettingsWrapper]
     */
    @DELETE("api/2.0/settings/colortheme")
    suspend fun deletePortalColorTheme(@Query("id") id: kotlin.Int): Response<CustomColorThemesSettingsWrapper>

    /**
     * GET api/2.0/settings/deeplink
     * Get the deep link settings
     * Returns how mobile devices open portal links: in the browser, in the app, or by asking the user. Anyone can  call it without signing in. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified`  value of the last answer. If nothing changed, it returns 304 with an empty body. To change the mode, use  `POST api/2.0/settings/deeplink`.
     * Responses:
     *  - 200: Current deep link handling settings
     *  - 304: The deep link settings have not changed since the `Last-Modified` value sent back in `If-Modified-Since`; the body is empty
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getDeepLinkSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-deep-link-settings/
     *
     *
     * @return [TenantDeepLinkSettingsWrapper]
     */
    @GET("api/2.0/settings/deeplink")
    suspend fun getDeepLinkSettings(): Response<TenantDeepLinkSettingsWrapper>

    /**
     * GET api/2.0/settings/payment
     * Get the payment settings
     * Returns the payment settings of the portal: sales email, purchase URL, license state, and purchase limit.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. It works even when the portal is unpaid, so the caller can find the link to pay.
     * Responses:
     *  - 200: Payment-related settings: sales contact, buy URL, Standalone flag, license, and quota cap
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPaymentSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-payment-settings/
     *
     *
     * @return [PaymentSettingsWrapper]
     */
    @GET("api/2.0/settings/payment")
    suspend fun getPaymentSettings(): Response<PaymentSettingsWrapper>

    /**
     * GET api/2.0/settings/colortheme
     * Get a color theme
     * Returns the color themes of the portal, the selected theme, and the limit on their number. Anyone can call it  without signing in, even when the portal is unpaid, suspended, or blocked. The call is read-only. It supports  `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns 304 with  an empty body.
     * Responses:
     *  - 200: Current color theme configuration: saved themes, selected theme, and plan limit
     *  - 304: The color theme configuration has not changed since the `Last-Modified` value sent back in `If-Modified-Since`; the body is empty
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortalColorTheme Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-color-theme/
     *
     *
     * @return [CustomColorThemesSettingsWrapper]
     */
    @GET("api/2.0/settings/colortheme")
    suspend fun getPortalColorTheme(): Response<CustomColorThemesSettingsWrapper>

    /**
     * GET api/2.0/settings/machine
     * Get the portal hostname
     * Returns the host name of the current request, as its `Host` header states it. Sign the request with the  confirmation token of the setup wizard. A signed-in user without the token gets 403, even a DocSpace admin. An  invalid or expired token returns 401. Take the token from `wizardToken` of `GET api/2.0/settings` before setup  is complete. The call is read-only. The value is the name that the caller connected to, such as the public  name of a proxy. It can differ from the alias or the custom domain of the portal.
     * Responses:
     *  - 200: Hostname the current request arrived on
     *  - 401: The caller is not signed in and sent no setup wizard token, or the token is invalid or expired
     *  - 403: The caller is signed in but sent no setup wizard token, whatever their role
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortalHostname Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-hostname/
     *
     *
     * @return [StringWrapper]
     */
    @GET("api/2.0/settings/machine")
    suspend fun getPortalHostname(): Response<StringWrapper>

    /**
     * GET api/2.0/settings/logo
     * Get a portal logo
     * Returns the absolute URL of the current logo of the portal. If the portal has no custom logo, the URL points  to the default DocSpace logo. Any signed-in user can call it, including a guest. The call is read-only. It  supports `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns  304 with an empty body.
     * Responses:
     *  - 200: Absolute URL of the portal's current logo image
     *  - 304: The portal logo has not changed since the `Last-Modified` value sent back in `If-Modified-Since`; the body is empty
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortalLogo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-logo/
     *
     *
     * @return [StringWrapper]
     */
    @GET("api/2.0/settings/logo")
    suspend fun getPortalLogo(): Response<StringWrapper>

    /**
     * GET api/2.0/settings
     * Get the portal settings
     * Returns the general portal settings: culture, branding, feature flags, and installation type. Anyone can call  it without signing in, even when the portal is unpaid, suspended, or blocked. The call is read-only. The  fields depend on the caller. An anonymous caller gets only public fields, such as culture, branding, and setup  and join hints. A signed-in caller also gets the owner ID, time zone, invitation limit, and feature flags. A  DocSpace admin also gets the low wallet balance flag. Password hashing parameters come back to an anonymous  caller, or if `withPassword` is true. Use them to hash a password for the sign-in operations.
     * Responses:
     *  - 200: Current portal settings, tailored to the caller's authentication state
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortalSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-settings/
     *
     *
     * @param withpassword Whether the answer also carries the salt, iteration count and hash size a client needs to hash a password  before sending it to the authentication operations. They are included for an anonymous caller anyway; for a  signed-in one they are left out unless this is set. (optional)
     * @return [SettingsWrapper]
     */
    @GET("api/2.0/settings")
    suspend fun getPortalSettings(@Query("withpassword") withpassword: kotlin.Boolean? = null): Response<SettingsWrapper>

    /**
     * GET api/2.0/settings/socket
     * Get the socket settings
     * Returns the base URL of the real-time notification hub of the portal. Apps connect to it to get live updates.  Any signed-in user can call it, including a guest. The call is read-only. The value comes from the server  configuration, and no API operation changes it. An empty `url` means that the portal has no hub, so do not  connect.
     * Responses:
     *  - 200: Base URL of the portal's real-time notification hub
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getSocketSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-socket-settings/
     *
     *
     * @return [SocketSettingsWrapper]
     */
    @GET("api/2.0/settings/socket")
    suspend fun getSocketSettings(): Response<SocketSettingsWrapper>

    /**
     * GET api/2.0/settings/cultures
     * Get supported languages
     * Returns the codes of the languages that the installation supports, such as `en-US`. Anyone can call it without  signing in, even when the portal is unpaid. The call is read-only. It returns the whole list without paging.  It supports `If-None-Match` with the `ETag` of the last answer. If the list did not change, it returns 304  with an empty body.
     * Responses:
     *  - 200: Language codes of every culture currently enabled on the portal
     *  - 304: The list of enabled cultures has not changed since the `ETag` sent back in `If-None-Match`; the body is empty
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getSupportedCultures Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-supported-cultures/
     *
     *
     * @return [StringArrayWrapper]
     */
    @GET("api/2.0/settings/cultures")
    suspend fun getSupportedCultures(): Response<StringArrayWrapper>

    /**
     * GET api/2.0/settings/ai-access
     * Get the AI access settings
     * Returns whether AI features are turned on for the portal: chat, agents, and vectorization. They are on by  default. Any signed-in user can call it, including a guest. The call is read-only. If AI is turned off, all AI  operations and folders are unavailable to every user.
     * Responses:
     *  - 200: Whether AI functionality is currently enabled for the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantAiAccessSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-ai-access-settings/
     *
     *
     * @return [TenantAiAccessSettingsWrapper]
     */
    @GET("api/2.0/settings/ai-access")
    suspend fun getTenantAiAccessSettings(): Response<TenantAiAccessSettingsWrapper>

    /**
     * GET api/2.0/settings/invitationsettings
     * Get the user invitation settings
     * Returns whether the portal allows invitations of new members and of guests. Anyone can call it without signing  in. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified` value of the last answer.  If nothing changed, it returns 304 with an empty body.
     * Responses:
     *  - 200: Whether inviting new members and new guests is currently allowed
     *  - 304: The invitation settings have not changed since the `Last-Modified` value sent back in `If-Modified-Since`; the body is empty
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantUserInvitationSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-user-invitation-settings/
     *
     *
     * @return [TenantUserInvitationSettingsWrapper]
     */
    @GET("api/2.0/settings/invitationsettings")
    suspend fun getTenantUserInvitationSettings(): Response<TenantUserInvitationSettingsWrapper>

    /**
     * GET api/2.0/settings/timezones
     * Get time zones
     * Returns the time zones of the server, with the IANA ID and the display name of each. The list always includes  UTC and is sorted by standard UTC offset, without daylight saving time. Requires a DocSpace admin, or the  confirmation token of the setup wizard. Other signed-in users get 403. An invalid or expired token returns 401.  The call is read-only. It returns the whole list without paging. Use the returned `id` values where the portal  asks for a time zone.
     * Responses:
     *  - 200: Every time zone known to the host, with its IANA ID and display name
     *  - 401: The caller is not signed in and sent no setup wizard token, or the token is invalid or expired
     *  - 403: The caller is signed in but is not a DocSpace admin and sent no setup wizard token
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTimeZones Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-time-zones/
     *
     *
     * @return [TimezoneArrayWrapper]
     */
    @GET("api/2.0/settings/timezones")
    suspend fun getTimeZones(): Response<TimezoneArrayWrapper>

    /**
     * PUT api/2.0/settings/defaultfolder
     * Set the default folder
     * Sets the section that opens first for the calling user, such as My documents, rooms, or favorites. Any  signed-in user can call it, including a guest. It does not change the setting of other users. The call changes  data. You can repeat it with the same body. It returns the saved setting. The call returns 400 for a missing  or unsupported type, or for My documents chosen by a guest.
     * Responses:
     *  - 200: Saved default folder setting for the current user
     *  - 400: The request body cannot be read or has no `defaultFolderType`, the folder is not one a start page can be set to, or a guest chooses My documents
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveDefaultFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-default-folder/
     *
     *
     * @param defaultProductRequestDto  (optional)
     * @return [StudioDefaultPageSettingsWrapper]
     */
    @PUT("api/2.0/settings/defaultfolder")
    suspend fun saveDefaultFolder(@Body defaultProductRequestDto: DefaultProductRequestDto? = null): Response<StudioDefaultPageSettingsWrapper>

    /**
     * PUT api/2.0/settings/dns
     * Save the DNS settings
     * Sets a custom domain for the portal on a Standalone installation, or removes it. The portal address then  changes to that domain. If `enable` is false or the name is empty, the call removes the custom domain. On  SaaS, the call returns 415. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call changes data. Do not repeat it with the same domain. You can repeat  a removal. After the change, CSP settings that named the old domain name the new one. The call returns 400 if  `dnsName` is not a valid domain name, or is too short or too long. A reserved name or the name of another  portal also returns 400. If the installation hides this section, the call returns 402.
     * Responses:
     *  - 200: Confirmation that the DNS mapping was updated
     *  - 400: `dnsName` is not a valid domain name, its length is out of range, or it is reserved or already used by another portal
     *  - 402: The installation hides the DNS settings section
     *  - 403: The caller has no portal-settings right
     *  - 415: The portal is not a Standalone installation, so a custom domain cannot be mapped
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveDnsSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-dns-settings/
     *
     *
     * @param dnsSettingsRequestDto  (optional)
     * @return [StringWrapper]
     */
    @PUT("api/2.0/settings/dns")
    suspend fun saveDnsSettings(@Body dnsSettingsRequestDto: DnsSettingsRequestDto? = null): Response<StringWrapper>

    /**
     * POST api/2.0/settings/maildomainsettings
     * Save the mail domain settings
     * Changes the trusted mail domains of the portal. People with an email address in these domains can join the  portal without an invitation. The `type` value picks the mode: no trusted domains, the domains of `domains`,  or any domain. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call changes data. You can repeat it with the same body. For the `Custom` mode, the  call trims and lowercases each domain. For other modes, it ignores `domains`. It returns a confirmation text,  not the saved settings. To read them, use `GET api/2.0/settings`. The call returns 400 for a missing field, an  empty `Custom` list, or an empty or malformed domain. In that case, it saves nothing.
     * Responses:
     *  - 200: Confirmation message that the trusted mail domain settings were saved
     *  - 400: The request body cannot be read or has no `type`, `domains` or `inviteUsersAsVisitors`, or the trust type is `Custom` and the domain list is empty or holds an empty or malformed domain
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveMailDomainSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-mail-domain-settings/
     *
     *
     * @param mailDomainSettingsRequestDto  (optional)
     * @return [StringWrapper]
     */
    @POST("api/2.0/settings/maildomainsettings")
    suspend fun saveMailDomainSettings(@Body mailDomainSettingsRequestDto: MailDomainSettingsRequestDto? = null): Response<StringWrapper>

    /**
     * PUT api/2.0/settings/colortheme
     * Save a color theme
     * Adds or changes a custom color theme of the portal, or selects the theme that the portal uses. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. With `theme`, the call changes the theme with the same ID or adds a new one. A repeated  call with a theme ID of 0 adds another theme. A built-in theme ID also adds a new theme and keeps the built-in  one. If the portal already has `limit` themes, the call skips a new theme and returns no error. So compare the  returned `themes` with what you sent. With `selected`, the call applies the theme with that ID. It ignores an  ID that no theme has. It returns all themes and the selected one.
     * Responses:
     *  - 200: Updated color theme configuration: saved themes, selected theme, and plan limit
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for savePortalColorTheme Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-portal-color-theme/
     *
     *
     * @param customColorThemesSettingsRequestDto  (optional)
     * @return [CustomColorThemesSettingsWrapper]
     */
    @PUT("api/2.0/settings/colortheme")
    suspend fun savePortalColorTheme(@Body customColorThemesSettingsRequestDto: CustomColorThemesSettingsRequestDto? = null): Response<CustomColorThemesSettingsWrapper>

    /**
     * POST api/2.0/settings/ai-access
     * Set the AI access settings
     * Turns AI features on or off for the whole portal: chat, agents, and vectorization. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. You can repeat it with the same body. Turning AI off hides the AI agents and AI rooms  folders from all users. AI rooms and their files then return 403, and AI chat operations stop working. The  call deletes nothing, so turning AI on again restores access. It returns the saved setting.
     * Responses:
     *  - 200: Saved AI access setting for the portal
     *  - 403: The caller is not a DocSpace administrator, so the AI access setting cannot be changed
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setTenantAiAccessSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-ai-access-settings/
     *
     *
     * @param tenantAiAccessSettingsRequestDto  (optional)
     * @return [TenantAiAccessSettingsWrapper]
     */
    @POST("api/2.0/settings/ai-access")
    suspend fun setTenantAiAccessSettings(@Body tenantAiAccessSettingsRequestDto: TenantAiAccessSettingsRequestDto? = null): Response<TenantAiAccessSettingsWrapper>

    /**
     * PUT api/2.0/settings/emailactivation
     * Update the email activation settings
     * Sets whether the calling user sees the reminder to confirm their email address. Any signed-in user can call  it. It does not change the setting of other users. The call changes data. You can repeat it with the same  body. The call does not check whether the address is already confirmed. It returns the saved setting.
     * Responses:
     *  - 200: Email activation settings exactly as submitted
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateEmailActivationSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-email-activation-settings/
     *
     *
     * @param emailActivationSettingsRequestDto  (optional)
     * @return [EmailActivationSettingsWrapper]
     */
    @PUT("api/2.0/settings/emailactivation")
    suspend fun updateEmailActivationSettings(@Body emailActivationSettingsRequestDto: EmailActivationSettingsRequestDto? = null): Response<EmailActivationSettingsWrapper>

    /**
     * PUT api/2.0/settings/invitationsettings
     * Update the user invitation settings
     * Sets whether the portal allows invitations of new members and of guests. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call changes data. You  can repeat it with the same body. Turning invitations off blocks only new ones. Links already sent keep  working, and invited people stay. It returns the saved setting.
     * Responses:
     *  - 200: Saved user invitation settings
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateInvitationSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-invitation-settings/
     *
     *
     * @param tenantUserInvitationSettingsRequestDto  (optional)
     * @return [TenantUserInvitationSettingsWrapper]
     */
    @PUT("api/2.0/settings/invitationsettings")
    suspend fun updateInvitationSettings(@Body tenantUserInvitationSettingsRequestDto: TenantUserInvitationSettingsRequestDto? = null): Response<TenantUserInvitationSettingsWrapper>

}
