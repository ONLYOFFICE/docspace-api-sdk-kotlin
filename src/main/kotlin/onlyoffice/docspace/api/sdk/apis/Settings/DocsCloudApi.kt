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


package onlyoffice.docspace.api.sdk.apis.Settings

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.DocsCloudConfigRequestDto
import onlyoffice.docspace.api.sdk.models.DocsCloudConfigWrapper
import onlyoffice.docspace.api.sdk.models.DocsCloudDevPackRequestDto
import onlyoffice.docspace.api.sdk.models.DocsCloudQuotaWrapper
import onlyoffice.docspace.api.sdk.models.DocsCloudTenantInfoWrapper
import onlyoffice.docspace.api.sdk.models.DocsCloudTenantWrapper
import onlyoffice.docspace.api.sdk.models.DocsCloudUsageWrapper
import onlyoffice.docspace.api.sdk.models.DocumentBuilderTaskWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.PaymentCalculationWrapper

interface DocsCloudApi {
    /**
     * POST api/2.0/settings/docscloud/calculatedevpack
     * Calculate the Docs Connect Dev Pack switch cost
     * Calculates the price of switching the portal from Docs Connect to Docs Connect Dev Pack for `quantity` users.  The call changes nothing and charges nothing. To check the subscriptions and the tariff state first, use  `GET api/2.0/portal/tariff`. Requires a DocSpace admin. Other callers get 403. The call is read-only, so you  can try several values of `quantity` before the switch. An empty result means that the billing service cannot  price the switch. In that case, do not start the switch. To switch, use  `POST api/2.0/settings/docscloud/switchtodevpack` with the same `quantity`. It needs no value from this  response. To price a new number of users for an existing subscription, use  `PUT api/2.0/portal/payment/calculatewallet`. The call returns 400 if the body cannot be read, or the portal  has no active Docs Connect subscription. It also returns 400 if the portal already has Docs Connect Dev Pack,  or `quantity` is below its minimum. It returns 402 if the tariff is restricted, as `restricted` of  `GET api/2.0/portal/tariff` shows. It returns 403 if the billing service is not configured. It returns 404  for a portal without a billing customer, or an installation without these wallet products.
     * Responses:
     *  - 200: The cost of switching to Docs Connect Dev Pack for the requested quantity, or an empty result if the billing service could not price it
     *  - 400: The request body cannot be read, the quantity is below the allowed minimum, the portal has no active Docs Connect subscription, or it already has a Docs Connect Dev Pack subscription
     *  - 402: The portal tariff is restricted, so the switch cannot be priced
     *  - 403: The caller is not a DocSpace administrator, or the billing service is not configured
     *  - 404: The portal is not registered as a billing customer, or the Docs Connect and Docs Connect Dev Pack wallet products are not configured on this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for calculateDevPack Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/calculate-dev-pack/
     *
     *
     * @param docsCloudDevPackRequestDto  (optional)
     * @return [PaymentCalculationWrapper]
     */
    @POST("api/2.0/settings/docscloud/calculatedevpack")
    suspend fun calculateDevPack(@Body docsCloudDevPackRequestDto: DocsCloudDevPackRequestDto? = null): Response<PaymentCalculationWrapper>

    /**
     * POST api/2.0/settings/docscloud/tenant/quota/report
     * Start the Docs Connect quota report
     * Starts a background job that saves the Docs Connect user quota of the current portal as an xlsx file. The  portal saves the file in the My documents folder of the caller. The report lists the editors and viewers with  the type and expiration date of each. It also sums up the internal, external, and remaining users against the  license limits. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call does not check for a Docs Connect tenant. Without one, the job fails and puts  the reason in `error`. The call queues work. Repeat `GET api/2.0/settings/docscloud/tenant/quota/report` until  `isCompleted` is true. Then take the file from `resultFileId` or `resultFileUrl`. To cancel a running job, use  `DELETE api/2.0/settings/docscloud/tenant/quota/report`. Each caller has one report job at a time. While it  runs, a repeated call returns that job and starts no second one. After the job ends, a repeated call builds a  new report and saves another file. A new job comes back with `percentage` 0, not the report. The report shows  the quota at the moment of the build, and its file name has the build date. To read the same data as JSON, use  `GET api/2.0/settings/docscloud/tenant/quota`.
     * Responses:
     *  - 200: The initial state of the queued report generation job, with zero progress and an uncompleted status
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createTenantQuotaReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-tenant-quota-report/
     *
     *
     * @return [DocumentBuilderTaskWrapper]
     */
    @POST("api/2.0/settings/docscloud/tenant/quota/report")
    suspend fun createTenantQuotaReport(): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/settings/docscloud/tenant
     * Get the Docs Connect tenant
     * Returns the Docs Connect tenant of the current portal. It describes the Docs Connect server assigned to the  portal. It also gives the subscription end date and the payment. A tenant exists only after a Docs Connect  trial from `POST api/2.0/settings/docscloud/trial` or a Docs Connect purchase. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The  portal caches the tenant for an hour, and the absence of a tenant for a minute. So after a subscription change,  pass `refresh=true` to read the current state from Docs Connect. The `address` field is the full address of  the server. The dates in the result are in UTC. An empty result means that the portal has no Docs Connect  tenant yet. This is a normal state, not an error. So use this call to check if Docs Connect is active. To read  the license, the configuration, the user quota, or the usage, use `GET api/2.0/settings/docscloud/tenant/info`,  `GET api/2.0/settings/docscloud/tenant/config`, `GET api/2.0/settings/docscloud/tenant/quota`, or  `GET api/2.0/settings/docscloud/tenant/usage`. Each of them returns 400 while the portal has no tenant.
     * Responses:
     *  - 200: The Docs Connect tenant of the portal, or an empty result if no Docs Connect tenant is assigned to it
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenant Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant/
     *
     *
     * @param refresh Pass `true` to skip the cached copy and request the tenant from Docs Connect again, replacing the cached one; with the default `false` the answer may be up to an hour old, or up to a minute old while the portal has no tenant. (optional, default to false)
     * @return [DocsCloudTenantWrapper]
     */
    @GET("api/2.0/settings/docscloud/tenant")
    suspend fun getTenant(@Query("refresh") refresh: kotlin.Boolean? = false): Response<DocsCloudTenantWrapper>

    /**
     * GET api/2.0/settings/docscloud/tenant/config
     * Get the Docs Connect tenant configuration
     * Returns the configuration of the Docs Connect tenant of the current portal. It includes the tenant name, the  security secret and header, the server file size limit, and anonymous access. It also includes the WOPI switch  and the IP filter rules. The portal needs a Docs Connect tenant from `POST api/2.0/settings/docscloud/trial`  or a Docs Connect purchase. Without one, the call returns 400, and `GET api/2.0/settings/docscloud/tenant`  returns an empty result. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call is read-only. The portal caches the answer for an hour. To read  the current state from Docs Connect, pass `refresh=true`. An update with  `PUT api/2.0/settings/docscloud/tenant/config` clears the cached copy, so the next read needs no refresh. The  `security.secret` field is a credential, so treat the response as sensitive. An empty or missing  `ipFilter.rules` means that no address is restricted. To read the license, the server address, the users  counted, or the usage, use `GET api/2.0/settings/docscloud/tenant/info`, `GET api/2.0/settings/docscloud/tenant`,  `GET api/2.0/settings/docscloud/tenant/quota`, or `GET api/2.0/settings/docscloud/tenant/usage`.
     * Responses:
     *  - 200: The configuration of the Docs Connect tenant of the portal, with its security, server, WOPI and IP filter settings
     *  - 400: The portal has no activated Docs Connect tenant, so there is no configuration to return
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantConfig Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-config/
     *
     *
     * @param refresh Pass `true` to skip the cached copy and request the configuration from Docs Connect again, replacing the cached one; with the default `false` the answer may be up to an hour old. (optional, default to false)
     * @return [DocsCloudConfigWrapper]
     */
    @GET("api/2.0/settings/docscloud/tenant/config")
    suspend fun getTenantConfig(@Query("refresh") refresh: kotlin.Boolean? = false): Response<DocsCloudConfigWrapper>

    /**
     * GET api/2.0/settings/docscloud/tenant/info
     * Get the Docs Connect tenant information
     * Returns the Docs Connect license of the current portal, its server, and the user limits of the license. It  also returns the editor and viewer usage of the current period. The portal needs a Docs Connect tenant from  `POST api/2.0/settings/docscloud/trial` or a Docs Connect purchase. Without one, the call returns 400, and  `GET api/2.0/settings/docscloud/tenant` returns an empty result. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The portal  caches the answer for a minute. So after a subscription change, pass  `refresh=true` to read the current state from Docs Connect. If the portal has a paid Docs Connect or Docs  Connect Dev Pack subscription, `license.trial` is `false`. This holds even when the license itself is a trial.  The dates in the result are in UTC. For one total of active users without the split by role, use  `GET api/2.0/settings/docscloud/tenant/usage`. To read the configuration, the users counted, or the server  address, use `GET api/2.0/settings/docscloud/tenant/config`, `GET api/2.0/settings/docscloud/tenant/quota`,  or `GET api/2.0/settings/docscloud/tenant`.
     * Responses:
     *  - 200: The Docs Connect license and server information of the portal, with the user limits of the license and the usage statistics for the current period
     *  - 400: The portal has no activated Docs Connect tenant, so there is no license information to return
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-info/
     *
     *
     * @param refresh Pass `true` to skip the cached copy and request the license, server and usage information from Docs Connect again, replacing the cached one; with the default `false` the answer may be up to a minute old. (optional, default to false)
     * @return [DocsCloudTenantInfoWrapper]
     */
    @GET("api/2.0/settings/docscloud/tenant/info")
    suspend fun getTenantInfo(@Query("refresh") refresh: kotlin.Boolean? = false): Response<DocsCloudTenantInfoWrapper>

    /**
     * GET api/2.0/settings/docscloud/tenant/quota
     * Get the Docs Connect tenant quota
     * Returns the Docs Connect user quota of the current portal. It lists the users who count as Docs Connect editors  and as viewers, and when each entry expires. The portal needs a Docs Connect tenant from  `POST api/2.0/settings/docscloud/trial` or a Docs Connect purchase. Without one, the call returns 400, and  `GET api/2.0/settings/docscloud/tenant` returns an empty result. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only, and the portal  caches the answer for a minute. To read the current state from Docs Connect, pass `refresh=true`. The `users`  list holds the editors, and `usersView` holds the viewers, in no particular order. For a portal member,  `userId` is the DocSpace user ID. For anyone else, it is an ID of Docs Connect. The `expire` value is a UTC  date and time as a string. Empty lists mean that no user is counted yet. For the license limits and the totals  by role, use `GET api/2.0/settings/docscloud/tenant/info`. For one total of active users, use  `GET api/2.0/settings/docscloud/tenant/usage`. To get the same lists as an xlsx file, use  `POST api/2.0/settings/docscloud/tenant/quota/report`.
     * Responses:
     *  - 200: The editor and viewer users of the Docs Connect tenant of the portal, with the expiration date of each entry
     *  - 400: The portal has no activated Docs Connect tenant, so there is no user quota to return
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantQuota Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-quota/
     *
     *
     * @param refresh Pass `true` to skip the cached copy and request the user quota from Docs Connect again, replacing the cached one; with the default `false` the answer may be up to a minute old. (optional, default to false)
     * @return [DocsCloudQuotaWrapper]
     */
    @GET("api/2.0/settings/docscloud/tenant/quota")
    suspend fun getTenantQuota(@Query("refresh") refresh: kotlin.Boolean? = false): Response<DocsCloudQuotaWrapper>

    /**
     * GET api/2.0/settings/docscloud/tenant/quota/report
     * Get the Docs Connect quota report status
     * Returns the state of the Docs Connect user quota report that the caller started with  `POST api/2.0/settings/docscloud/tenant/quota/report`. It shows only the caller's own job, never a report of  another admin. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call is read-only. This is the call to poll. Repeat it until `isCompleted` is true.  The job also completes on failure, so then check `error`. It is empty if the report was built, and holds the  failure message otherwise. The report file also stays in the My documents folder of the caller. An empty  result means that the caller has no job. Either none was started, it was cancelled, or the portal deleted its  state. The portal keeps the state of a finished job for a day, and a new report deletes it. This is a normal  state, not an error. To cancel a report, use `DELETE api/2.0/settings/docscloud/tenant/quota/report`.
     * Responses:
     *  - 200: The state of the Docs Connect quota report job of the caller, or an empty result if there is no such job
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantQuotaReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-quota-report/
     *
     *
     * @return [DocumentBuilderTaskWrapper]
     */
    @GET("api/2.0/settings/docscloud/tenant/quota/report")
    suspend fun getTenantQuotaReport(): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/settings/docscloud/tenant/usage
     * Get the Docs Connect tenant usage
     * Returns the number of active Docs Connect users of the current portal in the current period. The `since` field  is the start of that period, in UTC. The portal needs a Docs Connect tenant from  `POST api/2.0/settings/docscloud/trial` or a Docs Connect purchase. Without one, the call returns 400, and  `GET api/2.0/settings/docscloud/tenant` returns an empty result. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The portal  caches the answer for a minute. To read the current state from Docs Connect, pass `refresh=true`. The  `activeCount` field is one total for the whole tenant, with no split by role and no limit. For the editor and  viewer split with the license limits, use `GET api/2.0/settings/docscloud/tenant/info`. To list the counted  users one by one, use `GET api/2.0/settings/docscloud/tenant/quota`.
     * Responses:
     *  - 200: The number of active Docs Connect users of the portal and the date the count starts from
     *  - 400: The portal has no activated Docs Connect tenant, so there is no usage information to return
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantUsage Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-usage/
     *
     *
     * @param refresh Pass `true` to skip the cached copy and request the usage statistics from Docs Connect again, replacing the cached one; with the default `false` the answer may be up to a minute old. (optional, default to false)
     * @return [DocsCloudUsageWrapper]
     */
    @GET("api/2.0/settings/docscloud/tenant/usage")
    suspend fun getTenantUsage(@Query("refresh") refresh: kotlin.Boolean? = false): Response<DocsCloudUsageWrapper>

    /**
     * POST api/2.0/settings/docscloud/trial
     * Start the Docs Connect trial
     * Starts the free Docs Connect trial for the current portal. If the trial is granted, the call adds the assigned  Docs Connect server to the Content Security Policy settings. To check the subscriptions and the tariff state  first, use `GET api/2.0/portal/tariff`. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. The call changes data, and a repeated call returns 400. It  returns `true` if the trial is granted. It also returns `true` if the portal cannot get the server from Docs  Connect. Then the Content Security Policy stays unchanged. To check that Docs Connect is active, use  `GET api/2.0/settings/docscloud/tenant`. The call returns `false` if the billing service declines the trial,  for example after an earlier trial. Then nothing changes. It also returns `false` if the billing service does  not answer, or the portal cannot read its answer. Then the trial may be granted. So check  `GET api/2.0/portal/tariff` with `refresh=true` before you call again. The call never buys a paid plan. To move  a paid Docs Connect subscription to Docs Connect Dev Pack, use `POST api/2.0/settings/docscloud/switchtodevpack`.  The call returns 400 if the portal already has a Docs Connect trial, Docs Connect, or Docs Connect Dev Pack. It  returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. It returns 403  if the billing service is not configured. If  the installation has no Docs Connect trial quota, the call returns 404. After a granted trial, the call returns  403 if the server address makes the Content Security Policy header too long. The trial then stays granted.
     * Responses:
     *  - 200: Boolean value: true if the trial subscription is activated, false if the billing service declines it or its answer could not be read
     *  - 400: The portal already has a Docs Connect trial, Docs Connect or Docs Connect Dev Pack subscription
     *  - 402: The portal tariff is restricted, so the trial cannot be started
     *  - 403: The caller has no portal-settings right, the billing service is not configured, or the trial was granted but the address of the assigned Docs Connect server would push the Content Security Policy header over its size limit
     *  - 404: The Docs Connect trial quota is not available on this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startDocsCloudTrial Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-docs-cloud-trial/
     *
     *
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/settings/docscloud/trial")
    suspend fun startDocsCloudTrial(): Response<BooleanWrapper>

    /**
     * POST api/2.0/settings/docscloud/switchtodevpack
     * Switch Docs Connect to Docs Connect Dev Pack
     * Switches the paid Docs Connect subscription of the current portal to Docs Connect Dev Pack for `quantity` users.  The call charges the price difference to the portal wallet and moves the license to the new product. To check  the subscriptions and the tariff state first, use `GET api/2.0/portal/tariff`. To get the price, use  `POST api/2.0/settings/docscloud/calculatedevpack` with the same `quantity`. Requires a DocSpace admin. Other  callers get 403. The call spends money, and a repeated call returns 400. Concurrent calls run one after  another, so the portal charges the wallet once. It returns `true` if the subscription is switched. It returns  `false` if the billing service declines the switch. Then the portal charges nothing and stays on Docs Connect.  It also returns `false` if the billing service does not answer, or the portal cannot read its answer. Then the  switch may be done. So check `GET api/2.0/portal/tariff` with `refresh=true` before you call again. To change  the number of users, or to return to Docs Connect at the next billing period, use  `PUT api/2.0/portal/payment/updatewallet`. The call returns 400 if the body cannot be read. It also returns 400  without an active Docs Connect subscription. It also returns 400 if the portal already has Docs Connect Dev Pack, or  `quantity` is below its minimum. It returns 402 if the tariff is restricted, as `restricted` of  `GET api/2.0/portal/tariff` shows. It returns 403 if the billing service is not configured. It returns 404  for a portal without a billing customer, or an installation without these wallet products.
     * Responses:
     *  - 200: Boolean value: true if the subscription is switched to Docs Connect Dev Pack, false if the billing service declines it
     *  - 400: The request body cannot be read, the quantity is below the allowed minimum, the portal has no active Docs Connect subscription, or it already has a Docs Connect Dev Pack subscription
     *  - 402: The portal tariff is restricted, so the subscription cannot be switched
     *  - 403: The caller is not a DocSpace administrator, or the billing service is not configured
     *  - 404: The portal is not registered as a billing customer, or the Docs Connect and Docs Connect Dev Pack wallet products are not configured on this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for switchToDevPack Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/switch-to-dev-pack/
     *
     *
     * @param docsCloudDevPackRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/settings/docscloud/switchtodevpack")
    suspend fun switchToDevPack(@Body docsCloudDevPackRequestDto: DocsCloudDevPackRequestDto? = null): Response<BooleanWrapper>

    /**
     * DELETE api/2.0/settings/docscloud/tenant/quota/report
     * Terminate the Docs Connect quota report
     * Cancels the Docs Connect user quota report of the caller and deletes its job. After this call, the caller can  start a new report with `POST api/2.0/settings/docscloud/tenant/quota/report`. The call affects only the  caller's own job, never a report of another admin. It succeeds even when the caller has no report job.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call queues the cancellation, and you can repeat it. A 200 response means that the request is  queued, not that the job has stopped. Repeat `GET api/2.0/settings/docscloud/tenant/quota/report` until it returns an  empty result. The response has no body. A report file that is already saved in the My documents folder of  the caller stays there. To delete it, use `DELETE api/2.0/files/file/{fileId}`.
     * Responses:
     *  - 200: The termination request has been queued for the report worker; the response has no body
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateTenantQuotaReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-tenant-quota-report/
     *
     *
     * @return [Unit]
     */
    @DELETE("api/2.0/settings/docscloud/tenant/quota/report")
    suspend fun terminateTenantQuotaReport(): Response<Unit>

    /**
     * PUT api/2.0/settings/docscloud/tenant/config
     * Update the Docs Connect tenant configuration
     * Replaces the configuration of the Docs Connect tenant of the current portal. It returns the configuration as  Docs Connect stored it. The portal needs a Docs Connect tenant from `POST api/2.0/settings/docscloud/trial` or  a Docs Connect purchase. Without one, the call returns 400, and `GET api/2.0/settings/docscloud/tenant`  returns an empty result. First read the current values with `GET api/2.0/settings/docscloud/tenant/config`.  Then send back whole sections: `security`, `server`, `wopi`, and `ipFilter`. Sections you leave out do not  reach Docs Connect. In a section you send, an unset field becomes `0`, `false`, or empty. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  changes data, and you can repeat it with the same body. The next read returns the new values without  `refresh=true`. The call changes only these settings, never the subscription, the user quota, or the license.  It returns 400 if the body cannot be read, a text is too long, or `server.fileSizeLimit` is out of range. In  that case, nothing reaches Docs Connect.
     * Responses:
     *  - 200: The configuration of the Docs Connect tenant as Docs Connect stored it after the update
     *  - 400: The request body cannot be read, a text field is longer than 255 characters, the file size limit is outside 0-209715200 bytes, or the portal has no activated Docs Connect tenant
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateTenantConfig Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tenant-config/
     *
     *
     * @param docsCloudConfigRequestDto  (optional)
     * @return [DocsCloudConfigWrapper]
     */
    @PUT("api/2.0/settings/docscloud/tenant/config")
    suspend fun updateTenantConfig(@Body docsCloudConfigRequestDto: DocsCloudConfigRequestDto? = null): Response<DocsCloudConfigWrapper>

}
