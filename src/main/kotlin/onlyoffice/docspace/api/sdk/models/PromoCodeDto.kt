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

import onlyoffice.docspace.api.sdk.models.ApiDateTime
import onlyoffice.docspace.api.sdk.models.PromoCodeStatus

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The bonus a redeemed promo code credits to the portal.
 *
 * @param status Whether the bonus is on the bonus balance already or is credited later.
 * @param amount How much bonus money the code credits, in `currency`.
 * @param currency The three-letter ISO 4217 code of `amount`, in upper case.
 * @param expiresAt The moment the bonus expires; whatever is left of it can no longer be spent after that. It carries its own  offset. Null for a bonus that never expires.
 */


data class PromoCodeDto (

    @Json(name = "status")
    val status: PromoCodeStatus? = null,

    @Json(name = "amount")
    val amount: kotlin.Double? = null,

    @Json(name = "currency")
    val currency: kotlin.String? = null,

    @Json(name = "expiresAt")
    val expiresAt: ApiDateTime? = null

) {


}

