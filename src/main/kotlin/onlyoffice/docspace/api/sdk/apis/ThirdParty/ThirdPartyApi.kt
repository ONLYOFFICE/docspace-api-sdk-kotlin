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


package onlyoffice.docspace.api.sdk.apis.ThirdParty

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.LoginProvider
import onlyoffice.docspace.api.sdk.models.StringWrapper

interface ThirdPartyApi {
    /**
     * GET api/2.0/thirdparty/{provider}
     * Get provider consent URL
     * Returns the OAuth 2.0 consent URL of an external provider as a string. The user opens it in a browser to give  the portal access to their account. First, save the client ID, secret, and redirect URI of the provider with  `POST api/2.0/settings/authservice`. Without them, the URL has no `client_id`, and the provider refuses it.  Any signed-in user can call it. The call is read-only. The URL also asks for the scopes the portal needs, such  as Drive with offline access for Google. Its `state` points to the `thirdparty/{provider}/code` page of the  portal. There, the provider returns the code, or an error if the user declines. Only Google, Dropbox,  DocuSign, Box, OneDrive, WordPress, and GitHub produce a URL. The installation must register each of them. For any  other provider, the call returns 200 with no URL. If the provider is not a valid value, the call returns 400.  With `desktop=true` in the query, the call copies the query string into `state` for the callback. This call  does not exchange the code. To connect a storage account, pass the code as `token` to `POST api/2.0/files/thirdparty`.
     * Responses:
     *  - 200: The consent URL of the provider, ready to be opened in a browser; empty when the requested provider is not one of the seven this operation supports or the installation does not register it
     *  - 400: The `provider` in the path is not one of the login provider names or numbers
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getThirdPartyCode Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-third-party-code/
     *
     *
     * @param provider The provider whose consent screen is wanted. Only Google, Dropbox, Docusign, Box, OneDrive, Wordpress and  Github produce a URL; any other provider is answered with 200 and no URL rather than an error. The provider  credentials have to be saved with `POST api/2.0/settings/authservice` first, or the URL comes back without a  client identifier and the provider refuses it.
     * @return [StringWrapper]
     */
    @GET("api/2.0/thirdparty/{provider}")
    suspend fun getThirdPartyCode(@Path("provider") provider: LoginProvider): Response<StringWrapper>

}
