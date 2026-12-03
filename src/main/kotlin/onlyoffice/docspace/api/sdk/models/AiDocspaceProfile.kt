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

package onlyoffice.docspace.api.sdk.models

import onlyoffice.docspace.api.sdk.models.AiBuiltinProviderType
import onlyoffice.docspace.api.sdk.models.AiProviderType
import onlyoffice.docspace.api.sdk.models.AiReasoningSupport

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 
 *
 * @param id Unique profile identifier (UUID).
 * @param name User-defined profile display name.
 * @param providerType The provider type of the profile. `external` sends every request through a transport the embedding application supplies while parsing the answers with the provider named in `basedOn`.
 * @param baseUrl Base URL of the provider API.
 * @param modelId Selected model ID within this provider.
 * @param byokProvider BYOK provider id when the profile runs on the portal's own provider key.
 * @param basedOn Selects the response-format parser used by the `external` provider. Ignored for any other `providerType`.  Supported values are `openai`, `anthropic`, `mistral` and `openrouter`. Remaining values (`genai`, `stabilityai`, …) are accepted by the type but not yet implemented; passing one raises an error at request time.
 * @param key API key or token. Optional for local providers.
 * @param headers Extra HTTP headers sent with every request to this provider. Merged into the SDK client's default headers; an explicit `Authorization` here wins over the one derived from `key`. Honoured by the OpenAI-family providers.
 * @param reasoning Whether extended thinking is enabled for this profile's model.
 * @param reasoningSupport What the model can do with extended thinking, as the provider's catalogue reported it when the profile was saved; the effort choices in the chat follow it. When absent, the abilities are taken from the model ID.
 * @param contextWindow Size of the selected model's context window in tokens, as the provider's catalogue reported it at save time (see `Model.contextWindow`). The engine's history compaction measures the thread against it; when absent the id-based table answers, and when that has no row either, `CompactionOptions.defaultContextWindow`. Hosts persist it with the rest of the profile.
 * @param capabilities Bitmask of capabilities supported by the selected model.
 * @param canUseTool Result of the live tool-capability probe performed at create time and on changes to `modelId` / `providerType` / `baseUrl`. `undefined` means the probe has never run for this profile (legacy record).
 * @param useResponsesApi Result of the live Responses-API probe (parallel to `canUseTool`). `true` means the model speaks `/v1/responses` and the OpenAI provider must route through `client.responses.create` — required for gpt-5+ reasoning models that reject `reasoning_effort` together with `tools` on `/v1/chat/completions`. Probed at create time and whenever `modelId` / `providerType` / `baseUrl` change. `undefined` means the probe never ran (legacy record) — readers treat that as `false`.
 * @param strictTools Whether the provider took a tool sent with `strict: true` in the profile probe. Then tools with a closed schema go out strict. `undefined` (never probed) means no strict.
 * @param isCloudProvider Whether this profile uses a cloud-hosted provider (e.g. ONLYOFFICE DocSpace).
 * @param useProxy Whether the chat client sends this profile's provider requests through the portal's proxy instead of directly. Has no effect when no proxy is configured.
 * @param createdAt Creation timestamp (ms since epoch). Used to sort the AI models list newest-first.
 */


data class AiDocspaceProfile (

    @Json(name = "id")
    val id: kotlin.String,

    @Json(name = "name")
    val name: kotlin.String,

    @Json(name = "providerType")
    val providerType: AiProviderType,

    @Json(name = "baseUrl")
    val baseUrl: kotlin.String,

    @Json(name = "modelId")
    val modelId: kotlin.String,

    @Json(name = "byokProvider")
    val byokProvider: kotlin.String? = null,

    @Json(name = "basedOn")
    val basedOn: AiBuiltinProviderType? = null,

    @Json(name = "key")
    val key: kotlin.String? = null,

    @Json(name = "headers")
    val headers: kotlin.collections.Map<kotlin.String, kotlin.String>? = null,

    @Json(name = "reasoning")
    val reasoning: kotlin.Boolean? = null,

    @Json(name = "reasoningSupport")
    val reasoningSupport: AiReasoningSupport? = null,

    @Json(name = "contextWindow")
    val contextWindow: java.math.BigDecimal? = null,

    @Json(name = "capabilities")
    val capabilities: java.math.BigDecimal? = null,

    @Json(name = "canUseTool")
    val canUseTool: kotlin.Boolean? = null,

    @Json(name = "useResponsesApi")
    val useResponsesApi: kotlin.Boolean? = null,

    @Json(name = "strictTools")
    val strictTools: kotlin.Boolean? = null,

    @Json(name = "isCloudProvider")
    val isCloudProvider: kotlin.Boolean? = null,

    @Json(name = "useProxy")
    val useProxy: kotlin.Boolean? = null,

    @Json(name = "createdAt")
    val createdAt: java.math.BigDecimal? = null

) {


}

