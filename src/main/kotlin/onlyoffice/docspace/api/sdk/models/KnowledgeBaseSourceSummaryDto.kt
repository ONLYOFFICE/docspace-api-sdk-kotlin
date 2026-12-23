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

import onlyoffice.docspace.api.sdk.models.KnowledgeBaseSkippedFilesDto
import onlyoffice.docspace.api.sdk.models.KnowledgeBaseSourceFileDto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * What a knowledge base made from a room would take from it and what it would leave out.
 *
 * @param eligibleCount The number of files the knowledge base would take, at any depth of the room. Zero with `complete` true means  that the knowledge base cannot be made from this room.
 * @param eligibleSize The total size of the files the knowledge base would take, in bytes.
 * @param skipped The files the knowledge base would leave out, counted by the reason. A file with several reasons is counted  once.
 * @param `protected` Whether the room protects its content with a watermark, a download restriction or the Virtual Data Room type.  The knowledge base keeps none of them, so `POST api/2.0/files/rooms/{id}/knowledgebase` asks for  `confirmProtected` when this is true.
 * @param files The counted files, at any depth of the room, each with the decision for it. It holds at most 1000 of them, those  with the lowest IDs.
 * @param complete Whether the counts cover every file of the room. False when the call stopped before the last file.
 */


data class KnowledgeBaseSourceSummaryDto (

    @Json(name = "eligibleCount")
    val eligibleCount: kotlin.Int,

    @Json(name = "eligibleSize")
    val eligibleSize: kotlin.Long,

    @Json(name = "skipped")
    val skipped: KnowledgeBaseSkippedFilesDto,

    @Json(name = "protected")
    val `protected`: kotlin.Boolean,

    @Json(name = "files")
    val files: kotlin.collections.List<KnowledgeBaseSourceFileDto>?,

    @Json(name = "complete")
    val complete: kotlin.Boolean

) {


}

