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

import onlyoffice.docspace.api.sdk.models.AiSkillsGenerateRequestDestId

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 
 *
 * @param destId 
 * @param description What the skill should do, at most 2000 characters; a specification for the model.
 * @param title The skill's title, at most 64 characters; its kebab-case form is the skill's name. Optional: the model titles the skill when it is absent or empty.
 */


data class AiSkillsGenerateRequest (

    @Json(name = "destId")
    val destId: AiSkillsGenerateRequestDestId,

    @Json(name = "description")
    val description: kotlin.String,

    @Json(name = "title")
    val title: kotlin.String? = null

) {


}

