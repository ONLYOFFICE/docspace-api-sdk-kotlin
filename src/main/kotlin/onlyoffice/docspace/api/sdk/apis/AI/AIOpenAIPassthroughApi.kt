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
import onlyoffice.docspace.api.sdk.models.AiOpenaiChatCompletions400Response
import onlyoffice.docspace.api.sdk.models.AiOpenaiImagesGenerations403Response

interface AIOpenAIPassthroughApi {
    /**
     * POST api/2.0/ai/openai/{profileId}/v1/chat/completions
     * OpenAI chat completions passthrough
     * OpenAI-compatible chat completions for the document editor's AI plugin. The profile is resolved server-side, its credentials are attached, and the body is forwarded to the provider as sent - the payload is owned by the plugin's SDK on one end and the provider on the other - with two exceptions: a JSON body which names no `model` gets the profile's model filled in (a `model` the body carries wins), and for a profile of the ONLYOFFICE provider a `metadata` object naming the entry the round is billed to is added, and a streaming body of up to 2 MB that carries no prompt-cache breakpoints gets them placed in its `messages`. The provider's 4xx answers are relayed with their status and body, so a 429 and the provider's own error envelope surface as they stand; a 5xx from the provider or from the hop in front of it is not relayed - the server log names its status, not its body, and the call answers a fixed 502 envelope. That holds while the status line is still to be sent. A request with `stream: true` whose provider has sent no headers 10 seconds after the request arrived is answered 200 as an event stream kept alive with comment lines; whatever the provider answers after that other than a stream - a 4xx, a 5xx, no answer at all - arrives as one error event of that stream, a 4xx with the provider's own envelope and anything else with a generic one. A client disconnect cancels the provider call.
     * Responses:
     *  - 200: The provider's own response, relayed with its status and content type (a 5xx excepted).
     *  - 400: Relayed from the provider, which refused the request body, or from the AI service, which refused a `profileId` that is not a UUID.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: Relayed from the AI service, which refused to read the profile: AI is disabled for this portal or the caller is a guest.
     *  - 404: No profile with this identifier exists for the caller.
     *  - 413: The request body is larger than this route accepts.
     *  - 429: Relayed verbatim from the AI provider, which is rate-limiting this portal's key.
     *  - 500: The profile could not be read (a timeout, a dropped connection) or another failure occurred; the detail is in the server log.
     *  - 502: The provider, or the hop in front of it, failed or answered a 5xx; the failure, or the status of that answer without its body, is in the server log.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiOpenaiChatCompletions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-openai-chat-completions/
     *
     *
     * @param profileId The AI provider profile identifier.
     * @param aiOpenaiChatCompletionsRequest An OpenAI Chat Completions request, forwarded to the provider as sent. The shape is the provider's, not this API's, so consult the provider's own reference. The credentials come from the profile in the path and must not be sent here; the profile's model is used when the body names none, and a `model` in the body takes precedence. For a profile of the ONLYOFFICE provider the service adds `metadata` and, to a streaming body, prompt-cache breakpoints.
     * @return [kotlin.collections.Map<kotlin.String, kotlin.Any?>]
     */
    @POST("api/2.0/ai/openai/{profileId}/v1/chat/completions")
    suspend fun aiOpenaiChatCompletions(@Path("profileId") profileId: kotlin.String, @Body aiOpenaiChatCompletionsRequest: kotlin.collections.Map<kotlin.String, kotlin.Any?>): Response<kotlin.collections.Map<kotlin.String, kotlin.Any?>>

    /**
     * POST api/2.0/ai/openai/{profileId}/v1/images/generations
     * OpenAI image generation passthrough
     * OpenAI-compatible image generation for the document editor's AI plugin, working as the chat-completions passthrough does: the profile named by `profileId` is resolved server-side, its credentials are attached, and the body reaches the provider as sent, except that a profile of the ONLYOFFICE provider gets a `metadata` object naming the entry the request is billed to added to a JSON body. The documented OpenAI fields are checked first - a body sent as JSON has to be a JSON object, `prompt` a non-empty string, `n` a positive integer, `model`, `size`, `quality`, `style` and `response_format` strings when present - and a body failing that answers 400 instead of whatever the provider would have made of it; fields outside that set are passed on untouched. The provider's 4xx status and body are relayed, so its 429 and its own error envelope surface as they stand; a 5xx is replaced by a fixed 502 envelope with only its status named in the server log. That holds while the status line is still to be sent: when the provider has sent no headers 20 seconds after the request arrived, the call answers 200 with a JSON content type and whitespace that keeps the connection alive, and the outcome follows in the body - the provider's own body for a 2xx or a 4xx, the fixed error envelope for a 5xx or a provider that could not be reached - so a client has to read `error` from a 200 as well. A body larger than this route accepts is refused before it is forwarded, and so is a body sent as JSON that is larger than 2 MB: the documented fields of such a body are not checked, so it is not relayed either. A client disconnect aborts the provider call.
     * Responses:
     *  - 200: The provider's own response, relayed with its status and content type (a 5xx excepted).
     *  - 400: A body sent as JSON is not a JSON object (it does not parse, or is an array or a scalar), `prompt` is missing or empty, `n` is not a positive integer, or a documented string field has another type. Relayed from the AI service as well, when `profileId` is not a UUID.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: Relayed from the AI service, which refused to read the profile: AI is disabled for this portal or the caller is a guest.
     *  - 404: No profile with this identifier exists for the caller.
     *  - 413: The request body is larger than this route accepts: 100 MB, 28 MB for the ONLYOFFICE provider, and 2 MB for a body sent as JSON, which carries a prompt and its options only.
     *  - 429: Relayed verbatim from the AI provider, which is rate-limiting this portal's key.
     *  - 500: The profile could not be read (a timeout, a dropped connection) or another failure occurred; the detail is in the server log.
     *  - 502: The provider, or the hop in front of it, failed or answered a 5xx; the failure, or the status of that answer without its body, is in the server log.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiOpenaiImagesGenerations Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-openai-images-generations/
     *
     *
     * @param profileId The AI provider profile identifier.
     * @param aiOpenaiImagesGenerationsRequest An OpenAI image-generation request, forwarded to the provider as sent once its documented fields pass a type check. The shape is the provider's, not this API's, and the credentials come from the profile in the path. For a profile of the ONLYOFFICE provider the service adds `metadata` to a JSON body.
     * @return [kotlin.collections.Map<kotlin.String, kotlin.Any>]
     */
    @POST("api/2.0/ai/openai/{profileId}/v1/images/generations")
    suspend fun aiOpenaiImagesGenerations(@Path("profileId") profileId: kotlin.String, @Body aiOpenaiImagesGenerationsRequest: kotlin.collections.Map<kotlin.String, kotlin.Any?>): Response<kotlin.collections.Map<kotlin.String, kotlin.Any>>

}
