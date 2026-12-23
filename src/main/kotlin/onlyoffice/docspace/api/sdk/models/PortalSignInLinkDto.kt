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
 * A portal with a sign-in link for the account.
 *
 * @param portalName The address of the portal with its scheme, not its short name.
 * @param portalLink The link that signs the account in to this portal.
 */


data class PortalSignInLinkDto (

    @Json(name = "portalName")
    val portalName: kotlin.String?,

    @Json(name = "portalLink")
    val portalLink: kotlin.String?

) {


}

