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
 * The license of the Document Server.
 *
 * @param originalLicense The text of the license file. Missing if only the license fields are known.
 * @param branding Whether the license allows branding.
 * @param customization Whether the license allows customization.
 * @param timeLimited The `timelimited` flag of the license. It can be false for a license that has an end date, such as a trial.
 * @param startDate The date when the license starts, in UTC.
 * @param endDate The date when the license ends, in UTC.
 * @param trial Whether the license is a trial.
 * @param customerId The ID of the customer that owns the license.
 * @param resourceKey The key that identifies the license.
 * @param usersCount The number of users the license allows. 0 if the license does not count users.
 * @param usersExpire The number of days after which a user frees the place in the license.
 * @param connections The number of simultaneous connections the license allows. 0 if the license does not count them.
 * @param signature The signature of the license.
 * @param docspaceDev The `docspace_dev` flag of the license. False if the license has no such flag, which can be the case for  a Docs Developer license too.
 * @param advancedApi Whether the license allows the Automation API.
 */


data class DocumentServerLicenseDto (

    @Json(name = "originalLicense")
    val originalLicense: kotlin.String? = null,

    @Json(name = "branding")
    val branding: kotlin.Boolean? = null,

    @Json(name = "customization")
    val customization: kotlin.Boolean? = null,

    @Json(name = "timeLimited")
    val timeLimited: kotlin.Boolean? = null,

    @Json(name = "start_date")
    val startDate: java.time.OffsetDateTime? = null,

    @Json(name = "end_date")
    val endDate: java.time.OffsetDateTime? = null,

    @Json(name = "trial")
    val trial: kotlin.Boolean? = null,

    @Json(name = "customer_id")
    val customerId: kotlin.String? = null,

    @Json(name = "resource_key")
    val resourceKey: kotlin.String? = null,

    @Json(name = "users_count")
    val usersCount: kotlin.Int? = null,

    @Json(name = "users_expire")
    val usersExpire: kotlin.Int? = null,

    @Json(name = "connections")
    val connections: kotlin.Int? = null,

    @Json(name = "signature")
    val signature: kotlin.String? = null,

    @Json(name = "docspace_dev")
    val docspaceDev: kotlin.Boolean? = null,

    @Json(name = "advanced_api")
    val advancedApi: kotlin.Boolean? = null

) {


}

