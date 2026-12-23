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

import onlyoffice.docspace.api.sdk.models.AiActionArgs
import onlyoffice.docspace.api.sdk.models.AiThreadMessageLike

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 
 *
 * @param result 
 * @param threadId Thread the assistant message belongs to.
 * @param messageId Storage id of the assistant message holding the tool call.
 * @param idx Index of the tool-call content part inside `message.content`.
 * @param allowAlways Persist auto-approve for this tool's name.
 * @param message A copy of the assistant message as it was when the tool call surfaced. Optional and ignored: the round resumes from the stored message. Leave it out - a long conversation's copy can push the body past the size limit.
 * @param actionArgs Per-request options of the round: extra tools, reasoning, a prompt override and the connected context.
 * @param entityId Optional entity (room) scope for profile resolution.
 * @param contextEntityId The folder or room the user is in. Tools run against it and the model is told it is the user's location; falls back to `entityId` when omitted.
 * @param profileId Session-level profile override for this request only.
 * @param queuedMessages The messages the user queued while the reply ran, as they stood when this request left, oldest first. Each is a user message with a client `id` of 1 to 64 letters, digits, `-` or `_`, and text or an attachment within the limit. The round stores them once every tool call of the answer has its result.
 * @param queueId Names the round for `POST api/2.0/ai/ai/queue-messages`, which hands it the messages the user queues while it runs. One that a running round of the caller still holds is refused with 409.
 */


data class AiApproveToolCallRequest (

    @Json(name = "result")
    val result: kotlin.Any?,

    @Json(name = "threadId")
    val threadId: kotlin.String,

    @Json(name = "messageId")
    val messageId: kotlin.String,

    @Json(name = "idx")
    val idx: java.math.BigDecimal,

    @Json(name = "allowAlways")
    val allowAlways: kotlin.Boolean? = null,

    @Json(name = "message")
    val message: AiThreadMessageLike? = null,

    @Json(name = "actionArgs")
    val actionArgs: AiActionArgs? = null,

    @Json(name = "entityId")
    val entityId: kotlin.String? = null,

    @Json(name = "contextEntityId")
    val contextEntityId: kotlin.String? = null,

    @Json(name = "profileId")
    val profileId: kotlin.String? = null,

    @Json(name = "queuedMessages")
    val queuedMessages: kotlin.collections.List<AiThreadMessageLike>? = null,

    @Json(name = "queueId")
    val queueId: kotlin.String? = null

) {


}

