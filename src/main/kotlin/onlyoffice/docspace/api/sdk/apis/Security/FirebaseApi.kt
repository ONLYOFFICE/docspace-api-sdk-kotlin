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
import onlyoffice.docspace.api.sdk.models.FirebaseDeviceWrapper
import onlyoffice.docspace.api.sdk.models.FirebaseRequestDto

interface FirebaseApi {
    /**
     * POST api/2.0/settings/push/docregisterdevice
     * Register a push device
     * Registers a mobile device of the calling user for push notifications of the Documents app. First get the  device's Firebase token on the device. The call stores the token with the initial `isSubscribed` state. Any  signed-in user can call it, including a guest. Each registration belongs to the caller and the current portal.  The call changes data, and you can repeat it with the same body. If the token is already registered, the call  returns the stored registration unchanged. It then ignores `isSubscribed`. To turn an existing registration on  or off, use `PUT api/2.0/settings/push/docsubscribe`. In the response, `application` is always `doc`. Only a  subscribed device gets room activity messages, such as an invitation to a room or a new document. The  installation also needs Firebase credentials to send them. If `firebaseDeviceToken` is longer than 255  characters, the call returns 400.
     * Responses:
     *  - 200: The stored device registration of the calling user, with the Firebase token, the `doc` application and the subscription state as they are kept
     *  - 400: The request body cannot be read, or `firebaseDeviceToken` is longer than 255 characters
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for docRegisterPusnNotificationDevice Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/doc-register-pusn-notification-device/
     *
     *
     * @param firebaseRequestDto  (optional)
     * @return [FirebaseDeviceWrapper]
     */
    @POST("api/2.0/settings/push/docregisterdevice")
    suspend fun docRegisterPusnNotificationDevice(@Body firebaseRequestDto: FirebaseRequestDto? = null): Response<FirebaseDeviceWrapper>

    /**
     * PUT api/2.0/settings/push/docsubscribe
     * Set push subscription
     * Changes the push subscription of one registered device of the calling user in the Documents app. Send the  device's Firebase token with `isSubscribed` true to turn notifications on, or false to turn them off. First  register the device with `POST api/2.0/settings/push/docregisterdevice`. Any signed-in user can call it,  including a guest. The call matches only registrations of the caller on the current portal. It changes only  the subscription state, never the token. The call changes data, and you can repeat it with the same body. It  returns the updated registration. An empty response means that no registration of the caller has this token.  Then nothing changes, so register the device and call again. A device that is turned off keeps its token but  gets no messages. Other devices of the same account do not change. The kinds of notification an account gets  are a separate setting, returned by `GET api/2.0/settings/notification/{type}`. If the request body cannot be  read, the call returns 400.
     * Responses:
     *  - 200: The device registration as it stands after the change, or an empty response when no registration of the calling user carries the token that was sent
     *  - 400: The request body cannot be read
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for subscribeDocumentsPushNotification Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/subscribe-documents-push-notification/
     *
     *
     * @param firebaseRequestDto  (optional)
     * @return [FirebaseDeviceWrapper]
     */
    @PUT("api/2.0/settings/push/docsubscribe")
    suspend fun subscribeDocumentsPushNotification(@Body firebaseRequestDto: FirebaseRequestDto? = null): Response<FirebaseDeviceWrapper>

}
