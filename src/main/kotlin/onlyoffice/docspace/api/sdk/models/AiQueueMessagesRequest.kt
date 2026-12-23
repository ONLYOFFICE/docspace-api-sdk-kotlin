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

import onlyoffice.docspace.api.sdk.models.AiQueueMessagesRequestMessagesInner

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 
 *
 * @param queueId The `queueId` of the running round's request: `send-with-stream`, `approve-tool-call` or `deny-tool-call`.
 * @param messages The messages queued since the round's request left, oldest first. Each is a user message with text or an attachment, at most 5 file and 5 image parts.
 */


data class AiQueueMessagesRequest (

    @Json(name = "queueId")
    val queueId: kotlin.String,

    @Json(name = "messages")
    val messages: kotlin.collections.List<AiQueueMessagesRequestMessagesInner>

) {


}

