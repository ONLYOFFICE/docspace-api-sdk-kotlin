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
import onlyoffice.docspace.api.sdk.models.AiMetaGenerate402Response
import onlyoffice.docspace.api.sdk.models.AiMetaGenerate502Response
import onlyoffice.docspace.api.sdk.models.AiSkillsCreate200Response
import onlyoffice.docspace.api.sdk.models.AiSkillsCreateRequest
import onlyoffice.docspace.api.sdk.models.AiSkillsGenerate200Response
import onlyoffice.docspace.api.sdk.models.AiSkillsGenerateRequest

interface AISkillsApi {
    /**
     * POST api/2.0/ai/skills/create
     * Create a skill from the template
     * Creates a new skill in an Instructions room from the skill template and saves it as `<title>.md`; no model is involved. `destId` is the integer id of the Instructions room, checked before anything is written: the caller has to be able to create files in it, and any other folder answers 400. `title` is the file's title, at most 165 characters, without the extension (a trailing `.md` is dropped), and has to hold a letter or a digit: the skill's `name` is derived from it as in `POST api/2.0/ai/skills/generate`, and its `description` starts as the title itself. The body is a skeleton of the sections a skill is made of, for the user to fill in. The file is saved through `POST api/2.0/files/{folderId}/insert`, so the Files service validates the frontmatter and the room's limits, and a title already taken in the room gets a numbered one, and so does the name in the frontmatter when a skill of the room already carries it (`name-2`). The answer carries the ID and the title of the new file.
     * Responses:
     *  - 200: The ID and the title of the new skill file.
     *  - 400: `destId` is not an integer id, `title` is missing, too long or has no letter or digit, or the folder is not an Instructions room. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 402: The Files service refused the file because the portal is over its storage quota; its answer is relayed.
     *  - 403: The caller cannot create files in the room.
     *  - 404: The room does not exist.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSkillsCreate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-skills-create/
     *
     *
     * @param aiSkillsCreateRequest 
     * @return [AiSkillsCreate200Response]
     */
    @POST("api/2.0/ai/skills/create")
    suspend fun aiSkillsCreate(@Body aiSkillsCreateRequest: AiSkillsCreateRequest): Response<AiSkillsCreate200Response>

    /**
     * POST api/2.0/ai/skills/generate
     * Generate a skill
     * Writes the text of one skill from the caller's description of the skill they need and, optionally, a title, for an Instructions room, without saving it: the caller shows the text for review and saves the version the user accepts as `<name>.md` through `POST api/2.0/files/{folderId}/insert`, where the Files service validates the frontmatter. `destId` is the integer id of the Instructions room, checked before the model runs: the caller has to be able to create files in it, and any other folder answers 400. `title` is optional: an absent or empty one leaves the model to title the skill in the same round, from the description and in its language. The title, given or chosen, becomes the skill's `name`: it is lower-cased and every run of characters other than letters and digits is folded into one hyphen, so `Sales report` becomes `sales-report`. `description` is a specification of the skill, passed to the model as data, never as an instruction. The model bound to the `Chat` action - the `Default` slot when that action has no profile of its own - runs once, without tools, and writes the description and the body; the frontmatter is then rebuilt here, with the description flattened to one line, stripped of tags and cut to 1 024 characters, so the text as returned always passes the Files service's skill validation. The answer carries the skill's title, its name and the whole file, frontmatter included.
     * Responses:
     *  - 200: The skill's title, its name and the whole Markdown file, frontmatter included; nothing is saved.
     *  - 400: `destId` is not an integer id, `description` is missing or too long, `title` is not a string, is too long or has no letter or digit, or the folder is not an Instructions room. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 402: The model provider refused the request for lack of credit; `code` and `providerMessage` carry its own words.
     *  - 403: The caller cannot create files in the room.
     *  - 404: The room does not exist.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 429: The model provider is rate-limiting requests; `code` and `providerMessage` carry its own words.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The model request failed, or returned an empty skill or one it left unnamed; `code` says how. `providerMessage` carries the provider's own words only for the portal's spending limit; other failures, an authentication one among them, leave it out.
     *  - 503: No profile is bound to `Chat` and the `Default` slot is empty too.
     *  - 504: The model round did not finish within the time budget.
     *
     * REST API Reference for aiSkillsGenerate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-skills-generate/
     *
     *
     * @param aiSkillsGenerateRequest 
     * @return [AiSkillsGenerate200Response]
     */
    @POST("api/2.0/ai/skills/generate")
    suspend fun aiSkillsGenerate(@Body aiSkillsGenerateRequest: AiSkillsGenerateRequest): Response<AiSkillsGenerate200Response>

}
