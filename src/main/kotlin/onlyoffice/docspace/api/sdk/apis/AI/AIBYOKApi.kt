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


package onlyoffice.docspace.api.sdk.apis.AI

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.AiByokKey
import onlyoffice.docspace.api.sdk.models.AiByokKeyInput
import onlyoffice.docspace.api.sdk.models.AiByokProvider
import onlyoffice.docspace.api.sdk.models.AiErrorResponse
import onlyoffice.docspace.api.sdk.models.AiSuccessResponse

interface AIBYOKApi {
    /**
     * DELETE api/2.0/ai/byok/{id}
     * Delete a BYOK key
     * 
     * Responses:
     *  - 200: Success.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 404: Relayed from the AI service, which answered 404 for this id.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiByokKeysDelete Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-delete/
     *
     *
     * @param id 
     * @return [AiSuccessResponse]
     */
    @DELETE("api/2.0/ai/byok/{id}")
    suspend fun aiByokKeysDelete(@Path("id") id: kotlin.String): Response<AiSuccessResponse>

    /**
     * GET api/2.0/ai/byok
     * List BYOK keys
     * 
     * Responses:
     *  - 200: Success.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiByokKeysList Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-list/
     *
     *
     * @return [kotlin.collections.List<AiByokKey>]
     */
    @GET("api/2.0/ai/byok")
    suspend fun aiByokKeysList(): Response<kotlin.collections.List<AiByokKey>>

    /**
     * PUT api/2.0/ai/byok/{id}
     * Set a BYOK key
     * 
     * Responses:
     *  - 200: Success.
     *  - 400: The AI service refused the key; `error` carries its message. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 404: Relayed from the AI service, which answered 404 for this model id.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiByokKeysSet Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-set/
     *
     *
     * @param id 
     * @param aiByokKeyInput 
     * @return [AiByokKey]
     */
    @PUT("api/2.0/ai/byok/{id}")
    suspend fun aiByokKeysSet(@Path("id") id: kotlin.String, @Body aiByokKeyInput: AiByokKeyInput): Response<AiByokKey>

    /**
     * GET api/2.0/ai/byok/providers
     * List BYOK providers
     * 
     * Responses:
     *  - 200: Success.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiByokProviders Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-providers/
     *
     *
     * @return [kotlin.collections.List<AiByokProvider>]
     */
    @GET("api/2.0/ai/byok/providers")
    suspend fun aiByokProviders(): Response<kotlin.collections.List<AiByokProvider>>

}
