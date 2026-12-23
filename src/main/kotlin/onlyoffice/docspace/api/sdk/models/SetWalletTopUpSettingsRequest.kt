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
 * The part of the automatic top-up settings a payer chooses. The low-balance warning state is kept by the portal  itself and cannot be set here.
 *
 * @param enabled Whether the payment method on file is charged automatically when the wallet balance runs low.
 * @param minBalance The balance below which a top-up is charged, in `currency`.
 * @param upToBalance The balance a top-up brings the wallet up to, in `currency`.
 * @param currency The three-letter ISO 4217 code both amounts are expressed in: a `currency` of `subAccounts` in  `GET api/2.0/portal/payment/customer/balance`, in the same letter case.
 * @param lowBalanceThreshold Accepted for compatibility with earlier clients and not read: the server keeps its own value.
 * @param lowBalanceNotified Accepted for compatibility with earlier clients and not read: the server keeps its own value.
 * @param lastModified Accepted for compatibility with earlier clients and not read: the server keeps its own value.
 */


data class SetWalletTopUpSettingsRequest (

    @Json(name = "enabled")
    val enabled: kotlin.Boolean? = null,

    @Json(name = "minBalance")
    val minBalance: kotlin.Int? = null,

    @Json(name = "upToBalance")
    val upToBalance: kotlin.Int? = null,

    @Json(name = "currency")
    val currency: kotlin.String? = null,

    @Json(name = "lowBalanceThreshold")
    val lowBalanceThreshold: kotlin.Int? = null,

    @Json(name = "lowBalanceNotified")
    val lowBalanceNotified: kotlin.Boolean? = null,

    @Json(name = "lastModified")
    val lastModified: java.time.OffsetDateTime? = null

) {


}

