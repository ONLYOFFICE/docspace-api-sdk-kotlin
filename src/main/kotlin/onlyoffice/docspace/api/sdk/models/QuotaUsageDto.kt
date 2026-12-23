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
 * The quota of a portal and how much of it is used.
 *
 * @param tenantId The ID of the portal.
 * @param tenantAlias The short name of the portal.
 * @param tenantDomain The domain name of the portal: the custom domain if one is mapped to the portal.
 * @param storageSize The storage limit of the portal, in bytes. 9223372036854775807 if the plan sets no limit.
 * @param usedSize The storage the portal uses, in bytes.
 * @param maxRoomAdminsCount The largest allowed number of paid users: the owner, DocSpace admins and room admins.  2147483647 if the plan sets no limit.
 * @param roomAdminCount The number of paid users: the owner, DocSpace admins and room admins. Disabled accounts are not counted.
 * @param maxUsers The largest allowed number of guests. -1 means no limit.
 * @param usersCount The number of guests. Disabled accounts are not counted, and neither are accounts of the user type.
 * @param maxRoomsCount The largest allowed number of rooms. -1 means no limit.
 * @param roomsCount The number of rooms, form rooms and private rooms included.  Archived rooms, room templates and the rooms counted in `aiAgentsCount` are left out.
 * @param maxAIAgentsCount The largest allowed value of `aiAgentsCount`. -1 means no limit.
 * @param aiAgentsCount The number of AI projects, Knowledge rooms and Instructions rooms.  The agents of the AI Agents section are not counted.
 */


data class QuotaUsageDto (

    @Json(name = "tenantId")
    val tenantId: kotlin.Int? = null,

    @Json(name = "tenantAlias")
    val tenantAlias: kotlin.String? = null,

    @Json(name = "tenantDomain")
    val tenantDomain: kotlin.String? = null,

    @Json(name = "storageSize")
    val storageSize: kotlin.Long? = null,

    @Json(name = "usedSize")
    val usedSize: kotlin.Long? = null,

    @Json(name = "maxRoomAdminsCount")
    val maxRoomAdminsCount: kotlin.Int? = null,

    @Json(name = "roomAdminCount")
    val roomAdminCount: kotlin.Int? = null,

    @Json(name = "maxUsers")
    val maxUsers: kotlin.Long? = null,

    @Json(name = "usersCount")
    val usersCount: kotlin.Long? = null,

    @Json(name = "maxRoomsCount")
    val maxRoomsCount: kotlin.Int? = null,

    @Json(name = "roomsCount")
    val roomsCount: kotlin.Int? = null,

    @Json(name = "maxAIAgentsCount")
    val maxAIAgentsCount: kotlin.Int? = null,

    @Json(name = "aiAgentsCount")
    val aiAgentsCount: kotlin.Int? = null

) {


}

