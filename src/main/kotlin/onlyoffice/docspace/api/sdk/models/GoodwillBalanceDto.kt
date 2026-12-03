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

import onlyoffice.docspace.api.sdk.models.GoodwillLotDto
import onlyoffice.docspace.api.sdk.models.SubAccountDto
import onlyoffice.docspace.api.sdk.models.TransactionInfoDto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The bonus balance of the portal - the bonus money credited to it, which the accounting service holds on a goodwill  account of its own rather than on the wallet - with the bonus credits not spent in full. The amount of a  sub-account may still include a credit that has ended, until the accounting service writes it off.
 *
 * @param accountNumber The account number.
 * @param subAccountNumber The sub-account number.
 * @param accountName The account name.
 * @param accountCurrency The account currency.
 * @param subAccounts A list of sub-accounts.
 * @param lastCredit The most recent credit transaction applied to the account.
 * @param lots The bonus credits not spent in full, in the order they are spent. A credit may stay here after its `expiresAt`  until the accounting service writes it off, and is no longer spent then. An empty list means no bonus is left;  null means the accounting service sent no list of credits, and only the sub-account amounts are known.
 */


data class GoodwillBalanceDto (

    @Json(name = "accountNumber")
    val accountNumber: kotlin.Int? = null,

    @Json(name = "subAccountNumber")
    val subAccountNumber: kotlin.Int? = null,

    @Json(name = "accountName")
    val accountName: kotlin.String? = null,

    @Json(name = "accountCurrency")
    val accountCurrency: kotlin.String? = null,

    @Json(name = "subAccounts")
    val subAccounts: kotlin.collections.List<SubAccountDto>? = null,

    @Json(name = "lastCredit")
    val lastCredit: TransactionInfoDto? = null,

    @Json(name = "lots")
    val lots: kotlin.collections.List<GoodwillLotDto>? = null

) {


}

