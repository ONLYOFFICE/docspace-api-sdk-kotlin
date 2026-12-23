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


package onlyoffice.docspace.api.sdk.apis.APISystem

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.LicenseQuotaReportResponseDto
import onlyoffice.docspace.api.sdk.models.LicenseQuotaResponseDto
import onlyoffice.docspace.api.sdk.models.PortalListResponseDto
import onlyoffice.docspace.api.sdk.models.PortalNameValidationResponseDto
import onlyoffice.docspace.api.sdk.models.PortalRegistrationResponseDto
import onlyoffice.docspace.api.sdk.models.PortalRemovalResponseDto
import onlyoffice.docspace.api.sdk.models.PortalSignInResponseDto
import onlyoffice.docspace.api.sdk.models.PortalStatusResponseDto
import onlyoffice.docspace.api.sdk.models.ProvisionPortalRequestDto
import onlyoffice.docspace.api.sdk.models.RecaptchaType
import onlyoffice.docspace.api.sdk.models.TenantModel
import onlyoffice.docspace.api.sdk.models.TenantStatus

interface PortalApi {
    /**
     * PUT apisystem/portal/status
     * Change a portal status
     * Changes a portal activation status with a value specified in the request.
     * Responses:
     *  - 200: Ok
     *  - 400: The request body cannot be read, a field is longer than its limit or `email` is malformed, neither `portalName` nor `tenantId` is given, or no portal matches them
     *  - 403: The method is available on a server installation only
     *  - 401: Unauthorized
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeStatus Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-status/
     *
     *
     * @param tenantModel  (optional)
     * @return [PortalStatusResponseDto]
     */
    @PUT("apisystem/portal/status")
    suspend fun changeStatus(@Body tenantModel: TenantModel? = null): Response<PortalStatusResponseDto>

    /**
     * POST apisystem/portal/validateportalname
     * Validate the portal name
     * Checks if the specified name is available to create a portal.
     * Responses:
     *  - 200: Ok
     *  - 400: The request body cannot be read, a field is longer than its limit or `email` is malformed, or `portalName` is empty, already taken, too short or holds characters a portal address may not have, or could not be checked
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for checkExistingNamePortal Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-existing-name-portal/
     *
     *
     * @param tenantModel  (optional)
     * @return [PortalNameValidationResponseDto]
     */
    @POST("apisystem/portal/validateportalname")
    suspend fun checkExistingNamePortal(@Body tenantModel: TenantModel? = null): Response<PortalNameValidationResponseDto>

    /**
     * POST apisystem/portal/licensequota/report
     * Generate the Document Server license quota report
     * Generates the Document Server license quota report.  Raises the `file.created` webhook for the report file it saves into the caller's personal section, unless there is no license quota data to report.
     * Responses:
     *  - 200: URL to the xlsx report file
     *  - 403: The method is available on a server installation only
     *  - 401: Unauthorized
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createDocumentServerLicenseQuotaReport Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-document-server-license-quota-report/
     *
     *
     * @param useCache  (optional, default to true)
     * @return [LicenseQuotaReportResponseDto]
     */
    @POST("apisystem/portal/licensequota/report")
    suspend fun createDocumentServerLicenseQuotaReport(@Query("useCache") useCache: kotlin.Boolean? = true): Response<LicenseQuotaReportResponseDto>

    /**
     * GET apisystem/portal/licensequota
     * Get an Document Server license quota
     * Returns an Document Server license quota.
     * Responses:
     *  - 200: Ok
     *  - 403: The method is available on a server installation only
     *  - 401: Unauthorized
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getDocumentServerLicenseQuota Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-document-server-license-quota/
     *
     *
     * @param useCache  (optional, default to true)
     * @return [LicenseQuotaResponseDto]
     */
    @GET("apisystem/portal/licensequota")
    suspend fun getDocumentServerLicenseQuota(@Query("useCache") useCache: kotlin.Boolean? = true): Response<LicenseQuotaResponseDto>

    /**
     * GET apisystem/portal/get
     * Get portals
     * Returns a list of all the portals registered for the user with the email address specified in the request.
     * Responses:
     *  - 200: Ok
     *  - 400: A query value is longer than its limit or `email` is malformed
     *  - 403: The method is available on a server installation only
     *  - 500: A server failure while reading the portals or their statistics
     *  - 401: Unauthorized
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortals Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portals/
     *
     *
     * @param portalName The portal name. (optional)
     * @param tenantId The tenant ID. (optional)
     * @param affiliateId The affiliate ID. (optional)
     * @param partnerId The partner ID. (optional)
     * @param campaign The portal campaign. (optional)
     * @param firstName The first name of the portal owner. (optional)
     * @param email The email address of the portal owner. (optional)
     * @param industry The tenant industry. (optional)
     * @param language The portal language. (optional)
     * @param lastName The last name of the portal owner. (optional)
     * @param module The name for the storage module to be configured. (optional)
     * @param password The password of the portal owner. (optional)
     * @param passwordHash The password hash. (optional)
     * @param phone The phone numberr of the portal owner. (optional)
     * @param recaptchaResponse The user's response to the CAPTCHA challenge. (optional)
     * @param recaptchaType The type of CAPTCHA validation used. (optional)
     * @param region The portal region. (optional)
     * @param awsRegion The portal AWS region. (optional)
     * @param status The tenant status. (optional)
     * @param skipWelcome Specifies whether to send the welcome email to the user or not. (optional)
     * @param timeZoneName The portal time zone name. (optional)
     * @param spam Specifies if the ONLYOFFICE newsletter is allowed or not. (optional)
     * @param calls Specifies if the calls are available for the current tenant or not. (optional)
     * @param appKey The application key. (optional)
     * @param limitedAccessSpace Specifies whether the access to the space management is limited or not. (optional)
     * @param thirdPartyProfile The serialized third party profile. (optional)
     * @param provider The type of authentication provider (e.g., internal, Google, Azure). (optional)
     * @param accessToken The access token used for authentication with external providers. (optional)
     * @param codeOAuth The authorization code used for obtaining OAuth tokens. (optional)
     * @param statistics  (optional)
     * @return [PortalListResponseDto]
     */
    @GET("apisystem/portal/get")
    suspend fun getPortals(@Query("portalName") portalName: kotlin.String? = null, @Query("tenantId") tenantId: kotlin.Int? = null, @Query("affiliateId") affiliateId: kotlin.String? = null, @Query("partnerId") partnerId: kotlin.String? = null, @Query("campaign") campaign: kotlin.String? = null, @Query("firstName") firstName: kotlin.String? = null, @Query("email") email: kotlin.String? = null, @Query("industry") industry: kotlin.Int? = null, @Query("language") language: kotlin.String? = null, @Query("lastName") lastName: kotlin.String? = null, @Query("module") module: kotlin.String? = null, @Query("password") password: kotlin.String? = null, @Query("passwordHash") passwordHash: kotlin.String? = null, @Query("phone") phone: kotlin.String? = null, @Query("recaptchaResponse") recaptchaResponse: kotlin.String? = null, @Query("recaptchaType") recaptchaType: RecaptchaType? = null, @Query("region") region: kotlin.String? = null, @Query("awsRegion") awsRegion: kotlin.String? = null, @Query("status") status: TenantStatus? = null, @Query("skipWelcome") skipWelcome: kotlin.Boolean? = null, @Query("timeZoneName") timeZoneName: kotlin.String? = null, @Query("spam") spam: kotlin.Boolean? = null, @Query("calls") calls: kotlin.Boolean? = null, @Query("appKey") appKey: kotlin.String? = null, @Query("limitedAccessSpace") limitedAccessSpace: kotlin.Boolean? = null, @Query("thirdPartyProfile") thirdPartyProfile: kotlin.String? = null, @Query("provider") provider: kotlin.String? = null, @Query("accessToken") accessToken: kotlin.String? = null, @Query("codeOAuth") codeOAuth: kotlin.String? = null, @Query("statistics") statistics: kotlin.Boolean? = null): Response<PortalListResponseDto>

    /**
     * POST apisystem/portal/provision
     * Provision a portal with an OAuth provider
     * Registers a new portal and immediately configures the specified OAuth provider, so the owner can sign in  without a password. Supports any provider registered in the system.  Provider keys are matched to the consumer's managed keys by conventional suffix (clientId, clientSecret,  baseUrl, redirectUrl/redirectUri).
     * Responses:
     *  - 200: Ok
     *  - 400: The request body cannot be read, a field is longer than its limit or `email` is malformed, `provisionProvider` or its `name`, `clientId` or `clientSecret` is missing, `email` is empty, the provider is not a known sign-in provider, the first or last name is not a valid user name, the portal address is already taken, no free portal address could be generated, too many registrations came from this network address, the reCAPTCHA response is invalid, or `password` does not meet the password policy
     *  - 500: A server failure while saving the portal or in a step after it, such as sending the welcome email; a portal saved before the failure stays registered
     *  - 401: Unauthorized
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for provision Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/provision/
     *
     *
     * @param provisionPortalRequestDto  (optional)
     * @return [PortalRegistrationResponseDto]
     */
    @Deprecated("This api was deprecated")
    @POST("apisystem/portal/provision")
    suspend fun provision(@Body provisionPortalRequestDto: ProvisionPortalRequestDto? = null): Response<PortalRegistrationResponseDto>

    /**
     * POST apisystem/portal/register
     * Register a portal
     * Creates a portal with its owner account from the request body. The answer has a sign-in link for the owner in  `reference` and the new portal in `tenant`. The call changes data. Do not repeat it. A repeated call with the  same `portalName` returns 400. The call returns 400 if a field is invalid or too long. A password that breaks  the password policy also returns 400. It also returns 400 for a taken portal name or a wrong reCAPTCHA  response. Too many registrations from one network address also return 400. If the server fails while saving  the portal or after it, the call returns 500. A portal saved before that failure stays registered.
     * Responses:
     *  - 200: Ok
     *  - 400: The request body cannot be read, a field is longer than its limit or `email` is malformed, `email` is empty, the password does not meet the password policy, the first name is empty or the first and last names do not form a valid user name, the portal address is already taken, no free portal address could be generated, too many registrations came from this network address, or the reCAPTCHA response is invalid
     *  - 500: A server failure while saving the portal or in a step after it, such as sending the welcome email; a portal saved before the failure stays registered
     *  - 401: Unauthorized
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for register Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/register/
     *
     *
     * @param tenantModel  (optional)
     * @return [PortalRegistrationResponseDto]
     */
    @POST("apisystem/portal/register")
    suspend fun register(@Body tenantModel: TenantModel? = null): Response<PortalRegistrationResponseDto>

    /**
     * POST apisystem/portal/registerbyemail
     * Register a portal by email
     * Registers a new portal by email with the parameters specified in the request.
     * Responses:
     *  - 200: Ok
     *  - 400: The request body cannot be read, a field is longer than its limit or `email` is malformed, `email` is empty and no third-party profile supplied one, `password` does not meet the password policy, the portal address is already taken, no free portal address could be generated, or too many registrations came from this network address
     *  - 500: A server failure while saving the portal or in a step after it, such as sending the welcome email; a portal saved before the failure stays registered
     *  - 401: Unauthorized
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for registerByEmail Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-email/
     *
     *
     * @param tenantModel  (optional)
     * @return [PortalRegistrationResponseDto]
     */
    @POST("apisystem/portal/registerbyemail")
    suspend fun registerByEmail(@Body tenantModel: TenantModel? = null): Response<PortalRegistrationResponseDto>

    /**
     * POST apisystem/portal/registerbyoauth
     * Register a portal by OAuth
     * Registers a new portal by OAuth with the parameters specified in the request.
     * Responses:
     *  - 200: Ok
     *  - 400: The request body cannot be read, a field is longer than its limit or `email` is malformed, `provider` is empty, `accessToken` and `codeOAuth` are both empty, the provider returned no profile or no email address, `password` does not meet the password policy, the portal address is already taken, no free portal address could be generated, or too many registrations came from this network address
     *  - 500: A server failure while saving the portal or in a step after it, such as sending the welcome email; a portal saved before the failure stays registered
     *  - 401: Unauthorized
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for registerByOAuth Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-oauth/
     *
     *
     * @param tenantModel  (optional)
     * @return [PortalRegistrationResponseDto]
     */
    @POST("apisystem/portal/registerbyoauth")
    suspend fun registerByOAuth(@Body tenantModel: TenantModel? = null): Response<PortalRegistrationResponseDto>

    /**
     * DELETE apisystem/portal/remove
     * Remove a portal
     * Deletes a portal with a name specified in the request.
     * Responses:
     *  - 200: Ok
     *  - 400: A query value is longer than its limit or `email` is malformed, neither `portalName` nor `tenantId` is given, no portal matches them, or the portal is the last one with full space access
     *  - 403: The method is available on a server installation only
     *  - 401: Unauthorized
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for remove Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove/
     *
     *
     * @param portalName The portal name. (optional)
     * @param tenantId The tenant ID. (optional)
     * @param affiliateId The affiliate ID. (optional)
     * @param partnerId The partner ID. (optional)
     * @param campaign The portal campaign. (optional)
     * @param firstName The first name of the portal owner. (optional)
     * @param email The email address of the portal owner. (optional)
     * @param industry The tenant industry. (optional)
     * @param language The portal language. (optional)
     * @param lastName The last name of the portal owner. (optional)
     * @param module The name for the storage module to be configured. (optional)
     * @param password The password of the portal owner. (optional)
     * @param passwordHash The password hash. (optional)
     * @param phone The phone numberr of the portal owner. (optional)
     * @param recaptchaResponse The user's response to the CAPTCHA challenge. (optional)
     * @param recaptchaType The type of CAPTCHA validation used. (optional)
     * @param region The portal region. (optional)
     * @param awsRegion The portal AWS region. (optional)
     * @param status The tenant status. (optional)
     * @param skipWelcome Specifies whether to send the welcome email to the user or not. (optional)
     * @param timeZoneName The portal time zone name. (optional)
     * @param spam Specifies if the ONLYOFFICE newsletter is allowed or not. (optional)
     * @param calls Specifies if the calls are available for the current tenant or not. (optional)
     * @param appKey The application key. (optional)
     * @param limitedAccessSpace Specifies whether the access to the space management is limited or not. (optional)
     * @param thirdPartyProfile The serialized third party profile. (optional)
     * @param provider The type of authentication provider (e.g., internal, Google, Azure). (optional)
     * @param accessToken The access token used for authentication with external providers. (optional)
     * @param codeOAuth The authorization code used for obtaining OAuth tokens. (optional)
     * @return [PortalRemovalResponseDto]
     */
    @DELETE("apisystem/portal/remove")
    suspend fun remove(@Query("portalName") portalName: kotlin.String? = null, @Query("tenantId") tenantId: kotlin.Int? = null, @Query("affiliateId") affiliateId: kotlin.String? = null, @Query("partnerId") partnerId: kotlin.String? = null, @Query("campaign") campaign: kotlin.String? = null, @Query("firstName") firstName: kotlin.String? = null, @Query("email") email: kotlin.String? = null, @Query("industry") industry: kotlin.Int? = null, @Query("language") language: kotlin.String? = null, @Query("lastName") lastName: kotlin.String? = null, @Query("module") module: kotlin.String? = null, @Query("password") password: kotlin.String? = null, @Query("passwordHash") passwordHash: kotlin.String? = null, @Query("phone") phone: kotlin.String? = null, @Query("recaptchaResponse") recaptchaResponse: kotlin.String? = null, @Query("recaptchaType") recaptchaType: RecaptchaType? = null, @Query("region") region: kotlin.String? = null, @Query("awsRegion") awsRegion: kotlin.String? = null, @Query("status") status: TenantStatus? = null, @Query("skipWelcome") skipWelcome: kotlin.Boolean? = null, @Query("timeZoneName") timeZoneName: kotlin.String? = null, @Query("spam") spam: kotlin.Boolean? = null, @Query("calls") calls: kotlin.Boolean? = null, @Query("appKey") appKey: kotlin.String? = null, @Query("limitedAccessSpace") limitedAccessSpace: kotlin.Boolean? = null, @Query("thirdPartyProfile") thirdPartyProfile: kotlin.String? = null, @Query("provider") provider: kotlin.String? = null, @Query("accessToken") accessToken: kotlin.String? = null, @Query("codeOAuth") codeOAuth: kotlin.String? = null): Response<PortalRemovalResponseDto>

    /**
     * POST apisystem/portal/signin
     * Sign in to the portal
     * Returns the portals of the installation where an account has the email address and password hash of the body.  Each item has a sign-in link for that portal. With a third-party profile in the body, the call lists the portals  of that profile instead. Anyone can call it without signing in. The call changes no data and does not sign the  caller in. It counts each call as an attempt of the network address. After too many attempts, the call needs a  reCAPTCHA response. Without  one, the call returns 403. With a wrong one, it returns 401. If no portal has an account with these  credentials, the call returns 401. If `email` or `passwordHash` is empty, the call returns 400.
     * Responses:
     *  - 200: Ok
     *  - 400: The request body cannot be read, a field is longer than its limit or `email` is malformed, or no third-party profile was resolved and `email` or `passwordHash` is empty
     *  - 401: No portal has an account with this email address and password hash, or too many attempts came from this network address and the reCAPTCHA response is invalid
     *  - 403: Too many attempts came from this network address and no reCAPTCHA response was sent
     *  - 500: A server failure while looking up the portals
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for signInToPortal Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/sign-in-to-portal/
     *
     *
     * @param tenantModel  (optional)
     * @return [PortalSignInResponseDto]
     */
    @POST("apisystem/portal/signin")
    suspend fun signInToPortal(@Body tenantModel: TenantModel? = null): Response<PortalSignInResponseDto>

}
