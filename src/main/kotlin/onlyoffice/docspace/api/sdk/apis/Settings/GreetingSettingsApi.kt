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
import onlyoffice.docspace.api.sdk.models.GreetingSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.StringWrapper

interface GreetingSettingsApi {
    /**
     * GET api/2.0/settings/greetingsettings
     * Get greeting settings
     * Returns the greeting title of the current portal as a plain string. The portal shows it as the welcome heading  on the sign-in page and keeps it as the portal name. Any signed-in user can call it, including a guest. The  call is read-only. The answer is never empty. If the portal has no title, the call returns the built-in  default caption in the language of the caller. So the answer cannot tell a saved title from the  default one. To check that, use `GET api/2.0/settings/greetingsettings/isdefault`. The `greetingSettings`  field of `GET api/2.0/settings` has the same string. The title is not the portal address or the white-label  logo text. To read the logo text, use `GET api/2.0/settings/whitelabel/logotext`.
     * Responses:
     *  - 200: The greeting title of the portal, or the localized default caption when the portal has no title of its own
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGreetingSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-greeting-settings/
     *
     *
     * @return [StringWrapper]
     */
    @GET("api/2.0/settings/greetingsettings")
    suspend fun getGreetingSettings(): Response<StringWrapper>

    /**
     * GET api/2.0/settings/greetingsettings/isdefault
     * Check the default greeting settings
     * Returns whether the current portal shows the built-in greeting caption instead of a title of its own. Any  signed-in user can call it, including a guest. The call is read-only. It returns `true` while the portal  stores no title, and `false` after a non-empty title is saved. The portal stores no title after an empty  `title` is saved. It also stores none after `POST api/2.0/settings/greetingsettings/restore` if the  installation configures no portal name. For a missing title, `GET api/2.0/settings/greetingsettings` returns  the default caption. So only this call tells the default greeting from a custom title with the same words.  The answer covers only the greeting title. To check the white-label logos and logo text, use  `GET api/2.0/settings/whitelabel/logos/isdefault` and `GET api/2.0/settings/whitelabel/logotext/isdefault`.
     * Responses:
     *  - 200: Boolean value: true if the portal has no greeting title of its own and the built-in default caption is shown
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getIsDefaultGreetingSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-greeting-settings/
     *
     *
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/settings/greetingsettings/isdefault")
    suspend fun getIsDefaultGreetingSettings(): Response<BooleanWrapper>

    /**
     * POST api/2.0/settings/greetingsettings/restore
     * Restore the greeting settings
     * Resets the greeting title of the current portal to the portal name configured for the installation. If the  installation configures no name, the stored title becomes empty. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and the change  applies immediately to every user of the portal. You can repeat it, and a second call changes nothing. It  returns the title in force after the reset. For an empty title, it returns the localized default caption.  Then `GET api/2.0/settings/greetingsettings/isdefault` returns `true`. The call does not reset the portal  logos or the white-label logo text. To reset them, use `PUT api/2.0/settings/whitelabel/logos/restore` and  `PUT api/2.0/settings/whitelabel/logotext/restore`. To set a custom title, use  `POST api/2.0/settings/greetingsettings`.
     * Responses:
     *  - 200: The greeting title in force after the restore, or the localized default caption when the installation configures none
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for restoreGreetingSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-greeting-settings/
     *
     *
     * @return [StringWrapper]
     */
    @POST("api/2.0/settings/greetingsettings/restore")
    suspend fun restoreGreetingSettings(): Response<StringWrapper>

    /**
     * POST api/2.0/settings/greetingsettings
     * Save the greeting settings
     * Replaces the greeting title of the current portal with `title` and stores it as the portal name. An empty  `title` clears the title. Then the portal shows the built-in default caption, and  `GET api/2.0/settings/greetingsettings/isdefault` returns `true`. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and the new  title applies immediately to every user of the portal. You can repeat it with the same body. On a free or  trial cloud plan, the call checks the title against the character rule of the installation. A paid cloud plan  and a server installation skip this check. The call returns a localized confirmation message, not the stored  title. To read the title, use `GET api/2.0/settings/greetingsettings`. The call returns 400 if `title` is  missing, too long, or breaks the character rule.
     * Responses:
     *  - 200: A localized message confirming that the greeting title has been saved
     *  - 400: The request body cannot be read or has no `title`, the `title` is longer than 255 characters, or on a free or trial cloud plan it breaks the character rule of the installation
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveGreetingSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-greeting-settings/
     *
     *
     * @param greetingSettingsRequestDto  (optional)
     * @return [StringWrapper]
     */
    @POST("api/2.0/settings/greetingsettings")
    suspend fun saveGreetingSettings(@Body greetingSettingsRequestDto: GreetingSettingsRequestDto? = null): Response<StringWrapper>

}
