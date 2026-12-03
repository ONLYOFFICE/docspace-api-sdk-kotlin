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

import onlyoffice.docspace.api.sdk.models.AiEditorToolsCall200Response
import onlyoffice.docspace.api.sdk.models.AiEditorToolsCallRequest
import onlyoffice.docspace.api.sdk.models.AiEditorToolsList200Response
import onlyoffice.docspace.api.sdk.models.AiErrorResponse

interface AIEditorToolsApi {
    /**
     * POST api/2.0/ai/editor-tools/call
     * Call an editor tool
     * Executes one DocSpace tool on behalf of the document editor's AI plugin, server-side and under the caller's own credentials, so the browser never holds the transport. `name` has to be exactly one of the tools `GET api/2.0/ai/editor-tools/list` reports (surrounding whitespace is ignored, letter case is not); anything else, including a tool the editor is not allowed to reach, is refused with 400 before anything runs. The result is always returned as a string - a structured result is serialised - because the plugin relays it to the model verbatim. A tool that fails does so inside that string as an error payload rather than as an HTTP status, so check the content before trusting it. The knowledge search runs only over the rooms in `knowledgeRoomIds` - pass the same ones the catalogue was listed with; without them the tool is unknown here.
     * Responses:
     *  - 200: The tool's output as a string. A tool that failed reports it inside that string.
     *  - 400: The tool name is missing or not one `GET api/2.0/ai/editor-tools/list` reports. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiEditorToolsCall Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-editor-tools-call/
     *
     *
     * @param aiEditorToolsCallRequest The tool to run: `name` from `GET api/2.0/ai/editor-tools/list`, `arguments` matching that tool's input schema, and an optional `entityId` for the room to run it in.
     * @return [AiEditorToolsCall200Response]
     */
    @POST("api/2.0/ai/editor-tools/call")
    suspend fun aiEditorToolsCall(@Body aiEditorToolsCallRequest: AiEditorToolsCallRequest): Response<AiEditorToolsCall200Response>

    /**
     * GET api/2.0/ai/editor-tools/list
     * List editor tools
     * Returns the catalogue of DocSpace tools the document editor's AI plugin may offer the model - the same composed set the DocSpace chat sees, minus the two web-search tools the editor already reaches through its own passthrough. `entityId` scopes the catalogue to a room, which decides the room-specific tools it contains. Each entry carries exactly four fields: the tool name, its description, its input schema, and whether calling it requires an approval dialog; nothing else is exposed, because the raw listings of system servers carry transport details that must not reach a browser. The approval flag follows the same policy the chat engine applies, and a read-only tool comes back needing none - execute a tool with `POST api/2.0/ai/editor-tools/call`, which accepts only the names this catalogue reports. `knowledgeRoomIds` names the Knowledge rooms the editor's chat has connected: with at least one of them readable by the caller, and vectorization set up on the portal, the catalogue carries the knowledge search scoped to those rooms, as the DocSpace chat's does for the knowledge bases of its round. `prompt` is the system-prompt fragment the tools ship for this catalogue, the one the DocSpace chat appends to its own system prompt - the knowledge search's instructions among them.
     * Responses:
     *  - 200: The tools the editor plugin may offer the model, four fields each.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiEditorToolsList Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-editor-tools-list/
     *
     *
     * @param entityId Room the catalogue is scoped to. Left out for a portal-wide catalogue. (optional)
     * @param knowledgeRoomIds Knowledge rooms the editor's chat has connected, one parameter per room. With at least one Knowledge room the caller can read, and vectorization set up on the portal, the catalogue carries the knowledge search, scoped to those rooms. Values that are not positive integer ids are skipped, duplicates count once, and only the first 20 are read. (optional)
     * @return [AiEditorToolsList200Response]
     */
    @GET("api/2.0/ai/editor-tools/list")
    suspend fun aiEditorToolsList(@Query("entityId") entityId: kotlin.String? = null, @Query("knowledgeRoomIds") knowledgeRoomIds: @JvmSuppressWildcards kotlin.collections.List<kotlin.Int>? = null): Response<AiEditorToolsList200Response>

}
