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

import onlyoffice.docspace.api.sdk.models.AuthServiceArrayWrapper
import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.ConnectionTestResultWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.ExternalDatabaseConnectionRequestDto
import onlyoffice.docspace.api.sdk.models.SaveAuthKeysRequestDto

interface AuthorizationApi {
    /**
     * GET api/2.0/settings/authservice
     * Get the authorization services
     * Returns the third-party providers that the portal can connect, such as Amazon S3, Dropbox, Google, or  Telegram. Each entry includes its keys with their saved values. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. It returns the  whole list without paging, in the display order of the providers. The list skips providers that have no keys  to set. To save keys, use `POST api/2.0/settings/authservice`.
     * Responses:
     *  - 200: Third-party providers with a manageable key, and their last-saved key values
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAuthServices Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-auth-services/
     *
     *
     * @return [AuthServiceArrayWrapper]
     */
    @GET("api/2.0/settings/authservice")
    suspend fun getAuthServices(): Response<AuthServiceArrayWrapper>

    /**
     * POST api/2.0/settings/authservice
     * Save the authorization keys
     * Saves the keys of one third-party provider, or clears them if every value is empty. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. It also  returns 403 for an unknown provider, or one whose keys you cannot set. The call returns 402 if the  installation hides third-party authorization. It also returns 402 for a paid provider that the plan lacks,  except on a Standalone installation. The call changes data. You can repeat it with the same body. It returns  true if any key changed, and false if all keys were the same. Clearing the keys always returns true. If the  provider rejects the keys, the call clears all its keys and returns 400. It also returns 400 if `name` or  `props` is missing. A key with no name, no value, or a too long value also returns 400.
     * Responses:
     *  - 200: Whether the provider's keys actually changed
     *  - 400: The request body cannot be read or has no `name` or `props`, a key has no `name` or `value` or a `value` longer than 4000 characters, or the submitted keys failed the provider's own validation
     *  - 402: The provider is a paid option not covered by the portal's current pricing plan
     *  - 403: The caller has no portal-settings right, or the provider is unknown or its keys cannot be set
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveAuthKeys Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-auth-keys/
     *
     *
     * @param saveAuthKeysRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/settings/authservice")
    suspend fun saveAuthKeys(@Body saveAuthKeysRequestDto: SaveAuthKeysRequestDto? = null): Response<BooleanWrapper>

    /**
     * POST api/2.0/settings/authservice/externaldb/test
     * Test external database connection
     * Tests a connection to an external database with the settings of the body. The call saves nothing. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call is read-only. A failed connection is not an HTTP error. The call returns 200 with `success` false and the  reason in `error`. On SaaS, an SQLite database always fails this way.
     * Responses:
     *  - 200: Connection test result: a success flag and, on failure, an error message
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for testExternalDatabaseConnection Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/test-external-database-connection/
     *
     *
     * @param externalDatabaseConnectionRequestDto  (optional)
     * @return [ConnectionTestResultWrapper]
     */
    @POST("api/2.0/settings/authservice/externaldb/test")
    suspend fun testExternalDatabaseConnection(@Body externalDatabaseConnectionRequestDto: ExternalDatabaseConnectionRequestDto? = null): Response<ConnectionTestResultWrapper>

}
