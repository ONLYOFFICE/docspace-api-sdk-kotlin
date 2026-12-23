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

import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.TelegramStatusWrapper

interface TelegramApi {
    /**
     * GET api/2.0/settings/telegram/check
     * Check the Telegram connection
     * Returns whether the current user's account is linked to the portal's Telegram bot. Linking needs a bot that  `POST api/2.0/settings/authservice` configures for the portal. Any signed-in user can call it, including a  guest. The call is read-only and covers only the caller's own account. The `status` field is `unlinked`,  `linked`, or `linking`. The value `linking` means the user got a registration link but has not opened it in  Telegram yet. This state ends when the user opens the link or the link expires. The `username` field is  filled only when `status` is `linked`. To start linking, use `GET api/2.0/settings/telegram/link`. To remove  a link, use `DELETE api/2.0/settings/telegram/link`.
     * Responses:
     *  - 200: The current user's Telegram link state, with the username filled in only when linked
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for checkTelegram Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-telegram/
     *
     *
     * @return [TelegramStatusWrapper]
     */
    @GET("api/2.0/settings/telegram/check")
    suspend fun checkTelegram(): Response<TelegramStatusWrapper>

    /**
     * GET api/2.0/settings/telegram/link
     * Get the Telegram link
     * Returns the personal `t.me` link that connects the current user's account to the portal's Telegram bot. After  linking, the portal can send the user notifications in Telegram. Linking needs a bot that  `POST api/2.0/settings/authservice` configures for the portal. Without a bot name, the call returns an empty  link. Any signed-in user can call it, including a guest. The call changes data. If the user has no valid registration token, it issues a new one. A repeated call  returns the same link while the token is valid. The token expires in 20 minutes by default. After that, call  this operation again for a new link. The user completes linking by opening the link in Telegram. Then poll  `GET api/2.0/settings/telegram/check` until `status` is `linked`. To remove a link, use  `DELETE api/2.0/settings/telegram/link`.
     * Responses:
     *  - 200: A `t.me` deep link that connects the caller's account to the portal's Telegram bot
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for linkTelegram Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-telegram/
     *
     *
     * @return [StringWrapper]
     */
    @GET("api/2.0/settings/telegram/link")
    suspend fun linkTelegram(): Response<StringWrapper>

    /**
     * DELETE api/2.0/settings/telegram/link
     * Unlink Telegram
     * Deletes the link between the current user's account and the portal's Telegram bot. After this call, the  portal no longer sends the user notifications in Telegram. Any signed-in user can call it, including a guest.  The call deletes only the caller's own link, and other members keep theirs. The call changes data, and you can  repeat it. It returns `true` both when it deleted a link and when there was none. The chat stays in the user's  Telegram. The bot settings of the portal and the other notification channels do not change. To list the channels of the portal, use `GET api/2.0/settings/notification/channels`. To link the  account again, use `GET api/2.0/settings/telegram/link`.
     * Responses:
     *  - 200: Always `true` once the caller has no link to the Telegram bot
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unlinkTelegram Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-telegram/
     *
     *
     * @return [BooleanWrapper]
     */
    @DELETE("api/2.0/settings/telegram/link")
    suspend fun unlinkTelegram(): Response<BooleanWrapper>

}
