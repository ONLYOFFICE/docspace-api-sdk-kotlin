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
 * What the installation allows to be done with web plugins.
 *
 * @param enabled Whether web plugins run on this portal at all. While it is `false` the operations under  `api/2.0/settings/webplugins` and `api/2.0/settings/personalwebplugins` are of no use, whatever the other  flags say. It is `false`, and so are  `upload` and `delete`, unless the installation switched them on in its configuration.
 * @param upload Whether a plugin may be added through `POST api/2.0/settings/webplugins`: for the portal by an  administrator, or for themselves by a member while `personal` is `true` and, if the portal limits developer  tools to DocSpace admins, only by them. While it is `false` nothing new can be added, and the plugins  installed before stay available.
 * @param delete Whether a portal plugin may be removed again through `DELETE api/2.0/settings/webplugins/{name}`. A member  removes their own personal plugins whatever this flag says.
 * @param personal Whether a portal member other than a guest may install plugins for themselves alone through  `POST api/2.0/settings/webplugins?personal=true`. It is `true` unless the installation switched personal  plugins off in its configuration or keeps no storage for them. It is of no use while `enabled` is `false`, and  uploading one still needs `upload`; while the portal limits developer tools to DocSpace admins, only they can.  While it is `false`, the personal plugins installed before are neither  listed for nor loaded by their members, and the calls with `personal=true` are refused.
 */


data class PluginsDto (

    @Json(name = "enabled")
    val enabled: kotlin.Boolean? = null,

    @Json(name = "upload")
    val upload: kotlin.Boolean? = null,

    @Json(name = "delete")
    val delete: kotlin.Boolean? = null,

    @Json(name = "personal")
    val personal: kotlin.Boolean? = null

) {


}

