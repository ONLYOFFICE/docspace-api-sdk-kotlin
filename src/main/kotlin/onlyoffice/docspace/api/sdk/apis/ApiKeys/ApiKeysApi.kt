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


package onlyoffice.docspace.api.sdk.apis.ApiKeys

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ApiKeyResponseArrayWrapper
import onlyoffice.docspace.api.sdk.models.ApiKeyResponseWrapper
import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.CreateApiKeyRequestDto
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringArrayWrapper
import onlyoffice.docspace.api.sdk.models.UpdateApiKeyRequest

interface ApiKeysApi {
    /**
     * POST api/2.0/keys
     * Create a user API key
     * Creates an API key that authenticates requests as the caller.  Any signed-in user can call it, except a guest. A guest gets 403.  If the portal limits developer tools to DocSpace admins, other callers also get 403.  The call changes data. Do not repeat it. Each call creates a new key.  The response has the full secret in `key`. No other call returns it, so store it now.  Send it in the `Authorization` header as `Bearer sk-...`.  Pass `*` or leave out `permissions` to create a key without scope restrictions.  By default, the limit is 5 calls in 15 minutes per user. More calls return 429.  The call returns 400 if `name` is missing, empty, or too long, or if `expiresInDays` is out of range.  It also returns 400 if `permissions` is empty or has an unknown scope.
     * Responses:
     *  - 200: The new API key, with the full secret in the key field
     *  - 400: The request body cannot be read or has no `name`, the name is empty or longer than 30 characters, `expiresInDays` is outside 1-365, or the permissions array is empty or contains a scope the portal does not know
     *  - 403: The caller is a guest, or the portal limits developer tools to administrators
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createApiKey Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-api-key/
     *
     *
     * @param createApiKeyRequestDto  (optional)
     * @return [ApiKeyResponseWrapper]
     */
    @POST("api/2.0/keys")
    suspend fun createApiKey(@Body createApiKeyRequestDto: CreateApiKeyRequestDto? = null): Response<ApiKeyResponseWrapper>

    /**
     * DELETE api/2.0/keys/{keyId}
     * Delete an API key
     * Deletes an API key. The key stops authenticating requests immediately.  Requires the creator of the key or a DocSpace admin. Other callers get 403.  The call cannot be undone, and a repeated call returns 404.  It always returns `true`.  To stop a key for a time, set `isActive` to false with `PUT api/2.0/keys/{keyId}`.  To get a new key, use `POST api/2.0/keys`.  If no key has this ID, the call returns 404.
     * Responses:
     *  - 200: True if the key was removed
     *  - 403: The key belongs to another member and the caller is not a DocSpace admin
     *  - 404: The portal has no key with this ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteApiKey Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-api-key/
     *
     *
     * @param keyId The ID of the key to delete, taken from the route. Read it from the `id` of an entry of  `GET api/2.0/keys` - it is not the secret and not the `keyPostfix`.
     * @return [BooleanWrapper]
     */
    @DELETE("api/2.0/keys/{keyId}")
    suspend fun deleteApiKey(@Path("keyId") keyId: java.util.UUID): Response<BooleanWrapper>

    /**
     * GET api/2.0/keys/permissions
     * Get API key permissions
     * Returns every scope that the `permissions` array of an API key accepts.  Use these values in `POST api/2.0/keys` and `PUT api/2.0/keys/{keyId}`.  Those calls accept no other value.  Any signed-in user can call it, except a guest. A guest gets 403.  The call is read-only.  The list is in alphabetical order and the same for every caller.  Besides the scopes of each area, it has `*:read`, `*:write`, and `*`.  The value `*` means a key without scope restrictions.
     * Responses:
     *  - 200: The scope values accepted in the permissions array of an API key
     *  - 403: The caller is a guest
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAllPermissions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-permissions/
     *
     *
     * @return [StringArrayWrapper]
     */
    @GET("api/2.0/keys/permissions")
    suspend fun getAllPermissions(): Response<StringArrayWrapper>

    /**
     * GET api/2.0/keys/@self
     * Get the current API key
     * Returns the API key that authenticated this request.  So a key holder can read its scopes, expiry, and state without knowing its ID.  Send the key in the `Authorization` header as `Bearer sk-...`.  Any key can call it, whatever its scopes.  If the request uses a cookie or a user token, the call returns 400.  The call is read-only.  To read other keys, use `GET api/2.0/keys`.
     * Responses:
     *  - 200: The API key that authenticated this request
     *  - 400: The request is not authenticated by an API key, as with a session authenticated by a cookie or by a user token
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getApiKey Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-api-key/
     *
     *
     * @return [ApiKeyResponseWrapper]
     */
    @GET("api/2.0/keys/@self")
    suspend fun getApiKey(): Response<ApiKeyResponseWrapper>

    /**
     * GET api/2.0/keys
     * Get the API keys
     * Returns the API keys that the caller can see.  A DocSpace admin gets every key of the portal. Other users get only the keys they created.  Any signed-in user can call it, except a guest. A guest gets 403.  The call is read-only.  The list includes expired and deactivated keys, so check `expiresAt` and `isActive`.  For a user, an empty list means they created no keys, not that the portal has none.
     * Responses:
     *  - 200: Every key of the portal for a DocSpace admin, or the keys created by the caller for anybody else
     *  - 403: The caller is a guest
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getApiKeys Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-api-keys/
     *
     *
     * @return [ApiKeyResponseArrayWrapper]
     */
    @GET("api/2.0/keys")
    suspend fun getApiKeys(): Response<ApiKeyResponseArrayWrapper>

    /**
     * PUT api/2.0/keys/{keyId}
     * Update an API key
     * Renames an API key, replaces its scopes, or turns it on or off. The secret stays the same.  Requires the creator of the key or a DocSpace admin. Other callers get 403.  While developer tools are limited to administrators, only a DocSpace admin can change a key.  The call changes data. You can repeat it with the same body.  It changes only the fields in the body.  A `permissions` list that contains `*` removes all scope restrictions.  With `isActive` set to false, the key stops authenticating requests but stays in the list.  The call returns `true` after a change.  For an expired key, it changes nothing and returns `false`.  To remove a key for good, use `DELETE api/2.0/keys/{keyId}`.  If no key has this ID, the call returns 404.  The call returns 400 if the name is empty, has only spaces, or is too long.  It also returns 400 if `permissions` is empty or has an unknown scope.
     * Responses:
     *  - 200: True if the key was changed, false if it was left untouched because it has already expired
     *  - 400: The request body cannot be read, the name is empty, made of whitespace only or longer than 30 characters, or the permissions array is empty or contains a scope the portal does not know
     *  - 403: The caller is not a DocSpace admin, and the key belongs to another member or developer tools are limited to administrators
     *  - 404: The portal has no key with this ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateApiKey Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-api-key/
     *
     *
     * @param keyId The ID of the key to update, taken from the route. Read it from the `id` of an entry of  `GET api/2.0/keys` - it is not the secret and not the `keyPostfix`.
     * @param updateApiKeyRequest The fields to change. Every field is optional and the ones that are left out keep their current values, so an  empty object changes nothing.
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/keys/{keyId}")
    suspend fun updateApiKey(@Path("keyId") keyId: java.util.UUID, @Body updateApiKeyRequest: UpdateApiKeyRequest): Response<BooleanWrapper>

}
