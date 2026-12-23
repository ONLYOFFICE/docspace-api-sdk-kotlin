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
 * The progress of the job that makes a knowledge base from a room.
 *
 * @param id The ID of the job. Pass it as `id` to `GET api/2.0/files/rooms/knowledgebase/status` to read this job only.
 * @param sourceRoomId The ID of the room the job takes the files from.
 * @param roomId The ID of the knowledge base the job creates, or -1 when there is no such room.
 * @param progress How far the job has got, in percent. It grows with every file handled and reaches 100 only after a  successful job.
 * @param isCompleted Whether the job has ended. True after a success and after a failure alike, so `error` tells the two apart.
 * @param copiedCount The number of files copied into the knowledge base so far.
 * @param skippedCount The number of files of the room left out so far: those a knowledge base does not accept, those the caller  may not copy, and those whose copy failed.
 * @param error Why the job failed or stopped, as a text you can show to the user. Null while the job runs and after a  successful one.
 */


data class KnowledgeBaseCreatingStatusDto (

    @Json(name = "id")
    val id: kotlin.String?,

    @Json(name = "sourceRoomId")
    val sourceRoomId: kotlin.Int,

    @Json(name = "roomId")
    val roomId: kotlin.Int,

    @Json(name = "progress")
    val progress: kotlin.Double,

    @Json(name = "isCompleted")
    val isCompleted: kotlin.Boolean,

    @Json(name = "copiedCount")
    val copiedCount: kotlin.Int,

    @Json(name = "skippedCount")
    val skippedCount: kotlin.Int,

    @Json(name = "error")
    val error: kotlin.String? = null

) {


}

