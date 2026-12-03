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
 * The part of an amount - of one wallet movement, or of a service's usage total - that fell on one sub-account of the  portal: the money paid into the wallet, or the bonuses.
 *
 * @param subAccount The sub-account the part fell on, by its number in the accounting service. To tell bonuses from the money paid  into the wallet, read `isBonus` rather than comparing this number.
 * @param isBonus Whether the part fell on the bonuses credited to the portal; `false` means it fell on the money paid into the  wallet.
 * @param amount The part of the amount on that sub-account, in the `currency` of the movement or of the usage total it belongs  to. Always zero or more. On a movement, its `credit` and `debit` tell whether the money came in or went out. A  usage total is always money spent.
 */


data class OperationSourceDto (

    @Json(name = "subAccount")
    val subAccount: kotlin.Int? = null,

    @Json(name = "isBonus")
    val isBonus: kotlin.Boolean? = null,

    @Json(name = "amount")
    val amount: kotlin.Double? = null

) {


}

