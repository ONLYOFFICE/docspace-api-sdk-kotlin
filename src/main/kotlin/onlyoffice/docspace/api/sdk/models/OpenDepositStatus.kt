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
 * [None - No top-up is open, Processing - The bank still processes the money of an earlier top-up, ActionRequired - An earlier top-up waits for the payer to confirm or fix the payment]
 *
 * Values: None,Processing,ActionRequired
 */

@JsonClass(generateAdapter = false)
enum class OpenDepositStatus(val value: kotlin.String) {

    @Json(name = "None")
    None("None"),

    @Json(name = "Processing")
    Processing("Processing"),

    @Json(name = "ActionRequired")
    ActionRequired("ActionRequired");

    /**
     * Override [toString()] to avoid using the enum variable name as the value, and instead use
     * the actual value defined in the API spec file.
     *
     * This solves a problem when the variable name and its value are different, and ensures that
     * the client sends the correct enum values to the server always.
     */
    override fun toString(): kotlin.String = value

    companion object {
        /**
         * Converts the provided [data] to a [String] on success, null otherwise.
         */
        fun encode(data: kotlin.Any?): kotlin.String? = if (data is OpenDepositStatus) "$data" else null

        /**
         * Returns a valid [OpenDepositStatus] for [data], null otherwise.
         */
        fun decode(data: kotlin.Any?): OpenDepositStatus? = data?.let {
          val normalizedData = "$it".lowercase()
          entries.firstOrNull { value ->
            it == value || normalizedData == "$value".lowercase()
          }
        }
    }
}

