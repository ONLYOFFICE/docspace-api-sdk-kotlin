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

import onlyoffice.docspace.api.sdk.models.CreateFileRequestTemplateId

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The parameters of a file that the portal creates from a template or a blank document.
 *
 * @param title The title of the new file. The extension in it decides the format, and one of a known text, spreadsheet or  presentation format is rewritten to the DOCX, XLSX or PPTX of the portal unless `enableExternalExt` says  otherwise; a title with no extension gets DOCX added.
 * @param templateId 
 * @param enableExternalExt Whether the extension of the title is kept as it is: `true` stores the title verbatim, `false` rewrites a  known foreign format to the format the portal edits itself.
 * @param formUrl The absolute address of a template file of the template gallery of the installation. It comes from the  gallery's catalog, which names it when a template is picked there.
 * @param formId Not used: the id of a template of the template gallery, which older versions took. A value other than 0  returns 400; send the address of the template file in `formUrl` instead.
 */


data class CreateFileRequest (

    @Json(name = "title")
    val title: kotlin.String?,

    @Json(name = "templateId")
    val templateId: CreateFileRequestTemplateId? = null,

    @Json(name = "enableExternalExt")
    val enableExternalExt: kotlin.Boolean? = null,

    @Json(name = "formUrl")
    val formUrl: kotlin.String? = null,

    @Json(name = "formId")
    val formId: kotlin.Int? = null

) {


}

