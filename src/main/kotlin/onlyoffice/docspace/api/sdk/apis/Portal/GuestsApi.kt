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

interface GuestsApi {
    /**
     * GET api/2.0/people/guests/{userId}/share
     * Get a guest sharing link
     * Returns a link that lets another admin add a guest of the caller to their own guest list. Any signed-in user can  call it, except a guest. A guest gets 403. If the caller cannot see the account, the call also returns 403. If  the account is not a guest, the call returns 400. If no account has the ID, the call returns 404. The call is  read-only. It returns a short confirmation link. Give it to the room admin or DocSpace admin who should get the  guest. They accept it with `POST api/2.0/people/guests/share/approve`. The link has a token that expires, so  create it right before use.
     * Responses:
     *  - 200: The shortened confirmation link, as plain text
     *  - 400: The account is not a guest
     *  - 403: The caller is a guest, or is not allowed to see that account
     *  - 404: No account has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getGuestSharingLink Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-guest-sharing-link/
     *
     *
     * @param userId The ID of the guest to be handed over, taken from the route. The account has to exist, has to be a guest, and  has to be one the caller can see.
     * @return [StringWrapper]
     */
    @GET("api/2.0/people/guests/{userId}/share")
    suspend fun getGuestSharingLink(@Path("userId") userId: java.util.UUID): Response<StringWrapper>

}
