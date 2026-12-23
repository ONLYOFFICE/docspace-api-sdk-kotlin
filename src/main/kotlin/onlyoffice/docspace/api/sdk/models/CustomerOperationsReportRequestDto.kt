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

import onlyoffice.docspace.api.sdk.models.OperationOrderType
import onlyoffice.docspace.api.sdk.models.OperationStatus
import onlyoffice.docspace.api.sdk.models.OperationType

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The filters that select which wallet movements are reported: the services, the period, the participant, the  direction and the outcome of the movement, and the ordering.
 *
 * @param serviceName The wallet services whose movements are kept, named the way the billing catalogue names them - `backup`,  `ai-tools`, `ai-search`, `disk-storage`, `docscloud`. Take the values from the `serviceName` field of  `GET api/2.0/portal/payment/walletservices`; the match ignores case, a name this installation does not sell  fails the call with 404, and an omitted list keeps every service. A bare string is accepted in place of an  array for backward compatibility.
 * @param startDate The beginning of the reported period, inclusive. Read in the portal time zone rather than in UTC, so a  movement at the edge of the period falls where the portal sees it; defaults to the portal creation date.
 * @param endDate The end of the reported period, inclusive. Read in the portal time zone rather than in UTC, and defaults to  the moment the call is made.
 * @param participantName The participant whose movements are kept - the account the accounting service records as the cause of a  movement. A movement caused by a portal user carries that user ID here, and one caused by the portal itself  carries the customer name; surrounding whitespace is trimmed, and an omitted value keeps every participant.
 * @param credit Whether movements that add money to the wallet - top-ups, bonus credits and corrections in the portal's  favour - are kept. Both directions are reported when neither this nor `debit` is given.
 * @param debit Whether movements that take money out of the wallet - the charges of the wallet services, expired bonuses and  refunds of wallet money to the customer - are kept. Both directions are reported when neither this nor  `credit` is given.
 * @param type The kind of movement to keep, which says what caused the money to move rather than how it ended. Every kind  is reported when it is omitted.
 * @param status The outcome to keep. A movement that is still being settled is reported as pending and may change later,  while the other outcomes are final; every outcome is reported when this is omitted.
 * @param orderBy The name of the field the movements are sorted by, spelled as the accounting service names it, such as  `StartDate` or `ServiceName`. Surrounding whitespace is trimmed, and the accounting service applies its own  ordering when this is omitted.
 * @param orderType The direction the field named in `orderBy` is sorted in. Newest or largest first is what the accounting  service does by default, so leaving this out sorts the same way as asking for descending explicitly.
 */


data class CustomerOperationsReportRequestDto (

    @Json(name = "serviceName")
    val serviceName: kotlin.collections.List<kotlin.String>? = null,

    @Json(name = "startDate")
    val startDate: java.time.OffsetDateTime? = null,

    @Json(name = "endDate")
    val endDate: java.time.OffsetDateTime? = null,

    @Json(name = "participantName")
    val participantName: kotlin.String? = null,

    @Json(name = "credit")
    val credit: kotlin.Boolean? = null,

    @Json(name = "debit")
    val debit: kotlin.Boolean? = null,

    @Json(name = "type")
    val type: OperationType? = null,

    @Json(name = "status")
    val status: OperationStatus? = null,

    @Json(name = "orderBy")
    val orderBy: kotlin.String? = null,

    @Json(name = "orderType")
    val orderType: OperationOrderType? = null

) {


}

