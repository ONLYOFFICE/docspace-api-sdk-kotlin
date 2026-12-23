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
import onlyoffice.docspace.api.sdk.models.TenantBannerSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.TenantBannerSettingsWrapper

interface BannersVisibilityApi {
    /**
     * POST api/2.0/settings/banner
     * Set the banners visibility
     * Sets whether the portal hides its promotional banners from all users. The flag works only on a Standalone  installation, and SaaS portals always show the banners. If the installation has no Enterprise license, the  call returns 402. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call changes data. You can repeat it with the same body. It returns the saved  setting.
     * Responses:
     *  - 200: Saved promotional banners visibility setting
     *  - 402: The portal is not an Enterprise installation
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setTenantBannerSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-banner-settings/
     *
     *
     * @param tenantBannerSettingsRequestDto  (optional)
     * @return [TenantBannerSettingsWrapper]
     */
    @POST("api/2.0/settings/banner")
    suspend fun setTenantBannerSettings(@Body tenantBannerSettingsRequestDto: TenantBannerSettingsRequestDto? = null): Response<TenantBannerSettingsWrapper>

}
