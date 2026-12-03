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
 * 
 *
 * @param id Model revision id the key is set for, used in the path when replacing or deleting it.
 * @param provider BYOK provider id the key belongs to, e.g. `anthropic`.
 * @param name Model display name; absent when the model is no longer in the gateway catalogue.
 * @param image SVG markup of the logo of the model's owner.
 */


data class AiByokKey (

    @Json(name = "id")
    val id: kotlin.String,

    @Json(name = "provider")
    val provider: kotlin.String,

    @Json(name = "name")
    val name: kotlin.String? = null,

    @Json(name = "image")
    val image: kotlin.String? = null

) {


}

