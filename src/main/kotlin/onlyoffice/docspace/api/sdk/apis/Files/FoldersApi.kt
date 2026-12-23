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

import onlyoffice.docspace.api.sdk.models.ApplyFilterOption
import onlyoffice.docspace.api.sdk.models.AuditReportFormat
import onlyoffice.docspace.api.sdk.models.CheckUploadRequest
import onlyoffice.docspace.api.sdk.models.CreateFolderRequest
import onlyoffice.docspace.api.sdk.models.DeleteFolderRequest
import onlyoffice.docspace.api.sdk.models.DocumentBuilderTaskWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.FileArrayWrapper
import onlyoffice.docspace.api.sdk.models.FileEntryBaseArrayWrapper
import onlyoffice.docspace.api.sdk.models.FileOperationArrayWrapper
import onlyoffice.docspace.api.sdk.models.FileShareArrayWrapper
import onlyoffice.docspace.api.sdk.models.FileShareWrapper
import onlyoffice.docspace.api.sdk.models.FileWrapper
import onlyoffice.docspace.api.sdk.models.FilesStatisticsResultWrapper
import onlyoffice.docspace.api.sdk.models.FilterType
import onlyoffice.docspace.api.sdk.models.FolderContentArrayWrapper
import onlyoffice.docspace.api.sdk.models.FolderContentWrapper
import onlyoffice.docspace.api.sdk.models.FolderLinkRequest
import onlyoffice.docspace.api.sdk.models.FolderMetadataSearch
import onlyoffice.docspace.api.sdk.models.FolderWrapper
import onlyoffice.docspace.api.sdk.models.FormsItemArrayWrapper
import onlyoffice.docspace.api.sdk.models.HistoryArrayWrapper
import onlyoffice.docspace.api.sdk.models.OrderRequestDto
import onlyoffice.docspace.api.sdk.models.RequestLocation
import onlyoffice.docspace.api.sdk.models.SearchArea
import onlyoffice.docspace.api.sdk.models.SortOrder
import onlyoffice.docspace.api.sdk.models.StringArrayWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyFileArrayWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyFileWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyFolderContentWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyFolderWrapper
import onlyoffice.docspace.api.sdk.models.XlsxReportResponseWrapper

import okhttp3.MultipartBody

interface FoldersApi {
    /**
     * POST api/2.0/files/{folderId}/upload/check
     * Check for upload conflicts
     * Returns the names from `filesTitle` that a file in the folder already has. Use it before an upload to choose  between a new version and another name. The match ignores case. The call skips encrypted files, since an  upload cannot replace them. Requires the right to create content in the folder. Other callers get 403. In a  room, its owner, room managers, and content creators have it. A guest has it there only as a content creator.  In My documents, the owner and anyone with read and write access to the folder have it. An archived room, the  Archive or room templates root, and an AI agent or AI project root also return 403. The call is read-only. The  list has no repeats and no order. An empty list means that every name is free. A missing folder returns 404.  The call returns 400 if `filesTitle` is missing. An empty `filesTitle` returns an empty list. In a form-filling  room template, a name without the `.pdf` extension returns 403.
     * Responses:
     *  - 200: The submitted titles that already belong to a file in the folder
     *  - 400: The request body cannot be read or has no `filesTitle`
     *  - 403: The caller cannot add content to the folder, or a title that is not a PDF is checked against a form-filling room template
     *  - 404: No folder with the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for checkUpload Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-upload/
     *
     *
     * @param folderId The folder whose contents the names are tested against; take the id from a listing such as  `GET api/2.0/files/@root`.
     * @param checkUploadRequest The names to test against the files the folder already holds.
     * @return [StringArrayWrapper]
     */
    @POST("api/2.0/files/{folderId}/upload/check")
    suspend fun checkUpload(@Path("folderId") folderId: kotlin.Int, @Body checkUploadRequest: CheckUploadRequest): Response<StringArrayWrapper>

    /**
     * POST api/2.0/files/{folderId}/upload/check
     * Check for upload conflicts (third-party storage)
     * Returns the names from `filesTitle` that a file in the folder already has. Use it before an upload to choose  between a new version and another name. The match ignores case. The call skips encrypted files, since an  upload cannot replace them. Requires the right to create content in the folder. Other callers get 403. In a  room, its owner, room managers, and content creators have it. A guest has it there only as a content creator.  In My documents, the owner and anyone with read and write access to the folder have it. An archived room, the  Archive or room templates root, and an AI agent or AI project root also return 403. The call is read-only. The  list has no repeats and no order. An empty list means that every name is free. A missing folder returns 404.  The call returns 400 if `filesTitle` is missing. An empty `filesTitle` returns an empty list. In a form-filling  room template, a name without the `.pdf` extension returns 403.
     * Responses:
     *  - 200: The submitted titles that already belong to a file in the folder
     *  - 400: The request body cannot be read or has no `filesTitle`
     *  - 403: The caller cannot add content to the folder, or a title that is not a PDF is checked against a form-filling room template
     *  - 404: No folder with the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for checkUpload Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-upload/
     *
     *
     * @param folderId The folder whose contents the names are tested against; take the id from a listing such as  `GET api/2.0/files/@root`.
     * @param checkUploadRequest The names to test against the files the folder already holds.
     * @return [StringArrayWrapper]
     */
    @POST("api/2.0/files/{folderId}/upload/check")
    suspend fun checkUpload(@Path("folderId") folderId: kotlin.String, @Body checkUploadRequest: CheckUploadRequest): Response<StringArrayWrapper>

    /**
     * POST api/2.0/files/folder/{folderId}
     * Create a folder
     * Creates a folder in the parent folder named in the path. Requires the right to create content in the parent  folder. Other callers get 403. The room manager, a content creator, and the owner of a personal section have  this right. The call changes data. Do not repeat it. Each call creates one more folder. In portal storage, every  new folder has the same title. In a connected storage, a taken title gets a free name instead. The portal  notifies the room members about each new folder. Take the ID of the new folder from `id`. To upload files into  it, use `POST api/2.0/files/{folderId}/upload`. To create a room, use `POST api/2.0/files/rooms`. The call  returns 400 if the title is empty, has only spaces, or is too long. It returns 403 if the parent does not exist  or is in the archive. It also returns 403 in the Rooms, Forms, and AI agents section roots, which hold only  rooms. For a string ID that is not a folder of a connected storage, the call returns 404.  If the folder is in a full connected storage other than SharePoint, the call can return 400.  The user has to free up space there first.  Raises the `folder.created` webhook.
     * Responses:
     *  - 200: The folder that was created
     *  - 400: The request body cannot be read or has no `title`, or the title is empty, blank or longer than 165 characters, or the connected storage other than SharePoint that holds the parent folder has no free space left in its own account; free up space there and repeat the call
     *  - 403: The caller may not create content in the parent folder, or the parent does not exist, lies in the archive or is a section root that holds only rooms
     *  - 404: The parent folder id is a string that is not the id of a folder in a known third-party storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-folder/
     *
     *
     * @param folderId The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title.
     * @param createFolderRequest The title carried by the request body.
     * @return [FolderWrapper]
     */
    @POST("api/2.0/files/folder/{folderId}")
    suspend fun createFolder(@Path("folderId") folderId: kotlin.Int, @Body createFolderRequest: CreateFolderRequest): Response<FolderWrapper>

    /**
     * POST api/2.0/files/folder/{folderId}
     * Create a folder (third-party storage)
     * Creates a folder in the parent folder named in the path. Requires the right to create content in the parent  folder. Other callers get 403. The room manager, a content creator, and the owner of a personal section have  this right. The call changes data. Do not repeat it. Each call creates one more folder. In portal storage, every  new folder has the same title. In a connected storage, a taken title gets a free name instead. The portal  notifies the room members about each new folder. Take the ID of the new folder from `id`. To upload files into  it, use `POST api/2.0/files/{folderId}/upload`. To create a room, use `POST api/2.0/files/rooms`. The call  returns 400 if the title is empty, has only spaces, or is too long. It returns 403 if the parent does not exist  or is in the archive. It also returns 403 in the Rooms, Forms, and AI agents section roots, which hold only  rooms. For a string ID that is not a folder of a connected storage, the call returns 404.  If the folder is in a full connected storage other than SharePoint, the call can return 400.  The user has to free up space there first.  Raises the `folder.created` webhook.
     * Responses:
     *  - 200: The folder that was created
     *  - 400: The request body cannot be read or has no `title`, or the title is empty, blank or longer than 165 characters, or the connected storage other than SharePoint that holds the parent folder has no free space left in its own account; free up space there and repeat the call
     *  - 403: The caller may not create content in the parent folder, or the parent does not exist, lies in the archive or is a section root that holds only rooms
     *  - 404: The parent folder id is a string that is not the id of a folder in a known third-party storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-folder/
     *
     *
     * @param folderId The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title.
     * @param createFolderRequest The title carried by the request body.
     * @return [ThirdPartyFolderWrapper]
     */
    @POST("api/2.0/files/folder/{folderId}")
    suspend fun createFolder(@Path("folderId") folderId: kotlin.String, @Body createFolderRequest: CreateFolderRequest): Response<ThirdPartyFolderWrapper>

    /**
     * POST api/2.0/files/folder/{id}/link
     * Create the folder primary external link
     * Returns the primary external link of a folder or a room, and creates it if it does not exist. The call uses the body  only when it creates the link. If the link exists, the call returns it unchanged. Requires the right to manage the  links of the folder. Other callers get 403. The room manager has this right, but a content creator does not. The  call changes data only when it creates the link. You can repeat it, and later calls return the same link. To change  a link, use `PUT api/2.0/files/folder/{id}/links`. If `access` grants nothing, the call creates no link and returns  an empty response. Read the address from `sharedTo.shareLink`. The call returns 400 if the title or password is too  long, or the password breaks the portal policy. It also returns 400 if `expirationDate` is more than 10 years ahead.  It also returns 403 if folder links cannot have this access level. The link limit and a ban on external links  outside public rooms also return 403. If the folder does not exist, the call returns 404. If the primary link was  revoked, the call creates a new one with a new ID. Until then, `GET api/2.0/files/folder/{id}/link` returns 404. On  an item of a private room, a link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. It may also carry  `linkSecretWraps`, the link's secret wrapped for the room owner and room managers. Such a link reads only and takes  `passwordRequired` instead of `password`. A new link without `passwordRequired` asks for a password. Only a file  link with `expirationDate` may set `passwordRequired` to false. On other items, the call ignores `passwordRequired`,  `linkSecretWraps`, and the key fields. A visitor opens such a link only with its proof, through `POST  api/2.0/files/share/{key}/password`. In a private room, only the room owner and room managers create links. Other  callers get 403. Such a link without key fields also returns 403. One with other access or with `denyDownload` also  returns 403. It also returns 403 if `passwordRequired` is false on any other link. Such links are closed while the  portal setting for them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts  downloading also close them. Then the call returns 403. It returns 400 if `linkPublicKey` or `linkProofHash` is not  base64 of 32 bytes. An empty or too long `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A  wrap in `linkSecretWraps` for anybody but the room owner and room managers also returns 400.
     * Responses:
     *  - 200: The primary external link of the folder
     *  - 400: The title or password is longer than 255 characters, the password does not meet the portal password policy, or `expirationDate` lies more than 10 years ahead, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, or `linkSecretWraps` names anybody but the room owner and room managers
     *  - 403: The caller may not manage the links of this folder, the access level is not available for links to this folder, the link limit is reached, or the admin restricts external links to public rooms, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createFolderPrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-folder-primary-external-link/
     *
     *
     * @param id The folder or room the link belongs to.
     * @param folderLinkRequest The link and the way it is to be shaped.
     * @return [FileShareWrapper]
     */
    @POST("api/2.0/files/folder/{id}/link")
    suspend fun createFolderPrimaryExternalLink(@Path("id") id: kotlin.Int, @Body folderLinkRequest: FolderLinkRequest): Response<FileShareWrapper>

    /**
     * POST api/2.0/files/folder/{id}/link
     * Create the folder primary external link (third-party storage)
     * Returns the primary external link of a folder or a room, and creates it if it does not exist. The call uses the body  only when it creates the link. If the link exists, the call returns it unchanged. Requires the right to manage the  links of the folder. Other callers get 403. The room manager has this right, but a content creator does not. The  call changes data only when it creates the link. You can repeat it, and later calls return the same link. To change  a link, use `PUT api/2.0/files/folder/{id}/links`. If `access` grants nothing, the call creates no link and returns  an empty response. Read the address from `sharedTo.shareLink`. The call returns 400 if the title or password is too  long, or the password breaks the portal policy. It also returns 400 if `expirationDate` is more than 10 years ahead.  It also returns 403 if folder links cannot have this access level. The link limit and a ban on external links  outside public rooms also return 403. If the folder does not exist, the call returns 404. If the primary link was  revoked, the call creates a new one with a new ID. Until then, `GET api/2.0/files/folder/{id}/link` returns 404. On  an item of a private room, a link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. It may also carry  `linkSecretWraps`, the link's secret wrapped for the room owner and room managers. Such a link reads only and takes  `passwordRequired` instead of `password`. A new link without `passwordRequired` asks for a password. Only a file  link with `expirationDate` may set `passwordRequired` to false. On other items, the call ignores `passwordRequired`,  `linkSecretWraps`, and the key fields. A visitor opens such a link only with its proof, through `POST  api/2.0/files/share/{key}/password`. In a private room, only the room owner and room managers create links. Other  callers get 403. Such a link without key fields also returns 403. One with other access or with `denyDownload` also  returns 403. It also returns 403 if `passwordRequired` is false on any other link. Such links are closed while the  portal setting for them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts  downloading also close them. Then the call returns 403. It returns 400 if `linkPublicKey` or `linkProofHash` is not  base64 of 32 bytes. An empty or too long `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A  wrap in `linkSecretWraps` for anybody but the room owner and room managers also returns 400.
     * Responses:
     *  - 200: The primary external link of the folder
     *  - 400: The title or password is longer than 255 characters, the password does not meet the portal password policy, or `expirationDate` lies more than 10 years ahead, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, or `linkSecretWraps` names anybody but the room owner and room managers
     *  - 403: The caller may not manage the links of this folder, the access level is not available for links to this folder, the link limit is reached, or the admin restricts external links to public rooms, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createFolderPrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-folder-primary-external-link/
     *
     *
     * @param id The folder or room the link belongs to.
     * @param folderLinkRequest The link and the way it is to be shaped.
     * @return [FileShareWrapper]
     */
    @POST("api/2.0/files/folder/{id}/link")
    suspend fun createFolderPrimaryExternalLink(@Path("id") id: kotlin.String, @Body folderLinkRequest: FolderLinkRequest): Response<FileShareWrapper>

    /**
     * POST api/2.0/files/folder/{folderId}/log/report
     * Start the folder history report generation
     * Starts a job that saves the history of a folder as a report file in the caller's My documents. The file is  an XLSX spreadsheet, or a CSV file if `format` is `Csv`. If both `from` and `to` are left out, the report  covers the whole history. Any user with read access to the folder can call it, except a guest. Other callers  get 403. An AI project and the folders inside it have no history, so the call returns 403 for them. The call  queues work and returns the task, not the report. Repeat  `GET api/2.0/files/folder/{folderId}/log/report` until `isCompleted` is true. Then take the file from  `resultFileId` and `resultFileUrl`. For a CSV file too large for the editor, the URL downloads the file. You can  repeat the call. While a report of the same folder and caller runs, the call returns that task. It starts no  second report. After the report ends, a repeat starts a new report and saves one more file. An XLSX report keeps  at most the 200,000 most recent events by default, and fewer for long events. Its header says how many events it  left out. A CSV report has every event of the period. Only a DocSpace admin gets the IP address, browser, and  platform columns. To stop a running report, use `DELETE api/2.0/files/folder/{folderId}/log/report`. If the  folder does not exist, the call returns 404. It returns 402 only if the login history and audit trail section is  turned off for the portal.
     * Responses:
     *  - 200: The queued report task
     *  - 402: The login history and audit trail section is turned off for this portal
     *  - 403: The caller may not export the history of this folder, or the folder is an AI project or lies inside one
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createReportFolderHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-report-folder-history/
     *
     *
     * @param folderId The folder whose history is exported; the report covers the folder itself and the entries inside it.
     * @param format The file format of the report: `Xlsx` for a spreadsheet, or `Csv` for a comma-separated text file. (optional)
     * @param from The earliest moment an exported entry may have, read in the time zone of the portal; left out, the report  starts at the oldest entry the portal still keeps. (optional)
     * @param to The latest moment an exported entry may have, read in the time zone of the portal; left out, the report ends  at the newest entry. (optional)
     * @return [DocumentBuilderTaskWrapper]
     */
    @POST("api/2.0/files/folder/{folderId}/log/report")
    suspend fun createReportFolderHistory(@Path("folderId") folderId: kotlin.Int, @Query("format") format: AuditReportFormat? = null, @Query("from") from: java.time.OffsetDateTime? = null, @Query("to") to: java.time.OffsetDateTime? = null): Response<DocumentBuilderTaskWrapper>

    /**
     * DELETE api/2.0/files/folder/{folderId}
     * Delete a folder
     * Queues a job that deletes a folder with all its contents. It returns the file operations of the caller,  including the new job. Requires the right to delete the folder. Other callers get 403. The room manager and a  content creator who owns the folder have this right. Editing access is not enough, and a guest also gets 403.  The call queues work and changes data. Do not repeat it. A repeat deletes for good the folder that the first  call moved to the trash. After a deletion for good, a repeated call returns 404. The folder may still exist when  the response arrives. Repeat `GET api/2.0/files/fileops` until the job has `finished` set to true. Then read its  `error` to see if the deletion failed. If `deleteAfter` is true, `GET api/2.0/files/fileops` does not list the  job after it finishes. By default, the job moves the folder to the trash, where you can restore it. If  `immediately` is true, the deletion is final. The deletion is always final in the trash and for a private room  itself. Its subfolders go to the trash. The same applies to the root folder of a connected storage. If a file  inside is blocked, for example open for editing, the job deletes nothing. The call also returns 403 for a room  if `immediately` is not true. If the folder does not exist, the call returns 404. To delete several items in one  call, use `PUT api/2.0/files/fileops/delete`.  Raises the `folder.trashed` webhook for the folder only, when the queued job moves it to the trash. Raises the `folder.deleted` webhook instead when the job deletes the folder for good. Raises the `room.deleted` webhook instead when the folder is a room. Raises the `agent.deleted` webhook instead when it is an AI agent. Raises the `skillSet.deleted` webhook instead when it is a skill set. Raises the `knowledgeBase.deleted` webhook instead when it is a knowledge base.
     * Responses:
     *  - 200: The file operations of the caller, including the deletion just queued
     *  - 403: The caller may not delete the folder, or the folder is a room and `immediately` is not set
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-folder/
     *
     *
     * @param folderId The folder to delete, together with everything it holds.
     * @param deleteFolderRequest How the deletion is to be carried out.
     * @return [FileOperationArrayWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/folder/{folderId}", hasBody = true)
    suspend fun deleteFolder(@Path("folderId") folderId: kotlin.Int, @Body deleteFolderRequest: DeleteFolderRequest): Response<FileOperationArrayWrapper>

    /**
     * DELETE api/2.0/files/folder/{folderId}
     * Delete a folder (third-party storage)
     * Queues a job that deletes a folder with all its contents. It returns the file operations of the caller,  including the new job. Requires the right to delete the folder. Other callers get 403. The room manager and a  content creator who owns the folder have this right. Editing access is not enough, and a guest also gets 403.  The call queues work and changes data. Do not repeat it. A repeat deletes for good the folder that the first  call moved to the trash. After a deletion for good, a repeated call returns 404. The folder may still exist when  the response arrives. Repeat `GET api/2.0/files/fileops` until the job has `finished` set to true. Then read its  `error` to see if the deletion failed. If `deleteAfter` is true, `GET api/2.0/files/fileops` does not list the  job after it finishes. By default, the job moves the folder to the trash, where you can restore it. If  `immediately` is true, the deletion is final. The deletion is always final in the trash and for a private room  itself. Its subfolders go to the trash. The same applies to the root folder of a connected storage. If a file  inside is blocked, for example open for editing, the job deletes nothing. The call also returns 403 for a room  if `immediately` is not true. If the folder does not exist, the call returns 404. To delete several items in one  call, use `PUT api/2.0/files/fileops/delete`.  Raises the `folder.trashed` webhook for the folder only, when the queued job moves it to the trash. Raises the `folder.deleted` webhook instead when the job deletes the folder for good. Raises the `room.deleted` webhook instead when the folder is a room. Raises the `agent.deleted` webhook instead when it is an AI agent. Raises the `skillSet.deleted` webhook instead when it is a skill set. Raises the `knowledgeBase.deleted` webhook instead when it is a knowledge base.
     * Responses:
     *  - 200: The file operations of the caller, including the deletion just queued
     *  - 403: The caller may not delete the folder, or the folder is a room and `immediately` is not set
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-folder/
     *
     *
     * @param folderId The folder to delete, together with everything it holds.
     * @param deleteFolderRequest How the deletion is to be carried out.
     * @return [FileOperationArrayWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/folder/{folderId}", hasBody = true)
    suspend fun deleteFolder(@Path("folderId") folderId: kotlin.String, @Body deleteFolderRequest: DeleteFolderRequest): Response<FileOperationArrayWrapper>

    /**
     * POST api/2.0/files/folder/{folderId}/xlsx
     * Generate XLSX report by folder
     * Rebuilds the spreadsheet with the answers to a form from the Complete folder of a form-filling room. Requires  the right to update the results of the form, which a room manager has. Other callers get 403. The call changes  data and queues work. You can repeat it. A repeat during a run returns that run. A later repeat rewrites the same  spreadsheet. If that spreadsheet was deleted or moved, it creates a new one. The call returns the original form  and the queued job in `task`. In `isNewFile`, it says whether it creates a new spreadsheet or rewrites the  existing one. The file is not ready yet. Repeat `GET api/2.0/files/file/{fileId}/xlsx` with the ID of the form  until the task is completed. The call returns 404 if the folder does not exist, holds no completed form, or the  original form is deleted. It also returns 403 for another kind of folder or room, or a form whose filling is not  started.
     * Responses:
     *  - 200: The queued report task together with the form the answers belong to
     *  - 403: The folder is not a completed-forms folder, the room of the submitted copy is not a form-filling room, the caller may not maintain the form, or the filling of the form is not started
     *  - 404: The folder, the submitted copy or the original form was not found
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for generateXlsxByFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/generate-xlsx-by-folder/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [XlsxReportResponseWrapper]
     */
    @POST("api/2.0/files/folder/{folderId}/xlsx")
    suspend fun generateXlsxByFolder(@Path("folderId") folderId: kotlin.Int): Response<XlsxReportResponseWrapper>

    /**
     * GET api/2.0/files/@favorites
     * Get the Favorites section
     * Returns one page of the files and folders that the caller marked as favorite. Each account has its own  favorites, so the marks of other members do not show here. Any signed-in user can call it. The call is  read-only, but a valid `sortBy` becomes the account's default order. The `CustomOrder` value is not saved. The  list shows folders first, then files, each in the `sortBy` order or the saved default. The `total` field counts  all matching entries. The list skips entries in the trash and entries that the caller can no longer read. Their  favorite marks stay. The call returns 400 if `metadataTemplateId` or `metadataFilters` names an unknown template  or field, or has a malformed condition. To add or remove favorites, use `POST api/2.0/files/favorites` or  `DELETE api/2.0/files/favorites`. To mark one file, you can also use `GET api/2.0/files/favorites/{fileId}`.
     * Responses:
     *  - 200: The Favorites section with one page of the entries the caller marked as favorite
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, the `startIndex` is negative, or the metadata filter names an unknown template or field
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFavoritesFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-favorites-folder/
     *
     *
     * @param userIdOrGroupId Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. (optional)
     * @param filterType Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. (optional)
     * @param count The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. (optional)
     * @param startIndex The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. (optional)
     * @param filterValue The search string the section is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the section unfiltered. (optional)
     * @param metadataTemplateId The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. (optional)
     * @param metadataFilters The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. (optional)
     * @param includeHiddenMetadata Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. (optional)
     * @return [FolderContentWrapper]
     */
    @GET("api/2.0/files/@favorites")
    suspend fun getFavoritesFolder(@Query("userIdOrGroupId") userIdOrGroupId: java.util.UUID? = null, @Query("filterType") filterType: FilterType? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null, @Query("metadataTemplateId") metadataTemplateId: kotlin.Int? = null, @Query("metadataFilters") metadataFilters: kotlin.String? = null, @Query("includeHiddenMetadata") includeHiddenMetadata: kotlin.Boolean? = null): Response<FolderContentWrapper>

    /**
     * GET api/2.0/files/filesusedspace
     * Get used space of files
     * Returns the storage space that documents take in each section of the portal, in bytes. The sections are My  documents, Trash, Rooms, Archive, and AI agents if that feature is on. They come in a fixed order. The  figures cover the whole portal, not the account of the caller. A file in the trash still takes space until the  trash is emptied. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call is read-only. The response does not include the portal quota or storage  outside documents.
     * Responses:
     *  - 200: The space taken by documents in each section, in bytes
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFilesUsedSpace Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-files-used-space/
     *
     *
     * @return [FilesStatisticsResultWrapper]
     */
    @GET("api/2.0/files/filesusedspace")
    suspend fun getFilesUsedSpace(): Response<FilesStatisticsResultWrapper>

    /**
     * GET api/2.0/files/{folderId}/formfilter
     * Get folder form filter
     * Returns the fields of the completed forms in the Complete folder of a form-filling room. Each field has a  key and a value type. To filter by a field, pass a pair as `formsItemKey` and `formsItemType`  of `GET api/2.0/files/{folderId}`. That call then keeps only the completed forms whose field has a value.  Anyone can call it without signing in. The call is read-only. It reads the fields from the search index of  one completed form. So the list fills only after the portal indexes the first submitted form. For any other  folder, an unknown folder, or a folder without completed forms, the call returns an empty list.
     * Responses:
     *  - 200: The form fields that can be used as filters, empty when the folder carries none
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [FormsItemArrayWrapper]
     */
    @GET("api/2.0/files/{folderId}/formfilter")
    suspend fun getFolder(@Path("folderId") folderId: kotlin.Int): Response<FormsItemArrayWrapper>


    /**
    * enum for parameter folderType
    */
    enum class FolderTypeGetFolderByFolderId(val value: kotlin.Int) {
        @Json(name = "0") DEFAULT(0),
        @Json(name = "1") COMMON(1),
        @Json(name = "2") BUNCH(2),
        @Json(name = "3") TRASH(3),
        @Json(name = "5") USER(5),
        @Json(name = "6") SHARE(6),
        @Json(name = "8") Projects(8),
        @Json(name = "10") Favorites(10),
        @Json(name = "11") Recent(11),
        @Json(name = "12") Templates(12),
        @Json(name = "13") Privacy(13),
        @Json(name = "14") VirtualRooms(14),
        @Json(name = "15") FillingFormsRoom(15),
        @Json(name = "16") EditingRoom(16),
        @Json(name = "19") CustomRoom(19),
        @Json(name = "20") Archive(20),
        @Json(name = "21") ThirdpartyBackup(21),
        @Json(name = "22") PublicRoom(22),
        @Json(name = "25") ReadyFormFolder(25),
        @Json(name = "26") InProcessFormFolder(26),
        @Json(name = "27") FormFillingFolderDone(27),
        @Json(name = "28") FormFillingFolderInProgress(28),
        @Json(name = "29") VirtualDataRoom(29),
        @Json(name = "30") RoomTemplates(30),
        @Json(name = "31") AiRoom(31),
        @Json(name = "32") Knowledge(32),
        @Json(name = "33") ChatOutputs(33),
        @Json(name = "34") AiAgents(34),
        @Json(name = "35") DefaultTemplates(35),
        @Json(name = "36") Forms(36),
        @Json(name = "37") Ai(37),
        @Json(name = "38") InstructionsRoom(38),
        @Json(name = "39") KnowledgeRoom(39),
        @Json(name = "40") AiProjectRoom(40),
        @Json(name = "41") AiHub(41),
        @Json(name = "42") PrivateRooms(42)
    }

    /**
     * GET api/2.0/files/{folderId}
     * Get a folder by ID
     * Returns one page of the contents of a folder. The response has the subfolders in `folders`, the files in  `files`, and the folder itself in `current`. The chain of parent folders is in `pathParts`. Requires read access  to the folder. Other callers get 403. Without signing in, a caller needs an external link to the folder. The  call changes data of the caller only. It clears the new-item marks of the folder. It also saves a valid `sortBy`  and `sortOrder` as the default order of the account. The `CustomOrder` value is not saved. It sorts by title  outside a room with indexing. You can repeat the call.  With a filter, the call searches the whole subtree by default. The AI rooms root, and the rooms root with  `searchArea` AiHub, list rooms only. An AI project lists no files or folders, with a `total` of 0. The text  filter also searches indexed document content. Indexing runs in the background, so a new file can be missing  from the results at first. Use `count` and `startIndex` to page through the result. The `total` field counts all  matching entries. To filter by metadata with a typed body, use `POST api/2.0/files/{folderId}/search`. The call  returns 400 for a wrong parameter type, a `count` out of range, or a negative `startIndex`. An invalid metadata  filter also returns 400. It also returns 400 if `roomId` is not a number but the folder ID is. It also returns  403 for a folder in the trash. If the folder does not exist, the call returns 404. For an anonymous caller, it  returns 403 instead. While the end-to-end encrypted rooms app is off, a private room and its items also return  404. If the connected storage of the folder does not answer or fails, the call returns 502.
     * Responses:
     *  - 200: One page of the folder contents, with the folder itself and the chain of its parents
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, the `startIndex` is negative, or the `roomId` is not a number while the folder id is one
     *  - 403: The caller may not read this folder, the folder lies inside Trash, or an anonymous caller asks for a folder that does not exist
     *  - 404: The folder does not exist, or it is a private room or lies in one while the encrypted rooms app is off
     *  - 502: The connected storage of the folder did not answer or failed to list it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderByFolderId Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-by-folder-id/
     *
     *
     * @param folderId The folder whose contents are listed. Each section root has an operation of its own, such as  `GET api/2.0/files/@my`, and every other folder is opened by the identifier a listing gave for it.
     * @param userIdOrGroupId Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. (optional)
     * @param sharedBy Restricts the listing to the entries this member shared, which narrows a shared listing down to what one  person handed out. (optional)
     * @param filterType Narrows the listing to a single kind of entry, such as documents, spreadsheets, images or one type of room.  Omit it to list every kind the folder holds. (optional)
     * @param roomId Keeps only the entries that lie in this room, which matters when the listing being read gathers entries from  more than one of them. (optional)
     * @param folderType Keeps only the folders of these kinds, each given as the number of a folder type; it is how a listing is  narrowed down to, say, the form-filling folders of a room. (optional)
     * @param excludeSubject Turns `userIdOrGroupId` around: with true the entries of that member or group are the ones left out, with  false they are the only ones kept. (optional)
     * @param applyFilterOption Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered. (optional)
     * @param withSubFolders Whether a narrowed request reaches into the subfolders: with true, which is what an omitted parameter means,  matching entries are gathered from the whole subtree, with false only the top level is read. It makes a  difference only once `filterType`, `userIdOrGroupId` or `filterValue` narrows the request, because an  unfiltered listing always shows the top level alone. (optional)
     * @param extension Keeps only the files carrying one of these extensions, several of them separated by commas; the leading dot is  optional. (optional)
     * @param searchArea Which area a listing that spans several of them is taken from - the active rooms, the archive, the room  templates or the form-filling rooms. A folder that belongs to one area only settles the area itself and  ignores the parameter. (optional)
     * @param formsItemKey Keeps only the completed forms whose form field of this name holds a value. Take the name from  `GET api/2.0/files/{folderId}/formfilter`, and use it in the folder that gathers the completed copies of a  form-filling room. (optional)
     * @param formsItemType The kind of the form field named by `formsItemKey`, taken from the same list; the two are sent together. (optional)
     * @param count The size of one page of the listing. Pair it with `startIndex` to walk through the result, and compare the two  with `total` in the response to see when the last page has been read. (optional)
     * @param startIndex The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. A recognized value other than `CustomOrder` is also saved as  the default order of the account and reused by later listings that omit the parameter. `CustomOrder` and a  value matching none of the fields leave that saved order in place. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. It is saved together with `sortBy` as the default order  of the account, unless `sortBy` is `CustomOrder`. (optional)
     * @param filterValue The search string the listing is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the folder unfiltered. (optional)
     * @param location Where the entries of a tag-based listing have to live to be kept: `Room` keeps what lies in a room,  `Documents` what lies in a personal section, and `Link` what was reached through an external link that is  still valid. It shapes the Favorites and Recent listings and does nothing in an ordinary folder. (optional)
     * @param metadataTemplateId The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  Supported for the rooms, the trash, the regular folders and the Shared with me, Recent and Favorites sections  (the third-party entries never carry metadata and are left out); the Templates and Private sections reject it with 400. (optional)
     * @param metadataFilters The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq (the whole value) or contains (a part of it); a number or a date field takes range with inclusive bounds,  or gt, gte, lt, lte with the single bound in value; a choice field takes in. A date-only bound covers the whole day,  so to:2026-06-30 includes the values stored on 30 June and gt:2026-06-30 starts after it.  A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.  The same filter is taken as a typed request body by POST api/2.0/files/{folderId}/search. (optional)
     * @param includeHiddenMetadata Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. (optional)
     * @return [FolderContentWrapper]
     */
    @GET("api/2.0/files/{folderId}")
    suspend fun getFolderByFolderId(@Path("folderId") folderId: kotlin.Int, @Query("userIdOrGroupId") userIdOrGroupId: java.util.UUID? = null, @Query("sharedBy") sharedBy: java.util.UUID? = null, @Query("filterType") filterType: FilterType? = null, @Query("roomId") roomId: kotlin.Int? = null, @Query("folderType") folderType: @JvmSuppressWildcards kotlin.collections.List<kotlin.Int>? = null, @Query("excludeSubject") excludeSubject: kotlin.Boolean? = null, @Query("applyFilterOption") applyFilterOption: ApplyFilterOption? = null, @Query("withSubFolders") withSubFolders: kotlin.Boolean? = null, @Query("extension") extension: kotlin.String? = null, @Query("searchArea") searchArea: SearchArea? = null, @Query("formsItemKey") formsItemKey: kotlin.String? = null, @Query("formsItemType") formsItemType: kotlin.String? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null, @Query("location") location: RequestLocation? = null, @Query("metadataTemplateId") metadataTemplateId: kotlin.Int? = null, @Query("metadataFilters") metadataFilters: kotlin.String? = null, @Query("includeHiddenMetadata") includeHiddenMetadata: kotlin.Boolean? = null): Response<FolderContentWrapper>

    /**
     * GET api/2.0/files/{folderId}
     * Get a folder by ID (third-party storage)
     * Returns one page of the contents of a folder. The response has the subfolders in `folders`, the files in  `files`, and the folder itself in `current`. The chain of parent folders is in `pathParts`. Requires read access  to the folder. Other callers get 403. Without signing in, a caller needs an external link to the folder. The  call changes data of the caller only. It clears the new-item marks of the folder. It also saves a valid `sortBy`  and `sortOrder` as the default order of the account. The `CustomOrder` value is not saved. It sorts by title  outside a room with indexing. You can repeat the call.  With a filter, the call searches the whole subtree by default. The AI rooms root, and the rooms root with  `searchArea` AiHub, list rooms only. An AI project lists no files or folders, with a `total` of 0. The text  filter also searches indexed document content. Indexing runs in the background, so a new file can be missing  from the results at first. Use `count` and `startIndex` to page through the result. The `total` field counts all  matching entries. To filter by metadata with a typed body, use `POST api/2.0/files/{folderId}/search`. The call  returns 400 for a wrong parameter type, a `count` out of range, or a negative `startIndex`. An invalid metadata  filter also returns 400. It also returns 400 if `roomId` is not a number but the folder ID is. It also returns  403 for a folder in the trash. If the folder does not exist, the call returns 404. For an anonymous caller, it  returns 403 instead. While the end-to-end encrypted rooms app is off, a private room and its items also return  404. If the connected storage of the folder does not answer or fails, the call returns 502.
     * Responses:
     *  - 200: One page of the folder contents, with the folder itself and the chain of its parents
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, the `startIndex` is negative, or the `roomId` is not a number while the folder id is one
     *  - 403: The caller may not read this folder, the folder lies inside Trash, or an anonymous caller asks for a folder that does not exist
     *  - 404: The folder does not exist, or it is a private room or lies in one while the encrypted rooms app is off
     *  - 502: The connected storage of the folder did not answer or failed to list it
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderByFolderId Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-by-folder-id/
     *
     *
     * @param folderId The folder whose contents are listed. Each section root has an operation of its own, such as  `GET api/2.0/files/@my`, and every other folder is opened by the identifier a listing gave for it.
     * @param userIdOrGroupId Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. (optional)
     * @param sharedBy Restricts the listing to the entries this member shared, which narrows a shared listing down to what one  person handed out. (optional)
     * @param filterType Narrows the listing to a single kind of entry, such as documents, spreadsheets, images or one type of room.  Omit it to list every kind the folder holds. (optional)
     * @param roomId Keeps only the entries that lie in this room, which matters when the listing being read gathers entries from  more than one of them. (optional)
     * @param folderType Keeps only the folders of these kinds, each given as the number of a folder type; it is how a listing is  narrowed down to, say, the form-filling folders of a room. (optional)
     * @param excludeSubject Turns `userIdOrGroupId` around: with true the entries of that member or group are the ones left out, with  false they are the only ones kept. (optional)
     * @param applyFilterOption Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered. (optional)
     * @param withSubFolders Whether a narrowed request reaches into the subfolders: with true, which is what an omitted parameter means,  matching entries are gathered from the whole subtree, with false only the top level is read. It makes a  difference only once `filterType`, `userIdOrGroupId` or `filterValue` narrows the request, because an  unfiltered listing always shows the top level alone. (optional)
     * @param extension Keeps only the files carrying one of these extensions, several of them separated by commas; the leading dot is  optional. (optional)
     * @param searchArea Which area a listing that spans several of them is taken from - the active rooms, the archive, the room  templates or the form-filling rooms. A folder that belongs to one area only settles the area itself and  ignores the parameter. (optional)
     * @param formsItemKey Keeps only the completed forms whose form field of this name holds a value. Take the name from  `GET api/2.0/files/{folderId}/formfilter`, and use it in the folder that gathers the completed copies of a  form-filling room. (optional)
     * @param formsItemType The kind of the form field named by `formsItemKey`, taken from the same list; the two are sent together. (optional)
     * @param count The size of one page of the listing. Pair it with `startIndex` to walk through the result, and compare the two  with `total` in the response to see when the last page has been read. (optional)
     * @param startIndex The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. A recognized value other than `CustomOrder` is also saved as  the default order of the account and reused by later listings that omit the parameter. `CustomOrder` and a  value matching none of the fields leave that saved order in place. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. It is saved together with `sortBy` as the default order  of the account, unless `sortBy` is `CustomOrder`. (optional)
     * @param filterValue The search string the listing is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the folder unfiltered. (optional)
     * @param location Where the entries of a tag-based listing have to live to be kept: `Room` keeps what lies in a room,  `Documents` what lies in a personal section, and `Link` what was reached through an external link that is  still valid. It shapes the Favorites and Recent listings and does nothing in an ordinary folder. (optional)
     * @param metadataTemplateId The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  Supported for the rooms, the trash, the regular folders and the Shared with me, Recent and Favorites sections  (the third-party entries never carry metadata and are left out); the Templates and Private sections reject it with 400. (optional)
     * @param metadataFilters The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq (the whole value) or contains (a part of it); a number or a date field takes range with inclusive bounds,  or gt, gte, lt, lte with the single bound in value; a choice field takes in. A date-only bound covers the whole day,  so to:2026-06-30 includes the values stored on 30 June and gt:2026-06-30 starts after it.  A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}.  The same filter is taken as a typed request body by POST api/2.0/files/{folderId}/search. (optional)
     * @param includeHiddenMetadata Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. (optional)
     * @return [ThirdPartyFolderContentWrapper]
     */
    @GET("api/2.0/files/{folderId}")
    suspend fun getFolderByFolderId(@Path("folderId") folderId: kotlin.String, @Query("userIdOrGroupId") userIdOrGroupId: java.util.UUID? = null, @Query("sharedBy") sharedBy: java.util.UUID? = null, @Query("filterType") filterType: FilterType? = null, @Query("roomId") roomId: kotlin.String? = null, @Query("folderType") folderType: @JvmSuppressWildcards kotlin.collections.List<kotlin.Int>? = null, @Query("excludeSubject") excludeSubject: kotlin.Boolean? = null, @Query("applyFilterOption") applyFilterOption: ApplyFilterOption? = null, @Query("withSubFolders") withSubFolders: kotlin.Boolean? = null, @Query("extension") extension: kotlin.String? = null, @Query("searchArea") searchArea: SearchArea? = null, @Query("formsItemKey") formsItemKey: kotlin.String? = null, @Query("formsItemType") formsItemType: kotlin.String? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null, @Query("location") location: RequestLocation? = null, @Query("metadataTemplateId") metadataTemplateId: kotlin.Int? = null, @Query("metadataFilters") metadataFilters: kotlin.String? = null, @Query("includeHiddenMetadata") includeHiddenMetadata: kotlin.Boolean? = null): Response<ThirdPartyFolderContentWrapper>

    /**
     * GET api/2.0/files/folder/{folderId}/log
     * Get folder history
     * Returns the history of a folder and of the entries inside it. Each record names the action, its time, and the  user who did it. The records of one action form one entry, and its other records are in `related`. The list  starts with the most recent entry. Paging with `startIndex` and `count` counts records, so a page can hold  fewer entries. The response headers carry the total number of records, and the body does not. Requires read  access to the folder. Other callers get 403. An AI project and the folders inside it have no history. For them  the call returns 403 to everyone. A caller who only fills forms in a form-filling folder sees only  the entries available to them. The call is read-only. If the folder does not exist,  the call returns 404. The call returns 400 if `count` is out of range or a date has a wrong format. To get  the history as a file, use `POST api/2.0/files/folder/{folderId}/log/report`.
     * Responses:
     *  - 200: One page of the folder history, the most recent record first
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or `fromDate` or `toDate` is not a date and time ending in `Z` or a UTC offset
     *  - 403: The caller may not read this folder, or the folder is an AI project or lies inside one
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-history/
     *
     *
     * @param folderId The folder whose activity log is read; the log covers the folder itself and the entries inside it.
     * @param fromDate The earliest moment an entry may have, read in the time zone of the portal; left out, the log starts at the  oldest entry the portal still keeps. (optional)
     * @param toDate The latest moment an entry may have, read in the time zone of the portal; left out, the log ends at the newest  entry. (optional)
     * @param count How many history records one page covers. (optional)
     * @param startIndex How many history records to skip before the page begins, counted from the newest one. To take the next page,  add the page size to it. (optional)
     * @return [HistoryArrayWrapper]
     */
    @GET("api/2.0/files/folder/{folderId}/log")
    suspend fun getFolderHistory(@Path("folderId") folderId: kotlin.Int, @Query("fromDate") fromDate: java.time.OffsetDateTime? = null, @Query("toDate") toDate: java.time.OffsetDateTime? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<HistoryArrayWrapper>

    /**
     * GET api/2.0/files/folder/{folderId}
     * Get folder information
     * Returns the properties of one folder or room, without its contents. Requires read access to the folder. Other  callers get 403. Without signing in, a caller needs an external link to the folder. Without such a link, the  call returns 401. The call is read-only. It does not clear the new-item marks of the folder. If the folder does  not exist, the call returns 404. To list the contents, use `GET api/2.0/files/{folderId}`. To get the chain of  parent folders, use `GET api/2.0/files/folder/{folderId}/path`. While the end-to-end encrypted rooms app is off,  a private room and its items also return 404.
     * Responses:
     *  - 200: The folder itself - its title, its parent, the moments it was created and changed, the access the caller has to it, how many items in it are new for them, and the room settings when the folder is a room; nothing about the items it holds
     *  - 401: An anonymous caller has no external link that grants access to the folder
     *  - 403: The caller may not read this folder
     *  - 404: The folder does not exist, or it is a private room or lies in one while the encrypted rooms app is off
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-info/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [FolderWrapper]
     */
    @GET("api/2.0/files/folder/{folderId}")
    suspend fun getFolderInfo(@Path("folderId") folderId: kotlin.Int): Response<FolderWrapper>

    /**
     * GET api/2.0/files/folder/{folderId}
     * Get folder information (third-party storage)
     * Returns the properties of one folder or room, without its contents. Requires read access to the folder. Other  callers get 403. Without signing in, a caller needs an external link to the folder. Without such a link, the  call returns 401. The call is read-only. It does not clear the new-item marks of the folder. If the folder does  not exist, the call returns 404. To list the contents, use `GET api/2.0/files/{folderId}`. To get the chain of  parent folders, use `GET api/2.0/files/folder/{folderId}/path`. While the end-to-end encrypted rooms app is off,  a private room and its items also return 404.
     * Responses:
     *  - 200: The folder itself - its title, its parent, the moments it was created and changed, the access the caller has to it, how many items in it are new for them, and the room settings when the folder is a room; nothing about the items it holds
     *  - 401: An anonymous caller has no external link that grants access to the folder
     *  - 403: The caller may not read this folder
     *  - 404: The folder does not exist, or it is a private room or lies in one while the encrypted rooms app is off
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-info/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [ThirdPartyFolderWrapper]
     */
    @GET("api/2.0/files/folder/{folderId}")
    suspend fun getFolderInfo(@Path("folderId") folderId: kotlin.String): Response<ThirdPartyFolderWrapper>

    /**
     * GET api/2.0/files/folder/{id}/links
     * Get folder external links
     * Returns the external links of a folder or a room, including the primary link. The call returns at most the first  100 links, without paging. Requires read access if the folder is a room. Other callers get 403. A caller who can  read the room but may not see its links gets an empty list. In other folders, a caller who cannot manage links  gets an empty list. In a public room, an unreadable folder returns 403. So an empty list does not prove that the  folder has no links. The call is read-only. If the folder does not exist, the call returns 404. To change or  revoke a link, pass its ID to `PUT api/2.0/files/folder/{id}/links`. To get only the primary link, use `GET  api/2.0/files/folder/{id}/link`.
     * Responses:
     *  - 200: The external links of the folder, or an empty list when the caller may not see them
     *  - 403: The folder is a room that the caller cannot read
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderLinks Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-links/
     *
     *
     * @param id The folder or room whose external links are listed.
     * @return [FileShareArrayWrapper]
     */
    @GET("api/2.0/files/folder/{id}/links")
    suspend fun getFolderLinks(@Path("id") id: kotlin.Int): Response<FileShareArrayWrapper>

    /**
     * GET api/2.0/files/folder/{id}/links
     * Get folder external links (third-party storage)
     * Returns the external links of a folder or a room, including the primary link. The call returns at most the first  100 links, without paging. Requires read access if the folder is a room. Other callers get 403. A caller who can  read the room but may not see its links gets an empty list. In other folders, a caller who cannot manage links  gets an empty list. In a public room, an unreadable folder returns 403. So an empty list does not prove that the  folder has no links. The call is read-only. If the folder does not exist, the call returns 404. To change or  revoke a link, pass its ID to `PUT api/2.0/files/folder/{id}/links`. To get only the primary link, use `GET  api/2.0/files/folder/{id}/link`.
     * Responses:
     *  - 200: The external links of the folder, or an empty list when the caller may not see them
     *  - 403: The folder is a room that the caller cannot read
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderLinks Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-links/
     *
     *
     * @param id The folder or room whose external links are listed.
     * @return [FileShareArrayWrapper]
     */
    @GET("api/2.0/files/folder/{id}/links")
    suspend fun getFolderLinks(@Path("id") id: kotlin.String): Response<FileShareArrayWrapper>

    /**
     * GET api/2.0/files/folder/{folderId}/path
     * Get the folder path
     * Returns the chain of folders from the section root down to the given folder. The folder itself is the last  entry. Use it for a breadcrumb trail or to find the section of a folder. Requires read access to the folder.  Other callers get 403. The call is read-only. The chain has only the folders that the caller can see. So a user  with access to a deep folder gets a shorter chain than the room manager. The call returns the whole chain,  without paging. If the folder does not exist, the call returns 404. To list the contents of a folder, use  `GET api/2.0/files/{folderId}`.
     * Responses:
     *  - 200: The chain of folders leading to the folder, the section root first
     *  - 403: The caller may not read this folder
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderPath Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-path/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [FileEntryBaseArrayWrapper]
     */
    @GET("api/2.0/files/folder/{folderId}/path")
    suspend fun getFolderPath(@Path("folderId") folderId: kotlin.Int): Response<FileEntryBaseArrayWrapper>

    /**
     * GET api/2.0/files/folder/{folderId}/path
     * Get the folder path (third-party storage)
     * Returns the chain of folders from the section root down to the given folder. The folder itself is the last  entry. Use it for a breadcrumb trail or to find the section of a folder. Requires read access to the folder.  Other callers get 403. The call is read-only. The chain has only the folders that the caller can see. So a user  with access to a deep folder gets a shorter chain than the room manager. The call returns the whole chain,  without paging. If the folder does not exist, the call returns 404. To list the contents of a folder, use  `GET api/2.0/files/{folderId}`.
     * Responses:
     *  - 200: The chain of folders leading to the folder, the section root first
     *  - 403: The caller may not read this folder
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderPath Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-path/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [FileEntryBaseArrayWrapper]
     */
    @GET("api/2.0/files/folder/{folderId}/path")
    suspend fun getFolderPath(@Path("folderId") folderId: kotlin.String): Response<FileEntryBaseArrayWrapper>

    /**
     * GET api/2.0/files/folder/{id}/link
     * Get the folder primary external link
     * Returns the primary external link of a folder or a room, and creates it if the folder has none. A new link gives  read access, with no password and no expiry. Read the address from `sharedTo.shareLink`. Requires the right to  manage the links of the folder. Other callers get 403. The room manager has this right, but a user with read  access does not. In a private room, the call never creates a link and returns 403 if the folder has none. A  caller who is not signed in and has no external link gets 401. The first call can change data. Later calls are  read-only and return the same link. If the primary link was revoked, the call returns 404 and creates no new  one. If the folder does not exist, the call also returns 404. If a string `id` points to a storage account that  is not connected, the call returns 400. To list all external links of the folder, use `GET  api/2.0/files/folder/{id}/links`.
     * Responses:
     *  - 200: The primary external link of the folder
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or a third-party identifier refers to a storage account that is not connected
     *  - 401: An anonymous caller has no external link
     *  - 403: The caller may not manage the links of this folder
     *  - 404: The folder does not exist, or its primary link was revoked
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderPrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-primary-external-link/
     *
     *
     * @param id The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
     * @param count How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. (optional)
     * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
     * @return [FileShareWrapper]
     */
    @GET("api/2.0/files/folder/{id}/link")
    suspend fun getFolderPrimaryExternalLink(@Path("id") id: kotlin.Int, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<FileShareWrapper>

    /**
     * GET api/2.0/files/folder/{id}/link
     * Get the folder primary external link (third-party storage)
     * Returns the primary external link of a folder or a room, and creates it if the folder has none. A new link gives  read access, with no password and no expiry. Read the address from `sharedTo.shareLink`. Requires the right to  manage the links of the folder. Other callers get 403. The room manager has this right, but a user with read  access does not. In a private room, the call never creates a link and returns 403 if the folder has none. A  caller who is not signed in and has no external link gets 401. The first call can change data. Later calls are  read-only and return the same link. If the primary link was revoked, the call returns 404 and creates no new  one. If the folder does not exist, the call also returns 404. If a string `id` points to a storage account that  is not connected, the call returns 400. To list all external links of the folder, use `GET  api/2.0/files/folder/{id}/links`.
     * Responses:
     *  - 200: The primary external link of the folder
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or a third-party identifier refers to a storage account that is not connected
     *  - 401: An anonymous caller has no external link
     *  - 403: The caller may not manage the links of this folder
     *  - 404: The folder does not exist, or its primary link was revoked
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderPrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-primary-external-link/
     *
     *
     * @param id The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string.
     * @param count How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. (optional)
     * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
     * @return [FileShareWrapper]
     */
    @GET("api/2.0/files/folder/{id}/link")
    suspend fun getFolderPrimaryExternalLink(@Path("id") id: kotlin.String, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<FileShareWrapper>

    /**
     * GET api/2.0/files/{folderId}/subfolders
     * Get subfolders
     * Returns the subfolders directly inside a folder, ordered by title. The list has no files and no contents of the  subfolders. Requires read access to the folder. Other callers get 403. The call is read-only, and it does not  clear the new-item marks. The list has only the subfolders that the caller can see. The call returns the  whole list in one response, without paging and filters. If the folder does not exist or was deleted for good, the call  returns 404. To page, filter, or get the files too, use `GET api/2.0/files/{folderId}`.
     * Responses:
     *  - 200: The direct subfolders of the folder, ordered by title
     *  - 403: The caller may not read this folder
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolders Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folders/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [FileEntryBaseArrayWrapper]
     */
    @GET("api/2.0/files/{folderId}/subfolders")
    suspend fun getFolders(@Path("folderId") folderId: kotlin.Int): Response<FileEntryBaseArrayWrapper>

    /**
     * GET api/2.0/files/{folderId}/subfolders
     * Get subfolders (third-party storage)
     * Returns the subfolders directly inside a folder, ordered by title. The list has no files and no contents of the  subfolders. Requires read access to the folder. Other callers get 403. The call is read-only, and it does not  clear the new-item marks. The list has only the subfolders that the caller can see. The call returns the  whole list in one response, without paging and filters. If the folder does not exist or was deleted for good, the call  returns 404. To page, filter, or get the files too, use `GET api/2.0/files/{folderId}`.
     * Responses:
     *  - 200: The direct subfolders of the folder, ordered by title
     *  - 403: The caller may not read this folder
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolders Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folders/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [FileEntryBaseArrayWrapper]
     */
    @GET("api/2.0/files/{folderId}/subfolders")
    suspend fun getFolders(@Path("folderId") folderId: kotlin.String): Response<FileEntryBaseArrayWrapper>

    /**
     * GET api/2.0/files/@forms
     * Get the Forms section
     * Returns one page of the Forms section, the list of form-filling rooms that the caller can read. The  call does not open the rooms, so `files` is empty. To read a room, use `GET api/2.0/files/{folderId}` with  its ID. Any signed-in user can call it. The call is read-only, but a valid `sortBy` becomes the  account's default order. The `CustomOrder` value is not saved. The `total` field counts all matching rooms. The  call returns 400 if `metadataTemplateId` or `metadataFilters` names an unknown template or field, or has a  malformed condition. In `GET api/2.0/files/rooms`, these rooms show only when `searchArea` is `Forms`.
     * Responses:
     *  - 200: The Forms section with one page of the form-filling rooms available to the caller
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, the `startIndex` is negative, or the metadata filter names an unknown template or field
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFormsFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-forms-folder/
     *
     *
     * @param userIdOrGroupId Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. (optional)
     * @param filterType Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. (optional)
     * @param count The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. (optional)
     * @param startIndex The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. (optional)
     * @param filterValue The search string the section is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the section unfiltered. (optional)
     * @param metadataTemplateId The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. (optional)
     * @param metadataFilters The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. (optional)
     * @param includeHiddenMetadata Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. (optional)
     * @return [FolderContentWrapper]
     */
    @GET("api/2.0/files/@forms")
    suspend fun getFormsFolder(@Query("userIdOrGroupId") userIdOrGroupId: java.util.UUID? = null, @Query("filterType") filterType: FilterType? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null, @Query("metadataTemplateId") metadataTemplateId: kotlin.Int? = null, @Query("metadataFilters") metadataFilters: kotlin.String? = null, @Query("includeHiddenMetadata") includeHiddenMetadata: kotlin.Boolean? = null): Response<FolderContentWrapper>

    /**
     * GET api/2.0/files/@my
     * Get the My documents section
     * Returns one page of the caller's personal My documents section. Other members  do not see its entries until the owner shares them. Any signed-in user can call it. A guest usually has no  personal section, and the call then returns 404. The call is read-only, but a valid `sortBy` becomes  the account's default order. The `CustomOrder` value is not saved. Without filters, the call lists only the top  level of the section. With `filterType`, `userIdOrGroupId`, `filterValue`, or a metadata filter, it searches the  whole section. It matches `filterValue` against titles and indexed document content. A new file can be missing  from that search until the portal indexes it. The `total` field counts all matching entries. The call returns  400 if `metadataTemplateId` or `metadataFilters` names an unknown template or field, or has a malformed  condition. To open a folder of the section, use `GET api/2.0/files/{folderId}`.
     * Responses:
     *  - 200: The My documents section with one page of its contents
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, the `startIndex` is negative, or the metadata filter names an unknown template or field
     *  - 404: This account has no personal section
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getMyFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-my-folder/
     *
     *
     * @param userIdOrGroupId Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. (optional)
     * @param filterType Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. (optional)
     * @param applyFilterOption Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered. (optional)
     * @param count The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. (optional)
     * @param startIndex The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. (optional)
     * @param filterValue The text to search for in the section. Omit it to list the section unfiltered. (optional)
     * @param metadataTemplateId The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. (optional)
     * @param metadataFilters The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. (optional)
     * @param includeHiddenMetadata Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. (optional)
     * @return [FolderContentWrapper]
     */
    @GET("api/2.0/files/@my")
    suspend fun getMyFolder(@Query("userIdOrGroupId") userIdOrGroupId: java.util.UUID? = null, @Query("filterType") filterType: FilterType? = null, @Query("applyFilterOption") applyFilterOption: ApplyFilterOption? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null, @Query("metadataTemplateId") metadataTemplateId: kotlin.Int? = null, @Query("metadataFilters") metadataFilters: kotlin.String? = null, @Query("includeHiddenMetadata") includeHiddenMetadata: kotlin.Boolean? = null): Response<FolderContentWrapper>

    /**
     * GET api/2.0/files/{folderId}/news
     * Get new folder items
     * Returns the entries of a folder that are new for the caller. These are files and folders created or changed  since the caller last opened the folder. The list starts with the most recently changed entry. Each user gets  their own list. Requires read access to the folder. Other callers get 403. The call is read-only. It does not  clear the new-item marks, so a repeated call returns the same entries. To clear them, open the folder with  `GET api/2.0/files/{folderId}`. A mark disappears when its entry is deleted or moved out of reach. The call  returns the whole list in one response, without paging and filters. It also returns 403 for a folder in the trash. If  the folder does not exist, the call returns 404.
     * Responses:
     *  - 200: The entries of the folder that are new for the caller
     *  - 403: The caller may not read this folder, or the folder lies inside Trash
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getNewFolderItems Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-new-folder-items/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [FileEntryBaseArrayWrapper]
     */
    @GET("api/2.0/files/{folderId}/news")
    suspend fun getNewFolderItems(@Path("folderId") folderId: kotlin.Int): Response<FileEntryBaseArrayWrapper>

    /**
     * GET api/2.0/files/{folderId}/news
     * Get new folder items (third-party storage)
     * Returns the entries of a folder that are new for the caller. These are files and folders created or changed  since the caller last opened the folder. The list starts with the most recently changed entry. Each user gets  their own list. Requires read access to the folder. Other callers get 403. The call is read-only. It does not  clear the new-item marks, so a repeated call returns the same entries. To clear them, open the folder with  `GET api/2.0/files/{folderId}`. A mark disappears when its entry is deleted or moved out of reach. The call  returns the whole list in one response, without paging and filters. It also returns 403 for a folder in the trash. If  the folder does not exist, the call returns 404.
     * Responses:
     *  - 200: The entries of the folder that are new for the caller
     *  - 403: The caller may not read this folder, or the folder lies inside Trash
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getNewFolderItems Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-new-folder-items/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [FileEntryBaseArrayWrapper]
     */
    @GET("api/2.0/files/{folderId}/news")
    suspend fun getNewFolderItems(@Path("folderId") folderId: kotlin.String): Response<FileEntryBaseArrayWrapper>

    /**
     * GET api/2.0/files/@encrypted
     * Get the private rooms section
     * Returns the private rooms section: the flat list of end-to-end encrypted rooms the caller is a member of. Such  rooms are stored under the Rooms tree but are surfaced only here, so `GET api/2.0/files/rooms` leaves them out of  the active area and lists them when `searchArea` names the private rooms area instead. An administrator who is not  a member does not see a private room here either. The section is not expanded into room content, so `folders`  carries the rooms while `files` comes back empty; to read what is inside one of them, call  `GET api/2.0/files/{folderId}` with the room identifier. Nothing is modified, though passing `sortBy` saves the  requested order as the default order for this account. The `CustomOrder` value is not saved. `filterType`,  `filterValue`, `userIdOrGroupId` and the sorting parameters narrow and order the room list, `metadataTemplateId`  and `metadataFilters` keep only the rooms carrying the template and matching the conditions, `count` and  `startIndex` page through it, `total` reports how many rooms match the request in full, and `current` describes  the section folder itself. Archived private rooms stay in the archive area; narrow it with `privacyFilter` of  `GET api/2.0/files/rooms`.
     * Responses:
     *  - 200: The private rooms section with one page of the private rooms the caller is a member of
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, the `startIndex` is negative, or the metadata filter names an unknown template or field
     *  - 403: The caller is not allowed to read the private rooms section
     *  - 404: The end-to-end encrypted rooms app is turned off on this portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPrivateRoomsFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-private-rooms-folder/
     *
     *
     * @param userIdOrGroupId Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. (optional)
     * @param filterType Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. (optional)
     * @param count The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. (optional)
     * @param startIndex The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. (optional)
     * @param filterValue The search string the section is filtered by: it is matched as a substring of entry titles and, for files,  against the indexed document content as well. Omit it to list the section unfiltered. (optional)
     * @param metadataTemplateId The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. (optional)
     * @param metadataFilters The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. (optional)
     * @param includeHiddenMetadata Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. (optional)
     * @return [FolderContentWrapper]
     */
    @GET("api/2.0/files/@encrypted")
    suspend fun getPrivateRoomsFolder(@Query("userIdOrGroupId") userIdOrGroupId: java.util.UUID? = null, @Query("filterType") filterType: FilterType? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null, @Query("metadataTemplateId") metadataTemplateId: kotlin.Int? = null, @Query("metadataFilters") metadataFilters: kotlin.String? = null, @Query("includeHiddenMetadata") includeHiddenMetadata: kotlin.Boolean? = null): Response<FolderContentWrapper>

    /**
     * GET api/2.0/files/recent
     * Get the Recent section
     * Returns one page of the files that the caller opened recently. Each account has its own history, and the  section holds files only, so `folders` is empty. Any signed-in user can call it. The call is read-only, but  a valid `sortBy` becomes the account's default order. The `CustomOrder` value is not saved. The call always  sorts the list by the last opening time, newest first. So `sortBy` and `sortOrder` do not change the order here.  Without `searchArea`, or with `Active`, the call lists files from personal sections and rooms, except  form-filling rooms. With `searchArea` set to `Forms`, it lists only files from form-filling rooms. If  `searchArea` is `PrivateRooms`, the call returns 400. Any other `searchArea` value lists all recent files. The  call ignores `applyFilterOption`. The `total` field counts all matching files. The call also returns 400 if  `metadataTemplateId` or `metadataFilters` names an unknown template or field, or has a malformed condition. The  portal adds a file to the section when the caller opens it. To add a file without opening it, use `POST  api/2.0/files/file/{fileId}/recent`. To clear the history, use `DELETE api/2.0/files/recent`. This call works  whether `PUT api/2.0/files/displayrecent` shows or hides the section.
     * Responses:
     *  - 200: The Recent section with one page of the files the caller opened lately
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, the `startIndex` is negative, `searchArea` is `PrivateRooms`, or the metadata filter names an unknown template or field
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRecentFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-recent-folder/
     *
     *
     * @param userIdOrGroupId Restricts the listing to the files authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list the whole history. (optional)
     * @param filterType Narrows the listing to a single kind of file, such as documents, spreadsheets or images. Omit it to list every  kind the history holds. (optional)
     * @param excludeSubject Inverts `userIdOrGroupId`: with `true` the files of that member or group are the ones left out of the listing  instead of the only ones kept. (optional)
     * @param applyFilterOption Accepted for compatibility with the other folder listings and ignored: the Recent section holds files only. (optional)
     * @param searchArea The section of the portal that the recent files must come from. `Active`, which is what an omitted parameter  means, stands for the personal sections and the rooms other than form-filling rooms; `Forms` stands for the  form-filling rooms. (optional)
     * @param extension The file extensions the listing is limited to, matched against the end of the file name. The leading dot is  optional, and the parameter is repeated once per extension. (optional)
     * @param count The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. (optional)
     * @param startIndex The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. (optional)
     * @param filterValue The search string the history is filtered by: it is matched as a substring of file titles and against the  indexed document content as well. Omit it to list the whole history. (optional)
     * @param metadataTemplateId The ID of the metadata template the recent files must be assigned to. On its own it narrows the listing to the files  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party files never carry metadata and are left out when the filter is set. (optional)
     * @param metadataFilters The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. (optional)
     * @param includeHiddenMetadata Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. (optional)
     * @return [FolderContentWrapper]
     */
    @GET("api/2.0/files/recent")
    suspend fun getRecentFolder(@Query("userIdOrGroupId") userIdOrGroupId: java.util.UUID? = null, @Query("filterType") filterType: FilterType? = null, @Query("excludeSubject") excludeSubject: kotlin.Boolean? = null, @Query("applyFilterOption") applyFilterOption: ApplyFilterOption? = null, @Query("searchArea") searchArea: SearchArea? = null, @Query("extension") extension: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null, @Query("metadataTemplateId") metadataTemplateId: kotlin.Int? = null, @Query("metadataFilters") metadataFilters: kotlin.String? = null, @Query("includeHiddenMetadata") includeHiddenMetadata: kotlin.Boolean? = null): Response<FolderContentWrapper>

    /**
     * GET api/2.0/files/folder/{folderId}/log/report
     * Get the folder history report generation status
     * Returns the state of the history report that the caller started for a folder. Each caller sees only their own  report. Any user with read access to the folder can call it, except a guest. Other callers get 403. For an AI  project and the folders inside it, the call returns 403. The call is read-only. This is the call to poll  after `POST api/2.0/files/folder/{folderId}/log/report`. Repeat it  until `isCompleted` is true. It becomes true however the job ends. If the job fails, `error` gives the reason.  After a success, `resultFileId`, `resultFileName`, and `resultFileUrl` name the file in My  documents. If the caller has no report for this folder, the response is empty. If the folder does not exist,  the call returns 404. It returns 402 if the login history and audit trail section is turned off for the  portal.
     * Responses:
     *  - 200: The state of the report task, or nothing when there is none
     *  - 402: The login history and audit trail section is turned off for this portal
     *  - 403: The caller may not export the history of this folder, or the folder is an AI project or lies inside one
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getReportFolderHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-report-folder-history/
     *
     *
     * @param folderId The ID of the folder that was passed to              `POST api/2.0/files/folder/{folderId}/log/report`.
     * @return [DocumentBuilderTaskWrapper]
     */
    @GET("api/2.0/files/folder/{folderId}/log/report")
    suspend fun getReportFolderHistory(@Path("folderId") folderId: kotlin.Int): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/files/@root
     * Get filtered sections
     * Returns every top-level section that the caller can see, each with its first page of content. Sections come  in this order: Favorites, Recent, Shared with me, My documents, Trash, Rooms, Forms, and  Archive. While the private rooms app is on, Private rooms comes before Archive. While AI access is on for  the portal, the AI agents and AI hub sections follow. AI hub lists at most five AI projects that the caller  created or was invited to. Pinned projects come first, then the others. Each group is sorted by `updated`,  newest first. The list has  Recent only after `PUT api/2.0/files/displayrecent` turns it on. It skips My documents if the account has  none, which is usual for a guest. To skip Trash, set `withoutTrash` to `true`. Any signed-in user can call  it. The call is read-only, but a valid `sortBy` becomes the account's default order. The `CustomOrder` value is  not saved. It does not clear new-item marks. The filters, `count`, and `startIndex` apply to each section except  AI hub. So `count=1` returns one entry per other section, each with its own `total`. For AI hub, `total` is the  number of listed projects. This is the most expensive listing of the module. When you need one section, read it  directly, for example with `GET api/2.0/files/@my`. The call returns 400 if `count` is outside its allowed  range.
     * Responses:
     *  - 200: The sections available to the caller, each with one page of its content
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or the `startIndex` is negative
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRootFolders Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-root-folders/
     *
     *
     * @param userIdOrGroupId Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. (optional)
     * @param filterType Narrows the content listed inside every returned section to a single kind of entry, such as documents, images  or one type of room. Omit it to list every kind the sections hold. (optional)
     * @param withoutTrash Set it to `true` to leave the Trash section out of the returned set of sections; with `false`, or when the  parameter is omitted, the section is returned whenever the account has one of its own. (optional)
     * @param count The size of the content page returned for each section separately, so a value of 1 yields one entry per  section rather than one entry in total. (optional)
     * @param startIndex The number of matching entries skipped in each section before its page begins; add `count` to it to ask for  the next page of every section. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. (optional)
     * @param filterValue The search string the content of every section is filtered by: it is matched as a substring of entry titles  and, for files, against the indexed document content as well. Omit it to list the sections unfiltered. (optional)
     * @return [FolderContentArrayWrapper]
     */
    @GET("api/2.0/files/@root")
    suspend fun getRootFolders(@Query("userIdOrGroupId") userIdOrGroupId: java.util.UUID? = null, @Query("filterType") filterType: FilterType? = null, @Query("withoutTrash") withoutTrash: kotlin.Boolean? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<FolderContentArrayWrapper>

    /**
     * GET api/2.0/files/@trash
     * Get the Trash section
     * Returns one page of the caller's Trash section, which holds the entries that this account deleted. Each  account has its own trash. Any signed-in user can call it. An account without its own trash gets 404. The call  is read-only, but a valid `sortBy` becomes the account's default order. The `CustomOrder` value is not saved.  The call lists only the top level, so it does not expand deleted folders. It matches `filterValue` against  titles only, not document content. The `total` field counts all matching entries. The call returns 400 if  `metadataTemplateId` or `metadataFilters` names an unknown template or field, or has a malformed condition. To  restore an entry, move it with `PUT api/2.0/files/fileops/move`. To delete all entries for good, use `PUT  api/2.0/files/fileops/emptytrash`. Both calls start a background job. Then repeat `GET api/2.0/files/fileops`  until `finished` is true.
     * Responses:
     *  - 200: The Trash section with one page of the entries the caller deleted
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, the `startIndex` is negative, or the metadata filter names an unknown template or field
     *  - 404: This account has no Trash section
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTrashFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-trash-folder/
     *
     *
     * @param userIdOrGroupId Restricts the listing to the entries authored by this portal member, or by the members of this group; the same  parameter accepts either kind of identifier. Omit it to list everything the caller can read. (optional)
     * @param filterType Narrows the listing to a single kind of entry, such as documents, images or one type of room. Omit it to list  every kind the section holds. (optional)
     * @param applyFilterOption Chooses which half of the listing `filterType` and `filterValue` are applied to: with `Files` the folders come  back unfiltered, with `Folders` the files do, and with `All` both halves are filtered. (optional)
     * @param count The size of one page of section content. Pair it with `startIndex` to walk the listing, and compare the two  with `total` in the response to see when the last page has been read. (optional)
     * @param startIndex The number of matching entries to skip before the returned page begins; add `count` to it to ask for the next  page. (optional)
     * @param sortBy The name of the field the entries are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Omit it to use the saved default order of the account. (optional)
     * @param sortOrder The direction in which the `sortBy` field is ordered. (optional)
     * @param filterValue The text to search for in the section. Omit it to list the section unfiltered. (optional)
     * @param metadataTemplateId The ID of the metadata template the entries must be assigned to. On its own it narrows the listing to the entries  carrying the template; together with the metadata filters it also pins the template the filtered fields belong to.  The third-party entries never carry metadata and are left out when the filter is set. (optional)
     * @param metadataFilters The URL-encoded JSON array of the metadata filter conditions,  e.g. [{fieldId:1,op:contains,value:ACME},{fieldId:2,op:range,from:2026-01-01,to:2026-06-30},{fieldId:3,op:in,optionIds:[...]}].  A string field takes eq or contains; a number or a date field takes range with inclusive bounds, or gt, gte, lt, lte with the bound in value;  a date-only bound covers the whole day. A custom field is addressed by its name instead of the fieldId: {name:Client,op:eq,value:ACME}. (optional)
     * @param includeHiddenMetadata Whether the text search, and the metadataMatches it reports, also look at the values of the hidden metadata  templates (created with visible false for the metadata a service keeps for itself, which the web client never  shows). False, the default, leaves them out, so an entry is not found by such a value; true takes them in.  metadataTemplateId and metadataFilters are not concerned: a hidden template or field named there is searched  either way. (optional)
     * @return [FolderContentWrapper]
     */
    @GET("api/2.0/files/@trash")
    suspend fun getTrashFolder(@Query("userIdOrGroupId") userIdOrGroupId: java.util.UUID? = null, @Query("filterType") filterType: FilterType? = null, @Query("applyFilterOption") applyFilterOption: ApplyFilterOption? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterValue") filterValue: kotlin.String? = null, @Query("metadataTemplateId") metadataTemplateId: kotlin.Int? = null, @Query("metadataFilters") metadataFilters: kotlin.String? = null, @Query("includeHiddenMetadata") includeHiddenMetadata: kotlin.Boolean? = null): Response<FolderContentWrapper>

    /**
     * POST api/2.0/files/{folderId}/insert
     * Insert a file
     * Uploads a file to the folder in one request and names it by `title`. The content can be a multipart part or  the raw request body. To name the file by the uploaded part, use `POST api/2.0/files/{folderId}/upload`.  Requires the right to create content in the folder. Other callers get 403. In a room, its owner, room managers,  and content creators have it. A guest has it there only as a content creator. In My documents, the owner and  anyone with read and write access to the folder have it. A section root, an archived or private room, and an  AI agent or AI project root also return 403. The call changes data. It removes characters that a title cannot  have and shortens a long name. If the folder has a file with this name, `createNewIfExist` true stores a copy  with a numeric suffix. With false, the call adds a new version to that file if the caller can edit it.  Otherwise, it stores a second file with the same name. A guest never adds a version this way. So a repeated  call adds another version or another file. A `version` above 1 in the response means that the call added a  version. The portal converts some formats in the background after the upload. To read that result with  `GET api/2.0/files/file/{fileId}/checkconversion`, pass `keepConvertStatus`. A missing folder returns 404.  The call returns 402 if the file is over the upload limit or a storage quota. If the installation does not  allow uploads with this extension, the call returns 415. If the file is not a PDF and the room is a  form-filling room, the call returns 403. To upload a large file, use `POST api/2.0/files/{folderId}/session`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The stored file with its id and the title it was actually saved under; a `version` above 1 means the content was added to a file that already carried this name instead of creating a new one
     *  - 400: The connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The file exceeds the single-request upload limit, or storing it would exceed a storage quota or size limit
     *  - 403: The caller cannot add content to this folder, the folder is a section root or in a private room, or a file that is not a PDF is stored in a form-filling room
     *  - 404: No folder with the specified ID
     *  - 415: The installation restricts uploadable formats and the file extension is not among them
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for insertFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/insert-file/
     *
     *
     * @param folderId The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
     * @param insertFileFile The content to store, sent as a `multipart/form-data` part. The same content may instead be sent as the raw  request body, which is what a client that cannot build a form does; when both are present the form part wins. (optional)
     * @param insertFileTitle The name to store the file under, extension included. It wins over the name of the uploaded part, which is the  reason to choose this operation over the plain upload, and it is the only name available when the content  arrives as a raw body. Characters a title cannot hold are replaced with underscores and the name is cut to 170  characters before the file is stored. (optional)
     * @param insertFileCreateNewIfExist Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. (optional)
     * @param insertFileKeepConvertStatus Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. (optional)
     * @param insertFileStreamCanRead  (optional)
     * @param insertFileStreamCanWrite  (optional)
     * @param insertFileStreamCanSeek  (optional)
     * @param insertFileStreamCanTimeout  (optional)
     * @param insertFileStreamLength  (optional)
     * @param insertFileStreamPosition  (optional)
     * @param insertFileStreamReadTimeout  (optional)
     * @param insertFileStreamWriteTimeout  (optional)
     * @return [FileWrapper]
     */
    @Multipart
    @POST("api/2.0/files/{folderId}/insert")
    suspend fun insertFile(@Path("folderId") folderId: kotlin.Int, @Part insertFileFile: MultipartBody.Part? = null, @Part("insertFile.title") insertFileTitle: kotlin.String? = null, @Part("insertFile.createNewIfExist") insertFileCreateNewIfExist: kotlin.Boolean? = null, @Part("insertFile.keepConvertStatus") insertFileKeepConvertStatus: kotlin.Boolean? = null, @Part("insertFile.stream.canRead") insertFileStreamCanRead: kotlin.Boolean? = null, @Part("insertFile.stream.canWrite") insertFileStreamCanWrite: kotlin.Boolean? = null, @Part("insertFile.stream.canSeek") insertFileStreamCanSeek: kotlin.Boolean? = null, @Part("insertFile.stream.canTimeout") insertFileStreamCanTimeout: kotlin.Boolean? = null, @Part("insertFile.stream.length") insertFileStreamLength: kotlin.Long? = null, @Part("insertFile.stream.position") insertFileStreamPosition: kotlin.Long? = null, @Part("insertFile.stream.readTimeout") insertFileStreamReadTimeout: kotlin.Int? = null, @Part("insertFile.stream.writeTimeout") insertFileStreamWriteTimeout: kotlin.Int? = null): Response<FileWrapper>

    /**
     * POST api/2.0/files/{folderId}/insert
     * Insert a file (third-party storage)
     * Uploads a file to the folder in one request and names it by `title`. The content can be a multipart part or  the raw request body. To name the file by the uploaded part, use `POST api/2.0/files/{folderId}/upload`.  Requires the right to create content in the folder. Other callers get 403. In a room, its owner, room managers,  and content creators have it. A guest has it there only as a content creator. In My documents, the owner and  anyone with read and write access to the folder have it. A section root, an archived or private room, and an  AI agent or AI project root also return 403. The call changes data. It removes characters that a title cannot  have and shortens a long name. If the folder has a file with this name, `createNewIfExist` true stores a copy  with a numeric suffix. With false, the call adds a new version to that file if the caller can edit it.  Otherwise, it stores a second file with the same name. A guest never adds a version this way. So a repeated  call adds another version or another file. A `version` above 1 in the response means that the call added a  version. The portal converts some formats in the background after the upload. To read that result with  `GET api/2.0/files/file/{fileId}/checkconversion`, pass `keepConvertStatus`. A missing folder returns 404.  The call returns 402 if the file is over the upload limit or a storage quota. If the installation does not  allow uploads with this extension, the call returns 415. If the file is not a PDF and the room is a  form-filling room, the call returns 403. To upload a large file, use `POST api/2.0/files/{folderId}/session`.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The stored file with its id and the title it was actually saved under; a `version` above 1 means the content was added to a file that already carried this name instead of creating a new one
     *  - 400: The connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The file exceeds the single-request upload limit, or storing it would exceed a storage quota or size limit
     *  - 403: The caller cannot add content to this folder, the folder is a section root or in a private room, or a file that is not a PDF is stored in a form-filling room
     *  - 404: No folder with the specified ID
     *  - 415: The installation restricts uploadable formats and the file extension is not among them
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for insertFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/insert-file/
     *
     *
     * @param folderId The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
     * @param insertFileFile The content to store, sent as a `multipart/form-data` part. The same content may instead be sent as the raw  request body, which is what a client that cannot build a form does; when both are present the form part wins. (optional)
     * @param insertFileTitle The name to store the file under, extension included. It wins over the name of the uploaded part, which is the  reason to choose this operation over the plain upload, and it is the only name available when the content  arrives as a raw body. Characters a title cannot hold are replaced with underscores and the name is cut to 170  characters before the file is stored. (optional)
     * @param insertFileCreateNewIfExist Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. (optional)
     * @param insertFileKeepConvertStatus Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. (optional)
     * @param insertFileStreamCanRead  (optional)
     * @param insertFileStreamCanWrite  (optional)
     * @param insertFileStreamCanSeek  (optional)
     * @param insertFileStreamCanTimeout  (optional)
     * @param insertFileStreamLength  (optional)
     * @param insertFileStreamPosition  (optional)
     * @param insertFileStreamReadTimeout  (optional)
     * @param insertFileStreamWriteTimeout  (optional)
     * @return [ThirdPartyFileWrapper]
     */
    @Multipart
    @POST("api/2.0/files/{folderId}/insert")
    suspend fun insertFile(@Path("folderId") folderId: kotlin.String, @Part insertFileFile: MultipartBody.Part? = null, @Part("insertFile.title") insertFileTitle: kotlin.String? = null, @Part("insertFile.createNewIfExist") insertFileCreateNewIfExist: kotlin.Boolean? = null, @Part("insertFile.keepConvertStatus") insertFileKeepConvertStatus: kotlin.Boolean? = null, @Part("insertFile.stream.canRead") insertFileStreamCanRead: kotlin.Boolean? = null, @Part("insertFile.stream.canWrite") insertFileStreamCanWrite: kotlin.Boolean? = null, @Part("insertFile.stream.canSeek") insertFileStreamCanSeek: kotlin.Boolean? = null, @Part("insertFile.stream.canTimeout") insertFileStreamCanTimeout: kotlin.Boolean? = null, @Part("insertFile.stream.length") insertFileStreamLength: kotlin.Long? = null, @Part("insertFile.stream.position") insertFileStreamPosition: kotlin.Long? = null, @Part("insertFile.stream.readTimeout") insertFileStreamReadTimeout: kotlin.Int? = null, @Part("insertFile.stream.writeTimeout") insertFileStreamWriteTimeout: kotlin.Int? = null): Response<ThirdPartyFileWrapper>

    /**
     * POST api/2.0/files/@my/insert
     * Insert a file into My documents
     * Stores one file in My documents of the caller and returns it. Send the content as a `multipart/form-data` part  or as the raw request body. The call names the file by `title`, not by the name of the part. Any signed-in  user can call it, except a guest. A guest has no My documents, so the call returns 404. If the account cannot  create files there, the call returns 403. The call changes data. By default, a file with the same title gets a  new version. If that file is locked or open in the editor, the call stores a second file with the same title.  With `createNewIfExist` set to true, the call adds a numeric suffix to the new title. Do not repeat the call.  Each call adds a version or a file. The portal queues the conversion of the formats in `extsMustConvert` of  `GET api/2.0/files/settings`. The call returns 402 if the file is over the size limit of one request or the  storage quota. Send a large file through `POST api/2.0/files/{folderId}/upload/create_session`. If the  installation does not allow the file extension, the call returns 415. To store a file in another folder, use  `POST api/2.0/files/{folderId}/insert`.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The stored file, with the identifier, version and title it was saved under
     *  - 402: The file exceeds the single-request upload limit, or storing it would exceed a storage quota or size limit
     *  - 403: Creating a file in the personal section is not allowed for this account
     *  - 404: The caller has no personal section, so there is nothing to store the file in
     *  - 415: The installation restricts uploadable formats and the file extension is not among them
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for insertFileToMyFromBody Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/insert-file-to-my-from-body/
     *
     *
     * @param file The content to store, sent as a `multipart/form-data` part. The same content may instead be sent as the raw  request body, which is what a client that cannot build a form does; when both are present the form part wins. (optional)
     * @param title The name to store the file under, extension included. It wins over the name of the uploaded part, which is the  reason to choose this operation over the plain upload, and it is the only name available when the content  arrives as a raw body. Characters a title cannot hold are replaced with underscores and the name is cut to 170  characters before the file is stored. (optional)
     * @param createNewIfExist Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. (optional)
     * @param keepConvertStatus Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. (optional)
     * @param streamCanRead  (optional)
     * @param streamCanWrite  (optional)
     * @param streamCanSeek  (optional)
     * @param streamCanTimeout  (optional)
     * @param streamLength  (optional)
     * @param streamPosition  (optional)
     * @param streamReadTimeout  (optional)
     * @param streamWriteTimeout  (optional)
     * @return [FileWrapper]
     */
    @Multipart
    @POST("api/2.0/files/@my/insert")
    suspend fun insertFileToMyFromBody(@Part file: MultipartBody.Part? = null, @Part("title") title: kotlin.String? = null, @Part("createNewIfExist") createNewIfExist: kotlin.Boolean? = null, @Part("keepConvertStatus") keepConvertStatus: kotlin.Boolean? = null, @Part("stream.canRead") streamCanRead: kotlin.Boolean? = null, @Part("stream.canWrite") streamCanWrite: kotlin.Boolean? = null, @Part("stream.canSeek") streamCanSeek: kotlin.Boolean? = null, @Part("stream.canTimeout") streamCanTimeout: kotlin.Boolean? = null, @Part("stream.length") streamLength: kotlin.Long? = null, @Part("stream.position") streamPosition: kotlin.Long? = null, @Part("stream.readTimeout") streamReadTimeout: kotlin.Int? = null, @Part("stream.writeTimeout") streamWriteTimeout: kotlin.Int? = null): Response<FileWrapper>

    /**
     * PUT api/2.0/files/folder/{folderId}
     * Rename a folder
     * Renames a folder or a room. Requires the right to rename the folder. Other callers get 403. The room manager, a  content creator who owns the folder, and the owner of a personal section have this right. For a room, the  call requires the right to edit the room. A guest gets 403 in any case. The call changes data. If the title is  the same as the current one, the call changes nothing, so you can repeat it. In a connected storage, the  folder ID can change with the title. So take the ID from the response. The call returns 400 if the title is  empty, has only spaces, or is too long. It also returns 403 for a folder in the trash or in the archive. If  the folder does not exist, the call returns 404. To change the other settings of a room, use  `PUT api/2.0/files/rooms/{id}`. If the folder is in a full connected storage other than SharePoint, the call  can return 400. The user has to free up space there first.  Raises the `folder.updated` webhook when the title changes. Raises the `room.updated` webhook instead when the folder is a room. Raises the `agent.updated` webhook instead when it is an AI agent. Raises the `skillSet.updated` webhook instead when it is a skill set. Raises the `knowledgeBase.updated` webhook instead when it is a knowledge base.
     * Responses:
     *  - 200: The folder with its new title
     *  - 400: The request body cannot be read or has no `title`, or the title is empty, blank or longer than 165 characters, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 403: The caller may not rename this folder, or the folder lies in Trash or in the archive
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for renameFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/rename-folder/
     *
     *
     * @param folderId The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title.
     * @param createFolderRequest The title carried by the request body.
     * @return [FolderWrapper]
     */
    @PUT("api/2.0/files/folder/{folderId}")
    suspend fun renameFolder(@Path("folderId") folderId: kotlin.Int, @Body createFolderRequest: CreateFolderRequest): Response<FolderWrapper>

    /**
     * PUT api/2.0/files/folder/{folderId}
     * Rename a folder (third-party storage)
     * Renames a folder or a room. Requires the right to rename the folder. Other callers get 403. The room manager, a  content creator who owns the folder, and the owner of a personal section have this right. For a room, the  call requires the right to edit the room. A guest gets 403 in any case. The call changes data. If the title is  the same as the current one, the call changes nothing, so you can repeat it. In a connected storage, the  folder ID can change with the title. So take the ID from the response. The call returns 400 if the title is  empty, has only spaces, or is too long. It also returns 403 for a folder in the trash or in the archive. If  the folder does not exist, the call returns 404. To change the other settings of a room, use  `PUT api/2.0/files/rooms/{id}`. If the folder is in a full connected storage other than SharePoint, the call  can return 400. The user has to free up space there first.  Raises the `folder.updated` webhook when the title changes. Raises the `room.updated` webhook instead when the folder is a room. Raises the `agent.updated` webhook instead when it is an AI agent. Raises the `skillSet.updated` webhook instead when it is a skill set. Raises the `knowledgeBase.updated` webhook instead when it is a knowledge base.
     * Responses:
     *  - 200: The folder with its new title
     *  - 400: The request body cannot be read or has no `title`, or the title is empty, blank or longer than 165 characters, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 403: The caller may not rename this folder, or the folder lies in Trash or in the archive
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for renameFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/rename-folder/
     *
     *
     * @param folderId The folder the request is addressed to: when a folder is created it is the parent that receives the new  folder, and when a folder is renamed it is the folder that gets the new title.
     * @param createFolderRequest The title carried by the request body.
     * @return [ThirdPartyFolderWrapper]
     */
    @PUT("api/2.0/files/folder/{folderId}")
    suspend fun renameFolder(@Path("folderId") folderId: kotlin.String, @Body createFolderRequest: CreateFolderRequest): Response<ThirdPartyFolderWrapper>

    /**
     * POST api/2.0/files/{folderId}/search
     * Search a folder by metadata
     * Returns one page of the contents of a folder, filtered by metadata. The response has the same shape as for  `GET api/2.0/files/{folderId}`. Requires read access to the folder. Other callers get 403. The call changes  data of the caller only. It clears the new-item marks of the folder. It also saves a valid `sortBy` as the  default order of the account. The `CustomOrder` value is not saved. The call ignores an unknown `sortBy`. You  can repeat it. All conditions of `metadataFilters` must match. Without a template, conditions, and  `filterValue`, the call lists the folder unfiltered. By default, the search covers the whole subtree. The AI  rooms root lists rooms only. Use `count` and `startIndex` to page through the result. The `total` field counts  all matches. Take the template and field IDs from `GET api/2.0/files/metadata/templates`. A folder of a  connected storage has no metadata, so a filter there returns an empty page. The call returns 400 for an unknown  template or field, or a field outside the named template. It also returns 400 for more than 20 conditions or a  filter in the Templates or Private section. If the folder does not exist, the call returns 404. To combine  metadata with the user, extension, or form filters, use `GET api/2.0/files/{folderId}`. If the connected storage  of the folder does not answer or fails, the call returns 502.
     * Responses:
     *  - 200: One page of the folder contents that match the filter, with the folder itself and the chain of its parents
     *  - 400: Invalid metadata filter, or a metadata filter on a section that cannot apply it
     *  - 403: You don't have enough permission to view the folder content
     *  - 404: The required folder was not found
     *  - 502: The connected storage of the folder did not answer or failed to list it
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for searchFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-folder/
     *
     *
     * @param folderId The folder or room to search in; take the id from a listing such as `GET api/2.0/files/@root`. A numeric id  addresses a folder of the portal, a string one a folder in a connected third-party storage.
     * @param folderMetadataSearch The search parameters.
     * @return [FolderContentWrapper]
     */
    @POST("api/2.0/files/{folderId}/search")
    suspend fun searchFolder(@Path("folderId") folderId: kotlin.Int, @Body folderMetadataSearch: FolderMetadataSearch): Response<FolderContentWrapper>

    /**
     * POST api/2.0/files/{folderId}/search
     * Search a folder by metadata (third-party storage)
     * Returns one page of the contents of a folder, filtered by metadata. The response has the same shape as for  `GET api/2.0/files/{folderId}`. Requires read access to the folder. Other callers get 403. The call changes  data of the caller only. It clears the new-item marks of the folder. It also saves a valid `sortBy` as the  default order of the account. The `CustomOrder` value is not saved. The call ignores an unknown `sortBy`. You  can repeat it. All conditions of `metadataFilters` must match. Without a template, conditions, and  `filterValue`, the call lists the folder unfiltered. By default, the search covers the whole subtree. The AI  rooms root lists rooms only. Use `count` and `startIndex` to page through the result. The `total` field counts  all matches. Take the template and field IDs from `GET api/2.0/files/metadata/templates`. A folder of a  connected storage has no metadata, so a filter there returns an empty page. The call returns 400 for an unknown  template or field, or a field outside the named template. It also returns 400 for more than 20 conditions or a  filter in the Templates or Private section. If the folder does not exist, the call returns 404. To combine  metadata with the user, extension, or form filters, use `GET api/2.0/files/{folderId}`. If the connected storage  of the folder does not answer or fails, the call returns 502.
     * Responses:
     *  - 200: One page of the folder contents that match the filter, with the folder itself and the chain of its parents
     *  - 400: Invalid metadata filter, or a metadata filter on a section that cannot apply it
     *  - 403: You don't have enough permission to view the folder content
     *  - 404: The required folder was not found
     *  - 502: The connected storage of the folder did not answer or failed to list it
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for searchFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-folder/
     *
     *
     * @param folderId The folder or room to search in; take the id from a listing such as `GET api/2.0/files/@root`. A numeric id  addresses a folder of the portal, a string one a folder in a connected third-party storage.
     * @param folderMetadataSearch The search parameters.
     * @return [ThirdPartyFolderContentWrapper]
     */
    @POST("api/2.0/files/{folderId}/search")
    suspend fun searchFolder(@Path("folderId") folderId: kotlin.String, @Body folderMetadataSearch: FolderMetadataSearch): Response<ThirdPartyFolderContentWrapper>

    /**
     * PUT api/2.0/files/folder/{folderId}/order
     * Set folder order
     * Moves a folder to a position among the entries of its parent folder. Requires editing access to the folder.  Other callers get 403. The room manager and content creators have this access. The call changes data. You can  repeat it with the same body. The entry at that position and all entries after it move down by one. A  position after the end puts the folder last. The order matters only in rooms with indexing turned on.  Elsewhere the call saves it, but nothing uses it. The response has the new position in `order`. The call  returns 400 if `order` is below 1 or has a wrong format. If the folder does not exist, the call returns 404.  To move several entries in one call, use `PUT api/2.0/files/order`.  Raises the `folder.updated` webhook when the order changes.
     * Responses:
     *  - 200: The folder with the position it now holds
     *  - 400: The request body cannot be read, or `order` is below 1 or is neither a number nor a dotted path ending in one
     *  - 403: The caller may not reorder this folder
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFolderOrder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-order/
     *
     *
     * @param folderId The folder to move.
     * @param orderRequestDto The position the folder is to take. (optional)
     * @return [FolderWrapper]
     */
    @PUT("api/2.0/files/folder/{folderId}/order")
    suspend fun setFolderOrder(@Path("folderId") folderId: kotlin.Int, @Body orderRequestDto: OrderRequestDto? = null): Response<FolderWrapper>

    /**
     * PUT api/2.0/files/folder/{folderId}/order
     * Set folder order (third-party storage)
     * Moves a folder to a position among the entries of its parent folder. Requires editing access to the folder.  Other callers get 403. The room manager and content creators have this access. The call changes data. You can  repeat it with the same body. The entry at that position and all entries after it move down by one. A  position after the end puts the folder last. The order matters only in rooms with indexing turned on.  Elsewhere the call saves it, but nothing uses it. The response has the new position in `order`. The call  returns 400 if `order` is below 1 or has a wrong format. If the folder does not exist, the call returns 404.  To move several entries in one call, use `PUT api/2.0/files/order`.  Raises the `folder.updated` webhook when the order changes.
     * Responses:
     *  - 200: The folder with the position it now holds
     *  - 400: The request body cannot be read, or `order` is below 1 or is neither a number nor a dotted path ending in one
     *  - 403: The caller may not reorder this folder
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFolderOrder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-order/
     *
     *
     * @param folderId The folder to move.
     * @param orderRequestDto The position the folder is to take. (optional)
     * @return [ThirdPartyFolderWrapper]
     */
    @PUT("api/2.0/files/folder/{folderId}/order")
    suspend fun setFolderOrder(@Path("folderId") folderId: kotlin.String, @Body orderRequestDto: OrderRequestDto? = null): Response<ThirdPartyFolderWrapper>

    /**
     * PUT api/2.0/files/folder/{id}/links
     * Set the folder external link
     * Creates or changes an external link of a folder or a room, or revokes it. The `linkId` field selects the link. A  new or empty ID creates a link, and an existing ID changes that link. The call applies all fields every time, so  a missing field gets its default value. Requires the right to manage the links of the folder. Other callers get  403. The room manager has this right. The call changes data. A repeated call with an existing `linkId` changes  nothing. A repeated call with an empty `linkId` creates one more link. If `access` grants nothing, the call  revokes the link and returns an empty response. A later read does not recreate a revoked primary link. In a  public room or a form-filling room, revoking the primary link creates a new one with default settings. The call  then returns the new link. A repeated revocation finds no link and returns an empty response. If the link limit  is reached, it returns 403 instead. The call returns 400 if the title or password is too long, or the password  breaks the portal policy. It also returns 400 if `expirationDate` is more than 10 years ahead. A past  `expirationDate` leaves the date of the link as it is. It also returns 403 if folder links cannot have this access level or the link limit is reached. The admin's restriction on  external links can also return 403. If the folder does not exist, the call returns 404. On an item of a private  room, a new link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. A change of a link may leave  them out. It may send only `linkSecretWraps`, to add a manager's wrap of the link's secret. A new password sends  a new `linkPrivateKeyEnc` and `linkProofHash` with the same `linkPublicKey`. Such a link reads only and takes  `passwordRequired` instead of `password`. A new link without `passwordRequired` asks for a password. A changed  link keeps its value, and only new key fields may change it. Only a file link with `expirationDate` may set  `passwordRequired` to false. On other items, the call ignores `passwordRequired`, `linkSecretWraps`, and the key  fields. A visitor opens such a link only with its proof, through `POST api/2.0/files/share/{key}/password`. In a  private room, only the room owner and room managers set and revoke links. Other callers get 403. A new such link  without key fields also returns 403. One with other access or with `denyDownload` also returns 403. It also  returns 403 if `passwordRequired` is false on any other link. Such links are closed while the portal setting for  them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts downloading also  close them. Then setting a link returns 403. Revoking returns 403 too in an archived room and while the app is  off. It returns 400 if `linkPublicKey` or `linkProofHash` is not base64 of 32 bytes. An empty or too long  `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A wrap in `linkSecretWraps` for  anybody but the room owner and room managers also returns 400. A new `linkId` that belongs to a user, a group,  or another link also returns 400. A changed link with another `linkPublicKey` also returns 400. A changed  `passwordRequired` without new key fields also returns 400. A change that meets a revocation of the link under  way returns 404. A change sent after the revocation sets a new link under that id.
     * Responses:
     *  - 200: The link as it now stands, or nothing when it was revoked
     *  - 400: The title or password is longer than 255 characters, the password does not meet the portal password policy, or `expirationDate` lies more than 10 years ahead, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, a new `linkId` belongs to a user, a group, or another link, `linkSecretWraps` names anybody but the room owner and room managers, a changed link carries another `linkPublicKey`, or a changed `passwordRequired` comes without new key fields
     *  - 403: The caller may not manage the links of this folder, the access level is not available for links to this folder, the link limit is reached, or the admin's restriction on external links forbids the change, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The folder does not exist, or a revocation of the link took effect while the change was under way
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFolderPrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-primary-external-link/
     *
     *
     * @param id The folder or room the link belongs to.
     * @param folderLinkRequest The link and the way it is to be shaped.
     * @return [FileShareWrapper]
     */
    @PUT("api/2.0/files/folder/{id}/links")
    suspend fun setFolderPrimaryExternalLink(@Path("id") id: kotlin.Int, @Body folderLinkRequest: FolderLinkRequest): Response<FileShareWrapper>

    /**
     * PUT api/2.0/files/folder/{id}/links
     * Set the folder external link (third-party storage)
     * Creates or changes an external link of a folder or a room, or revokes it. The `linkId` field selects the link. A  new or empty ID creates a link, and an existing ID changes that link. The call applies all fields every time, so  a missing field gets its default value. Requires the right to manage the links of the folder. Other callers get  403. The room manager has this right. The call changes data. A repeated call with an existing `linkId` changes  nothing. A repeated call with an empty `linkId` creates one more link. If `access` grants nothing, the call  revokes the link and returns an empty response. A later read does not recreate a revoked primary link. In a  public room or a form-filling room, revoking the primary link creates a new one with default settings. The call  then returns the new link. A repeated revocation finds no link and returns an empty response. If the link limit  is reached, it returns 403 instead. The call returns 400 if the title or password is too long, or the password  breaks the portal policy. It also returns 400 if `expirationDate` is more than 10 years ahead. A past  `expirationDate` leaves the date of the link as it is. It also returns 403 if folder links cannot have this access level or the link limit is reached. The admin's restriction on  external links can also return 403. If the folder does not exist, the call returns 404. On an item of a private  room, a new link needs `linkPublicKey`, `linkPrivateKeyEnc`, and `linkProofHash`. A change of a link may leave  them out. It may send only `linkSecretWraps`, to add a manager's wrap of the link's secret. A new password sends  a new `linkPrivateKeyEnc` and `linkProofHash` with the same `linkPublicKey`. Such a link reads only and takes  `passwordRequired` instead of `password`. A new link without `passwordRequired` asks for a password. A changed  link keeps its value, and only new key fields may change it. Only a file link with `expirationDate` may set  `passwordRequired` to false. On other items, the call ignores `passwordRequired`, `linkSecretWraps`, and the key  fields. A visitor opens such a link only with its proof, through `POST api/2.0/files/share/{key}/password`. In a  private room, only the room owner and room managers set and revoke links. Other callers get 403. A new such link  without key fields also returns 403. One with other access or with `denyDownload` also returns 403. It also  returns 403 if `passwordRequired` is false on any other link. Such links are closed while the portal setting for  them or the encrypted rooms app is off. An archived room and a Virtual Data Room that restricts downloading also  close them. Then setting a link returns 403. Revoking returns 403 too in an archived room and while the app is  off. It returns 400 if `linkPublicKey` or `linkProofHash` is not base64 of 32 bytes. An empty or too long  `linkPrivateKeyEnc` also returns 400. A sent `password` also returns 400. A wrap in `linkSecretWraps` for  anybody but the room owner and room managers also returns 400. A new `linkId` that belongs to a user, a group,  or another link also returns 400. A changed link with another `linkPublicKey` also returns 400. A changed  `passwordRequired` without new key fields also returns 400. A change that meets a revocation of the link under  way returns 404. A change sent after the revocation sets a new link under that id.
     * Responses:
     *  - 200: The link as it now stands, or nothing when it was revoked
     *  - 400: The title or password is longer than 255 characters, the password does not meet the portal password policy, or `expirationDate` lies more than 10 years ahead, a key field of a link of a private item is not of its size or not canonical base64, such a link carries `password`, a new `linkId` belongs to a user, a group, or another link, `linkSecretWraps` names anybody but the room owner and room managers, a changed link carries another `linkPublicKey`, or a changed `passwordRequired` comes without new key fields
     *  - 403: The caller may not manage the links of this folder, the access level is not available for links to this folder, the link limit is reached, or the admin's restriction on external links forbids the change, or a link of a private item lacks key fields, asks for more than reading or for `denyDownload`, or breaks the `passwordRequired` rule, or links of private items are closed by the portal setting, the encrypted rooms app, an archived room, or a Virtual Data Room that restricts downloading
     *  - 404: The folder does not exist, or a revocation of the link took effect while the change was under way
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFolderPrimaryExternalLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-primary-external-link/
     *
     *
     * @param id The folder or room the link belongs to.
     * @param folderLinkRequest The link and the way it is to be shaped.
     * @return [FileShareWrapper]
     */
    @PUT("api/2.0/files/folder/{id}/links")
    suspend fun setFolderPrimaryExternalLink(@Path("id") id: kotlin.String, @Body folderLinkRequest: FolderLinkRequest): Response<FileShareWrapper>

    /**
     * DELETE api/2.0/files/folder/{folderId}/log/report
     * Terminate the folder history report generation
     * Stops the history report that the caller started for a folder with  `POST api/2.0/files/folder/{folderId}/log/report`. Each caller can stop only their own report. Any user with  read access to the folder can call it, except a guest. Other callers get 403. For an AI project and the  folders inside it, the call returns 403. The call only queues a request to stop the job and returns no body. To see the task end as cancelled, use  `GET api/2.0/files/folder/{folderId}/log/report`. If no report runs, the call changes nothing, so you can  repeat it. A finished report stays, and its file remains in My documents. If the folder does not exist, the  call returns 404. It returns 402 if the login history and audit trail section is turned off for the portal.
     * Responses:
     *  - 200: The request to stop the report was accepted
     *  - 402: The login history and audit trail section is turned off for this portal
     *  - 403: The caller may not export the history of this folder, or the folder is an AI project or lies inside one
     *  - 404: The folder does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateReportFolderHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-report-folder-history/
     *
     *
     * @param folderId The ID of the folder that was passed to              `POST api/2.0/files/folder/{folderId}/log/report`.
     * @return [Unit]
     */
    @DELETE("api/2.0/files/folder/{folderId}/log/report")
    suspend fun terminateReportFolderHistory(@Path("folderId") folderId: kotlin.Int): Response<Unit>

    /**
     * POST api/2.0/files/{folderId}/upload
     * Upload a file
     * Uploads a file to the folder in one multipart request and names it by the uploaded part. To give the name  separately or send a raw body, use `POST api/2.0/files/{folderId}/insert`. Requires the right to create  content in the folder. Other callers get 403. In a room, its owner, room managers, and content creators have  it. A guest has it there only as a content creator. In My documents, the owner and anyone with read and write  access to the folder have it. A section root, an archived or private room, and an AI agent or AI project root  also return 403. The call changes data. If the folder has a file with this name, `createNewIfExist` true stores  a copy with a numeric suffix. With false, the call adds a new version to that file if the caller can edit it.  Otherwise, it stores a second file with the same name. A guest never adds a version this way. So a repeated  call adds another version or another file. The response is a list with exactly one file. The call saves  `storeOriginalFile` as a setting of the caller, like `PUT api/2.0/files/storeoriginal`. It saves the setting  even when the upload then fails. Later uploads use it too. The call returns 400 if the request has no file  part. A missing folder returns 404. It returns 402 if the file is over the upload limit or a storage quota. If  the installation does not allow uploads with this extension, the call returns 415. If the file is not a PDF  and the room is a form-filling room, the call returns 403.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The stored file, as a list with one element
     *  - 400: The request has no file part, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The file exceeds the single-request upload limit, or storing it would exceed a storage quota or size limit
     *  - 403: The caller cannot add content to this folder, the folder is a section root or in a private room, or a file that is not a PDF is stored in a form-filling room
     *  - 404: No folder with the specified ID
     *  - 415: The installation restricts uploadable formats and the file extension is not among them
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for uploadFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-file/
     *
     *
     * @param folderId The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
     * @param createNewIfExist Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. (optional)
     * @param storeOriginalFile Reaches further than this request: it writes a setting on the calling account, the same one  `PUT api/2.0/files/storeoriginal` writes, and it stays in force for later uploads. True keeps both the  uploaded file and the copy the portal converts it into, false replaces the uploaded file with the converted  one, and leaving it out keeps whatever the account already has. (optional)
     * @param keepConvertStatus Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. (optional)
     * @param file The content to store, sent as a `multipart/form-data` part; the name of that part becomes the title of the  stored file, with characters a title cannot hold replaced and the name cut to 170 characters. A request  without it is rejected as invalid. (optional)
     * @return [FileArrayWrapper]
     */
    @Multipart
    @POST("api/2.0/files/{folderId}/upload")
    suspend fun uploadFile(@Path("folderId") folderId: kotlin.Int, @Query("createNewIfExist") createNewIfExist: kotlin.Boolean? = null, @Query("storeOriginalFile") storeOriginalFile: kotlin.Boolean? = null, @Query("keepConvertStatus") keepConvertStatus: kotlin.Boolean? = null, @Part file: MultipartBody.Part? = null): Response<FileArrayWrapper>

    /**
     * POST api/2.0/files/{folderId}/upload
     * Upload a file (third-party storage)
     * Uploads a file to the folder in one multipart request and names it by the uploaded part. To give the name  separately or send a raw body, use `POST api/2.0/files/{folderId}/insert`. Requires the right to create  content in the folder. Other callers get 403. In a room, its owner, room managers, and content creators have  it. A guest has it there only as a content creator. In My documents, the owner and anyone with read and write  access to the folder have it. A section root, an archived or private room, and an AI agent or AI project root  also return 403. The call changes data. If the folder has a file with this name, `createNewIfExist` true stores  a copy with a numeric suffix. With false, the call adds a new version to that file if the caller can edit it.  Otherwise, it stores a second file with the same name. A guest never adds a version this way. So a repeated  call adds another version or another file. The response is a list with exactly one file. The call saves  `storeOriginalFile` as a setting of the caller, like `PUT api/2.0/files/storeoriginal`. It saves the setting  even when the upload then fails. Later uploads use it too. The call returns 400 if the request has no file  part. A missing folder returns 404. It returns 402 if the file is over the upload limit or a storage quota. If  the installation does not allow uploads with this extension, the call returns 415. If the file is not a PDF  and the room is a form-filling room, the call returns 403.  If the folder is in a full connected storage other than SharePoint, the call returns 400.  The user has to free up space there first.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: The stored file, as a list with one element
     *  - 400: The request has no file part, or the connected storage other than SharePoint that holds the folder has no free space left in its own account; free up space there and repeat the call
     *  - 402: The file exceeds the single-request upload limit, or storing it would exceed a storage quota or size limit
     *  - 403: The caller cannot add content to this folder, the folder is a section root or in a private room, or a file that is not a PDF is stored in a form-filling room
     *  - 404: No folder with the specified ID
     *  - 415: The installation restricts uploadable formats and the file extension is not among them
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for uploadFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-file/
     *
     *
     * @param folderId The folder that receives the file; take the id from a listing such as `GET api/2.0/files/@root`. A room or an  ordinary folder inside one is accepted, a section root is not.
     * @param createNewIfExist Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. (optional)
     * @param storeOriginalFile Reaches further than this request: it writes a setting on the calling account, the same one  `PUT api/2.0/files/storeoriginal` writes, and it stays in force for later uploads. True keeps both the  uploaded file and the copy the portal converts it into, false replaces the uploaded file with the converted  one, and leaving it out keeps whatever the account already has. (optional)
     * @param keepConvertStatus Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. (optional)
     * @param file The content to store, sent as a `multipart/form-data` part; the name of that part becomes the title of the  stored file, with characters a title cannot hold replaced and the name cut to 170 characters. A request  without it is rejected as invalid. (optional)
     * @return [ThirdPartyFileArrayWrapper]
     */
    @Multipart
    @POST("api/2.0/files/{folderId}/upload")
    suspend fun uploadFile(@Path("folderId") folderId: kotlin.String, @Query("createNewIfExist") createNewIfExist: kotlin.Boolean? = null, @Query("storeOriginalFile") storeOriginalFile: kotlin.Boolean? = null, @Query("keepConvertStatus") keepConvertStatus: kotlin.Boolean? = null, @Part file: MultipartBody.Part? = null): Response<ThirdPartyFileArrayWrapper>

    /**
     * POST api/2.0/files/@my/upload
     * Upload a file to My documents
     * Uploads one file to My documents of the caller and returns it in an array with one item. Send it as a  `multipart/form-data` part. The file takes the name of the part. To set another name, use  `POST api/2.0/files/@my/insert`. Any signed-in user can call it, except a guest. A guest has no My documents,  so the call returns 404. If the account cannot create files there, the call returns 403. The call changes  data. By default, a file with the same title gets a new version. If that file is locked or open in the editor,  the call stores a second file with the same title. With `createNewIfExist` set to true, the call adds a  numeric suffix to the new title. Do not repeat the call. Each call adds a version or a file. The  `storeOriginalFile` flag also changes an account setting for later uploads, like  `PUT api/2.0/files/storeoriginal`. The portal queues the conversion of the formats in `extsMustConvert` of  `GET api/2.0/files/settings`. If the request has no file part, the call returns 400. The call returns 402 if  the file is over the size limit of one request or the storage quota. Send a large file through  `POST api/2.0/files/{folderId}/upload/create_session`. If the installation does not allow the file extension,  the call returns 415.  Raises the `file.created` and `file.uploaded` webhooks for a new file and for a new version of an existing file.
     * Responses:
     *  - 200: An array holding the single uploaded file
     *  - 400: The request has no file part
     *  - 402: The file exceeds the single-request upload limit, or storing it would exceed a storage quota or size limit
     *  - 403: Uploading a file to the personal section is not allowed for this account
     *  - 404: The caller has no personal section, so there is nothing to store the file in
     *  - 415: The installation restricts uploadable formats and the file extension is not among them
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for uploadFileToMy Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-file-to-my/
     *
     *
     * @param createNewIfExist Settles the clash with a file already carrying that title: left out, the content is written as the next  version of that file; set to true, both survive and the new one gets a numeric suffix in its title. (optional)
     * @param storeOriginalFile Reaches further than this request: it writes a setting on the calling account, the same one  `PUT api/2.0/files/storeoriginal` writes, and it stays in force for later uploads. True keeps both the  uploaded file and the copy the portal converts it into, false replaces the uploaded file with the converted  one, and leaving it out keeps whatever the account already has. (optional)
     * @param keepConvertStatus Decides whether the outcome of the background conversion outlives the conversion itself. True keeps the queue  record, so `GET api/2.0/files/file/{fileId}/checkconversion` can still report the result or the error; left  out, the record is cleared the moment the conversion ends and that call finds nothing. (optional)
     * @param file The content to store, sent as a `multipart/form-data` part; the name of that part becomes the title of the  stored file, with characters a title cannot hold replaced and the name cut to 170 characters. A request  without it is rejected as invalid. (optional)
     * @return [FileArrayWrapper]
     */
    @Multipart
    @POST("api/2.0/files/@my/upload")
    suspend fun uploadFileToMy(@Query("createNewIfExist") createNewIfExist: kotlin.Boolean? = null, @Query("storeOriginalFile") storeOriginalFile: kotlin.Boolean? = null, @Query("keepConvertStatus") keepConvertStatus: kotlin.Boolean? = null, @Part file: MultipartBody.Part? = null): Response<FileArrayWrapper>

}
