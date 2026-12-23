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


package onlyoffice.docspace.api.sdk.apis.Apps

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.AppArrayWrapper
import onlyoffice.docspace.api.sdk.models.AppWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.JsonValueWrapper
import onlyoffice.docspace.api.sdk.models.SetAppEnabledRequest
import onlyoffice.docspace.api.sdk.models.SetAppSettingsRequest

interface AppsApi {
    /**
     * GET api/2.0/apps/{id}
     * Get an app
     * Returns one portal application with its state on the current portal. An application is a feature module that  the portal can turn on and configure, such as `ai-rooms` or `docs-cloud`. Take the identifier from  `GET api/2.0/apps`. It is case-sensitive. Any signed-in user can call it. The call is read-only. The `settings`  field is empty until the portal saves settings for the application. To read only the settings, use  `GET api/2.0/apps/{id}/settings`. If the installation has no application with this identifier, the call  returns 404.
     * Responses:
     *  - 200: The application with the enabled state and the settings of the current portal
     *  - 404: No application with this identifier is configured on this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for get Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get/
     *
     *
     * @param id The application to read, by the identifier `GET api/2.0/apps` reports - one of the feature modules the portal  can turn on, such as `ai-room` or `docs-cloud`. An identifier not declared in the installation configuration  answers 404, which is also how a caller learns that an application does not exist here.
     * @return [AppWrapper]
     */
    @GET("api/2.0/apps/{id}")
    suspend fun get(@Path("id") id: kotlin.String): Response<AppWrapper>

    /**
     * GET api/2.0/apps
     * Get all apps
     * Returns all portal applications of the installation, each with its state on the current portal. An application  is a feature module that the portal can turn on and configure, such as `ai-rooms` or `docs-cloud`. The  installation configuration sets the list and the default state of each application. The API cannot add or  remove applications. Any signed-in user can call it. The call is read-only. The list follows the order of the  configuration, without paging or a total. The `settings` field is empty until the portal saves settings for  the application. An empty list means that the installation has no applications, not that all are turned off. To  read one application, use `GET api/2.0/apps/{id}`. To change the state or the settings, use  `PUT api/2.0/apps/{id}/enabled` or `PUT api/2.0/apps/{id}/settings`.
     * Responses:
     *  - 200: The portal applications configured on this installation, each with the enabled state and the settings of the current portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAll Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all/
     *
     *
     * @return [AppArrayWrapper]
     */
    @GET("api/2.0/apps")
    suspend fun getAll(): Response<AppArrayWrapper>

    /**
     * GET api/2.0/apps/{id}/settings
     * Get app settings
     * Returns only the settings of one portal application on the current portal. The answer is the saved JSON value  itself, not an application object. Take the identifier from `GET api/2.0/apps`. It is case-sensitive. Any  signed-in user can call it. The call is read-only. The portal returns the value as it was saved and never checks  its shape. An empty result means that the portal has no saved settings for the application. Then the application  uses its own defaults. To read the enabled state, use `GET api/2.0/apps/{id}`. If the installation has no  application with this identifier, the call returns 404.
     * Responses:
     *  - 200: The settings document saved for the application, or an empty result if the portal has never saved one
     *  - 404: No application with this identifier is configured on this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-settings/
     *
     *
     * @param id The application to read, by the identifier `GET api/2.0/apps` reports - one of the feature modules the portal  can turn on, such as `ai-room` or `docs-cloud`. An identifier not declared in the installation configuration  answers 404, which is also how a caller learns that an application does not exist here.
     * @return [JsonValueWrapper]
     */
    @GET("api/2.0/apps/{id}/settings")
    suspend fun getSettings(@Path("id") id: kotlin.String): Response<JsonValueWrapper>

    /**
     * PUT api/2.0/apps/{id}/enabled
     * Enable or disable an app
     * Turns one portal application on or off for the current portal. Take the identifier from `GET api/2.0/apps`. It  is case-sensitive. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call changes data. It saves the flag for this portal instead of the default from the  configuration. You can repeat it with the same body. Turning an application off keeps its saved settings. They  apply again when you turn it on. The call returns the application in its new state, with its settings. To  change the settings, use `PUT api/2.0/apps/{id}/settings`. The call returns 400 if the body is not valid JSON or  has no `enabled` field. If the installation has no application with this identifier, the call returns 404.
     * Responses:
     *  - 200: The application in its new state, with the saved settings document left untouched
     *  - 400: The request body is not a valid JSON document or has no enabled field, so the state is not changed
     *  - 403: The caller has no portal-settings right
     *  - 404: No application with this identifier is configured on this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setEnabled Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-enabled/
     *
     *
     * @param id The application to switch, by the identifier `GET api/2.0/apps` reports. It has to be an application declared  in the installation configuration; an unknown identifier answers 404 rather than creating anything.
     * @param setAppEnabledRequest The new state of the application. Only the enabled flag travels here; the settings document is changed  through `PUT api/2.0/apps/{id}/settings`.
     * @return [AppWrapper]
     */
    @PUT("api/2.0/apps/{id}/enabled")
    suspend fun setEnabled(@Path("id") id: kotlin.String, @Body setAppEnabledRequest: SetAppEnabledRequest): Response<AppWrapper>

    /**
     * PUT api/2.0/apps/{id}/settings
     * Save app settings
     * Saves the settings of one portal application for the current portal. Take the identifier from  `GET api/2.0/apps`. It is case-sensitive. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. The call changes data, and you can repeat it with the same body. It  replaces the whole saved value and does not merge into it. So first read the current value with  `GET api/2.0/apps/{id}/settings`, change it, and send it complete. The portal accepts any JSON value and never  checks its shape. If `settings` is `null` or missing, the call deletes the saved value. Then the application  uses its own defaults. The call returns the application in its new state, with the saved settings. It does not  change the enabled state. To turn the application on or off, use `PUT api/2.0/apps/{id}/enabled`. The call  returns 400 if the body is not valid JSON. If the installation has no application with this identifier, the  call returns 404.
     * Responses:
     *  - 200: The application in its new state, with the stored settings document
     *  - 400: The request body is not a valid JSON document, so no settings are stored
     *  - 403: The caller has no portal-settings right
     *  - 404: No application with this identifier is configured on this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-settings/
     *
     *
     * @param id The application whose configuration is stored, by the identifier `GET api/2.0/apps` reports. An identifier  not declared in the installation configuration answers 404.
     * @param setAppSettingsRequest The configuration to store for this portal, replacing whatever was stored before.
     * @return [AppWrapper]
     */
    @PUT("api/2.0/apps/{id}/settings")
    suspend fun setSettings(@Path("id") id: kotlin.String, @Body setAppSettingsRequest: SetAppSettingsRequest): Response<AppWrapper>

}
