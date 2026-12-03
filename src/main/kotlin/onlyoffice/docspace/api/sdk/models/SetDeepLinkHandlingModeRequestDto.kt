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

import onlyoffice.docspace.api.sdk.models.DeepLinkHandlingMode

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * How the caller wants to open documents in a mobile browser.
 *
 * @param handlingMode Whether a document asks each time, stays in the browser, or opens in the mobile app.
 */


data class SetDeepLinkHandlingModeRequestDto (

    @Json(name = "handlingMode")
    val handlingMode: DeepLinkHandlingMode? = null

) {


}

