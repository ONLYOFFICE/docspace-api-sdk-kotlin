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


package onlyoffice.docspace.api.sdk.apis.People

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.EmployeeType
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StartReassignRequestDto
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.TaskProgressResponseWrapper
import onlyoffice.docspace.api.sdk.models.TerminateRequestDto

interface UserDataApi {
    /**
     * GET api/2.0/people/delete/personal/progress
     * Get the personal folder deletion progress
     * Returns the progress of the job that deletes the personal folder of the caller.  To start the job, use `POST api/2.0/people/delete/personal/start`. Any signed-in user can call it.  The call is read-only. This is the call to poll. Repeat it until `isCompleted` is true.  If no job exists for the caller, the response has no progress object.  If the job fails, `error` holds the reason. You cannot cancel the job.
     * Responses:
     *  - 200: The state of the queued personal folder deletion, or an empty body when nothing is queued for the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getDeletePersonalFolderProgress Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-delete-personal-folder-progress/
     *
     *
     * @return [TaskProgressResponseWrapper]
     */
    @GET("api/2.0/people/delete/personal/progress")
    suspend fun getDeletePersonalFolderProgress(): Response<TaskProgressResponseWrapper>

    /**
     * GET api/2.0/people/reassign/progress/{userId}
     * Get the reassignment progress
     * Returns the progress of the job that moves the data of a user to another user.  To start the job, use `POST api/2.0/people/reassign/start`.  Requires a DocSpace admin or a People administrator. Other callers get 403.  Only the portal owner can read the job of a DocSpace admin or People administrator.  Other callers get 403 for it, also after a job with `deleteProfile` deleted the profile.  The call is read-only. This is the call to poll.  Repeat it until `isCompleted` is true. If no job exists for the user, the response has no progress object.  If the job fails, `error` holds the reason.  A private room that nobody with an encryption key could take stays with the source and is in `keptPrivateRoomIds`.  A DocSpace admin who is a member of such a room can give it a new owner with `POST api/2.0/files/owner`.  To cancel a running job, use `PUT api/2.0/people/reassign/terminate`.
     * Responses:
     *  - 200: The state of the queued reassignment, or an empty body when nothing is queued for the user
     *  - 403: The caller is neither a DocSpace admin nor a People administrator, or the source user is a DocSpace admin or a People administrator and the caller is not the portal owner
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getReassignProgress Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-reassign-progress/
     *
     *
     * @param userId The ID of the user the operation applies to, taken from the route. For a progress operation it has to be the  same ID that was passed when the job was started.
     * @return [TaskProgressResponseWrapper]
     */
    @GET("api/2.0/people/reassign/progress/{userId}")
    suspend fun getReassignProgress(@Path("userId") userId: java.util.UUID): Response<TaskProgressResponseWrapper>

    /**
     * GET api/2.0/people/remove/progress/{userId}
     * Get the deletion progress
     * Returns the progress of the job that deletes the data of a user.  To start the job, use `POST api/2.0/people/remove/start`.  Requires a DocSpace admin or a People administrator. Other callers get 403.  Only the portal owner can read the job of a DocSpace admin or People administrator.  Other callers get 403 for it, also after the job deleted the profile.  The call is read-only. This is the call to poll. Repeat it until `isCompleted` is true.  If no job exists for the user, the response has no progress object. If the job fails, `error` holds the reason.  A private room that nobody with an encryption key could take stays with the user and is in `keptPrivateRoomIds`.  A DocSpace admin who is a member of such a room can give it a new owner with `POST api/2.0/files/owner`.  To cancel a running job, use `PUT api/2.0/people/remove/terminate`.
     * Responses:
     *  - 200: The state of the queued deletion, or an empty body when nothing is queued for the user
     *  - 403: The caller is neither a DocSpace admin nor a People administrator, or the account is a DocSpace admin or a People administrator and the caller is not the portal owner
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRemoveProgress Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-remove-progress/
     *
     *
     * @param userId The ID of the user the operation applies to, taken from the route. For a progress operation it has to be the  same ID that was passed when the job was started.
     * @return [TaskProgressResponseWrapper]
     */
    @GET("api/2.0/people/remove/progress/{userId}")
    suspend fun getRemoveProgress(@Path("userId") userId: java.util.UUID): Response<TaskProgressResponseWrapper>

    /**
     * GET api/2.0/people/reassign/necessary
     * Check data for reassignment need
     * Returns whether a user's data must move to another user before you delete the user or change its type.  Call it before `DELETE api/2.0/people/{userId}` or a type change.  If it returns true, first move the data through `POST api/2.0/people/reassign/start`.  Requires the right to add and remove users of the type in `type`. Other callers get 403.  Only the portal owner can check a DocSpace admin. Other callers get 403 for one. The call is read-only.  It returns true if the user owns a room. If `type` is `Guest`, it also returns true for shared files.  False means that you can delete the user or change the type without moving data.
     * Responses:
     *  - 200: True if the data of the user has to be reassigned before the removal or the type change
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for necessaryReassign Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/necessary-reassign/
     *
     *
     * @param userId The ID of the user whose rooms and shared files are checked. (optional)
     * @param type The type the user is about to be changed to, which decides what counts as data that has to be reassigned:  `RoomAdmin`, `DocSpaceAdmin` and `User` are checked for owned rooms only, while `Guest` is also checked for  files that are still shared. The default is `All`, which checks owned rooms only. (optional)
     * @return [BooleanWrapper]
     */
    @GET("api/2.0/people/reassign/necessary")
    suspend fun necessaryReassign(@Query("userId") userId: java.util.UUID? = null, @Query("type") type: EmployeeType? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/people/self/delete
     * Send the deletion instructions
     * Emails the caller a link that confirms the deletion of their own profile. Any signed-in user can call it. The  portal owner and LDAP accounts get 403. The call changes no data and sends an email. Within 10 minutes after the  email, a repeated call sends no new email but returns the same text. A later call emails a new link. Every link  sent stays valid for 7 days. To delete the profile, the app calls `DELETE api/2.0/people/@self` with the  confirmation token from the link. To delete another account, use `DELETE api/2.0/people/{userId}`. The call  returns a text that you can show to the user, with the email address of the link. The address is wrapped in HTML  bold tags. Remove them before you show the text outside a web page.
     * Responses:
     *  - 200: The message stating which address the confirmation link was sent to
     *  - 403: The caller is the portal owner or an LDAP account and cannot delete their own profile
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendInstructionsToDelete Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-instructions-to-delete/
     *
     *
     * @return [StringWrapper]
     */
    @PUT("api/2.0/people/self/delete")
    suspend fun sendInstructionsToDelete(): Response<StringWrapper>

    /**
     * POST api/2.0/people/delete/personal/start
     * Delete the personal folder
     * Starts a job that deletes the personal folder of the caller.  Only a guest can call it. Other callers get 403. If the guest has no personal folder, the call also returns 403.  Files and folders that the caller shared from the folder move to a new folder of another member.  That member last changed the personal folder. If that member is a guest, the portal owner gets the new folder.  The call queues work, and the deletion cannot be undone. You cannot cancel the job.  Repeat `GET api/2.0/people/delete/personal/progress` until `isCompleted` is true.  While the job runs, a repeated call returns that job. After the job succeeds, a repeated call returns 403. If  the job fails and the folder remains, a repeated call starts a new job.  Raises the `folder.created` webhook when the job moves shared files of the caller to a new folder of another member.
     * Responses:
     *  - 200: The state of the queued personal folder deletion
     *  - 403: The caller is not a guest, or is a guest whose personal folder has not been created
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startDeletePersonalFolder Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-delete-personal-folder/
     *
     *
     * @return [TaskProgressResponseWrapper]
     */
    @POST("api/2.0/people/delete/personal/start")
    suspend fun startDeletePersonalFolder(): Response<TaskProgressResponseWrapper>

    /**
     * POST api/2.0/people/reassign/start
     * Start the data reassignment
     * Starts a job that moves the data of a disabled user to another user.  The job moves the rooms, third-party storage accounts, and files of the source.  A private room moves only to a recipient or, failing that, the portal owner who holds an encryption key.  Otherwise it stays with the source, and `keptPrivateRoomIds` of the progress names it.  Files and folders that the source shared from the personal section move to a new folder of the recipient.  First, disable the source account through `PUT api/2.0/people/status/{status}`.  To check whether any data needs to move, use `GET api/2.0/people/reassign/necessary`.  Requires a DocSpace admin or a People administrator. Other callers get 403.  Only the portal owner can move the data of a DocSpace admin or People administrator.  Other callers get 400 for such a source. The call queues work.  Repeat `GET api/2.0/people/reassign/progress/{userId}` with the source ID until `isCompleted` is true.  While a job for the source runs, a repeated call returns that job and starts nothing new. After the job ends, a  repeated call starts a new job. The portal then emails the caller again. If the job deleted the source profile,  a repeated call returns 400. If `deleteProfile` is true, the job also deletes the other personal files of the  source, then the profile. It also deletes the chat threads the source created in AI projects, with their files.  This cannot be undone. Otherwise, the source keeps the personal files that it did not share. It also keeps its  chat threads in AI projects of other owners. The job deletes its threads in the AI projects that move to the  recipient. Files inside an AI project keep their creator. The portal emails the caller when the job succeeds or  fails. The call returns 400 if the recipient is  unknown or is not an active room admin or DocSpace admin. It also returns 400 if the source is unknown, a system  account, the portal owner, the caller, or not disabled.  Raises the `user.deleted` webhook when `deleteProfile` is true and the job succeeds. Raises the `folder.created` webhook when the job creates a folder for shared files, but not `room.updated` for moved rooms.
     * Responses:
     *  - 200: The state of the queued reassignment
     *  - 400: The request body cannot be read or has no `fromUserId` or `toUserId`, the destination user does not exist or is not an active room or DocSpace admin, or the source user does not exist, is a system account, the portal owner, the caller, is not disabled, or is a DocSpace or People administrator while the caller is not the portal owner
     *  - 403: The caller is neither a DocSpace admin nor a People administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startReassign Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-reassign/
     *
     *
     * @param startReassignRequestDto  (optional)
     * @return [TaskProgressResponseWrapper]
     */
    @POST("api/2.0/people/reassign/start")
    suspend fun startReassign(@Body startReassignRequestDto: StartReassignRequestDto? = null): Response<TaskProgressResponseWrapper>

    /**
     * POST api/2.0/people/remove/start
     * Start the data deletion
     * Starts a job that deletes the data and the profile of a disabled user.  The job deletes the personal files of the account. It also deletes the account's chat threads in AI projects,  with their files. It moves the rooms and third-party storage accounts to the  caller. A private room moves only to the caller or, failing that, the portal owner who holds an encryption key.  Otherwise it stays with the account, and `keptPrivateRoomIds` of the progress names it.  Files and folders that the account shared from the personal section move to a new folder of the caller.  First, disable the account through `PUT api/2.0/people/status/{status}`.  Requires a DocSpace admin or a People administrator. Other callers get 403.  A People administrator who is not a DocSpace admin cannot delete the data of a room admin.  Only the portal owner can delete the data of a DocSpace admin or People administrator.  Other callers get 403 for it.  The call queues work, and the deletion cannot be undone.  Repeat `GET api/2.0/people/remove/progress/{userId}` with the same user ID until `isCompleted` is true.  While a job for the account runs, a repeated call returns that job and starts nothing new. After the job  succeeds, a repeated call returns 400. After a failed job, a repeated call starts a new one. The portal emails  the caller when the job succeeds or fails. To cancel a running job, use `PUT api/2.0/people/remove/terminate`.  To move the data to a user you choose, use `POST api/2.0/people/reassign/start` instead. The call returns 400 if  the user is unknown, the portal owner, the caller, or not disabled.  Raises the `folder.created` webhook when the job moves shared files to a new folder of the caller, but no `user.deleted`.
     * Responses:
     *  - 200: The state of the queued deletion
     *  - 400: The request body cannot be read or has no `userId`, no user has the specified ID, or the account is the portal owner, the caller, or is not disabled
     *  - 403: The caller is neither a DocSpace admin nor a People administrator, the account is a room admin and the caller is not a DocSpace admin, or the account is a DocSpace admin or a People administrator and the caller is not the portal owner
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startRemove Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-remove/
     *
     *
     * @param terminateRequestDto  (optional)
     * @return [TaskProgressResponseWrapper]
     */
    @POST("api/2.0/people/remove/start")
    suspend fun startRemove(@Body terminateRequestDto: TerminateRequestDto? = null): Response<TaskProgressResponseWrapper>

    /**
     * PUT api/2.0/people/reassign/terminate
     * Terminate the data reassignment
     * Cancels the job that moves the data of a user to another user.  Requires a DocSpace admin or a People administrator. Other callers get 403.  Only the portal owner can cancel the job of a DocSpace admin or People administrator.  Other callers get 403 for it, also after a job with `deleteProfile` deleted the profile.  The call changes data. It removes the job from the queue.  It does not undo the moves that the job already made. You cannot resume the job.  To start again, use `POST api/2.0/people/reassign/start`.  The returned progress has `status` `Canceled` and `isCompleted` true, even for a job that already finished.  If no job exists for the user, the response has no progress object. So you can repeat the call.  The call returns 400 if the body has no `userId`.
     * Responses:
     *  - 200: The state of the cancelled reassignment, or an empty body when nothing was queued for the user
     *  - 400: The request body cannot be read or has no `userId`
     *  - 403: The caller is neither a DocSpace admin nor a People administrator, or the source user is a DocSpace admin or a People administrator and the caller is not the portal owner
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateReassign Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-reassign/
     *
     *
     * @param terminateRequestDto  (optional)
     * @return [TaskProgressResponseWrapper]
     */
    @PUT("api/2.0/people/reassign/terminate")
    suspend fun terminateReassign(@Body terminateRequestDto: TerminateRequestDto? = null): Response<TaskProgressResponseWrapper>

    /**
     * PUT api/2.0/people/remove/terminate
     * Terminate the data deletion
     * Cancels the job that deletes the data of a user.  Requires a DocSpace admin or a People administrator. Other callers get 403.  Only the portal owner can cancel the job of a DocSpace admin or People administrator.  Other callers get 403 for it, also after the job deleted the profile.  The call changes data. It removes the job from the queue and returns no body.  It does not restore the data that the job already deleted. You cannot resume the job.  To start again, use `POST api/2.0/people/remove/start`.  If no job exists for the user, nothing changes. So you can repeat the call.  To check whether the job still runs, use `GET api/2.0/people/remove/progress/{userId}`.  The call returns 400 if the body has no `userId`.
     * Responses:
     *  - 200: The queued deletion is cancelled, or there was nothing to cancel. No content is returned
     *  - 400: The request body cannot be read or has no `userId`
     *  - 403: The caller is neither a DocSpace admin nor a People administrator, or the account is a DocSpace admin or a People administrator and the caller is not the portal owner
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateRemove Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-remove/
     *
     *
     * @param terminateRequestDto  (optional)
     * @return [Unit]
     */
    @PUT("api/2.0/people/remove/terminate")
    suspend fun terminateRemove(@Body terminateRequestDto: TerminateRequestDto? = null): Response<Unit>

}
