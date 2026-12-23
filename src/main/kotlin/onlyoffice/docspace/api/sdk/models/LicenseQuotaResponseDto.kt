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

import onlyoffice.docspace.api.sdk.models.DocumentServerLicenseDto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The use of the Document Server license.
 *
 * @param userQuota The users that take a place in the license: the user ID and the date when the place becomes free, in UTC.  Empty if there are none or the Document Server gave no data.
 * @param license The Document Server license. Missing if the Document Server gave no license data.
 * @param totalUsers The number of entries in `userQuota`.
 * @param portalUsers The number of `userQuota` entries whose ID is a GUID, as the IDs of portal accounts are.
 * @param externalUsers The number of `userQuota` entries with any other ID, such as anonymous users of an external link.
 * @param licenseTypeByUsers True if the license sets a number of users and no number of connections. False in every other case,  also when there is no license data.
 */


data class LicenseQuotaResponseDto (

    @Json(name = "userQuota")
    val userQuota: kotlin.collections.Map<kotlin.String, java.time.OffsetDateTime>? = null,

    @Json(name = "license")
    val license: DocumentServerLicenseDto? = null,

    @Json(name = "totalUsers")
    val totalUsers: kotlin.Int? = null,

    @Json(name = "portalUsers")
    val portalUsers: kotlin.Int? = null,

    @Json(name = "externalUsers")
    val externalUsers: kotlin.Int? = null,

    @Json(name = "licenseTypeByUsers")
    val licenseTypeByUsers: kotlin.Boolean? = null

) {


}

