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

import onlyoffice.docspace.api.sdk.models.AmazonS3RegionArrayWrapper
import onlyoffice.docspace.api.sdk.models.DoubleWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.StorageArrayWrapper
import onlyoffice.docspace.api.sdk.models.StorageRequestDto
import onlyoffice.docspace.api.sdk.models.StorageSettingsWrapper

interface StorageApi {
    /**
     * GET api/2.0/settings/storage/backup
     * Get the backup storages
     * Returns the storages that can keep portal backups. The storage of the saved backup schedule is `current`, with  its keys from the schedule. If no schedule exists or it uses no third-party storage, no entry is `current`.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. If the installation is not self-hosted and offers no backup, the call also returns 403. The call is  read-only. It does not show where the portal keeps its data. To change that storage, use  `PUT api/2.0/settings/storage`.
     * Responses:
     *  - 200: The storages that can hold portal backups, with the scheduled one marked as current
     *  - 403: The caller may not edit portal settings, or backup is not available on this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAllBackupStorages Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-backup-storages/
     *
     *
     * @param dump Whether the schedule of the whole server is read instead of the one of the current portal. It only changes  which schedule marks an entry as `current`; the list of storages itself is the same either way, and the flag  makes sense only on a self-hosted installation. (optional)
     * @return [StorageArrayWrapper]
     */
    @GET("api/2.0/settings/storage/backup")
    suspend fun getAllBackupStorages(@Query("dump") dump: kotlin.Boolean? = null): Response<StorageArrayWrapper>

    /**
     * GET api/2.0/settings/storage/cdn
     * Get the CDN storages
     * Returns the storages that can serve the static content of the portal through a CDN. The list has only the  providers of `GET api/2.0/settings/storage` that offer a CDN. Each entry shows its keys, whether the server has  them set (`isSet`), and whether the portal uses it (`current`). Keys of the current entry come from the saved  CDN settings. If no entry is `current`, the portal serves its static content itself. An empty list means that  the build has no CDN provider. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call also returns 403 if the installation is not self-hosted or limits  the access space. The call is read-only. To select a CDN, use `PUT api/2.0/settings/storage/cdn`. To stop using  one, use `DELETE api/2.0/settings/storage/cdn`.
     * Responses:
     *  - 200: The storages that can serve as the portal CDN, with the one in use marked as current
     *  - 403: The caller may not edit portal settings, or this installation does not allow changing the storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAllCdnStorages Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-cdn-storages/
     *
     *
     * @return [StorageArrayWrapper]
     */
    @GET("api/2.0/settings/storage/cdn")
    suspend fun getAllCdnStorages(): Response<StorageArrayWrapper>

    /**
     * GET api/2.0/settings/storage
     * Get the portal storages
     * Returns the third-party storages that can keep the portal data, such as Amazon S3 or Google Cloud Storage. The  built-in local storage is not in the list. If no entry is `current`, the portal keeps its data in the local  storage. Each entry shows its keys and whether the server has them set (`isSet`). Keys of the current storage  come from the saved settings. Keys of other storages come from the provider configuration and are empty if  nobody set them. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call also returns 403 if the installation is not self-hosted or limits the access  space. The call is read-only. To switch the storage, use `PUT api/2.0/settings/storage`. To return to the local  storage, use `DELETE api/2.0/settings/storage`. For the CDN and backup storages, use  `GET api/2.0/settings/storage/cdn` and `GET api/2.0/settings/storage/backup`.
     * Responses:
     *  - 200: The storages available to the portal, each marked as configured and as currently in use
     *  - 403: The caller may not edit portal settings, or this installation does not allow changing the storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAllStorages Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-storages/
     *
     *
     * @return [StorageArrayWrapper]
     */
    @GET("api/2.0/settings/storage")
    suspend fun getAllStorages(): Response<StorageArrayWrapper>

    /**
     * GET api/2.0/settings/storage/s3/regions
     * Get the Amazon S3 regions
     * Returns the Amazon regions that the server knows, with their display names and partition details. The list is  built into the server, so it is the same for every portal. It changes only with a server update, so you can  cache it. Use the system name of an entry as the region in `props` of an Amazon S3 storage. This applies to  `PUT api/2.0/settings/storage`, `PUT api/2.0/settings/storage/cdn`, and a backup schedule. Pick the region from  this list. Any signed-in user can call it. The call is read-only. The list has no paging or filters.
     * Responses:
     *  - 200: The Amazon regions known to this installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAmazonS3Regions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-amazon-s3-regions/
     *
     *
     * @return [AmazonS3RegionArrayWrapper]
     */
    @GET("api/2.0/settings/storage/s3/regions")
    suspend fun getAmazonS3Regions(): Response<AmazonS3RegionArrayWrapper>

    /**
     * GET api/2.0/settings/storage/progress
     * Get the storage migration progress
     * Returns the progress of moving the portal data to another storage, as a percentage from 0 to 100. To start the  move, use `PUT api/2.0/settings/storage` or `DELETE api/2.0/settings/storage`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call works even if the  portal is not paid. The call is read-only. This is the call to poll. Repeat it until the value reaches 100. Then  the portal works from the new storage. If the server has no migration for the portal, the call fails with a  server error. On an installation that is not self-hosted, the call returns -1. The value does not show migration  errors. If it stops growing, check the portal state with `GET api/2.0/portal`.
     * Responses:
     *  - 200: Migration progress as a percentage, or -1 where storage migration is not offered
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getStorageProgress Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-storage-progress/
     *
     *
     * @return [DoubleWrapper]
     */
    @GET("api/2.0/settings/storage/progress")
    suspend fun getStorageProgress(): Response<DoubleWrapper>

    /**
     * DELETE api/2.0/settings/storage/cdn
     * Reset the CDN storage settings
     * Clears the CDN settings of the portal, so the portal serves its static content itself again. The call does not  upload, move, or delete files. Files on the CDN stay there until you delete them in the provider console. After  the change reaches all services, the links that the portal builds no longer use the CDN. An open page may use  the CDN until you reload it. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call also returns 403 if the installation is not self-hosted or limits  the access space. The call changes data and returns no body. You can repeat it. To see the current CDN, use `GET  api/2.0/settings/storage/cdn`. To select a CDN again, use `PUT api/2.0/settings/storage/cdn`. To reset the  document storage, use `DELETE api/2.0/settings/storage`.
     * Responses:
     *  - 200: The CDN configuration has been cleared and static content is served by the portal again
     *  - 403: The caller may not edit portal settings, or this installation does not allow changing the storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for resetCdnToDefault Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-cdn-to-default/
     *
     *
     * @return [Unit]
     */
    @DELETE("api/2.0/settings/storage/cdn")
    suspend fun resetCdnToDefault(): Response<Unit>

    /**
     * DELETE api/2.0/settings/storage
     * Reset the storage settings
     * Clears the third-party storage of the portal and starts moving the portal data back to the local storage.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call also returns 403 if the installation is not self-hosted or limits the access space. The call  queues work and returns no body. The portal stays unavailable until the move ends. Repeat  `GET api/2.0/settings/storage/progress` until it returns 100. You can repeat the call. During a move, a  repeated call starts no second move. The move copies the documents and does not delete them. The call deletes  the saved keys of the previous storage. To switch back, send them again with `PUT api/2.0/settings/storage`.  Before `POST api/2.0/settings/encryption/start`, reset the storage with this call.
     * Responses:
     *  - 200: The storage configuration has been cleared and migration back to the local storage has started
     *  - 403: The caller may not edit portal settings, or this installation does not allow changing the storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for resetStorageToDefault Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-storage-to-default/
     *
     *
     * @return [Unit]
     */
    @DELETE("api/2.0/settings/storage")
    suspend fun resetStorageToDefault(): Response<Unit>

    /**
     * PUT api/2.0/settings/storage/cdn
     * Update the CDN storage
     * Selects the CDN that serves the static content of the portal and starts copying the content to it. Set `module`  to an entry of `GET api/2.0/settings/storage/cdn` and `props` to the keys of that provider. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  also returns 403 if the installation is not self-hosted or limits the access space. The call queues work. No  call shows its progress. The content appears on the CDN after the server copies it. You can repeat it. If  `module` is already the current CDN, the call changes nothing and returns the current settings. Otherwise, it  returns the requested CDN settings. If the provider of `module` is not set on the server (`isSet` is false), the  call returns 400. The call does not move documents. To move them, use `PUT api/2.0/settings/storage`.
     * Responses:
     *  - 200: The saved CDN configuration; the upload of the static content has been handed to the storage service
     *  - 400: The request body cannot be read or has no `module`, or the requested CDN module is unknown or not configured on this installation
     *  - 403: The caller may not edit portal settings, or this installation does not allow changing the storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateCdnStorage Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-cdn-storage/
     *
     *
     * @param storageRequestDto  (optional)
     * @return [StorageSettingsWrapper]
     */
    @PUT("api/2.0/settings/storage/cdn")
    suspend fun updateCdnStorage(@Body storageRequestDto: StorageRequestDto? = null): Response<StorageSettingsWrapper>

    /**
     * PUT api/2.0/settings/storage
     * Switch the portal storage
     * Switches the portal to another storage and starts moving the portal data to it. Set `module` to an entry of  `GET api/2.0/settings/storage` and `props` to the keys of that provider. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call also returns 403 if  the installation is not self-hosted or limits the access space. The call queues work. The portal stays  unavailable until the move ends. Repeat `GET api/2.0/settings/storage/progress` until it returns 100. Do not  send another switch during a move. If `module` is already the current storage, the call changes nothing and  returns the current settings. Otherwise, it returns the requested settings, not the state of the move. If the  provider of `module` is not set on the server (`isSet` is false), the call returns 400. To return to the local  storage, use `DELETE api/2.0/settings/storage`. To select a CDN, use `PUT api/2.0/settings/storage/cdn`.
     * Responses:
     *  - 200: The saved storage configuration; migration of the portal data to it has been started
     *  - 400: The request body cannot be read or has no `module`, or the requested storage module is unknown or not configured on this installation
     *  - 403: The caller may not edit portal settings, or this installation does not allow changing the storage
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateStorage Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-storage/
     *
     *
     * @param storageRequestDto  (optional)
     * @return [StorageSettingsWrapper]
     */
    @PUT("api/2.0/settings/storage")
    suspend fun updateStorage(@Body storageRequestDto: StorageRequestDto? = null): Response<StorageSettingsWrapper>

}
