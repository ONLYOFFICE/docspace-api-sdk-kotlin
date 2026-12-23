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
import onlyoffice.docspace.api.sdk.models.OpenDepositStatus

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * One wallet top-up that is not finished yet: how much it is for, what the bank charges, and where the payer can see it.
 *
 * @param id The identifier of the top-up's invoice at the payment provider, for support and for reconciliation with the  bank statement.
 * @param status The state of this one top-up: `Processing` while the bank settles it, `ActionRequired` while it waits for the  payer.
 * @param amount The amount the top-up adds to the wallet, before tax, in `currency`. Show this amount to the payer rather than  `chargedAmount`.
 * @param currency The currency of `amount`, as an upper-case three-letter ISO 4217 code.
 * @param chargedAmount What the bank actually charges for the top-up, with tax, in `chargedCurrency`. It differs from `amount` for a  taxed or a SEPA payment, and is meant for reconciliation rather than for display.
 * @param chargedCurrency The currency of `chargedAmount`, as an upper-case three-letter ISO 4217 code. A SEPA transfer is charged in  `EUR` whatever `currency` is.
 * @param created When the top-up's invoice was created, as an ISO 8601 timestamp that carries its own offset: that of the  portal's time zone, written as `Z` for a portal in UTC.
 * @param url The provider's page of the invoice, where the payer can see the payment and, when `status` is `ActionRequired`,  finish it.
 */


data class OpenDepositItemDto (

    @Json(name = "id")
    val id: kotlin.String? = null,

    @Json(name = "status")
    val status: OpenDepositStatus? = null,

    @Json(name = "amount")
    val amount: kotlin.Double? = null,

    @Json(name = "currency")
    val currency: kotlin.String? = null,

    @Json(name = "chargedAmount")
    val chargedAmount: kotlin.Double? = null,

    @Json(name = "chargedCurrency")
    val chargedCurrency: kotlin.String? = null,

    @Json(name = "created")
    val created: ApiDateTime? = null,

    @Json(name = "url")
    val url: kotlin.String? = null

) {


}

