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

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.OwnerChangeInstructionsWrapper
import onlyoffice.docspace.api.sdk.models.OwnerIdSettingsRequestDto

interface OwnerApi {
    /**
     * POST api/2.0/settings/owner
     * Start the portal owner change
     * Starts moving the portal to another owner. The portal sends a confirmation letter to the portal owner's email  address. Ownership moves only after `PUT api/2.0/settings/owner` with the link from this letter. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. A DocSpace  admin who is not the portal owner gets 200 with `status` 0 and a refusal text. The call also returns `status` 0  for an unknown or inactive new owner. So read `status`, not the HTTP code. On success, `status` is 1. The  `message` then shows the owner's address as an HTML `mailto:` link. Do not repeat the call. Each successful call  sends a new letter with a new link. Earlier links keep working until ownership moves. A link works for seven days  by default. The call returns 400 if `ownerId` is missing or the owner's email address is not confirmed. To check  the address, read `activationStatus` from `GET api/2.0/people/@self`. It also returns 403 if the new owner is a  guest. To change a user type instead, use `PUT api/2.0/people/type/{type}`.
     * Responses:
     *  - 200: The outcome of the request: `status` 1 with the address the instructions were sent to, or `status` 0 with a localized refusal when the transfer cannot be started
     *  - 400: The request body cannot be read or has no `ownerId`, or the portal owner's own email address has not been confirmed yet, so no instructions can be sent
     *  - 403: The caller does not hold the portal-settings right of a DocSpace administrator, or the user named as the new owner is a guest
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendOwnerChangeInstructions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-owner-change-instructions/
     *
     *
     * @param ownerIdSettingsRequestDto  (optional)
     * @return [OwnerChangeInstructionsWrapper]
     */
    @POST("api/2.0/settings/owner")
    suspend fun sendOwnerChangeInstructions(@Body ownerIdSettingsRequestDto: OwnerIdSettingsRequestDto? = null): Response<OwnerChangeInstructionsWrapper>

    /**
     * PUT api/2.0/settings/owner
     * Confirm the portal owner change
     * Completes the portal owner change that `POST api/2.0/settings/owner` started. The user in `ownerId` becomes the  portal owner. Sign the request with the confirmation link from that letter, not with a session. A signed-in  caller without this link gets 403, even the portal owner. A caller with neither a session nor this link gets  401. Pass the link's `type`, `key`, `uid`, and `encemail` parameters in the `confirm` header. An invalid or  expired link returns 401. A link expires after seven days by default. It also becomes invalid when its address  no longer belongs to the portal owner. A deleted or disabled `uid` account has the same effect. To check that  the link still works, use `POST api/2.0/authentication/confirm`. The call changes data, and a repeated call with  the same link returns 401. If the new owner is not a DocSpace admin yet, the call makes them one first. The  previous owner keeps their account and role but loses the owner's rights. The call returns no body. To read the  new `ownerId`, use `GET api/2.0/settings` as a signed-in user. After this call, a new transfer needs the new  owner. If no user has the ID in `ownerId`, the call returns 404. If the new owner is a guest or not active, the  call returns 403. It also returns 403 if the `encemail` of the link does not name the portal owner. If  promoting the new owner needs a paid seat that the portal lacks, the call returns 402. It also returns 402 in  that case if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. Then ownership does  not move. Without `ownerId`, the call returns 400.
     * Responses:
     *  - 200: The portal owner has been changed to the user named in the request
     *  - 400: The request body cannot be read or has no `ownerId`
     *  - 401: The caller is not signed in and sent no owner change link, or the link is invalid or expired, its address no longer belongs to the portal owner, or its `uid` account is deleted or disabled
     *  - 402: The user named as the new owner is a regular user, and promoting them to DocSpace administrator needs a paid seat the portal has run out of, or the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows
     *  - 403: The caller is signed in but sent no owner change link, whatever their role, or sent a valid confirmation link of another type; the user in `ownerId` is a guest or not active; or the `encemail` of the link does not name the portal owner
     *  - 404: No user has the ID in `ownerId`
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updatePortalOwner Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-portal-owner/
     *
     *
     * @param ownerIdSettingsRequestDto  (optional)
     * @return [Unit]
     */
    @PUT("api/2.0/settings/owner")
    suspend fun updatePortalOwner(@Body ownerIdSettingsRequestDto: OwnerIdSettingsRequestDto? = null): Response<Unit>

}
