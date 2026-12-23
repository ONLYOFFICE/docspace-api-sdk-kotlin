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


package onlyoffice.docspace.api.sdk.apis.Migration

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.FinishDto
import onlyoffice.docspace.api.sdk.models.MigrationApiInfo
import onlyoffice.docspace.api.sdk.models.MigrationStatusWrapper
import onlyoffice.docspace.api.sdk.models.StringArrayWrapper

interface MigrationApi {
    /**
     * POST api/2.0/migration/cancel
     * Cancel migration
     * Stops the parse job of the portal and deletes the uploaded backup. Use it after a wrong archive or a wrong  migrator name. Requires a DocSpace admin. Other callers get 403. The call only queues the request and returns  an empty body. Soon after, `GET api/2.0/migration/status` no longer shows the parse. You cannot restore the  deleted backup. Before a new parse, upload it to `migrationFileUpload.ashx` again. You can repeat the call. With  no parse job, it still returns 200 and deletes the upload folder. The call does not stop an import. It still  deletes the backup that the import reads. To delete a finished import, use `POST api/2.0/migration/clear`.
     * Responses:
     *  - 200: The cancellation has been queued; the parse stops and the uploaded backup is deleted. The response carries no content
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for cancelMigration Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/cancel-migration/
     *
     *
     * @return [Unit]
     */
    @POST("api/2.0/migration/cancel")
    suspend fun cancelMigration(): Response<Unit>

    /**
     * POST api/2.0/migration/clear
     * Clear migration
     * Deletes the finished import job of the portal and the backup uploaded for it. Call it after  `GET api/2.0/migration/status` reports `isCompleted` for a job whose `parseResult.operation` is `migration`.  Requires a DocSpace admin. Other callers get 403. The users, groups, and files already imported stay on the  portal. The call only queues the request and returns an empty body. You can repeat it. With nothing to clear,  it still returns 200. After it runs, `GET api/2.0/migration/status` returns an empty result. Also,  `GET api/2.0/migration/logs` returns 404, so download the log first. The call does not stop a running parse or  import. It still deletes the backup they read. To stop a parse, use `POST api/2.0/migration/cancel`. You do  not need this call after `POST api/2.0/migration/finish`, which does the same clean-up.
     * Responses:
     *  - 200: The clean-up has been queued; the finished import is dropped and the uploaded data deleted. The response carries no content
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for clearMigration Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/clear-migration/
     *
     *
     * @return [Unit]
     */
    @POST("api/2.0/migration/clear")
    suspend fun clearMigration(): Response<Unit>

    /**
     * POST api/2.0/migration/finish
     * Finish migration
     * Closes a finished import and can email the imported users their activation links. Call it after  `GET api/2.0/migration/status` reports `isCompleted` for the import. Requires a DocSpace admin. Other callers  get 403. If `isSendWelcomeEmail` is true, the call emails each imported user who is not active yet. With  `false`, it sends nothing, and you can invite these users later. Then it queues the same clean-up as  `POST api/2.0/migration/clear`. The clean-up deletes the job and the uploaded backup, and the imported data  stays. The call returns an empty body. After it, `GET api/2.0/migration/status` returns an empty result. Also,  `GET api/2.0/migration/logs` returns 404, so download the log first. You can repeat the call with `false`.  With `true`, do not repeat it. A repeat before the clean-up ends can send the emails again, and after it the  call returns 404. With `true`, the call also returns 404 if there is no job or the job ended before it imported  users. With `true`, it returns 409 while the job still runs and has not imported users yet. It returns 400 if  the body has no `isSendWelcomeEmail`.
     * Responses:
     *  - 200: The activation emails have been sent if they were asked for and the clean-up has been queued. The response carries no content
     *  - 400: The request body cannot be read or has no `isSendWelcomeEmail`
     *  - 403: The caller is not a DocSpace administrator
     *  - 404: With `isSendWelcomeEmail`, there is no migration job, or the job ended before it imported users
     *  - 409: With `isSendWelcomeEmail`, the migration job is still running and has not imported users yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for finishMigration Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/finish-migration/
     *
     *
     * @param finishDto  (optional)
     * @return [Unit]
     */
    @POST("api/2.0/migration/finish")
    suspend fun finishMigration(@Body finishDto: FinishDto? = null): Response<Unit>

    /**
     * GET api/2.0/migration/logs
     * Get migration logs
     * Returns the log of the parse or import job of the portal as a file. The log has a timestamped line for each  step, including why the job skipped a user or file. Requires a DocSpace admin. Other callers get 403. The  call is read-only. The body is not JSON. It is `text/plain; charset=UTF-8`, sent as the attachment  `migration.log`. Each job has its own log, and the call returns the log of the job that  `GET api/2.0/migration/status` shows. The portal saves the log only when the job ends. So wait until  `isCompleted` is true, since the call fails while the job runs. If the portal has no job, the call  returns 404. This happens after `POST api/2.0/migration/clear` or `POST api/2.0/migration/finish`.
     * Responses:
     *  - 200: The log of the current job as a `text/plain` attachment named `migration.log`
     *  - 403: The caller is not a DocSpace administrator
     *  - 404: The portal holds no parse or import whose log could be returned
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getMigrationLogs Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-migration-logs/
     *
     *
     * @return [Unit]
     */
    @GET("api/2.0/migration/logs")
    suspend fun getMigrationLogs(): Response<Unit>

    /**
     * GET api/2.0/migration/status
     * Get migration status
     * Returns the progress and the result of the parse or import job of the portal. The other operations of this  group only queue work, so their outcome appears here. Requires a DocSpace admin. Other callers get 403. The  call is read-only. This is the call to poll. Repeat it until `isCompleted` is true. A failed job also sets  `isCompleted` to true, so then check `error`. If the portal has no job, the call returns 200 with an empty  result. This happens before the first parse and after `POST api/2.0/migration/finish`. To read each step of  the job, use `GET api/2.0/migration/logs`.
     * Responses:
     *  - 200: The state of the parse or import queued for the portal, or an empty result when the portal has no job
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getMigrationStatus Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-migration-status/
     *
     *
     * @return [MigrationStatusWrapper]
     */
    @GET("api/2.0/migration/status")
    suspend fun getMigrationStatus(): Response<MigrationStatusWrapper>

    /**
     * GET api/2.0/migration/list
     * Get available migrators
     * Returns the names of the source products this installation can import a portal from. Pass a name as  `migratorName` to `POST api/2.0/migration/init/{migratorName}`, which ignores case. Requires a DocSpace admin.  Other callers get 403. The call is read-only. The names are not localized, for example `GoogleWorkspace` or  `Nextcloud`. The list keeps the order in which the installation registers its migrators. It depends on the  installation, not on the portal. The parse call does not reject a name outside this list. Instead, its job  ends with an error in `GET api/2.0/migration/status`.
     * Responses:
     *  - 200: The names of the migrators this installation can import from, in registration order
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for listMigrations Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/list-migrations/
     *
     *
     * @return [StringArrayWrapper]
     */
    @GET("api/2.0/migration/list")
    suspend fun listMigrations(): Response<StringArrayWrapper>

    /**
     * POST api/2.0/migration/migrate
     * Start migration
     * Starts the import of the users, groups, and files selected in the body from the parsed backup. First, call  `POST api/2.0/migration/init/{migratorName}` and wait until `isCompleted` is true. Then send `parseResult`  from `GET api/2.0/migration/status` back here. Mark the users and groups to import with `shouldImport`, and  the content with the `import` flags. Requires a DocSpace admin. Other callers get 403. Only the portal owner  can import a user as `DocSpaceAdmin` who is not a DocSpace admin of this portal yet. If another admin tries  this, the call returns 403 and imports nothing. The call only queues the job and returns an empty body  immediately. Repeat `GET api/2.0/migration/status` until `isCompleted` is true. There, `successedUsers`,  `failedUsers`, and `error` show the result. The log in `GET api/2.0/migration/logs` has a line for each step.  The import changes the portal and cannot be undone. Do not repeat the call. While the job runs, a repeated  call does nothing. After the job ends, the portal deletes the backup. A repeated call then starts a job that  fails and replaces the result and the log of the import. So read them first, and upload and parse the backup  before a new import. The call returns 400 for a missing or unreadable body, an unknown `userType`, or an empty  or invalid `email`. When the import ends, close it with `POST api/2.0/migration/finish`. That call can also  email the imported users their activation links.  Raises the `room.created` webhook for every room the queued import creates, but no webhooks for imported users, groups, and files. Raises the `folder.created` webhook for every folder the queued import creates, including one per imported user for their files. Raises the `room.updated` webhook for every room the queued import moves to its owner, a room admin or DocSpace admin.
     * Responses:
     *  - 200: The import has been queued; the response carries no content and the progress is read from `GET api/2.0/migration/status`
     *  - 400: The request body is missing or could not be read as a parse result, including an unknown `userType` name, or a user in `users`, `withoutEmailUsers` or `existUsers` has an `email` that is empty or not a valid address
     *  - 403: The caller is not a DocSpace administrator, or is not the portal owner and asked to import a user as `DocSpaceAdmin` who is not an administrator of this portal yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startMigration Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-migration/
     *
     *
     * @param migrationApiInfo  (optional)
     * @return [Unit]
     */
    @POST("api/2.0/migration/migrate")
    suspend fun startMigration(@Body migrationApiInfo: MigrationApiInfo? = null): Response<Unit>

    /**
     * POST api/2.0/migration/init/{migratorName}
     * Parse migration archive
     * Starts a job that reads the uploaded backup of the portal with the migrator named in the path. The job lists  the users, the groups, and the archives it cannot open. Users without an email and users that already exist  come in lists of their own. First, call `migrationFileUpload.ashx` with `Init=true`. This opens a new upload  folder and deletes the previous one. Then post each part of the archive to it with `Name` set to the file  name. Take `migratorName` from `GET api/2.0/migration/list`. Requires a DocSpace admin. Other callers get 403.  The call only queues the job and returns an empty body immediately. Repeat `GET api/2.0/migration/status`  until `isCompleted` is true. Then read the result from `parseResult` and any failure from `error`. The job  changes nothing on the portal. To import, edit `parseResult` and send it to `POST api/2.0/migration/migrate`.  A portal runs one job at a time. While a parse or an import runs, the call does nothing and reports nothing.  After the job ends, a repeated call starts a new parse. A failed parse deletes the backup, so upload it again  first. If the backup is larger than the storage quota of the portal, the job ends with an error.
     * Responses:
     *  - 200: The parse job has been queued; the response carries no content and the result is read from `GET api/2.0/migration/status`
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for uploadAndInitializeMigration Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-and-initialize-migration/
     *
     *
     * @param migratorName The migrator that knows the format of the uploaded backup. It has to be one of the names  `GET api/2.0/migration/list` reports for this installation, spelled exactly as listed.
     * @return [Unit]
     */
    @POST("api/2.0/migration/init/{migratorName}")
    suspend fun uploadAndInitializeMigration(@Path("migratorName") migratorName: kotlin.String): Response<Unit>

}
