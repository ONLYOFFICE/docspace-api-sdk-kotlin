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
import onlyoffice.docspace.api.sdk.models.DoubleNullableWrapper
import onlyoffice.docspace.api.sdk.models.EncryptionSettingsWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StorageEncryptionRequestDto

interface EncryptionApi {
    /**
     * GET api/2.0/settings/encryption/progress
     * Get the storage encryption progress
     * Returns the progress of the encryption or decryption run of the installation storage, as a percentage from 0  to 100. To start a run, use `POST api/2.0/settings/encryption/start`. To see its direction, use  `GET api/2.0/settings/encryption/settings`. Any signed-in user can call it. The call is read-only. This is the  call to poll. Repeat it until the value reaches 100. The server keeps the final value for one minute after the  run ends. After that, and when no run exists, the response is empty. So poll at least once a minute. In a custom  build, the call returns -1. The call returns 415 if the installation does not offer encryption or is not  self-hosted.
     * Responses:
     *  - 200: Encryption or decryption progress as a percentage, or empty when no run is in flight
     *  - 415: Storage encryption is not available on this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getStorageEncryptionProgress Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-storage-encryption-progress/
     *
     *
     * @return [DoubleNullableWrapper]
     */
    @GET("api/2.0/settings/encryption/progress")
    suspend fun getStorageEncryptionProgress(): Response<DoubleNullableWrapper>

    /**
     * GET api/2.0/settings/encryption/settings
     * Get the storage encryption settings
     * Returns the encryption state of the installation storage and whether users get an email when a run starts. The  response never includes the encryption password. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get an empty body, not an error. The call also returns an empty  body if the installation is not self-hosted. The same happens if it has no encryption or limits the access  space. It returns an empty body on any other error too. So an empty body does not mean that encryption is off.  The call is read-only. To follow a run, use `GET api/2.0/settings/encryption/progress`. To start one, use  `POST api/2.0/settings/encryption/start`.
     * Responses:
     *  - 200: The encryption status and the notify-users flag; empty on a custom-mode installation, or when the caller has no portal-settings right, the installation hides storage encryption or does not grant unrestricted space access, or the settings cannot be read
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getStorageEncryptionSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-storage-encryption-settings/
     *
     *
     * @return [EncryptionSettingsWrapper]
     */
    @GET("api/2.0/settings/encryption/settings")
    suspend fun getStorageEncryptionSettings(): Response<EncryptionSettingsWrapper>

    /**
     * POST api/2.0/settings/encryption/start
     * Start the storage encryption
     * Starts encryption of the local storage of the installation, or decryption if the data is already encrypted. The  saved encryption state sets the direction. The run covers all portals of the installation. First, reset a  third-party storage with `DELETE api/2.0/settings/storage` and a CDN with `DELETE api/2.0/settings/storage/cdn`.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call also returns 403 if the installation is not self-hosted or limits the access space. The call  queues work and deletes the backup schedules of all portals. Every portal stays unavailable until the run ends.  Repeat `GET api/2.0/settings/encryption/progress` until it returns 100. During a run, a repeated call returns  403. After the run, a repeated call starts the opposite run. The server generates the password and never  returns it. To email every user before the portals go down, set `notifyUsers` to true. The call returns `true`  when the run is queued. In a custom build, it returns `false` and starts nothing. The call returns 415 if the  installation does not offer encryption. It also returns 415 if the current portal uses a third-party storage  or CDN. If a backup of any portal is running, the call returns 409. If the portal is not paid, the call returns  402.
     * Responses:
     *  - 200: True when the encryption job has been queued; false in a build where storage encryption is switched off
     *  - 402: The portal subscription has expired or has not been paid
     *  - 403: The caller may not edit portal settings, or this installation does not allow storage encryption
     *  - 409: A backup of one of the portals is still running
     *  - 415: Storage encryption is not available on this installation, or the storage or the CDN of the current portal is a third-party provider
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for startStorageEncryption Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-storage-encryption/
     *
     *
     * @param storageEncryptionRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @POST("api/2.0/settings/encryption/start")
    suspend fun startStorageEncryption(@Body storageEncryptionRequestDto: StorageEncryptionRequestDto? = null): Response<BooleanWrapper>

}
