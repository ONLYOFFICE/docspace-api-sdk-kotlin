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

import onlyoffice.docspace.api.sdk.models.PortalSignInLinkDto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The portals where the account can sign in.
 *
 * @param tenants The portals with their sign-in links. Empty if no portal has an account of the third-party profile.
 */


data class PortalSignInResponseDto (

    @Json(name = "tenants")
    val tenants: kotlin.collections.List<PortalSignInLinkDto>? = null

) {


}

