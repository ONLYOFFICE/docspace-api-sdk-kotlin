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


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * An agent of the catalog.
 *
 * @param id The template's id: its path in the catalog.
 * @param kind 
 * @param name 
 * @param description 
 * @param category The category the template is listed under.
 * @param instructions The agent's instructions to the chat.
 * @param skills The ids of the skill set templates the agent is linked to.
 * @param knowledges The ids of the knowledge base templates the agent is linked to.
 * @param color The colour the room is drawn in, six hexadecimal digits without `#`, as `POST api/2.0/files/rooms` takes it.
 * @param cover The id of the built-in room cover drawn on the room, one of `GET api/2.0/files/rooms/covers`.
 */


data class AiTemplatesList200ResponseAgentsInner (

    @Json(name = "id")
    val id: kotlin.String,

    @Json(name = "kind")
    val kind: AiTemplatesList200ResponseAgentsInner.Kind,

    @Json(name = "name")
    val name: kotlin.String,

    @Json(name = "description")
    val description: kotlin.String,

    @Json(name = "category")
    val category: kotlin.String,

    @Json(name = "instructions")
    val instructions: kotlin.String,

    @Json(name = "skills")
    val skills: kotlin.collections.List<kotlin.String>,

    @Json(name = "knowledges")
    val knowledges: kotlin.collections.List<kotlin.String>,

    @Json(name = "color")
    val color: kotlin.String? = null,

    @Json(name = "cover")
    val cover: kotlin.String? = null

) {

    /**
     * 
     *
     * Values: agent
     */
    @JsonClass(generateAdapter = false)
    enum class Kind(val value: kotlin.String) {
        @Json(name = "agent") agent("agent");
    }

}

