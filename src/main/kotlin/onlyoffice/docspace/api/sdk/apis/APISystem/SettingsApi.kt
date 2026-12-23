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


package onlyoffice.docspace.api.sdk.apis.APISystem

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.DomainCheckResponseDto
import onlyoffice.docspace.api.sdk.models.DomainModel
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.PortalSettingResponseDto
import onlyoffice.docspace.api.sdk.models.SettingsModel

interface SettingsApi {
    /**
     * POST apisystem/settings/checkdomain
     * Check the domain name
     * Checks whether a host name points to this server.  The call resolves `hostName` through DNS and compares the addresses with the addresses of the server.  It returns `value` as true if any address matches. If a lookup fails, `value` is false.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The call is read-only. The call returns 400 if the body cannot be read.  It also returns 400 if `hostName` is empty, too long, or not a DNS host name.
     * Responses:
     *  - 200: True if success
     *  - 400: The request body cannot be read, or `hostName` is empty, longer than 255 characters or not a DNS host name
     *  - 401: The caller is not a DocSpace admin of the portal at the request address, and the request is not signed with the machine key
     *  - 403: The method is available on a server installation only
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for checkApiSystemDomain Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-api-system-domain/
     *
     *
     * @param domainModel  (optional)
     * @return [DomainCheckResponseDto]
     */
    @POST("apisystem/settings/checkdomain")
    suspend fun checkApiSystemDomain(@Body domainModel: DomainModel? = null): Response<DomainCheckResponseDto>

    /**
     * GET apisystem/settings/get
     * Get settings
     * Returns the stored value of one portal setting by its `key`. Name the portal by `portalName` or `tenantId`.  A `tenantId` of -1 means the whole installation. Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call is read-only. If the setting is not stored, the answer has no `settings` field.  The call returns 400 if `portalName` or `key` is too long, or no portal is named or found.  It also returns 400 if `key` is empty.
     * Responses:
     *  - 200: Settings
     *  - 400: A query value is longer than 255 characters, neither `portalName` nor `tenantId` is given, no portal matches them, or `key` is empty
     *  - 401: The caller is not a DocSpace admin of the portal at the request address, and the request is not signed with the machine key
     *  - 403: The method is available on a server installation only
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getApiSystemSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-api-system-settings/
     *
     *
     * @param portalName The portal name. (optional)
     * @param tenantId The tenant ID. (optional)
     * @param key The settings parameter key. (optional)
     * @param `value` The settings parameter value. (optional)
     * @return [PortalSettingResponseDto]
     */
    @GET("apisystem/settings/get")
    suspend fun getApiSystemSettings(@Query("portalName") portalName: kotlin.String? = null, @Query("tenantId") tenantId: kotlin.Int? = null, @Query("key") key: kotlin.String? = null, @Query("value") `value`: kotlin.String? = null): Response<PortalSettingResponseDto>

    /**
     * POST apisystem/settings/save
     * Save settings
     * Saves the value of one portal setting by its `key` and returns the saved value.  Name the portal by `portalName` or `tenantId`. A `tenantId` of -1 means the whole installation.  Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call replaces the stored value, and you can repeat it with the same body.  The call returns 400 if the body cannot be read, or `portalName` or `key` is too long.  It also returns 400 if no portal is named or found, or `key` or `value` is empty.  It also returns 400 if `key` is `BaseDomain` and `value` is not a DNS host name.
     * Responses:
     *  - 200: Settings
     *  - 400: The request body cannot be read or a field is longer than 255 characters, neither `portalName` nor `tenantId` is given, no portal matches them, `key` or `value` is empty, or the `value` of `BaseDomain` is not a DNS host name
     *  - 401: The caller is not a DocSpace admin of the portal at the request address, and the request is not signed with the machine key
     *  - 403: The method is available on a server installation only
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveApiSystemSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-api-system-settings/
     *
     *
     * @param settingsModel  (optional)
     * @return [PortalSettingResponseDto]
     */
    @POST("apisystem/settings/save")
    suspend fun saveApiSystemSettings(@Body settingsModel: SettingsModel? = null): Response<PortalSettingResponseDto>

}
