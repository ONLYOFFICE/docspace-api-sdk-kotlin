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

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * One bonus credit of the portal not spent in full: how much was credited, how much is left, and until when.
 *
 * @param operationId The ID of the accounting operation that credited the bonus; it tells apart two credits of the same amount and  date.
 * @param amount The amount credited, in `currency`. It does not fall as the bonus is spent; `remaining` does.
 * @param remaining The part of `amount` that is left to spend, in `currency`.
 * @param currency The three-character ISO 4217 currency symbol of `amount` and `remaining`.
 * @param date The date and time the bonus was credited. It carries its own offset.
 * @param expiresAt The date and time after which whatever is left of the bonus can no longer be spent. It carries its own offset.  Null for a bonus that never expires.
 */


data class GoodwillLotDto (

    @Json(name = "operationId")
    val operationId: kotlin.Long? = null,

    @Json(name = "amount")
    val amount: kotlin.Double? = null,

    @Json(name = "remaining")
    val remaining: kotlin.Double? = null,

    @Json(name = "currency")
    val currency: kotlin.String? = null,

    @Json(name = "date")
    val date: ApiDateTime? = null,

    @Json(name = "expiresAt")
    val expiresAt: ApiDateTime? = null

) {


}

