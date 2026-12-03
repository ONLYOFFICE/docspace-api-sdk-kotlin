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
 * One user who cannot open some encrypted files of a private room yet.
 *
 * @param userId The user the keys are missing for.
 * @param fileIds The encrypted files that hold no key for this user, anywhere in the room. Never empty: a user who has every key  is not listed at all.
 * @param isLink True when `userId` is the id of an external link, not of a user. Its `fileIds` are then the encrypted files the  link opens that hold no wrap for it. The field is absent for a user.
 */


data class RoomMissingFileKeysDto (

    @Json(name = "userId")
    val userId: java.util.UUID,

    @Json(name = "fileIds")
    val fileIds: kotlin.collections.List<kotlin.Int>?,

    @Json(name = "isLink")
    val isLink: kotlin.Boolean? = null

) {


}

