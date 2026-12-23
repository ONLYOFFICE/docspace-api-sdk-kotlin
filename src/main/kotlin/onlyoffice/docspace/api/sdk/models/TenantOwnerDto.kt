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
 * The owner of a portal.
 *
 * @param id The ID of the account of the portal owner.
 * @param email The email address of the portal owner.
 * @param displayName The name of the portal owner, as the portal shows it.
 */


data class TenantOwnerDto (

    @Json(name = "id")
    val id: java.util.UUID? = null,

    @Json(name = "email")
    val email: kotlin.String? = null,

    @Json(name = "displayName")
    val displayName: kotlin.String? = null

) {


}

