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
 * A form in My documents, a form filling room or a virtual data room, and the values to fill its fields with.
 *
 * @param fileId The id of the form, as reported by a listing of its folder such as `GET api/2.0/files/{folderId}`. In a form  filling room, the form the room offers or the caller's own draft of it in the In progress folder.
 * @param fields Values keyed by the key of each field, as the form author set it. Text as it should appear; a date as  `yyyy-MM-dd` or an ISO 8601 date and time, read in the time zone of the document service when it has no offset; a list item or a radio button by its name; a check box as `true` or  `false`; a field made of several parts as one text per part, as many as it has, joined by dots, with no dot  inside a part, or an empty text for none.
 * @param submit True submits the filled form, as the Submit button of the editor does; false only saves the values.
 */


data class FillFormRequestDto (

    @Json(name = "fileId")
    val fileId: kotlin.Int,

    @Json(name = "fields")
    val fields: kotlin.collections.Map<kotlin.String, kotlin.String?>,

    @Json(name = "submit")
    val submit: kotlin.Boolean? = null

) {


}

