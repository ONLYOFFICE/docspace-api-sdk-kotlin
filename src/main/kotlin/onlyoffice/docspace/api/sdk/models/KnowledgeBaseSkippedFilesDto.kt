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
 * The files of a room that a knowledge base would leave out, by the reason.
 *
 * @param unsupportedFormat The number of files in a format that a knowledge base does not index.
 * @param tooLarge The number of files in an indexed format that are over the size limit of a knowledge base.
 * @param noAccess The number of files the calling account may read in a room whose files it may not copy or download. They are  counted here whatever their format and size. A file the account may not read is not counted anywhere.
 */


data class KnowledgeBaseSkippedFilesDto (

    @Json(name = "unsupportedFormat")
    val unsupportedFormat: kotlin.Int,

    @Json(name = "tooLarge")
    val tooLarge: kotlin.Int,

    @Json(name = "noAccess")
    val noAccess: kotlin.Int

) {


}

