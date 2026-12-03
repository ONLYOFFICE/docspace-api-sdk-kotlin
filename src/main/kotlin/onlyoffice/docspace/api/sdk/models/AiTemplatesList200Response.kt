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

import onlyoffice.docspace.api.sdk.models.AiTemplatesList200ResponseAgentsInner
import onlyoffice.docspace.api.sdk.models.AiTemplatesList200ResponseSkillSetsInner

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 
 *
 * @param agents 
 * @param skillSets 
 * @param knowledgeBases 
 */


data class AiTemplatesList200Response (

    @Json(name = "agents")
    val agents: kotlin.collections.List<AiTemplatesList200ResponseAgentsInner>,

    @Json(name = "skillSets")
    val skillSets: kotlin.collections.List<AiTemplatesList200ResponseSkillSetsInner>,

    @Json(name = "knowledgeBases")
    val knowledgeBases: kotlin.collections.List<AiTemplatesList200ResponseSkillSetsInner>

) {


}

