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
import onlyoffice.docspace.api.sdk.models.NotificationChannelStatusWrapper
import onlyoffice.docspace.api.sdk.models.NotificationSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.NotificationSettingsWrapper
import onlyoffice.docspace.api.sdk.models.NotificationType
import onlyoffice.docspace.api.sdk.models.RoomsNotificationSettingsWrapper
import onlyoffice.docspace.api.sdk.models.RoomsNotificationsSettingsRequestDto

interface NotificationsApi {
    /**
     * GET api/2.0/settings/notification/channels
     * Get notification channels
     * Returns the channels this installation can use to deliver notifications, each with `isEnabled`. The channel  names are `email.sender` for letters and `telegram.sender` for Telegram messages. The list describes the  installation and the portal, so every user gets the same answer. Any signed-in user can call it, including a  guest. The call is read-only. A channel appears only if the notification service configures a sender with that  name. An empty list means the configuration names no channel this build supports. The call always reports  `email.sender` as enabled when it is listed. It reports `telegram.sender` as enabled only while the portal  stores a Telegram bot name and token. To store them, use `POST api/2.0/settings/authservice`. An enabled  channel says nothing about the caller. To get Telegram messages, a user also connects their own Telegram  account. To get the link, use `GET api/2.0/settings/telegram/link`. To check the result, use  `GET api/2.0/settings/telegram/check`. To read which kinds of notification a user receives, use  `GET api/2.0/settings/notification/{type}`.
     * Responses:
     *  - 200: The notification channels this installation can deliver through, each with the flag that says whether it is enabled
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getNotificationChannels Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-notification-channels/
     *
     *
     * @return [NotificationChannelStatusWrapper]
     */
    @GET("api/2.0/settings/notification/channels")
    suspend fun getNotificationChannels(): Response<NotificationChannelStatusWrapper>

    /**
     * GET api/2.0/settings/notification/{type}
     * Check notification availability
     * Returns whether one kind of notification is turned on for the calling user. Set the kind in the route `type`.  Kinds 0 and 1 are the new-item badges and the room activity letters. Kinds 2 and 3 are the daily feed digest  and the tips letters. Any signed-in user can call it, including a guest. The call is read-only and reads only  the caller's own settings. Badges are on by default. Kinds 1, 2, and 3 are off until  `POST api/2.0/settings/notification` turns them on. The call returns 400 if `type` is not one of these kinds.  To list the muted rooms, use `GET api/2.0/settings/notification/rooms`. To list the delivery channels, use  `GET api/2.0/settings/notification/channels`.
     * Responses:
     *  - 200: The notification kind that was asked for together with the flag that says whether it is switched on for the calling user
     *  - 400: The `type` is not one of the notification kinds 0-3
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getNotificationSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-notification-settings/
     *
     *
     * @param type The kind of notification being asked about. A value outside the defined set fails the call rather than  falling back to a default.
     * @return [NotificationSettingsWrapper]
     */
    @GET("api/2.0/settings/notification/{type}")
    suspend fun getNotificationSettings(@Path("type") type: NotificationType): Response<NotificationSettingsWrapper>

    /**
     * GET api/2.0/settings/notification/rooms
     * Get muted rooms
     * Returns the IDs of the rooms the calling user has muted, as `disabledRooms`. Any signed-in user can call it,  including a guest. The call is read-only and reads only the caller's own list. An empty list means no room is  muted. The list is in the order the rooms were added, without paging. It holds the IDs as  `POST api/2.0/settings/notification/rooms` stored them. So it can hold numeric portal room IDs and string IDs  of third-party rooms. An ID stays in the list after its room is deleted. For a muted room, the portal leaves  its activity out of the hourly room digest and the daily feed. It also skips that room's immediate letters.  The Files responses hide its new-item counters. Muting a room changes nothing for its other members. To turn  whole kinds of notification on or off, use `POST api/2.0/settings/notification`.
     * Responses:
     *  - 200: The identifiers of the rooms the calling user has silenced
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getRoomsNotificationSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-notification-settings/
     *
     *
     * @return [RoomsNotificationSettingsWrapper]
     */
    @GET("api/2.0/settings/notification/rooms")
    suspend fun getRoomsNotificationSettings(): Response<RoomsNotificationSettingsWrapper>

    /**
     * POST api/2.0/settings/notification
     * Set notification status
     * Turns one kind of notification on or off for the calling user. Kinds 0 and 1 of `type` are the new-item badges  and the room activity letters. Kinds 2 and 3 are the daily feed digest and the tips letters. Any signed-in  user can call it, including a guest. It changes data only in the caller's own settings. You can repeat it  with the same body. With badges off, the Files responses show `new` as 0 and mark files as muted. With room  activity off, the hourly room digest and immediate room letters, such as mentions, stop. Turning off  kind 2 or 3 stops the daily digest or the tips letters. The call returns the request as sent, not the stored  state. If `type` is not one of these kinds, the call stores nothing but still returns it. So check the result  with `GET api/2.0/settings/notification/{type}`. The call returns 400 if the body cannot be read or has no  `type`. To mute a single room, use `POST api/2.0/settings/notification/rooms`.
     * Responses:
     *  - 200: The notification kind and state as they were sent in the request
     *  - 400: The request body cannot be read or has no `type`
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setNotificationSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-notification-settings/
     *
     *
     * @param notificationSettingsRequestDto  (optional)
     * @return [NotificationSettingsWrapper]
     */
    @POST("api/2.0/settings/notification")
    suspend fun setNotificationSettings(@Body notificationSettingsRequestDto: NotificationSettingsRequestDto? = null): Response<NotificationSettingsWrapper>

    /**
     * POST api/2.0/settings/notification/rooms
     * Mute or unmute a room
     * Mutes or unmutes one room for the calling user. Set `mute` to true to mute the room, or to false to unmute it.  Any signed-in user can call it, including a guest. It changes data only in the caller's own list. One call  changes one room. A repeated call with the same body changes nothing. Name the room in `roomsId`, as a numeric  portal room ID or a string ID of a third-party room. The call checks neither that the room exists nor that the  caller can access it. So it stores a mistyped ID as sent. For a muted room, the portal leaves its activity out  of the hourly room digest and the daily feed. It also skips that room's immediate letters. The Files responses  hide its new-item counters. They stop offering the `mute` action on rooms when badges, room activity, and the  daily feed are all off. This call still works then. It returns the whole updated list, like  `GET api/2.0/settings/notification/rooms`.
     * Responses:
     *  - 200: The identifiers of the rooms the calling user has silenced, as the list stands after the change
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setRoomsNotificationStatus Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-rooms-notification-status/
     *
     *
     * @param roomsNotificationsSettingsRequestDto  (optional)
     * @return [RoomsNotificationSettingsWrapper]
     */
    @POST("api/2.0/settings/notification/rooms")
    suspend fun setRoomsNotificationStatus(@Body roomsNotificationsSettingsRequestDto: RoomsNotificationsSettingsRequestDto? = null): Response<RoomsNotificationSettingsWrapper>

}
