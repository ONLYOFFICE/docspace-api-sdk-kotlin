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
 * [-19 - AdminYear, -18 - AISearch, -16 - DocsCloudDevPack, -15 - DocsCloud, -14 - Admin, -13 - AITools, -12 - Backup, -11 - Storage]
 *
 * Values: AdminYear,AISearch,DocsCloudDevPack,DocsCloud,Admin,AITools,Backup,Storage
 */

@JsonClass(generateAdapter = false)
enum class TenantWalletService(val value: kotlin.Int) {

    @Json(name = "-19")
    AdminYear(-19),

    @Json(name = "-18")
    AISearch(-18),

    @Json(name = "-16")
    DocsCloudDevPack(-16),

    @Json(name = "-15")
    DocsCloud(-15),

    @Json(name = "-14")
    Admin(-14),

    @Json(name = "-13")
    AITools(-13),

    @Json(name = "-12")
    Backup(-12),

    @Json(name = "-11")
    Storage(-11);

    /**
     * Override [toString()] to avoid using the enum variable name as the value, and instead use
     * the actual value defined in the API spec file.
     *
     * This solves a problem when the variable name and its value are different, and ensures that
     * the client sends the correct enum values to the server always.
     */
    override fun toString(): kotlin.String = value.toString()

    companion object {
        /**
         * Converts the provided [data] to a [String] on success, null otherwise.
         */
        fun encode(data: kotlin.Any?): kotlin.String? = if (data is TenantWalletService) "$data" else null

        /**
         * Returns a valid [TenantWalletService] for [data], null otherwise.
         */
        fun decode(data: kotlin.Any?): TenantWalletService? = data?.let {
          val normalizedData = "$it".lowercase()
          entries.firstOrNull { value ->
            it == value || normalizedData == "$value".lowercase()
          }
        }
    }
}

