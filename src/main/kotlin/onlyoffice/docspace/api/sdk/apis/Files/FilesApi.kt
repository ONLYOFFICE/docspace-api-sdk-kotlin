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


package onlyoffice.docspace.api.sdk.apis.Files

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.AccessRequestKeyDto
import onlyoffice.docspace.api.sdk.models.BaseBatchRequestDto
import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.ChangeHistoryRequest
import onlyoffice.docspace.api.sdk.models.CheckFillFormDraftRequest
import onlyoffice.docspace.api.sdk.models.ChunkedUploadSessionResultWrapper
import onlyoffice.docspace.api.sdk.models.ConfigurationWrapper
import onlyoffice.docspace.api.sdk.models.CopyAsRequest
import onlyoffice.docspace.api.sdk.models.CreateFileRequest
import onlyoffice.docspace.api.sdk.models.CreateTextOrHtmlFileRequest
import onlyoffice.docspace.api.sdk.models.CustomFilterRequest
import onlyoffice.docspace.api.sdk.models.DeleteFileRequest
import onlyoffice.docspace.api.sdk.models.DocumentBuilderTaskWrapper
import onlyoffice.docspace.api.sdk.models.EditHistoryArrayWrapper
import onlyoffice.docspace.api.sdk.models.EditHistoryDataWrapper
import onlyoffice.docspace.api.sdk.models.EditorType
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.FileArrayWrapper
import onlyoffice.docspace.api.sdk.models.FileEncryptionInfoWrapper
import onlyoffice.docspace.api.sdk.models.FileEntryArrayWrapper
import onlyoffice.docspace.api.sdk.models.FileEntryBaseWrapper
import onlyoffice.docspace.api.sdk.models.FileKeysWrittenWrapper
import onlyoffice.docspace.api.sdk.models.FileLinkRequest
import onlyoffice.docspace.api.sdk.models.FileLinkWrapper
import onlyoffice.docspace.api.sdk.models.FileOperationArrayWrapper
import onlyoffice.docspace.api.sdk.models.FileReferenceWrapper
import onlyoffice.docspace.api.sdk.models.FileShareArrayWrapper
import onlyoffice.docspace.api.sdk.models.FileShareWrapper
import onlyoffice.docspace.api.sdk.models.FileWrapper
import onlyoffice.docspace.api.sdk.models.FillingFormResultWrapper
import onlyoffice.docspace.api.sdk.models.FormRoleArrayWrapper
import onlyoffice.docspace.api.sdk.models.FormSubmissionsWrapper
import onlyoffice.docspace.api.sdk.models.GetReferenceDataDto
import onlyoffice.docspace.api.sdk.models.HistoryArrayWrapper
import onlyoffice.docspace.api.sdk.models.ItemKeyValuePairBooleanStringWrapper
import onlyoffice.docspace.api.sdk.models.LockFileRequest
import onlyoffice.docspace.api.sdk.models.ManageFormFillingDto
import onlyoffice.docspace.api.sdk.models.MentionArrayWrapper
import onlyoffice.docspace.api.sdk.models.ObjectArrayWrapper
import onlyoffice.docspace.api.sdk.models.OrderRequestDto
import onlyoffice.docspace.api.sdk.models.OrdersRequestDto
import onlyoffice.docspace.api.sdk.models.SaveAsPdfRequest
import onlyoffice.docspace.api.sdk.models.SaveFormRoleMappingDto
import onlyoffice.docspace.api.sdk.models.SetFormFieldChangesRequest
import onlyoffice.docspace.api.sdk.models.StartEditRequest
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.TemplatesRequestDto
import onlyoffice.docspace.api.sdk.models.ThirdPartyChunkedUploadSessionResultWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyConfigurationWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyFileArrayWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyFileWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartySaveAsPdfRequest
import onlyoffice.docspace.api.sdk.models.UpdateFileRequest
import onlyoffice.docspace.api.sdk.models.XlsxReportResponseWrapper

import okhttp3.MultipartBody

interface FilesApi {
    /**
     * POST api/2.0/files/file/{fileId}/recent
     * Add a file to Recent
     * Adds a file to the top of the Recent section of the calling account and returns the file. Other users do not  see the change, and the file itself stays unchanged. Requires read access to the file, including access  through an external link. Other callers get 403. The call changes data. You can repeat it, and the file keeps  one entry. The section keeps the 1000 newest entries of the account and deletes older ones. The call returns  an encrypted file of a private room but does not add it. To read the section, use `GET api/2.0/files/recent`.  To delete entries, use `DELETE api/2.0/files/recent`. To hide the section, use  `PUT api/2.0/files/displayrecent`. The call returns 404 for an unknown file or for a string id with an unknown  storage type. If a string id points to a storage account that is not connected, the call returns 400.
     * Responses:
     *  - 200: The file as it stands after the entry was recorded
     *  - 400: A third-party file identifier refers to a storage account that is not connected
     *  - 403: The calling account cannot read this file
     *  - 404: No file answers to this identifier
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for addFileToRecent Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-file-to-recent/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [FileWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/recent")
    suspend fun addFileToRecent(@Path("fileId") fileId: kotlin.Int): Response<FileWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/recent
     * Add a file to Recent (third-party storage)
     * Adds a file to the top of the Recent section of the calling account and returns the file. Other users do not  see the change, and the file itself stays unchanged. Requires read access to the file, including access  through an external link. Other callers get 403. The call changes data. You can repeat it, and the file keeps  one entry. The section keeps the 1000 newest entries of the account and deletes older ones. The call returns  an encrypted file of a private room but does not add it. To read the section, use `GET api/2.0/files/recent`.  To delete entries, use `DELETE api/2.0/files/recent`. To hide the section, use  `PUT api/2.0/files/displayrecent`. The call returns 404 for an unknown file or for a string id with an unknown  storage type. If a string id points to a storage account that is not connected, the call returns 400.
     * Responses:
     *  - 200: The file as it stands after the entry was recorded
     *  - 400: A third-party file identifier refers to a storage account that is not connected
     *  - 403: The calling account cannot read this file
     *  - 404: No file answers to this identifier
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for addFileToRecent Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-file-to-recent/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [ThirdPartyFileWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/recent")
    suspend fun addFileToRecent(@Path("fileId") fileId: kotlin.String): Response<ThirdPartyFileWrapper>

    /**
     * POST api/2.0/files/templates
     * Add template files
     * Adds files to the personal template list of the calling account. The portal offers this list when a user  starts a new document from an existing one. Any signed-in user can call it, except a guest. A guest gets 403.  The call skips files without read access and unknown ids. It also skips a file whose extension is not in  `extsWebTemplate` of `GET api/2.0/files/settings`. The call changes data. You can repeat it with the same  body. It returns `true` even when it adds nothing. No operation of this API reads the list back. To delete  files from the list, use `DELETE api/2.0/files/templates`.
     * Responses:
     *  - 200: Always true: the request was understood, which does not mean that anything was added
     *  - 403: The caller is a guest
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for addTemplates Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-templates/
     *
     *
     * @param templatesRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/files/templates")
    suspend fun addTemplates(@Body templatesRequestDto: TemplatesRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/history
     * Change version history
     * Closes or reopens a revision group in the version history of a file. It returns every stored version of the  file, newest first. A `version` of 0 means the current version. With `continueVersion=false`, the call copies  the current version as a new version. That version starts a new revision group, so later edits no longer  extend the previous one. For an older `version`, or while someone edits the file, it changes nothing. With  `continueVersion=true`, the call merges the revision group after `version` into the group of `version`. If no  group follows it, nothing changes. Requires the right to change the version history, which a room manager and  a content creator have. Other callers get 403, including an editor. The call changes data. Do not repeat it.  With `continueVersion=false`, a repeat adds another version only if `version` is 0. With  `continueVersion=true`, each call merges the next revision group, if any, into the group of `version`. If the  body has no `version`, the call returns 400. If the file or the version does not exist, the call returns 404.  If copying the current version exceeds the room or user storage quota, the call returns 402. A file that another  user locked also returns 403. The call does not work for a file in the trash or on a third-party storage.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: The versions of the file after the change
     *  - 400: The request body cannot be read or has no `version`
     *  - 402: Completing the current version needs more space than the room or user storage quota leaves
     *  - 403: The caller may not change the version history of the file, or the file is locked by somebody else, or the file is an encrypted file of a private room
     *  - 404: The file id, or the requested version of it, resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeVersionHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-version-history/
     *
     *
     * @param fileId The file whose version history is changed.
     * @param changeHistoryRequest The change to make to the revision group.
     * @return [FileArrayWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}/history")
    suspend fun changeVersionHistory(@Path("fileId") fileId: kotlin.Int, @Body changeHistoryRequest: ChangeHistoryRequest): Response<FileArrayWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/history
     * Change version history (third-party storage)
     * Closes or reopens a revision group in the version history of a file. It returns every stored version of the  file, newest first. A `version` of 0 means the current version. With `continueVersion=false`, the call copies  the current version as a new version. That version starts a new revision group, so later edits no longer  extend the previous one. For an older `version`, or while someone edits the file, it changes nothing. With  `continueVersion=true`, the call merges the revision group after `version` into the group of `version`. If no  group follows it, nothing changes. Requires the right to change the version history, which a room manager and  a content creator have. Other callers get 403, including an editor. The call changes data. Do not repeat it.  With `continueVersion=false`, a repeat adds another version only if `version` is 0. With  `continueVersion=true`, each call merges the next revision group, if any, into the group of `version`. If the  body has no `version`, the call returns 400. If the file or the version does not exist, the call returns 404.  If copying the current version exceeds the room or user storage quota, the call returns 402. A file that another  user locked also returns 403. The call does not work for a file in the trash or on a third-party storage.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: The versions of the file after the change
     *  - 400: The request body cannot be read or has no `version`
     *  - 402: Completing the current version needs more space than the room or user storage quota leaves
     *  - 403: The caller may not change the version history of the file, or the file is locked by somebody else, or the file is an encrypted file of a private room
     *  - 404: The file id, or the requested version of it, resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeVersionHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-version-history/
     *
     *
     * @param fileId The file whose version history is changed.
     * @param changeHistoryRequest The change to make to the revision group.
     * @return [ThirdPartyFileArrayWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}/history")
    suspend fun changeVersionHistory(@Path("fileId") fileId: kotlin.String, @Body changeHistoryRequest: ChangeHistoryRequest): Response<ThirdPartyFileArrayWrapper>

    /**
     * POST api/2.0/files/masterform/{fileId}/checkfillformdraft
     * Open a form draft for filling
     * Returns the editor address of a PDF form, or of a personal draft that it creates.  To start filling in a form-filling room, use `PUT api/2.0/files/file/{fileId}/manageformfilling` first.  Requires read access to the form. Other callers get 403. An external link holder can call it without signing  in. Without a sign-in or link key, the call returns 401. With `action` set to `view` or `embedded`, the call  returns the address of the form itself. It does the same for a caller who can edit the form, and before  filling starts. Otherwise, a caller with fill-forms access gets a personal draft. The first such call changes  data. It copies the form to the in-progress folder under the caller's name and clears its new mark. A repeated  call returns the same draft. It creates a new one if the draft is deleted, in Trash, or locked by another user.  Without a sign-in, each call creates a new draft. For an invalid draft, the call returns its address with a  notice to discard it. A draft becomes invalid if the form is deleted or changed, or the caller loses fill-forms  access. The next call on the form then creates a new draft. When the call creates or rejects a draft, the address  ends with a `#message/` notice for the editor. For the full editor configuration, use  `GET api/2.0/files/file/{fileId}/openedit`. The call returns 403 for a form in Trash or in a folder where the  caller cannot fill forms. It also returns 403 for a past revision without history access. The call returns  404 for an unknown file or revision. It returns 400 if the body has no `version`. It returns 415 for a format  the editors cannot open. It returns 402 if the draft exceeds the storage quota.
     * Responses:
     *  - 200: The editor address to open, with an optional notice fragment
     *  - 400: The request body cannot be read or has no `version`
     *  - 401: An anonymous caller has no external link
     *  - 402: The personal draft does not fit into the storage quota of the portal or the room
     *  - 403: The caller cannot open the form, asked for a past revision without history access, the form is in Trash, or the caller may fill the form but not the folder it lies in
     *  - 404: The file id, or the requested version of it, resolves to nothing
     *  - 415: The file is in a format the editors can neither edit nor open for viewing
     *  - 502: The third-party storage that holds the form could not deliver it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for checkFillFormDraft Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-fill-form-draft/
     *
     *
     * @param fileId The identifier of the PDF form to open, as it is returned by a room listing such as  `GET api/2.0/files/{folderId}`. The identifier of an already created draft is accepted here as well.
     * @param checkFillFormDraftRequest The revision of the form to open and what the caller intends to do with it.
     * @return [StringWrapper]
     */
    @POST("api/2.0/files/masterform/{fileId}/checkfillformdraft")
    suspend fun checkFillFormDraft(@Path("fileId") fileId: kotlin.Int, @Body checkFillFormDraftRequest: CheckFillFormDraftRequest): Response<StringWrapper>

    /**
     * POST api/2.0/files/masterform/{fileId}/checkfillformdraft
     * Open a form draft for filling (third-party storage)
     * Returns the editor address of a PDF form, or of a personal draft that it creates.  To start filling in a form-filling room, use `PUT api/2.0/files/file/{fileId}/manageformfilling` first.  Requires read access to the form. Other callers get 403. An external link holder can call it without signing  in. Without a sign-in or link key, the call returns 401. With `action` set to `view` or `embedded`, the call  returns the address of the form itself. It does the same for a caller who can edit the form, and before  filling starts. Otherwise, a caller with fill-forms access gets a personal draft. The first such call changes  data. It copies the form to the in-progress folder under the caller's name and clears its new mark. A repeated  call returns the same draft. It creates a new one if the draft is deleted, in Trash, or locked by another user.  Without a sign-in, each call creates a new draft. For an invalid draft, the call returns its address with a  notice to discard it. A draft becomes invalid if the form is deleted or changed, or the caller loses fill-forms  access. The next call on the form then creates a new draft. When the call creates or rejects a draft, the address  ends with a `#message/` notice for the editor. For the full editor configuration, use  `GET api/2.0/files/file/{fileId}/openedit`. The call returns 403 for a form in Trash or in a folder where the  caller cannot fill forms. It also returns 403 for a past revision without history access. The call returns  404 for an unknown file or revision. It returns 400 if the body has no `version`. It returns 415 for a format  the editors cannot open. It returns 402 if the draft exceeds the storage quota.
     * Responses:
     *  - 200: The editor address to open, with an optional notice fragment
     *  - 400: The request body cannot be read or has no `version`
     *  - 401: An anonymous caller has no external link
     *  - 402: The personal draft does not fit into the storage quota of the portal or the room
     *  - 403: The caller cannot open the form, asked for a past revision without history access, the form is in Trash, or the caller may fill the form but not the folder it lies in
     *  - 404: The file id, or the requested version of it, resolves to nothing
     *  - 415: The file is in a format the editors can neither edit nor open for viewing
     *  - 502: The third-party storage that holds the form could not deliver it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for checkFillFormDraft Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-fill-form-draft/
     *
     *
     * @param fileId The identifier of the PDF form to open, as it is returned by a room listing such as  `GET api/2.0/files/{folderId}`. The identifier of an already created draft is accepted here as well.
     * @param checkFillFormDraftRequest The revision of the form to open and what the caller intends to do with it.
     * @return [StringWrapper]
     */
    @POST("api/2.0/files/masterform/{fileId}/checkfillformdraft")
    suspend fun checkFillFormDraft(@Path("fileId") fileId: kotlin.String, @Body checkFillFormDraftRequest: CheckFillFormDraftRequest): Response<StringWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/copyas
     * Copy a file
     * Copies a file into a folder under a new title and returns the copy. If the new title has another extension,  the call converts the content. The extension of `destTitle` decides the action. The same extension as the  source copies the content as it is. Another extension makes the document service convert it first. With  `toForm=true`, the call converts a document into a PDF form. Requires read access to the file and the right to  create files in the destination folder. Other callers get 403. The call changes data. Do not repeat it. Each  call adds another copy. If `destFolderId` is neither a number nor a string, the call copies nothing and  returns an empty body. It also returns 403 for an encrypted file, and for a file or a destination in a private  room. If the file or the folder does not exist, the call returns 404. If the copy exceeds the storage quota or  the converted content exceeds the maximum upload size, the call returns 402. If the installation does not  accept the format of the new title, the call returns 415. If the new title is empty and the source has no  extension, the call returns 400. It also returns 400 if `destFolderId` is a number that is not a 32-bit integer.  To copy many items without conversion, use `PUT api/2.0/files/fileops/copy`.  If the destination folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` webhook. Raises the `file.uploaded` webhook as well when the copy is converted to another format.
     * Responses:
     *  - 200: The copy that was created
     *  - 400: The request body cannot be read or has no `destTitle` or `destFolderId`, `destFolderId` is a number that is not a 32-bit integer, the new title is empty while the source file has no extension, the document service refuses the source (it is protected with a password, too large, or cannot be converted to the new format), or the connected storage other than SharePoint that holds the destination folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The copy does not fit into the storage quota of the portal, the room or the user, or the converted content exceeds the maximum upload size
     *  - 403: The caller may not read the file, the destination folder does not exist, the caller may not create files in it, or the file or the destination lies in a private room
     *  - 404: The file or the destination folder does not exist
     *  - 415: The installation filters uploads and does not accept the format of the new title
     *  - 502: The document service did not answer the conversion request or failed the conversion
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for copyFileAs Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/copy-file-as/
     *
     *
     * @param fileId The file to copy.
     * @param copyAsRequest The title, the destination and the conversion options of the copy.
     * @return [FileEntryBaseWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/copyas")
    suspend fun copyFileAs(@Path("fileId") fileId: kotlin.Int, @Body copyAsRequest: CopyAsRequest): Response<FileEntryBaseWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/copyas
     * Copy a file (third-party storage)
     * Copies a file into a folder under a new title and returns the copy. If the new title has another extension,  the call converts the content. The extension of `destTitle` decides the action. The same extension as the  source copies the content as it is. Another extension makes the document service convert it first. With  `toForm=true`, the call converts a document into a PDF form. Requires read access to the file and the right to  create files in the destination folder. Other callers get 403. The call changes data. Do not repeat it. Each  call adds another copy. If `destFolderId` is neither a number nor a string, the call copies nothing and  returns an empty body. It also returns 403 for an encrypted file, and for a file or a destination in a private  room. If the file or the folder does not exist, the call returns 404. If the copy exceeds the storage quota or  the converted content exceeds the maximum upload size, the call returns 402. If the installation does not  accept the format of the new title, the call returns 415. If the new title is empty and the source has no  extension, the call returns 400. It also returns 400 if `destFolderId` is a number that is not a 32-bit integer.  To copy many items without conversion, use `PUT api/2.0/files/fileops/copy`.  If the destination folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` webhook. Raises the `file.uploaded` webhook as well when the copy is converted to another format.
     * Responses:
     *  - 200: The copy that was created
     *  - 400: The request body cannot be read or has no `destTitle` or `destFolderId`, `destFolderId` is a number that is not a 32-bit integer, the new title is empty while the source file has no extension, the document service refuses the source (it is protected with a password, too large, or cannot be converted to the new format), or the connected storage other than SharePoint that holds the destination folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The copy does not fit into the storage quota of the portal, the room or the user, or the converted content exceeds the maximum upload size
     *  - 403: The caller may not read the file, the destination folder does not exist, the caller may not create files in it, or the file or the destination lies in a private room
     *  - 404: The file or the destination folder does not exist
     *  - 415: The installation filters uploads and does not accept the format of the new title
     *  - 502: The document service did not answer the conversion request or failed the conversion
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for copyFileAs Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/copy-file-as/
     *
     *
     * @param fileId The file to copy.
     * @param copyAsRequest The title, the destination and the conversion options of the copy.
     * @return [FileEntryBaseWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/copyas")
    suspend fun copyFileAs(@Path("fileId") fileId: kotlin.String, @Body copyAsRequest: CopyAsRequest): Response<FileEntryBaseWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/edit_session
     * Create the editing session
     * Opens a chunked upload session that replaces the content of an existing file. WebDAV apps save over a document  this way. No content is stored yet. Send the parts to `POST api/2.0/files/{folderId}/session/{sessionId}/upload`,  with the folder of the file as `folderId`. Then store the content with  `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. The new content replaces the current version and  adds no version. The file also loses its encrypted state and its converted copy. Requires editing access to the  file. Other callers get 403. A guest also gets 403. The call changes data. A repeated call opens another  session. A  `fileSize` of -1 means the size is unknown, as for a WebDAV body without Content-Length. If the file does not  exist, the call returns 404. The call returns 400 if `fileSize` is below -1. It returns 402 if `fileSize` is  over the portal limit for chunked uploads. It also returns 403 if the file is locked, open in the editor, in  the trash, or encrypted.  If the file is in a full Google Drive or OneDrive storage, the call returns 400. This holds for a `fileSize`  of -1 or of `chunkUploadSize` and more. Box, Dropbox and WebDAV storages refuse later, when the file is  stored. The user has to free up space there first.
     * Responses:
     *  - 200: The created editing session, wrapped in the success envelope
     *  - 400: `fileSize` is below -1, or, for a `fileSize` of -1 or of `chunkUploadSize` and more, the Google Drive or OneDrive storage that holds the file has no free space left in its own account; free up space there and repeat the call
     *  - 402: The declared `fileSize` exceeds the portal limit for chunked uploads
     *  - 403: The caller cannot edit this file, or the file is locked, open in the editor, in the trash or encrypted
     *  - 404: No file with the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createEditSession Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-edit-session/
     *
     *
     * @param fileId The file whose content the session will replace; take the id from a folder listing or from the file itself.
     * @param fileSize The number of bytes the new content will take. It is checked against the portal limit for chunked uploads  before the session opens, and a session left at 0 takes the whole content in a single part. (optional)
     * @return [ChunkedUploadSessionResultWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/edit_session")
    suspend fun createEditSession(@Path("fileId") fileId: kotlin.Int, @Query("fileSize") fileSize: kotlin.Long? = null): Response<ChunkedUploadSessionResultWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/edit_session
     * Create the editing session (third-party storage)
     * Opens a chunked upload session that replaces the content of an existing file. WebDAV apps save over a document  this way. No content is stored yet. Send the parts to `POST api/2.0/files/{folderId}/session/{sessionId}/upload`,  with the folder of the file as `folderId`. Then store the content with  `PUT api/2.0/files/{folderId}/session/{sessionId}/finalize`. The new content replaces the current version and  adds no version. The file also loses its encrypted state and its converted copy. Requires editing access to the  file. Other callers get 403. A guest also gets 403. The call changes data. A repeated call opens another  session. A  `fileSize` of -1 means the size is unknown, as for a WebDAV body without Content-Length. If the file does not  exist, the call returns 404. The call returns 400 if `fileSize` is below -1. It returns 402 if `fileSize` is  over the portal limit for chunked uploads. It also returns 403 if the file is locked, open in the editor, in  the trash, or encrypted.  If the file is in a full Google Drive or OneDrive storage, the call returns 400. This holds for a `fileSize`  of -1 or of `chunkUploadSize` and more. Box, Dropbox and WebDAV storages refuse later, when the file is  stored. The user has to free up space there first.
     * Responses:
     *  - 200: The created editing session, wrapped in the success envelope
     *  - 400: `fileSize` is below -1, or, for a `fileSize` of -1 or of `chunkUploadSize` and more, the Google Drive or OneDrive storage that holds the file has no free space left in its own account; free up space there and repeat the call
     *  - 402: The declared `fileSize` exceeds the portal limit for chunked uploads
     *  - 403: The caller cannot edit this file, or the file is locked, open in the editor, in the trash or encrypted
     *  - 404: No file with the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createEditSession Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-edit-session/
     *
     *
     * @param fileId The file whose content the session will replace; take the id from a folder listing or from the file itself.
     * @param fileSize The number of bytes the new content will take. It is checked against the portal limit for chunked uploads  before the session opens, and a session left at 0 takes the whole content in a single part. (optional)
     * @return [ThirdPartyChunkedUploadSessionResultWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/edit_session")
    suspend fun createEditSession(@Path("fileId") fileId: kotlin.String, @Query("fileSize") fileSize: kotlin.Long? = null): Response<ThirdPartyChunkedUploadSessionResultWrapper>

    /**
     * POST api/2.0/files/{folderId}/file
     * Create a file
     * Creates a file in a folder and returns the stored file. The extension in `title` decides the format. The call  changes a known text, spreadsheet, or presentation extension to DOCX, XLSX, or PPTX. It adds DOCX to a title  without an extension. It keeps an unknown extension and the few formats that the portal stores as they are. With  `enableExternalExt=true`, the call keeps the extension of `title` in lower case and does not change the format.  If `templateId` is set, the call copies that file, which the caller must be able to read. A numeric `templateId`  is set even when it is 0. Otherwise, `formUrl` copies a template file from the template gallery. Without both,  the call uses the blank template of the format in the caller's language. Requires the right to create files in  the folder. Other callers get 403. The call changes data. Do not repeat it. Each call creates another file. The  call returns 403 in the Rooms root, the archive, and the template sections, even for a DocSpace admin. It also  returns 403 for a missing or unreadable `templateId` file. The server downloads `formUrl` only under the address  the installation trusts for the gallery's files. It must have the same scheme, host, and port. Its path must  lie inside the trusted path. It must have no user info. Its path must end with the extension of the stored  title. Any other address, or one that is too long, returns 400, and the server does not request it. An empty  `formUrl` counts as none. With a `templateId`, `formUrl` is not checked, but one over 2048 characters still  returns 400. A `formId` other than 0 returns 400. Send the address of the template file in `formUrl` instead.  With a `formUrl`, the call returns 404 when the installation trusts no address for the gallery's files. It also returns 404 when the host of the file says it has no such file. A string `templateId` that  matches no third-party file also returns 404. The call returns 502 if the host of the file is unreachable or  takes over 30 seconds. It also returns 502 if the host answers with another error or a redirect. The server does  not follow redirects. A file over 50 MB also returns 502. A PDF without  a PDF header in its first 1024 bytes also returns 502. A DOCX, XLSX, or PPTX without a ZIP signature also  returns 502. A failed creation can make up to 3 attempts to get the file. The server counts download requests  per host over 30 seconds. A request fails if it times out or fails before a valid answer. An error status of a  template file is not a failure. The server stops asking that host for 30 seconds after a failed request. This happens when at  least half of 5 or more requests failed. Meanwhile, requests to that host fail immediately, and the call  returns 502. This holds for all portals of the server process. The gallery availability check can still return  `true` then. If the new file exceeds the storage quota, the call returns 402. The call returns 400 if `title` is  missing, empty, or too long. It also returns 400 if `templateId` is a number that is not a 32-bit integer. A  folder id of 0 means My documents of the caller. A guest without My documents gets 404 for it. To create the  file in your own section, use `POST api/2.0/files/@my/file`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` webhook.
     * Responses:
     *  - 200: The file created in the folder: its id and the title the portal actually stored, whose extension may differ from the requested one; `thumbnailStatus` says whether the preview is already built
     *  - 400: The request body cannot be read or has no `title`, the title is empty or longer than 165 characters, `templateId` is a number that is not a 32-bit integer, `formId` is not 0, `formUrl` is longer than 2048 characters, is not an absolute address, has user info, lies outside the address the installation trusts for the gallery's files or does not end with the extension of the stored title, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The new file does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller may not create files in the folder, the folder does not exist or is a section where files cannot be created, the `templateId` file does not exist or cannot be read, or the file is not a PDF and the folder lies in a form-filling room
     *  - 404: The folder id is 0 and the caller is a guest without My documents, the folder id or `templateId` is a string that is not the id of an item in a known third-party storage, or a `formUrl` is given and the installation trusts no address for the gallery's files or the host of the file said it has no such file
     *  - 502: The host of the `formUrl` file cannot be reached, took more than 30 seconds, answered with another error status or with a redirect, or returned a file over 50 MB, a PDF without a PDF header in its first 1024 bytes, or a DOCX, XLSX, or PPTX without a ZIP signature; or a failed download request left at least half of 5 or more requests to that host within 30 seconds failed (timed out or failed before a valid answer), so the server stops asking it for 30 seconds
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-file/
     *
     *
     * @param folderId The folder the file is created in.
     * @param createFileRequest The title of the new file and the source of its content.
     * @return [FileWrapper]
     */
    @POST("api/2.0/files/{folderId}/file")
    suspend fun createFile(@Path("folderId") folderId: kotlin.Int, @Body createFileRequest: CreateFileRequest): Response<FileWrapper>

    /**
     * POST api/2.0/files/{folderId}/file
     * Create a file (third-party storage)
     * Creates a file in a folder and returns the stored file. The extension in `title` decides the format. The call  changes a known text, spreadsheet, or presentation extension to DOCX, XLSX, or PPTX. It adds DOCX to a title  without an extension. It keeps an unknown extension and the few formats that the portal stores as they are. With  `enableExternalExt=true`, the call keeps the extension of `title` in lower case and does not change the format.  If `templateId` is set, the call copies that file, which the caller must be able to read. A numeric `templateId`  is set even when it is 0. Otherwise, `formUrl` copies a template file from the template gallery. Without both,  the call uses the blank template of the format in the caller's language. Requires the right to create files in  the folder. Other callers get 403. The call changes data. Do not repeat it. Each call creates another file. The  call returns 403 in the Rooms root, the archive, and the template sections, even for a DocSpace admin. It also  returns 403 for a missing or unreadable `templateId` file. The server downloads `formUrl` only under the address  the installation trusts for the gallery's files. It must have the same scheme, host, and port. Its path must  lie inside the trusted path. It must have no user info. Its path must end with the extension of the stored  title. Any other address, or one that is too long, returns 400, and the server does not request it. An empty  `formUrl` counts as none. With a `templateId`, `formUrl` is not checked, but one over 2048 characters still  returns 400. A `formId` other than 0 returns 400. Send the address of the template file in `formUrl` instead.  With a `formUrl`, the call returns 404 when the installation trusts no address for the gallery's files. It also returns 404 when the host of the file says it has no such file. A string `templateId` that  matches no third-party file also returns 404. The call returns 502 if the host of the file is unreachable or  takes over 30 seconds. It also returns 502 if the host answers with another error or a redirect. The server does  not follow redirects. A file over 50 MB also returns 502. A PDF without  a PDF header in its first 1024 bytes also returns 502. A DOCX, XLSX, or PPTX without a ZIP signature also  returns 502. A failed creation can make up to 3 attempts to get the file. The server counts download requests  per host over 30 seconds. A request fails if it times out or fails before a valid answer. An error status of a  template file is not a failure. The server stops asking that host for 30 seconds after a failed request. This happens when at  least half of 5 or more requests failed. Meanwhile, requests to that host fail immediately, and the call  returns 502. This holds for all portals of the server process. The gallery availability check can still return  `true` then. If the new file exceeds the storage quota, the call returns 402. The call returns 400 if `title` is  missing, empty, or too long. It also returns 400 if `templateId` is a number that is not a 32-bit integer. A  folder id of 0 means My documents of the caller. A guest without My documents gets 404 for it. To create the  file in your own section, use `POST api/2.0/files/@my/file`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` webhook.
     * Responses:
     *  - 200: The file created in the folder: its id and the title the portal actually stored, whose extension may differ from the requested one; `thumbnailStatus` says whether the preview is already built
     *  - 400: The request body cannot be read or has no `title`, the title is empty or longer than 165 characters, `templateId` is a number that is not a 32-bit integer, `formId` is not 0, `formUrl` is longer than 2048 characters, is not an absolute address, has user info, lies outside the address the installation trusts for the gallery's files or does not end with the extension of the stored title, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The new file does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller may not create files in the folder, the folder does not exist or is a section where files cannot be created, the `templateId` file does not exist or cannot be read, or the file is not a PDF and the folder lies in a form-filling room
     *  - 404: The folder id is 0 and the caller is a guest without My documents, the folder id or `templateId` is a string that is not the id of an item in a known third-party storage, or a `formUrl` is given and the installation trusts no address for the gallery's files or the host of the file said it has no such file
     *  - 502: The host of the `formUrl` file cannot be reached, took more than 30 seconds, answered with another error status or with a redirect, or returned a file over 50 MB, a PDF without a PDF header in its first 1024 bytes, or a DOCX, XLSX, or PPTX without a ZIP signature; or a failed download request left at least half of 5 or more requests to that host within 30 seconds failed (timed out or failed before a valid answer), so the server stops asking it for 30 seconds
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-file/
     *
     *
     * @param folderId The folder the file is created in.
     * @param createFileRequest The title of the new file and the source of its content.
     * @return [ThirdPartyFileWrapper]
     */
    @POST("api/2.0/files/{folderId}/file")
    suspend fun createFile(@Path("folderId") folderId: kotlin.String, @Body createFileRequest: CreateFileRequest): Response<ThirdPartyFileWrapper>

    /**
     * POST api/2.0/files/@my/file
     * Create a file in My documents
     * Creates a file in the My documents section of the caller and returns it. The extension in the title sets the  format. The portal changes a known text, spreadsheet, or presentation extension to DOCX, XLSX, or PPTX. A title  without an extension gets DOCX. The portal keeps an unknown extension and a few other formats. If  `enableExternalExt` is true, the portal keeps the extension of the title in lower case. If `templateId` is set,  the portal copies that file and ignores `formUrl`. A numeric `templateId` is set even when it is 0. Otherwise, a  `formUrl` makes the portal copy that template file from the template gallery. If neither is set, the portal  uses its blank template for the format and the language of the caller. If there is no such template, or  `enableExternalExt` is true, the file is empty. Any signed-in user can call it, except a guest. A guest who has  My documents gets 403. A guest without it gets 404. The call changes data. Do not repeat it. Each call creates  another file. The returned title shows the extension that the portal stored. To create a file in a room or  another folder, use `POST api/2.0/files/{folderId}/file`. The call returns 400 if `title` is missing, empty, or  too long. A `templateId` number that is not a 32-bit integer also returns 400. The portal downloads `formUrl`  only under the address the installation trusts for the gallery's files. It must have the same scheme, host, and  port. Its path must lie inside the trusted path. It must have no user info. Its path must end with the extension  of the stored title. Any other address, or one that is too long, returns 400, and the portal does not request it.  An empty `formUrl` counts as none. With a `templateId`, `formUrl` is not checked, but one over 2048 characters  still returns 400. A `formId` other than 0 returns 400. Send the address of the template file in `formUrl`  instead. It returns 402 if the file does not fit into a storage quota. It returns 403  if the `templateId` file does not exist or the caller cannot read it. A `formUrl` returns 404 when the  installation trusts no address for the gallery's files. It also returns 404 when the host of the file says it  has no such file. If a string `templateId` is not a file of a connected third-party storage, the call also returns  404. The call returns 502 if the host of the file is unreachable or takes over 30 seconds. It also returns 502  if the host answers with another error or a redirect. The portal does not follow redirects. A file over 50 MB also returns 502. A PDF without a PDF header in its first 1024 bytes also returns 502.  A DOCX, XLSX, or PPTX without a ZIP signature also returns 502. A failed creation can make up to 3 attempts to  get the file. The server counts download requests per host over 30 seconds. A request fails if it times out or  fails before a valid answer. An error status of a template file is not a failure. The server stops asking that host for 30  seconds after a failed request. This happens when at least half of 5 or more requests failed. Meanwhile,  requests to that host fail immediately, and the call returns 502. This holds for all portals of the server  process. The gallery availability check can still return `true` then.  Raises the `file.created` webhook.
     * Responses:
     *  - 200: The file created in My documents: its id and the title the portal actually stored, whose extension may differ from the requested one; `thumbnailStatus` says whether the preview is already built
     *  - 400: The request body cannot be read or has no `title`, the title is empty or longer than 165 characters, `templateId` is a number that is not a 32-bit integer, `formId` is not 0, or `formUrl` is longer than 2048 characters, is not an absolute address, has user info, lies outside the address the installation trusts for the gallery's files or does not end with the extension of the stored title
     *  - 402: The new file does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller is a guest whose My documents still exists, or the `templateId` file does not exist or cannot be read
     *  - 404: The caller is a guest without My documents, `templateId` is a string that is not the id of a file in a known third-party storage, or a `formUrl` is given and the installation trusts no address for the gallery's files or the host of the file said it has no such file
     *  - 502: The host of the `formUrl` file cannot be reached, took more than 30 seconds, answered with another error status or with a redirect, or returned a file over 50 MB, a PDF without a PDF header in its first 1024 bytes, or a DOCX, XLSX, or PPTX without a ZIP signature; or a failed download request left at least half of 5 or more requests to that host within 30 seconds failed (timed out or failed before a valid answer), so the server stops asking it for 30 seconds
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createFileInMyDocuments Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-file-in-my-documents/
     *
     *
     * @param createFileRequest  (optional)
     * @return [FileWrapper]
     */
    @POST("api/2.0/files/@my/file")
    suspend fun createFileInMyDocuments(@Body createFileRequest: CreateFileRequest? = null): Response<FileWrapper>

    /**
     * POST api/2.0/files/file/{id}/link
     * Create the file primary external link
     * Returns the primary external link of a file, and creates it if the file has none. The body sets only a new link: its  rights, lifetime, password, download restriction, and sign-in requirement. In a personal section, a link without  `expirationDate` never expires. A new link to a PDF allows filling, except in a public room, where it is read-only.  For a form in a form-filling room, the call returns the link of the room. Requires the right to share the file,  except in a private room. Other callers get 403. The call changes data only when it creates the link. You can repeat  it. Later calls return the existing link and ignore the body. If the primary link was revoked, the call creates a  new one with a new ID. Until then, `GET api/2.0/files/file/{id}/link` returns 404. The call returns 403 if links to  this file cannot have this access level, or the link limit is reached. It also returns 403 if the portal allows  external links only in public rooms. It returns 400 if the password does not meet the password policy or  `expirationDate` is over 10 years ahead. If no file has this id, the call returns 404. The address is in  `sharedTo.shareLink`. To change the link, use `PUT api/2.0/files/file/{id}/links`. On an item of a private room, a  link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. It may also carry `linkSecretWraps`, the  link's secret wrapped for the room owner and room managers. Such a link reads only and takes `passwordRequired`  instead of `password`. A new link without `passwordRequired` asks for a password. Only a file link with  `expirationDate` may set `passwordRequired` to false. On other items, the call ignores `passwordRequired`,  `linkSecretWraps`, and the key fields. A visitor opens such a link only with its proof, through `POST  api/2.0/files/share/{key}/password`. In a private room, only the room owner and room managers create links. Other  callers get 403. Such a link without key fields also returns 403. One with other access or with `denyDownload` also  returns 403. It also returns 403 if `passwordRequired` is false on any other link. Such links are closed while the  portal setting for them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts  downloading also close them. Then the call returns 403. It returns 400 if `linkPublicKey` or `linkProofHash` is not  base64 of 32 bytes. An empty or too long `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A  wrap in `linkSecretWraps` for anybody but the room owner and room managers also returns 400.
     * Responses:
     *  - 200: The primary external link of the file
     *  - 400: The title or password is longer than 255 characters, the password does not meet the portal password policy, or `expirationDate` lies more than 10 years ahead, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, or `linkSecretWraps` names anybody but the room owner and room managers
     *  - 403: The caller may not share the file or, in a private room, manage its links, the access level is not available for links to this file, the link limit is reached, or the admin restricts external links to public rooms, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The file does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createFilePrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-file-primary-external-link/
     *
     *
     * @param id The file the link points at.
     * @param fileLinkRequest The settings of the link. They are applied in full, so a field left out is reset rather than kept.
     * @return [FileShareWrapper]
     */
    @POST("api/2.0/files/file/{id}/link")
    suspend fun createFilePrimaryExternalLink(@Path("id") id: kotlin.Int, @Body fileLinkRequest: FileLinkRequest): Response<FileShareWrapper>

    /**
     * POST api/2.0/files/file/{id}/link
     * Create the file primary external link (third-party storage)
     * Returns the primary external link of a file, and creates it if the file has none. The body sets only a new link: its  rights, lifetime, password, download restriction, and sign-in requirement. In a personal section, a link without  `expirationDate` never expires. A new link to a PDF allows filling, except in a public room, where it is read-only.  For a form in a form-filling room, the call returns the link of the room. Requires the right to share the file,  except in a private room. Other callers get 403. The call changes data only when it creates the link. You can repeat  it. Later calls return the existing link and ignore the body. If the primary link was revoked, the call creates a  new one with a new ID. Until then, `GET api/2.0/files/file/{id}/link` returns 404. The call returns 403 if links to  this file cannot have this access level, or the link limit is reached. It also returns 403 if the portal allows  external links only in public rooms. It returns 400 if the password does not meet the password policy or  `expirationDate` is over 10 years ahead. If no file has this id, the call returns 404. The address is in  `sharedTo.shareLink`. To change the link, use `PUT api/2.0/files/file/{id}/links`. On an item of a private room, a  link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. It may also carry `linkSecretWraps`, the  link's secret wrapped for the room owner and room managers. Such a link reads only and takes `passwordRequired`  instead of `password`. A new link without `passwordRequired` asks for a password. Only a file link with  `expirationDate` may set `passwordRequired` to false. On other items, the call ignores `passwordRequired`,  `linkSecretWraps`, and the key fields. A visitor opens such a link only with its proof, through `POST  api/2.0/files/share/{key}/password`. In a private room, only the room owner and room managers create links. Other  callers get 403. Such a link without key fields also returns 403. One with other access or with `denyDownload` also  returns 403. It also returns 403 if `passwordRequired` is false on any other link. Such links are closed while the  portal setting for them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts  downloading also close them. Then the call returns 403. It returns 400 if `linkPublicKey` or `linkProofHash` is not  base64 of 32 bytes. An empty or too long `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A  wrap in `linkSecretWraps` for anybody but the room owner and room managers also returns 400.
     * Responses:
     *  - 200: The primary external link of the file
     *  - 400: The title or password is longer than 255 characters, the password does not meet the portal password policy, or `expirationDate` lies more than 10 years ahead, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, or `linkSecretWraps` names anybody but the room owner and room managers
     *  - 403: The caller may not share the file or, in a private room, manage its links, the access level is not available for links to this file, the link limit is reached, or the admin restricts external links to public rooms, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The file does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createFilePrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-file-primary-external-link/
     *
     *
     * @param id The file the link points at.
     * @param fileLinkRequest The settings of the link. They are applied in full, so a field left out is reset rather than kept.
     * @return [FileShareWrapper]
     */
    @POST("api/2.0/files/file/{id}/link")
    suspend fun createFilePrimaryExternalLink(@Path("id") id: kotlin.String, @Body fileLinkRequest: FileLinkRequest): Response<FileShareWrapper>

    /**
     * POST api/2.0/files/{folderId}/html
     * Create an HTML file
     * Creates an HTML file in a folder from `content`, or saves it as a new version of a file. It returns the stored  file. The call adds `.html` to the title if the title does not end with it. The parameter `createNewIfExist`  works the opposite way to its name. With `true`, the call updates the file with this title and adds a version  to its history. With `false`, the default, each call creates another file with a unique title, such as  `Notes (1).html`. The call never updates a file that is locked, encrypted, in the trash, or open for editing.  It also never updates a file that the caller cannot edit. In these cases, it creates a new file instead.  Requires the right to create files in the folder. Other callers get 403. The call changes data. Do not repeat  it. Each call adds a file or a version. If the folder does not exist, the call returns 404. If the content  exceeds the maximum upload size or the storage quota, the call returns 402. If `content` is missing, the call  returns 400. To create the file in your own section, use `POST api/2.0/files/@my/html`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` webhook for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The created or updated HTML file
     *  - 400: The request body cannot be read or has no `title` or `content`, or the title is empty, blank or longer than 165 characters, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The content exceeds the maximum upload size, or the file does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller may not create files in this folder, the folder is a section where files cannot be created, or the folder lies in a form-filling room, which takes PDF files only
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createHtmlFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-html-file/
     *
     *
     * @param folderId The folder the file is created in.
     * @param createTextOrHtmlFileRequest The title, the content and the collision behaviour of the new file.
     * @return [FileWrapper]
     */
    @POST("api/2.0/files/{folderId}/html")
    suspend fun createHtmlFile(@Path("folderId") folderId: kotlin.Int, @Body createTextOrHtmlFileRequest: CreateTextOrHtmlFileRequest): Response<FileWrapper>

    /**
     * POST api/2.0/files/{folderId}/html
     * Create an HTML file (third-party storage)
     * Creates an HTML file in a folder from `content`, or saves it as a new version of a file. It returns the stored  file. The call adds `.html` to the title if the title does not end with it. The parameter `createNewIfExist`  works the opposite way to its name. With `true`, the call updates the file with this title and adds a version  to its history. With `false`, the default, each call creates another file with a unique title, such as  `Notes (1).html`. The call never updates a file that is locked, encrypted, in the trash, or open for editing.  It also never updates a file that the caller cannot edit. In these cases, it creates a new file instead.  Requires the right to create files in the folder. Other callers get 403. The call changes data. Do not repeat  it. Each call adds a file or a version. If the folder does not exist, the call returns 404. If the content  exceeds the maximum upload size or the storage quota, the call returns 402. If `content` is missing, the call  returns 400. To create the file in your own section, use `POST api/2.0/files/@my/html`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` webhook for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The created or updated HTML file
     *  - 400: The request body cannot be read or has no `title` or `content`, or the title is empty, blank or longer than 165 characters, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The content exceeds the maximum upload size, or the file does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller may not create files in this folder, the folder is a section where files cannot be created, or the folder lies in a form-filling room, which takes PDF files only
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createHtmlFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-html-file/
     *
     *
     * @param folderId The folder the file is created in.
     * @param createTextOrHtmlFileRequest The title, the content and the collision behaviour of the new file.
     * @return [ThirdPartyFileWrapper]
     */
    @POST("api/2.0/files/{folderId}/html")
    suspend fun createHtmlFile(@Path("folderId") folderId: kotlin.String, @Body createTextOrHtmlFileRequest: CreateTextOrHtmlFileRequest): Response<ThirdPartyFileWrapper>

    /**
     * POST api/2.0/files/@my/html
     * Create an HTML file in My documents
     * Creates an HTML file in the My documents section of the caller, or updates one with the same title. The call  saves `content` as the file content and returns the file. The portal adds `.html` to a title without it. If  `createNewIfExist` is true, the portal adds a version to the file with this title. If there is no such file,  it creates one. If `createNewIfExist` is false, the default, the portal creates another file with a unique  title, such as `Notes (1).html`. The portal does not update a file that is locked, open for editing, or  encrypted. It creates another file with the same title instead. Any signed-in user can call it, except a  guest. A guest who has My documents gets 403. Other guests get 404. The call changes data. A repeat with  `createNewIfExist` true adds a version. A repeat with false adds a numbered copy. To create the file in a room  or another folder, use `POST api/2.0/files/{folderId}/html`. The call returns 400 if `title` or `content` is  missing, or if `title` is blank or too long. It returns 402 if the content is too large for an upload or for a  storage quota.  Raises the `file.created` webhook for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The created or updated HTML file
     *  - 400: The request body cannot be read or has no `title` or `content`, or the title is empty, blank or longer than 165 characters
     *  - 402: The content exceeds the maximum upload size, or the file does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller is a guest whose My documents still exists, where a guest may not create files
     *  - 404: The caller is a guest, who has no My documents
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createHtmlFileInMyDocuments Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-html-file-in-my-documents/
     *
     *
     * @param createTextOrHtmlFileRequest  (optional)
     * @return [FileWrapper]
     */
    @POST("api/2.0/files/@my/html")
    suspend fun createHtmlFileInMyDocuments(@Body createTextOrHtmlFileRequest: CreateTextOrHtmlFileRequest? = null): Response<FileWrapper>

    /**
     * POST api/2.0/files/{folderId}/text
     * Create a text file
     * Creates a text file in a folder from `content`, or saves it as a new version of a file. It returns the stored  file. The call adds `.txt` to the title, or `.html` if the content has something like an HTML tag. It adds no  extension if the title already ends with it. The parameter `createNewIfExist` works the opposite way to its  name. With `true`, the call updates the file with this title and adds a version to its history. With `false`,  the default, each call creates another file with a unique title, such as `Notes (1).txt`. The call never  updates a file that is locked, encrypted, in the trash, or open for editing. It also never updates a file that  the caller cannot edit. In these cases, it creates a new file instead. Requires the right to create files in  the folder. Other callers get 403. The call changes data. Do not repeat it. Each call adds a file or a  version. If the folder does not exist, the call returns 404. If the content exceeds the maximum upload size or  the storage quota, the call returns 402. If `content` is missing, the call returns 400. To create the file in  your own section, use `POST api/2.0/files/@my/text`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` webhook for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The created or updated text file
     *  - 400: The request body cannot be read or has no `title` or `content`, or the title is empty, blank or longer than 165 characters, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The content exceeds the maximum upload size, or the file does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller may not create files in this folder, the folder is a section where files cannot be created, or the folder lies in a form-filling room, which takes PDF files only
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createTextFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-text-file/
     *
     *
     * @param folderId The folder the file is created in.
     * @param createTextOrHtmlFileRequest The title, the content and the collision behaviour of the new file.
     * @return [FileWrapper]
     */
    @POST("api/2.0/files/{folderId}/text")
    suspend fun createTextFile(@Path("folderId") folderId: kotlin.Int, @Body createTextOrHtmlFileRequest: CreateTextOrHtmlFileRequest): Response<FileWrapper>

    /**
     * POST api/2.0/files/{folderId}/text
     * Create a text file (third-party storage)
     * Creates a text file in a folder from `content`, or saves it as a new version of a file. It returns the stored  file. The call adds `.txt` to the title, or `.html` if the content has something like an HTML tag. It adds no  extension if the title already ends with it. The parameter `createNewIfExist` works the opposite way to its  name. With `true`, the call updates the file with this title and adds a version to its history. With `false`,  the default, each call creates another file with a unique title, such as `Notes (1).txt`. The call never  updates a file that is locked, encrypted, in the trash, or open for editing. It also never updates a file that  the caller cannot edit. In these cases, it creates a new file instead. Requires the right to create files in  the folder. Other callers get 403. The call changes data. Do not repeat it. Each call adds a file or a  version. If the folder does not exist, the call returns 404. If the content exceeds the maximum upload size or  the storage quota, the call returns 402. If `content` is missing, the call returns 400. To create the file in  your own section, use `POST api/2.0/files/@my/text`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` webhook for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The created or updated text file
     *  - 400: The request body cannot be read or has no `title` or `content`, or the title is empty, blank or longer than 165 characters, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The content exceeds the maximum upload size, or the file does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller may not create files in this folder, the folder is a section where files cannot be created, or the folder lies in a form-filling room, which takes PDF files only
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createTextFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-text-file/
     *
     *
     * @param folderId The folder the file is created in.
     * @param createTextOrHtmlFileRequest The title, the content and the collision behaviour of the new file.
     * @return [ThirdPartyFileWrapper]
     */
    @POST("api/2.0/files/{folderId}/text")
    suspend fun createTextFile(@Path("folderId") folderId: kotlin.String, @Body createTextOrHtmlFileRequest: CreateTextOrHtmlFileRequest): Response<ThirdPartyFileWrapper>

    /**
     * POST api/2.0/files/@my/text
     * Create a text file in My documents
     * Creates a text file in the My documents section of the caller, or updates one with the same title. The call  saves `content` as the file content and returns the file. The portal uses the `.txt` extension. If `content`  has a tag with attributes, it uses `.html` instead. A tag without a space inside, such as a bare `p` tag, does  not count. The portal adds the extension to a title without it. If `createNewIfExist` is true, the portal adds  a version to the file with this title. If there is no such file, it creates one. If `createNewIfExist` is  false, the default, the portal creates another file with a unique title, such as `Notes (1).txt`. The portal  does not update a file that is locked, open for editing, or encrypted. It creates another file with the same  title instead. Any signed-in user can call it, except a guest. A guest who has My documents gets 403. Other  guests get 404. The call changes data. A repeat with `createNewIfExist` true adds a version. A repeat with  false adds a numbered copy. To create the file in a room or another folder, use  `POST api/2.0/files/{folderId}/text`. The call returns 400 if `title` or `content` is missing, or if `title`  is blank or too long. It returns 402 if the content is too large for an upload or for a storage quota.  Raises the `file.created` webhook for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The created or updated text file
     *  - 400: The request body cannot be read or has no `title` or `content`, or the title is empty, blank or longer than 165 characters
     *  - 402: The content exceeds the maximum upload size, or the file does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller is a guest whose My documents still exists, where a guest may not create files
     *  - 404: The caller is a guest, who has no My documents
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createTextFileInMyDocuments Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-text-file-in-my-documents/
     *
     *
     * @param createTextOrHtmlFileRequest  (optional)
     * @return [FileWrapper]
     */
    @POST("api/2.0/files/@my/text")
    suspend fun createTextFileInMyDocuments(@Body createTextOrHtmlFileRequest: CreateTextOrHtmlFileRequest? = null): Response<FileWrapper>

    /**
     * POST api/2.0/files/thumbnails
     * Queue file thumbnails
     * Starts building preview thumbnails for the files in `fileIds`. The call reads only `fileIds` from the body. It  returns these ids unchanged, and an empty list without them. This answer does not confirm that the portal  queued anything. The portal writes a failure to queue the work to its log and does not report it. The portal  does not build thumbnails for files of a third-party storage. The call does not check access to the files. Any  signed-in user can call it. Anyone with an external share link can call it without signing in. Other callers  get 401. The call queues work. You can repeat it. The response has no thumbnails. To get one, poll  `GET api/2.0/files/file/{fileId}` until `thumbnailStatus` shows that the thumbnail is created. Then read  `thumbnailUrl`.
     * Responses:
     *  - 200: The file ids from the request, echoed back
     *  - 401: An anonymous caller has no external link
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createThumbnails Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-thumbnails/
     *
     *
     * @param baseBatchRequestDto  (optional)
     * @return [ObjectArrayWrapper]
     */
    @POST("api/2.0/files/thumbnails")
    suspend fun createThumbnails(@Body baseBatchRequestDto: BaseBatchRequestDto? = null): Response<ObjectArrayWrapper>

    /**
     * DELETE api/2.0/files/file/{fileId}
     * Delete a file
     * Queues the deletion of a file. It returns the file operations of the caller, including this one. By default,  the call moves the file to the trash, where you can restore it. With `immediately=true`, the call deletes the  file for good. It always deletes for good a file in the trash, an encrypted file, or a third-party file.  Requires the right to delete the file. Other callers get 403, including an editor. A room manager has this  right, and a content creator has it for their own files. The call queues work. Do not repeat it. A repeat  after the move to the trash deletes the file for good. The file may still be there when the response arrives.  Repeat `GET api/2.0/files/fileops` until the operation has `finished` set to true. Then read its `error` to  learn if the deletion failed. With `deleteAfter=true`,  `GET api/2.0/files/fileops` stops listing the operation when it ends. So you cannot read its result. With  `returnSingleOperation=true`, the call returns only this deletion. If the file is locked by another user or  open for editing, the call returns 403. If no file has this id, the call returns 404. To delete several items,  use `PUT api/2.0/files/fileops/delete`.  Raises the `file.trashed` webhook once the queued operation moves the file to the trash. Raises the `file.deleted` webhook instead when the file is deleted for good, not moved to the trash.
     * Responses:
     *  - 200: The file operations of the caller, including the deletion just queued
     *  - 403: The caller may not delete the file, or the file is locked by somebody else or open in an editing session
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-file/
     *
     *
     * @param fileId The file to delete.
     * @param deleteFileRequest When and how the file is deleted.
     * @param returnSingleOperation Which operations the answer carries: `true` returns the operation this call started and nothing else, `false`  returns every operation of the same kind that the caller has running or unread. When nothing was queued, which  happens for an empty selection, `true` falls back to the full list. (optional)
     * @return [FileOperationArrayWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/file/{fileId}", hasBody = true)
    suspend fun deleteFile(@Path("fileId") fileId: kotlin.Int, @Body deleteFileRequest: DeleteFileRequest, @Query("returnSingleOperation") returnSingleOperation: kotlin.Boolean? = null): Response<FileOperationArrayWrapper>

    /**
     * DELETE api/2.0/files/file/{fileId}
     * Delete a file (third-party storage)
     * Queues the deletion of a file. It returns the file operations of the caller, including this one. By default,  the call moves the file to the trash, where you can restore it. With `immediately=true`, the call deletes the  file for good. It always deletes for good a file in the trash, an encrypted file, or a third-party file.  Requires the right to delete the file. Other callers get 403, including an editor. A room manager has this  right, and a content creator has it for their own files. The call queues work. Do not repeat it. A repeat  after the move to the trash deletes the file for good. The file may still be there when the response arrives.  Repeat `GET api/2.0/files/fileops` until the operation has `finished` set to true. Then read its `error` to  learn if the deletion failed. With `deleteAfter=true`,  `GET api/2.0/files/fileops` stops listing the operation when it ends. So you cannot read its result. With  `returnSingleOperation=true`, the call returns only this deletion. If the file is locked by another user or  open for editing, the call returns 403. If no file has this id, the call returns 404. To delete several items,  use `PUT api/2.0/files/fileops/delete`.  Raises the `file.trashed` webhook once the queued operation moves the file to the trash. Raises the `file.deleted` webhook instead when the file is deleted for good, not moved to the trash.
     * Responses:
     *  - 200: The file operations of the caller, including the deletion just queued
     *  - 403: The caller may not delete the file, or the file is locked by somebody else or open in an editing session
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-file/
     *
     *
     * @param fileId The file to delete.
     * @param deleteFileRequest When and how the file is deleted.
     * @param returnSingleOperation Which operations the answer carries: `true` returns the operation this call started and nothing else, `false`  returns every operation of the same kind that the caller has running or unread. When nothing was queued, which  happens for an empty selection, `true` falls back to the full list. (optional)
     * @return [FileOperationArrayWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/file/{fileId}", hasBody = true)
    suspend fun deleteFile(@Path("fileId") fileId: kotlin.String, @Body deleteFileRequest: DeleteFileRequest, @Query("returnSingleOperation") returnSingleOperation: kotlin.Boolean? = null): Response<FileOperationArrayWrapper>

    /**
     * DELETE api/2.0/files/recent
     * Delete recent files
     * Deletes files from the Recent section of the calling account, which `GET api/2.0/files/recent` returns. The  files themselves and the sections of other users stay unchanged. Any signed-in user can call it. The call does  not check access, so you can delete a file that you can no longer read. Folder ids change nothing. If a  third-party storage no longer has the file, its entry stays. The call changes data. You can repeat it with the  same body. It returns an empty body and does not report what it deleted. The portal adds an entry again when  the caller opens the file or calls `POST api/2.0/files/file/{fileId}/recent`. The call reads only `fileIds`  and `folderIds` from the body. To hide the whole section, use `PUT api/2.0/files/displayrecent`. A numeric id  that is not a 32-bit integer returns 400. If a string id points to a storage account that is not connected,  the call also returns 400. If it names an unknown storage type, the call returns 404.
     * Responses:
     *  - 200: Empty answer: the listed entries no longer appear in the Recent section
     *  - 400: The request body cannot be read, a numeric identifier is not a 32-bit integer, or a third-party file or folder identifier refers to a storage account that is not connected
     *  - 404: A third-party file or folder identifier names a storage type the portal does not know
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteRecent Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-recent/
     *
     *
     * @param baseBatchRequestDto  (optional)
     * @return [Unit]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/recent", hasBody = true)
    suspend fun deleteRecent(@Body baseBatchRequestDto: BaseBatchRequestDto? = null): Response<Unit>

    /**
     * DELETE api/2.0/files/templates
     * Delete template files
     * Deletes files from the personal template list of the calling account. The files themselves stay unchanged.  Any signed-in user can call it, except a guest. A guest gets 403. The call skips files without read access.  The call changes data. You can repeat it with the same body. It returns `true` even when it deletes nothing.  The body is a bare JSON array of file ids. The call returns 400 if the body is not such an array. To add files  to the list, use `POST api/2.0/files/templates`. That call takes an object with `fileIds`, not a bare array.
     * Responses:
     *  - 200: Always true: the files named in the array are no longer templates of the caller
     *  - 400: The body is not a JSON array of file ids
     *  - 403: The caller is a guest
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteTemplates Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-templates/
     *
     *
     * @param deleteTemplateFilesRequestDto The files to take off the template list, by id; this array is the whole request body. Only a file stored in  the portal itself can be a template, which is why an id here is always numeric. (optional)
     * @return [BooleanWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/templates", hasBody = true)
    suspend fun deleteTemplates(@Body deleteTemplateFilesRequestDto: kotlin.collections.List<kotlin.Int>? = null): Response<BooleanWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/xlsx
     * Generate a form answers report
     * Queues a spreadsheet with all answers to a PDF form in a form-filling room. It returns the  task, the original form, and whether the report file is new. Pass the id of the original form, or of an XLSX  or CSV result file in the Complete folder. For a result file, the portal finds the form behind it. Before this  call, start filling the form with `PUT api/2.0/files/file/{fileId}/startfilling`. The form must still be in  the room that started it. Requires a DocSpace admin, or the room role room manager or content creator. Other  callers get 403. It also returns 403 if form filling has not started or the room is not a form-filling room.  The call changes data and queues work. A repeated call during a run returns that run. After the run, a repeated  call rebuilds the spreadsheet in the same file. If that file was deleted or moved, the call creates a new one.  Then `isNewFile` is true. The spreadsheet is not ready when the response arrives. To track it, poll  `GET api/2.0/files/file/{fileId}/xlsx` with the id of the original form. When the task completes, take the file  from the task. If the file or the form behind a result file does not exist, the call returns 404.
     * Responses:
     *  - 200: The generation task, the original form and the new-file flag
     *  - 403: The caller may not update the report, or the file is not a started form of a form-filling room
     *  - 404: The file id, or the original form behind a result file, resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for generateXlsx Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/generate-xlsx/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [XlsxReportResponseWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/xlsx")
    suspend fun generateXlsx(@Path("fileId") fileId: kotlin.Int): Response<XlsxReportResponseWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/formroles
     * Get form roles
     * Returns the roles of a PDF form with the state of each. The roles of earlier turns are complete, and the roles  of later turns are waiting. The role of the current turn is yours to fill, or in progress if its user opened  the form. After a stop, the role where the filling stopped shows as stopped. A form whose filling never  started returns an empty list. Requires read access to the form. Other callers get 403. The call is read-only.  The file must be a PDF form or a filled copy of one, and another file returns 403. If no file has this id, the  call returns 404. To assign the roles, use `POST api/2.0/files/file/{fileId}/formrolemapping`.
     * Responses:
     *  - 200: The roles of the form with the state of each
     *  - 403: The caller has no read access to the form, or the file is not a PDF
     *  - 404: No file with this identifier exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAllFormRoles Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-form-roles/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [FormRoleArrayWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/formroles")
    suspend fun getAllFormRoles(@Path("fileId") fileId: kotlin.Int): Response<FormRoleArrayWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/formroles
     * Get form roles (third-party storage)
     * Returns the roles of a PDF form with the state of each. The roles of earlier turns are complete, and the roles  of later turns are waiting. The role of the current turn is yours to fill, or in progress if its user opened  the form. After a stop, the role where the filling stopped shows as stopped. A form whose filling never  started returns an empty list. Requires read access to the form. Other callers get 403. The call is read-only.  The file must be a PDF form or a filled copy of one, and another file returns 403. If no file has this id, the  call returns 404. To assign the roles, use `POST api/2.0/files/file/{fileId}/formrolemapping`.
     * Responses:
     *  - 200: The roles of the form with the state of each
     *  - 403: The caller has no read access to the form, or the file is not a PDF
     *  - 404: No file with this identifier exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAllFormRoles Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-form-roles/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [FormRoleArrayWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/formroles")
    suspend fun getAllFormRoles(@Path("fileId") fileId: kotlin.String): Response<FormRoleArrayWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/edit/diff
     * Get changes URL
     * Returns what an editor needs to show the changes of one file version. It holds the address, key, and format of  the version, and the same for the version before it. It also holds the address of the changes and a token that  signs the answer for the document service. A `version` of 0 means the current version. Requires the right to  read the file history, which editing access gives. Other callers get 403, including read-only and commenting  access. An anonymous caller and a file in a third-party storage also get 403. The call is read-only. The  fields `changesUrl` and `previous` are set only if the portal stored the changes of the version. An editing  session stores them, and an uploaded version has none. If there is no earlier version, `previous` points to a  blank template. The addresses carry their own time-limited keys. If the file or the version does not exist,  the call returns 404. To list the versions, use `GET api/2.0/files/file/{fileId}/edit/history`.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: The addresses and keys the editor needs to show the changes
     *  - 403: The caller may not read the history of the file, as with an anonymous caller, read-only or commenting access, or a file in a third-party storage, or the file is an encrypted file of a private room
     *  - 404: The file id, or the requested version of it, resolves to nothing
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getEditDiffUrl Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-edit-diff-url/
     *
     *
     * @param fileId The file whose changes are read.
     * @param version The version to show the changes of, as reported by `GET api/2.0/files/file/{fileId}/edit/history`; 0 means the  current version. (optional)
     * @return [EditHistoryDataWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/edit/diff")
    suspend fun getEditDiffUrl(@Path("fileId") fileId: kotlin.Int, @Query("version") version: kotlin.Int? = null): Response<EditHistoryDataWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/edit/diff
     * Get changes URL (third-party storage)
     * Returns what an editor needs to show the changes of one file version. It holds the address, key, and format of  the version, and the same for the version before it. It also holds the address of the changes and a token that  signs the answer for the document service. A `version` of 0 means the current version. Requires the right to  read the file history, which editing access gives. Other callers get 403, including read-only and commenting  access. An anonymous caller and a file in a third-party storage also get 403. The call is read-only. The  fields `changesUrl` and `previous` are set only if the portal stored the changes of the version. An editing  session stores them, and an uploaded version has none. If there is no earlier version, `previous` points to a  blank template. The addresses carry their own time-limited keys. If the file or the version does not exist,  the call returns 404. To list the versions, use `GET api/2.0/files/file/{fileId}/edit/history`.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: The addresses and keys the editor needs to show the changes
     *  - 403: The caller may not read the history of the file, as with an anonymous caller, read-only or commenting access, or a file in a third-party storage, or the file is an encrypted file of a private room
     *  - 404: The file id, or the requested version of it, resolves to nothing
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getEditDiffUrl Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-edit-diff-url/
     *
     *
     * @param fileId The file whose changes are read.
     * @param version The version to show the changes of, as reported by `GET api/2.0/files/file/{fileId}/edit/history`; 0 means the  current version. (optional)
     * @return [EditHistoryDataWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/edit/diff")
    suspend fun getEditDiffUrl(@Path("fileId") fileId: kotlin.String, @Query("version") version: kotlin.Int? = null): Response<EditHistoryDataWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/edit/history
     * Get version history
     * Returns the editing revisions of a file, oldest first. The list has only the versions that a person saved,  without the autosaves of editing sessions. That is how it differs from  `GET api/2.0/files/file/{fileId}/history`. Requires the right to read the file history, which editing access  gives. Other callers get 403, including read-only and commenting access. An anonymous caller and a file in a  third-party storage also get 403. The call is read-only. If no file has this id, the call returns 404. To show  the changes of an entry, use `GET api/2.0/files/file/{fileId}/edit/diff`. To restore an entry, use  `POST api/2.0/files/file/{fileId}/restoreversion`.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: The editing revisions of the file, oldest first
     *  - 403: The caller may not read the history of the file, as with an anonymous caller, read-only or commenting access, or a file in a third-party storage, or the file is an encrypted file of a private room
     *  - 404: The file id resolves to nothing
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getEditHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-edit-history/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [EditHistoryArrayWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/edit/history")
    suspend fun getEditHistory(@Path("fileId") fileId: kotlin.Int): Response<EditHistoryArrayWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/edit/history
     * Get version history (third-party storage)
     * Returns the editing revisions of a file, oldest first. The list has only the versions that a person saved,  without the autosaves of editing sessions. That is how it differs from  `GET api/2.0/files/file/{fileId}/history`. Requires the right to read the file history, which editing access  gives. Other callers get 403, including read-only and commenting access. An anonymous caller and a file in a  third-party storage also get 403. The call is read-only. If no file has this id, the call returns 404. To show  the changes of an entry, use `GET api/2.0/files/file/{fileId}/edit/diff`. To restore an entry, use  `POST api/2.0/files/file/{fileId}/restoreversion`.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: The editing revisions of the file, oldest first
     *  - 403: The caller may not read the history of the file, as with an anonymous caller, read-only or commenting access, or a file in a third-party storage, or the file is an encrypted file of a private room
     *  - 404: The file id resolves to nothing
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getEditHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-edit-history/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [EditHistoryArrayWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/edit/history")
    suspend fun getEditHistory(@Path("fileId") fileId: kotlin.String): Response<EditHistoryArrayWrapper>

    /**
     * GET api/2.0/files/{fileId}/access
     * Get file encryption information
     * Returns the keys that the caller needs to decrypt a file of an end-to-end encrypted private room. The field  `userKeys` holds the key pairs of the caller, and `fileKeys` the file keys issued to the caller. The call never  returns the keys of other users. Requires read access to the file. Other callers get 403. If the file does not  exist, the call also returns 403. The call is read-only. Without a key pair, `userKeys` is null. An empty  `fileKeys` means that no key was issued to the caller, whether or not the file is encrypted. A file in a  third-party storage also returns an empty `fileKeys`. If `fileId` is neither a number nor the id of a  third-party file, the call returns 404. To issue keys, use `PUT api/2.0/files/{fileId}/access`. To manage your  own key pairs, use `api/2.0/privacyroom/keys`.
     * Responses:
     *  - 200: The key pairs of the caller and the file keys issued to them
     *  - 403: The file does not exist, or the caller has no read access to it
     *  - 404: The file id is neither a number nor the id of a file in a known third-party storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getEncryptionInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-encryption-info/
     *
     *
     * @param fileId The file whose encryption keys are read. Only a file in an end-to-end encrypted              private room has any.
     * @return [FileEncryptionInfoWrapper]
     */
    @GET("api/2.0/files/{fileId}/access")
    suspend fun getEncryptionInfo(@Path("fileId") fileId: kotlin.Int): Response<FileEncryptionInfoWrapper>

    /**
     * GET api/2.0/files/{fileId}/access
     * Get file encryption information (third-party storage)
     * Returns the keys that the caller needs to decrypt a file of an end-to-end encrypted private room. The field  `userKeys` holds the key pairs of the caller, and `fileKeys` the file keys issued to the caller. The call never  returns the keys of other users. Requires read access to the file. Other callers get 403. If the file does not  exist, the call also returns 403. The call is read-only. Without a key pair, `userKeys` is null. An empty  `fileKeys` means that no key was issued to the caller, whether or not the file is encrypted. A file in a  third-party storage also returns an empty `fileKeys`. If `fileId` is neither a number nor the id of a  third-party file, the call returns 404. To issue keys, use `PUT api/2.0/files/{fileId}/access`. To manage your  own key pairs, use `api/2.0/privacyroom/keys`.
     * Responses:
     *  - 200: The key pairs of the caller and the file keys issued to them
     *  - 403: The file does not exist, or the caller has no read access to it
     *  - 404: The file id is neither a number nor the id of a file in a known third-party storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getEncryptionInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-encryption-info/
     *
     *
     * @param fileId The file whose encryption keys are read. Only a file in an end-to-end encrypted              private room has any.
     * @return [FileEncryptionInfoWrapper]
     */
    @GET("api/2.0/files/{fileId}/access")
    suspend fun getEncryptionInfo(@Path("fileId") fileId: kotlin.String): Response<FileEncryptionInfoWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/log
     * Get file history
     * Returns the activity log of one file from the portal audit trail. The log shows who renamed, moved, shared,  converted, locked, or edited the file, and when. Requires read access to the file. Other callers get 403. A  file inside an AI project has no log, so the call returns 403 for it to everyone. The call is read-only.  Entries come newest first. The call merges the events of one action into one entry, and its  `related` list holds the others. The response headers carry the total number of entries, not the body. If no  file has this id, the call returns 404. The call returns 400 if `fromDate` or `toDate` has no `Z` or UTC  offset. To read the log of a folder or a room, use `GET api/2.0/files/folder/{folderId}/log`.
     * Responses:
     *  - 200: The activity entries of the file, newest first
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or `fromDate` or `toDate` is not a date and time ending in `Z` or a UTC offset
     *  - 403: The caller has no read access to the file, or the file lies inside an AI project
     *  - 404: No file with this identifier exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFileHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-history/
     *
     *
     * @param fileId The file whose activity log is read; only files stored in the portal itself have one.
     * @param fromDate The earliest moment an entry may have, read in the time zone of the portal; left out, the log starts at the  oldest entry the portal still keeps. (optional)
     * @param toDate The latest moment an entry may have, read in the time zone of the portal; left out, the log ends at the newest  entry. (optional)
     * @param count How many entries one page holds. The number of entries that match the query is reported in the response  headers, not in the body. (optional)
     * @param startIndex How many entries to skip before the page begins, counted from the newest one, so pages are taken by adding the  page size to it. (optional)
     * @return [HistoryArrayWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/log")
    suspend fun getFileHistory(@Path("fileId") fileId: kotlin.Int, @Query("fromDate") fromDate: java.time.OffsetDateTime? = null, @Query("toDate") toDate: java.time.OffsetDateTime? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<HistoryArrayWrapper>

    /**
     * GET api/2.0/files/file/{fileId}
     * Get file information
     * Returns a file with its state for the caller. The state includes the actions that the caller may perform and the  sharing rights that give access. A `version` of -1 means the current version. Requires read access to the file.  Other callers get 403. An anonymous caller without an external link gets 401. The call is read-only. Some files  lie in another person's section, in a folder that the caller cannot read. For them, the answer names the Shared  with me section as the folder. If the file or the version does not exist, the call returns 404. For a caller who  may only fill forms, a form whose filling has not started also returns 404. To read every version, use `GET  api/2.0/files/file/{fileId}/history`. While the end-to-end encrypted rooms app is off, a private room and its  items also return 404.
     * Responses:
     *  - 200: The file as it is stored, with the state it has for the caller
     *  - 401: An anonymous caller has no external link
     *  - 403: The caller cannot read the file
     *  - 404: The file id, or the requested version of it, resolves to nothing, or the file is a PDF form in a form-filling room whose filling has not started and the caller may only fill forms there, or it is a private room or lies in one while the encrypted rooms app is off
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFileInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-info/
     *
     *
     * @param fileId The file to read.
     * @param version The version to read, as reported by `GET api/2.0/files/file/{fileId}/history`; -1, the default, reads the  current version. (optional)
     * @return [FileWrapper]
     */
    @GET("api/2.0/files/file/{fileId}")
    suspend fun getFileInfo(@Path("fileId") fileId: kotlin.Int, @Query("version") version: kotlin.Int? = null): Response<FileWrapper>

    /**
     * GET api/2.0/files/file/{fileId}
     * Get file information (third-party storage)
     * Returns a file with its state for the caller. The state includes the actions that the caller may perform and the  sharing rights that give access. A `version` of -1 means the current version. Requires read access to the file.  Other callers get 403. An anonymous caller without an external link gets 401. The call is read-only. Some files  lie in another person's section, in a folder that the caller cannot read. For them, the answer names the Shared  with me section as the folder. If the file or the version does not exist, the call returns 404. For a caller who  may only fill forms, a form whose filling has not started also returns 404. To read every version, use `GET  api/2.0/files/file/{fileId}/history`. While the end-to-end encrypted rooms app is off, a private room and its  items also return 404.
     * Responses:
     *  - 200: The file as it is stored, with the state it has for the caller
     *  - 401: An anonymous caller has no external link
     *  - 403: The caller cannot read the file
     *  - 404: The file id, or the requested version of it, resolves to nothing, or the file is a PDF form in a form-filling room whose filling has not started and the caller may only fill forms there, or it is a private room or lies in one while the encrypted rooms app is off
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFileInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-info/
     *
     *
     * @param fileId The file to read.
     * @param version The version to read, as reported by `GET api/2.0/files/file/{fileId}/history`; -1, the default, reads the  current version. (optional)
     * @return [ThirdPartyFileWrapper]
     */
    @GET("api/2.0/files/file/{fileId}")
    suspend fun getFileInfo(@Path("fileId") fileId: kotlin.String, @Query("version") version: kotlin.Int? = null): Response<ThirdPartyFileWrapper>

    /**
     * GET api/2.0/files/file/{id}/links
     * Get file external links
     * Returns the external links of a file. Requires read access to the file. Other callers get 403. A caller who  cannot share the file gets no links, except in a public room, where reading links is enough. In a private room,  the room owner and room managers see the links of its files. The call is read-only. The response headers carry  the total number of links, not the body. A file without links returns an empty list. The list includes the  primary link after `GET api/2.0/files/file/{id}/link` creates it. For a PDF form in a form-filling room, the  call adds the link of the room at the end. If no file has this id, the call returns 404. If `count` is outside  its allowed range, the call returns 400. To change or revoke a link, use `PUT api/2.0/files/file/{id}/links`  with its id.
     * Responses:
     *  - 200: The external links of the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller cannot read the file
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFileLinks Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-links/
     *
     *
     * @param id The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @param count How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. (optional)
     * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
     * @return [FileShareArrayWrapper]
     */
    @GET("api/2.0/files/file/{id}/links")
    suspend fun getFileLinks(@Path("id") id: kotlin.Int, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<FileShareArrayWrapper>

    /**
     * GET api/2.0/files/file/{id}/links
     * Get file external links (third-party storage)
     * Returns the external links of a file. Requires read access to the file. Other callers get 403. A caller who  cannot share the file gets no links, except in a public room, where reading links is enough. In a private room,  the room owner and room managers see the links of its files. The call is read-only. The response headers carry  the total number of links, not the body. A file without links returns an empty list. The list includes the  primary link after `GET api/2.0/files/file/{id}/link` creates it. For a PDF form in a form-filling room, the  call adds the link of the room at the end. If no file has this id, the call returns 404. If `count` is outside  its allowed range, the call returns 400. To change or revoke a link, use `PUT api/2.0/files/file/{id}/links`  with its id.
     * Responses:
     *  - 200: The external links of the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller cannot read the file
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFileLinks Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-links/
     *
     *
     * @param id The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @param count How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. (optional)
     * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
     * @return [FileShareArrayWrapper]
     */
    @GET("api/2.0/files/file/{id}/links")
    suspend fun getFileLinks(@Path("id") id: kotlin.String, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<FileShareArrayWrapper>

    /**
     * GET api/2.0/files/file/{id}/link
     * Get the file primary external link
     * Returns the primary external link of a file, and creates it on the first call if the file has none. The new link  has read rights, no password, and no expiration date. For a PDF form in a form-filling room, the call returns  the link of the room. Requires the right to share the file, which its author and a room manager have. Other  callers get 403. In a private room, only the room owner and room managers get the link. There the call never  creates one. If the file has no link, it returns 403. An anonymous caller gets 401. The call changes data only  on the first call, and later calls return the same link. If the primary link was revoked, the call returns 404  and does not create it again. The address is in `sharedTo.shareLink`. If `count` is outside its allowed range,  the call returns 400. To list all links of the file, use `GET api/2.0/files/file/{id}/links`.
     * Responses:
     *  - 200: The primary external link of the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 401: An anonymous caller has no external link
     *  - 403: The caller may not share the file
     *  - 404: The file does not exist, or its primary link was revoked
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFilePrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-primary-external-link/
     *
     *
     * @param id The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @param count How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. (optional)
     * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
     * @return [FileShareWrapper]
     */
    @GET("api/2.0/files/file/{id}/link")
    suspend fun getFilePrimaryExternalLink(@Path("id") id: kotlin.Int, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<FileShareWrapper>

    /**
     * GET api/2.0/files/file/{id}/link
     * Get the file primary external link (third-party storage)
     * Returns the primary external link of a file, and creates it on the first call if the file has none. The new link  has read rights, no password, and no expiration date. For a PDF form in a form-filling room, the call returns  the link of the room. Requires the right to share the file, which its author and a room manager have. Other  callers get 403. In a private room, only the room owner and room managers get the link. There the call never  creates one. If the file has no link, it returns 403. An anonymous caller gets 401. The call changes data only  on the first call, and later calls return the same link. If the primary link was revoked, the call returns 404  and does not create it again. The address is in `sharedTo.shareLink`. If `count` is outside its allowed range,  the call returns 400. To list all links of the file, use `GET api/2.0/files/file/{id}/links`.
     * Responses:
     *  - 200: The primary external link of the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 401: An anonymous caller has no external link
     *  - 403: The caller may not share the file
     *  - 404: The file does not exist, or its primary link was revoked
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFilePrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-primary-external-link/
     *
     *
     * @param id The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @param count How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. (optional)
     * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
     * @return [FileShareWrapper]
     */
    @GET("api/2.0/files/file/{id}/link")
    suspend fun getFilePrimaryExternalLink(@Path("id") id: kotlin.String, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<FileShareWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/history
     * Get file versions
     * Returns every stored version of a file, newest first, each in the shape of a file. Unlike the list of  `GET api/2.0/files/file/{fileId}/edit/history`, this list includes the autosaves of editing sessions. Requires  the right to read the file history. Other callers get 403, including a DocSpace admin with only read access  and an anonymous caller. In a room, a room manager and a content creator have this right. In a personal  section, editing access is enough. The call is read-only. If no file has this id, the call also returns 403.  If `fileId` is neither a number nor the id of a third-party file, the call returns 404. To restore a version,  use `POST api/2.0/files/file/{fileId}/restoreversion`. To close or reopen a revision group, use  `PUT api/2.0/files/file/{fileId}/history`.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: Every stored version of the file, newest first
     *  - 403: The caller may not read the history of the file, or the file id resolves to nothing, or the file is an encrypted file of a private room
     *  - 404: The file id is neither a number nor the id of a file in a known third-party storage
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFileVersionInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-version-info/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [FileArrayWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/history")
    suspend fun getFileVersionInfo(@Path("fileId") fileId: kotlin.Int): Response<FileArrayWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/history
     * Get file versions (third-party storage)
     * Returns every stored version of a file, newest first, each in the shape of a file. Unlike the list of  `GET api/2.0/files/file/{fileId}/edit/history`, this list includes the autosaves of editing sessions. Requires  the right to read the file history. Other callers get 403, including a DocSpace admin with only read access  and an anonymous caller. In a room, a room manager and a content creator have this right. In a personal  section, editing access is enough. The call is read-only. If no file has this id, the call also returns 403.  If `fileId` is neither a number nor the id of a third-party file, the call returns 404. To restore a version,  use `POST api/2.0/files/file/{fileId}/restoreversion`. To close or reopen a revision group, use  `PUT api/2.0/files/file/{fileId}/history`.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: Every stored version of the file, newest first
     *  - 403: The caller may not read the history of the file, or the file id resolves to nothing, or the file is an encrypted file of a private room
     *  - 404: The file id is neither a number nor the id of a file in a known third-party storage
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFileVersionInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-version-info/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [ThirdPartyFileArrayWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/history")
    suspend fun getFileVersionInfo(@Path("fileId") fileId: kotlin.String): Response<ThirdPartyFileArrayWrapper>

    /**
     * GET api/2.0/files/file/fillresult
     * Get form-filling result
     * Returns the result of a completed form-filling session. It holds the filled copy, the original form, and the  submission number in the room. It also holds the room and the account that started the filling. Anyone can  call it without signing in. The session id in `fillingSessionId` is the only secret. The call is read-only.  The portal keeps the result only for a limited time after the filling ends. So request it soon after the  document service reports the session id. The call returns 404 for a session that never completed, has expired,  or has a wrong format. If `fillingSessionId` is missing, the call returns 400. To read the filled copy, use  `GET api/2.0/files/file/{fileId}`.
     * Responses:
     *  - 200: The result of the completed form-filling session
     *  - 400: The `fillingSessionId` is missing or empty
     *  - 404: No completed form-filling session with this identifier is remembered
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFillResult Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-fill-result/
     *
     *
     * @param fillingSessionId The identifier of the finished filling session, the value the document service reports when the filling ends.  The portal remembers it only for a while afterwards, so an older session is answered as not found. (optional)
     * @return [FillingFormResultWrapper]
     */
    @GET("api/2.0/files/file/fillresult")
    suspend fun getFillResult(@Query("fillingSessionId") fillingSessionId: kotlin.String? = null): Response<FillingFormResultWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/submissions
     * Get form submission results
     * Returns all submissions of a PDF form. The field `metadata` describes the form fields in layout order, and  `submissions` has one record per completed copy. The call returns only the submissions of the version that is  being filled now. The spreadsheet report of `POST api/2.0/files/file/{fileId}/xlsx` covers every version, one  sheet per group of versions with the same fields. Requires read access to the form. Other callers get 403.  The call is read-only. The call also returns 403 if the file does not exist or is not a PDF form. It returns  403 if the filling never started, the file is a filled copy, or the form left its room. To read the roles and  whose turn it is, use `GET api/2.0/files/file/{fileId}/formroles`.
     * Responses:
     *  - 200: The submissions collected for the form, with the description of its fields
     *  - 403: The form does not exist or is not a PDF, the caller has no read access to it, its filling has not started, it is a copy rather than the original form, or it lies outside the room its filling was started in
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFormSubmissions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-form-submissions/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [FormSubmissionsWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/submissions")
    suspend fun getFormSubmissions(@Path("fileId") fileId: kotlin.Int): Response<FormSubmissionsWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/presigned
     * Get a signed download address
     * Returns a direct download URL of the current file content and a signature token for the document service. The  portal rewrites the URL to the host that the document service can reach. So a browser may not reach this URL.  The response also has the file extension, with the leading dot. Requires read access to the file. Other  callers get 403. The call is read-only. Each call creates a new URL and token. Request them again after a  token expires. If the file does not exist, the call returns 404. To get a link for a person, use  `GET api/2.0/files/file/{fileId}/presigneduri`.
     * Responses:
     *  - 200: The download address of the file with its signature token
     *  - 403: The caller cannot read the file
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPresignedFileUri Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-presigned-file-uri/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [FileLinkWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/presigned")
    suspend fun getPresignedFileUri(@Path("fileId") fileId: kotlin.Int): Response<FileLinkWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/presigned
     * Get a signed download address (third-party storage)
     * Returns a direct download URL of the current file content and a signature token for the document service. The  portal rewrites the URL to the host that the document service can reach. So a browser may not reach this URL.  The response also has the file extension, with the leading dot. Requires read access to the file. Other  callers get 403. The call is read-only. Each call creates a new URL and token. Request them again after a  token expires. If the file does not exist, the call returns 404. To get a link for a person, use  `GET api/2.0/files/file/{fileId}/presigneduri`.
     * Responses:
     *  - 200: The download address of the file with its signature token
     *  - 403: The caller cannot read the file
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPresignedFileUri Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-presigned-file-uri/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [FileLinkWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/presigned")
    suspend fun getPresignedFileUri(@Path("fileId") fileId: kotlin.String): Response<FileLinkWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/presigneduri
     * Get file download link
     * Returns a download address for the current version of a file as a plain string. The address carries a  time-limited key, so an app that cannot sign in can download the file. Requires read access to the file. Other  callers get 403. The call is read-only, but each call creates a new key. The address stops working when its  key expires. It keeps the version that was current when the call built it. To download the content, follow the  address. If no file has this id, the call returns 404. For a caller who may only fill forms, a form whose  filling has not started returns 400. For an address that the document service signs, use  `GET api/2.0/files/file/{fileId}/presigned`.
     * Responses:
     *  - 200: The download address of the current file version
     *  - 400: The file is a PDF form in a form-filling room whose filling has not started, and the caller may only fill forms there
     *  - 403: The caller cannot read the file
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPresignedUri Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-presigned-uri/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [StringWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/presigneduri")
    suspend fun getPresignedUri(@Path("fileId") fileId: kotlin.Int): Response<StringWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/presigneduri
     * Get file download link (third-party storage)
     * Returns a download address for the current version of a file as a plain string. The address carries a  time-limited key, so an app that cannot sign in can download the file. Requires read access to the file. Other  callers get 403. The call is read-only, but each call creates a new key. The address stops working when its  key expires. It keeps the version that was current when the call built it. To download the content, follow the  address. If no file has this id, the call returns 404. For a caller who may only fill forms, a form whose  filling has not started returns 400. For an address that the document service signs, use  `GET api/2.0/files/file/{fileId}/presigned`.
     * Responses:
     *  - 200: The download address of the current file version
     *  - 400: The file is a PDF form in a form-filling room whose filling has not started, and the caller may only fill forms there
     *  - 403: The caller cannot read the file
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPresignedUri Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-presigned-uri/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [StringWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/presigneduri")
    suspend fun getPresignedUri(@Path("fileId") fileId: kotlin.String): Response<StringWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/protectusers
     * Get users for document protection
     * Returns the users the file is shared with, to pick who can still edit a protected document. The list comes  from the whole access list of the file, including access from the room. Groups expand into their members. The  list excludes explicit denials, the caller, and deleted accounts. It is sorted by display name. For a file in  the legacy project storage, the list is empty. Any signed-in user can call it, except a guest. A guest  gets 403. An anonymous caller gets an empty response. The call is read-only. If the file does not exist, the  call also returns 403. To get the readers to mention in the editor, use  `GET api/2.0/files/file/{fileId}/sharedusers`.
     * Responses:
     *  - 200: The users the file is shared with, ordered by display name
     *  - 403: The caller is a guest, or the file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getProtectedFileUsers Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-protected-file-users/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [MentionArrayWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/protectusers")
    suspend fun getProtectedFileUsers(@Path("fileId") fileId: kotlin.Int): Response<MentionArrayWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/protectusers
     * Get users for document protection (third-party storage)
     * Returns the users the file is shared with, to pick who can still edit a protected document. The list comes  from the whole access list of the file, including access from the room. Groups expand into their members. The  list excludes explicit denials, the caller, and deleted accounts. It is sorted by display name. For a file in  the legacy project storage, the list is empty. Any signed-in user can call it, except a guest. A guest  gets 403. An anonymous caller gets an empty response. The call is read-only. If the file does not exist, the  call also returns 403. To get the readers to mention in the editor, use  `GET api/2.0/files/file/{fileId}/sharedusers`.
     * Responses:
     *  - 200: The users the file is shared with, ordered by display name
     *  - 403: The caller is a guest, or the file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getProtectedFileUsers Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-protected-file-users/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [MentionArrayWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/protectusers")
    suspend fun getProtectedFileUsers(@Path("fileId") fileId: kotlin.String): Response<MentionArrayWrapper>

    /**
     * POST api/2.0/files/file/referencedata
     * Resolve a spreadsheet reference
     * Resolves a reference from a formula in one spreadsheet to another document. It returns the data that the  document service needs to read that document. The data has the title, download URL, file type, document key,  editor link, and signature token. First, the call looks up `fileKey` as a file id in the portal that  `instanceId` names. Then, it looks for `path` among the files in the folder of `sourceFileId`. Then, it reads  the file id from `link`, including short links. The first match wins. The call does not resolve a link outside  this portal and returns it as the URL. Requires read access to the referenced file. Other callers get 403. For a  `path` lookup, the call also checks read access to the source file and its folder. It also returns 403  for an encrypted file or a file in a private room. The call is read-only. If nothing resolves, the call  returns 200 with `error` set and the other fields empty. So read `error` before you use other fields. The call  returns 400 if the body has no `fileKey` or `instanceId`.
     * Responses:
     *  - 200: The reference descriptor, or the same object with the error text set when nothing resolved
     *  - 400: The request body cannot be read or has no `fileKey` or `instanceId`
     *  - 403: The caller cannot read the source file, its folder or the referenced file
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getReferenceData Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-reference-data/
     *
     *
     * @param getReferenceDataDto  (optional)
     * @return [FileReferenceWrapper]
     */
    @POST("api/2.0/files/file/referencedata")
    suspend fun getReferenceData(@Body getReferenceDataDto: GetReferenceDataDto? = null): Response<FileReferenceWrapper>

    /**
     * GET api/2.0/files/templategallery/available
     * Check the template gallery
     * Returns whether the catalog page of the template gallery answers the server with a success status. Call it when  the gallery opens. If it returns `false`, show the gallery as  unavailable and do not offer its templates. The check does not ask for the template files. They can be on  another host. Any signed-in user can call it. Other callers get 401. The  call is read-only. The server keeps a `true` for 10 minutes for all portals of the installation. A failed check  keeps a known `true` for a day after the gallery last answered, however many checks fail. Without a shared  cache, each server process keeps its own answers, and a restart forgets them. With nothing known, a failed check  returns `false`. The server process that checked keeps that `false` for up to 1 minute. After 200 ms of waiting  for a refresh, the call can return an expired answer of the last day. A process may then return its own `false`  while another process got `true` more than 10 minutes ago. The request to the gallery times out after 4 seconds.  Without a configured gallery, the call returns `false` without asking. The same holds without a trusted address  for the gallery's files. The answer is not a promise that a template can be created. The server counts  download requests per host of the template files over 30 seconds. A request fails if it times out  or fails before a valid answer. The server stops asking that host for 30 seconds after a failed request. This happens when  at least half of 5 or more requests failed. Meanwhile, `POST api/2.0/files/{folderId}/file` with a `formUrl`  fails, while this call can still return `true`.
     * Responses:
     *  - 200: `true` when the catalog page of the gallery answered with a success status, `false` when no gallery or no trusted address of its files is configured, or the page has failed to answer and the server knows no `true` from the last day; while a slow check runs, also a process's own earlier `false`
     *  - 401: The caller is not signed in
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTemplateGalleryAvailable Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-template-gallery-available/
     *
     *
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/files/templategallery/available")
    suspend fun getTemplateGalleryAvailable(): Response<BooleanWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/xlsx
     * Get form report generation status
     * Returns the state of the form answers spreadsheet that `POST api/2.0/files/file/{fileId}/xlsx` queued. Pass  the id of the original form, not of the spreadsheet. The portal keeps one run per portal, caller, and form. So  the call returns only the own run of the caller. The response has the completion flag, the progress, and the  error text of a failed run. Once the file exists, it also has its id, name, and URL. If no run exists for this  caller and form, the response is empty. This is normal before the first run. Any signed-in user can call it.  The portal checks access when it queues the run, not here. The call is read-only. This is the call to poll.  Repeat it until `isCompleted` is true.
     * Responses:
     *  - 200: The state of the report generation task, or nothing when no run is on record
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getXlsx Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-xlsx/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [DocumentBuilderTaskWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/xlsx")
    suspend fun getXlsx(@Path("fileId") fileId: kotlin.Int): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/isformpdf
     * Check the PDF file
     * Returns `true` if a file is a PDF form made in the editors, and `false` otherwise. Requires read access to the  file. Other callers get 403. The call is read-only. The call reads the start of the file and looks for the  mark that the editors write into their forms. So an ordinary PDF and a PDF form from other software return  `false`. A file without the PDF extension returns `false` without a read. Form filling can start only for a  file that returns `true`. To read the state of the filling, use `GET api/2.0/files/file/{fileId}/formroles`.  If no file has this id, the call returns 404.
     * Responses:
     *  - 200: True when the file is a PDF form made in the editors, false otherwise
     *  - 403: The caller cannot read the file
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for isFormPDF Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/is-form-pdf/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/isformpdf")
    suspend fun isFormPDF(@Path("fileId") fileId: kotlin.Int): Response<BooleanWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/isformpdf
     * Check the PDF file (third-party storage)
     * Returns `true` if a file is a PDF form made in the editors, and `false` otherwise. Requires read access to the  file. Other callers get 403. The call is read-only. The call reads the start of the file and looks for the  mark that the editors write into their forms. So an ordinary PDF and a PDF form from other software return  `false`. A file without the PDF extension returns `false` without a read. Form filling can start only for a  file that returns `true`. To read the state of the filling, use `GET api/2.0/files/file/{fileId}/formroles`.  If no file has this id, the call returns 404.
     * Responses:
     *  - 200: True when the file is a PDF form made in the editors, false otherwise
     *  - 403: The caller cannot read the file
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for isFormPDF Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/is-form-pdf/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/isformpdf")
    suspend fun isFormPDF(@Path("fileId") fileId: kotlin.String): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/lock
     * Lock a file
     * Locks a file so that only its owner and room managers can change it, or removes the lock. It returns the file  with its lock state. With `lockFile=true`, the call removes all other users from the editing session of the  file. The lock then blocks editing, renaming, and deleting for everyone except its owner and room managers. With  `lockFile=false`, the call adds a note about the unlock to the comment of the current version. A file in a  third-party storage gets no note. Requires the right to lock the file, which a room manager and a content  creator have. Other callers get 403. A file in the trash also returns 403. Only a room manager can remove a lock  that another user set. The call changes data. You can repeat it with the same body. A repeated call changes  nothing and returns the file again. If no file has this id, the call returns 404.  An encrypted file of a private room returns 403 for every caller.  Raises the `file.updated` webhook on every call, even one that changes nothing, and twice for an unlock in portal storage.
     * Responses:
     *  - 200: The file with its lock state as it now stands
     *  - 403: The caller may not lock or unlock the file, or the file is an encrypted file of a private room
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for lockFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/lock-file/
     *
     *
     * @param fileId The file to lock or unlock.
     * @param lockFileRequest The lock state to reach.
     * @return [FileWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}/lock")
    suspend fun lockFile(@Path("fileId") fileId: kotlin.Int, @Body lockFileRequest: LockFileRequest): Response<FileWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/lock
     * Lock a file (third-party storage)
     * Locks a file so that only its owner and room managers can change it, or removes the lock. It returns the file  with its lock state. With `lockFile=true`, the call removes all other users from the editing session of the  file. The lock then blocks editing, renaming, and deleting for everyone except its owner and room managers. With  `lockFile=false`, the call adds a note about the unlock to the comment of the current version. A file in a  third-party storage gets no note. Requires the right to lock the file, which a room manager and a content  creator have. Other callers get 403. A file in the trash also returns 403. Only a room manager can remove a lock  that another user set. The call changes data. You can repeat it with the same body. A repeated call changes  nothing and returns the file again. If no file has this id, the call returns 404.  An encrypted file of a private room returns 403 for every caller.  Raises the `file.updated` webhook on every call, even one that changes nothing, and twice for an unlock in portal storage.
     * Responses:
     *  - 200: The file with its lock state as it now stands
     *  - 403: The caller may not lock or unlock the file, or the file is an encrypted file of a private room
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for lockFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/lock-file/
     *
     *
     * @param fileId The file to lock or unlock.
     * @param lockFileRequest The lock state to reach.
     * @return [ThirdPartyFileWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}/lock")
    suspend fun lockFile(@Path("fileId") fileId: kotlin.String, @Body lockFileRequest: LockFileRequest): Response<ThirdPartyFileWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/manageformfilling
     * Perform form filling action
     * Changes the filling state of a PDF form as `action` sets. In a form-filling room, `Start` (2) opens the form  for filling to members who may only fill forms. If the form version differs from the one that `Edit`  remembered, `Start` also deletes the drafts of the previous round. The action `Stop` (0) stops the filling.  In a virtual data room, it records who stopped it and at which role. It also notifies the users of the other  roles. In a form-filling room, `Stop` closes the form for filling. The action `Resume` (1) continues a stopped  filling and clears that record. The action `Edit` (3) returns the form to editing, closes it for filling, and  remembers the version.  The call reads the form id only from `formId` in the body. Send the same value in the route. The form must be  a PDF in a room. The action `Start` requires the right to start the filling, which a room manager and a  content creator have. Other callers get 403. Only a room manager can stop a filling that another user started.  A content creator gets 403 there. In a form-filling room, `Edit` requires editing access to the form. The call  changes data. You can repeat `Resume` and `Edit` with the same body. A repeated `Stop` returns 403 in a  virtual data room and changes nothing in a form-filling room. Do not repeat `Start` in a form-filling room. A  repeat can delete the drafts that users started after the first call. In a virtual data room the action waits  for the active fill. If the lock wait expires (30 seconds by default), the call returns 503 and can be retried. If the body has no `formId`, the call  returns 400. If `action` is not a known value, the call returns 403. To read the resulting state, use  `GET api/2.0/files/file/{fileId}/formroles`.  Raises the `form.stopped` webhook for every `Stop`, even a repeated one, and for `Edit` that ends a started filling.
     * Responses:
     *  - 200: The action was applied to the form
     *  - 400: The request body cannot be read or has no `formId`
     *  - 403: The form does not exist, is not a PDF or lies outside a room, the caller may not start or stop its filling or, in a form-filling room, put it back into editing, or `action` is not one of the known values
     *  - 503: The virtual data room form is busy. Try again later.
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for manageFormFilling Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/manage-form-filling/
     *
     *
     * @param fileId The form the action applies to. Send the same value as the `formId` of the request body, which is the one the handler reads.
     * @param manageFormFillingDto  (optional)
     * @return [Unit]
     */
    @PUT("api/2.0/files/file/{fileId}/manageformfilling")
    suspend fun manageFormFilling(@Path("fileId") fileId: kotlin.String, @Body manageFormFillingDto: ManageFormFillingDto? = null): Response<Unit>

    /**
     * GET api/2.0/files/file/{fileId}/openedit
     * Get the editor configuration
     * Returns the editor configuration of the file. It holds the document data, the editor mode, the caller's  permissions, the callback URL, and the signature token. To open a past version, pass `version`. Without access  to the file history, the call then returns 403. For a PDF form, the room type sets the mode and can overrule  the request. A form from the templates folder opens read-only. Outside the mobile layout, it also opens  embedded. In a form-filling room, `edit` true stops the filling of the form for a caller who can edit it. If a  storage quota is exceeded, the configuration is read-only and names the exceeded scope. In a private room, the  configuration includes the encryption keys of the caller. Requires read access to the file through an  account or an external link. Other callers get 403. The call works without payment. The call is read-only,  except when it stops form filling. The call also returns 403 if the file is in Trash. If the file or version does  not exist, it returns 404. If the editors cannot open the format, it returns 415.  Raises the `form.stopped` webhook when `edit` true stops the filling of a form in a form-filling room.
     * Responses:
     *  - 200: The editor configuration for the requested file and mode
     *  - 403: The caller cannot read the file, asked for a past version without access to the file history, or the file is in Trash
     *  - 404: The file id, or the requested version of it, resolves to nothing
     *  - 415: The file is in a format the editors can neither edit nor open for viewing, or it is an encrypted file of a private room and the connected document server cannot work with encrypted files
     *  - 502: The third-party storage that holds the file could not deliver it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for openEditFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/open-edit-file/
     *
     *
     * @param fileId The file the editor configuration is built for. Take the id from a folder listing such as  `GET api/2.0/files/{folderId}`.
     * @param version Which entry of the file history to open, numbered the way the file versions are. Left out, the current  revision is opened; naming a version requires access to the history of the file. (optional)
     * @param view Asks for a read-only configuration. Left off, the configuration is built for editing as far as the caller's  rights and the room the file lies in allow. (optional)
     * @param editorType Which editor layout the configuration is built for: the full desktop interface, the reduced mobile one, or the  embedded viewer meant to be framed inside another page. (optional)
     * @param edit Asks for editing rather than viewing; the room the file lies in may still turn the request into viewing or  into filling. (optional)
     * @param fill Asks for a PDF form to open for filling out rather than for editing. It has no effect on a file that is not a  form. (optional)
     * @return [ConfigurationWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/openedit")
    suspend fun openEditFile(@Path("fileId") fileId: kotlin.Int, @Query("version") version: kotlin.Int? = null, @Query("view") view: kotlin.Boolean? = null, @Query("editorType") editorType: EditorType? = null, @Query("edit") edit: kotlin.Boolean? = null, @Query("fill") fill: kotlin.Boolean? = null): Response<ConfigurationWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/openedit
     * Get the editor configuration (third-party storage)
     * Returns the editor configuration of the file. It holds the document data, the editor mode, the caller's  permissions, the callback URL, and the signature token. To open a past version, pass `version`. Without access  to the file history, the call then returns 403. For a PDF form, the room type sets the mode and can overrule  the request. A form from the templates folder opens read-only. Outside the mobile layout, it also opens  embedded. In a form-filling room, `edit` true stops the filling of the form for a caller who can edit it. If a  storage quota is exceeded, the configuration is read-only and names the exceeded scope. In a private room, the  configuration includes the encryption keys of the caller. Requires read access to the file through an  account or an external link. Other callers get 403. The call works without payment. The call is read-only,  except when it stops form filling. The call also returns 403 if the file is in Trash. If the file or version does  not exist, it returns 404. If the editors cannot open the format, it returns 415.  Raises the `form.stopped` webhook when `edit` true stops the filling of a form in a form-filling room.
     * Responses:
     *  - 200: The editor configuration for the requested file and mode
     *  - 403: The caller cannot read the file, asked for a past version without access to the file history, or the file is in Trash
     *  - 404: The file id, or the requested version of it, resolves to nothing
     *  - 415: The file is in a format the editors can neither edit nor open for viewing, or it is an encrypted file of a private room and the connected document server cannot work with encrypted files
     *  - 502: The third-party storage that holds the file could not deliver it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for openEditFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/open-edit-file/
     *
     *
     * @param fileId The file the editor configuration is built for. Take the id from a folder listing such as  `GET api/2.0/files/{folderId}`.
     * @param version Which entry of the file history to open, numbered the way the file versions are. Left out, the current  revision is opened; naming a version requires access to the history of the file. (optional)
     * @param view Asks for a read-only configuration. Left off, the configuration is built for editing as far as the caller's  rights and the room the file lies in allow. (optional)
     * @param editorType Which editor layout the configuration is built for: the full desktop interface, the reduced mobile one, or the  embedded viewer meant to be framed inside another page. (optional)
     * @param edit Asks for editing rather than viewing; the room the file lies in may still turn the request into viewing or  into filling. (optional)
     * @param fill Asks for a PDF form to open for filling out rather than for editing. It has no effect on a file that is not a  form. (optional)
     * @return [ThirdPartyConfigurationWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/openedit")
    suspend fun openEditFile(@Path("fileId") fileId: kotlin.String, @Query("version") version: kotlin.Int? = null, @Query("view") view: kotlin.Boolean? = null, @Query("editorType") editorType: EditorType? = null, @Query("edit") edit: kotlin.Boolean? = null, @Query("fill") fill: kotlin.Boolean? = null): Response<ThirdPartyConfigurationWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/restoreversion
     * Restore a file version
     * Restores an earlier version of a file and returns the editing revisions after the restore. The call stores the  content of the version again as a new version, with a comment that names it. The versions in between stay.  With `url`, the call takes the content from that address instead. The document service uses it to return a  document with some changes rolled back. Requires the right to change the version history. Other callers  get 403, including an anonymous caller. With `url`, the call also requires editing access. The call changes  data. Do not repeat it. Each call adds another version. The call deletes the links to drafts of the file. It  marks the file as new for the other users who can read it. If `version` is missing or is the current version,  the call returns 400. Without `url`, a `version` above the current one copies the current version. If the file  or the version does not exist, the call returns 404. If the content exceeds  the storage quota, the call returns 402. A file that another user locked also returns 403. Without `url`, the  call does not work for an encrypted file or a file that someone is editing. It also does not work for a file in  the trash or on a third-party storage.  Raises the `file.updated` webhook.
     * Responses:
     *  - 200: The editing revisions of the file after the restore
     *  - 400: The version is missing or is already the current one, `url` is not an absolute address, or the document service refuses to convert the content at `url`
     *  - 402: The restored content does not fit into the storage quota
     *  - 403: The caller may not change the version history of the file, the file is locked by somebody else, or, with `url`, may not edit the file or the file is being edited
     *  - 404: The file id or the requested version resolves to nothing
     *  - 502: With `url`, the address did not answer or answered with an error, or the document service failed to convert the content
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for restoreFileVersion Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-file-version/
     *
     *
     * @param fileId The file whose version is restored.
     * @param version The version to restore, as reported by `GET api/2.0/files/file/{fileId}/edit/history`. It has to name an  existing version that is not the current one. (optional)
     * @param url The address the content of the new version is fetched from instead of the stored version, which is how the  document service hands back a document with a set of changes rolled back; left out, the stored version is  used. (optional)
     * @return [EditHistoryArrayWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/restoreversion")
    suspend fun restoreFileVersion(@Path("fileId") fileId: kotlin.Int, @Query("version") version: kotlin.Int? = null, @Query("url") url: kotlin.String? = null): Response<EditHistoryArrayWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/restoreversion
     * Restore a file version (third-party storage)
     * Restores an earlier version of a file and returns the editing revisions after the restore. The call stores the  content of the version again as a new version, with a comment that names it. The versions in between stay.  With `url`, the call takes the content from that address instead. The document service uses it to return a  document with some changes rolled back. Requires the right to change the version history. Other callers  get 403, including an anonymous caller. With `url`, the call also requires editing access. The call changes  data. Do not repeat it. Each call adds another version. The call deletes the links to drafts of the file. It  marks the file as new for the other users who can read it. If `version` is missing or is the current version,  the call returns 400. Without `url`, a `version` above the current one copies the current version. If the file  or the version does not exist, the call returns 404. If the content exceeds  the storage quota, the call returns 402. A file that another user locked also returns 403. Without `url`, the  call does not work for an encrypted file or a file that someone is editing. It also does not work for a file in  the trash or on a third-party storage.  Raises the `file.updated` webhook.
     * Responses:
     *  - 200: The editing revisions of the file after the restore
     *  - 400: The version is missing or is already the current one, `url` is not an absolute address, or the document service refuses to convert the content at `url`
     *  - 402: The restored content does not fit into the storage quota
     *  - 403: The caller may not change the version history of the file, the file is locked by somebody else, or, with `url`, may not edit the file or the file is being edited
     *  - 404: The file id or the requested version resolves to nothing
     *  - 502: With `url`, the address did not answer or answered with an error, or the document service failed to convert the content
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for restoreFileVersion Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-file-version/
     *
     *
     * @param fileId The file whose version is restored.
     * @param version The version to restore, as reported by `GET api/2.0/files/file/{fileId}/edit/history`. It has to name an  existing version that is not the current one. (optional)
     * @param url The address the content of the new version is fetched from instead of the stored version, which is how the  document service hands back a document with a set of changes rolled back; left out, the stored version is  used. (optional)
     * @return [EditHistoryArrayWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/restoreversion")
    suspend fun restoreFileVersion(@Path("fileId") fileId: kotlin.String, @Query("version") version: kotlin.Int? = null, @Query("url") url: kotlin.String? = null): Response<EditHistoryArrayWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/saveediting
     * Save edited file content
     * Replaces the content of a file with an edited copy and returns the file. Send the content as the `File` part  of a `multipart/form-data` body. Without that part, the call saves the raw request body. An empty body then  empties the file. The call does not download content from `downloadUri`. It reads only the extension from it,  when `fileExtension` is empty. If `fileExtension` differs from the stored format, the portal converts the  content. If a third-party storage cannot convert it, the portal saves a renamed copy. Requires editing access  to the file. Other callers get 403. The call changes data. Do not repeat it. Each call adds a version. If the  last save of the file was an autosave, the call replaces that version instead. With `forcesave` true, the call  saves an autosave and keeps the editing session open. Without it, the call closes a session opened with  `editingAlone` true. The call returns 403 if the file is locked by another user, is in Trash, or is encrypted.  It also returns 403 for a file in a private room. Without `forcesave`, it also returns 403 while the file is  open for co-editing. If the file does not exist, the call returns 404. If a string `fileId` points to a storage  account that is not connected, the call returns 400. If the content exceeds the storage quota, it returns 402.  For large content, use `POST api/2.0/files/file/{fileId}/edit_session`.  If the file is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.updated` webhook for the saved file, also for a renamed copy in third-party storage, never `file.created`.
     * Responses:
     *  - 200: The file is saved and the stored version is returned
     *  - 400: A form field has the wrong type, or a third-party file identifier refers to a storage account that is not connected, or the connected storage other than SharePoint that holds the file has no free space left in its own account; free up space there and repeat the call
     *  - 402: The content does not fit into the portal's storage quota, even with the overshoot allowed for editor saves
     *  - 403: The caller cannot edit the file, or it is locked, in Trash, or open in somebody else's editing session
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveEditingFileFromForm Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-editing-file-from-form/
     *
     *
     * @param fileId The file whose content is replaced. The submitted content is written onto this file, so it has to be the file  the editing session was opened on rather than a copy of it.
     * @param downloadUri An address the document service saved the document at. This operation does not fetch the content from it - the  content always comes from the request body - and reads it only for the extension, when no file extension is  given. (optional)
     * @param fileExtension The format the submitted content is in, with the leading dot, as in `.docx`. When it differs from the format  the file is stored in, the portal converts the content before saving it. Left empty, the extension is read off  the download address, and failing that the stored format is assumed. (optional)
     * @param file The edited content, sent as the `File` part of a `multipart/form-data` body. When the part is missing the raw  request body is saved as the content instead, so an empty body empties the file. (optional)
     * @param forcesave Records the write as an editor autosave: the file keeps its running editing session and the previous autosave  revision is overwritten. Left off, the write closes the solo editing session, is refused while somebody else  has the file open, and adds a version to the history. (optional)
     * @return [FileWrapper]
     */
    @Multipart
    @PUT("api/2.0/files/file/{fileId}/saveediting")
    suspend fun saveEditingFileFromForm(@Path("fileId") fileId: kotlin.Int, @Query("downloadUri") downloadUri: kotlin.String? = null, @Part("fileExtension") fileExtension: kotlin.String? = null, @Part file: MultipartBody.Part? = null, @Part("forcesave") forcesave: kotlin.Boolean? = null): Response<FileWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/saveediting
     * Save edited file content (third-party storage)
     * Replaces the content of a file with an edited copy and returns the file. Send the content as the `File` part  of a `multipart/form-data` body. Without that part, the call saves the raw request body. An empty body then  empties the file. The call does not download content from `downloadUri`. It reads only the extension from it,  when `fileExtension` is empty. If `fileExtension` differs from the stored format, the portal converts the  content. If a third-party storage cannot convert it, the portal saves a renamed copy. Requires editing access  to the file. Other callers get 403. The call changes data. Do not repeat it. Each call adds a version. If the  last save of the file was an autosave, the call replaces that version instead. With `forcesave` true, the call  saves an autosave and keeps the editing session open. Without it, the call closes a session opened with  `editingAlone` true. The call returns 403 if the file is locked by another user, is in Trash, or is encrypted.  It also returns 403 for a file in a private room. Without `forcesave`, it also returns 403 while the file is  open for co-editing. If the file does not exist, the call returns 404. If a string `fileId` points to a storage  account that is not connected, the call returns 400. If the content exceeds the storage quota, it returns 402.  For large content, use `POST api/2.0/files/file/{fileId}/edit_session`.  If the file is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.updated` webhook for the saved file, also for a renamed copy in third-party storage, never `file.created`.
     * Responses:
     *  - 200: The file is saved and the stored version is returned
     *  - 400: A form field has the wrong type, or a third-party file identifier refers to a storage account that is not connected, or the connected storage other than SharePoint that holds the file has no free space left in its own account; free up space there and repeat the call
     *  - 402: The content does not fit into the portal's storage quota, even with the overshoot allowed for editor saves
     *  - 403: The caller cannot edit the file, or it is locked, in Trash, or open in somebody else's editing session
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveEditingFileFromForm Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-editing-file-from-form/
     *
     *
     * @param fileId The file whose content is replaced. The submitted content is written onto this file, so it has to be the file  the editing session was opened on rather than a copy of it.
     * @param downloadUri An address the document service saved the document at. This operation does not fetch the content from it - the  content always comes from the request body - and reads it only for the extension, when no file extension is  given. (optional)
     * @param fileExtension The format the submitted content is in, with the leading dot, as in `.docx`. When it differs from the format  the file is stored in, the portal converts the content before saving it. Left empty, the extension is read off  the download address, and failing that the stored format is assumed. (optional)
     * @param file The edited content, sent as the `File` part of a `multipart/form-data` body. When the part is missing the raw  request body is saved as the content instead, so an empty body empties the file. (optional)
     * @param forcesave Records the write as an editor autosave: the file keeps its running editing session and the previous autosave  revision is overwritten. Left off, the write closes the solo editing session, is refused while somebody else  has the file open, and adds a version to the history. (optional)
     * @return [ThirdPartyFileWrapper]
     */
    @Multipart
    @PUT("api/2.0/files/file/{fileId}/saveediting")
    suspend fun saveEditingFileFromForm(@Path("fileId") fileId: kotlin.String, @Query("downloadUri") downloadUri: kotlin.String? = null, @Part("fileExtension") fileExtension: kotlin.String? = null, @Part file: MultipartBody.Part? = null, @Part("forcesave") forcesave: kotlin.Boolean? = null): Response<ThirdPartyFileWrapper>

    /**
     * POST api/2.0/files/file/{id}/saveaspdf
     * Save a file as PDF
     * Converts a file to PDF and saves the PDF as a new file in the folder from the body. It returns the created  file, and the source stays as it is. The call adds `.pdf` to `title`. An empty `title` uses the name of the  source. The document service converts the file within the request, so the call takes as long as the  conversion. Requires read access to the source file and the right to create files in the destination folder.  Other callers get 403. The call changes data. Do not repeat it. Each call adds another PDF with the same  title. In a third-party storage, each PDF gets a unique title instead. The call marks the result as new in the  room. It saves the result as a PDF form if the portal recognizes the source as a form. If the body has no  `folderId` or `title`, the call returns 400. A source with a password, a too large source, or a format without  PDF conversion also returns 400. If the file or the folder does not exist, the call returns 404. If the PDF  exceeds the storage quota, the call returns 402. To convert the file itself, use `PUT  api/2.0/files/file/{fileId}/checkconversion`. If the destination folder is in a full connected storage other  than SharePoint, the call returns 400. The user has to free up space there first. If the document service does  not answer or fails, the call returns 502 and creates no PDF.  Raises the `file.created` webhook.
     * Responses:
     *  - 200: The PDF file that was created
     *  - 400: The request body cannot be read or has no `folderId` or `title`, the document service refuses the source (it is protected with a password, too large, or cannot be converted to PDF), or the connected storage other than SharePoint that holds the destination folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The PDF does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller cannot read the source file or may not create files in the destination folder
     *  - 404: The source file or the destination folder does not exist
     *  - 502: The document service did not answer, failed to convert the file, or the converted copy could not be fetched from it; no PDF is created
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveFileAsPdf Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-file-as-pdf/
     *
     *
     * @param id The file to convert; it is left untouched.
     * @param saveAsPdfRequest The destination folder and the name of the PDF.
     * @return [FileWrapper]
     */
    @POST("api/2.0/files/file/{id}/saveaspdf")
    suspend fun saveFileAsPdf(@Path("id") id: kotlin.Int, @Body saveAsPdfRequest: SaveAsPdfRequest): Response<FileWrapper>

    /**
     * POST api/2.0/files/file/{id}/saveaspdf
     * Save a file as PDF (third-party storage)
     * Converts a file to PDF and saves the PDF as a new file in the folder from the body. It returns the created  file, and the source stays as it is. The call adds `.pdf` to `title`. An empty `title` uses the name of the  source. The document service converts the file within the request, so the call takes as long as the  conversion. Requires read access to the source file and the right to create files in the destination folder.  Other callers get 403. The call changes data. Do not repeat it. Each call adds another PDF with the same  title. In a third-party storage, each PDF gets a unique title instead. The call marks the result as new in the  room. It saves the result as a PDF form if the portal recognizes the source as a form. If the body has no  `folderId` or `title`, the call returns 400. A source with a password, a too large source, or a format without  PDF conversion also returns 400. If the file or the folder does not exist, the call returns 404. If the PDF  exceeds the storage quota, the call returns 402. To convert the file itself, use `PUT  api/2.0/files/file/{fileId}/checkconversion`. If the destination folder is in a full connected storage other  than SharePoint, the call returns 400. The user has to free up space there first. If the document service does  not answer or fails, the call returns 502 and creates no PDF.  Raises the `file.created` webhook.
     * Responses:
     *  - 200: The PDF file that was created
     *  - 400: The request body cannot be read or has no `folderId` or `title`, the document service refuses the source (it is protected with a password, too large, or cannot be converted to PDF), or the connected storage other than SharePoint that holds the destination folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The PDF does not fit into the storage quota of the portal, the room or the user
     *  - 403: The caller cannot read the source file or may not create files in the destination folder
     *  - 404: The source file or the destination folder does not exist
     *  - 502: The document service did not answer, failed to convert the file, or the converted copy could not be fetched from it; no PDF is created
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveFileAsPdf Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-file-as-pdf/
     *
     *
     * @param id The file to convert; it is left untouched.
     * @param thirdPartySaveAsPdfRequest The destination folder and the name of the PDF.
     * @return [ThirdPartyFileWrapper]
     */
    @POST("api/2.0/files/file/{id}/saveaspdf")
    suspend fun saveFileAsPdf(@Path("id") id: kotlin.String, @Body thirdPartySaveAsPdfRequest: ThirdPartySaveAsPdfRequest): Response<ThirdPartyFileWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/formrolemapping
     * Save form role mapping
     * Assigns the roles of a PDF form to users and starts the filling. The call marks the form as being filled and  records the caller as the user who started it. It notifies the users in the roles, except the caller. Members  who may only fill forms can then see the form. Each role has a name, an account, and a sequence number that  sets the turn. Roles with the same number are filled in parallel, and different numbers make a queue. The call  replaces the whole set of roles. In a virtual data room, an empty role list resets a stopped filling and  deletes the assignment. Elsewhere, or before a stop, an empty list returns 403. The call  reads the form id only from `formId` in the body. Send the same value in the route. The form must be a PDF in  a room. Requires the right to start or reset the filling, which a room manager and a content creator have.  Other callers get 403. The call changes data. Do not repeat it. In a virtual data room, a repeated call  returns 403. In a form-filling room, each call notifies the users in the roles again. If `roles` is missing,  the call returns 400. If the form does not exist, the call returns 403. To read the stored roles, use  `GET api/2.0/files/file/{fileId}/formroles`.
     * Responses:
     *  - 200: The roles were stored and the filling was started or reset
     *  - 400: The request body cannot be read or has no `formId` or `roles`, or `roles` is null
     *  - 403: The caller may not start or reset the filling of this form, the form does not exist, or the file is not a PDF or lies outside a room
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveFormRoleMapping Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-form-role-mapping/
     *
     *
     * @param fileId The form the role mapping belongs to. Send the same value as the `formId` of the request body, which is the one the handler reads.
     * @param saveFormRoleMappingDto  (optional)
     * @return [Unit]
     */
    @POST("api/2.0/files/file/{fileId}/formrolemapping")
    suspend fun saveFormRoleMapping(@Path("fileId") fileId: kotlin.String, @Body saveFormRoleMappingDto: SaveFormRoleMappingDto? = null): Response<Unit>

    /**
     * PUT api/2.0/files/file/{fileId}/customfilter
     * Set the Custom Filter editing mode
     * Turns the Custom Filter mode of a spreadsheet on or off and returns the file. In this mode, the sorting and  filters of one user are visible only to that user. With the mode off, all users share the filters again.  Turning it on removes other users from the editing session. Requires the right to use the mode, which a room  manager has. Other callers get 403, including read-only access. Only the user who turned the mode on, a room  manager, or a DocSpace admin can turn it off. Other users get 403. The call  changes data, and you can repeat it with the same body. If the format does not support the mode, the call  returns 400. If no file has this id, the call returns 404.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: The spreadsheet with its Custom Filter state as it now stands
     *  - 400: The file is not in a format that supports the Custom Filter mode
     *  - 403: The caller may not use the Custom Filter mode on the file, or somebody else switched the mode on and the caller is neither a room manager nor a DocSpace admin, or the file is an encrypted file of a private room
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setCustomFilterTag Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-custom-filter-tag/
     *
     *
     * @param fileId The spreadsheet whose Custom Filter mode is switched.
     * @param customFilterRequest The Custom Filter state to reach.
     * @return [FileWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}/customfilter")
    suspend fun setCustomFilterTag(@Path("fileId") fileId: kotlin.Int, @Body customFilterRequest: CustomFilterRequest): Response<FileWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/customfilter
     * Set the Custom Filter editing mode (third-party storage)
     * Turns the Custom Filter mode of a spreadsheet on or off and returns the file. In this mode, the sorting and  filters of one user are visible only to that user. With the mode off, all users share the filters again.  Turning it on removes other users from the editing session. Requires the right to use the mode, which a room  manager has. Other callers get 403, including read-only access. Only the user who turned the mode on, a room  manager, or a DocSpace admin can turn it off. Other users get 403. The call  changes data, and you can repeat it with the same body. If the format does not support the mode, the call  returns 400. If no file has this id, the call returns 404.  An encrypted file of a private room returns 403 for every caller.
     * Responses:
     *  - 200: The spreadsheet with its Custom Filter state as it now stands
     *  - 400: The file is not in a format that supports the Custom Filter mode
     *  - 403: The caller may not use the Custom Filter mode on the file, or somebody else switched the mode on and the caller is neither a room manager nor a DocSpace admin, or the file is an encrypted file of a private room
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setCustomFilterTag Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-custom-filter-tag/
     *
     *
     * @param fileId The spreadsheet whose Custom Filter mode is switched.
     * @param customFilterRequest The Custom Filter state to reach.
     * @return [ThirdPartyFileWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}/customfilter")
    suspend fun setCustomFilterTag(@Path("fileId") fileId: kotlin.String, @Body customFilterRequest: CustomFilterRequest): Response<ThirdPartyFileWrapper>

    /**
     * PUT api/2.0/files/{fileId}/access
     * Set file encryption information
     * Stores the file keys that let the named users open a file of an end-to-end encrypted private room. Each entry  names the account, the public key, and the key encrypted with it. So the portal never gets the plain key. Before  the call, encrypt the key for each recipient with the public key from `GET  api/2.0/files/file/{fileId}/publickeys`. The call replaces the keys of the named accounts and keeps all other  keys. Requires read access to the file and the right to create content in the room. Other callers get 403. The  call changes data. You can repeat it with the same body. A missing file or one outside a private room also  returns 403. If `fileId` is neither a number nor the id of a third-party file, the call returns 404. A recipient  may also be a working external link that covers the file. Take its id and public key from the `isLink` entries  of `GET api/2.0/privacyroom/{roomId}/access`. The call skips other recipients without read access to the file,  and links of other items or revoked links. It returns them in `skippedUserIds`. To read the keys, use `GET  api/2.0/files/{fileId}/access`.
     * Responses:
     *  - 200: The file keys of the recipients who can read the file were stored; the others are listed in `skippedUserIds`
     *  - 403: The file does not exist, the caller may not issue keys for it, or the file is not in a private room
     *  - 404: The file id is neither a number nor the id of a file in a known third-party storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setEncryptionInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-encryption-info/
     *
     *
     * @param fileId The file the keys are issued for; it has to lie in a private room.
     * @param accessRequestKeyDto One key per account that is to open the file. The keys of the accounts named here are replaced and the keys of  everybody else are left as they are, so sending no entry for a person does not revoke that person's key. (optional)
     * @return [FileKeysWrittenWrapper]
     */
    @PUT("api/2.0/files/{fileId}/access")
    suspend fun setEncryptionInfo(@Path("fileId") fileId: kotlin.Int, @Body accessRequestKeyDto: kotlin.collections.List<AccessRequestKeyDto>? = null): Response<FileKeysWrittenWrapper>

    /**
     * PUT api/2.0/files/{fileId}/access
     * Set file encryption information (third-party storage)
     * Stores the file keys that let the named users open a file of an end-to-end encrypted private room. Each entry  names the account, the public key, and the key encrypted with it. So the portal never gets the plain key. Before  the call, encrypt the key for each recipient with the public key from `GET  api/2.0/files/file/{fileId}/publickeys`. The call replaces the keys of the named accounts and keeps all other  keys. Requires read access to the file and the right to create content in the room. Other callers get 403. The  call changes data. You can repeat it with the same body. A missing file or one outside a private room also  returns 403. If `fileId` is neither a number nor the id of a third-party file, the call returns 404. A recipient  may also be a working external link that covers the file. Take its id and public key from the `isLink` entries  of `GET api/2.0/privacyroom/{roomId}/access`. The call skips other recipients without read access to the file,  and links of other items or revoked links. It returns them in `skippedUserIds`. To read the keys, use `GET  api/2.0/files/{fileId}/access`.
     * Responses:
     *  - 200: The file keys of the recipients who can read the file were stored; the others are listed in `skippedUserIds`
     *  - 403: The file does not exist, the caller may not issue keys for it, or the file is not in a private room
     *  - 404: The file id is neither a number nor the id of a file in a known third-party storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setEncryptionInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-encryption-info/
     *
     *
     * @param fileId The file the keys are issued for; it has to lie in a private room.
     * @param accessRequestKeyDto One key per account that is to open the file. The keys of the accounts named here are replaced and the keys of  everybody else are left as they are, so sending no entry for a person does not revoke that person's key. (optional)
     * @return [FileKeysWrittenWrapper]
     */
    @PUT("api/2.0/files/{fileId}/access")
    suspend fun setEncryptionInfo(@Path("fileId") fileId: kotlin.String, @Body accessRequestKeyDto: kotlin.collections.List<AccessRequestKeyDto>? = null): Response<FileKeysWrittenWrapper>

    /**
     * PUT api/2.0/files/file/{id}/links
     * Set a file external link
     * Creates an external link of a file, or changes or revokes one, and returns the link. The value of `linkId`  decides the action. An unused id, including the empty one, creates a link. The id of an existing link changes  that link. The call applies every field each time, so a field that you leave out goes back to its default. An  `access` of `None` revokes the link, and the call returns an empty body. A later read does not create a revoked  primary link again. With `primary=true`, the link becomes the primary link of the file. For a PDF form in a  form-filling room, `FillForms` and `None` change the link of the room. Requires the right to share the file,  except in a private room. Other callers get 403. The call changes data. Do not repeat a call with an empty  `linkId`. Each such call creates another link. With any other `linkId`, you can repeat it with the same body.  The call returns 403 if links to this file cannot have this access level, or the link limit is reached. It also  returns 403 if the portal settings for external links forbid the change. It returns 400 if the password does not  meet the password policy or `expirationDate` is over 10 years ahead. A past `expirationDate` leaves the date of  the link as it is. If no file has this id, the call returns 404. On an item of a private room, a new link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. A  change of a link may leave them out. It may send only `linkSecretWraps`, to add a manager's wrap of the link's  secret. A new password sends a new `linkPrivateKeyEnc` and `linkProofHash` with the same `linkPublicKey`. Such a  link reads only and takes `passwordRequired` instead of `password`. A new link without `passwordRequired` asks  for a password. A changed link keeps its value, and only new key fields may change it. Only a file link with  `expirationDate` may set `passwordRequired` to false. On other items, the call ignores `passwordRequired`,  `linkSecretWraps`, and the key fields. A visitor opens such a link only with its proof, through `POST  api/2.0/files/share/{key}/password`. In a private room, only the room owner and room managers set and revoke  links. Other callers get 403. A new such link without key fields also returns 403. One with other access or with  `denyDownload` also returns 403. It also returns 403 if `passwordRequired` is false on any other link. Such  links are closed while the portal setting for them or the encrypted rooms app is off. An archived room and a  Virtual Data Room that restricts downloading also close them. Then setting a link returns 403. Revoking returns  403 too in an archived room and while the app is off. It returns 400 if `linkPublicKey` or `linkProofHash` is  not base64 of 32 bytes. An empty or too long `linkPrivateKeyEnc` also returns 400. A sent `password` also  returns 400. A wrap in `linkSecretWraps` for anybody but the room owner and room managers also returns 400. A  new `linkId` that belongs to a user, a group, or another link also returns 400. A changed link with another  `linkPublicKey` also returns 400. A changed `passwordRequired` without new key fields also returns 400. A change  that meets a revocation of the link under way returns 404. A change sent after the revocation sets a new link  under that id.
     * Responses:
     *  - 200: The link as it now stands, or nothing when it was revoked
     *  - 400: The title or password is longer than 255 characters, the password does not meet the portal password policy, or `expirationDate` lies more than 10 years ahead, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, a new `linkId` belongs to a user, a group, or another link, `linkSecretWraps` names anybody but the room owner and room managers, a changed link carries another `linkPublicKey`, or a changed `passwordRequired` comes without new key fields
     *  - 403: The caller may not share the file or, in a private room, manage its links, the access level is not available for links to this file, the link limit is reached, or the admin's restriction on external links forbids the change, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The file id resolves to nothing, or a revocation of the link took effect while the change was under way
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFileExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-external-link/
     *
     *
     * @param id The file the link points at.
     * @param fileLinkRequest The settings of the link. They are applied in full, so a field left out is reset rather than kept.
     * @return [FileShareWrapper]
     */
    @PUT("api/2.0/files/file/{id}/links")
    suspend fun setFileExternalLink(@Path("id") id: kotlin.Int, @Body fileLinkRequest: FileLinkRequest): Response<FileShareWrapper>

    /**
     * PUT api/2.0/files/file/{id}/links
     * Set a file external link (third-party storage)
     * Creates an external link of a file, or changes or revokes one, and returns the link. The value of `linkId`  decides the action. An unused id, including the empty one, creates a link. The id of an existing link changes  that link. The call applies every field each time, so a field that you leave out goes back to its default. An  `access` of `None` revokes the link, and the call returns an empty body. A later read does not create a revoked  primary link again. With `primary=true`, the link becomes the primary link of the file. For a PDF form in a  form-filling room, `FillForms` and `None` change the link of the room. Requires the right to share the file,  except in a private room. Other callers get 403. The call changes data. Do not repeat a call with an empty  `linkId`. Each such call creates another link. With any other `linkId`, you can repeat it with the same body.  The call returns 403 if links to this file cannot have this access level, or the link limit is reached. It also  returns 403 if the portal settings for external links forbid the change. It returns 400 if the password does not  meet the password policy or `expirationDate` is over 10 years ahead. A past `expirationDate` leaves the date of  the link as it is. If no file has this id, the call returns 404. On an item of a private room, a new link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. A  change of a link may leave them out. It may send only `linkSecretWraps`, to add a manager's wrap of the link's  secret. A new password sends a new `linkPrivateKeyEnc` and `linkProofHash` with the same `linkPublicKey`. Such a  link reads only and takes `passwordRequired` instead of `password`. A new link without `passwordRequired` asks  for a password. A changed link keeps its value, and only new key fields may change it. Only a file link with  `expirationDate` may set `passwordRequired` to false. On other items, the call ignores `passwordRequired`,  `linkSecretWraps`, and the key fields. A visitor opens such a link only with its proof, through `POST  api/2.0/files/share/{key}/password`. In a private room, only the room owner and room managers set and revoke  links. Other callers get 403. A new such link without key fields also returns 403. One with other access or with  `denyDownload` also returns 403. It also returns 403 if `passwordRequired` is false on any other link. Such  links are closed while the portal setting for them or the encrypted rooms app is off. An archived room and a  Virtual Data Room that restricts downloading also close them. Then setting a link returns 403. Revoking returns  403 too in an archived room and while the app is off. It returns 400 if `linkPublicKey` or `linkProofHash` is  not base64 of 32 bytes. An empty or too long `linkPrivateKeyEnc` also returns 400. A sent `password` also  returns 400. A wrap in `linkSecretWraps` for anybody but the room owner and room managers also returns 400. A  new `linkId` that belongs to a user, a group, or another link also returns 400. A changed link with another  `linkPublicKey` also returns 400. A changed `passwordRequired` without new key fields also returns 400. A change  that meets a revocation of the link under way returns 404. A change sent after the revocation sets a new link  under that id.
     * Responses:
     *  - 200: The link as it now stands, or nothing when it was revoked
     *  - 400: The title or password is longer than 255 characters, the password does not meet the portal password policy, or `expirationDate` lies more than 10 years ahead, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, a new `linkId` belongs to a user, a group, or another link, `linkSecretWraps` names anybody but the room owner and room managers, a changed link carries another `linkPublicKey`, or a changed `passwordRequired` comes without new key fields
     *  - 403: The caller may not share the file or, in a private room, manage its links, the access level is not available for links to this file, the link limit is reached, or the admin's restriction on external links forbids the change, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The file id resolves to nothing, or a revocation of the link took effect while the change was under way
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFileExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-external-link/
     *
     *
     * @param id The file the link points at.
     * @param fileLinkRequest The settings of the link. They are applied in full, so a field left out is reset rather than kept.
     * @return [FileShareWrapper]
     */
    @PUT("api/2.0/files/file/{id}/links")
    suspend fun setFileExternalLink(@Path("id") id: kotlin.String, @Body fileLinkRequest: FileLinkRequest): Response<FileShareWrapper>

    /**
     * PUT api/2.0/files/{fileId}/order
     * Set file order
     * Moves a file to a position in its folder and returns the file with its new `order`. Positions start at 1. The  call shifts the file at that position and all files after it, so the folder has no gaps. A position past the  end puts the file last. In a dotted path such as `1.2.3`, the call reads only the last part. The order matters  only in rooms with indexed contents. Elsewhere, the call stores it, but nothing uses it. Requires editing  access to the file. Other callers get 403. The call changes data, and you can repeat it with the same body. If  no file has this id, the call returns 404. If `order` is below 1 or is not a number, the call returns 400. To  move several items, use `PUT api/2.0/files/order`.  Raises the `file.updated` webhook when the order changes.
     * Responses:
     *  - 200: The file with the position it now holds
     *  - 400: The request body cannot be read, or `order` is below 1 or is neither a number nor a dotted path ending in one
     *  - 403: The caller may not reorder this file
     *  - 404: The file does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFileOrder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-order/
     *
     *
     * @param fileId The file to move.
     * @param orderRequestDto The position the file is to take. (optional)
     * @return [FileWrapper]
     */
    @PUT("api/2.0/files/{fileId}/order")
    suspend fun setFileOrder(@Path("fileId") fileId: kotlin.Int, @Body orderRequestDto: OrderRequestDto? = null): Response<FileWrapper>

    /**
     * PUT api/2.0/files/{fileId}/order
     * Set file order (third-party storage)
     * Moves a file to a position in its folder and returns the file with its new `order`. Positions start at 1. The  call shifts the file at that position and all files after it, so the folder has no gaps. A position past the  end puts the file last. In a dotted path such as `1.2.3`, the call reads only the last part. The order matters  only in rooms with indexed contents. Elsewhere, the call stores it, but nothing uses it. Requires editing  access to the file. Other callers get 403. The call changes data, and you can repeat it with the same body. If  no file has this id, the call returns 404. If `order` is below 1 or is not a number, the call returns 400. To  move several items, use `PUT api/2.0/files/order`.  Raises the `file.updated` webhook when the order changes.
     * Responses:
     *  - 200: The file with the position it now holds
     *  - 400: The request body cannot be read, or `order` is below 1 or is neither a number nor a dotted path ending in one
     *  - 403: The caller may not reorder this file
     *  - 404: The file does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFileOrder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-order/
     *
     *
     * @param fileId The file to move.
     * @param orderRequestDto The position the file is to take. (optional)
     * @return [ThirdPartyFileWrapper]
     */
    @PUT("api/2.0/files/{fileId}/order")
    suspend fun setFileOrder(@Path("fileId") fileId: kotlin.String, @Body orderRequestDto: OrderRequestDto? = null): Response<ThirdPartyFileWrapper>

    /**
     * PUT api/2.0/files/order
     * Set order of files
     * Moves several files and folders to new positions and returns the moved entries with their positions. Each item  of `items` names an entry, its type, and its position from 1. In a dotted path such as `1.2.3`, the call reads  only the last part. The call applies the items one by one in the sent order, and each item shifts its  neighbors. So the result depends on the order of `items`. Requires the right to manage the room of every  entry, which a room manager has. Other callers get 403. An entry outside a room also returns 403. The call  changes data, and you can repeat it with the same body. The request is not one transaction. If an item fails,  the items before it stay moved. The order matters only in rooms with indexed contents. If an entry does not  exist or has the wrong `entryType`, the call returns 404. If an `order` is below 1 or is not a number, the  call returns 400. For one file, use `PUT api/2.0/files/{fileId}/order`.  Raises the `folder.updated` webhook for every folder in the list whose order changes. Raises the `file.updated` webhook for every file in the list whose order changes.
     * Responses:
     *  - 200: The files and folders that were moved, with the positions they now hold
     *  - 400: The request body cannot be read or has no `items`, an item has no `entryId` or `entryType`, or an `order` is below 1 or is neither a number nor a dotted path ending in one
     *  - 403: The caller may not administer the room of an entry, or an entry lies outside any room
     *  - 404: An entry does not exist or is sent with the wrong `entryType`
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFilesOrder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-files-order/
     *
     *
     * @param ordersRequestDto  (optional)
     * @return [FileEntryArrayWrapper]
     */
    @PUT("api/2.0/files/order")
    suspend fun setFilesOrder(@Body ordersRequestDto: OrdersRequestDto? = null): Response<FileEntryArrayWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/fieldchanges
     * Report renamed form fields
     * Reports which fields of the original PDF form of a form-filling room the user renamed in the editor since it opened  `version`, told apart by the field ids the editor keeps. The editor sends it while editing, only when  `GET api/2.0/files/file/{fileId}/openedit` returns `trackFormFieldChanges` true. The caller  needs the right to edit the form; once its filling is started, a content creator keeps it only for a form they  created or started. A report replaces the previous one of the same `sessionId`, even after a forcesave, and one  whose `sequence` is not above the last of that session is dropped, so a repeated or late call is harmless; give  every editor tab its own `sessionId`. A field left out of `renames` kept its key. When the editor saves the  version, a renamed field keeps its earlier answers under its new name in the forms database and the spreadsheet  report. Ignored, still with 200: a `version` the form does not have yet, a compared one older than the last  earlier version with responses, a new session past 20 of one user on one version, a report past the renames the  form can keep. With Document Server Community Edition the call is refused with 403.
     * Responses:
     *  - 200: The report was taken; a late, repeated or surplus one is dropped without an error
     *  - 400: The request body is missing, `version` is less than 1, `sequence` is negative, `renames` has more than 500 entries or a null one, a key is empty or longer than 255 characters, or `sessionId` is longer than 64 characters or has other characters than letters, digits, hyphens and underscores
     *  - 403: The file is not a PDF form of a form-filling room, it is a copy of a form, the caller may not edit it, or the document editors are Community Edition, which do not track renamed fields
     *  - 404: No file with this identifier exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFormFieldChanges Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-form-field-changes/
     *
     *
     * @param fileId The PDF form open in the editor: the original form of a form-filling room.
     * @param setFormFieldChangesRequest The changed keys.
     * @return [Unit]
     */
    @PUT("api/2.0/files/file/{fileId}/fieldchanges")
    suspend fun setFormFieldChanges(@Path("fileId") fileId: kotlin.Int, @Body setFormFieldChangesRequest: SetFormFieldChangesRequest): Response<Unit>

    /**
     * POST api/2.0/files/file/{fileId}/startedit
     * Open an editing session
     * Opens an editing session on the file and returns its document key. An editor app passes this key to the document  service to join co-editing of this revision. While the session lasts, nobody can delete or move the file. With  `editingAlone` false, the portal asks the document service to track the document. The caller then needs the  right to edit, review, comment, fill forms, or edit filters. With `editingAlone` true, the caller claims the  file alone. If anybody already edits the file, the call returns 403. Requires editing access to the file. Other  callers get 403. With `editingAlone` true, an anonymous caller without editing access gets 401. The call changes  data, but not the document. While the session lasts, a repeated call with `editingAlone` true returns 403. That  call also deletes the portal's record of every editing session of the file. With `editingAlone` false, each call  returns the same key until the file gets a new version. A version from an autosave keeps the key. The call also  returns 403 if the file is locked or in Trash, or if the document service rejects tracking. If the file does not  exist, it returns 404. With `editingAlone` false, a format that the editors cannot open returns 415. To keep the  session alive, call `GET api/2.0/files/file/{fileId}/trackeditfile`. To end it, call that operation with  `isFinish` true.
     * Responses:
     *  - 200: The document key of the editing session
     *  - 401: An anonymous caller who may not edit the file claims the session with `editingAlone=true`
     *  - 403: The caller cannot edit the file, the file is locked or in Trash, somebody is already editing it and the session was claimed alone, or the document service did not accept the tracking request
     *  - 404: The file id resolves to nothing
     *  - 415: The file is in a format the editors can neither edit nor open for viewing
     *  - 502: The third-party storage that holds the file could not deliver it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startEditFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-edit-file/
     *
     *
     * @param fileId The file to open the editing session on. The caller needs edit access to it.
     * @param startEditRequest The session options. The body is required even when it only carries the default, so send an empty object to  open an ordinary co-editing session.
     * @return [StringWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/startedit")
    suspend fun startEditFile(@Path("fileId") fileId: kotlin.Int, @Body startEditRequest: StartEditRequest): Response<StringWrapper>

    /**
     * POST api/2.0/files/file/{fileId}/startedit
     * Open an editing session (third-party storage)
     * Opens an editing session on the file and returns its document key. An editor app passes this key to the document  service to join co-editing of this revision. While the session lasts, nobody can delete or move the file. With  `editingAlone` false, the portal asks the document service to track the document. The caller then needs the  right to edit, review, comment, fill forms, or edit filters. With `editingAlone` true, the caller claims the  file alone. If anybody already edits the file, the call returns 403. Requires editing access to the file. Other  callers get 403. With `editingAlone` true, an anonymous caller without editing access gets 401. The call changes  data, but not the document. While the session lasts, a repeated call with `editingAlone` true returns 403. That  call also deletes the portal's record of every editing session of the file. With `editingAlone` false, each call  returns the same key until the file gets a new version. A version from an autosave keeps the key. The call also  returns 403 if the file is locked or in Trash, or if the document service rejects tracking. If the file does not  exist, it returns 404. With `editingAlone` false, a format that the editors cannot open returns 415. To keep the  session alive, call `GET api/2.0/files/file/{fileId}/trackeditfile`. To end it, call that operation with  `isFinish` true.
     * Responses:
     *  - 200: The document key of the editing session
     *  - 401: An anonymous caller who may not edit the file claims the session with `editingAlone=true`
     *  - 403: The caller cannot edit the file, the file is locked or in Trash, somebody is already editing it and the session was claimed alone, or the document service did not accept the tracking request
     *  - 404: The file id resolves to nothing
     *  - 415: The file is in a format the editors can neither edit nor open for viewing
     *  - 502: The third-party storage that holds the file could not deliver it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startEditFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-edit-file/
     *
     *
     * @param fileId The file to open the editing session on. The caller needs edit access to it.
     * @param startEditRequest The session options. The body is required even when it only carries the default, so send an empty object to  open an ordinary co-editing session.
     * @return [StringWrapper]
     */
    @POST("api/2.0/files/file/{fileId}/startedit")
    suspend fun startEditFile(@Path("fileId") fileId: kotlin.String, @Body startEditRequest: StartEditRequest): Response<StringWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/startfilling
     * Start filling a form
     * Starts filling of a PDF form in a form-filling room and returns the form. The portal saves the room, the  title, the starting account, and the original form id on the file. The portal then collects later submissions  for this form. For any other file, the call changes nothing and returns the file. A caller who cannot read the  file gets 403, whatever the file is. Requires a role in the room other than `FillForms`, or the right to edit  the room. Other callers get 403. The call changes data, and you can repeat it. A repeated call makes the caller  the starting account and takes the title from the current file name. The call also returns 403 for an encrypted  file. If the file does not exist, the call returns 404. To build a spreadsheet of the submitted answers, use  `POST api/2.0/files/file/{fileId}/xlsx`.
     * Responses:
     *  - 200: The form file, with the filling properties now stored on it
     *  - 403: The caller cannot read the file, or holds only form-filling access on the room, or no access to it at all
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startFillingFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-filling-file/
     *
     *
     * @param fileId The PDF form to open for filling. It has to be the form as it lies in the form-filling room itself, not a copy  kept elsewhere and not a submitted result.
     * @return [FileWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}/startfilling")
    suspend fun startFillingFile(@Path("fileId") fileId: kotlin.Int): Response<FileWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}/startfilling
     * Start filling a form (third-party storage)
     * Starts filling of a PDF form in a form-filling room and returns the form. The portal saves the room, the  title, the starting account, and the original form id on the file. The portal then collects later submissions  for this form. For any other file, the call changes nothing and returns the file. A caller who cannot read the  file gets 403, whatever the file is. Requires a role in the room other than `FillForms`, or the right to edit  the room. Other callers get 403. The call changes data, and you can repeat it. A repeated call makes the caller  the starting account and takes the title from the current file name. The call also returns 403 for an encrypted  file. If the file does not exist, the call returns 404. To build a spreadsheet of the submitted answers, use  `POST api/2.0/files/file/{fileId}/xlsx`.
     * Responses:
     *  - 200: The form file, with the filling properties now stored on it
     *  - 403: The caller cannot read the file, or holds only form-filling access on the room, or no access to it at all
     *  - 404: The file id resolves to nothing
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startFillingFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-filling-file/
     *
     *
     * @param fileId The PDF form to open for filling. It has to be the form as it lies in the form-filling room itself, not a copy  kept elsewhere and not a submitted result.
     * @return [ThirdPartyFileWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}/startfilling")
    suspend fun startFillingFile(@Path("fileId") fileId: kotlin.String): Response<ThirdPartyFileWrapper>

    /**
     * GET api/2.0/files/favorites/{fileId}
     * Set the file favorite status
     * Adds one file to the favorites of the calling account, or deletes it from them. If `favorite` is `true`, the  call adds the mark. If it is `false` or missing, the call deletes the mark. Other users do not see the mark,  and the file stays where it is. Any signed-in user can call it. Although this is a GET, the call changes data.  You can repeat it with the same value. The call skips an unknown file and a file without read access. It never  marks an encrypted file of a private room. It returns the value of `favorite` even when it changes nothing. To  see the result, use `GET api/2.0/files/@favorites`. A marked file in the trash is not listed there until it is  restored. To change the marks of several files and folders, use `POST api/2.0/files/favorites` or  `DELETE api/2.0/files/favorites`. If a string id points to a storage account that is not connected, the call  returns 400. It also returns 400 if `favorite` is not a boolean. If a string id names an unknown storage type,  the call returns 404.
     * Responses:
     *  - 200: Echo of the requested state, which does not prove that the mark was changed
     *  - 400: A parameter has the wrong type, or a third-party file identifier refers to a storage account that is not connected
     *  - 404: A third-party file identifier names a storage type the portal does not know
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for toggleFileFavorite Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/toggle-file-favorite/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @param favorite Which state to put the mark in: `true` adds the file to the favorites of the calling account, `false` removes  it from them. Leaving the field out of the request removes the mark rather than setting it. (optional)
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/files/favorites/{fileId}")
    suspend fun toggleFileFavorite(@Path("fileId") fileId: kotlin.Int, @Query("favorite") favorite: kotlin.Boolean? = null): Response<BooleanWrapper>

    /**
     * GET api/2.0/files/favorites/{fileId}
     * Set the file favorite status (third-party storage)
     * Adds one file to the favorites of the calling account, or deletes it from them. If `favorite` is `true`, the  call adds the mark. If it is `false` or missing, the call deletes the mark. Other users do not see the mark,  and the file stays where it is. Any signed-in user can call it. Although this is a GET, the call changes data.  You can repeat it with the same value. The call skips an unknown file and a file without read access. It never  marks an encrypted file of a private room. It returns the value of `favorite` even when it changes nothing. To  see the result, use `GET api/2.0/files/@favorites`. A marked file in the trash is not listed there until it is  restored. To change the marks of several files and folders, use `POST api/2.0/files/favorites` or  `DELETE api/2.0/files/favorites`. If a string id points to a storage account that is not connected, the call  returns 400. It also returns 400 if `favorite` is not a boolean. If a string id names an unknown storage type,  the call returns 404.
     * Responses:
     *  - 200: Echo of the requested state, which does not prove that the mark was changed
     *  - 400: A parameter has the wrong type, or a third-party file identifier refers to a storage account that is not connected
     *  - 404: A third-party file identifier names a storage type the portal does not know
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for toggleFileFavorite Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/toggle-file-favorite/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @param favorite Which state to put the mark in: `true` adds the file to the favorites of the calling account, `false` removes  it from them. Leaving the field out of the request removes the mark rather than setting it. (optional)
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/files/favorites/{fileId}")
    suspend fun toggleFileFavorite(@Path("fileId") fileId: kotlin.String, @Query("favorite") favorite: kotlin.Boolean? = null): Response<BooleanWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/trackeditfile
     * Track an editing session
     * Keeps an editing session on the file alive, or ends it. An editor app calls it repeatedly while a document is  open. Pass in `docKeyForTrack` the key that `POST api/2.0/files/file/{fileId}/startedit` returned. If the key  matches neither the current revision nor the edited one, the call returns 403. The call tracks each `tabId`  separately, so several tabs and users can edit one file. With `isFinish` false, the call refreshes the entry,  and the file stays marked as edited. With `isFinish` true, the call deletes the entry of this tab. A refresh  requires the right to edit, review, comment, fill forms, or edit filters. Other callers get 403. An  anonymous caller needs an external link. Without a link, it gets 401. A refresh through a link that does not  allow editing also returns 401. The call changes data of the session, not the document. You can repeat it. On  success, `key` is true and `value` is empty. A failure returns an error code, not a false `key`. If the file  does not exist, the call returns 404. A refresh of a file that another user locked returns 403.
     * Responses:
     *  - 200: The session was refreshed or closed
     *  - 401: An anonymous caller has no external link, or refreshes the session through a link that does not grant editing
     *  - 403: The document key does not match the revision being edited, the caller has none of the editing rights on the file, or the session is refreshed while the file is locked by somebody else
     *  - 404: The file id resolves to nothing
     *  - 502: The third-party storage that holds the file could not deliver it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for trackEditFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/track-edit-file/
     *
     *
     * @param fileId The file whose editing session is being tracked.
     * @param tabId The client tab that holds the session, a value the client makes up once and repeats on every call about that  tab. Two tabs sending different values are tracked as two sessions on the same file, while the all-zero value  belongs to a session claimed for a single editor. (optional)
     * @param docKeyForTrack The document key of the revision being edited, as `POST api/2.0/files/file/{fileId}/startedit` returned it. It  is checked against the file's current key on every call, so a key left over from an older revision is refused. (optional)
     * @param isFinish Ends the session for this tab and tells the other clients that editing has stopped. Left off, the session is  refreshed and the file stays marked as being edited. (optional)
     * @return [ItemKeyValuePairBooleanStringWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/trackeditfile")
    suspend fun trackEditFile(@Path("fileId") fileId: kotlin.Int, @Query("tabId") tabId: java.util.UUID? = null, @Query("docKeyForTrack") docKeyForTrack: kotlin.String? = null, @Query("isFinish") isFinish: kotlin.Boolean? = null): Response<ItemKeyValuePairBooleanStringWrapper>

    /**
     * GET api/2.0/files/file/{fileId}/trackeditfile
     * Track an editing session (third-party storage)
     * Keeps an editing session on the file alive, or ends it. An editor app calls it repeatedly while a document is  open. Pass in `docKeyForTrack` the key that `POST api/2.0/files/file/{fileId}/startedit` returned. If the key  matches neither the current revision nor the edited one, the call returns 403. The call tracks each `tabId`  separately, so several tabs and users can edit one file. With `isFinish` false, the call refreshes the entry,  and the file stays marked as edited. With `isFinish` true, the call deletes the entry of this tab. A refresh  requires the right to edit, review, comment, fill forms, or edit filters. Other callers get 403. An  anonymous caller needs an external link. Without a link, it gets 401. A refresh through a link that does not  allow editing also returns 401. The call changes data of the session, not the document. You can repeat it. On  success, `key` is true and `value` is empty. A failure returns an error code, not a false `key`. If the file  does not exist, the call returns 404. A refresh of a file that another user locked returns 403.
     * Responses:
     *  - 200: The session was refreshed or closed
     *  - 401: An anonymous caller has no external link, or refreshes the session through a link that does not grant editing
     *  - 403: The document key does not match the revision being edited, the caller has none of the editing rights on the file, or the session is refreshed while the file is locked by somebody else
     *  - 404: The file id resolves to nothing
     *  - 502: The third-party storage that holds the file could not deliver it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for trackEditFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/track-edit-file/
     *
     *
     * @param fileId The file whose editing session is being tracked.
     * @param tabId The client tab that holds the session, a value the client makes up once and repeats on every call about that  tab. Two tabs sending different values are tracked as two sessions on the same file, while the all-zero value  belongs to a session claimed for a single editor. (optional)
     * @param docKeyForTrack The document key of the revision being edited, as `POST api/2.0/files/file/{fileId}/startedit` returned it. It  is checked against the file's current key on every call, so a key left over from an older revision is refused. (optional)
     * @param isFinish Ends the session for this tab and tells the other clients that editing has stopped. Left off, the session is  refreshed and the file stays marked as being edited. (optional)
     * @return [ItemKeyValuePairBooleanStringWrapper]
     */
    @GET("api/2.0/files/file/{fileId}/trackeditfile")
    suspend fun trackEditFile(@Path("fileId") fileId: kotlin.String, @Query("tabId") tabId: java.util.UUID? = null, @Query("docKeyForTrack") docKeyForTrack: kotlin.String? = null, @Query("isFinish") isFinish: kotlin.Boolean? = null): Response<ItemKeyValuePairBooleanStringWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}
     * Update a file
     * Renames a file, restores one of its versions, or both, and returns the file. A non-empty `title` renames the  file but keeps the stored extension. So a rename cannot change the format. An empty `title` keeps the name. A  `lastVersion` above 0 restores that version as `POST api/2.0/files/file/{fileId}/restoreversion` does. With  both fields empty, the call only reads the file. Requires editing access to the file. Other callers get 403,  including a DocSpace admin who is not a room member. Renaming the file of another user also requires the room  manager role. A content creator can rename their own files. An anonymous caller without an external link  gets 401. The call changes data. You can repeat a rename with the same body, but each restore adds a version.  In Dropbox, SharePoint, and WebDAV storages, a rename changes the file id. A repeat then needs the new id from  the response. A rename marks the file as new for the other users who can read it. If `lastVersion` is the  current version, the call returns 400. A `lastVersion` above the current one copies the current version. If  the file or `lastVersion` does not exist, the call returns 404. For  a caller who may only fill forms, a form whose filling has not started also returns 404. If the restore  exceeds the room or user storage quota, the call returns 402. A file that another user locked also returns 403.  If the file is in a full connected storage other than SharePoint, the call can return 400. The user has to free  up space there first.  An encrypted file of a private room returns 403 for every caller.  Raises the `file.updated` webhook for a rename that takes effect, and again for a switch to `lastVersion`.
     * Responses:
     *  - 200: The file after the rename, the restore, or both
     *  - 400: The title is longer than 165 characters, or `lastVersion` is the current version, or the connected storage other than SharePoint that holds the file has no free space left in its own account; free up space there and repeat the call
     *  - 401: An anonymous caller has no external link
     *  - 402: Restoring `lastVersion` needs more space than the room or user storage quota leaves
     *  - 403: The caller may not read or rename the file or change its version, or the file is locked by somebody else, or the file is an encrypted file of a private room
     *  - 404: The file id, or `lastVersion` of it, resolves to nothing, or the file is a PDF form in a form-filling room whose filling has not started and the caller may only fill forms there
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-file/
     *
     *
     * @param fileId The file to update.
     * @param updateFileRequest The new title and the version to restore.
     * @return [FileWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}")
    suspend fun updateFile(@Path("fileId") fileId: kotlin.Int, @Body updateFileRequest: UpdateFileRequest): Response<FileWrapper>

    /**
     * PUT api/2.0/files/file/{fileId}
     * Update a file (third-party storage)
     * Renames a file, restores one of its versions, or both, and returns the file. A non-empty `title` renames the  file but keeps the stored extension. So a rename cannot change the format. An empty `title` keeps the name. A  `lastVersion` above 0 restores that version as `POST api/2.0/files/file/{fileId}/restoreversion` does. With  both fields empty, the call only reads the file. Requires editing access to the file. Other callers get 403,  including a DocSpace admin who is not a room member. Renaming the file of another user also requires the room  manager role. A content creator can rename their own files. An anonymous caller without an external link  gets 401. The call changes data. You can repeat a rename with the same body, but each restore adds a version.  In Dropbox, SharePoint, and WebDAV storages, a rename changes the file id. A repeat then needs the new id from  the response. A rename marks the file as new for the other users who can read it. If `lastVersion` is the  current version, the call returns 400. A `lastVersion` above the current one copies the current version. If  the file or `lastVersion` does not exist, the call returns 404. For  a caller who may only fill forms, a form whose filling has not started also returns 404. If the restore  exceeds the room or user storage quota, the call returns 402. A file that another user locked also returns 403.  If the file is in a full connected storage other than SharePoint, the call can return 400. The user has to free  up space there first.  An encrypted file of a private room returns 403 for every caller.  Raises the `file.updated` webhook for a rename that takes effect, and again for a switch to `lastVersion`.
     * Responses:
     *  - 200: The file after the rename, the restore, or both
     *  - 400: The title is longer than 165 characters, or `lastVersion` is the current version, or the connected storage other than SharePoint that holds the file has no free space left in its own account; free up space there and repeat the call
     *  - 401: An anonymous caller has no external link
     *  - 402: Restoring `lastVersion` needs more space than the room or user storage quota leaves
     *  - 403: The caller may not read or rename the file or change its version, or the file is locked by somebody else, or the file is an encrypted file of a private room
     *  - 404: The file id, or `lastVersion` of it, resolves to nothing, or the file is a PDF form in a form-filling room whose filling has not started and the caller may only fill forms there
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-file/
     *
     *
     * @param fileId The file to update.
     * @param updateFileRequest The new title and the version to restore.
     * @return [ThirdPartyFileWrapper]
     */
    @PUT("api/2.0/files/file/{fileId}")
    suspend fun updateFile(@Path("fileId") fileId: kotlin.String, @Body updateFileRequest: UpdateFileRequest): Response<ThirdPartyFileWrapper>

}
