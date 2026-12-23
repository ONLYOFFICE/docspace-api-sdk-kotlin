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


package onlyoffice.docspace.api.sdk.apis.Security

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.AuditReportFormat
import onlyoffice.docspace.api.sdk.models.DocumentBuilderTaskWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.LoginEventArrayWrapper
import onlyoffice.docspace.api.sdk.models.MessageAction

interface LoginHistoryApi {
    /**
     * POST api/2.0/security/audit/login/report
     * Start login history report
     * Starts a background job that builds a login history report of the portal, and returns the job state. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In  a cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. Without `from` and `to`, the report covers the login  history lifetime of `GET api/2.0/security/audit/settings/lifetime`, up to now.  The call moves an earlier `from` to the start of the lifetime and a future `to` to now. It ignores the other  filters of `GET api/2.0/security/audit/login/filter`. The call queues work. Repeat  `GET api/2.0/security/audit/login/report` until `isCompleted` is true. The portal saves the file in the  caller's My documents section. An XLSX report keeps at most 200,000 of the most recent events by default, and  fewer for long events. Its header says how many events it left out. A CSV report has every event of the  period. If a CSV file is too large for the editor, `resultFileUrl` downloads it instead of opening it. Each  caller has one job per report kind. While the job runs, a repeated call returns that job and starts no second  one. After the job ends, a repeated call builds a new file. To cancel the job, use  `DELETE api/2.0/security/audit/login/report`. The call returns 400 if the period ends before it starts or lies  entirely outside the lifetime.
     * Responses:
     *  - 200: The state of the queued job that builds the login history report
     *  - 400: A parameter has the wrong type, or the requested period ends before it starts or lies entirely outside the login history lifetime
     *  - 402: The portal's pricing plan has no audit option, or the login history and audit trail section is not enabled
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createLoginHistoryReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-login-history-report/
     *
     *
     * @param format The format the report file is written in: a spreadsheet workbook, which is the default, or a comma-separated  text file. (optional)
     * @param from The earliest moment a reported event may have been recorded at, read as a UTC instant. (optional)
     * @param to The latest moment a reported event may have been recorded at, read as a UTC instant in the same way as `from`. (optional)
     * @return [DocumentBuilderTaskWrapper]
     */
    @POST("api/2.0/security/audit/login/report")
    suspend fun createLoginHistoryReport(@Query("format") format: AuditReportFormat? = null, @Query("from") from: java.time.OffsetDateTime? = null, @Query("to") to: java.time.OffsetDateTime? = null): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/security/audit/login/last
     * Get recent login events
     * Returns the 20 most recent login events of the portal, newest first. The list includes successful sign-ins,  sign-outs, and failed attempts. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login  history and audit trail section is turned off. The call is read-only. In `actionText`, the call cuts every  inserted value to 50 characters. An empty list means the portal has recorded no login events. To filter by  user, action, or period, or to page through the history, use `GET api/2.0/security/audit/login/filter`.
     * Responses:
     *  - 200: The twenty most recent login events of the portal, newest first
     *  - 402: The login history and audit trail section is not enabled for this portal
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getLastLoginEvents Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-last-login-events/
     *
     *
     * @return [LoginEventArrayWrapper]
     */
    @GET("api/2.0/security/audit/login/last")
    suspend fun getLastLoginEvents(): Response<LoginEventArrayWrapper>

    /**
     * GET api/2.0/security/audit/login/filter
     * Get filtered login events
     * Returns the login events of the portal that match the query filters, newest first. You can filter by user,  login action, and period. An omitted filter matches everything. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. Without the audit option of the  pricing plan, the call ignores the filters. It then returns the 20 most recent events. In a cloud installation,  the call returns 402 if the login history and audit trail section is turned off. The call is read-only. It applies the filters first and the  page window of `startIndex` and `count` after them. So a full page means more matching events may exist, and  there is no total count. To get the values of `action`, use `GET api/2.0/security/audit/types`. The call  returns 400 for a parameter of the wrong type, a `count` out of range, or an invalid date.
     * Responses:
     *  - 200: Login events matching the filters, newest first, or the twenty most recent events when the portal has no audit option
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or `from` or `to` is not a date and time ending in `Z` or a UTC offset
     *  - 402: The login history and audit trail section is not enabled for this portal
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getLoginEventsByFilter Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-login-events-by-filter/
     *
     *
     * @param userId The user whose sign-in attempts are kept, given by portal user ID. Leave it at the empty GUID to keep the  events of every user. (optional)
     * @param action The sign-in action recorded, spelled as `GET api/2.0/security/audit/types` lists it under `actions` - a  successful login, a failed one, a logout. The default value keeps every action. (optional)
     * @param from The earliest moment an event may have been recorded at, read as a UTC instant. The `date` of the events that  come back is in the portal time zone instead, so the two do not line up on a portal that is not on UTC. (optional)
     * @param to The latest moment an event may have been recorded at, read as a UTC instant in the same way as `from`. (optional)
     * @param count How many events one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them. (optional)
     * @param startIndex How many events to skip before the page begins, counting from the newest. It is applied to the log before  the filters, so a page can hold fewer events than `count` while older matches still exist. (optional)
     * @return [LoginEventArrayWrapper]
     */
    @GET("api/2.0/security/audit/login/filter")
    suspend fun getLoginEventsByFilter(@Query("userId") userId: java.util.UUID? = null, @Query("action") action: MessageAction? = null, @Query("from") from: java.time.OffsetDateTime? = null, @Query("to") to: java.time.OffsetDateTime? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<LoginEventArrayWrapper>

    /**
     * GET api/2.0/security/audit/login/report
     * Get login history report status
     * Returns the state of the caller's login history report job. This is the call to poll after  `POST api/2.0/security/audit/login/report`. Repeat it until `isCompleted` is true. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In a  cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. The call is read-only and shows only the caller's own  job, never the report of another admin. The audit trail report has its own status call,  `GET api/2.0/security/audit/events/report`. An empty answer means the caller has no login history report job.  After a failed build, `error` holds the failure message. After a successful build, `resultFileId`,  `resultFileName`, and `resultFileUrl` describe the file. The portal saves the file in the caller's My  documents section. After the next report of this kind starts, the call no longer shows the finished job.
     * Responses:
     *  - 200: The state of the caller's login history report, or an empty answer when none is known
     *  - 402: The portal's pricing plan has no audit option, or the login history and audit trail section is not enabled
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getLoginHistoryReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-login-history-report/
     *
     *
     * @return [DocumentBuilderTaskWrapper]
     */
    @GET("api/2.0/security/audit/login/report")
    suspend fun getLoginHistoryReport(): Response<DocumentBuilderTaskWrapper>

    /**
     * DELETE api/2.0/security/audit/login/report
     * Terminate login history report
     * Cancels the caller's login history report job and removes it from the queue. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. In a cloud installation,  the call returns 402 if the pricing plan has no audit option. It also returns 402 if the login history and  audit trail section is turned off. The call queues the cancellation for the service that builds reports. So a  200 response means that the service got the request, not that the job has stopped. To check, repeat  `GET api/2.0/security/audit/login/report` until it returns an empty answer. The call affects only the caller's  own login history report. To cancel the audit trail report, use `DELETE api/2.0/security/audit/events/report`.  You can repeat the call, and a call with no running job is not an error. A job cancelled before it saved the  file leaves nothing in My documents. To build the report again, use  `POST api/2.0/security/audit/login/report`.
     * Responses:
     *  - 200: The cancellation of the caller's login history report has been accepted
     *  - 402: The portal's pricing plan has no audit option, or the login history and audit trail section is not enabled
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateLoginHistoryReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-login-history-report/
     *
     *
     * @return [Unit]
     */
    @DELETE("api/2.0/security/audit/login/report")
    suspend fun terminateLoginHistoryReport(): Response<Unit>

}
