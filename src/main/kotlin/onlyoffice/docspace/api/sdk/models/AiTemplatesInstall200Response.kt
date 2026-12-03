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

import onlyoffice.docspace.api.sdk.models.AiTemplatesInstall200ResponseSkillSetsInner

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 
 *
 * @param kind 
 * @param skillSets The Instructions rooms made for an agent's skill sets; empty for the other kinds.
 * @param knowledgeBases The Knowledge rooms made for an agent's knowledge bases; empty for the other kinds.
 * @param warnings What was skipped: `modelNotSaved` when the agent could not be given the portal's chat model, `modelUnconfirmed` when the write of that model got no usable answer (a timeout, a dropped connection, a 5xx) and the model may be stored, `instructionsNotSaved` for every agent, as its instructions are not installed yet.
 * @param templateId The id of the template the room was made from.
 * @param id The ID of the new room.
 * @param title The title the room was created with.
 */


data class AiTemplatesInstall200Response (

    @Json(name = "kind")
    val kind: AiTemplatesInstall200Response.Kind,

    @Json(name = "skillSets")
    val skillSets: kotlin.collections.List<AiTemplatesInstall200ResponseSkillSetsInner>,

    @Json(name = "knowledgeBases")
    val knowledgeBases: kotlin.collections.List<AiTemplatesInstall200ResponseSkillSetsInner>,

    @Json(name = "warnings")
    val warnings: kotlin.collections.List<kotlin.String>,

    @Json(name = "templateId")
    val templateId: kotlin.String,

    @Json(name = "id")
    val id: kotlin.String,

    @Json(name = "title")
    val title: kotlin.String

) {

    /**
     * 
     *
     * Values: agent,skillSet,knowledgeBase
     */
    @JsonClass(generateAdapter = false)
    enum class Kind(val value: kotlin.String) {
        @Json(name = "agent") agent("agent"),
        @Json(name = "skillSet") skillSet("skillSet"),
        @Json(name = "knowledgeBase") knowledgeBase("knowledgeBase");
    }

}

