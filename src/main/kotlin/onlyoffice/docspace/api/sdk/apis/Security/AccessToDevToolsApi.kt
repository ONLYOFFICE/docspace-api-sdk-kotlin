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
import onlyoffice.docspace.api.sdk.models.TenantDevToolsAccessSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.TenantDevToolsAccessSettingsWrapper

interface AccessToDevToolsApi {
    /**
     * POST api/2.0/settings/devtoolsaccess
     * Set the Developer Tools access settings
     * Sets whether the portal blocks the developer tools for the user type `user`. The tools are API keys, OAuth  apps, and webhooks. Room admins and DocSpace admins keep access. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data. You can repeat  it with the same body. The change applies to all users immediately. It returns the saved setting.
     * Responses:
     *  - 200: Saved developer tools access restriction for the `User` role
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setTenantDevToolsAccessSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-dev-tools-access-settings/
     *
     *
     * @param tenantDevToolsAccessSettingsRequestDto  (optional)
     * @return [TenantDevToolsAccessSettingsWrapper]
     */
    @POST("api/2.0/settings/devtoolsaccess")
    suspend fun setTenantDevToolsAccessSettings(@Body tenantDevToolsAccessSettingsRequestDto: TenantDevToolsAccessSettingsRequestDto? = null): Response<TenantDevToolsAccessSettingsWrapper>

}
