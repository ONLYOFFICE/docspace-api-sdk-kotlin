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

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringWrapper

interface OAuth2Api {
    /**
     * GET api/2.0/security/oauth2/token
     * Generate JWT token
     * Issues a JWT that identifies the caller to the identity service. That service stores the OAuth2 apps of the  installation. Any signed-in user can call it, including a guest. The token always describes the caller, never  another user. The installation signs it with its own key, and it expires after five minutes. The token  carries the user ID, name, and email, and the portal ID and address. It also says if the caller is a DocSpace  admin or a guest. Last, it says if the developer tools setting opens OAuth2 apps to all users. Send the token  to the identity service in the `x-signature` header. This API does not accept it instead of the token of  `POST api/2.0/authentication`. The call is read-only and returns the token as a plain string. Request a new  token before each exchange instead of storing it.
     * Responses:
     *  - 200: The signed JWT identifying the caller, valid for five minutes
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for generateJwtToken Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/generate-jwt-token/
     *
     *
     * @return [StringWrapper]
     */
    @GET("api/2.0/security/oauth2/token")
    suspend fun generateJwtToken(): Response<StringWrapper>

}
