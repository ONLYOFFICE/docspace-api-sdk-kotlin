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
 * 
 *
 * @param title The skill's title: the one given, or the one the model chose.
 * @param name The skill's name as written in the frontmatter; the file is saved as `<name>.md`.
 * @param content The whole Markdown file, frontmatter included. Nothing is saved.
 */


data class AiSkillsGenerate200Response (

    @Json(name = "title")
    val title: kotlin.String,

    @Json(name = "name")
    val name: kotlin.String,

    @Json(name = "content")
    val content: kotlin.String

) {


}

