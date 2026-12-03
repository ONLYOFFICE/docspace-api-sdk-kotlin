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

import onlyoffice.docspace.api.sdk.models.AiContextRoomKind

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * A room the caller can connect to a chat as context.
 *
 * @param id The room ID.
 * @param name The room title.
 * @param path Where the folder sits, as the host shows it (My documents / Reports): a folder's pill names it in full.
 * @param kind Whether a connected data source is a room or a folder, for a host that tells them apart: the composer draws its icon and words its remove control by it. Optional - an entry without one (saved before the field existed, or from a host that does not say) is drawn as a folder.
 */


data class AiContextRoom (

    @Json(name = "id")
    val id: kotlin.String,

    @Json(name = "name")
    val name: kotlin.String,

    @Json(name = "path")
    val path: kotlin.String? = null,

    @Json(name = "kind")
    val kind: AiContextRoomKind? = null

) {


}

