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

import onlyoffice.docspace.api.sdk.models.FormFieldDto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The fields of a PDF form, and whether the caller can fill it now.
 *
 * @param canFill True when `POST api/2.0/docs/fillForm` without `submit` would accept this form from the caller now; false when it  would refuse it, for example when the caller has no right to fill it, another role has the turn, the filling is  stopped or done, the form is locked or open in the editor, or the form is a PDF from another editor whose roles the  fill cannot tell apart.
 * @param fields The fields in the order the form lays them out; empty for a PDF without form fields.
 * @param yourRoles The roles of the form assigned to the caller in a virtual data room, whatever their turn. Empty when the form  has roles and none is the caller's; null when the form is filled without assigned roles, so every field is the  caller's.
 */


data class FormFieldsDto (

    @Json(name = "canFill")
    val canFill: kotlin.Boolean,

    @Json(name = "fields")
    val fields: kotlin.collections.List<FormFieldDto>?,

    @Json(name = "yourRoles")
    val yourRoles: kotlin.collections.List<kotlin.String>? = null

) {


}

