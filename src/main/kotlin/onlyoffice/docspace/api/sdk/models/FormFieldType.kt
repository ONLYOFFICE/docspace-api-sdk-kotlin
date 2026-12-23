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
 * [0 - Other, 1 - Text, 2 - Complex, 3 - Check box, 4 - Radio button, 5 - Combo box, 6 - Drop-down list, 7 - Date, 8 - Picture, 9 - Signature]
 *
 * Values: Other,Text,Complex,CheckBox,RadioButton,ComboBox,DropDown,Date,Picture,Signature
 */

@JsonClass(generateAdapter = false)
enum class FormFieldType(val value: kotlin.Int) {

    @Json(name = "0")
    Other(0),

    @Json(name = "1")
    Text(1),

    @Json(name = "2")
    Complex(2),

    @Json(name = "3")
    CheckBox(3),

    @Json(name = "4")
    RadioButton(4),

    @Json(name = "5")
    ComboBox(5),

    @Json(name = "6")
    DropDown(6),

    @Json(name = "7")
    Date(7),

    @Json(name = "8")
    Picture(8),

    @Json(name = "9")
    Signature(9);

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
        fun encode(data: kotlin.Any?): kotlin.String? = if (data is FormFieldType) "$data" else null

        /**
         * Returns a valid [FormFieldType] for [data], null otherwise.
         */
        fun decode(data: kotlin.Any?): FormFieldType? = data?.let {
          val normalizedData = "$it".lowercase()
          entries.firstOrNull { value ->
            it == value || normalizedData == "$value".lowercase()
          }
        }
    }
}

