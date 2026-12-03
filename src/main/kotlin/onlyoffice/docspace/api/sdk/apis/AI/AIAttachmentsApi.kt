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

import onlyoffice.docspace.api.sdk.models.AiAttachment
import onlyoffice.docspace.api.sdk.models.AiAttachmentsLinkToMessageRequest
import onlyoffice.docspace.api.sdk.models.AiAttachmentsSaveFileRequest
import onlyoffice.docspace.api.sdk.models.AiAttachmentsSaveFilesManyRequest
import onlyoffice.docspace.api.sdk.models.AiErrorResponse
import onlyoffice.docspace.api.sdk.models.AiSuccessResponse
import onlyoffice.docspace.api.sdk.models.AiSuggestedQuestionsResult

interface AIAttachmentsApi {
    /**
     * DELETE api/2.0/ai/attachments/delete
     * Delete one attachment
     * Hands one of the caller's own drafts to the background cleanup, which removes it at its next pass (every 15 minutes by default); until then the draft can still be read and linked to a message. When the draft was made from a file uploaded or copied into an AI project and not sent yet, that file is deleted immediately, past the trash, and its size is returned to the project; if that fails, the background pass deletes it. An attachment already bound to a message is left as it is, and so is a file outside a project. The ID has to be present; its form is not validated here, so a malformed one surfaces as an error relayed from storage, and an ID that does not exist or belongs to another user answers success without changing anything. Once the pass has run, the deletion cannot be undone.
     * Responses:
     *  - 200: Confirms the request was accepted, whether or not a draft was handed to the cleanup.
     *  - 400: The attachment ID is missing. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiAttachmentsDelete Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-delete/
     *
     *
     * @param aiAttachmentsDeleteRequest The ID of the attachment to delete, as a bare JSON string.
     * @return [AiSuccessResponse]
     */
    @HTTP(method = "DELETE", path = "api/2.0/ai/attachments/delete", hasBody = true)
    suspend fun aiAttachmentsDelete(@Body aiAttachmentsDeleteRequest: kotlin.String): Response<AiSuccessResponse>

    /**
     * DELETE api/2.0/ai/attachments/delete-many
     * Delete many
     * Hands several of the caller's own drafts to the background cleanup in one round trip; the cleanup removes them at its next pass (every 15 minutes by default), and until then they can still be read and linked to a message. The file of a draft made from a file uploaded or copied into an AI project and not sent yet is deleted immediately, past the trash, and its size is returned to the project; if that fails, the background pass deletes it. Attachments already bound to a message are left as they are, and so are files outside a project. `ids` is optional and an absent value is treated as an empty list, so a malformed request quietly changes nothing instead of failing. IDs that do not exist or belong to another user are skipped without being reported, so the answer confirms only that the call was accepted. Once the pass has run, the deletions cannot be undone.
     * Responses:
     *  - 200: Confirms the request was accepted, whether or not any draft was handed to the cleanup.
     *  - 400: The body is not a list of attachment IDs, or names more than 100 attachments. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiAttachmentsDeleteMany Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-delete-many/
     *
     *
     * @param aiAttachmentsDeleteManyRequest The IDs of the attachments to delete, as a bare JSON array of strings.
     * @return [AiSuccessResponse]
     */
    @HTTP(method = "DELETE", path = "api/2.0/ai/attachments/delete-many", hasBody = true)
    suspend fun aiAttachmentsDeleteMany(@Body aiAttachmentsDeleteManyRequest: kotlin.collections.List<kotlin.String>): Response<AiSuccessResponse>

    /**
     * POST api/2.0/ai/attachments/get
     * Get one attachment
     * Returns one attachment by its ID, whether it is still a draft or already bound to a message. The ID is required and has to be a non-empty string. An ID that no longer exists is not reported as 404: the answer is a null body with status 200, so treat a missing payload as no such attachment. Use `POST api/2.0/ai/attachments/get-many` to read several at once.
     * Responses:
     *  - 200: The attachment, or a null body when no attachment has that ID.
     *  - 400: The attachment ID is missing. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiAttachmentsGet Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-get/
     *
     *
     * @param aiAttachmentsGetRequest The ID of the attachment to read, as a bare JSON string.
     * @return [AiAttachment]
     */
    @POST("api/2.0/ai/attachments/get")
    suspend fun aiAttachmentsGet(@Body aiAttachmentsGetRequest: kotlin.String): Response<AiAttachment>

    /**
     * POST api/2.0/ai/attachments/get-many
     * Get many
     * Returns several attachments in one call, aligned by position with the `ids` that were sent, so the answer can be zipped straight onto the request. An ID that no longer exists leaves its slot empty rather than shortening the list, which is how a caller tells which of them are gone. `ids` has to be present and non-empty - an empty batch is rejected rather than answered with an empty list - and names at most 100 attachments. Nothing is changed by the call.
     * Responses:
     *  - 200: The attachments, aligned by position with the IDs that were sent. A missing one leaves its slot empty.
     *  - 400: The list of attachment IDs is malformed or names more than 100 attachments. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiAttachmentsGetMany Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-get-many/
     *
     *
     * @param aiAttachmentsGetManyRequest The IDs of the attachments to read, as a bare JSON array of strings. The answer is aligned with this array by position.
     * @return [kotlin.collections.List<AiAttachment?>]
     */
    @POST("api/2.0/ai/attachments/get-many")
    suspend fun aiAttachmentsGetMany(@Body aiAttachmentsGetManyRequest: kotlin.collections.List<kotlin.String>): Response<kotlin.collections.List<AiAttachment?>>

    /**
     * POST api/2.0/ai/attachments/suggested-questions
     * Get suggested questions
     * Returns the starter questions proposed for a form attached to a chat. The body is the attachment ID itself, as a bare JSON string. The questions are generated by the model of the `FormAnalysis` slot, or of the `Default` slot when that one is empty. The first call answers `status: pending` with no questions and starts the generation in the background; once it succeeds the questions are stored, pushed over the socket as the `form-suggested-questions` event to the room `{tenant}-form-analysis-{attachmentId}`, and every later call answers `status: ready` with up to four questions, each with the prompt sent when the user picks it. `status: unavailable` means the attachment is not a form that can be analysed, and asking again does not change it. A generation that finds no model, fails, or returns no usable question stores nothing, so the next call answers `pending` again and starts a new generation - a model call each time, and with no model configured the answer stays `pending` for good. Wait for the socket event rather than polling, and give up after a timeout.
     * Responses:
     *  - 200: The form's starter questions when they are ready; otherwise the status says whether they are still being generated or will never come.
     *  - 400: The attachment ID is missing. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiAttachmentsGetSuggestedQuestions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-get-suggested-questions/
     *
     *
     * @param aiAttachmentsGetSuggestedQuestionsRequest The ID of the attachment the form was attached under, as a bare JSON string. `{ id: ... }` is accepted as well.
     * @return [AiSuggestedQuestionsResult]
     */
    @POST("api/2.0/ai/attachments/suggested-questions")
    suspend fun aiAttachmentsGetSuggestedQuestions(@Body aiAttachmentsGetSuggestedQuestionsRequest: kotlin.String): Response<AiSuggestedQuestionsResult>

    /**
     * POST api/2.0/ai/attachments/link-to-message
     * Link to message
     * Binds draft attachments to the chat message that owns them, after that message has been persisted, so that deleting the message removes them too. All three of `ids`, `messageId` and `threadId` are required, `ids` names at most 100 attachments, and the references are verified rather than trusted: an unknown message answers 404, a message that belongs to a different thread answers 400, and attachments that no longer exist answer 404 naming each missing ID. That verification exists because the underlying binding call skips unknown IDs silently, which used to report success for a link that had not happened. Drafts stay unbound until this succeeds.
     * Responses:
     *  - 200: Confirms the attachments are now bound to the message.
     *  - 400: The attachment or message reference is malformed, or `ids` names more than 100 attachments. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 404: The message or the attachment does not exist.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiAttachmentsLinkToMessage Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-link-to-message/
     *
     *
     * @param aiAttachmentsLinkToMessageRequest 
     * @return [AiSuccessResponse]
     */
    @POST("api/2.0/ai/attachments/link-to-message")
    suspend fun aiAttachmentsLinkToMessage(@Body aiAttachmentsLinkToMessageRequest: AiAttachmentsLinkToMessageRequest): Response<AiSuccessResponse>

    /**
     * POST api/2.0/ai/attachments/save-file
     * Save file
     * Stores one file attachment as a draft and returns it, so its ID can be attached to a message later. `input` carries the host `path` - the DocSpace entry ID the AI backend resolves server-side - the text `content` already extracted from that file, the ONLYOFFICE numeric file `type`, and optionally a `title`; the text is what the model reads, so this operation does not open the file itself. Archives are refused outright, whatever their declared name says. Drafts are not bound to a conversation until `POST api/2.0/ai/attachments/link-to-message` is called, so an unlinked draft outlives the round that created it.
     * Responses:
     *  - 200: The stored draft, whose ID links it to a message later.
     *  - 400: The attachment payload is malformed, or `input.path` is missing or empty. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 404: `input.path` names an entry that does not exist or that the caller cannot read.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiAttachmentsSaveFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-save-file/
     *
     *
     * @param aiAttachmentsSaveFileRequest 
     * @return [AiAttachment]
     */
    @POST("api/2.0/ai/attachments/save-file")
    suspend fun aiAttachmentsSaveFile(@Body aiAttachmentsSaveFileRequest: AiAttachmentsSaveFileRequest): Response<AiAttachment>

    /**
     * POST api/2.0/ai/attachments/save-files-many
     * Save files many
     * Stores several file attachments as drafts in one round trip and returns them in the order they were sent. Each entry is validated exactly as the single-file operation validates its `input`, and the first bad one rejects the whole batch with its index named in the message - nothing is stored. `inputs` has to be present and an array: an absent or null value is a malformed request rather than an empty batch, and only an explicit empty array means no files. A batch names at most 100 files. Follow up with `POST api/2.0/ai/attachments/link-to-message` to bind the drafts to a message.
     * Responses:
     *  - 200: The stored drafts, in the order they were sent.
     *  - 400: `inputs` is not an array, names more than 100 files, or one of its entries is malformed. A body that is not valid JSON is refused with 400 as well.
     *  - 401: Missing `asc_auth_key` cookie or `Authorization` header.
     *  - 403: AI is disabled for this portal, the caller is a guest, or the room named by `entityId` is one the caller cannot open. Relayed from the DocSpace AI service or the Files API.
     *  - 404: One of the entries does not exist or the caller cannot read it.
     *  - 413: The request body is larger than 100 KB, the JSON parser's limit on this route.
     *  - 500: Unhandled failure. The reason is logged server-side and never echoed back.
     *  - 502: The AI provider could not be reached or answered with a failure of its own, or a DocSpace service answered with a body this service cannot read.
     *  - 503: The DocSpace AI service or the Files API is unavailable; its status is relayed as it came.
     *
     * REST API Reference for aiAttachmentsSaveFilesMany Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-attachments-save-files-many/
     *
     *
     * @param aiAttachmentsSaveFilesManyRequest 
     * @return [kotlin.collections.List<AiAttachment>]
     */
    @POST("api/2.0/ai/attachments/save-files-many")
    suspend fun aiAttachmentsSaveFilesMany(@Body aiAttachmentsSaveFilesManyRequest: AiAttachmentsSaveFilesManyRequest): Response<kotlin.collections.List<AiAttachment>>

}
