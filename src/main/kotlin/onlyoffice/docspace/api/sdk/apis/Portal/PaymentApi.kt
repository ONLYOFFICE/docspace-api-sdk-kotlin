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


package onlyoffice.docspace.api.sdk.apis.Portal

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ActiveServiceArrayWrapper
import onlyoffice.docspace.api.sdk.models.AiPricesWrapper
import onlyoffice.docspace.api.sdk.models.ApplyPromoCodeRequestDto
import onlyoffice.docspace.api.sdk.models.BalanceWrapper
import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.ChangeWalletServiceStateRequestDto
import onlyoffice.docspace.api.sdk.models.CreateServiceLimitRequestDto
import onlyoffice.docspace.api.sdk.models.CurrenciesArrayWrapper
import onlyoffice.docspace.api.sdk.models.CustomerInfoWrapper
import onlyoffice.docspace.api.sdk.models.CustomerMonthlyUsageArrayWrapper
import onlyoffice.docspace.api.sdk.models.CustomerMonthlyUsageReportRequestDto
import onlyoffice.docspace.api.sdk.models.CustomerOperationsReportRequestDto
import onlyoffice.docspace.api.sdk.models.CustomerServiceUsageReportRequestDto
import onlyoffice.docspace.api.sdk.models.CustomerServiceUsageReportWrapper
import onlyoffice.docspace.api.sdk.models.DepositInitiator
import onlyoffice.docspace.api.sdk.models.DepositReportWrapper
import onlyoffice.docspace.api.sdk.models.DocumentBuilderTaskWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.GetPortalPrices200Response
import onlyoffice.docspace.api.sdk.models.GoodwillBalanceWrapper
import onlyoffice.docspace.api.sdk.models.Int32Wrapper
import onlyoffice.docspace.api.sdk.models.OpenDepositWrapper
import onlyoffice.docspace.api.sdk.models.OperationOrderType
import onlyoffice.docspace.api.sdk.models.OperationStatus
import onlyoffice.docspace.api.sdk.models.OperationType
import onlyoffice.docspace.api.sdk.models.PaymentCalculationWrapper
import onlyoffice.docspace.api.sdk.models.PaymentUrlRequestDto
import onlyoffice.docspace.api.sdk.models.PromoCodeWrapper
import onlyoffice.docspace.api.sdk.models.QuantityRequestDto
import onlyoffice.docspace.api.sdk.models.QuotaArrayWrapper
import onlyoffice.docspace.api.sdk.models.QuotaWrapper
import onlyoffice.docspace.api.sdk.models.ReportWrapper
import onlyoffice.docspace.api.sdk.models.RestrictedAiModelsWrapper
import onlyoffice.docspace.api.sdk.models.SalesRequestDto
import onlyoffice.docspace.api.sdk.models.ServiceLimitOrderBy
import onlyoffice.docspace.api.sdk.models.ServiceLimitReportWrapper
import onlyoffice.docspace.api.sdk.models.ServiceLimitWrapper
import onlyoffice.docspace.api.sdk.models.ServicePriceArrayWrapper
import onlyoffice.docspace.api.sdk.models.SetParticipantServiceLimitsRequestDto
import onlyoffice.docspace.api.sdk.models.SetRestrictedAiModelsRequestDto
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.SubscriptionBalanceWrapper
import onlyoffice.docspace.api.sdk.models.TenantWalletService
import onlyoffice.docspace.api.sdk.models.TenantWalletServiceSettingsWrapper
import onlyoffice.docspace.api.sdk.models.TenantWalletSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.TenantWalletSettingsWrapper
import onlyoffice.docspace.api.sdk.models.TopUpDepositRequestDto
import onlyoffice.docspace.api.sdk.models.UpdateServiceLimitRequestDto
import onlyoffice.docspace.api.sdk.models.WalletQuantityRequestDto
import onlyoffice.docspace.api.sdk.models.WalletServiceArrayWrapper
import onlyoffice.docspace.api.sdk.models.WalletServiceWrapper

interface PaymentApi {
    /**
     * POST api/2.0/portal/payment/promocode
     * Redeem a promo code
     * Redeems a promo code for the portal and credits its bonus money to the bonus balance. Requires the payer of the  portal, whatever the payer's role. The payer is the portal user whose email is the email of the billing customer.  Other callers get 403, including the owner and DocSpace admins who do not pay. The call also returns 403 if the  installation has no billing service. The call returns 404 if billing does not know the portal as a customer or  does not answer. The billing customer needs a payment method set that has not expired.  Without one, the call returns 402 with the message `payment_method_required`. To attach one, use `GET  api/2.0/portal/payment/checkoutsetupurl`. The call changes data. A repeated call returns 400 if the billing  service does not accept the same code twice. If the billing service refuses the code, the call returns 400 and  credits nothing. The error message is then the billing reason code, such as `promo_not_found` or `promo_expired`.  The call removes spaces around `promoCode`, then returns 400 if it is empty or too long. The answer says whether  the bonus is credited already (`status` Completed) or later (Pending). To see the bonus, use `GET  api/2.0/portal/payment/customer/goodwill`. A pending bonus appears there later. If the billing service cannot be  reached or fails while it redeems the code, the call returns 402. After 402 or another server error, the bonus  may be credited all the same. So read the bonus balance before you try the same code again. By default, the limit  is 10 calls a minute per user. More calls return 429.
     * Responses:
     *  - 200: Whether the bonus is credited already or later, with its amount, currency and expiry
     *  - 400: The request body cannot be read or has no `promoCode`, `promoCode` is empty or longer than 100 characters, or the billing service refused the code; the message is its reason code, such as `promo_not_found`
     *  - 402: The billing customer has no payment method set or it has expired (`payment_method_required`), or the billing service could not be reached, failed, or does not know this portal while it redeems the code
     *  - 403: The caller is not the payer of this portal, or the portal has no billing service configured
     *  - 404: This portal has no billing customer, or the billing service did not answer when the customer was read
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for applyPromoCode Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/apply-promo-code/
     *
     *
     * @param applyPromoCodeRequestDto  (optional)
     * @return [PromoCodeWrapper]
     */
    @POST("api/2.0/portal/payment/promocode")
    suspend fun applyPromoCode(@Body applyPromoCodeRequestDto: ApplyPromoCodeRequestDto? = null): Response<PromoCodeWrapper>

    /**
     * PUT api/2.0/portal/payment/calculatewallet
     * Calculate the wallet payment amount
     * Returns the price of a wallet service purchase without making it. Use it to show the amount before the user  confirms the purchase. The call returns 400 if `productQuantityType` is not `Add` or the quantity is not above  zero. It also returns 400 if the product is not a wallet service. The call returns 404 without a billing  customer. The call needs a wallet sub-account or a bonus in the accounting currency. A bonus counts only until it  ends. Without either, the call returns 404. If the bonus cannot be read, the call goes on. If the wallet  balance cannot be read, the call returns 404, also for up to 10 minutes after that. Requires a DocSpace  admin. Other callers get 403. The call also returns 403 if the installation has no billing service. The call is read-only and buys  nothing, so you can repeat it. To make the purchase, use `PUT api/2.0/portal/payment/updatewallet`. The price  is for the moment of the call and is not reserved. So it can change before the purchase. If the billing  service fails, the call returns 200 with an empty body.
     * Responses:
     *  - 200: The amount the purchase would cost, its currency and the quantity it was calculated for, or an empty body when the billing service failed
     *  - 400: The request body cannot be read or has no `quantity`, `quantity` does not hold exactly one product, the quantity type is not `Add`, the quantity is not greater than zero, or the product is not a wallet service
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer, the wallet balance cannot be read, or the portal is known to have neither a wallet sub-account nor a bonus that has not ended in the accounting currency
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for calculateWalletPayment Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/calculate-wallet-payment/
     *
     *
     * @param walletQuantityRequestDto  (optional)
     * @return [PaymentCalculationWrapper]
     */
    @PUT("api/2.0/portal/payment/calculatewallet")
    suspend fun calculateWalletPayment(@Body walletQuantityRequestDto: WalletQuantityRequestDto? = null): Response<PaymentCalculationWrapper>

    /**
     * POST api/2.0/portal/payment/servicestate
     * Switch a wallet service
     * Turns one wallet service on or off for the portal. If the portal has no billing customer, the call  returns 404. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no  billing service. AI tools must be on before you turn on AI search. If it is not, the call returns 403. Turning  off AI tools also turns off AI search. If AI is turned off for the portal, turning on an AI service  returns 403. The call changes data, and you can repeat it with the same body. The call returns all wallet services  that are on after the change. If `service` is not a wallet service, the call returns 400. Turning a service on  does not buy it. To buy units, use `PUT api/2.0/portal/payment/updatewallet`.
     * Responses:
     *  - 200: The whole set of wallet services switched on for the portal after the change
     *  - 400: The request body cannot be read, including a `service` name that is not a wallet service
     *  - 403: The caller has no portal-settings right or is not a DocSpace administrator, the portal has no billing service configured, AI tools or AI search was switched on while AI is disabled for the portal, or AI search was switched on while AI tools is off
     *  - 404: This portal has no billing customer yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeTenantWalletServiceState Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-tenant-wallet-service-state/
     *
     *
     * @param changeWalletServiceStateRequestDto  (optional)
     * @return [TenantWalletServiceSettingsWrapper]
     */
    @POST("api/2.0/portal/payment/servicestate")
    suspend fun changeTenantWalletServiceState(@Body changeWalletServiceStateRequestDto: ChangeWalletServiceStateRequestDto? = null): Response<TenantWalletServiceSettingsWrapper>

    /**
     * POST api/2.0/portal/payment/customer/usage/monthly/report
     * Start the monthly usage report
     * Starts a job that builds the wallet spending per calendar month as an `xlsx` file. If the portal has no  billing customer, the call returns 404. Requires a DocSpace admin. Other callers get 403. The call also  returns 403 if the installation has no billing service. The call queues the job and returns it. The file is  not ready when the response arrives. The body takes only the period, `startDate` and `endDate`. An empty body  covers the time from the creation of the portal until now. The call cuts the months in the portal time zone,  as `GET api/2.0/portal/payment/customer/usage/monthly` does. Repeat  `GET api/2.0/portal/payment/customer/usage/monthly/report` until `isCompleted` is true. Then take the file  from `resultFileUrl` or `resultFileId`. The portal saves the file in the My documents section of the caller.  The file counts against the portal storage. Each user has one report of this kind at a time. While it runs, a  repeated call returns the running job. After `isCompleted` becomes true, a repeated call starts a new job that  builds a new file. To stop a running job, use `DELETE api/2.0/portal/payment/customer/usage/monthly/report`.  If the build fails, the job ends with `error` filled in. The body has no service filter. For a report per  service, use `POST api/2.0/portal/payment/customer/usage/report`.
     * Responses:
     *  - 200: The queued task, to be polled until `isCompleted` is true
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createCustomerMonthlyUsageReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-customer-monthly-usage-report/
     *
     *
     * @param customerMonthlyUsageReportRequestDto  (optional)
     * @return [DocumentBuilderTaskWrapper]
     */
    @POST("api/2.0/portal/payment/customer/usage/monthly/report")
    suspend fun createCustomerMonthlyUsageReport(@Body customerMonthlyUsageReportRequestDto: CustomerMonthlyUsageReportRequestDto? = null): Response<DocumentBuilderTaskWrapper>

    /**
     * POST api/2.0/portal/payment/customer/operationsreport
     * Start the operations report
     * Starts a job that builds the history of the wallet movements as an `xlsx` file. If the portal has no billing  customer, the call returns 404. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if  the installation has no billing service. The call queues the job and returns it. The file is not ready when  the response arrives. The body takes the filters of `GET api/2.0/portal/payment/customer/operations`. An empty  body covers the time from the creation of the portal until now. If `serviceName` has a name that the  installation does not sell, the call returns 404. The file marks the AI services paid with the portal's own  provider keys, `ai-tools-byok` and `ai-search-byok`, as BYOK. A file built with a name in `serviceName` has  the debit columns and no credit columns. Top-ups and bonus credits are not movements of a service. To see  them, build the file without `serviceName`. Repeat  `GET api/2.0/portal/payment/customer/operationsreport` until `isCompleted` is true. Then take the file from  `resultFileUrl` or `resultFileId`. The portal saves the file in the My documents section of the caller. The  file counts against the portal storage. Each user has one report of this kind at a time. While it runs, a  repeated call returns the running job. After `isCompleted` becomes true, a repeated call starts a new job that  builds a new file. To stop a running job, use `DELETE api/2.0/portal/payment/customer/operationsreport`. If the  build fails, the job ends with `error` filled in.
     * Responses:
     *  - 200: The queued task, to be polled until `isCompleted` is true
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer, or one of the names in `serviceName` is not a wallet service of this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createCustomerOperationsReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-customer-operations-report/
     *
     *
     * @param customerOperationsReportRequestDto  (optional)
     * @return [DocumentBuilderTaskWrapper]
     */
    @POST("api/2.0/portal/payment/customer/operationsreport")
    suspend fun createCustomerOperationsReport(@Body customerOperationsReportRequestDto: CustomerOperationsReportRequestDto? = null): Response<DocumentBuilderTaskWrapper>

    /**
     * POST api/2.0/portal/payment/customer/usage/report
     * Start the service usage report
     * Starts a job that builds the usage of the wallet services as an `xlsx` file. If the portal has no billing  customer, the call returns 404. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if  the installation has no billing service. The call queues the job and returns it. The file is not ready when  the response arrives. The body takes the filters of `GET api/2.0/portal/payment/customer/usage`, except  `mergeByok`. An empty body covers the time from the creation of the portal until now. If `serviceName` has a  name that the installation does not sell, the call returns 404. In the file, `ai-tools-byok` and  `ai-search-byok`, paid with the portal's own provider keys, stay separate totals marked BYOK. Repeat  `GET api/2.0/portal/payment/customer/usage/report` until `isCompleted` is true. Then take the file from  `resultFileUrl` or `resultFileId`. The portal saves the file in the My documents section of the caller. The  file counts against the portal storage. Each user has one report of this kind at a time. While it runs, a  repeated call returns the running job. After `isCompleted` becomes true, a repeated call starts a new job that  builds a new file. To stop a running job, use `DELETE api/2.0/portal/payment/customer/usage/report`. If the  build fails, the job ends with `error` filled in. This report does not affect the operations report. To get  the history of the movements, use `POST api/2.0/portal/payment/customer/operationsreport`.
     * Responses:
     *  - 200: The queued task, to be polled until `isCompleted` is true
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer, or one of the names in `serviceName` is not a wallet service of this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createCustomerServiceUsageReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-customer-service-usage-report/
     *
     *
     * @param customerServiceUsageReportRequestDto  (optional)
     * @return [DocumentBuilderTaskWrapper]
     */
    @POST("api/2.0/portal/payment/customer/usage/report")
    suspend fun createCustomerServiceUsageReport(@Body customerServiceUsageReportRequestDto: CustomerServiceUsageReportRequestDto? = null): Response<DocumentBuilderTaskWrapper>

    /**
     * POST api/2.0/portal/payment/servicelimit
     * Create a service limit
     * Creates a spending limit on the AI services, which are AI tools and AI search together. The `scope` field sets  whom the limit applies to. The scope `Total` is for the portal as a whole, and `Global` is for every user  separately. The scope `Custom` is for the user in `userId`. Only `Custom` takes `userId`, and other cases return  400. A personal limit applies to its user instead of the limit for every user. The AI services also check the  limit of the portal. If the portal has no billing customer, the call returns 404. Requires a DocSpace admin.  Other callers get 403. The call also returns 403 if the installation has no billing service. The call changes  data. The call returns 400 if neither `amountValue` nor `quantityValue` is set. With both, the AI services stop  when either is reached. The accounting service can also reject a threshold with 400. An example is a quantity  for services with different units. If the user does not exist, the call returns 404. A second limit of the same  scope or for the same user returns 409. So a repeated call returns 409. To change a limit, use `PUT  api/2.0/portal/payment/servicelimit`. The update call cannot change the scope, the user, or the period later.
     * Responses:
     *  - 200: The service limit as it was created
     *  - 400: `scope` is missing, neither `amountValue` nor `quantityValue` is given, `userId` is missing for the scope `Custom` or given for another scope, a value is outside its range, or the accounting service rejects a threshold, such as a quantity for services with different units
     *  - 403: The caller may not edit the portal settings or is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer, or the user does not exist
     *  - 409: A limit of this scope, or for this user, exists already
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createServiceLimit Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-service-limit/
     *
     *
     * @param createServiceLimitRequestDto  (optional)
     * @return [ServiceLimitWrapper]
     */
    @POST("api/2.0/portal/payment/servicelimit")
    suspend fun createServiceLimit(@Body createServiceLimitRequestDto: CreateServiceLimitRequestDto? = null): Response<ServiceLimitWrapper>

    /**
     * DELETE api/2.0/portal/payment/servicelimit/{id}
     * Delete a service limit
     * Deletes one spending limit on the AI services. This can be the limit of the portal, the limit for every user,  or a personal limit. If the portal has no billing customer, the call returns 404. Requires a DocSpace admin.  Other callers get 403. The call also returns 403 if the installation has no billing service. The call cannot  be undone. To keep the settings of a limit, turn it off with `PUT api/2.0/portal/payment/servicelimit`  instead. To get a deleted limit back, create a new one with `POST api/2.0/portal/payment/servicelimit`. After  a personal limit is deleted, the limit for every user applies to that user. The call returns 404 if the portal  has no AI service limit with this ID. A repeated call returns 404. The response has no body. If `id` is zero  or negative, the call returns 400.
     * Responses:
     *  - 200: The service limit has been deleted; the response carries no content
     *  - 400: The ID is zero or negative
     *  - 403: The caller may not edit the portal settings or is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer, or the portal has no limit on the AI services with this ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteServiceLimit Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-service-limit/
     *
     *
     * @param id The ID of the service limit, as returned in `id` by the operation that created it or by the reads of limits.
     * @return [Unit]
     */
    @DELETE("api/2.0/portal/payment/servicelimit/{id}")
    suspend fun deleteServiceLimit(@Path("id") id: kotlin.Int): Response<Unit>

    /**
     * PUT api/2.0/portal/payment/servicelimit/participants/disable
     * Disable the user service limits
     * Turns off every personal spending limit on the AI services. Each user then falls back to the limit for every  user, if it is set. The limit of the portal and the limit for every user do not change. If the portal has no  billing customer, the call returns 404. Requires a DocSpace admin. Other callers get 403. The call also  returns 403 if the installation has no billing service. The turned-off limits stop restricting their users  immediately. The portal keeps them, so you can turn each one back on with  `PUT api/2.0/portal/payment/servicelimit`. The call changes data, and a repeated call turns off nothing more.  The call returns the number of limits that it turned off, or 0 if none was in force. To turn off the limit of  one user, use `PUT api/2.0/portal/payment/servicelimit` with `enabled` set to false.
     * Responses:
     *  - 200: The number of personal limits that were switched off
     *  - 403: The caller may not edit the portal settings or is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for disableParticipantServiceLimits Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/disable-participant-service-limits/
     *
     *
     * @return [Int32Wrapper]
     */
    @PUT("api/2.0/portal/payment/servicelimit/participants/disable")
    suspend fun disableParticipantServiceLimits(): Response<Int32Wrapper>

    /**
     * GET api/2.0/portal/payment/accounting/prices/{serviceName}
     * Get the service prices from the accounting service
     * Returns the price list of one wallet service as the accounting service keeps it. Requires a DocSpace admin.  Other callers get 403. It also returns 403 if the installation has no billing or accounting service. The call  is read-only. By default, the list also has retired prices and prices that have not started yet. With  `active=true`, the list has only the prices in force now. A service without prices returns an empty list. The  amounts are in the currency of the service, which the records do not name. The installation caches the list  for all portals for up to an hour. So a change in the accounting service can take an hour to appear. To read  the current prices that the customer sees, use `GET api/2.0/portal/payment/quotas`. If `serviceName` is too  long, the call returns 400. If the accounting service knows no service with this name, the call returns 404. If  it does not answer or fails, the call returns 502.
     * Responses:
     *  - 200: The list of the service prices
     *  - 400: The `serviceName` is longer than 255 characters
     *  - 403: The caller is not a DocSpace administrator, or the billing and accounting services are not configured on the server
     *  - 404: The accounting service does not know a service named `serviceName`
     *  - 502: The accounting service did not answer or answered with a server error
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAccountingServicePrices Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounting-service-prices/
     *
     *
     * @param serviceName The service whose price list is read, named the way the billing catalogue names it, such as `ai-tools` or  `backup`. Take the value from the `serviceName` field of `GET api/2.0/portal/payment/walletservices`.
     * @param active Whether the answer is narrowed to the prices in force at the moment of the call. Leaving it false also  returns the retired and the not yet started ones, which is what pricing a movement recorded in the past  needs. (optional)
     * @return [ServicePriceArrayWrapper]
     */
    @GET("api/2.0/portal/payment/accounting/prices/{serviceName}")
    suspend fun getAccountingServicePrices(@Path("serviceName") serviceName: kotlin.String, @Query("active") active: kotlin.Boolean? = null): Response<ServicePriceArrayWrapper>

    /**
     * GET api/2.0/portal/payment/activeservices
     * Get the active wallet services
     * Returns the wallet services that run on the portal now. The list has the active add-ons of the plan and the  services that an admin turned on by hand. It also has the Docs Connect trial, which the wallet does not pay  for. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no  billing service. The portal does not need a billing customer. The call is read-only. A subscription service  can have its limit and its usage. For Docs Connect, these are the editor seats and the active editors. For  disk storage, these are the bought units and the used units. An item without a limit is a service whose usage  is not counted this way. The call returns 400 if the Docs Connect service does not know the active Docs  Connect subscription. To read all services that the portal can buy, use  `GET api/2.0/portal/payment/walletservices`. To turn a service on or off, use  `POST api/2.0/portal/payment/servicestate`.
     * Responses:
     *  - 200: The wallet services active on the portal, with their limits and usage where those are known
     *  - 400: The portal has an active Docs Connect subscription that the Docs Connect service does not know
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getActiveServices Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-active-services/
     *
     *
     * @return [ActiveServiceArrayWrapper]
     */
    @GET("api/2.0/portal/payment/activeservices")
    suspend fun getActiveServices(): Response<ActiveServiceArrayWrapper>

    /**
     * GET api/2.0/portal/payment/ai-prices
     * Get AI model prices
     * Returns the prices of the AI features that the portal pays for from its wallet. The list covers chat models,  embedding models, image models, and web search providers. Requires a DocSpace admin. Other callers get 403. It  also returns 403 if the installation has no billing service or no AI gateway. The call is read-only. Token  prices are per million tokens, and all prices are in the `currency` of the answer. Each entry has the model ID  that the AI operations take. The list does not show what the portal spent. To read the spending, use  `GET api/2.0/portal/payment/customer/usage`. To read the models that the portal bars, use  `GET api/2.0/portal/payment/ai-model/restrictions`. If the billing service has no customer for the portal or  does not answer, the call returns 402. If the AI gateway does not answer or fails, the call returns 502.
     * Responses:
     *  - 200: The prices of the chat, embedding and image models and of the web search providers, with the currency they are in
     *  - 402: The billing service reports no customer for the portal or fails to answer
     *  - 403: The caller is not a DocSpace administrator, or the installation has no billing service or no AI gateway configured
     *  - 502: The AI gateway did not answer or answered with a server error
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAiPrices Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-ai-prices/
     *
     *
     * @return [AiPricesWrapper]
     */
    @GET("api/2.0/portal/payment/ai-prices")
    suspend fun getAiPrices(): Response<AiPricesWrapper>

    /**
     * GET api/2.0/portal/payment/checkoutsetupurl
     * Get the checkout setup page URL
     * Returns the URL of the hosted page that attaches a payment method to the billing account of the portal. Use it  before a wallet top-up or an automatic top-up. Requires a DocSpace admin. Other callers get 403. The call also  returns 403 if the installation has no billing service. The payer is the portal user whose email is the email  of the billing customer. If the portal has a billing customer with an email, only the payer can call it. Other  admins get 403. If the portal already has a payment method, the call returns an empty result. The call is  read-only. The payment provider stores the payment method when the user completes the page. After this,  `GET api/2.0/portal/payment/customerinfo` reports the method as set. The URL carries the email of the caller  and the language of the request. It also carries a currency that the call picks from the IP address of the  caller. The page redirects to `successUrl` or `backUrl` when the user finishes or cancels. If `backUrl` or  `successUrl` is missing, invalid, or too long, the call returns 400. The page buys nothing. To buy a plan, use  `PUT api/2.0/portal/payment/url`.
     * Responses:
     *  - 200: The absolute URL of the payment method setup page, or an empty result when the portal already has a payment method
     *  - 400: `backUrl` or `successUrl` is missing, does not start with `http://`, `https://` or `ftp://`, or is longer than 255 characters
     *  - 403: The caller is not a DocSpace administrator or, once a billing customer exists, not its payer; or the portal has no billing service configured
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCheckoutSetupUrl Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-checkout-setup-url/
     *
     *
     * @param backUrl The absolute address the setup page sends the user back to when attaching a payment method is abandoned. It  has to be a well-formed URL and must be reachable by that user rather than by the portal.
     * @param successUrl The absolute address the setup page sends the user to once the payment provider has stored the payment  method. Reaching it means a method is now on file, which `GET api/2.0/portal/payment/customerinfo` confirms;  nothing has been charged.
     * @return [StringWrapper]
     */
    @GET("api/2.0/portal/payment/checkoutsetupurl")
    suspend fun getCheckoutSetupUrl(@Query("backUrl") backUrl: java.net.URI, @Query("successUrl") successUrl: java.net.URI): Response<StringWrapper>

    /**
     * GET api/2.0/portal/payment/customer/balance
     * Get the customer balance
     * Returns the money in the portal wallet as the accounting service has it. The answer has a sub-account with its  amount for each currency and the last credit movement. Requires a DocSpace admin. Other callers get 403. The  call also returns 403 if the installation has no billing service. If the portal has no billing customer, the  call returns an empty result. The call is read-only. The wallet services spend this balance, and `POST  api/2.0/portal/payment/deposit` adds to it. The bonus money is not in this balance: to read it, use `GET  api/2.0/portal/payment/customer/goodwill`. To list the movements, use `GET  api/2.0/portal/payment/customer/operations`. Each call reads the balance from the accounting service, so it is  current right after a top-up too. Only a failed read is cached. A read fails if the service cannot be reached,  answers with an error, or does not know the portal. Then the call returns an empty result for 10 minutes. Use  `refresh=true` to read it again immediately.
     * Responses:
     *  - 200: The wallet account with its sub-account per currency, or an empty result when the portal has no billing customer
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerBalance Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-balance/
     *
     *
     * @param refresh Whether the answer is fetched from the billing service instead of the portal cache. The cached copy is what a  start-up needs and costs nothing; asking for a fresh one makes a remote call, so use it right after a  purchase or a top-up and not on every read. (optional)
     * @return [BalanceWrapper]
     */
    @GET("api/2.0/portal/payment/customer/balance")
    suspend fun getCustomerBalance(@Query("refresh") refresh: kotlin.Boolean? = null): Response<BalanceWrapper>

    /**
     * GET api/2.0/portal/payment/customer/deposits
     * Get the wallet top-ups
     * Returns a page of the top-ups of the portal wallet. Requires a DocSpace admin. Other callers get 403. The call  also returns 403 if the installation has no billing service. The caller does not have to be the payer. The  call is read-only. The call returns an empty result if the portal has no billing customer or no wallet yet. The  result is also empty if the billing service did not answer when the customer was read. The  filters `status`, `initiator`, and `metadata` are optional. A top-up must match all of them and the period.  The call skips a `metadata` pair whose value is empty or blank. If nothing matches, `collection` is empty. By  default, `offset` is 0 and `limit` is 25. The answer repeats them next to `totalQuantity`, `totalPage`, and  `currentPage`. The call returns 400 if `offset` or `limit` is out of range. If the accounting service rejects  the request or does not answer, the call returns 402. If its answer cannot be read, the call returns 500. A later  retry may succeed. A top-up with `hasInvoice`  true has an invoice. To open it, use `GET api/2.0/portal/payment/customer/deposits/{id}/invoice`. To get the  full history with charges and refunds, use `GET api/2.0/portal/payment/customer/operations`.
     * Responses:
     *  - 200: A page of wallet top-ups with its paging information, or an empty result when the portal is not a billing customer, has no wallet at the accounting service yet, or the billing service did not answer when the customer was read
     *  - 400: `offset` is negative, `limit` is outside 1 to 100, or a parameter cannot be read, such as a `status` or an `initiator` that is not one of its values or a date that is not ISO 8601
     *  - 402: The accounting service rejected the request for the top-ups or did not answer
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 500: The answer of the accounting service could not be read
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerDeposits Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-deposits/
     *
     *
     * @param startDate The beginning of the period, inclusive, as an ISO 8601 timestamp. A value with neither `Z` nor an offset is  read in the portal time zone, not in the caller's; defaults to the portal creation date. (optional)
     * @param endDate The end of the period, inclusive, as an ISO 8601 timestamp. A value with neither `Z` nor an offset is read in  the portal time zone, not in the caller's; defaults to the moment the call is made. (optional)
     * @param status The outcome to keep. A top-up that is still being settled is reported as pending and may change later, while  the other outcomes are final; every outcome is reported when this is omitted. (optional)
     * @param initiator Who started the top-ups to keep: a portal user, or the portal itself, by the automatic top-up or to renew a  subscription. Top-ups of both kinds are reported when this is omitted. (optional)
     * @param metadata The metadata pairs a top-up must all carry to be reported, passed as `metadata[key]=value`. A top-up the portal  made on its own carries the key `details`. Its value is a display text that can change, so a filter by it may  stop matching. To find the portal's own top-ups, use `initiator`. An omitted map keeps every top-up. (optional)
     * @param offset The number of top-ups to skip before the first one returned, for walking through a long history page by page.  Counted after the filters are applied, and starts at 0 when omitted. (optional)
     * @param limit The maximum number of top-ups returned in one page. Defaults to 25 when omitted; the answer echoes the window  back next to `totalQuantity`, `totalPage` and `currentPage`, so the next `offset` can be computed without  counting the items. (optional)
     * @return [DepositReportWrapper]
     */
    @GET("api/2.0/portal/payment/customer/deposits")
    suspend fun getCustomerDeposits(@Query("startDate") startDate: java.time.OffsetDateTime? = null, @Query("endDate") endDate: java.time.OffsetDateTime? = null, @Query("status") status: OperationStatus? = null, @Query("initiator") initiator: DepositInitiator? = null, @Query("metadata") metadata: kotlin.collections.Map<kotlin.String, kotlin.String?>? = null, @Query("offset") offset: kotlin.Int? = null, @Query("limit") limit: kotlin.Int? = null): Response<DepositReportWrapper>

    /**
     * GET api/2.0/portal/payment/customer/goodwill
     * Get the bonus balance
     * Returns the bonus balance of the portal, which the accounting service keeps apart from the wallet. Requires a  DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no billing service. The  call is read-only. Each call reads the balance from the accounting service, so a new bonus shows up immediately.  The account part has a sub-account with its amount for each currency. That amount may still include a credit  that has ended, until the accounting service writes it off. A purchase counts only the rest of the credits in  `lots` that have not ended, up to that amount. If the portal has no billing customer, the  call returns an empty result. It also returns an empty result if the accounting service cannot be read. So treat  an empty result as nothing to show, not as zero. To read the money paid into the wallet, use `GET api/2.0/portal/payment/customer/balance`.
     * Responses:
     *  - 200: The bonus balance with its sub-account per currency and the bonus credits not spent in full, or an empty result when the portal has no billing customer or the accounting service could not be read
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerGoodwill Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-goodwill/
     *
     *
     * @return [GoodwillBalanceWrapper]
     */
    @GET("api/2.0/portal/payment/customer/goodwill")
    suspend fun getCustomerGoodwill(): Response<GoodwillBalanceWrapper>

    /**
     * GET api/2.0/portal/payment/customerinfo
     * Get the customer information
     * Returns the billing customer of the portal. It has the billing email, whether a payment method is stored, and  the payer. The payer is the portal user whose email is the billing email. Requires a DocSpace admin. Other  callers get 403. The call is read-only. The call returns an empty result if the installation has no billing  service. It also returns an empty result if the portal has no billing customer. If no portal user has the  billing email, `payer` is empty. Then nobody can call the operations that only the payer can call. By default,  the call reads the customer from the cache. With `refresh=true`, it reads the customer from the billing  provider. Use it right after a payment method is attached.
     * Responses:
     *  - 200: The billing customer with its payer, or an empty result when the portal has no customer or billing is not configured
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-info/
     *
     *
     * @param refresh Whether the answer is fetched from the billing service instead of the portal cache. The cached copy is what a  start-up needs and costs nothing; asking for a fresh one makes a remote call, so use it right after a  purchase or a top-up and not on every read. (optional)
     * @return [CustomerInfoWrapper]
     */
    @GET("api/2.0/portal/payment/customerinfo")
    suspend fun getCustomerInfo(@Query("refresh") refresh: kotlin.Boolean? = null): Response<CustomerInfoWrapper>

    /**
     * GET api/2.0/portal/payment/customer/usage/monthly
     * Get the customer monthly usage
     * Returns the spending of the portal wallet, added up per calendar month. Use it to draw a spending chart.  Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no billing  service. If the portal has no billing customer, the call returns an empty result. The call is read-only. The  call cuts the months in the portal time zone. Months without spending are not listed. To list the movements of  a month, use `GET api/2.0/portal/payment/customer/operations`. To get the same figures as a file, use  `POST api/2.0/portal/payment/customer/usage/monthly/report`.
     * Responses:
     *  - 200: One item per calendar month that had spending, or an empty result when the portal has no billing customer
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerMonthlyUsage Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-monthly-usage/
     *
     *
     * @param startDate The beginning of the reported period, inclusive. The months are cut in the portal time zone rather than in  UTC, so spending at the turn of a month falls where the portal sees it; defaults to the portal creation date. (optional)
     * @param endDate The end of the reported period, inclusive. Cut in the portal time zone in the same way as `startDate`, and  defaults to the moment the call is made. (optional)
     * @return [CustomerMonthlyUsageArrayWrapper]
     */
    @GET("api/2.0/portal/payment/customer/usage/monthly")
    suspend fun getCustomerMonthlyUsage(@Query("startDate") startDate: java.time.OffsetDateTime? = null, @Query("endDate") endDate: java.time.OffsetDateTime? = null): Response<CustomerMonthlyUsageArrayWrapper>

    /**
     * GET api/2.0/portal/payment/customer/usage/monthly/report
     * Get the monthly usage report status
     * Returns the state of the `xlsx` monthly usage report that the caller started with  `POST api/2.0/portal/payment/customer/usage/monthly/report`. This is the call to poll. Repeat it until  `isCompleted` is true. While the build runs, `percentage` shows its progress. When the file is ready,  `resultFileId`, `resultFileName`, and `resultFileUrl` point to it. The file is in the My documents section of  the caller. If the build fails, `error` is filled in. If the portal has no billing customer, the call  returns 404. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no  billing service. The call is read-only. It returns only the monthly usage report of the caller, not the  operations or service usage reports. An empty result means that the caller has no monthly usage report. Either  none was started, or the job was stopped or removed. Starting a new report removes the completed job. So read  the file link from the first answer with `isCompleted` true.
     * Responses:
     *  - 200: The state of this user's monthly usage report, or an empty result when there is none
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerMonthlyUsageReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-monthly-usage-report/
     *
     *
     * @return [DocumentBuilderTaskWrapper]
     */
    @GET("api/2.0/portal/payment/customer/usage/monthly/report")
    suspend fun getCustomerMonthlyUsageReport(): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/portal/payment/customer/operations
     * Get the wallet operations
     * Returns a page of the money movements of the portal wallet and its bonus balance. The movements are top-ups,  service charges, refunds, corrections, bonus credits, and bonus expirations. A movement keeps its whole amount  in `credit` or `debit`, and `sources` gives the part on the bonus. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the  installation has no billing service. If the portal has no billing customer, the call returns an empty result.  The call is read-only. All filters are optional. If `serviceName` has a name that the installation does not  sell, the call returns 404. If neither `credit` nor `debit` is set, the list has both directions. AI usage  paid with the portal's own provider keys has the service names `ai-tools-byok` and `ai-search-byok`. The  `serviceName` filter accepts them. Such a movement looks like its AI service, with `byok` set. By default,  `offset` is 0 and `limit` is 25. The answer repeats them next to `totalQuantity`, `totalPage`, and  `currentPage`. To get the same data as a file, use `POST api/2.0/portal/payment/customer/operationsreport`. To  get the totals per service, use `GET api/2.0/portal/payment/customer/usage`.
     * Responses:
     *  - 200: A page of wallet movements with its paging information, or an empty result when the portal has no billing customer
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: One of the names in `serviceName` is not a wallet service of this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerOperations Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-operations/
     *
     *
     * @param offset The number of movements to skip before the first one returned, for walking through a long history page by  page. Counted after the filters and the ordering are applied, and starts at 0 when omitted. (optional)
     * @param limit The maximum number of movements returned in one page. Defaults to 25 when omitted; the answer echoes the  window back next to `totalQuantity`, `totalPage` and `currentPage`, so the next `offset` can be computed  without counting the items. (optional)
     * @param serviceName The wallet services whose movements are kept, named the way the billing catalogue names them - `backup`,  `ai-tools`, `ai-search`, `disk-storage`, `docscloud`. Take the values from the `serviceName` field of  `GET api/2.0/portal/payment/walletservices`; the match ignores case, a name this installation does not sell  fails the call with 404, and an omitted list keeps every service. A bare string is accepted in place of an  array for backward compatibility. (optional)
     * @param startDate The beginning of the reported period, inclusive. Read in the portal time zone rather than in UTC, so a  movement at the edge of the period falls where the portal sees it; defaults to the portal creation date. (optional)
     * @param endDate The end of the reported period, inclusive. Read in the portal time zone rather than in UTC, and defaults to  the moment the call is made. (optional)
     * @param participantName The participant whose movements are kept - the account the accounting service records as the cause of a  movement. A movement caused by a portal user carries that user ID here, and one caused by the portal itself  carries the customer name; surrounding whitespace is trimmed, and an omitted value keeps every participant. (optional)
     * @param credit Whether movements that add money to the wallet - top-ups, bonus credits and corrections in the portal's  favour - are kept. Both directions are reported when neither this nor `debit` is given. (optional)
     * @param debit Whether movements that take money out of the wallet - the charges of the wallet services, expired bonuses and  refunds of wallet money to the customer - are kept. Both directions are reported when neither this nor  `credit` is given. (optional)
     * @param type The kind of movement to keep, which says what caused the money to move rather than how it ended. Every kind  is reported when it is omitted. (optional)
     * @param status The outcome to keep. A movement that is still being settled is reported as pending and may change later,  while the other outcomes are final; every outcome is reported when this is omitted. (optional)
     * @param orderBy The name of the field the movements are sorted by, spelled as the accounting service names it, such as  `StartDate` or `ServiceName`. Surrounding whitespace is trimmed, and the accounting service applies its own  ordering when this is omitted. (optional)
     * @param orderType The direction the field named in `orderBy` is sorted in. Newest or largest first is what the accounting  service does by default, so leaving this out sorts the same way as asking for descending explicitly. (optional)
     * @return [ReportWrapper]
     */
    @GET("api/2.0/portal/payment/customer/operations")
    suspend fun getCustomerOperations(@Query("offset") offset: kotlin.Int? = null, @Query("limit") limit: kotlin.Int? = null, @Query("serviceName") serviceName: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null, @Query("startDate") startDate: java.time.OffsetDateTime? = null, @Query("endDate") endDate: java.time.OffsetDateTime? = null, @Query("participantName") participantName: kotlin.String? = null, @Query("credit") credit: kotlin.Boolean? = null, @Query("debit") debit: kotlin.Boolean? = null, @Query("type") type: OperationType? = null, @Query("status") status: OperationStatus? = null, @Query("orderBy") orderBy: kotlin.String? = null, @Query("orderType") orderType: OperationOrderType? = null): Response<ReportWrapper>

    /**
     * GET api/2.0/portal/payment/customer/operationsreport
     * Get the operations report status
     * Returns the state of the `xlsx` operations report that the caller started with  `POST api/2.0/portal/payment/customer/operationsreport`. This is the call to poll. Repeat it until  `isCompleted` is true. While the build runs, `percentage` shows its progress. When the file is ready,  `resultFileId`, `resultFileName`, and `resultFileUrl` point to it. The file is in the My documents section of  the caller. If the build fails, `error` is filled in. If the portal has no billing customer, the call  returns 404. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no  billing service. The call is read-only. It returns only the operations report of the caller, not the service  usage or monthly usage reports. An empty result means that the caller has no operations report. Either none  was started, or the job was stopped or removed. Starting a new report removes the completed job. So read the  file link from the first answer with `isCompleted` true.
     * Responses:
     *  - 200: The state of this user's operations report, or an empty result when there is none
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerOperationsReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-operations-report/
     *
     *
     * @return [DocumentBuilderTaskWrapper]
     */
    @GET("api/2.0/portal/payment/customer/operationsreport")
    suspend fun getCustomerOperationsReport(): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/portal/payment/customer/usage
     * Get the customer service usage
     * Returns the consumption and the cost of each wallet service of the portal, added up per service. Requires a  DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no billing service.  If the portal has no billing customer, the call returns an empty result. The call is read-only. All filters  are optional. The call skips a `metadata` pair whose value is empty or blank. If `serviceName` has a name that  the installation does not sell, the call returns 404. The amounts use the unit of each service. For AI tools,  the unit is tokens, not AI credits. AI usage paid with the  portal's own provider keys has totals of its own, `ai-tools-byok` and `ai-search-byok`. They have the title of  their AI service and `byok` set, and `serviceName` accepts these names. With `mergeByok=true`, the call adds  them to the totals of their AI services. To list the charges behind the totals, use  `GET api/2.0/portal/payment/customer/operations`. To get the same figures as a file, use  `POST api/2.0/portal/payment/customer/usage/report`.
     * Responses:
     *  - 200: The usage and cost per wallet service with its paging information, or an empty result when the portal has no billing customer
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: One of the names in `serviceName` is not a wallet service of this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerServiceUsage Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-service-usage/
     *
     *
     * @param serviceName The wallet services whose consumption is added up, named the way the billing catalogue names them -  `backup`, `ai-tools`, `ai-search`, `disk-storage`, `docscloud`. Take the values from the `serviceName` field  of `GET api/2.0/portal/payment/walletservices`; the match ignores case, a name this installation does not  sell fails the call with 404, and an omitted list covers every service. (optional)
     * @param participantName The participant whose consumption is added up - the account the accounting service records as the consumer.  Consumption caused by a portal user carries that user ID here; surrounding whitespace is trimmed, and an  omitted value covers every participant. (optional)
     * @param status The outcome to keep. Consumption that is still being settled is reported as pending and may change later,  while the other outcomes are final; every outcome is counted when this is omitted. (optional)
     * @param startDate The beginning of the reported period, inclusive. Read in the portal time zone rather than in UTC, and  defaults to the portal creation date. (optional)
     * @param endDate The end of the reported period, inclusive. Read in the portal time zone rather than in UTC, and defaults to  the moment the call is made. (optional)
     * @param metadata The usage annotations a wallet service records alongside its consumption, as the key and value pairs that  must all match for a record to be counted, passed as `metadata[key]=value`. The keys are chosen by the service  that writes them, so read them off the `metadata` of the records already returned rather than guessing; an  omitted map counts every record. (optional)
     * @param offset The number of per-service totals to skip before the first one returned. Counted after the filters and the  ordering are applied, and starts at 0 when omitted. (optional)
     * @param limit The maximum number of per-service totals returned in one page. Defaults to 25 when omitted; the answer echoes  the window back with its paging information, so the next `offset` can be computed without counting the items. (optional)
     * @param orderBy The name of the field the per-service totals are sorted by, spelled as the accounting service names it, such  as `ServiceName` or `StartDate`. Surrounding whitespace is trimmed, and the accounting service applies its  own ordering when this is omitted. (optional)
     * @param orderType The direction the field named in `orderBy` is sorted in. Newest or largest first is what the accounting  service does by default, so leaving this out sorts the same way as asking for descending explicitly. (optional)
     * @param mergeByok Whether the AI consumption paid with the portal's own provider keys - `ai-tools-byok`, `ai-search-byok` - is  added into the total of its AI service instead of being a total of its own. (optional)
     * @return [CustomerServiceUsageReportWrapper]
     */
    @GET("api/2.0/portal/payment/customer/usage")
    suspend fun getCustomerServiceUsage(@Query("serviceName") serviceName: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null, @Query("participantName") participantName: kotlin.String? = null, @Query("status") status: OperationStatus? = null, @Query("startDate") startDate: java.time.OffsetDateTime? = null, @Query("endDate") endDate: java.time.OffsetDateTime? = null, @Query("metadata") metadata: kotlin.collections.Map<kotlin.String, kotlin.String?>? = null, @Query("offset") offset: kotlin.Int? = null, @Query("limit") limit: kotlin.Int? = null, @Query("orderBy") orderBy: kotlin.String? = null, @Query("orderType") orderType: OperationOrderType? = null, @Query("mergeByok") mergeByok: kotlin.Boolean? = null): Response<CustomerServiceUsageReportWrapper>

    /**
     * GET api/2.0/portal/payment/customer/usage/report
     * Get the service usage report status
     * Returns the state of the `xlsx` service usage report that the caller started with  `POST api/2.0/portal/payment/customer/usage/report`. This is the call to poll. Repeat it until `isCompleted`  is true. While the build runs, `percentage` shows its progress. When the file is ready, `resultFileId`,  `resultFileName`, and `resultFileUrl` point to it. The file is in the My documents section of the caller. If  the build fails, `error` is filled in. If the portal has no billing customer, the call returns 404. Requires a  DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no billing service.  The call is read-only. It returns only the service usage report of the caller, not the operations or monthly  usage reports. An empty result means that the caller has no service usage report. Either none was started, or  the job was stopped or removed. Starting a new report removes the completed job. So read the file link from  the first answer with `isCompleted` true.
     * Responses:
     *  - 200: The state of this user's service usage report, or an empty result when there is none
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCustomerServiceUsageReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-customer-service-usage-report/
     *
     *
     * @return [DocumentBuilderTaskWrapper]
     */
    @GET("api/2.0/portal/payment/customer/usage/report")
    suspend fun getCustomerServiceUsageReport(): Response<DocumentBuilderTaskWrapper>

    /**
     * GET api/2.0/portal/payment/customer/deposits/{id}/invoice
     * Get the top-up invoice
     * Returns the address of the invoice page for one top-up of the portal wallet. The address is absolute and leads  to the billing provider. A top-up has an invoice only if `hasInvoice` is true. Requires a DocSpace admin.  Other callers get 403. The call also returns 403 if the installation has no billing service. The caller does  not have to be the payer. The call is read-only. Do not store the address. Request it right before the user  opens the invoice. The call returns 404 for an unknown top-up, a top-up without an invoice, or no billing  customer. If the billing or accounting service rejects the request or does not answer, the call returns 402. A  later retry may succeed.
     * Responses:
     *  - 200: The absolute address of the hosted invoice page for the top-up
     *  - 402: The billing or the accounting service rejected the request for the top-up or its invoice link, or did not answer
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer, no top-up with this ID, or the top-up has no invoice
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getDepositInvoice Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-deposit-invoice/
     *
     *
     * @param id The ID of the top-up, taken from the `id` field of `GET api/2.0/portal/payment/customer/deposits`.
     * @return [StringWrapper]
     */
    @GET("api/2.0/portal/payment/customer/deposits/{id}/invoice")
    suspend fun getDepositInvoice(@Path("id") id: kotlin.Long): Response<StringWrapper>

    /**
     * GET api/2.0/portal/payment/servicelimit/global
     * Get the global service limit
     * Returns the spending limit on the AI services for every user. It applies to each user separately, if the user  has no personal limit in force. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if  the installation has no billing service. The call is read-only. The answer has no spending, since each user has  their own. To read the spending of each user, use `GET api/2.0/portal/payment/servicelimit/participants`. The  `periodEnd` field shows when the current period ends for everyone, and is null for a lifetime limit. If the  limit is not set or was deleted, the call returns 200 with a null `response`. To create it, use `POST  api/2.0/portal/payment/servicelimit` with the scope `Global`. A turned-off limit is returned with `enabled`  false. If the portal has no billing customer, the call returns 404.
     * Responses:
     *  - 200: The limit for every user, or null when no such limit is set
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGlobalServiceLimit Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-global-service-limit/
     *
     *
     * @return [ServiceLimitWrapper]
     */
    @GET("api/2.0/portal/payment/servicelimit/global")
    suspend fun getGlobalServiceLimit(): Response<ServiceLimitWrapper>

    /**
     * GET api/2.0/portal/payment/deposit/open
     * Get the open top-up status
     * Returns whether the portal wallet has a top-up that is not finished yet. Call it before the payer tops up the  wallet, to warn about an earlier top-up. It returns those top-ups in `deposits`, oldest first, each with its  amount before tax. The list is empty when no top-up is open. Only the payer can call it. Other callers get 403.  The payer is the portal user whose email is the email of the billing customer. The call also returns 403 if the  installation has no billing service. The call is read-only. It asks the billing service on every call, so the  answer is current. The call blocks nothing. A top-up with `POST api/2.0/portal/payment/deposit` works whatever this call returns. The call  returns 404 if the portal has no billing customer. It also returns 404 if the billing service did not answer  when the customer was read. If the billing service cannot check the top-ups, the call returns 402. It also  returns 402 for a top-up status this version does not know. A later retry may succeed. By default, the limit is  10 calls a minute per user. More calls return 429.
     * Responses:
     *  - 200: Whether a top-up is not finished yet, and the open top-ups themselves, oldest first
     *  - 402: The billing service could not check the top-ups, did not answer, or answered a status this version does not know
     *  - 403: The caller is not the payer of this portal, or the portal has no billing service configured
     *  - 404: This portal has no billing customer, or the billing service did not answer when the customer was read
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getOpenDeposit Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-open-deposit/
     *
     *
     * @return [OpenDepositWrapper]
     */
    @GET("api/2.0/portal/payment/deposit/open")
    suspend fun getOpenDeposit(): Response<OpenDepositWrapper>

    /**
     * GET api/2.0/portal/payment/servicelimit/participants
     * Get the user service limits
     * Returns a page of the spending limits on the AI services that apply to the portal users. Each item has what  the user spent in the current period and what is left. Requires a DocSpace admin. Other callers get 403. The  call also returns 403 if the installation has no billing service. If the portal has no billing customer, the  call returns 404. The call is read-only. If the portal has no limits, the page is empty. A personal limit wins  over the limit for every user. An item with the scope `Custom` is a personal limit. An item with the scope  `Global` is the limit for every user. Its ID repeats for each user that it applies to. The list has no  turned-off limits. A user who has not used the AI services yet can be missing. By default, `offset` is 0 and  `limit` is 25. The answer repeats them next to `totalQuantity`, `totalPage`, and `currentPage`. By default,  the newest limits come first. The call returns 400 if `offset`, `limit`, `orderBy`, or `orderType` is out of  range.
     * Responses:
     *  - 200: A page of the limits in force for the users with their spending and paging information
     *  - 400: `offset` is negative, `limit` is outside the allowed page size, or `orderBy` or `orderType` is not one of its values
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getParticipantServiceLimits Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-participant-service-limits/
     *
     *
     * @param offset The number of limits to skip before the first one returned, counted in the sort order of the list. (optional)
     * @param limit The largest number of limits one page holds. (optional)
     * @param orderBy The field the list is sorted by: the user a limit applies to, or the moment it was created. (optional)
     * @param orderType The direction the field named in `orderBy` is sorted in. (optional)
     * @return [ServiceLimitReportWrapper]
     */
    @GET("api/2.0/portal/payment/servicelimit/participants")
    suspend fun getParticipantServiceLimits(@Query("offset") offset: kotlin.Int? = null, @Query("limit") limit: kotlin.Int? = null, @Query("orderBy") orderBy: ServiceLimitOrderBy? = null, @Query("orderType") orderType: OperationOrderType? = null): Response<ServiceLimitReportWrapper>

    /**
     * GET api/2.0/portal/payment/account
     * Get the billing account page
     * Returns the address of the portal page where the payer manages the billing account. The page shows the payment  method, the invoices, and the receipts. The address is relative to the portal root. The call adds `backUrl` to  the address as a query parameter. If the portal has no billing customer, the call returns an empty result to  any caller. The payer is the portal user whose email is the email of the billing customer. Otherwise, only the  payer or the portal owner can call it. Other callers get 403. The call also returns 403 if the installation  has no billing service. The call is read-only. If `backUrl` is not a valid URL or is too long, the call  returns 400. The page buys nothing. To buy a plan, use `PUT api/2.0/portal/payment/url`. To attach a payment  method, use `GET api/2.0/portal/payment/checkoutsetupurl`.
     * Responses:
     *  - 200: The portal-relative address of the billing account page, or an empty result when the portal has no billing customer
     *  - 400: `backUrl` does not start with `http://`, `https://` or `ftp://`, or is longer than 255 characters
     *  - 403: The caller is neither the payer nor the portal owner, or the portal has no billing service configured
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPaymentAccount Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-payment-account/
     *
     *
     * @param backUrl The absolute address the billing account page should offer as its way back. It is appended to the returned  portal-relative address as a query parameter rather than followed here, and omitting it yields the bare  address of the page. (optional)
     * @return [StringWrapper]
     */
    @GET("api/2.0/portal/payment/account")
    suspend fun getPaymentAccount(@Query("backUrl") backUrl: java.net.URI? = null): Response<StringWrapper>

    /**
     * GET api/2.0/portal/payment/currencies
     * Get the billing currencies
     * Returns the currencies of the plan prices for the portal. The first item is always the default currency, USD.  The second item, if any, is the currency of the region of the request. The call finds that region from the IP  address of the caller or the language of the portal owner. If no product has a price in the currency of that  region, the list has only the first item. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. The call is read-only. The wallet uses other currencies, the  accounting currencies. To read them with the balance, use `GET api/2.0/portal/payment/customer/balance`.
     * Responses:
     *  - 200: The default currency of the portal region first, followed by the currency of the current request when it differs
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPaymentCurrencies Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-payment-currencies/
     *
     *
     * @return [CurrenciesArrayWrapper]
     */
    @GET("api/2.0/portal/payment/currencies")
    suspend fun getPaymentCurrencies(): Response<CurrenciesArrayWrapper>

    /**
     * GET api/2.0/portal/payment/quotas
     * Get the purchasable quotas
     * Returns the quotas that the portal can buy: the paid plans and the wallet services. Each quota has its price,  features, and limits, so you can build a pricing page from the list. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The  list has only the visible quotas, the newest first. The filters `wallet` and `additional` narrow the list, and  an omitted filter keeps both kinds. If the portal is on a non-profit quota, `additional=false` returns only  that quota. The list does not mark the current quota of the portal. To read it, use  `GET api/2.0/portal/payment/quota`.
     * Responses:
     *  - 200: The visible quotas matching the filters, newest first, each with its price, features and limits
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPaymentQuotas Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-payment-quotas/
     *
     *
     * @param wallet Which side of the catalogue is listed: `true` keeps the services paid out of the portal wallet, `false` keeps  the subscription plans, and omitting it keeps both. (optional)
     * @param additional Which layer of the catalogue is listed: `true` keeps the add-ons that extend a plan, `false` keeps the plans  themselves, and omitting it keeps both. (optional)
     * @return [QuotaArrayWrapper]
     */
    @GET("api/2.0/portal/payment/quotas")
    suspend fun getPaymentQuotas(@Query("wallet") wallet: kotlin.Boolean? = null, @Query("additional") additional: kotlin.Boolean? = null): Response<QuotaArrayWrapper>

    /**
     * PUT api/2.0/portal/payment/url
     * Get the payment page URL
     * Starts the purchase of a monthly paid plan for the portal and returns the URL of the hosted checkout page.  Nothing is bought until the buyer completes that page. The plan becomes active after the payment provider  confirms the payment. Requires a DocSpace admin. Other callers get 403. It also returns 403 if the  installation has no billing service. The call itself is read-only, so you can repeat it. If the portal already  has a paid plan, the call returns an empty result. If the billing service fails, the call also returns an empty  result. Repeated calls then return it for up to 10 minutes. To change a paid plan, use  `PUT api/2.0/portal/payment/update`. The URL carries the email of the caller and the language of the request.  It also carries a currency that the call picks from the IP address of the caller. The page redirects to  `successUrl` or `backUrl` when the buyer finishes or cancels. Take a monthly plan for `quantity` from  `GET api/2.0/portal/payment/quotas`. The call returns 400 if `quantity` holds more than one product or a  quantity of zero or less. It also returns 400 for a yearly plan or a wallet service. To buy wallet services,  use `PUT api/2.0/portal/payment/updatewallet`. The call returns 402 if the portal already exceeds a limit of  the requested plan. These limits cover admins, users, rooms, AI agents, and storage.
     * Responses:
     *  - 200: The absolute URL of the checkout page to open, or an empty result when the portal already has a paid plan or the billing service failed
     *  - 400: The request body cannot be read or has no `backUrl`, `successUrl` or `quantity`, `backUrl` or `successUrl` does not start with `http://`, `https://` or `ftp://` or is longer than 255 characters, or `quantity` does not hold exactly one product, holds a quantity that is not greater than zero, or a product that is not a monthly plan
     *  - 402: The portal already has more administrators, users, rooms or AI agents, or stores more data, than the plan in the requested quantity allows
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPaymentUrl Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-payment-url/
     *
     *
     * @param paymentUrlRequestDto  (optional)
     * @return [StringWrapper]
     */
    @PUT("api/2.0/portal/payment/url")
    suspend fun getPaymentUrl(@Body paymentUrlRequestDto: PaymentUrlRequestDto? = null): Response<StringWrapper>

    /**
     * GET api/2.0/portal/payment/prices
     * Get the product prices
     * Returns the price of one unit of each product that the portal can buy. The keys are the product names that  `quantity` takes in the purchase operations. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get 403. The call is read-only. All prices are in one currency,  which the call picks from the IP address of the caller. If no product has a price in that currency, the call  uses EUR in Europe and USD elsewhere. A product without a price in the chosen currency has the price 0. So 0  means that the product has no price, not that it is free. To read the currencies of the portal, use  `GET api/2.0/portal/payment/currencies`. To read the current plan with its limits and usage, use  `GET api/2.0/portal/payment/quota`.
     * Responses:
     *  - 200: Product name to the price of one unit in the currency of the request, `0` where the product has no price in it
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortalPrices Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-prices/
     *
     *
     * @return [GetPortalPrices200Response]
     */
    @GET("api/2.0/portal/payment/prices")
    suspend fun getPortalPrices(): Response<GetPortalPrices200Response>

    /**
     * GET api/2.0/portal/payment/quota
     * Get the current plan and limits
     * Returns the quota of the portal, paid or free, with the limits of its features and their usage. Any signed-in  user can call it, except a guest. A guest gets 403. The call is read-only. By default, the call reads the plan  from the cache. With `refresh=true`, it reads the plan from the billing service, so use it right after a  purchase. The answer depends on the user type of the caller. A DocSpace admin or the portal owner gets the  price, the due date, and all features. A room admin gets only the `manager`, `room`, `total_size`, and  `statistic` features. A user gets only the `total_size` feature. For a room admin and a user, `price` is an  empty object and `dueDate` is missing. If the plan has the `statistic` feature or the installation is  standalone, every caller gets `usersQuota`, `roomsQuota`, `aiAgentsQuota`, and `tenantCustomQuota`. To read the  quotas that the portal can buy, use `GET api/2.0/portal/payment/quotas`.
     * Responses:
     *  - 200: The quota the portal is on with its limits and current usage, trimmed to what the caller's user type may see
     *  - 403: The caller is a guest of this portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getQuotaPaymentInformation Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-quota-payment-information/
     *
     *
     * @param refresh Whether the answer is fetched from the billing service instead of the portal cache. The cached copy is what a  start-up needs and costs nothing; asking for a fresh one makes a remote call, so use it right after a  purchase or a top-up and not on every read. (optional)
     * @return [QuotaWrapper]
     */
    @GET("api/2.0/portal/payment/quota")
    suspend fun getQuotaPaymentInformation(@Query("refresh") refresh: kotlin.Boolean? = null): Response<QuotaWrapper>

    /**
     * GET api/2.0/portal/payment/ai-model/restrictions
     * Get restricted AI models
     * Returns the AI chat models that no user of the portal can pick. Requires a DocSpace admin. Other callers  get 403. The call is read-only. If the installation has no billing service or AI tools is off, the call returns an  empty set. That answer looks the same as a portal without restrictions. An empty `models` means that every  model of `GET api/2.0/portal/payment/ai-prices` is allowed. The call returns 402 if AI tools is on but the  billing service has no customer or fails. To replace the set, use  `PUT api/2.0/portal/payment/ai-model/restrictions`. If the AI gateway does not answer or fails, the call returns  502.
     * Responses:
     *  - 200: The identifiers of the AI chat models barred on this portal, empty when none is
     *  - 402: AI tools is on for the portal, but the billing service reports no customer for it or fails to answer
     *  - 403: The caller is not a DocSpace administrator
     *  - 502: The AI gateway did not answer or answered with a server error
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRestrictedAiModels Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-restricted-ai-models/
     *
     *
     * @return [RestrictedAiModelsWrapper]
     */
    @GET("api/2.0/portal/payment/ai-model/restrictions")
    suspend fun getRestrictedAiModels(): Response<RestrictedAiModelsWrapper>

    /**
     * GET api/2.0/portal/payment/servicelimit/{id}
     * Get a service limit
     * Returns one spending limit on the AI services of the portal by its ID. A limit applies to the portal as a  whole, to every user, or to one user. Requires a DocSpace admin. Other callers get 403. The call also returns  403 if the installation has no billing service. The call is read-only. The answer has the scope, thresholds,  period, and state of the limit, but no spending. To read the spending of the portal, use  `GET api/2.0/portal/payment/servicelimit/total`. To read the spending of each user, use  `GET api/2.0/portal/payment/servicelimit/participants`. The call returns 404 if the portal has no billing  customer or no AI service limit with this ID. If `id` is zero or negative, the call returns 400.
     * Responses:
     *  - 200: The service limit with its scope, thresholds, period and state
     *  - 400: The ID is zero or negative
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer, or the portal has no limit on the AI services with this ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getServiceLimit Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-service-limit/
     *
     *
     * @param id The ID of the service limit, as returned in `id` by the operation that created it or by the reads of limits.
     * @return [ServiceLimitWrapper]
     */
    @GET("api/2.0/portal/payment/servicelimit/{id}")
    suspend fun getServiceLimit(@Path("id") id: kotlin.Int): Response<ServiceLimitWrapper>

    /**
     * GET api/2.0/portal/payment/subscription/balance
     * Get the subscription balance information
     * Returns the unused part of the current paid subscription period of the portal, in money. This is the credit  that `POST api/2.0/portal/payment/subscription/movetowallet` moves to the wallet. If the portal has no billing  customer, the call returns 404. The payer is the portal user whose email is the email of the billing customer.  Only the payer can call it. Other callers get 403. The call also returns 403 if the installation has no  billing service. The call is read-only. If the plan is a trial, the call returns 402. It also returns 402 if  the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. It also returns 402 if  the billing service fails or cannot be reached. If the paid plan has no subscription, the call returns 404. If  the paid plan is a wallet product or has no product ID, the call returns 400. The figures are for the moment  of the call, so they change between calls.
     * Responses:
     *  - 200: The unused balance of the current subscription period with its period boundaries and currencies
     *  - 400: The plan currently paid is a wallet product or has no product identifier
     *  - 402: The plan of the portal is a trial, its tariff is restricted, or the billing service answers with an error or cannot be reached
     *  - 403: The caller is not the payer of this portal, or the portal has no billing service configured
     *  - 404: This portal has no billing customer, or its paid plan has no subscription
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getSubscriptionBalanceInfo Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-subscription-balance-info/
     *
     *
     * @return [SubscriptionBalanceWrapper]
     */
    @GET("api/2.0/portal/payment/subscription/balance")
    suspend fun getSubscriptionBalanceInfo(): Response<SubscriptionBalanceWrapper>

    /**
     * GET api/2.0/portal/payment/servicessettings
     * Get the wallet service settings
     * Returns the wallet services that an admin turned on for the portal by hand. The services that the plan pays  for are not listed. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the  installation has no billing service. The portal does not need a billing customer. The call is read-only. If no  service was turned on, `enabledServices` is empty. To read the services that run on the portal, use  `GET api/2.0/portal/payment/activeservices`. To change one entry, use  `POST api/2.0/portal/payment/servicestate`.
     * Responses:
     *  - 200: The wallet services switched on by hand for this portal
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantWalletServiceSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-wallet-service-settings/
     *
     *
     * @return [TenantWalletServiceSettingsWrapper]
     */
    @GET("api/2.0/portal/payment/servicessettings")
    suspend fun getTenantWalletServiceSettings(): Response<TenantWalletServiceSettingsWrapper>

    /**
     * GET api/2.0/portal/payment/topupsettings
     * Get the auto top-up settings
     * Returns the automatic top-up settings of the portal wallet. Requires a DocSpace admin. Other callers get 403.  The portal does not need a billing customer or a billing service. The call is read-only. If the portal never set  up the top-up, the call returns the defaults. Then `enabled` is false, `currency` is null, and `minBalance` and  `upToBalance` are 0. These zeros are out of range for `POST api/2.0/portal/payment/topupsettings`. So send real  values instead of the defaults. Until the portal first saves the settings, `lastModified` is  `0001-01-01T00:00:00`. The portal sets `lowBalanceThreshold` and `lowBalanceNotified`. You cannot set them. A  save with `enabled` true clears `lowBalanceNotified`, and one with false resets `lowBalanceThreshold`.
     * Responses:
     *  - 200: The automatic top-up settings of the portal, or their defaults when it has never configured them
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTenantWalletSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-wallet-settings/
     *
     *
     * @return [TenantWalletSettingsWrapper]
     */
    @GET("api/2.0/portal/payment/topupsettings")
    suspend fun getTenantWalletSettings(): Response<TenantWalletSettingsWrapper>

    /**
     * GET api/2.0/portal/payment/servicelimit/total
     * Get the portal service limit
     * Returns the spending limit on the AI services for the portal as a whole. The spending of all users counts  towards this limit. The answer also has the spending in the current period and what is left. What is left  already subtracts the expected cost of AI operations that still run. Requires a DocSpace admin. Other callers  get 403. The call also returns 403 if the installation has no billing service. The call is read-only. The AI  services check this limit together with the limits of the users. So a user can reach it before their own limit.  If the limit is not set or was deleted, the call returns 200 with a null `response`. To create it, use `POST  api/2.0/portal/payment/servicelimit` with the scope `Total`. A turned-off limit is returned with `enabled`  false. If the portal has no billing customer, the call returns 404.
     * Responses:
     *  - 200: The limit of the portal as a whole with its spending, or null when no such limit is set
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTotalServiceLimit Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-total-service-limit/
     *
     *
     * @return [ServiceLimitWrapper]
     */
    @GET("api/2.0/portal/payment/servicelimit/total")
    suspend fun getTotalServiceLimit(): Response<ServiceLimitWrapper>

    /**
     * GET api/2.0/portal/payment/walletservice
     * Get a wallet service
     * Returns one wallet service by its name. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. The call is read-only. The call returns 404 if the installation  does not sell the service. It also returns 404 for AI tools and AI search while AI is turned off for the  portal. If `service` is empty or is not a wallet service, the call returns 400. The item has the fields of an  item of `GET api/2.0/portal/payment/walletservices`. Unlike that list, it does not group the variants of a  service in `innerServices`. The price is in the currency of the request.
     * Responses:
     *  - 200: The wallet service with its price, unit and the limits it grants
     *  - 400: `service` is sent empty, or is neither the name nor the number of a wallet service
     *  - 403: The caller has no portal-settings right
     *  - 404: This installation does not sell a wallet service under that name
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getWalletService Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-wallet-service/
     *
     *
     * @param service The service to look up, given by its catalogue name. A service this installation does not sell answers 404,  and the whole catalogue is `GET api/2.0/portal/payment/walletservices`.
     * @return [WalletServiceWrapper]
     */
    @GET("api/2.0/portal/payment/walletservice")
    suspend fun getWalletService(@Query("service") service: TenantWalletService): Response<WalletServiceWrapper>

    /**
     * GET api/2.0/portal/payment/walletservices
     * Get wallet services
     * Returns every service that the portal can pay for from its wallet. The services are extra admins, disk  storage, backup, AI tools, AI search, and Docs Connect. Each item has the price of a unit, the unit, and  whether the service is turned on. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. The call is read-only. Variants of one service form a group. The  visible variant holds the others in `innerServices`. If AI is turned off for the portal, the list has no AI  services. To read the services that run on the portal, use `GET api/2.0/portal/payment/activeservices`. To  read one service, use `GET api/2.0/portal/payment/walletservice`. To turn a service on or off, use  `POST api/2.0/portal/payment/servicestate`.
     * Responses:
     *  - 200: The wallet services on offer, with their prices, units and grouped variants
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getWalletServices Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-wallet-services/
     *
     *
     * @return [WalletServiceArrayWrapper]
     */
    @GET("api/2.0/portal/payment/walletservices")
    suspend fun getWalletServices(): Response<WalletServiceArrayWrapper>

    /**
     * POST api/2.0/portal/payment/subscription/movetowallet
     * Move the subscription to the wallet
     * Ends the paid subscription of the portal and moves the portal to the wallet. First, the call adds the unused  balance of the period to the wallet. If the wallet and the bonus balance fall short, it tops up the wallet from  the payment method. Then it buys the requested admins as a wallet service and spends the bonus first. To read  the credit beforehand, use `GET api/2.0/portal/payment/subscription/balance`. The payer is the user with the  email of the billing customer. Only the payer can call it. Other callers get 403. The call spends money and  cannot be undone. Do not repeat it. It returns `true` if it bought the admins. If the purchase fails, it returns  `false` with 200. The portal then stays on the wallet with the moved money. To buy the admins after that, use  `Add` in `PUT api/2.0/portal/payment/updatewallet`. With a delayed payment method, the wallet and the bonus must  already cover the price. By default, the limit is 10 calls a minute per user. More calls return 429. The call  returns 403 if the installation has no billing service or the customer has no payment method. It returns 404 if  the portal has no billing customer or its paid plan has no subscription. The call returns 400 if `quantity`  names a product other than `adminwallet` or `adminwalletyear`. These are the monthly and the yearly admins  plans. A monthly subscription moves to `adminwallet` only, and a yearly one to `adminwalletyear` only. If  the plan does not have the period of the subscription, the call returns 400. The call also returns 400 for  zero admins or fewer than the portal already has. It also returns 400 if the paid plan is a wallet product.  The call returns 402 if the plan  is a trial or the balance cannot be moved. It also returns 402 if the tariff is restricted, as `restricted` of  `GET api/2.0/portal/tariff` shows. Two errors come after the subscription has ended. If the wallet and  the bonus still fall short after the top-up, the call returns 402. If the wallet balance cannot be read, the  call returns 404.
     * Responses:
     *  - 200: `true` when the balance was moved to the wallet and the administrators were bought; `false` when the subscription has ended and the balance was moved, but the purchase of the administrators failed
     *  - 400: The request body cannot be read or has no `quantity`, `quantity` does not hold exactly one product or names neither administrators wallet plan (`adminwallet`, `adminwalletyear`) or names the plan of the other period than the subscription has, the number asked for is not greater than zero or is below the administrators the portal already has, or the plan currently paid is a wallet product or has no product identifier
     *  - 402: The plan of the portal is a trial, its tariff is restricted, the balance could not be moved, or the wallet and the bonus are still short of the price after the top-up
     *  - 403: The caller is not the payer of this portal, the portal has no billing service configured, or the customer has no payment method set
     *  - 404: This portal has no billing customer, its paid plan has no subscription, or after the move the wallet balance cannot be read
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for moveSubscriptionToWallet Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/move-subscription-to-wallet/
     *
     *
     * @param quantityRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/portal/payment/subscription/movetowallet")
    suspend fun moveSubscriptionToWallet(@Body quantityRequestDto: QuantityRequestDto? = null): Response<BooleanWrapper>

    /**
     * POST api/2.0/portal/payment/request
     * Contact the sales team
     * Sends a message from the portal to the ONLYOFFICE sales team. Use it to ask for a quote, an invoice, or a plan  that cannot be bought online. The team sends the answer to `email`. Requires a DocSpace admin. Other callers  get 403. The call queues an email and changes no plan, quota, or payment. Do not repeat it. Each call sends  the message again. The response has no body. The call returns 400 if `email` is not a valid address or a field  is empty. By default, the limit is 10 calls a minute per user. More calls return 429.
     * Responses:
     *  - 200: The message has been handed to the mail service; the response carries no content
     *  - 400: `email` is not a well-formed address, or one of the required fields is empty
     *  - 403: The caller is not a DocSpace administrator
     *  - 429: This user has made more than ten requests in a minute
     *  - 401: Unauthorized
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendPaymentRequest Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-payment-request/
     *
     *
     * @param salesRequestDto  (optional)
     * @return [Unit]
     */
    @POST("api/2.0/portal/payment/request")
    suspend fun sendPaymentRequest(@Body salesRequestDto: SalesRequestDto? = null): Response<Unit>

    /**
     * PUT api/2.0/portal/payment/servicelimit/participants
     * Set the user service limits
     * Sets the same personal spending limit on the AI services for each listed portal user. It replaces the personal  limit that a user already has and turns it on. If the portal has no billing customer, the call returns 404.  Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no billing  service. The call returns 400 if neither `amountValue` nor `quantityValue` is set. If a user in `userIds` does  not exist, the call returns 404. The call changes data. A user listed twice gets one limit. The call returns  400 for an empty list or more than 1000 users. So split a larger group into several calls. Unlike  `PUT api/2.0/portal/payment/servicelimit`, this call sets the whole limit. So a threshold that you leave out  is removed. The period can change. A lifetime limit that stays lifetime keeps its count. Each personal limit  applies instead of the limit for every user. The AI services also check the limit of the portal. You can  repeat the call with the same body. The accounting service can reject a threshold with 400. The call returns  the number of personal limits that it set. To list them, use  `GET api/2.0/portal/payment/servicelimit/participants`.
     * Responses:
     *  - 200: The number of personal limits that were set
     *  - 400: `userIds` is empty or lists more than 1000 users, neither `amountValue` nor `quantityValue` is given, a value is outside its range, or the accounting service rejects a threshold, such as a quantity for services with different units
     *  - 403: The caller may not edit the portal settings or is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer, or one of the users does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setParticipantServiceLimits Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-participant-service-limits/
     *
     *
     * @param setParticipantServiceLimitsRequestDto  (optional)
     * @return [Int32Wrapper]
     */
    @PUT("api/2.0/portal/payment/servicelimit/participants")
    suspend fun setParticipantServiceLimits(@Body setParticipantServiceLimitsRequestDto: SetParticipantServiceLimitsRequestDto? = null): Response<Int32Wrapper>

    /**
     * PUT api/2.0/portal/payment/ai-model/restrictions
     * Set restricted AI models
     * Replaces the whole set of AI chat models that are barred on the portal. To bar one more model, send it together  with the models already barred. To lift a restriction, leave the model out. An empty set lifts all restrictions.  First, read the current set from `GET api/2.0/portal/payment/ai-model/restrictions`. Take the model IDs from  `GET api/2.0/portal/payment/ai-prices`. If the portal has no billing customer, the call returns 404. AI tools  must be on, and you turn it on with `POST api/2.0/portal/payment/servicestate`. While AI tools is off, the call  returns 403. Requires a DocSpace admin. Other callers get 403. It also returns 403 if the installation has no  billing service or no AI gateway. The call changes data, and you can repeat it with the same body. The set  applies from the next AI request. The AI gateway applies the new set from the next AI request, also in open  conversations. The call returns the stored set. If `models` is missing or has a null entry, the call returns  400. If the billing service does not answer, the call returns 402. If the AI gateway does not answer or fails,  the call returns 502.
     * Responses:
     *  - 200: The set of barred AI chat models as it was stored
     *  - 400: The request body cannot be read, or `models` is missing, `null` or holds a `null` entry
     *  - 402: The billing service reports no customer for the portal or fails to answer
     *  - 403: The caller has no portal-settings right or is not a DocSpace administrator, the installation has no billing service or no AI gateway configured, or the AI tools wallet service is off for the portal
     *  - 404: This portal has no billing customer yet
     *  - 502: The AI gateway did not answer or answered with a server error
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setRestrictedAiModels Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-restricted-ai-models/
     *
     *
     * @param setRestrictedAiModelsRequestDto  (optional)
     * @return [RestrictedAiModelsWrapper]
     */
    @PUT("api/2.0/portal/payment/ai-model/restrictions")
    suspend fun setRestrictedAiModels(@Body setRestrictedAiModelsRequestDto: SetRestrictedAiModelsRequestDto? = null): Response<RestrictedAiModelsWrapper>

    /**
     * POST api/2.0/portal/payment/topupsettings
     * Set the auto top-up settings
     * Turns the automatic top-up of the portal wallet on or off and sets its thresholds. While it is on, the portal  charges the payment method when the balance falls below `minBalance`. The charge brings the balance up to  `upToBalance` in `currency`. If the portal has no billing customer or no wallet balance, the call returns 404.  To create the balance, top up the wallet once with `POST api/2.0/portal/payment/deposit`. The payer is the  portal user whose email is the email of the billing customer. Only the payer can call it. Other callers  get 403. The call also returns 403 if the installation has no billing service. The body replaces all stored  settings, and an omitted body resets them to the defaults. The call returns 400 if `minBalance` or  `upToBalance` is missing or out of range. It also returns 400 if `upToBalance` is not greater than  `minBalance`. If the wallet has no sub-account in `currency`, the call returns 400 and keeps the stored  settings. The call accepts `lowBalanceThreshold`, `lowBalanceNotified`, and `lastModified` but ignores  them. The call changes data but charges nothing. You can repeat it with the same body. Turning the top-up on  also resets the low-balance warning. The call returns the settings as the portal saved them.
     * Responses:
     *  - 200: The automatic top-up settings as they were stored
     *  - 400: The request body cannot be read, or `settings` is sent with `minBalance` outside 5-1000 or `upToBalance` outside 6-5000, including when either of them is left out, or with `upToBalance` not greater than `minBalance`, or with a `currency` the wallet has no sub-account in
     *  - 403: The caller is not the payer of this portal, or the portal has no billing service configured
     *  - 404: This portal has no billing customer, or its wallet has no balance yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setTenantWalletSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-wallet-settings/
     *
     *
     * @param tenantWalletSettingsRequestDto  (optional)
     * @return [TenantWalletSettingsWrapper]
     */
    @POST("api/2.0/portal/payment/topupsettings")
    suspend fun setTenantWalletSettings(@Body tenantWalletSettingsRequestDto: TenantWalletSettingsRequestDto? = null): Response<TenantWalletSettingsWrapper>

    /**
     * DELETE api/2.0/portal/payment/customer/usage/monthly/report
     * Terminate the monthly usage report
     * Stops the `xlsx` monthly usage report that the caller has running and removes its job. Use it for a report with  wrong filters or a report that is no longer needed. If the portal has no billing customer, the call returns 404.  Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no billing  service. The call queues a stop request for the worker that builds the file. So `GET  api/2.0/portal/payment/customer/usage/monthly/report` can still return the job for a short time. You can repeat  the call. It also deletes a finished report job. Without a job, it does nothing. The response has no body. A 200  response means that the stop was requested, not that a report was stopped. The call does not stop the operations  or service usage reports. A finished report keeps its file in My documents.
     * Responses:
     *  - 200: The stop has been requested; the response carries no content
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateCustomerMonthlyUsageReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-customer-monthly-usage-report/
     *
     *
     * @return [Unit]
     */
    @DELETE("api/2.0/portal/payment/customer/usage/monthly/report")
    suspend fun terminateCustomerMonthlyUsageReport(): Response<Unit>

    /**
     * DELETE api/2.0/portal/payment/customer/operationsreport
     * Terminate the operations report
     * Stops the `xlsx` operations report that the caller has running and removes its job. Use it for a report with  wrong filters or a report that is no longer needed. If the portal has no billing customer, the call returns 404.  Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no billing  service. The call queues a stop request for the worker that builds the file. So `GET  api/2.0/portal/payment/customer/operationsreport` can still return the job for a short time. You can repeat the  call. It also deletes a finished report job. Without a job, it does nothing. The response has no body. A 200  response means that the stop was requested, not that a report was stopped. The call does not stop the service  usage or monthly usage reports. A finished report keeps its file in My documents.
     * Responses:
     *  - 200: The stop has been requested; the response carries no content
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateCustomerOperationsReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-customer-operations-report/
     *
     *
     * @return [Unit]
     */
    @DELETE("api/2.0/portal/payment/customer/operationsreport")
    suspend fun terminateCustomerOperationsReport(): Response<Unit>

    /**
     * DELETE api/2.0/portal/payment/customer/usage/report
     * Terminate the service usage report
     * Stops the `xlsx` service usage report that the caller has running and removes its job. Use it for a report with  wrong filters or a report that is no longer needed. If the portal has no billing customer, the call returns 404.  Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the installation has no billing  service. The call queues a stop request for the worker that builds the file. So `GET  api/2.0/portal/payment/customer/usage/report` can still return the job for a short time. You can repeat the  call. It also deletes a finished report job. Without a job, it does nothing. The response has no body. A 200  response means that the stop was requested, not that a report was stopped. The call does not stop the operations  or monthly usage reports. A finished report keeps its file in My documents.
     * Responses:
     *  - 200: The stop has been requested; the response carries no content
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for terminateCustomerServiceUsageReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-customer-service-usage-report/
     *
     *
     * @return [Unit]
     */
    @DELETE("api/2.0/portal/payment/customer/usage/report")
    suspend fun terminateCustomerServiceUsageReport(): Response<Unit>

    /**
     * POST api/2.0/portal/payment/deposit
     * Top up the wallet
     * Charges the payment method of the portal and adds the amount to the portal wallet. The wallet services are  paid from this balance. If the portal has no billing customer, the call returns 404. It also returns 404 if the  billing service did not answer when the customer was read. Nothing is charged then. If the customer has no  payment method, the call returns 403. To attach one, use `GET api/2.0/portal/payment/checkoutsetupurl`. The  payer is the portal user whose email is the email of the billing customer. Only the payer can call it. Other  callers get 403. The call also returns 403 if the installation has no billing service. The call spends money.  Do not repeat it. Each call charges the payment method again. The call returns `true` if the payment provider  accepted the charge, and `false` if it declined it. If the billing service rejects the request, fails, or does not  answer, the call returns 402. If the answer cannot be read, the call returns 500. Then the charge may still have  gone through. After a 402, a 500, or a timeout, check the balance before you repeat the call. With a delayed  payment method, the balance shows the money only after the transfer settles. To find a top-up that is still  open, use `GET api/2.0/portal/payment/deposit/open`. The call returns 400 if `currency`  is not a supported accounting currency or `amount` is out of range. To read the new balance, use  `GET api/2.0/portal/payment/customer/balance`. By default, the limit is 10 calls a minute per user. More calls  return 429.
     * Responses:
     *  - 200: `true` when the payment provider accepted the charge, `false` when it declined it; with a delayed payment method the wallet is credited only after the transfer settles
     *  - 400: `currency` is not one of the supported accounting currencies, or `amount` is outside 1 to 999999
     *  - 402: The billing service rejected the request, failed or did not answer; the charge may still have gone through
     *  - 403: The caller is not the payer of this portal, the portal has no billing service configured, or the customer has no payment method set
     *  - 404: This portal has no billing customer yet, or the billing service did not answer when the customer was read
     *  - 500: The answer of the billing service could not be read; the charge may still have gone through
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for topUpDeposit Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/top-up-deposit/
     *
     *
     * @param topUpDepositRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/portal/payment/deposit")
    suspend fun topUpDeposit(@Body topUpDepositRequestDto: TopUpDepositRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/portal/payment/update
     * Change the subscription quantity
     * Changes the number of admins that the paid plan of the portal covers. The payment provider bills the  difference to the payment method on file. The portal needs a plan bought with  `PUT api/2.0/portal/payment/url`. If the portal has no billing customer, the call returns 404. The payer is  the portal user whose email is the email of the billing customer. Only the payer can call it. Other callers  get 403. The call also returns 403 if the installation has no billing service. The call spends money. If the  provider accepted the change, a repeated call with the same quantity returns 400. The call returns `true` if  the provider accepted the change. It returns `false` if the provider declined it, or if the call failed or  timed out. After a failure the change may still be applied, so check the plan before you repeat the call. On  a priced plan, `quantity` must name the current plan from `GET api/2.0/portal/payment/quota`. The call  returns 400 for more than one product, another plan, or a wallet service. It returns 402 if the portal  already exceeds a limit of the plan in the new quantity. By default, the limit is 10 calls a minute per user.  More calls return 429. To buy wallet services, use `PUT api/2.0/portal/payment/updatewallet`.
     * Responses:
     *  - 200: `true` when the provider accepted the new quantity, `false` when it declined it or the call failed or timed out
     *  - 400: The request body cannot be read or has no `quantity`, `quantity` does not hold exactly one product, the product is not a subscription plan or not the plan currently paid, or the quantity is already the one in effect
     *  - 402: The portal already has more administrators, users, rooms or AI agents, or stores more data, than the plan in the new quantity allows
     *  - 403: The caller is not the payer of this portal, or the portal has no billing service configured
     *  - 404: This portal has no billing customer yet
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updatePayment Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-payment/
     *
     *
     * @param quantityRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/portal/payment/update")
    suspend fun updatePayment(@Body quantityRequestDto: QuantityRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/portal/payment/servicelimit
     * Update a service limit
     * Changes the thresholds of a spending limit on the AI services, or turns it off and on with `enabled`. If the  portal has no billing customer, the call returns 404. Requires a DocSpace admin. Other callers get 403. The call  also returns 403 if the installation has no billing service. The call changes data, but only in the fields that  you send. An omitted threshold keeps its value, so you cannot remove a threshold here. To remove one, delete the  limit with `DELETE api/2.0/portal/payment/servicelimit/{id}`. Then create it again with `POST  api/2.0/portal/payment/servicelimit`. This is also the way to change the scope or the user. `PUT  api/2.0/portal/payment/servicelimit/participants` can change the period of a personal limit. A turned-off limit  stops restricting the AI services immediately. A new threshold applies from the next AI operation. If it is  below the spending, the AI services stop until the period ends. You can repeat the call with the same body. The  call returns 404 if the portal has no AI service limit with this ID. The accounting service can reject a  threshold with 400. An example is a quantity for services with different units.
     * Responses:
     *  - 200: The service limit as it was stored
     *  - 400: The ID is zero or negative, a value is outside its range, or the accounting service rejects a threshold, such as a quantity for services with different units
     *  - 403: The caller may not edit the portal settings or is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: The portal has no billing customer, or the portal has no limit on the AI services with this ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateServiceLimit Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-service-limit/
     *
     *
     * @param updateServiceLimitRequestDto  (optional)
     * @return [ServiceLimitWrapper]
     */
    @PUT("api/2.0/portal/payment/servicelimit")
    suspend fun updateServiceLimit(@Body updateServiceLimitRequestDto: UpdateServiceLimitRequestDto? = null): Response<ServiceLimitWrapper>

    /**
     * PUT api/2.0/portal/payment/updatewallet
     * Change a wallet service quantity
     * Buys units of a wallet service, or schedules the quantity of the service for the next period. The mode comes  from `productQuantityType`. With `Add`, the call buys the units immediately and pays for them from the portal  wallet. With `Set`, the call charges nothing and changes the quantity from the next period. With `Set`, an  empty quantity cancels a change that was scheduled earlier. With a zero quantity, the portal does not renew the  service at the next period. The call returns 400 for `Renew` and `Sub`. If the portal has no billing customer,  the call returns 404. Requires a DocSpace admin. Other callers get 403. The call also returns 403 if the  installation has no billing service. An `Add` call spends money. Do not repeat an `Add` call. Each call buys  the units again. You can repeat a `Set` call with the same body. With `Add`, the call needs a wallet  sub-account or a bonus in the accounting currency. A bonus counts only until it ends. Without either, the call  returns 404. A wallet that was never topped up has no sub-account. If the bonus cannot be read, the call goes  on. If the wallet balance cannot be read, the call returns 404. The wallet money and the bonus balance together must cover the price. The bonus is spent first. If the  billing service declines the purchase, fails, or cannot be reached, the call returns 402. The call returns 402  for an add-on if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows.  A trial plan passes this check. The call returns 400  if the quantity is below the minimum of the service. By default, the minimum is 100 units for disk storage and  10 for Docs Connect Dev Pack. With `Add`, the minimum for admins is the number  of admins the portal already has. With `Add`, the call checks the minimum only while the portal does not have  the service yet. With `Add`, an empty or zero quantity also returns 400. The admins plan has two products,  the monthly `adminwallet` and the yearly `adminwalletyear`. With `Add`, a request for one returns 400 while  the portal has the other. A plan whose period has ended does not count. For this check, the call asks the  billing service for the current plans. If the billing service answers that request with an error or cannot  be reached, the call returns 402. The call buys nothing then. If  another purchase of an admins plan is still running for the portal, the call returns 409. It buys nothing  then, so you can repeat it. While Docs Connect is active, a  request for Docs Connect Dev Pack returns 400. To move to Docs Connect Dev Pack, use  `POST api/2.0/settings/docscloud/switchtodevpack`. While Docs Connect Dev Pack is active, `Set` with Docs  Connect schedules the return to it. The return happens at the next period and needs a quantity above zero. In  this case, `Add` with Docs Connect returns 400. With `Add`, the call returns `true`. With `Set`, it returns  `true`, or `false` if the portal does not have the service or cannot save the change. By default, the limit  is 10 calls a minute per user. More calls return 429. To get the price first, use  `PUT api/2.0/portal/payment/calculatewallet`.
     * Responses:
     *  - 200: `true` when the units were bought or the change was scheduled; `false` only in the `Set` form, when the portal does not have the service or the change could not be saved
     *  - 400: The request body cannot be read or has no `quantity`, `quantity` does not hold exactly one product, the quantity type is not `Set` or `Add`, the product is not a wallet service, the quantity is below the minimum for it or is empty or zero where a purchase needs one, that service is already set, or in the `Add` form the portal has the other administrators plan and its period has not ended
     *  - 402: The tariff of the portal is restricted and the requested service is an add-on to it, or in the `Add` form the billing service declines the purchase, answers with an error or cannot be reached, also when it is asked for the current plans before an administrators plan is bought
     *  - 403: The caller is not a DocSpace administrator, or the portal has no billing service configured
     *  - 404: This portal has no billing customer, or in the `Add` form the wallet balance cannot be read or the portal is known to have neither a wallet sub-account nor a bonus that has not ended in the accounting currency
     *  - 409: In the `Add` form, another purchase of an administrators plan is still running for this portal; nothing was bought
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateWalletPayment Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-wallet-payment/
     *
     *
     * @param walletQuantityRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/portal/payment/updatewallet")
    suspend fun updateWalletPayment(@Body walletQuantityRequestDto: WalletQuantityRequestDto? = null): Response<BooleanWrapper>

}
