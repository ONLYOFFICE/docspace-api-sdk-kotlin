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

import onlyoffice.docspace.api.sdk.models.DarkThemeSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.DarkThemeSettingsWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse

interface ThemeApi {
    /**
     * PUT api/2.0/people/theme
     * Change the portal theme
     * Changes the interface theme of the caller to `Base`, `Dark`, or `System`. The optional `pluginTheme` sets the  plugin theme drawn over it. A body without `pluginTheme`, or with a blank one, clears the stored plugin theme.  The portal does not check the format of `pluginTheme` or its plugin. The theme belongs to the account, not to  the portal. Any signed-in user can call it, including a guest. The call changes data. You can repeat it with  the same body. It returns the saved theme. The call returns 400 if `theme` is missing or `pluginTheme` is too  long, even a blank one. The `theme` and `pluginTheme` fields of `GET api/2.0/people/@self` have the same values.
     * Responses:
     *  - 200: The interface theme that was stored
     *  - 400: The request body cannot be read, has no `theme`, or has a `pluginTheme` that is too long
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changePortalTheme Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-portal-theme/
     *
     *
     * @param darkThemeSettingsRequestDto  (optional)
     * @return [DarkThemeSettingsWrapper]
     */
    @PUT("api/2.0/people/theme")
    suspend fun changePortalTheme(@Body darkThemeSettingsRequestDto: DarkThemeSettingsRequestDto? = null): Response<DarkThemeSettingsWrapper>

    /**
     * GET api/2.0/people/theme
     * Get the portal theme
     * Returns the interface theme of the caller, which is `Base`, `Dark`, or `System`. The theme belongs to the  account, not to the portal. Any signed-in user can call it, including a guest. The call is read-only. If the  caller has never chosen a theme, the call returns `System` with no `pluginTheme`. The `theme` and `pluginTheme`  fields of `GET api/2.0/people/@self` have the same values.
     * Responses:
     *  - 200: The interface theme of the calling account
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortalTheme Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-theme/
     *
     *
     * @return [DarkThemeSettingsWrapper]
     */
    @GET("api/2.0/people/theme")
    suspend fun getPortalTheme(): Response<DarkThemeSettingsWrapper>

}
