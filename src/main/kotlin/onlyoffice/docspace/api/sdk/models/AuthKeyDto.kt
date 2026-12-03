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
 * One key of an authorization provider or a storage, with how the settings form shows it.
 *
 * @param name The authorization key name.
 * @param `value` The authorization key value.
 * @param title The authorization key title.
 * @param type The field type: text, password, select, toggle.
 * @param options The list of options for select type fields.
 * @param dependsOn The name of another key of the same form this field depends on for visibility; null when the field is always shown.
 * @param dependsOnValue The first of `dependsOnValues`, kept for clients that read a single value; null when the field is always shown.
 * @param dependsOnValues Every value of the `dependsOn` key that makes this field visible; null when the field is always shown. Read this  list rather than `dependsOnValue`, which holds only its first value.
 */


data class AuthKeyDto (

    @Json(name = "name")
    val name: kotlin.String?,

    @Json(name = "value")
    val `value`: kotlin.String?,

    @Json(name = "title")
    val title: kotlin.String? = null,

    @Json(name = "type")
    val type: kotlin.String? = null,

    @Json(name = "options")
    val options: kotlin.collections.List<kotlin.String>? = null,

    @Json(name = "dependsOn")
    val dependsOn: kotlin.String? = null,

    @Json(name = "dependsOnValue")
    val dependsOnValue: kotlin.String? = null,

    @Json(name = "dependsOnValues")
    val dependsOnValues: kotlin.collections.List<kotlin.String>? = null

) {


}

