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

import onlyoffice.docspace.api.sdk.models.CookieSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.CookieSettingsWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringWrapper

interface CookiesApi {
    /**
     * GET api/2.0/settings/cookiesettings
     * Get the cookie lifetime settings
     * Returns how long a sign-in session of the portal stays valid. The answer has `lifeTime` in minutes and the  `enabled` flag that turns this limit on. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. The call is read-only. The pair is for the whole portal, not for  the calling user. A portal that nobody has configured returns `lifeTime` 1440, one day, with `enabled` false.  Read the two fields together. While `enabled` is false, the portal ignores the number and a session lasts a  year. If `lifeTime` is 0 and `enabled` is true, sessions never expire on their own. If the installation hides  the cookie section, the call returns the default pair instead of the stored one. The `cookieSettingsEnabled`  field of `GET api/2.0/settings` has the same flag without the number. To change the pair, use  `PUT api/2.0/settings/cookiesettings`.
     * Responses:
     *  - 200: The authentication session lifetime of the portal in minutes together with the flag that says whether that limit is applied
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCookieSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-cookie-settings/
     *
     *
     * @return [CookieSettingsWrapper]
     */
    @GET("api/2.0/settings/cookiesettings")
    suspend fun getCookieSettings(): Response<CookieSettingsWrapper>

    /**
     * PUT api/2.0/settings/cookiesettings
     * Update the cookie lifetime settings
     * Changes how long a sign-in session of the portal stays valid. Send the limit in minutes as `lifeTime`, and turn  it on with `enabled`. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins  have. Other callers get 403. If the installation hides the cookie section, the call saves nothing and  returns 402. The call changes a `lifeTime` over 9999 to 9999. A value of 0 or less clears the number. With  `enabled` true, sessions then never expire on their own. Any positive `lifeTime` ends every session issued  before the call. If `enabled` is also true, the portal closes their connections. The call signs the caller in  again and returns a new session cookie. Use that cookie for later calls. The call changes data. Each repeat  with a positive `lifeTime` ends all sessions again, and a repeat with 0 or less ends no session. It returns a  localized confirmation message. To read the stored pair, use `GET api/2.0/settings/cookiesettings`.
     * Responses:
     *  - 200: A localized message confirming that the session lifetime has been saved
     *  - 402: The installation hides the cookie lifetime section, or the portal's payment has lapsed
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateCookieSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-cookie-settings/
     *
     *
     * @param cookieSettingsRequestDto  (optional)
     * @return [StringWrapper]
     */
    @PUT("api/2.0/settings/cookiesettings")
    suspend fun updateCookieSettings(@Body cookieSettingsRequestDto: CookieSettingsRequestDto? = null): Response<StringWrapper>

}
