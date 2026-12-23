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

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.TenantDevToolsAccessSettingsWrapper

interface AccessToDevToolsApi {
    /**
     * GET api/2.0/settings/devtoolsaccess
     * Get the Developer Tools access settings
     * Returns whether the portal blocks the developer tools for the user type `user`. The tools are API keys, OAuth  apps, and webhooks. Any signed-in user can call it, including a guest. The call is read-only. To change the  setting, use `POST api/2.0/settings/devtoolsaccess`.
     * Responses:
     *  - 200: Whether the `User` role is currently restricted from using the developer tools
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantAccessDevToolsSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-access-dev-tools-settings/
     *
     *
     * @return [TenantDevToolsAccessSettingsWrapper]
     */
    @GET("api/2.0/settings/devtoolsaccess")
    suspend fun getTenantAccessDevToolsSettings(): Response<TenantDevToolsAccessSettingsWrapper>

}
