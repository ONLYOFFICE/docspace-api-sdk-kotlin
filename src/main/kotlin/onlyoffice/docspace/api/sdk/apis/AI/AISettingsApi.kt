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

import onlyoffice.docspace.api.sdk.models.AiErrorResponse
import onlyoffice.docspace.api.sdk.models.AiSettingsGetDocumentAgent200Response
import onlyoffice.docspace.api.sdk.models.AiSettingsGetPluginAgent200Response
import onlyoffice.docspace.api.sdk.models.AiSettingsSetDocumentAgent200Response
import onlyoffice.docspace.api.sdk.models.AiSettingsWrapper
import onlyoffice.docspace.api.sdk.models.AiToolPermissionModeWrapper
import onlyoffice.docspace.api.sdk.models.AiUserSettingsWrapper
import onlyoffice.docspace.api.sdk.models.AiVectorizationSettingsWrapper

interface AISettingsApi {
    /**
     * GET api/2.0/ai/config
     * Get AI settings
     * Reports the portal's AI configuration and whether AI is usable at all, which is the first call a client makes before offering any AI feature. It takes no parameters and is proxied unchanged to the DocSpace AI service, so the answer is that service's settings payload. Among other things it says whether the portal runs on the central AI gateway, which decides whether provider profiles can be edited here at all. This is a read-only operation.
     * Responses:
     *  - 200: The portal's AI configuration and whether AI is usable at all.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsGet Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get/
     *
     *
     * @return [AiSettingsWrapper]
     */
    @GET("api/2.0/ai/config")
    suspend fun aiSettingsGet(): Response<AiSettingsWrapper>

    /**
     * GET api/2.0/ai/document-agent/settings
     * Get the document agent settings
     * Returns the portal's document agent settings, as the Document Agent tab of the portal settings shows them: `enabled` (whether the `document_agent` tool is offered to the chat), `profileId` (the model profile its tasks run on, null for the chat's own model), `reasoning` (`default` for the model's own default, else `off`, `low`, `medium`, `high`, `max`), `maxToolCalls` and `maxFileBytes` (the limits of one task, at most the agent's own ceilings of 150 and 32 MiB), `taskLog` (whether every task leaves its full log as a file) and `taskLogFolderId` (where the logs go, null for next to the task's results). The settings are kept by the DocSpace AI service and proxied from it; a portal that never saved any gets the defaults, and a profile or a log folder that no longer exists comes back as null. Any member of the portal may read them, a guest may not.
     * Responses:
     *  - 200: Success.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsGetDocumentAgent Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-document-agent/
     *
     *
     * @return [AiSettingsGetDocumentAgent200Response]
     */
    @GET("api/2.0/ai/document-agent/settings")
    suspend fun aiSettingsGetDocumentAgent(): Response<AiSettingsGetDocumentAgent200Response>

    /**
     * GET api/2.0/ai/plugin-agent
     * Get the availability of the plugin agent
     * Reports whether the calling user can have a plugin built in the chat: `available` is true when the installation configures a plugin agent with its plugin skill and switches plugins and their upload on, and the caller is the portal owner or a DocSpace admin, who installs for the portal, or any other member but a Guest when the installation switches personal plugins on too and the portal does not limit the developer tools to admins, who installs for themselves alone. It is the same condition under which the chat offers the model its `plugin_agent` and `install_plugin` tools. No reason is given for a false: an installation without a plugin agent and a caller who may not use one answer alike. A client reads it before it offers to build a plugin.
     * Responses:
     *  - 200: Whether the caller is offered the plugin agent, as `{ available }`.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsGetPluginAgent Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-plugin-agent/
     *
     *
     * @return [AiSettingsGetPluginAgent200Response]
     */
    @GET("api/2.0/ai/plugin-agent")
    suspend fun aiSettingsGetPluginAgent(): Response<AiSettingsGetPluginAgent200Response>

    /**
     * GET api/2.0/ai/config/tool-mode
     * Get the tool permission mode
     * Returns the calling user's tool permission mode as the DocSpace AI service spells it - `{ mode }` with the service's `ToolPermissionMode` enum (`Ask`, `Auto`, `Allow`), inside the service's `response` envelope, proxied unchanged. The chat reads the same value in its own spelling through `GET api/2.0/ai/preferences/get-tool-permission-mode`. This is a read-only operation.
     * Responses:
     *  - 200: The calling user's tool permission mode, `{ mode }` under `response`.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsGetToolMode Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-tool-mode/
     *
     *
     * @return [AiToolPermissionModeWrapper]
     */
    @GET("api/2.0/ai/config/tool-mode")
    suspend fun aiSettingsGetToolMode(): Response<AiToolPermissionModeWrapper>

    /**
     * GET api/2.0/ai/config/user
     * Get user AI settings
     * Returns the AI settings of the calling user, as opposed to the portal-wide ones. It takes no parameters - the user is the authenticated caller, and there is no way to read somebody else's settings - and is proxied unchanged to the DocSpace AI service. Use `GET api/2.0/ai/config` for the portal-wide configuration. This is a read-only operation.
     * Responses:
     *  - 200: The calling user's AI settings.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsGetUser Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-user/
     *
     *
     * @return [AiUserSettingsWrapper]
     */
    @GET("api/2.0/ai/config/user")
    suspend fun aiSettingsGetUser(): Response<AiUserSettingsWrapper>

    /**
     * GET api/2.0/ai/config/vectorization
     * Get vectorization settings
     * Returns the portal's vectorization settings - the embedding provider and the options used when portal content is indexed for retrieval. It takes no parameters and is proxied unchanged to the DocSpace AI service. Vectorization is a portal-wide setting, so there is no room-scoped form of it. Change it with `PUT api/2.0/ai/config/vectorization`.
     * Responses:
     *  - 200: The portal's vectorization settings.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsGetVectorization Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-vectorization/
     *
     *
     * @return [AiVectorizationSettingsWrapper]
     */
    @GET("api/2.0/ai/config/vectorization")
    suspend fun aiSettingsGetVectorization(): Response<AiVectorizationSettingsWrapper>

    /**
     * PUT api/2.0/ai/document-agent/settings
     * Set the document agent settings
     * Replaces the portal's document agent settings and returns the stored result. The whole object is required, every field as `GET api/2.0/ai/document-agent/settings` returns it; a limit above the agent's ceiling, an unknown reasoning level or a missing field is rejected rather than coerced. The DocSpace AI service stores them and checks the rest: the profile has to exist, and the log folder has to be a portal folder (not a third-party one, not in the trash) the caller may create files in. Only a portal administrator may write.
     * Responses:
     *  - 200: Success.
     *  - 400: A field is missing, has the wrong type, or a limit is above the agent's ceiling. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: The caller is not a portal administrator, or may not create files in the log folder.
     *  - 404: The log folder does not exist or is in the trash.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsSetDocumentAgent Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-document-agent/
     *
     *
     * @param aiSettingsSetDocumentAgentRequest The portal's document agent settings, every field required. Read the current one with `GET api/2.0/ai/document-agent/settings` and send it back changed.
     * @return [AiSettingsSetDocumentAgent200Response]
     */
    @PUT("api/2.0/ai/document-agent/settings")
    suspend fun aiSettingsSetDocumentAgent(@Body aiSettingsSetDocumentAgentRequest: kotlin.collections.Map<kotlin.String, kotlin.Any?>): Response<AiSettingsSetDocumentAgent200Response>

    /**
     * PUT api/2.0/ai/config/tool-mode
     * Set the tool permission mode
     * Stores the calling user's tool permission mode and returns the stored result. The body (`{ mode }`) is proxied unchanged to the DocSpace AI service, which rejects a value outside its `ToolPermissionMode` enum with 400; the answer is the stored mode inside the service's `response` envelope. The mode applies to every chat of the user in the portal.
     * Responses:
     *  - 200: The calling user's stored tool permission mode, `{ mode }` under `response`.
     *  - 400: `mode` is not one of the `ToolPermissionMode` members. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsSetToolMode Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-tool-mode/
     *
     *
     * @param aiSettingsSetToolModeRequest `{ mode }` with the AI service's `ToolPermissionMode` enum, proxied unchanged; the service rejects anything outside the enum.
     * @return [AiToolPermissionModeWrapper]
     */
    @PUT("api/2.0/ai/config/tool-mode")
    suspend fun aiSettingsSetToolMode(@Body aiSettingsSetToolModeRequest: kotlin.collections.Map<kotlin.String, kotlin.Any?>): Response<AiToolPermissionModeWrapper>

    /**
     * PUT api/2.0/ai/config/user
     * Update user AI settings
     * Replaces the AI settings of the calling user and returns the stored result. `chatRecommendedModelVisible` is required and has to be a real boolean - a body the JSON parser cannot read, such as one sent as text/plain, used to arrive empty and answer 200 having stored nothing. The body is then proxied to the DocSpace AI service, which validates the rest, so a rejected value comes back with that service's verdict. Only the caller's own settings can be written. Portal-wide configuration is not touched by this operation.
     * Responses:
     *  - 200: The calling user's stored AI settings.
     *  - 400: `chatRecommendedModelVisible` is missing or not a boolean. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsSetUser Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-user/
     *
     *
     * @param aiSettingsSetUserRequest The user's AI settings: `chatRecommendedModelVisible` as a boolean, required. Read the current one with `GET api/2.0/ai/config/user` and send it back changed.
     * @return [AiUserSettingsWrapper]
     */
    @PUT("api/2.0/ai/config/user")
    suspend fun aiSettingsSetUser(@Body aiSettingsSetUserRequest: kotlin.collections.Map<kotlin.String, kotlin.Any?>): Response<AiUserSettingsWrapper>

    /**
     * PUT api/2.0/ai/config/vectorization
     * Update vectorization settings
     * Replaces the portal's vectorization settings and returns the stored result. The body is proxied unchanged to the DocSpace AI service, which validates it, so a rejected value is reported with that service's own verdict rather than being checked here. Changing the embedding provider does not re-index anything already indexed - start that separately with `POST api/2.0/ai/vectorization/tasks`. This is a portal-wide setting and requires the permissions the AI service demands for it.
     * Responses:
     *  - 200: The stored vectorization settings.
     *  - 400: The AI service refused the settings. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSettingsSetVectorization Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-vectorization/
     *
     *
     * @param aiSettingsSetVectorizationRequest The portal's vectorization settings, proxied unchanged to the DocSpace AI service, which owns and validates the shape. Read the current one with `GET api/2.0/ai/config/vectorization` and send it back changed.
     * @return [AiVectorizationSettingsWrapper]
     */
    @PUT("api/2.0/ai/config/vectorization")
    suspend fun aiSettingsSetVectorization(@Body aiSettingsSetVectorizationRequest: kotlin.collections.Map<kotlin.String, kotlin.Any?>): Response<AiVectorizationSettingsWrapper>

}
