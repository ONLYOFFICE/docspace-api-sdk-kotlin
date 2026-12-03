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
 * The Content Security Policy of the portal: the domains an administrator allowed, and the header built from them.
 *
 * @param domains The external hosts an administrator has allowed, each in the form it was saved in - a bare host, a host  with a scheme, or a wildcard such as `*.example.com`. An empty list means nobody has added one, not that  the portal serves no policy.
 * @param header The complete policy value the portal sends to browsers, assembled from `domains` together with the  portal's own sources and the integrations it has switched on. It is therefore wider than `domains` alone,  and is filled in even while that list is empty. In the answer of `GET api/2.0/security/csp` to a signed-in  member with the `asc_personal_csp` cookie it also holds the domains of the member's enabled personal plugins,  unless a portal or installation-wide plugin hides them or the header would pass its size limit. A guest gets  none of them, and nobody does while the installation turns off personal plugins.
 * @param privateLinkHeader The policy value of the page that opens a link of an item of a private room: only the portal's own sources, its  storage and its Document Server, without `domains`, plugins or integrations, so no third-party script can read  the secret that the address of such a link carries after `#`. The portal's other pages use `header`.
 */


data class CspDto (

    @Json(name = "domains")
    val domains: kotlin.collections.List<kotlin.String>?,

    @Json(name = "header")
    val header: kotlin.String?,

    @Json(name = "privateLinkHeader")
    val privateLinkHeader: kotlin.String?

) {


}

