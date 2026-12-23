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

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.TenantWrapper

interface SettingsApi {
    /**
     * PUT api/2.0/portal/continue
     * Restore a portal
     * Makes a deactivated portal active again, so its users can sign in. Sign the request with the confirmation  token from the second link of the email that `POST api/2.0/portal/suspend` sends. An ordinary sign-in token  does not work here. The call changes data, and you can repeat it. An active portal stays active. The call  returns no data. To check the result, read `status` from `GET api/2.0/portal`. The call cannot bring back a  deleted portal.
     * Responses:
     *  - 200: The portal is active again and its users can sign in; the response carries no content
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for continuePortal Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/continue-portal/
     *
     *
     * @return [Unit]
     */
    @PUT("api/2.0/portal/continue")
    suspend fun continuePortal(): Response<Unit>

    /**
     * DELETE api/2.0/portal/delete
     * Delete a portal
     * Deletes the portal with its rooms, files, accounts, settings, and OAuth apps. Its domain then stops serving  the portal. Sign the request with the confirmation token from the email that `POST api/2.0/portal/delete`  sends. The call also checks that the token belongs to the portal owner. Other callers get 403, including an  ordinary sign-in token. The call cannot be undone, and no operation restores the portal. To keep the content,  first start a backup with `POST api/2.0/backup/startbackup`. The call also works while the portal is unpaid.  Do not repeat it. The portal emails the owner a confirmation. The call returns the absolute URL of a feedback  form to send the owner to. To deactivate the portal instead, use `POST api/2.0/portal/suspend`. On a server  installation, you cannot delete the last space. Spaces with limited access do not count. For the last space,  the call returns 400. If the OAuth service refuses to delete the OAuth apps of the portal, the call returns 403.  If it fails, the call returns 502. In both cases the call keeps the portal.
     * Responses:
     *  - 200: The absolute URL of the feedback form to send the owner of the removed portal to
     *  - 400: On a standalone installation every other space has limited access, so this is the last space with full access
     *  - 403: The account the confirmation link was issued for is not the portal owner, or the OAuth service refused to delete the OAuth apps of the portal
     *  - 502: The OAuth service did not answer or failed when the OAuth apps of the portal were deleted; the portal is not deleted
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deletePortal Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-portal/
     *
     *
     * @return [StringWrapper]
     */
    @DELETE("api/2.0/portal/delete")
    suspend fun deletePortal(): Response<StringWrapper>

    /**
     * GET api/2.0/portal
     * Get portal information
     * Returns the record of the current portal, with its name, alias, owner, language, time zone, status, and dates.  Any signed-in user can call it, including a guest. A caller with the EditPortalSettings permission, which the  portal owner and DocSpace admins have, gets the full record. Other callers get an object with only `tenantId`  filled. So check `tenantAlias` for null first. The call is read-only and also works while the portal is  unpaid. To read the portal settings, use `GET api/2.0/settings`. To read the tariff and the quota, use  `GET api/2.0/portal/tariff` and `GET api/2.0/portal/quota`.
     * Responses:
     *  - 200: The portal record, or an object in which only `tenantId` is filled when the caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortalInformation Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-information/
     *
     *
     * @return [TenantWrapper]
     */
    @GET("api/2.0/portal")
    suspend fun getPortalInformation(): Response<TenantWrapper>

    /**
     * GET api/2.0/portal/path
     * Get a path to the portal
     * Returns the absolute URL of a path on the portal, with the scheme, the current domain, and the virtual root.  Any signed-in user can call it, including a guest. The call is read-only. It does not check the path or the  access of the caller to it. An empty `virtualPath` returns the portal root. The call adds a path that starts  with `/` to the root and resolves `~/` against the virtual root. It returns a value that starts with  `http://`, `https://`, or `mailto:` unchanged. The answer is a JSON string. It has the current domain, so  after a rename the call returns the new domain.
     * Responses:
     *  - 200: The absolute URL that the given portal-relative path resolves to
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getPortalPath Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-path/
     *
     *
     * @param virtualPath The path to resolve. It is taken as it is: an omitted or empty value yields the portal root, a value starting  with `/` is appended to that root, a value starting with `~/` is resolved against the virtual root, and one  that already begins with `http://`, `https://` or `mailto:` is handed back unchanged. Nothing checks that the  path exists or that the caller may open it. (optional)
     * @return [StringWrapper]
     */
    @GET("api/2.0/portal/path")
    suspend fun getPortalPath(@Query("virtualPath") virtualPath: kotlin.String? = null): Response<StringWrapper>

    /**
     * POST api/2.0/portal/delete
     * Send removal instructions
     * Sends the portal owner an email with the link that deletes the portal. This call does not change the portal.  Only the portal owner can call it. Other callers get 403, including a DocSpace admin. The call also works while  the portal is unpaid. By default, a repeated call within 10 minutes of the email sends nothing and returns 200.  A later call sends a new email, and the links of earlier emails keep working for 7 days by default. If the  portal has payments and is not on trial, the email also warns that the subscription stops renewing. The link  signs `DELETE api/2.0/portal/delete`, which deletes the portal and cannot be undone. To deactivate the portal  instead, use `POST api/2.0/portal/suspend`. On a server installation, you cannot delete the last space. Spaces  with limited access do not count. For the last space, the call returns 400.
     * Responses:
     *  - 200: The request is accepted, and the removal letter is queued unless one already went out within the repeat period; nothing about the portal has changed yet and the response carries no content
     *  - 400: On a standalone installation every other space has limited access, so this is the last space with full access
     *  - 403: The caller is not the portal owner or has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendDeleteInstructions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-delete-instructions/
     *
     *
     * @return [Unit]
     */
    @POST("api/2.0/portal/delete")
    suspend fun sendDeleteInstructions(): Response<Unit>

    /**
     * POST api/2.0/portal/suspend
     * Send suspension instructions
     * Sends the portal owner an email with the links that deactivate the portal and make it active again. This call  does not change the portal. Only the portal owner can call it. Other callers get 403, including a DocSpace  admin. The call also works while the portal is unpaid. By default, a repeated call within 10 minutes of the  email sends nothing and returns 200. A later call sends a new email, and the links of earlier emails keep  working. The first link signs `PUT api/2.0/portal/suspend`, and the second signs `PUT api/2.0/portal/continue`.  By default, the first link works for 7 days, and the second never expires. To delete the portal instead, use  `POST api/2.0/portal/delete`. On a server installation, you cannot deactivate the last space. Spaces with  limited access do not count. For the last space, the call returns 400.
     * Responses:
     *  - 200: The request is accepted: the deactivation letter is queued and the request recorded in the audit trail, unless the same letter already went out within the repeat period; the portal itself is still active and the response carries no content
     *  - 400: On a standalone installation every other space has limited access, so this is the last space with full access
     *  - 403: The caller is not the portal owner or has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendSuspendInstructions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-suspend-instructions/
     *
     *
     * @return [Unit]
     */
    @POST("api/2.0/portal/suspend")
    suspend fun sendSuspendInstructions(): Response<Unit>

    /**
     * PUT api/2.0/portal/suspend
     * Deactivate a portal
     * Deactivates the portal. Its users can no longer work in it, and its rooms, files, and accounts stay. Sign the  request with the confirmation token from the first link of the email that `POST api/2.0/portal/suspend` sends.  The call also checks that the token belongs to the portal owner. Other callers get 403, including an ordinary  sign-in token. The call changes data. After it, the portal returns 404 for most calls, and a repeated call also  returns 404. To make the portal active again, use `PUT api/2.0/portal/continue` with the second link of the  email. To delete the portal for good, use `DELETE api/2.0/portal/delete`. On a server installation, you cannot  deactivate the last space. Spaces with limited access do not count. For the last space, the call returns 400.
     * Responses:
     *  - 200: The portal is now suspended, its users can no longer work in it and its content is kept; the response carries no content
     *  - 400: On a standalone installation every other space has limited access, so this is the last space with full access
     *  - 403: The account the confirmation link was issued for is not the portal owner
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for suspendPortal Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/suspend-portal/
     *
     *
     * @return [Unit]
     */
    @PUT("api/2.0/portal/suspend")
    suspend fun suspendPortal(): Response<Unit>

    /**
     * PUT api/2.0/portal/unblock
     * Unblock a portal
     * Unblocks the portal after the retention policy blocked it for a long time without use. Its users can then sign  in again. Sign the request with the confirmation token from the unblocking link in the retention email to the  owner. An ordinary sign-in token gets 403. The call changes data and makes the portal active. It also restarts  the retention count. A repeated call returns 401. It also returns 401 for an invalid link, an earlier block's  link, or a portal that is not blocked. The call returns no data. To check the status, read `tenantStatus` from  `GET api/2.0/settings`, which a blocked portal still answers. A lapsed paid tariff stays unpaid, so renew it  next. The emails of a free portal have no such link, and support unblocks it. The call does not bring back a  deleted portal or one that its owner deactivated. To make a deactivated portal active, use  `PUT api/2.0/portal/continue`.
     * Responses:
     *  - 200: The portal is active again and its users can sign in; the response carries no content
     *  - 401: The unblocking link is invalid, was mailed for an earlier block, or the portal is not blocked
     *  - 403: The call carries an ordinary sign-in token instead of the unblocking link
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unblockPortal Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unblock-portal/
     *
     *
     * @return [Unit]
     */
    @PUT("api/2.0/portal/unblock")
    suspend fun unblockPortal(): Response<Unit>

}
