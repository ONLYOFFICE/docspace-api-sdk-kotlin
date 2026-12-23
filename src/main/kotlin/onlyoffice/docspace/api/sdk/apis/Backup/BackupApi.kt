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


package onlyoffice.docspace.api.sdk.apis.Backup

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.BackupHistoryRecordArrayWrapper
import onlyoffice.docspace.api.sdk.models.BackupProgressWrapper
import onlyoffice.docspace.api.sdk.models.BackupServiceStateWrapper
import onlyoffice.docspace.api.sdk.models.BackupsCountResultWrapper
import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.CreateBackupScheduleRequestDto
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.Int32Wrapper
import onlyoffice.docspace.api.sdk.models.ScheduleWrapper
import onlyoffice.docspace.api.sdk.models.StartBackupRequestDto
import onlyoffice.docspace.api.sdk.models.StartBackupRestoreRequestDto

interface BackupApi {
    /**
     * POST api/2.0/backup/cancelbackup
     * Cancel the running backup
     * Cancels the backup job of the portal and removes it from the queue. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call changes  data. It returns `true` if it removed a job and `false` if there was none. A repeated call returns  `false`. After this call, `GET api/2.0/backup/getbackupprogress` returns no job, not a job with the  `Canceled` status. The call cannot cancel a restore.
     * Responses:
     *  - 200: True if a backup job was dropped from the queue, false if there was nothing to cancel
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for cancelBackup Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/cancel-backup/
     *
     *
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/backup/cancelbackup")
    suspend fun cancelBackup(): Response<BooleanWrapper>

    /**
     * POST api/2.0/backup/createbackupschedule
     * Create the backup schedule
     * Creates the backup schedule of the portal, or replaces the current one. A portal has at most one  schedule. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. With `dump`, a caller without the space access permission also gets 403. The call  changes data. You can repeat it with the same body. It returns `true`. If the free backups of the month  are spent and the paid service is off, the scheduler deletes the schedule. It then sends a notice that  the scheduled backup failed. The call returns 400 if `cronParams` is missing or a value is out of range.  A weekly or monthly schedule without `day` also returns 400. It also returns 400 if `storageParams` has  no key that the storage needs, or repeats a key. An item of `storageParams` without a key or a value also  returns 400. On a portal that is not a standalone installation, `Local` storage also returns 400. It also  returns 400 for an unknown `module` or a `Documents` folder ID that is not a number. If the target folder does not exist,  the call returns 404.  It returns 403 if you cannot create files in the folder. The root folders of rooms, the archive, and  room templates also return 403. If the plan has no free backups and the paid backup service is off, the  call returns 402. It also returns 402 if the portal subscription has expired or is not paid.
     * Responses:
     *  - 200: True if the schedule was saved
     *  - 400: The request body cannot be read, `cronParams` is missing, its period is not a defined value, its hour or day is out of range for the period, which includes a weekly or monthly schedule sent without `day`, the number of the stored copies is outside 1-30, `storageType` is not a storage the backups can be written to, a `ThirdPartyConsumer` schedule has no known `module`, the `folderId` or `filePath` key the storage type needs is missing, the `folderId` of a `Documents` schedule is not a number, a dump or `Local` storage was requested on a portal that is not a standalone installation, an item of `storageParams` is null, has no key or no value, or `storageParams` repeats a key or, on a dump, contains `tenantId`
     *  - 402: The portal subscription does not cover scheduled backups, has expired or has not been paid
     *  - 403: No permissions to perform this action
     *  - 404: The target folder was not found
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createBackupSchedule Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-backup-schedule/
     *
     *
     * @param createBackupScheduleRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/backup/createbackupschedule")
    suspend fun createBackupSchedule(@Body createBackupScheduleRequestDto: CreateBackupScheduleRequestDto? = null): Response<BooleanWrapper>

    /**
     * DELETE api/2.0/backup/deletebackup/{id}
     * Delete the backup
     * Deletes a backup. The call first deletes its history record, then its archive in the storage. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. For a server-wide backup, a caller without the space access permission also gets 403. The call  changes data and cannot be undone. It returns `true` even if it deletes nothing, for example for a  backup of another portal or a repeated call. If the call cannot reach the storage, the archive stays  there without a record. To check what is left, use `GET api/2.0/backup/getbackuphistory`. If no backup  ever had this ID, the call returns 404. If the portal subscription has expired or is not paid, the call  returns 402.
     * Responses:
     *  - 200: True once the request has been accepted, whether or not a backup was deleted
     *  - 402: The portal subscription has expired or has not been paid
     *  - 403: No permissions to perform this action
     *  - 404: There is no backup record with this ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteBackup Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-backup/
     *
     *
     * @param id The ID of the backup to delete, taken from the route. It is the `id` of a record listed by  `GET api/2.0/backup/getbackuphistory`, which is also the `taskId` the backup was started with.
     * @return [BooleanWrapper]
     */
    @DELETE("api/2.0/backup/deletebackup/{id}")
    suspend fun deleteBackup(@Path("id") id: java.util.UUID): Response<BooleanWrapper>

    /**
     * DELETE api/2.0/backup/deletebackuphistory
     * Delete the backup history
     * Deletes all backups of the portal, both the history records and the archives. The call keeps the backup  schedule. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. With `dump`, a caller without the space access permission also gets 403. The call  changes data and cannot be undone. If an archive fails to delete, the call goes on, and the archive  stays in the storage without a record. It always returns `true`, so you can repeat it. To check what is  left, use `GET api/2.0/backup/getbackuphistory`. If the portal subscription has expired or is not paid,  the call returns 402.
     * Responses:
     *  - 200: True once every record has been walked, whether or not all of them were deleted
     *  - 402: The portal subscription has expired or has not been paid
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteBackupHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-backup-history/
     *
     *
     * @param dump Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. (optional)
     * @return [BooleanWrapper]
     */
    @DELETE("api/2.0/backup/deletebackuphistory")
    suspend fun deleteBackupHistory(@Query("dump") dump: kotlin.Boolean? = null): Response<BooleanWrapper>

    /**
     * DELETE api/2.0/backup/deletebackupschedule
     * Delete the backup schedule
     * Deletes the backup schedule of the portal, so scheduled backups stop. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. With `dump`, a  caller without the space access permission also gets 403. The call changes data. It always returns  `true`, even if there was no schedule, so you can repeat it. The call keeps the backups that the  schedule created. To delete them, use `DELETE api/2.0/backup/deletebackup/{id}`. If the portal  subscription has expired or is not paid, the call returns 402.
     * Responses:
     *  - 200: True once the portal has no backup schedule, whether or not one had to be deleted
     *  - 402: The portal subscription has expired or has not been paid
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteBackupSchedule Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-backup-schedule/
     *
     *
     * @param dump Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. (optional)
     * @return [BooleanWrapper]
     */
    @DELETE("api/2.0/backup/deletebackupschedule")
    suspend fun deleteBackupSchedule(@Query("dump") dump: kotlin.Boolean? = null): Response<BooleanWrapper>

    /**
     * GET api/2.0/backup/getbackuphistory
     * Get the backup history
     * Returns the backups of the portal whose archive is still in its storage. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. With `dump`, a caller  without the space access permission also gets 403. The call changes data. It deletes the record of each backup  whose archive is gone, in the Trash, or unreadable. It skips a backup only when its storage cannot be opened,  and keeps its record. You can repeat the call. The list has no set order, so sort it by `createdOn`. If the  portal subscription has expired or is not paid, the call returns 402.
     * Responses:
     *  - 200: The backups whose archive is still stored
     *  - 402: The portal subscription has expired or has not been paid
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getBackupHistory Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backup-history/
     *
     *
     * @param dump Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. (optional)
     * @return [BackupHistoryRecordArrayWrapper]
     */
    @GET("api/2.0/backup/getbackuphistory")
    suspend fun getBackupHistory(@Query("dump") dump: kotlin.Boolean? = null): Response<BackupHistoryRecordArrayWrapper>

    /**
     * GET api/2.0/backup/getbackupprogress
     * Get the backup progress
     * Returns the state of the backup job of the portal. A portal has at most one backup job. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  With `dump`, a caller without the space access permission also gets 403. The call is read-only. This is  the call to poll after `POST api/2.0/backup/startbackup`. Repeat it until `isCompleted` is true. If  there is no job, the call returns 200 without the `response` field.
     * Responses:
     *  - 200: The state of the backup job, or an empty payload when there is no such job
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getBackupProgress Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backup-progress/
     *
     *
     * @param dump Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. (optional)
     * @return [BackupProgressWrapper]
     */
    @GET("api/2.0/backup/getbackupprogress")
    suspend fun getBackupProgress(@Query("dump") dump: kotlin.Boolean? = null): Response<BackupProgressWrapper>

    /**
     * GET api/2.0/backup/getbackupschedule
     * Get the backup schedule
     * Returns the backup schedule of the portal. A portal has at most one schedule. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  With `dump`, a caller without the space access permission also gets 403. The call is read-only. If no  schedule is set, the call returns 200 without the `response` field. If the portal subscription has  expired or is not paid, the call returns 402. To set the schedule, use  `POST api/2.0/backup/createbackupschedule`.
     * Responses:
     *  - 200: The backup schedule, or an empty payload when none is set
     *  - 402: The portal subscription has expired or has not been paid
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getBackupSchedule Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backup-schedule/
     *
     *
     * @param dump Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. (optional)
     * @return [ScheduleWrapper]
     */
    @GET("api/2.0/backup/getbackupschedule")
    suspend fun getBackupSchedule(@Query("dump") dump: kotlin.Boolean? = null): Response<ScheduleWrapper>

    /**
     * GET api/2.0/backup/getbackupscount
     * Get the number of backups
     * Returns how many free backups the portal created in a period, or paid ones if `paid` is true. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. With no parameters, it returns the count that the free monthly allowance  is checked against. The count includes deleted backups. To list the stored backups, use  `GET api/2.0/backup/getbackuphistory`. The call returns 400 if `from` is later than `to` or a value  cannot be parsed.
     * Responses:
     *  - 200: The number of backups created within the period
     *  - 400: The start of the period is later than its end, or `from`, `to` or `paid` cannot be parsed
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getBackupsCount Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backups-count/
     *
     *
     * @param from The start of the period, in UTC and inclusive. It defaults to the first day of the current calendar  month at 00:00 UTC, and it has to be no later than `to`. (optional)
     * @param to The end of the period, in UTC and inclusive. It defaults to the moment of the call. (optional)
     * @param paid Counts the backups charged to the portal wallet when true, and the ones covered by the free monthly  allowance when false, which is the default. It is read only by  `GET api/2.0/backup/getbackupscount` and is ignored by  `GET api/2.0/backup/getbackupscountbypaid`, which always reports both. (optional)
     * @return [Int32Wrapper]
     */
    @GET("api/2.0/backup/getbackupscount")
    suspend fun getBackupsCount(@Query("from") from: java.time.OffsetDateTime? = null, @Query("to") to: java.time.OffsetDateTime? = null, @Query("paid") paid: kotlin.Boolean? = null): Response<Int32Wrapper>

    /**
     * GET api/2.0/backup/getbackupscountbypaid
     * Get free and paid backup counts
     * Returns the number of free and of paid backups that the portal created in a period. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  The call is read-only. It ignores `paid` and always returns both numbers. The counts include deleted  backups. The call returns 400 if `from` is later than `to` or a value cannot be parsed.
     * Responses:
     *  - 200: The number of free and of paid backups created within the period
     *  - 400: The start of the period is later than its end, or `from`, `to` or `paid` cannot be parsed
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getBackupsCounts Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backups-counts/
     *
     *
     * @param from The start of the period, in UTC and inclusive. It defaults to the first day of the current calendar  month at 00:00 UTC, and it has to be no later than `to`. (optional)
     * @param to The end of the period, in UTC and inclusive. It defaults to the moment of the call. (optional)
     * @param paid Counts the backups charged to the portal wallet when true, and the ones covered by the free monthly  allowance when false, which is the default. It is read only by  `GET api/2.0/backup/getbackupscount` and is ignored by  `GET api/2.0/backup/getbackupscountbypaid`, which always reports both. (optional)
     * @return [BackupsCountResultWrapper]
     */
    @GET("api/2.0/backup/getbackupscountbypaid")
    suspend fun getBackupsCounts(@Query("from") from: java.time.OffsetDateTime? = null, @Query("to") to: java.time.OffsetDateTime? = null, @Query("paid") paid: kotlin.Boolean? = null): Response<BackupsCountResultWrapper>

    /**
     * GET api/2.0/backup/getservicestate
     * Check whether backups are enabled
     * Returns whether the paid backup service is on for the portal. While it is on, the portal wallet pays for  backups beyond the free monthly allowance. This is a wallet setting, not whether the backup service  works. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call is read-only. When `POST api/2.0/backup/startbackup` charges a backup to  the wallet, the portal turns the service on. While the service is off,  `POST api/2.0/backup/createbackupschedule` returns 402 on a plan without free backups. The scheduler  then also deletes the schedule after the free backups of the month are spent.
     * Responses:
     *  - 200: Whether the paid backup service is switched on for this portal
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getBackupsServiceState Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backups-service-state/
     *
     *
     * @return [BackupServiceStateWrapper]
     */
    @GET("api/2.0/backup/getservicestate")
    suspend fun getBackupsServiceState(): Response<BackupServiceStateWrapper>

    /**
     * GET api/2.0/backup/getrestoreprogress
     * Get the restoring progress
     * Returns the state of the restore job of the portal. Anyone can call it without signing in. It also works  while the portal is being restored and other calls are refused. The call is read-only. This is the call  to poll after `POST api/2.0/backup/startrestore`. Repeat it until `isCompleted` is true. Without `dump`,  the call returns any restore job of the portal, including a server-wide one. If there is no job, the  call returns 200 without the `response` field.
     * Responses:
     *  - 200: The state of the restoring job, or an empty payload when there is no such job
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRestoreProgress Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-restore-progress/
     *
     *
     * @param dump Which restoring job to look for, read as three states rather than as a flag: leave it out for  whichever job concerns this portal, including a server-wide one, send false for the job of this  portal alone, and send true for the server-wide job. On a portal that is not a standalone  installation the value is forced to false. (optional)
     * @return [BackupProgressWrapper]
     */
    @GET("api/2.0/backup/getrestoreprogress")
    suspend fun getRestoreProgress(@Query("dump") dump: kotlin.Boolean? = null): Response<BackupProgressWrapper>

    /**
     * POST api/2.0/backup/startbackup
     * Start the backup
     * Starts a backup of the portal and returns the queued job. Requires the EditPortalSettings permission, which the  portal owner and DocSpace admins have. Other callers get 403. With `dump`, a caller without the space access  permission also gets 403. The call queues work. To follow the job, poll `GET api/2.0/backup/getbackupprogress`  until `isCompleted` is true. Do not repeat it while a backup runs. A repeat returns the running job. But after  the free backups of the month, it opens another payment session in the wallet. Once the job ends, a repeated  call makes another backup. After the portal spends its free backups of the month, the call charges each backup  to the portal wallet. It then also turns on the paid backup service. If the wallet cannot pay for the backup,  the call returns 402. It also returns 402 if a spending limit of the caller refuses the charge. It also  returns 402 for a `Documents` backup if the portal is over its storage quota. The  call returns 400 if `folderId` is missing or does not match `storageType`. It also returns 400 if an item of  `storageParams` has no key or value, or repeats a key. If `Local` storage has no `filePath`, the call also  returns 400. On a portal that is not a standalone installation, `Local` storage also returns 400. If the target  folder does not exist, the call returns 404. It returns 403 if you cannot create files in the folder. The root  folders of rooms, the archive, and room templates also return 403.
     * Responses:
     *  - 200: The state of the queued backup job
     *  - 400: The request body cannot be read, the folder ID does not match the storage type or is missing, an item of `storageParams` is null, has no key or no value, or repeats a key, `Local` storage has no `filePath`, or a dump or `Local` storage was requested on a portal that is not a standalone installation
     *  - 402: The portal already uses more storage than its plan allows and the backup goes to `Documents`, or the free backups of the current month are used up and the paid backup service is not available to this portal, cannot be charged, or is refused by a spending limit of the caller
     *  - 403: No permissions to perform this action
     *  - 404: The target folder or the backup quota was not found
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startBackup Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-backup/
     *
     *
     * @param startBackupRequestDto  (optional)
     * @return [BackupProgressWrapper]
     */
    @POST("api/2.0/backup/startbackup")
    suspend fun startBackup(@Body startBackupRequestDto: StartBackupRequestDto? = null): Response<BackupProgressWrapper>

    /**
     * POST api/2.0/backup/startrestore
     * Start the restoring process
     * Starts restoring the portal from a backup and returns the queued job. The restore replaces the current  data of the portal. The source is a backup from the history, or a file in `storageParams` if `backupId`  is not a GUID. An all-zero `backupId` selects no backup, so the job fails. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  With `dump`, a caller without the space access permission also gets 403. The call queues work and  cannot be undone. While the restore runs, most API calls return 403. To follow the job, poll  `GET api/2.0/backup/getrestoreprogress` until `isCompleted` is true. You cannot cancel a restore  through the API. A repeated call during the restore returns 403 or the running job. After the restore ends, a  repeated call restores the portal again. If the plan does not allow restoring, the call returns 402. The call  returns 400 if `backupId` is missing, or it is not a GUID and `storageParams` has no `filePath`. It also returns  400 if an item of `storageParams` has no key or value, or repeats a key. The call returns 404 if the backup, the  file, or its folder does not exist. For `Local` storage, a missing uploaded archive also returns 404. It returns  403 if you cannot create files in the folder of the backup file.
     * Responses:
     *  - 200: The state of the queued restoring job
     *  - 400: The request body cannot be read or has no `backupId`, `backupId` is not a GUID and `storageParams` has no `filePath`, or an item of `storageParams` is null, has no key or no value, or repeats a key
     *  - 402: The pricing plan of this portal does not allow restoring
     *  - 403: No permissions to perform this action
     *  - 404: The backup record was not found, the file given in `filePath` or its folder was not found, or, for `Local` storage, no backup archive has been uploaded to the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startBackupRestore Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-backup-restore/
     *
     *
     * @param startBackupRestoreRequestDto  (optional)
     * @return [BackupProgressWrapper]
     */
    @POST("api/2.0/backup/startrestore")
    suspend fun startBackupRestore(@Body startBackupRestoreRequestDto: StartBackupRestoreRequestDto? = null): Response<BackupProgressWrapper>

}
