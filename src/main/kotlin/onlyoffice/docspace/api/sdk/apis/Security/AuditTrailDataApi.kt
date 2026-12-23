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

import onlyoffice.docspace.api.sdk.models.ActionType
import onlyoffice.docspace.api.sdk.models.AuditEventArrayWrapper
import onlyoffice.docspace.api.sdk.models.AuditReportFormat
import onlyoffice.docspace.api.sdk.models.AuditTrailProductArrayWrapper
import onlyoffice.docspace.api.sdk.models.AuditTrailTypesWrapper
import onlyoffice.docspace.api.sdk.models.DocumentBuilderTaskWrapper
import onlyoffice.docspace.api.sdk.models.EntryType
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.LocationType
import onlyoffice.docspace.api.sdk.models.MessageAction
import onlyoffice.docspace.api.sdk.models.ProductType
import onlyoffice.docspace.api.sdk.models.TenantAuditSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.TenantAuditSettingsWrapper

interface AuditTrailDataApi {
    /**
     * POST api/2.0/security/audit/events/report
     * Start audit trail report
     * Starts a background job that builds an audit trail report of the portal, and returns the job state. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In  a cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. Without `from` and `to`, the report covers the audit trail  lifetime of `GET api/2.0/security/audit/settings/lifetime`, up to now. The  call moves an earlier `from` to the start of the lifetime and a future `to` to now. It ignores the other  filters of `GET api/2.0/security/audit/events/filter`. The call queues work. Repeat  `GET api/2.0/security/audit/events/report` until `isCompleted` is true. The portal saves the file in the  caller's My documents section. An XLSX report keeps at most 200,000 of the most recent events by default, and  fewer for long events. Its header says how many events it left out. A CSV report has every event of the  period. If a CSV file is too large for the editor, `resultFileUrl` downloads it instead of opening it. Each  caller has one job per report kind. While the job runs, a repeated call returns that job and starts no second  one. After the job ends, a repeated call builds a new file. To cancel the job, use  `DELETE api/2.0/security/audit/events/report`. The call returns 400 if the period ends before it starts or  lies entirely outside the lifetime.
     * Responses:
     *  - 200: The state of the queued job that builds the audit trail report
     *  - 400: A parameter has the wrong type, or the requested period ends before it starts or lies entirely outside the audit trail lifetime
     *  - 402: The portal's pricing plan has no audit option, or the login history and audit trail section is not enabled
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createAuditTrailReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-audit-trail-report/
     *
     *
     * @param format The format the report file is written in: a spreadsheet workbook, which is the default, or a comma-separated  text file. (optional)
     * @param from The earliest moment a reported event may have been recorded at, read as a UTC instant. (optional)
     * @param to The latest moment a reported event may have been recorded at, read as a UTC instant in the same way as `from`. (optional)
     * @return [DocumentBuilderTaskWrapper]
     */
    @POST("api/2.0/security/audit/events/report")
    suspend fun createAuditTrailReport(@Query("format") format: AuditReportFormat? = null, @Query("from") from: java.time.OffsetDateTime? = null, @Query("to") to: java.time.OffsetDateTime? = null): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/security/audit/events/filter
     * Get filtered audit events
     * Returns the audit events of the portal that match the query filters, newest first. You can filter by user,  module, action, action type, entry type, target, and period. An omitted filter matches everything. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  Without the audit option of the pricing plan, the call ignores the filters. It then returns the 20 most  recent events. In a cloud installation, the call returns 402 if the login history and audit trail section is turned  off. The call is read-only. To get the filter values, use `GET api/2.0/security/audit/types` and  `GET api/2.0/security/audit/mappers`. If `action` is set, the call matches only that action and ignores  `moduleType` and `actionType`. With `action`, the call matches `target` exactly. With `entryType`, it keeps  the events whose `target` contains the value. It ignores `entryType` without `target`, and `target` without  `action` or `entryType`. The call applies the filters first and the page  window after them. So a full page means more matching events may exist, and there is no total count. The audit  trail lifetime does not limit this call. Without `from`, it returns events back to the oldest one the portal  stores. The call returns 400 for a parameter of the wrong type, a `count` out of range, or an invalid date.
     * Responses:
     *  - 200: Audit events matching the filters, newest first, or the twenty most recent events when the portal has no audit option
     *  - 400: A parameter has the wrong type, the `count` is outside its allowed range, or `from` or `to` is not a date and time ending in `Z` or a UTC offset
     *  - 402: The login history and audit trail section is not enabled for this portal
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAuditEventsByFilter Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-events-by-filter/
     *
     *
     * @param userId The user who performed the action, given by portal user ID. Leave it at the empty GUID to keep the events of  every user. (optional)
     * @param moduleType The module the recorded action belongs to, spelled as `GET api/2.0/security/audit/types` lists it under  `moduleTypes`. `GET api/2.0/security/audit/mappers` shows which module records which action. The default  value keeps every module. (optional)
     * @param actionType The kind of change the action made, spelled as `GET api/2.0/security/audit/types` lists it under  `actionTypes`. The default value keeps every kind. (optional)
     * @param action The exact action recorded, spelled as the `messageAction` of `GET api/2.0/security/audit/mappers`. Naming  one narrows the answer to that single action and overrides `moduleType` and `actionType`, which stop  narrowing anything once it is set. (optional)
     * @param entryType The kind of object the action was performed on, spelled as `GET api/2.0/security/audit/types` lists it under  `entryTypes`. Pair it with `target` to filter by object without pinning a single action. (optional)
     * @param target The object the action was performed on, as the audit trail recorded it - a file name, a user account, a room  title. It is matched in full and exactly as stored, so it narrows the answer only when `action` or  `entryType` is set as well. (optional)
     * @param from The earliest moment an event may have been recorded at, read as a UTC instant. The `date` of the events that  come back is in the portal time zone instead, so the two do not line up on a portal that is not on UTC. (optional)
     * @param to The latest moment an event may have been recorded at, read as a UTC instant in the same way as `from`. (optional)
     * @param count How many events one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them; a full page means there may be further matches beyond it. (optional)
     * @param startIndex How many matching events to skip before the page begins, counting from the newest. Advance it by `count` to  walk backwards through the trail. (optional)
     * @return [AuditEventArrayWrapper]
     */
    @GET("api/2.0/security/audit/events/filter")
    suspend fun getAuditEventsByFilter(@Query("userId") userId: java.util.UUID? = null, @Query("moduleType") moduleType: LocationType? = null, @Query("actionType") actionType: ActionType? = null, @Query("action") action: MessageAction? = null, @Query("entryType") entryType: EntryType? = null, @Query("target") target: kotlin.String? = null, @Query("from") from: java.time.OffsetDateTime? = null, @Query("to") to: java.time.OffsetDateTime? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<AuditEventArrayWrapper>

    /**
     * GET api/2.0/security/audit/settings/lifetime
     * Get audit lifetime settings
     * Returns the lifetimes of the login history and the audit trail, in days. The portal deletes login events older  than the login history lifetime. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login history  and audit trail section is turned off. The call does not need the audit option of the pricing plan. The call  is read-only. The audit trail lifetime sets how far `GET api/2.0/security/audit/events/last` and the audit  trail report look back. The login history lifetime does the same for the login history report. The audit  trail lifetime deletes no events and does not limit `GET api/2.0/security/audit/events/filter`. The  installation decides how long it stores audit events. To change the lifetimes, use  `POST api/2.0/security/audit/settings/lifetime`.
     * Responses:
     *  - 200: The login history and audit trail lifetimes of the portal, in days
     *  - 402: The login history and audit trail section is not enabled for this portal
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAuditSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-settings/
     *
     *
     * @return [TenantAuditSettingsWrapper]
     */
    @GET("api/2.0/security/audit/settings/lifetime")
    suspend fun getAuditSettings(): Response<TenantAuditSettingsWrapper>

    /**
     * GET api/2.0/security/audit/mappers
     * Get audit trail mappers
     * Returns the audit actions as a tree of products, their modules, and the actions each module records. Pass  `productType` to keep one product, and `moduleType` to keep one module in each product. Omit both to get the  whole tree. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. The call needs neither the audit option of the pricing plan nor the login history and audit  trail section. The call is read-only. Each action has `messageAction`, the value of the `action` filter of  `GET api/2.0/security/audit/events/filter`. Its `actionType` and `entity` are the values of the `actionType`  and `entryType` filters there. If no product matches `productType`, the call returns an empty list, not an  error. If no module matches `moduleType`, the call returns the products with empty module lists. For flat  lists of the same names, use `GET api/2.0/security/audit/types`.
     * Responses:
     *  - 200: The products with their modules and the actions each module can record
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAuditTrailMappers Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-mappers/
     *
     *
     * @param productType The product to keep, spelled as `GET api/2.0/security/audit/types` lists it under `productTypes`. Omitting  it keeps every product; a value no product matches yields an empty list rather than an error. (optional)
     * @param moduleType The module to keep inside the products that survive `productType`, spelled as  `GET api/2.0/security/audit/types` lists it under `moduleTypes`. Omitting it keeps every module of those  products. (optional)
     * @return [AuditTrailProductArrayWrapper]
     */
    @GET("api/2.0/security/audit/mappers")
    suspend fun getAuditTrailMappers(@Query("productType") productType: ProductType? = null, @Query("moduleType") moduleType: LocationType? = null): Response<AuditTrailProductArrayWrapper>

    /**
     * GET api/2.0/security/audit/events/report
     * Get audit trail report status
     * Returns the state of the caller's audit trail report job. This is the call to poll after  `POST api/2.0/security/audit/events/report`. Repeat it until `isCompleted` is true. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In a  cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. The call is read-only and shows only the caller's own  job, never the report of another admin. The login history report has its own status call,  `GET api/2.0/security/audit/login/report`. An empty answer means the caller has no audit trail report job.  After a failed build, `error` holds the failure message. After a successful build, `resultFileId`,  `resultFileName`, and `resultFileUrl` describe the file. The portal saves the file in the caller's My  documents section. After the next report of this kind starts, the call no longer shows the finished job.
     * Responses:
     *  - 200: The state of the caller's audit trail report, or an empty answer when none is known
     *  - 402: The portal's pricing plan has no audit option, or the login history and audit trail section is not enabled
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAuditTrailReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-report/
     *
     *
     * @return [DocumentBuilderTaskWrapper]
     */
    @GET("api/2.0/security/audit/events/report")
    suspend fun getAuditTrailReport(): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/security/audit/types
     * Get audit trail types
     * Returns the names that the audit filters accept, as five flat lists. The lists are `actions`, `actionTypes`,  `productTypes`, `moduleTypes`, and `entryTypes`. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get 403. The call needs neither the audit option of the pricing  plan nor the login history and audit trail section. The call is read-only and takes no parameters. The names  change only with the portal version, so you can read them once and reuse them. Send them as the filter values  of `GET api/2.0/security/audit/events/filter` and `GET api/2.0/security/audit/login/filter`. To see which  module records which action, use `GET api/2.0/security/audit/mappers`.
     * Responses:
     *  - 200: The action, action type, product, module and entry type names accepted by the audit filters
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAuditTrailTypes Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-types/
     *
     *
     * @return [AuditTrailTypesWrapper]
     */
    @GET("api/2.0/security/audit/types")
    suspend fun getAuditTrailTypes(): Response<AuditTrailTypesWrapper>

    /**
     * GET api/2.0/security/audit/events/last
     * Get recent audit events
     * Returns the 20 most recent audit events of the portal, newest first. Audit events record what members created,  changed, deleted, shared, or set. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login  history and audit trail section is turned off. The call is read-only. It looks back  only as far as the audit trail lifetime of `GET api/2.0/security/audit/settings/lifetime`. In `actionText`,  the call cuts every inserted value to 50 characters. An empty list means the portal recorded no audit events  in that period. To filter by user, module, action, or period, use `GET api/2.0/security/audit/events/filter`.
     * Responses:
     *  - 200: The twenty most recent audit events of the portal, newest first
     *  - 402: The login history and audit trail section is not enabled for this portal
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getLastAuditEvents Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-last-audit-events/
     *
     *
     * @return [AuditEventArrayWrapper]
     */
    @GET("api/2.0/security/audit/events/last")
    suspend fun getLastAuditEvents(): Response<AuditEventArrayWrapper>

    /**
     * POST api/2.0/security/audit/settings/lifetime
     * Set audit lifetime settings
     * Sets the lifetimes of the login history and the audit trail, in days, and returns the stored values.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. In a cloud installation, the call returns 402 if the pricing plan has no audit option. It also  returns 402 if the login history and audit trail section is turned off. The call changes data and replaces  both values. So send both in `settings`, with the current value for the one that stays. To read the current  values, use `GET api/2.0/security/audit/settings/lifetime`. You can repeat the call with the same body. The  change takes effect immediately for `GET api/2.0/security/audit/events/last` and for both reports. A shorter  login history lifetime lets the daily cleanup permanently delete older login events. A shorter audit trail  lifetime deletes nothing. Older audit events stay in `GET api/2.0/security/audit/events/filter`. They return  to the recent events and the report when the lifetime grows. The call  returns 400 if the body has no `settings` or a lifetime is outside 1 to 180 days. It then saves neither value.
     * Responses:
     *  - 200: The login history and audit trail lifetimes as they were stored
     *  - 400: The request body cannot be read or has no `settings`, or a lifetime is outside the allowed range of 1 to 180 days
     *  - 402: The portal's pricing plan has no audit option, or the login history and audit trail section is not enabled
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setAuditSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-audit-settings/
     *
     *
     * @param tenantAuditSettingsRequestDto  (optional)
     * @return [TenantAuditSettingsWrapper]
     */
    @POST("api/2.0/security/audit/settings/lifetime")
    suspend fun setAuditSettings(@Body tenantAuditSettingsRequestDto: TenantAuditSettingsRequestDto? = null): Response<TenantAuditSettingsWrapper>

    /**
     * DELETE api/2.0/security/audit/events/report
     * Terminate audit trail report
     * Cancels the caller's audit trail report job and removes it from the queue. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. In a cloud installation,  the call returns 402 if the pricing plan has no audit option. It also returns 402 if the login history and  audit trail section is turned off. The call queues the cancellation for the service that builds reports. So a  200 response means that the service got the request, not that the job has stopped. To check, repeat  `GET api/2.0/security/audit/events/report` until it returns an empty answer. The call affects only the  caller's own audit trail report. To cancel the login history report, use  `DELETE api/2.0/security/audit/login/report`. You can repeat the call, and a call with no running job is not  an error. A job cancelled before it saved the file leaves nothing in My documents. To build the report again,  use `POST api/2.0/security/audit/events/report`.
     * Responses:
     *  - 200: The cancellation of the caller's audit trail report has been accepted
     *  - 402: The portal's pricing plan has no audit option, or the login history and audit trail section is not enabled
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateAuditTrailReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-audit-trail-report/
     *
     *
     * @return [Unit]
     */
    @DELETE("api/2.0/security/audit/events/report")
    suspend fun terminateAuditTrailReport(): Response<Unit>

}
