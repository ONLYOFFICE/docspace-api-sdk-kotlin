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

import onlyoffice.docspace.api.sdk.models.AiErrorResponse
import onlyoffice.docspace.api.sdk.models.AiTemplatesInstall400ResponseAnyOf
import onlyoffice.docspace.api.sdk.models.AiTemplatesInstall400ResponseAnyOfAgent
import onlyoffice.docspace.api.sdk.models.AiTemplatesInstall400ResponseAnyOfSkillSetsInner
import onlyoffice.docspace.api.sdk.models.AiTemplatesInstall400ResponseAnyOfUnconfirmed

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 
 *
 * @param error The error message, ready to be shown to the caller.
 * @param skillSets The Instructions rooms made before the failure, for skill sets.
 * @param knowledgeBases The Knowledge rooms made before the failure, for knowledge bases.
 * @param warning `installIncomplete`: the rooms listed exist and were not undone, and the `unconfirmed` room may exist.
 * @param agent 
 * @param unconfirmed 
 */


data class AiTemplatesInstall400Response (

    @Json(name = "error")
    val error: kotlin.String,

    @Json(name = "skillSets")
    val skillSets: kotlin.collections.List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner>,

    @Json(name = "knowledgeBases")
    val knowledgeBases: kotlin.collections.List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner>,

    @Json(name = "warning")
    val warning: AiTemplatesInstall400Response.Warning,

    @Json(name = "agent")
    val agent: AiTemplatesInstall400ResponseAnyOfAgent? = null,

    @Json(name = "unconfirmed")
    val unconfirmed: AiTemplatesInstall400ResponseAnyOfUnconfirmed? = null

) {

    /**
     * `installIncomplete`: the rooms listed exist and were not undone, and the `unconfirmed` room may exist.
     *
     * Values: installIncomplete
     */
    @JsonClass(generateAdapter = false)
    enum class Warning(val value: kotlin.String) {
        @Json(name = "installIncomplete") installIncomplete("installIncomplete");
    }

}

