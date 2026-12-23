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

import onlyoffice.docspace.api.sdk.models.ActiveConnectionsWrapper
import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringWrapper

interface ActiveConnectionsApi {
    /**
     * GET api/2.0/security/activeconnections
     * Get active connections
     * Returns the active connections of the calling user on this portal. Each item is an active sign-in from the last  year, except one case without a cookie. Any signed-in user can call it, including a guest. The list never shows  other users' connections, even to a DocSpace admin. The call is read-only. Items come newest first. If the  request has a portal cookie, its connection comes first. That item shows the browser, platform, IP address, and  location of this request. The `loginEvent` field holds the ID of that connection. Without the cookie, for  example with a token in the `Authorization` header, `loginEvent` is 0. Then, if the user has no active  connections, the list has one item for this request. To end one connection, pass its `id` to `PUT  api/2.0/security/activeconnections/logout/{loginEventId}`.
     * Responses:
     *  - 200: The caller's active connections, newest sign-in first, with `loginEvent` pointing at the connection the request itself was made with
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAllActiveConnections Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-active-connections/
     *
     *
     * @return [ActiveConnectionsWrapper]
     */
    @GET("api/2.0/security/activeconnections")
    suspend fun getAllActiveConnections(): Response<ActiveConnectionsWrapper>

    /**
     * PUT api/2.0/security/activeconnections/logout/{loginEventId}
     * Log out one connection
     * Ends one active connection of a user on this portal.  Its token and cookie stop working, and this cannot be undone.  Other connections stay open.  Take `loginEventId` from the `id` of an item of `GET api/2.0/security/activeconnections`.  The `loginEvent` field of that call shows your own connection, so you can avoid ending it.  Any signed-in user can end their own connections, including a guest.  Only a DocSpace admin can end a connection of another user.  Other callers get 403.  The call returns `true` when it ended the connection.  It returns `false` if this portal has no such active connection or the call failed.  So a repeated call returns `false`.  To end all other connections in one call, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`.
     * Responses:
     *  - 200: `true` when the connection was open and has been closed, `false` when this portal has no such active connection or the attempt failed
     *  - 403: The caller is not a DocSpace administrator and the connection belongs to another user
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for logOutActiveConnection Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-active-connection/
     *
     *
     * @param loginEventId The sign-in to act on, by login event ID. Take it from the `id` of an item of  `GET api/2.0/security/activeconnections`, which also marks the connection the caller is using, so a client  can avoid picking its own.
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/security/activeconnections/logout/{loginEventId}")
    suspend fun logOutActiveConnection(@Path("loginEventId") loginEventId: kotlin.Int): Response<BooleanWrapper>

    /**
     * PUT api/2.0/security/activeconnections/logoutallchangepassword
     * Log out and reset password
     * Ends all active connections of the calling user and returns a link to set a new password.  Use it after a suspicious sign-in.  Any signed-in user can call it for their own account, including a guest.  To end the connections of another user, use `PUT api/2.0/security/activeconnections/logoutall/{userId}`.  Every token and cookie issued to the user before the call stops working.  This cannot be undone.  The response sets a new auth cookie, so a cookie-based caller stays signed in.  The call does not change the password or email the link.  The link opens the page that sets the new password through `PUT api/2.0/people/{userId}/password`.  You can repeat the call, but each call makes the earlier link invalid.  Repeat it with the new cookie, not with the first token.  If the call fails, it still returns 200 with an empty result, so call it again.
     * Responses:
     *  - 200: The URL the user has to open to set a new password, or an empty result when the operation failed
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for logOutAllActiveConnectionsChangePassword Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-active-connections-change-password/
     *
     *
     * @return [StringWrapper]
     */
    @PUT("api/2.0/security/activeconnections/logoutallchangepassword")
    suspend fun logOutAllActiveConnectionsChangePassword(): Response<StringWrapper>

    /**
     * PUT api/2.0/security/activeconnections/logoutall/{userId}
     * Log out a user everywhere
     * Ends all active connections of one portal user.  Every token and cookie issued to that user before the call stops working.  This cannot be undone.  Any signed-in user can end their own connections, including a guest.  Only a DocSpace admin can end the connections of another user.  Other callers get 403.  You can repeat the call.  A user with no connections, or an unknown ID, also returns 200.  The response has no body.  If callers end their own connections, the response sets a new auth cookie, so they stay signed in.  The account stays active, and the password stays valid.  To keep the current connection, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`.
     * Responses:
     *  - 200: The connections of that user have been closed; the response carries no content
     *  - 403: The caller is not a DocSpace administrator and the ID in the path is not their own
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for logOutAllActiveConnectionsForUser Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-active-connections-for-user/
     *
     *
     * @param userId The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. Acting on an account  other than the caller's own generally needs administrator rights.
     * @return [Unit]
     */
    @PUT("api/2.0/security/activeconnections/logoutall/{userId}")
    suspend fun logOutAllActiveConnectionsForUser(@Path("userId") userId: java.util.UUID): Response<Unit>

    /**
     * PUT api/2.0/security/activeconnections/logoutallexceptthis
     * Log out other connections
     * Ends all active connections of the calling user except the connection of this request.  Any signed-in user can call it, including a guest.  The call keeps the connection in the portal cookie of the request.  Without the cookie, for example with a token in the `Authorization` header, it ends every connection.  To see which connection stays, first read `loginEvent` of `GET api/2.0/security/activeconnections`.  The tokens and cookies of the ended connections stop working.  This cannot be undone, but you can repeat the call.  It returns the display name of the calling user.  If the call fails, it still returns 200 with an empty result.  Then you cannot tell which connections it ended.
     * Responses:
     *  - 200: The display name of the calling user, or an empty result when the operation failed
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for logOutAllExceptThisConnection Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-except-this-connection/
     *
     *
     * @return [StringWrapper]
     */
    @PUT("api/2.0/security/activeconnections/logoutallexceptthis")
    suspend fun logOutAllExceptThisConnection(): Response<StringWrapper>

}
