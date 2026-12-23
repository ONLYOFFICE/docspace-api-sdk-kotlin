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

import onlyoffice.docspace.api.sdk.models.EntityQuotaSettingsWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.QuotaSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.TenantQuotaSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.TenantQuotaSettingsWrapper

interface QuotaApi {
    /**
     * GET api/2.0/settings/userquotasettings
     * Get the user quota settings
     * Returns the default storage quota for each user of the portal: whether it is on, and its size in bytes.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. If `enableQuota` is false, the portal does not apply the default size. It supports  `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns 304 with  an empty body.
     * Responses:
     *  - 200: Current per-user default storage quota settings
     *  - 304: The per-user quota settings have not changed since the `Last-Modified` value sent back in `If-Modified-Since`; the body is empty
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getUserQuotaSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-quota-settings/
     *
     *
     * @return [EntityQuotaSettingsWrapper]
     */
    @GET("api/2.0/settings/userquotasettings")
    suspend fun getUserQuotaSettings(): Response<EntityQuotaSettingsWrapper>

    /**
     * POST api/2.0/settings/aiagentquotasettings
     * Save the AI Agent quota settings
     * Sets the default storage quota of the AI rooms section. It limits each AI agent, knowledge base and skill set  without a limit of its own. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. If the plan of a SaaS portal lacks the statistics feature, the call  returns 402. The call changes data. You can repeat it with the same body. If `enableQuota` is false, the  portal does not limit these rooms. A zero or negative size saves 0. It returns the saved settings, not the  usage of the rooms. The call returns 400 if `defaultQuota` is not a JSON number. A number that is not a  whole 64-bit number also returns 400. A size over the storage quota of the portal also returns 400.
     * Responses:
     *  - 200: Saved default AI agent storage quota settings
     *  - 400: The request body cannot be read or has no `defaultQuota`, or `defaultQuota` is not a JSON number, not a whole number of the 64-bit range, or greater than the storage quota of the portal
     *  - 402: The portal's pricing plan does not include the statistics feature required for AI agent quotas
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveAiAgentQuotaSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-ai-agent-quota-settings/
     *
     *
     * @param quotaSettingsRequestDto  (optional)
     * @return [EntityQuotaSettingsWrapper]
     */
    @POST("api/2.0/settings/aiagentquotasettings")
    suspend fun saveAiAgentQuotaSettings(@Body quotaSettingsRequestDto: QuotaSettingsRequestDto? = null): Response<EntityQuotaSettingsWrapper>

    /**
     * POST api/2.0/settings/roomquotasettings
     * Save the room quota settings
     * Sets the default storage quota for rooms of the portal, the starting limit of each new room. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. If the  plan of a SaaS portal lacks the statistics feature, the call returns 402. The call changes data. You can  repeat it with the same body. If `enableQuota` is false, the portal does not apply the size to new rooms. A  zero or negative size saves 0. It returns the saved settings, not the usage of rooms. The call returns 400 if  `defaultQuota` is not a JSON number. A number that is not a whole 64-bit number also returns 400. A size over  the storage quota of the portal also returns 400.
     * Responses:
     *  - 200: Saved default per-room storage quota settings
     *  - 400: The request body cannot be read or has no `defaultQuota`, or `defaultQuota` is not a JSON number, not a whole number of the 64-bit range, or greater than the storage quota of the portal
     *  - 402: The portal's pricing plan does not include the statistics feature required for room quotas
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveRoomQuotaSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-room-quota-settings/
     *
     *
     * @param quotaSettingsRequestDto  (optional)
     * @return [EntityQuotaSettingsWrapper]
     */
    @POST("api/2.0/settings/roomquotasettings")
    suspend fun saveRoomQuotaSettings(@Body quotaSettingsRequestDto: QuotaSettingsRequestDto? = null): Response<EntityQuotaSettingsWrapper>

    /**
     * PUT api/2.0/settings/tenantquotasettings
     * Save the tenant quota settings
     * Sets or removes the storage quota of a portal on a Standalone installation. A `quota` of 0 or more turns the  limit on with that size in bytes. A negative `quota` removes the limit. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. On SaaS, the call returns  402 if the plan lacks the statistics feature, and 415 otherwise. The call changes data. You can repeat it with  the same body. It returns the saved quota settings of that portal, not its usage. If the body has no  `tenantId`, the call returns 400.
     * Responses:
     *  - 200: Saved tenant storage quota settings
     *  - 400: The request body cannot be read or has no `tenantId`
     *  - 402: The portal's pricing plan does not include the statistics feature required for tenant quotas
     *  - 403: The caller has no portal-settings right
     *  - 415: The caller is not a DocSpace administrator, or the portal is not a Standalone installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setTenantQuotaSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-quota-settings/
     *
     *
     * @param tenantQuotaSettingsRequestDto  (optional)
     * @return [TenantQuotaSettingsWrapper]
     */
    @PUT("api/2.0/settings/tenantquotasettings")
    suspend fun setTenantQuotaSettings(@Body tenantQuotaSettingsRequestDto: TenantQuotaSettingsRequestDto? = null): Response<TenantQuotaSettingsWrapper>

}
