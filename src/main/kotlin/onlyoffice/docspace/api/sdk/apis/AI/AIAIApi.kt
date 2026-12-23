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


package onlyoffice.docspace.api.sdk.apis.AI

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.AiApproveToolCallRequest
import onlyoffice.docspace.api.sdk.models.AiErrorResponse
import onlyoffice.docspace.api.sdk.models.AiOpenAIStreamChunk
import onlyoffice.docspace.api.sdk.models.AiQueueMessages200Response
import onlyoffice.docspace.api.sdk.models.AiQueueMessagesRequest
import onlyoffice.docspace.api.sdk.models.AiRegenerateStreamRequest
import onlyoffice.docspace.api.sdk.models.AiSend409Response
import onlyoffice.docspace.api.sdk.models.AiSendCustomRequest
import onlyoffice.docspace.api.sdk.models.AiSendRequest
import onlyoffice.docspace.api.sdk.models.AiSendStreamBody
import onlyoffice.docspace.api.sdk.models.AiSendWithStream200Response
import onlyoffice.docspace.api.sdk.models.AiThreadMessageLike
import onlyoffice.docspace.api.sdk.models.AiToolCallData

interface AIAIApi {
    /**
     * POST api/2.0/ai/ai/approve-tool-call
     * Approve tool call
     * Resumes a chat round that a tool call has paused, and streams the continuation as newline-delimited `ChatEvent` objects. The result supplied in the request is persisted onto the assistant message that issued the call, so the tool is not executed here - the caller runs it and reports the outcome. The round continues against the augmented history and may pause again on a further tool call. Call `POST api/2.0/ai/ai/deny-tool-call` instead to refuse the call and let the model answer without it. The project context is applied again on resume: when `entityId` names an AI project, the project's own linked rooms replace `actionArgs.contextRooms` and `actionArgs.knowledgeRooms`, and its model replaces `profileId`. A `queueId` lets `POST api/2.0/ai/ai/queue-messages` hand the round messages the user writes while it runs; `queuedMessages` carries those queued before the request left, stored once every tool call of the answer has its result. A `queueId` that a running round of the caller still holds is refused with 409.
     * Responses:
     *  - 200: Newline-delimited stream of chat events — one JSON `ChatEvent` object per line.
     *  - 400: The body is not an object, `threadId` or `messageId` is missing or not a string, `idx` is missing or not an integer, `entityId`, `contextEntityId` or `profileId` is neither a string nor null (`<field> must be a string`), or `allowAlways` is not a boolean. Inside an AI project, a model the round would run on (the project's, else the portal's Chat binding) that no profile carries any more (removed, or restricted out of the catalogue) answers `unknown profileId: <id>` with `code: projectModelUnavailable`. `queueId` that is not a string of 1 to 64 letters, digits, `-` or `_`, and `queuedMessages` that is not an array of at most 20 messages, each with an `id` of that form and text or an attachment within the limit, are refused as well. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, the thread belongs to another member, or the room named by `entityId` is one the caller cannot open.
     *  - 404: The thread does not exist.
     *  - 409: `entityId` names an AI project with no model configured, or whose model cannot chat (`code: projectModelUnavailable`), or `queueId` names a reply of the caller that is still running (`a reply of this queueId is already running`).
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiApproveToolCall Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-approve-tool-call/
     *
     *
     * @param aiApproveToolCallRequest 
     * @return [AiSendWithStream200Response]
     */
    @POST("api/2.0/ai/ai/approve-tool-call")
    suspend fun aiApproveToolCall(@Body aiApproveToolCallRequest: AiApproveToolCallRequest): Response<AiSendWithStream200Response>

    /**
     * POST api/2.0/ai/ai/deny-tool-call
     * Deny tool call
     * Refuses the tool call a chat round is paused on and resumes it immediately, streaming the continuation as newline-delimited `ChatEvent` objects. The literal `User deny tool call` is persisted in place of the tool result, so the model sees an explicit refusal rather than a missing answer and may reply without the tool or ask for something else. Nothing is executed and no result is accepted from the caller. Use `POST api/2.0/ai/ai/approve-tool-call` to supply a result instead. The project context is applied again on resume: when `entityId` names an AI project, the project's own linked rooms replace `actionArgs.contextRooms` and `actionArgs.knowledgeRooms`, and its model replaces `profileId`. A `queueId` lets `POST api/2.0/ai/ai/queue-messages` hand the round messages the user writes while it runs; `queuedMessages` carries those queued before the request left, stored once every tool call of the answer has its result. A `queueId` that a running round of the caller still holds is refused with 409.
     * Responses:
     *  - 200: Newline-delimited stream of chat events — one JSON `ChatEvent` object per line.
     *  - 400: The body is not an object, `threadId` or `messageId` is missing or not a string, `idx` is missing or not an integer, or `entityId`, `contextEntityId` or `profileId` is neither a string nor null (`<field> must be a string`). Inside an AI project, a model the round would run on (the project's, else the portal's Chat binding) that no profile carries any more (removed, or restricted out of the catalogue) answers `unknown profileId: <id>` with `code: projectModelUnavailable`. `queueId` that is not a string of 1 to 64 letters, digits, `-` or `_`, and `queuedMessages` that is not an array of at most 20 messages, each with an `id` of that form and text or an attachment within the limit, are refused as well. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, the thread belongs to another member, or the room named by `entityId` is one the caller cannot open.
     *  - 404: The thread does not exist.
     *  - 409: `entityId` names an AI project with no model configured, or whose model cannot chat (`code: projectModelUnavailable`), or `queueId` names a reply of the caller that is still running (`a reply of this queueId is already running`).
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiDenyToolCall Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-deny-tool-call/
     *
     *
     * @param aiToolCallData 
     * @return [AiSendWithStream200Response]
     */
    @POST("api/2.0/ai/ai/deny-tool-call")
    suspend fun aiDenyToolCall(@Body aiToolCallData: AiToolCallData): Response<AiSendWithStream200Response>

    /**
     * POST api/2.0/ai/ai/queue-messages
     * Queue messages for a running reply
     * Hands messages the user wrote while a reply runs to the round of that reply. The round is the one whose request carried the same `queueId` - `POST api/2.0/ai/ai/send-with-stream`, `approve-tool-call` or `deny-tool-call` - sent by the same user, and it takes messages from the moment the service's checks of its request have passed until its response ends. Each message is a user message like the round's own `userMessage`, with text or an attachment, and carries a client `id`: a message whose `id` the round already holds - from the `queuedMessages` of its request, from an earlier call or from an earlier message of this call - is taken once. The round stores a message where it next reads its queue: right after its user message when a send has not got past that yet, else once every tool call of an answer has its result. Its stream then yields `user-message-stored` with that `id` as `clientMessageId`, and the model answers the message in the same reply. A round that reads no more - its answer ends without a tool call, pauses for approval or is stopped - ends without storing what it took, so a message with no such event is the caller's to send again, in a later round. The answer is 409 when no round of this `queueId` and caller is open - the round's request is still being checked, the round has ended, opened no queue, or took its last message more than an hour ago - and when taking the messages would give the round more than 50 messages or more than 512 KiB of JSON from this route (the `queuedMessages` of its request not counted), in which case none of them is taken.
     * Responses:
     *  - 200: The round took the messages. It stores each one where it next reads its queue, and none if its answer ends without a tool call, pauses for approval or is stopped before that.
     *  - 400: The body is not an object, `queueId` is missing or not a string of 1 to 64 letters, digits, `-` or `_`, `messages` is not a non-empty array of at most 20 messages, or a message has no `id` of that form, carries neither text nor an attachment, or carries more attachments than the limit allows. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, or the caller is a guest. Relayed from the DocSpace AI service.
     *  - 409: No round of this `queueId` and caller is open: its request is still being checked, it has ended, it opened no queue (an OpenAI-framed round, for instance), or its queue ran out an hour after it opened or last took a message. Or taking the messages would give the round more than 50 messages or more than 512 KiB from this route; none of them is taken then.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The DocSpace AI service answered the access check with a body this service cannot read.
     *  - 503: The DocSpace AI service is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiQueueMessages Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-queue-messages/
     *
     *
     * @param aiQueueMessagesRequest The `queueId` the round's request carried, and the messages queued since that request left, oldest first, each with its client `id`.
     * @return [AiQueueMessages200Response]
     */
    @POST("api/2.0/ai/ai/queue-messages")
    suspend fun aiQueueMessages(@Body aiQueueMessagesRequest: AiQueueMessagesRequest): Response<AiQueueMessages200Response>

    /**
     * POST api/2.0/ai/ai/regenerate-stream
     * Regenerate stream
     * Re-rolls the last assistant reply of an existing thread: the previous reply and any tool-call hops after the last user message are replaced, and a fresh reply is streamed as newline-delimited `ChatEvent` objects against the unchanged prompt. The thread has to exist already, `threadId` is required, and no title is generated. A finished previous reply is kept as an earlier version in the new reply's `metadata.custom.replyVersions`, so the user can switch back to it; only the active version is the message's content and the history the model gets next. Unlike `send-with-stream` the profile is not verified before the stream opens, so an unusable model surfaces as an error frame inside the 200 rather than as a 4xx. The skills of the Instructions rooms in `actionArgs.contextRooms` are read again for the round, so the list only has to name the rooms; when `entityId` names an AI project, the project's own linked rooms replace `actionArgs.contextRooms` and `actionArgs.knowledgeRooms`, and its model replaces `profileId`.
     * Responses:
     *  - 200: Newline-delimited stream of chat events — one JSON `ChatEvent` object per line.
     *  - 400: The body is not an object, `threadId` is missing or not a string (`threadId is required and must be a string`), or `entityId`, `contextEntityId` or `profileId` is neither a string nor null (`<field> must be a string`). Inside an AI project, a model the round would run on (the project's, else the portal's Chat binding) that no profile carries any more (removed, or restricted out of the catalogue) answers `unknown profileId: <id>` with `code: projectModelUnavailable`. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, the thread belongs to another member, or the room named by `entityId` is one the caller cannot open.
     *  - 404: The thread does not exist.
     *  - 409: `entityId` names an AI project with no model configured, or whose model cannot chat (`code: projectModelUnavailable`).
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiRegenerateStream Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-regenerate-stream/
     *
     *
     * @param aiRegenerateStreamRequest 
     * @return [AiSendWithStream200Response]
     */
    @POST("api/2.0/ai/ai/regenerate-stream")
    suspend fun aiRegenerateStream(@Body aiRegenerateStreamRequest: AiRegenerateStreamRequest): Response<AiSendWithStream200Response>

    /**
     * POST api/2.0/ai/ai/send
     * Run an AI action
     * Runs one AI action and returns the whole answer as a single JSON document. The model is the profile bound to `actionType`, falling back to the `Default` assignment slot, so this operation accepts no `profileId` of its own. `actionType` has to be a known action and `userMessage` has to carry text or an attachment, or the call answers 400 before anything runs. Nothing is persisted - no thread is opened, no message is stored and no title is generated - which makes it the one to use for a stand-alone completion rather than for a conversation. `contextEntityId` is the folder or room the caller is in and sets the location of the round; `entityId` is the AI project the chat runs in, and is omitted outside a project. For a conversation that keeps its history, use `POST api/2.0/ai/ai/send-with-stream` instead. The skills of the Instructions rooms in `actionArgs.contextRooms` are read again for the round, so the list only has to name the rooms; when `entityId` names an AI project, the project's own linked rooms replace `actionArgs.contextRooms` and `actionArgs.knowledgeRooms`, and its model replaces `profileId`.
     * Responses:
     *  - 200: The assistant's reply as one message. Nothing was persisted.
     *  - 400: `actionType` is missing or unknown, `userMessage` carries neither text nor an attachment, or `entityId` or `contextEntityId` is neither a string nor null (`<field> must be a string`). Inside an AI project, a model the round would run on (the project's, else the portal's Chat binding) that no profile carries any more (removed, or restricted out of the catalogue) answers `unknown profileId: <id>` with `code: projectModelUnavailable`. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 409: `entityId` names an AI project with no model configured, or whose model cannot chat (`code: projectModelUnavailable`).
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSend Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-send/
     *
     *
     * @param aiSendRequest 
     * @return [AiThreadMessageLike]
     */
    @POST("api/2.0/ai/ai/send")
    suspend fun aiSend(@Body aiSendRequest: AiSendRequest): Response<AiThreadMessageLike>

    /**
     * POST api/2.0/ai/ai/send-custom
     * Send custom
     * Runs a free-form one-turn call against a system prompt supplied in the request, with no thread, no history and nothing persisted. The model is the explicit `profileId`, which has to name an existing profile, or the `Default` assignment slot when none is sent. `systemPrompt` is required and `userMessage` has to carry text or an attachment, or the call answers 400 before anything runs. The shape of the answer depends on the body rather than on the route: with `isStream: true` it arrives as a newline-delimited stream of chat events, and without it as a single JSON document, so a client has to handle both; `isStream` has to be a real boolean when sent, a string is refused. With no thread there is no scope either: the entry the round is attributed to is `actionArgs.entityId`, which only this operation reads. Use `POST api/2.0/ai/ai/send` when the prompt should come from the portal's own action configuration instead of from the caller.
     * Responses:
     *  - 200: The assistant's reply as one message, or a newline-delimited stream of chat events when `isStream` was set. Nothing was persisted.
     *  - 400: `systemPrompt` is missing or empty, `userMessage` carries neither text nor an attachment, `isStream` is not a boolean, `profileId` is neither a string nor null (`profileId must be a string`), or `profileId` names no AI profile. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 402: The portal has no paid AI quota left, so the profile bound to this action cannot be dispatched. `error` is a fixed English sentence: `The AI Tools service is not paid for the current portal`.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSendCustom Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-send-custom/
     *
     *
     * @param aiSendCustomRequest 
     * @return [AiThreadMessageLike]
     */
    @POST("api/2.0/ai/ai/send-custom")
    suspend fun aiSendCustom(@Body aiSendCustomRequest: AiSendCustomRequest): Response<AiThreadMessageLike>

    /**
     * POST api/2.0/ai/ai/send-with-stream
     * Send with stream
     * Runs one chat round and streams it back as newline-delimited `ChatEvent` objects. Omitting `threadId` opens a new thread, which requires that `entityId`, when sent, names an AI project the caller can chat in, and that a profile resolves; the user message and the reply are persisted either way, and a new thread also gets a generated title. `contextEntityId` is the folder or room the caller is in: it is the location the prompt describes and the folder a generated file is saved into (My documents when there is none); inside a project it is omitted and the project's folder context takes its place. The model is settled in a fixed order - the project's model inside a project overrides everything, then the explicit `profileId`, then the one stored on the thread, then the `Chat` assignment - and the effective profile is checked before the stream opens, so an unknown one fails with 400 rather than as an error buried in a 200. A tool call pauses the round and ends the stream; resume it with `POST api/2.0/ai/ai/approve-tool-call` or `POST api/2.0/ai/ai/deny-tool-call`. The skills of the Instructions rooms in `actionArgs.contextRooms` are read again for the round, so the list only has to name the rooms; when `entityId` names an AI project, the project's own linked rooms replace `actionArgs.contextRooms` and `actionArgs.knowledgeRooms`, and its model replaces `profileId`. A `queueId` lets `POST api/2.0/ai/ai/queue-messages` hand the round messages the user writes while it runs; `queuedMessages` carries those queued before the request left, stored right after the round's user message. A `queueId` that a running round of the caller still holds is refused with 409.
     * Responses:
     *  - 200: Newline-delimited stream of chat events — one JSON `ChatEvent` object per line.
     *  - 400: The prompt is empty, more attachments were sent than the limit allows, no AI profile could be resolved for the requested action, or `threadId`, `entityId`, `contextEntityId` or `profileId` is neither a string nor null (`<field> must be a string`). Inside an AI project, a model the round would run on (the project's, else the portal's Chat binding) that no profile carries any more (removed, or restricted out of the catalogue) answers `unknown profileId: <id>` with `code: projectModelUnavailable`. `queueId` that is not a string of 1 to 64 letters, digits, `-` or `_`, and `queuedMessages` that is not an array of at most 20 messages, each with an `id` of that form and text or an attachment within the limit, are refused as well. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 402: The portal has no paid AI quota left, so the profile bound to this action cannot be dispatched. `error` is a fixed English sentence: `The AI Tools service is not paid for the current portal`.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 404: The `entityId` names a room the caller cannot open, no live profile is bound to it, or `threadId` names no thread of the caller.
     *  - 409: `entityId` names an AI project with no model configured, or whose model cannot chat (`code: projectModelUnavailable`), or `queueId` names a reply of the caller that is still running (`a reply of this queueId is already running`).
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSendWithStream Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-send-with-stream/
     *
     *
     * @param aiSendStreamBody 
     * @return [AiSendWithStream200Response]
     */
    @POST("api/2.0/ai/ai/send-with-stream")
    suspend fun aiSendWithStream(@Body aiSendStreamBody: AiSendStreamBody): Response<AiSendWithStream200Response>

    /**
     * POST api/2.0/ai/ai/send-with-stream-openai
     * Stream a chat in OpenAI format
     * The same chat round as `send-with-stream`, re-encoded as a server-sent-events stream of OpenAI `chat.completion.chunk` objects terminated by a `[DONE]` sentinel. Thread handling, persistence, title generation and the checks made before the stream opens are identical - an empty user message, more attachments than the per-kind cap and a new thread that cannot be created are refused the same way - and a tool call ends the stream with `finish_reason: tool_calls` instead of a pause event - resume it through the same approve and deny operations. Choose this route only for a client that already speaks the OpenAI wire format; `POST api/2.0/ai/ai/send-with-stream` is the native one. The skills of the Instructions rooms in `actionArgs.contextRooms` are read again for the round, so the list only has to name the rooms; when `entityId` names an AI project, the project's own linked rooms replace `actionArgs.contextRooms` and `actionArgs.knowledgeRooms`, and its model replaces `profileId`. `queuedMessages` carries the messages the user queued before the request left, stored right after the round's user message. A malformed `queuedMessages` or `queueId` is refused as on `send-with-stream`, but no `queueId` opens a live queue here: the stream reports no stored user message, so a caller could not tell which queued message the round took.
     * Responses:
     *  - 200: Server-sent events stream of OpenAI `chat.completion.chunk` objects, terminated by a `[DONE]` sentinel.
     *  - 400: The prompt is empty, more attachments were sent than the limit allows, `profileId` names no AI profile, or `threadId`, `entityId`, `contextEntityId` or `profileId` is neither a string nor null (`<field> must be a string`). Inside an AI project, a model the round would run on (the project's, else the portal's Chat binding) that no profile carries any more (removed, or restricted out of the catalogue) answers `unknown profileId: <id>` with `code: projectModelUnavailable`. A `queueId` that is not a string of 1 to 64 letters, digits, `-` or `_`, and `queuedMessages` that is not an array of at most 20 messages, each with an `id` of that form and text or an attachment within the limit, are refused as well. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 402: The portal has no paid AI quota left, so the profile bound to this action cannot be dispatched. `error` is a fixed English sentence: `The AI Tools service is not paid for the current portal`.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 404: The `entityId` names a room the caller cannot open, no live profile is bound to it, or `threadId` names no thread of the caller.
     *  - 409: `entityId` names an AI project with no model configured, or whose model cannot chat (`code: projectModelUnavailable`).
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiSendWithStreamOpenAI Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-send-with-stream-open-ai/
     *
     *
     * @param aiSendStreamBody 
     * @return [AiOpenAIStreamChunk]
     */
    @POST("api/2.0/ai/ai/send-with-stream-openai")
    suspend fun aiSendWithStreamOpenAI(@Body aiSendStreamBody: AiSendStreamBody): Response<AiOpenAIStreamChunk>

}
