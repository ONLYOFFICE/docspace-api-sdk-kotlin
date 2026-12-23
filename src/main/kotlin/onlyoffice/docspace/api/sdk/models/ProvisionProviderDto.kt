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
 * The OAuth provider configuration for portal provisioning.
 *
 * @param name The provider name.
 * @param clientId The OAuth client ID.
 * @param clientSecret The OAuth client secret.
 * @param baseUrl The base URL of the provider instance.
 * @param redirectUri The OAuth redirect URI registered on the provider side.
 * @param cspDomain The domain to add to the portal's Content Security Policy whitelist.
 */


data class ProvisionProviderDto (

    @Json(name = "name")
    val name: kotlin.String,

    @Json(name = "clientId")
    val clientId: kotlin.String,

    @Json(name = "clientSecret")
    val clientSecret: kotlin.String,

    @Json(name = "baseUrl")
    val baseUrl: kotlin.String? = null,

    @Json(name = "redirectUri")
    val redirectUri: kotlin.String? = null,

    @Json(name = "cspDomain")
    val cspDomain: kotlin.String? = null

) {


}

