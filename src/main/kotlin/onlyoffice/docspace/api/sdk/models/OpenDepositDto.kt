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

import onlyoffice.docspace.api.sdk.models.OpenDepositItemDto
import onlyoffice.docspace.api.sdk.models.OpenDepositStatus

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Whether the portal has a wallet top-up that is not finished yet, and the top-ups themselves.
 *
 * @param status The state of the wallet top-ups that are not finished yet. When one waits for the payer and another is in the  bank, it is `ActionRequired`.
 * @param deposits The top-ups that are not finished yet, oldest first. It is empty when none is open, which is when `status` is  `None`.
 */


data class OpenDepositDto (

    @Json(name = "status")
    val status: OpenDepositStatus? = null,

    @Json(name = "deposits")
    val deposits: kotlin.collections.List<OpenDepositItemDto>? = null

) {


}

