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

import onlyoffice.docspace.api.sdk.models.DarkThemeSettingsType

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The interface theme the calling account has chosen.
 *
 * @param theme The theme type.
 * @param pluginTheme The plugin theme drawn over `theme`, as the web client writes it: the plugin name and the key of one of its  themes joined by a colon. Null when the account uses `theme` alone.
 * @param lastModified The last modified date.
 */


data class DarkThemeSettingsDto (

    @Json(name = "theme")
    val theme: DarkThemeSettingsType? = null,

    @Json(name = "pluginTheme")
    val pluginTheme: kotlin.String? = null,

    @Json(name = "lastModified")
    val lastModified: java.time.OffsetDateTime? = null

) {


}

