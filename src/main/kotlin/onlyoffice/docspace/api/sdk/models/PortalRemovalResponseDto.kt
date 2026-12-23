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

import onlyoffice.docspace.api.sdk.models.TenantResponseDto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The result of a request to remove a portal.
 *
 * @param tenant The portal the request names.
 * @param removed True if the portal is removed: its setup wizard was not completed yet. False if the portal still works  and was asked to send its owner a letter with the removal instructions. A failure to send is not reported.
 */


data class PortalRemovalResponseDto (

    @Json(name = "tenant")
    val tenant: TenantResponseDto? = null,

    @Json(name = "removed")
    val removed: kotlin.Boolean? = null

) {


}

