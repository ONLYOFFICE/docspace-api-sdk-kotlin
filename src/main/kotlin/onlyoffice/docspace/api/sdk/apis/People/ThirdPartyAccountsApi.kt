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


package onlyoffice.docspace.api.sdk.apis.People

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.AccountInfoArrayWrapper
import onlyoffice.docspace.api.sdk.models.EmployeeWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.LinkAccountRequestDto
import onlyoffice.docspace.api.sdk.models.SignupAccountRequestDto

interface ThirdPartyAccountsApi {
    /**
     * GET api/2.0/people/thirdparty/providers
     * Get third-party providers
     * Returns the third-party identity providers that the portal has turned on. Each item has the URL that starts  sign-in with that provider. Anyone can call it without signing in. The call is read-only. An empty list means  that the portal has no provider turned on. The `linked` field shows if the provider is linked to the account  of the caller. For an anonymous caller, `linked` is always false. The portal sets the order, but a caller in  China gets `weixin` first. If `fromOnly` is set, the call keeps only that provider. The value `openid`  selects `google`. With `inviteView`, the call leaves out the providers that cannot accept an invitation. With  `settingsView` or `inviteView`, the URLs always open in a popup. Otherwise, a URL redirects only for a mobile  browser or the desktop app. To link a provider to your account, use  `PUT api/2.0/people/thirdparty/linkaccount`. To create an account through a provider, use  `POST api/2.0/people/thirdparty/signup`.
     * Responses:
     *  - 200: The enabled providers, each with its login URL and its link state for the caller
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getThirdPartyAuthProviders Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-third-party-auth-providers/
     *
     *
     * @param inviteView Set it to true when the list is rendered on an invitation page: the providers that cannot be used to accept an  invitation, `twitter` and `appleid`, are then left out. It defaults to false, which returns every enabled  provider. (optional)
     * @param settingsView Set it to true when the list is rendered on a settings page, to get login URLs that open in a popup window.  With the default false the URL still opens in a popup for a desktop browser, and switches to a redirect only  for a mobile browser or for the DocSpace desktop application. (optional)
     * @param clientCallback The name of the client-side function the popup calls back when the provider authorization finishes. It is  placed into the returned URLs as they are, and it is only used by the popup mode. (optional)
     * @param fromOnly Keeps only the named provider, compared case-insensitively against the lowercase provider names such as  `google` or `microsoft`; the special value `openid` selects `google`. Omit it to get every enabled provider. (optional)
     * @return [AccountInfoArrayWrapper]
     */
    @GET("api/2.0/people/thirdparty/providers")
    suspend fun getThirdPartyAuthProviders(@Query("inviteView") inviteView: kotlin.Boolean? = null, @Query("settingsView") settingsView: kotlin.Boolean? = null, @Query("clientCallback") clientCallback: kotlin.String? = null, @Query("fromOnly") fromOnly: kotlin.String? = null): Response<AccountInfoArrayWrapper>

    /**
     * PUT api/2.0/people/thirdparty/linkaccount
     * Link a third-party account
     * Links a third-party identity to the account of the caller. After this call, the account can sign in through  that provider. First, complete the sign-in that a URL of `GET api/2.0/people/thirdparty/providers` starts.  Then pass the `serializedProfile` that this sign-in returns. Any signed-in user can call it. If the portal  tariff does not include third-party sign-in, the call returns 403. A standalone installation always includes  it. The call changes data and returns no body. The call returns 400 if `serializedProfile` is empty, comes  from another portal, or is already linked to an account. It also returns 400 if the sign-in at the provider  ended with an error. So a repeated call returns 400. If the user  cancelled the sign-in at the provider, the call returns 200 and links nothing. To check the link, read  `linked` in `GET api/2.0/people/thirdparty/providers`. To delete a link, use  `DELETE api/2.0/people/thirdparty/unlinkaccount`.
     * Responses:
     *  - 200: The third-party identity is linked to the calling profile. No content is returned
     *  - 400: The third-party identity is already linked to a portal profile, `serializedProfile` is missing, empty or was issued by another portal, or the sign-in at the provider ended with an error
     *  - 403: The portal tariff does not include third-party authorization
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for linkThirdPartyAccount Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-third-party-account/
     *
     *
     * @param linkAccountRequestDto  (optional)
     * @return [Unit]
     */
    @PUT("api/2.0/people/thirdparty/linkaccount")
    suspend fun linkThirdPartyAccount(@Body linkAccountRequestDto: LinkAccountRequestDto? = null): Response<Unit>

    /**
     * POST api/2.0/people/thirdparty/signup
     * Sign up with a provider
     * Creates an account from a third-party identity and accepts the invitation of `key`. So a person can join by  signing in with a provider instead of a password. Pass the `serializedProfile` that the provider sign-in  returns. Anyone can call it without signing in. Instead, the call needs the key of a valid invitation link. If  the link is invalid or expired, the call returns 403. The invitation link sets the user type of the new  account. The value of `employeeType` only selects the kind of link to check. The call changes data. If an  account already has this identity or its email, the call links the provider to that account. It then returns  that account. It creates no second one. So a repeated call with a valid key returns the same profile and sends no  emails. If that account is not activated yet, the call returns 403. For a room invitation link, the call also  adds the account to the room. A repeat gives the account the room role of the link again. Each call with a room  link counts as one use of the link. So after the last allowed use of the link, a repeat returns 403. The call  returns 200 with an empty body if the user cancelled the sign-in. The body is also empty if the portal fails to  create the account. So check the body, not only the status. A `weixin` or `nextcloud` identity has no email. For  it, the portal generates an email. The account then stays in the `AutoGenerated` activation state. The call  returns 400 if `key` or `serializedProfile` is missing. A `serializedProfile` from another portal also returns 400. It also  returns 400 if the sign-in at the provider ended with an error. An identity without an email the portal can use  also returns 400. If the room of the invitation link has as many members as the plan allows, the call returns 402.  Raises the `user.created` webhook only when the call creates a new account.
     * Responses:
     *  - 200: The profile linked to the third-party identity, or an empty body when the authorization was cancelled or the profile could not be created
     *  - 400: The request body cannot be read or has no `key` or `serializedProfile`, `serializedProfile` is empty or was issued by another portal, the sign-in at the provider ended with an error, or the identity has no email the portal can use
     *  - 402: The account joins a room through the invitation link, but the portal already has as many room members as its plan allows
     *  - 403: The invitation link is invalid, has expired or has no uses left, or the email already belongs to a profile that has not been activated yet
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for signupThirdPartyAccount Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/signup-third-party-account/
     *
     *
     * @param signupAccountRequestDto  (optional)
     * @return [EmployeeWrapper]
     */
    @POST("api/2.0/people/thirdparty/signup")
    suspend fun signupThirdPartyAccount(@Body signupAccountRequestDto: SignupAccountRequestDto? = null): Response<EmployeeWrapper>

    /**
     * DELETE api/2.0/people/thirdparty/unlinkaccount
     * Unlink a third-party account
     * Deletes the link between the account of the caller and a third-party provider. A later sign-in through that  provider links the account again if the provider returns its email. The account itself stays, with its password.  Any signed-in user can call it. The call changes data and returns no body. If the provider is not linked, the  call changes nothing and returns 200. So you can repeat it. To link the provider again, use `PUT  api/2.0/people/thirdparty/linkaccount`.
     * Responses:
     *  - 200: The third-party identity is no longer linked to the calling profile. No content is returned
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unlinkThirdPartyAccount Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-third-party-account/
     *
     *
     * @param provider The name of the provider to unlink, in the lowercase form `GET api/2.0/people/thirdparty/providers` returns,  such as `google` or `microsoft`. A name that is not linked to the calling profile is accepted and changes  nothing. (optional)
     * @return [Unit]
     */
    @DELETE("api/2.0/people/thirdparty/unlinkaccount")
    suspend fun unlinkThirdPartyAccount(@Query("provider") provider: kotlin.String? = null): Response<Unit>

}
