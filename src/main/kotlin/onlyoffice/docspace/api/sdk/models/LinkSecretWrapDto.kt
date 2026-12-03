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
 * The secret of an external link of an item in a private room, wrapped for the user who reads the link.
 *
 * @param publicKeyId The id of the reader's public key the secret was wrapped for. When it is not the reader's current key, the wrap  opens only with the earlier private key.
 * @param wrap The wrapped secret, which the reader's private key opens; the secret completes the address of the link after `#`.
 */


data class LinkSecretWrapDto (

    @Json(name = "publicKeyId")
    val publicKeyId: java.util.UUID? = null,

    @Json(name = "wrap")
    val wrap: kotlin.String? = null

) {


}

