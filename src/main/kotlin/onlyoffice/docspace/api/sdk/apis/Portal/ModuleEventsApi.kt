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
import onlyoffice.docspace.api.sdk.models.SendModuleEventRequest

interface ModuleEventsApi {
    /**
     * POST api/2.0/portal/moduleevents
     * Send a module event
     * Sends one event from an integration module to the open DocSpace pages of the request host's portal. Set  exactly one addressee, `user` or `room`. With `user`, only that portal user's open sessions receive it. With  `room`, everyone in the portal subscribed to `plugin-{module}-{room}` receives it. Browsers receive the  socket event `plugin:{module}:{event}` with `{ message }`. The key, not the body, sets `{module}`. Anyone  can call it without signing in, with the module key in the `X-Module-Key` header. A missing or unknown key  returns 401. The installation administrator issues each key for a list of portals. A key not allowed for  this portal returns 403. The call only queues the event for delivery and stores nothing. A user with no open  session never sees the event. Each repeated call delivers the event again. If the portal's payment has  lapsed, the call returns 402. If `user` names no active user of this portal, the call returns 404. The call  returns 400 for a missing body, an invalid event or room name, or not exactly one addressee. A body over  64 KB returns 413.
     * Responses:
     *  - 200: The event was handed to the socket service for delivery
     *  - 400: The body is missing, the event or room name is invalid, or there is not exactly one addressee
     *  - 401: The X-Module-Key header is missing or matches no configured module
     *  - 402: The portal's payment has lapsed
     *  - 403: The module key is not allowed for this portal
     *  - 404: No active user of this portal has the given e-mail
     *  - 413: The body is larger than 64 KB
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for sendModuleEvent Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-module-event/
     *
     *
     * @param xModuleKey The secret key the installation administrator issued to the module. It is not a user or portal credential:  the module the event belongs to is the one this key is configured for, so the key is the module's identity. (optional)
     * @param sendModuleEventRequest The event to deliver. (optional)
     * @return [Unit]
     */
    @POST("api/2.0/portal/moduleevents")
    suspend fun sendModuleEvent(@Header("x-Module-Key") xModuleKey: kotlin.String? = null, @Body sendModuleEventRequest: SendModuleEventRequest? = null): Response<Unit>

}
