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

import onlyoffice.docspace.api.sdk.models.CspRequestDto
import onlyoffice.docspace.api.sdk.models.CspWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse

interface CSPApi {
    /**
     * POST api/2.0/security/csp
     * Configure CSP settings
     * Replaces the list of external domains that the Content Security Policy of the portal trusts. It returns the  stored list and the policy header of the portal. It also returns the value for the page of a private item's  link. Send the complete list in `domains`. An empty or omitted list restores the built-in policy of the portal.  Every domain becomes an allowed source for scripts, styles, images, fonts, frames, media, and connections.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. The call changes data for the whole portal, and you can repeat it with the same body. The call returns 400  for an unreadable body, an invalid address, or an entry with non-ASCII characters. It then saves nothing. It  also returns 403 if the built header is larger than the installation allows, 15 KB by default. To read the  current policy, use `GET api/2.0/security/csp`.
     * Responses:
     *  - 200: The stored domains and the policy header the portal now serves
     *  - 400: The request body cannot be read, or an entry of `domains` is not a valid address or holds non-ASCII characters
     *  - 403: The caller does not have the portal-settings right of a DocSpace administrator, or the built policy header exceeds the size allowed for the installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for configureCsp Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/configure-csp/
     *
     *
     * @param cspRequestDto  (optional)
     * @return [CspWrapper]
     */
    @POST("api/2.0/security/csp")
    suspend fun configureCsp(@Body cspRequestDto: CspRequestDto? = null): Response<CspWrapper>

    /**
     * GET api/2.0/security/csp
     * Get CSP settings
     * Returns the Content Security Policy of the portal, with the allowed external domains and the full header  value. It also returns `privateLinkHeader`. That narrower value is for the page of a private item's link.  Anyone can call it without signing in, from any origin. The call is read-only. To skip an unchanged  policy, send the `Last-Modified` value of an earlier answer in `If-Modified-Since`. Send the value exactly  as you got it. If the policy has not changed since then, the call returns 304 with an empty body. With the  `asc_personal_csp` cookie, a signed-in member's header also allows their enabled personal plugins' domains.  A personal plugin that a portal or installation-wide plugin shadows adds no domains. A header that would  grow too large keeps the portal's domains only. A member with the cookie and personal domains never gets  304. Newly loaded pages may get a member's earlier header for up to a day. A re-cached portal header over  the size limit returns 403. The `domains` field and `privateLinkHeader` stay the portal's. The list call  `GET api/2.0/settings/webplugins` without `personal` sets or clears the cookie. Calls with `personal` to  `POST api/2.0/settings/webplugins` and to `PUT` or `DELETE api/2.0/settings/webplugins/{name}` do the same.  To change the allowed domains, use `POST api/2.0/security/csp`, which requires the EditPortalSettings  permission.
     * Responses:
     *  - 200: The allowed domains of the portal and the full policy header: the portal's, or for a signed-in member with the `asc_personal_csp` cookie, the member's own
     *  - 304: The CSP settings have not changed since the `Last-Modified` value sent back in `If-Modified-Since`; the body is empty
     *  - 403: The portal's own policy header is over the size limit when the call caches it again
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCspSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-csp-settings/
     *
     *
     * @return [CspWrapper]
     */
    @GET("api/2.0/security/csp")
    suspend fun getCspSettings(): Response<CspWrapper>

}
