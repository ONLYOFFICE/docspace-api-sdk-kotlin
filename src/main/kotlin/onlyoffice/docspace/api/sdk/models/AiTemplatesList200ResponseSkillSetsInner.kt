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
 * A skill set or a knowledge base of the catalog.
 *
 * @param id The template's id: its path in the catalog.
 * @param kind 
 * @param name 
 * @param description 
 * @param category The category the template is listed under.
 * @param files The names of the files the template holds, in the order they are uploaded.
 * @param color The colour the room is drawn in, six hexadecimal digits without `#`, as `POST api/2.0/files/rooms` takes it.
 * @param cover The id of the built-in room cover drawn on the room, one of `GET api/2.0/files/rooms/covers`.
 */


data class AiTemplatesList200ResponseSkillSetsInner (

    @Json(name = "id")
    val id: kotlin.String,

    @Json(name = "kind")
    val kind: AiTemplatesList200ResponseSkillSetsInner.Kind,

    @Json(name = "name")
    val name: kotlin.String,

    @Json(name = "description")
    val description: kotlin.String,

    @Json(name = "category")
    val category: kotlin.String,

    @Json(name = "files")
    val files: kotlin.collections.List<kotlin.String>,

    @Json(name = "color")
    val color: kotlin.String? = null,

    @Json(name = "cover")
    val cover: kotlin.String? = null

) {

    /**
     * 
     *
     * Values: skillSet,knowledgeBase
     */
    @JsonClass(generateAdapter = false)
    enum class Kind(val value: kotlin.String) {
        @Json(name = "skillSet") skillSet("skillSet"),
        @Json(name = "knowledgeBase") knowledgeBase("knowledgeBase");
    }

}

