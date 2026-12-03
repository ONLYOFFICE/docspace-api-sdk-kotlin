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

import onlyoffice.docspace.api.sdk.models.FormFieldKeyChangeRequest

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The field keys the user changed in the editor.
 *
 * @param renames Every field whose key the user changed since the editor opened the form, told apart by the field id the editor  keeps, with the key it had in the opened version and the key it has now; empty when no key changed.
 * @param version The version of the form the editor opened; the old keys are the keys of that version.
 * @param sequence The number of this report within the editor session, growing with each one, such as the time it was taken in  milliseconds.
 * @param sessionId The editor session the report comes from: an id the editor makes up once each time it opens the form, such as a  GUID, of letters, digits, hyphens and underscores.
 */


data class SetFormFieldChangesRequest (

    @Json(name = "renames")
    val renames: kotlin.collections.List<FormFieldKeyChangeRequest>,

    @Json(name = "version")
    val version: kotlin.Int? = null,

    @Json(name = "sequence")
    val sequence: kotlin.Long? = null,

    @Json(name = "sessionId")
    val sessionId: kotlin.String? = null

) {


}

