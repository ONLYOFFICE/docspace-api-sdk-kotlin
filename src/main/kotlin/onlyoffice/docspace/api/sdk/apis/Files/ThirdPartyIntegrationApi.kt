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


package onlyoffice.docspace.api.sdk.apis.Files

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ArrayArrayWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.ProviderArrayWrapper
import onlyoffice.docspace.api.sdk.models.StringWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyAccountArrayWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyBackupRequestDto
import onlyoffice.docspace.api.sdk.models.ThirdPartyFolderArrayWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyFolderWrapper
import onlyoffice.docspace.api.sdk.models.ThirdPartyRequestDto

interface ThirdPartyIntegrationApi {
    /**
     * DELETE api/2.0/files/thirdparty/{providerId}
     * Remove a third-party account
     * Disconnects a third-party storage account from the portal and returns the ID of its folder. The ID has the  `provider-accountId` form of third-party entries, not the numeric `providerId`. Requires the right to delete the  account folder, which the user who connected the account has. Other callers get 403. The call changes data and  cannot be undone. It deletes nothing at the storage service, and the files stay there. The portal deletes its  link to them, the stored credentials, and the sharing records and tags of its entries. If the account is the  backup storage of `POST api/2.0/files/thirdparty/backup`, the call also deletes the backup schedule. If a room  stands on the account, the call returns 403. To disconnect such an account, delete the room. If no account has  this `providerId`, the call returns 404. So a repeated call also returns 404.
     * Responses:
     *  - 200: The ID of the folder that stood for the removed account
     *  - 403: The caller neither connected the account nor has the right to delete the folder it stands for
     *  - 404: No third-party account with this ID exists on the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteThirdParty Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-third-party/
     *
     *
     * @param providerId The ID of the connected third-party storage account, as `providerId` of `GET api/2.0/files/thirdparty`.
     * @return [StringWrapper]
     */
    @DELETE("api/2.0/files/thirdparty/{providerId}")
    suspend fun deleteThirdParty(@Path("providerId") providerId: kotlin.Int): Response<StringWrapper>

    /**
     * GET api/2.0/files/thirdparty/providers
     * Get all third-party providers
     * Returns the third-party storage services that the portal configuration lists, with the data of a connection form.  With `excludewebdav=true`, the list has only the OAuth services. Any signed-in user can call it. A guest gets an  empty array instead of an error. The call is read-only. The array is also empty while third-party storage is turned off for  the portal. To turn it on, use `PUT api/2.0/files/thirdparty`. The list also has OAuth services whose app is not  set up, with `connected` false. To list the accounts of the caller, use `GET api/2.0/files/thirdparty`.
     * Responses:
     *  - 200: The storage services this portal can connect
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAllProviders Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-providers/
     *
     *
     * @param excludewebdav Set to true to leave out the whole WebDAV family, the kDrive and Yandex presets included, and keep only the  services that authenticate through OAuth 2.0; false lists all of them. (optional)
     * @return [ProviderArrayWrapper]
     */
    @GET("api/2.0/files/thirdparty/providers")
    suspend fun getAllProviders(@Query("excludewebdav") excludewebdav: kotlin.Boolean? = null): Response<ProviderArrayWrapper>

    /**
     * GET api/2.0/files/thirdparty/backup
     * Get the third-party backup folder
     * Returns the root folder of the third-party storage account where the portal saves scheduled and manual backups.  A portal has at most one such account. A DocSpace admin connects it with `POST api/2.0/files/thirdparty/backup`.  Any signed-in user can call it. The call is read-only. The body is `null` with status 200 if no backup account is  connected or the caller cannot read its folder. The answer does not tell these cases apart. The folder operations  accept the returned `id`. The `title` is the title of the account. The list of `GET api/2.0/files/thirdparty`  does not have this account. To remove it, use `DELETE api/2.0/files/thirdparty/{providerId}`.
     * Responses:
     *  - 200: The root folder of the backup storage account, or null when none is connected
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getBackupThirdPartyAccount Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backup-third-party-account/
     *
     *
     * @return [ThirdPartyFolderWrapper]
     */
    @GET("api/2.0/files/thirdparty/backup")
    suspend fun getBackupThirdPartyAccount(): Response<ThirdPartyFolderWrapper>

    /**
     * GET api/2.0/files/thirdparty/capabilities
     * Get third-party provider capabilities
     * Returns the third-party storage services that the portal can connect, in a short form. Each element is an array.  Its first item is the value to send as `providerKey` to `POST api/2.0/files/thirdparty`. The OAuth services are  `Box`, `DropboxV2`, `GoogleDrive`, and `OneDrive`. Their second and third items are the OAuth client ID and redirect  URL. With them, you can build the address of the consent screen. A service that uses a login and password  (`SharePoint`, `WebDav`, `kDrive`, or `Yandex`) has a one-item array. The list has only the services turned on in  the portal configuration. It also skips an OAuth service whose app is not set up. Any signed-in user can call it.  A guest gets an empty array instead of an error. The call is read-only. The array is also empty while third-party storage is  turned off for the portal. To turn it on, use `PUT api/2.0/files/thirdparty`. For display names, WebDAV presets,  and the flags of a connection form, use `GET api/2.0/files/thirdparty/providers`.
     * Responses:
     *  - 200: The provider keys, each with the OAuth client ID and redirect URL where the service uses OAuth
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCapabilities Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-capabilities/
     *
     *
     * @return [ArrayArrayWrapper]
     */
    @GET("api/2.0/files/thirdparty/capabilities")
    suspend fun getCapabilities(): Response<ArrayArrayWrapper>

    /**
     * GET api/2.0/files/thirdparty/common
     * Get common third-party folders
     * Returns the third-party storage accounts of the legacy Common section, as folder entries. Each entry stands for  one account, and the folder operations can browse it. Any signed-in user can call it. The call skips accounts  whose folder the caller cannot read, so the list differs between users. The call is read-only. It returns a  plain array without paging. In most portals the array is empty, and that is not an error. The reason is that  `POST api/2.0/files/thirdparty` attaches accounts to the Rooms section, not to Common. So only accounts from an  older portal appear here. The array is also empty if third-party storage is turned off or no storage service is  set up. For the caller's own accounts in any section, use `GET api/2.0/files/thirdparty`.
     * Responses:
     *  - 200: The third-party accounts attached to the Common section, as folder entries
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCommonThirdPartyFolders Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-common-third-party-folders/
     *
     *
     * @return [ThirdPartyFolderArrayWrapper]
     */
    @GET("api/2.0/files/thirdparty/common")
    suspend fun getCommonThirdPartyFolders(): Response<ThirdPartyFolderArrayWrapper>

    /**
     * GET api/2.0/files/thirdparty
     * Get the third-party accounts
     * Returns the third-party storage accounts that the caller connected, one element per account. Any signed-in user  can call it. The list skips the accounts of other users. It also skips the backup account of  `GET api/2.0/files/thirdparty/backup`, even for a DocSpace admin. The call is read-only. It returns a plain array  without paging and in no fixed order. An empty array means that the caller connected nothing. The response has  no credentials. To browse an account, take its folder ID from `GET api/2.0/files/@root`. The answer of  `POST api/2.0/files/thirdparty` also has it.
     * Responses:
     *  - 200: The third-party accounts the caller has connected
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getThirdPartyAccounts Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-third-party-accounts/
     *
     *
     * @return [ThirdPartyAccountArrayWrapper]
     */
    @GET("api/2.0/files/thirdparty")
    suspend fun getThirdPartyAccounts(): Response<ThirdPartyAccountArrayWrapper>

    /**
     * POST api/2.0/files/thirdparty
     * Connect a third-party account
     * Connects a third-party storage account as room storage, or re-authenticates the caller's account with  `providerId`. It returns the root folder of the account. Third-party storage must be turned on with  `PUT api/2.0/files/thirdparty`. Requires the right to create rooms. Other callers get 403. The call changes data.  It checks the credentials at the service before it saves anything. Without `providerId`, each call adds a new  account, so do not repeat it. You can repeat a re-authentication with the same body if it has no `token`. A  `token` is a one-time code of Google Drive, Box, Dropbox, or OneDrive. So the service rejects a repeat with the  same `token`. A re-authenticated room account keeps its server address. The call returns 400 if `customerTitle`  or `providerKey` is missing, or `providerKey` names no known service. For a new account, it also returns 400 if a  needed `token`, `password`, or `url` is missing. The call returns 403 if third-party storage is turned off or the  service rejects the credentials. It also returns 403 if `providerId` names the account of another user. For a new  account, a title that is empty after the call removes invalid characters also returns 403. If no account has the  `providerId`, the call returns 404. To create a room on the account, use  `POST api/2.0/files/rooms/thirdparty/{id}`. To connect backup storage, use  `POST api/2.0/files/thirdparty/backup`. If the service does not answer the check of the credentials, the call  returns 502 and saves nothing.
     * Responses:
     *  - 200: The root folder of the connected account
     *  - 400: The request body cannot be read or has no `customerTitle` or `providerKey`, `providerId` is neither a number nor a numeric string, or, for a new account, `providerKey` names no known storage service, the `token` or `password` the service needs is missing, or `url` is missing or is not an HTTP address for a service that needs it
     *  - 403: The caller cannot create rooms, the portal-wide third-party switch is off or no storage service is enabled, the title of a new account is empty once invalid characters are removed, the service rejects the credentials, or `providerId` names an account connected by another member
     *  - 404: `providerId` names no third-party account on the portal
     *  - 502: The storage service did not answer when the credentials were checked; nothing is saved
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveThirdParty Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-third-party/
     *
     *
     * @param thirdPartyRequestDto  (optional)
     * @return [ThirdPartyFolderWrapper]
     */
    @POST("api/2.0/files/thirdparty")
    suspend fun saveThirdParty(@Body thirdPartyRequestDto: ThirdPartyRequestDto? = null): Response<ThirdPartyFolderWrapper>

    /**
     * POST api/2.0/files/thirdparty/backup
     * Connect the third-party backup storage
     * Connects the third-party storage account where the portal saves backups, and returns its root folder. Third-party  storage must be turned on with `PUT api/2.0/files/thirdparty`. Requires a DocSpace admin. Other callers get 403.  The call changes data. A portal has one backup account. A second call re-authenticates and renames that account  instead of adding one. So you can repeat the call with the same body if it has no `token`. A `token` is a  one-time code of Google Drive, Box, Dropbox, or OneDrive. So the service rejects a repeat with the same `token`.  The credentials follow the rules of `POST api/2.0/files/thirdparty`. The call checks them at the service before  it saves anything. So wrong credentials leave the current account unchanged. The call returns 400 if  `providerKey` names no known service or a needed `url` is missing. While no backup account exists, a missing  `token` or `password` also returns 400. The call returns 403 if third-party storage is turned off or the service  rejects the credentials. While no backup account exists, a title that is empty after the call removes invalid  characters also returns 403. The list of `GET api/2.0/files/thirdparty` does not have this account. To read it,  use `GET api/2.0/files/thirdparty/backup`. To remove it, use `DELETE api/2.0/files/thirdparty/{providerId}`. If  the service does not answer the check of the credentials, the call returns 502 and saves nothing.
     * Responses:
     *  - 200: The root folder of the backup storage account
     *  - 400: The request body cannot be read, `providerKey` names no known storage service, `url` is missing or is not an HTTP address for a service that needs it, or, while no backup account is connected yet, the `token` or `password` the service needs is missing
     *  - 403: The caller is not a DocSpace administrator, the portal-wide third-party switch is off or no storage service is enabled, the service rejects the credentials, or, while no backup account is connected yet, the title is empty once invalid characters are removed
     *  - 502: The storage service did not answer when the credentials were checked; nothing is saved
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for saveThirdPartyBackup Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-third-party-backup/
     *
     *
     * @param thirdPartyBackupRequestDto  (optional)
     * @return [ThirdPartyFolderWrapper]
     */
    @POST("api/2.0/files/thirdparty/backup")
    suspend fun saveThirdPartyBackup(@Body thirdPartyBackupRequestDto: ThirdPartyBackupRequestDto? = null): Response<ThirdPartyFolderWrapper>

}
