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

import onlyoffice.docspace.api.sdk.models.AutoCleanUpDataWrapper
import onlyoffice.docspace.api.sdk.models.AutoCleanupRequestDto
import onlyoffice.docspace.api.sdk.models.BooleanWrapper
import onlyoffice.docspace.api.sdk.models.CheckDocServiceUrlRequestDto
import onlyoffice.docspace.api.sdk.models.DeepLinkHandlingModeWrapper
import onlyoffice.docspace.api.sdk.models.DefaultTemplateSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.DefaultTemplateSettingsResetRequestDto
import onlyoffice.docspace.api.sdk.models.DefaultTemplateSettingsWrapper
import onlyoffice.docspace.api.sdk.models.DisplayRequestDto
import onlyoffice.docspace.api.sdk.models.DocServiceUrlWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.ExternalSharingSettingsRequestDto
import onlyoffice.docspace.api.sdk.models.ExternalSharingSettingsWrapper
import onlyoffice.docspace.api.sdk.models.FileShareResponseArrayWrapper
import onlyoffice.docspace.api.sdk.models.FilesSettingsWrapper
import onlyoffice.docspace.api.sdk.models.HideConfirmConvertRequestDto
import onlyoffice.docspace.api.sdk.models.ICompressWrapper
import onlyoffice.docspace.api.sdk.models.ModuleWrapper
import onlyoffice.docspace.api.sdk.models.SetDeepLinkHandlingModeRequestDto
import onlyoffice.docspace.api.sdk.models.SettingsRequestDto

import okhttp3.MultipartBody

interface SettingsApi {
    /**
     * PUT api/2.0/files/thirdparty
     * Change the third-party settings access
     * Turns the connection of third-party storages on or off for the whole portal. It returns the value that is now  stored. Requires a DocSpace admin. Other callers get 403. The call changes data, and you can repeat it with  the same body. While the setting is off, `POST api/2.0/files/thirdparty` returns 403. Reading a folder of a  connected storage also returns 403, but the connections stay. After the setting is turned on again, they work  again. To list the storages the portal offers, use `GET api/2.0/files/thirdparty/capabilities`.
     * Responses:
     *  - 200: true if third-party storages may be connected in this portal
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeAccessToThirdparty Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-access-to-thirdparty/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/thirdparty")
    suspend fun changeAccessToThirdparty(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/settings/autocleanup
     * Update the trash bin auto-clearing setting
     * Changes the trash auto-clearing setting of the calling account. It returns the setting that is now stored. Any  signed-in user can call it. The call changes data, and you can repeat it with the same body. The call writes  `set` and `gap` together. If you omit `gap`, the call stores 0, which is not a valid interval. So send `gap`  even when `set` is false. While clearing is on, the portal deletes an item after it stays in the trash longer  than `gap`. This deletion cannot be undone. Turning clearing off keeps the items in the trash.
     * Responses:
     *  - 200: The trash auto-clearing setting that is now stored for the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeAutomaticallyCleanUp Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-automatically-clean-up/
     *
     *
     * @param autoCleanupRequestDto  (optional)
     * @return [AutoCleanUpDataWrapper]
     */
    @PUT("api/2.0/files/settings/autocleanup")
    suspend fun changeAutomaticallyCleanUp(@Body autoCleanupRequestDto: AutoCleanupRequestDto? = null): Response<AutoCleanUpDataWrapper>

    /**
     * PUT api/2.0/files/settings/dafaultaccessrights
     * Change the default access rights
     * Changes the access rights that the sharing dialog offers the calling account by default. The body is an array  of access rights, not an object. Any signed-in user can call it. The call changes data, and you can repeat it  with the same body. The portal keeps `FillForms`, `CustomFilter`, and `Review` from the array. Then it adds  `ReadWrite` or `Comment`, the first one the array has. If the array has neither, it adds `Read`. So the  response can be shorter than the request and have another order. An empty array clears the setting, and the  call then returns `Read` alone. If a value is not an access right, the call returns 400. Existing shares do  not change.
     * Responses:
     *  - 200: The normalised set of default access rights stored for the caller
     *  - 400: The request body cannot be read or holds a number outside the published list of access rights
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeDefaultAccessRights Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-default-access-rights/
     *
     *
     * @param defaultAccessRightsRequestDto The access rights the sharing dialog should offer by default. The array is the whole request body rather than  a field of an object, and the portal stores a normalised subset of it instead of the array as sent, so read  the answer to learn what was kept. An empty array clears the setting, after which the portal reports read  access alone. A value outside the published list is rejected as an invalid request. (optional)
     * @return [FileShareResponseArrayWrapper]
     */
    @PUT("api/2.0/files/settings/dafaultaccessrights")
    suspend fun changeDefaultAccessRights(@Body defaultAccessRightsRequestDto: kotlin.collections.List<kotlin.Int>? = null): Response<FileShareResponseArrayWrapper>

    /**
     * PUT api/2.0/files/changedeleteconfrim
     * Ask for delete confirmation
     * Changes whether the calling account is asked to confirm a deletion of files and folders. It returns the value  that is now stored. Any signed-in user can call it. The call changes data, and you can repeat it with the same  body. The setting only guides the app. The delete operations under `api/2.0/files/fileops` ignore it. To read  the value, use the `confirmDelete` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if the caller is asked to confirm a deletion
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeDeleteConfirm Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-delete-confirm/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/changedeleteconfrim")
    suspend fun changeDeleteConfirm(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/settings/downloadtargz
     * Change the download archive format
     * Changes the archive format of multi-item downloads for the calling account. If `set` is true, the portal packs  them as `.tar.gz`. If it is false, the portal uses `.zip`. Any signed-in user can call it. The call changes  data, and you can repeat it with the same body. The format applies to the archives that  `PUT api/2.0/files/fileops/bulkdownload` builds after this call. The response is an object without fields. To  read the format, use the `downloadTarGz` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: The archive helper for the format that is now selected
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeDownloadZip Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-download-zip/
     *
     *
     * @param displayRequestDto  (optional)
     * @return [ICompressWrapper]
     */
    @PUT("api/2.0/files/settings/downloadtargz")
    suspend fun changeDownloadZip(@Body displayRequestDto: DisplayRequestDto? = null): Response<ICompressWrapper>

    /**
     * PUT api/2.0/files/settings/externalsharingsettings
     * Configure external sharing
     * Changes the whole external sharing policy of the portal. It returns the policy that is now in force. Requires  a DocSpace admin. Other callers get 403. The call changes data, and you can repeat it with the same body. The  call writes every field, so an omitted field becomes false. Send the whole policy, not only the changed field.  If `externalShare` is false, the portal sets `defaultShareLinkInternal` to true. It also turns off sharing on  social networks. The `blockExistingLinksOnRestrict` field decides if existing links keep working while  external sharing is off.
     * Responses:
     *  - 200: The external sharing policy that is now in force
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for changeExternalSharingSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-external-sharing-settings/
     *
     *
     * @param externalSharingSettingsRequestDto  (optional)
     * @return [ExternalSharingSettingsWrapper]
     */
    @PUT("api/2.0/files/settings/externalsharingsettings")
    suspend fun changeExternalSharingSettings(@Body externalSharingSettingsRequestDto: ExternalSharingSettingsRequestDto? = null): Response<ExternalSharingSettingsWrapper>

    /**
     * PUT api/2.0/files/docservice
     * Set the document service address
     * Changes the ONLYOFFICE Docs connection settings of the portal and checks them on the running Document Server.  An empty address deletes the portal's own value, and the deployment default applies again. The portal adds  `http://` to an address without a scheme. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. The call changes data. You can repeat it with the same  body. The check calls the editor api script, the healthcheck, the converter, the command service, and the  document builder. If one fails, the portal restores all previous settings. The call then returns 502. On success,  it returns what `GET api/2.0/files/docservice` returns without `version`. The call returns 400 if an address  cannot be parsed or is an absolute address with a query string. It also returns 400 for a secret without a  header. It also returns 400 for an `http` public address on a portal served over `https`.
     * Responses:
     *  - 200: The settings are stored and the Document Server answered the verification requests
     *  - 400: The request body cannot be read or has no `docServiceUrl`, an address cannot be parsed or carries a query string, the signature secret is sent without its header, or an http address is given for a portal served over https
     *  - 403: The caller is not the portal owner or a DocSpace administrator
     *  - 502: The Document Server at the new addresses did not answer, answered with an error, or failed the converter, command service or document builder check; the previous settings are restored
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for checkDocServiceUrl Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-doc-service-url/
     *
     *
     * @param checkDocServiceUrlRequestDto  (optional)
     * @return [DocServiceUrlWrapper]
     */
    @PUT("api/2.0/files/docservice")
    suspend fun checkDocServiceUrl(@Body checkDocServiceUrlRequestDto: CheckDocServiceUrlRequestDto? = null): Response<DocServiceUrlWrapper>

    /**
     * PUT api/2.0/files/displayfileextension
     * Display a file extension
     * Changes whether the calling account sees file names with their extension. It returns the value that is now  stored. Any signed-in user can call it. The call changes data, and you can repeat it with the same body. The  setting only guides the app. File titles in the API always include the extension. So send the full title when  you rename or search. To read the value, use the `displayFileExtension` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if file titles are shown with their extension
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for displayFileExtension Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/display-file-extension/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/displayfileextension")
    suspend fun displayFileExtension(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/displayrecent
     * Show the Recent section
     * Shows or hides the Recent section for the calling account. It returns `true` if the section is shown. Any  signed-in user can call it. The call changes data, and you can repeat it with the same body. A hidden section  no longer appears in `GET api/2.0/files/@root` and in the document editor. The portal still records recent  files, and `GET api/2.0/files/recent` still returns them. To read the value, use the `recentSection` field of  `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if the Recent section is offered to the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for displayRecent Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/display-recent/
     *
     *
     * @param displayRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/displayrecent")
    suspend fun displayRecent(@Body displayRequestDto: DisplayRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/settings/external
     * Change the external sharing ability
     * Turns external links on or off for the whole portal. It returns the value that is now stored. Requires a  DocSpace admin. Other callers get 403. The call changes data, and you can repeat it with the same body.  Turning external links off also turns off sharing on social networks. The call does not delete existing links.  The `blockExistingLinksOnRestrict` field decides if they keep working. To set it and the rest of the sharing  policy, use `PUT api/2.0/files/settings/externalsharingsettings`.
     * Responses:
     *  - 200: true if external links may be created in this portal
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for externalShare Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/external-share/
     *
     *
     * @param displayRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/settings/external")
    suspend fun externalShare(@Body displayRequestDto: DisplayRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/settings/externalsocialmedia
     * Change the external sharing ability on social networks
     * Turns sharing on social networks on or off for the whole portal. It returns the value that is now in force. It  needs external links turned on with `PUT api/2.0/files/settings/external`. Requires a DocSpace admin. Other  callers get 403. The call changes data, and you can repeat it with the same body. While external links are  off, the call stores false and returns false. If external links are turned off later, this setting is turned  off too. The setting does not create or delete links.
     * Responses:
     *  - 200: true if sharing on social networks is now in force
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for externalShareSocialMedia Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/external-share-social-media/
     *
     *
     * @param displayRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/settings/externalsocialmedia")
    suspend fun externalShareSocialMedia(@Body displayRequestDto: DisplayRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/forcesave
     * Change the forcesaving ability
     * Changes nothing and always returns `true`. Forcesaving is on in every portal, and the API cannot turn it off.  With forcesaving, the editor saves a document to storage while it is still open. The call is kept for  compatibility and takes no body. Any signed-in user can call it. You can repeat it. The `forcesave` field of  `GET api/2.0/files/settings` returns the same value.
     * Responses:
     *  - 200: Always true: forcesaving is on for every portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for forcesave Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/forcesave/
     *
     *
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/forcesave")
    suspend fun forcesave(): Response<BooleanWrapper>

    /**
     * GET api/2.0/files/settings/autocleanup
     * Get the trash bin auto-clearing setting
     * Returns the trash auto-clearing setting of the calling account. Any signed-in user can call it. If the account  has no setting yet, the call stores the default and returns it. The default turns clearing on with an interval  of thirty days. After this, the call is read-only. Each entry in the trash shows in its `autoDelete` field  when the portal deletes it. To change the setting, use `PUT api/2.0/files/settings/autocleanup`.
     * Responses:
     *  - 200: The trash auto-clearing setting of the caller: the on/off flag and the interval
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAutomaticallyCleanUp Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-automatically-clean-up/
     *
     *
     * @return [AutoCleanUpDataWrapper]
     */
    @GET("api/2.0/files/settings/autocleanup")
    suspend fun getAutomaticallyCleanUp(): Response<AutoCleanUpDataWrapper>

    /**
     * GET api/2.0/files/settings/defaulttemplate
     * Get the default template setting
     * Returns the blank documents that the portal uses for new files, one entry per extension. The list has every  extension of the built-in template set. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. The call is read-only. If `selectedFile` is null, the portal uses  its built-in blank. The other file fields are filled only for a custom blank. The list starts with `.docx`,  `.xlsx`, `.pptx`, and `.pdf`, and the rest follow by extension. To set a portal file as a blank, use  `PUT api/2.0/files/settings/defaulttemplate`. To upload one, use  `POST api/2.0/files/settings/defaulttemplate`.
     * Responses:
     *  - 200: The blank document configured for each supported extension
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getDefaultTemplates Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-default-templates/
     *
     *
     * @return [DefaultTemplateSettingsWrapper]
     */
    @GET("api/2.0/files/settings/defaulttemplate")
    suspend fun getDefaultTemplates(): Response<DefaultTemplateSettingsWrapper>

    /**
     * GET api/2.0/files/docservice
     * Get the document service address
     * Returns the ONLYOFFICE Docs connection settings of the portal and the editor script URLs. Anyone can call it  without signing in, and every caller gets the same values. The call is read-only. With `version` true, the  portal asks the Document Server for its editor version. Otherwise, `version` is empty and the call does not  contact the Document Server. If the Document Server does not answer, `version` holds a fallback value instead  of an error. So a version does not prove that the Document Server works. To change the settings, use  `PUT api/2.0/files/docservice`.
     * Responses:
     *  - 200: The document service location, with the editor version filled in when it was requested
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getDocServiceUrl Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-doc-service-url/
     *
     *
     * @param version Whether the running Document Server is asked for its editor version so that `version` can report it. Left off,  the portal answers from its own settings without contacting the Document Server and `version` comes back  empty. (optional)
     * @return [DocServiceUrlWrapper]
     */
    @GET("api/2.0/files/docservice")
    suspend fun getDocServiceUrl(@Query("version") version: kotlin.Boolean? = null): Response<DocServiceUrlWrapper>

    /**
     * GET api/2.0/files/info
     * Get the Documents module information
     * Returns the descriptor of the Documents module of the portal. Any signed-in user can call it. The call is  read-only. The title and the description come in the language of the caller. The response is the same for  every user of the portal. For the format tables, the editor URLs, and the upload limits, use  `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: The descriptor of the Documents module: identifier, title, description, icon and start addresses
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFilesModule Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-files-module/
     *
     *
     * @return [ModuleWrapper]
     */
    @GET("api/2.0/files/info")
    suspend fun getFilesModule(): Response<ModuleWrapper>

    /**
     * GET api/2.0/files/settings
     * Get file settings
     * Returns the Files settings of the caller and the portal in one object. The object has the caller's  preferences, the portal switches, the format tables, the editor URLs, and the upload limits. Any signed-in  user can call it. A visitor with an external link can also call it without signing in. Other callers get 401.  The call is read-only. Most setting calls of this section return only the value they changed. Read the other  values here.
     * Responses:
     *  - 200: The full set of file settings for the caller and the portal
     *  - 401: The caller is neither signed in nor opening an external link
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFilesSettings Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-files-settings/
     *
     *
     * @return [FilesSettingsWrapper]
     */
    @GET("api/2.0/files/settings")
    suspend fun getFilesSettings(): Response<FilesSettingsWrapper>

    /**
     * PUT api/2.0/files/hideconfirmcanceloperation
     * Hide confirmation dialog when canceling operations
     * Hides or shows the confirmation that the app asks before it cancels a running file operation. The setting is  for the calling account. If `set` is true, the app hides the confirmation. If it is false, the app shows it  again. Any signed-in user can call it. The call changes data, and you can repeat it with the same body. It  returns the value that is now stored. The setting does not change how the API cancels operations. To read it,  use the `hideConfirmCancelOperation` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if the cancel confirmation is now hidden for the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for hideConfirmCancelOperation Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/hide-confirm-cancel-operation/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/hideconfirmcanceloperation")
    suspend fun hideConfirmCancelOperation(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/hideconfirmconvert
     * Hide the confirmation dialog when converting
     * Hides one of two conversion prompts for the calling account. If `save` is true, the call hides the prompt to  keep a copy in the original format. If `save` is false, it hides the prompt to open the converted file. Any  signed-in user can call it. The call changes data, and you can repeat it with the same body. No call of the  API shows a hidden prompt again. The call always returns `true`. To read both flags, use  `hideConfirmConvertSave` and `hideConfirmConvertOpen` of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: Always true: the chosen conversion prompt is now hidden
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for hideConfirmConvert Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/hide-confirm-convert/
     *
     *
     * @param hideConfirmConvertRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/hideconfirmconvert")
    suspend fun hideConfirmConvert(@Body hideConfirmConvertRequestDto: HideConfirmConvertRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/hideconfirmroomlifetime
     * Hide confirmation dialog when changing room lifetime settings
     * Hides or shows the warning that the app shows before it changes the lifetime of a room. The setting is for the  calling account. If `set` is true, the app hides the warning. If it is false, the app shows it again. Any  signed-in user can call it. The call changes data, and you can repeat it with the same body. It returns the  value that is now stored. The setting does not change room lifetimes or `PUT api/2.0/files/rooms/{id}`. To  read it, use the `hideConfirmRoomLifetime` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if the room lifetime warning is now hidden for the caller
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for hideConfirmRoomLifetime Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/hide-confirm-room-lifetime/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/hideconfirmroomlifetime")
    suspend fun hideConfirmRoomLifetime(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/keepnewfilename
     * Keep the default file name
     * Changes whether new documents get the default name without asking the user. The setting is for the calling  account and only guides the app. It returns the value that is now stored. Any signed-in user can call it. The  call changes data, and you can repeat it with the same body. Calls that create files, such as `POST  api/2.0/files/{folderId}/file`, never pick a default name, but may change the extension. To read the value, use  the `keepNewFileName` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if new documents are created with the default name
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for keepNewFileName Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/keep-new-file-name/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/keepnewfilename")
    suspend fun keepNewFileName(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/settings/external/encrypted
     * Change the private room links setting
     * Turns external links of items in private rooms on or off for the whole portal. It returns the value that is now  stored. Requires a DocSpace admin. Other callers get 403. The call changes data, and you can repeat it with the  same body. This setting turns off only these links. While it is off, setting such a link returns 403 and a  stored one opens as an invalid link. The call deletes no link, so turning it on again serves the stored links as  before. To read the value, use the `privateRoomLinks` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if external links of items in private rooms may be created and opened in this portal
     *  - 403: The caller is not a DocSpace admin
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for privateRoomLinks Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/private-room-links/
     *
     *
     * @param displayRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/settings/external/encrypted")
    suspend fun privateRoomLinks(@Body displayRequestDto: DisplayRequestDto? = null): Response<BooleanWrapper>

    /**
     * DELETE api/2.0/files/settings/defaulttemplate
     * Reset the default template setting
     * Deletes the custom blank of one extension. New files of that extension then start from the built-in blank. It  returns all blanks after the reset. The extension comes in the request body. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call changes data. It  deletes the stored copy of the blank, but not the file it was copied from. Files already created from the  blank do not change. You can repeat it. Without a custom blank, the call changes nothing. It also changes  nothing for an extension outside the built-in template set. If the body has no `fileExtension`, the call  returns 400.
     * Responses:
     *  - 200: The blank document configured for each supported extension after the reset
     *  - 400: The request body cannot be read or has no `fileExtension`
     *  - 403: The caller has no portal-settings right
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for resetDefaultTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-default-template/
     *
     *
     * @param defaultTemplateSettingsResetRequestDto  (optional)
     * @return [DefaultTemplateSettingsWrapper]
     */
    @HTTP(method = "DELETE", path = "api/2.0/files/settings/defaulttemplate", hasBody = true)
    suspend fun resetDefaultTemplate(@Body defaultTemplateSettingsResetRequestDto: DefaultTemplateSettingsResetRequestDto? = null): Response<DefaultTemplateSettingsWrapper>

    /**
     * PUT api/2.0/files/deeplinkhandlingmode
     * Set the deep link handling mode
     * Changes how the calling account opens documents in a mobile browser. Any signed-in user can call it. The call  changes data, and you can repeat it with the same body. An account that never set the value is asked each  time. The portal stores the value as sent and does not compare it with the portal mode. The app applies it only  while the portal mode of `GET api/2.0/settings/deeplink` is `ProvideChoice`. The call returns the stored mode.  To read it later, use the `deepLinkHandlingMode` field of `GET api/2.0/files/settings`. If `handlingMode` is  missing or not a defined value, the call returns 400 and saves nothing. If the settings store refuses the save,  the call returns 500. The settings then still report the old mode. A repeated call tries the save again.
     * Responses:
     *  - 200: The mode stored for the caller after the call
     *  - 400: The handling mode is missing or is not one of the supported deep link handling values
     *  - 500: The settings store refused the save; the mode stored before stays, and a repeated call tries the save again
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setDeepLinkHandlingMode Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-deep-link-handling-mode/
     *
     *
     * @param setDeepLinkHandlingModeRequestDto  (optional)
     * @return [DeepLinkHandlingModeWrapper]
     */
    @PUT("api/2.0/files/deeplinkhandlingmode")
    suspend fun setDeepLinkHandlingMode(@Body setDeepLinkHandlingModeRequestDto: SetDeepLinkHandlingModeRequestDto? = null): Response<DeepLinkHandlingModeWrapper>

    /**
     * PUT api/2.0/files/settings/defaulttemplate
     * Change the default template setting
     * Makes a copy of an existing file the blank for new files of one extension. It returns all blanks after the  change. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. The call changes data. Later edits of the original file do not change the blank. The call  deletes the previous custom blank of that extension. So a repeated call makes a new copy and deletes the  previous one. If the extension is not in the built-in template set, the call changes nothing. If the caller  cannot copy the file, the call returns 403. The call returns 400 if `selectedFile` is neither a number nor a  string. It also returns 400 for a number that is not a 32-bit integer. It also returns 400 if the file  extension is not exactly `fileExtension`, including case. If the file does not exist, the call returns 404.
     * Responses:
     *  - 200: The blank document configured for each supported extension after the change
     *  - 400: The request body cannot be read or has no `selectedFile` or `fileExtension`, the file identifier is of an unsupported kind or a number that is not a 32-bit integer, or its extension is not the one requested
     *  - 403: The caller has no portal-settings right, or may not copy the selected file
     *  - 404: The selected file does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setDefaultTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-default-template/
     *
     *
     * @param defaultTemplateSettingsRequestDto  (optional)
     * @return [DefaultTemplateSettingsWrapper]
     */
    @PUT("api/2.0/files/settings/defaulttemplate")
    suspend fun setDefaultTemplate(@Body defaultTemplateSettingsRequestDto: DefaultTemplateSettingsRequestDto? = null): Response<DefaultTemplateSettingsWrapper>

    /**
     * PUT api/2.0/files/settings/openeditorinsametab
     * Open document in the same browser tab
     * Changes whether documents open in the current browser tab for the calling account. It returns the value that  is now stored. Any signed-in user can call it. The call changes data, and you can repeat it with the same  body. The setting only guides the app. The editor URLs that the API returns are the same either way. To read  the value, use the `openEditorInSameTab` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if documents are opened in the current browser tab
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setOpenEditorInSameTab Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-open-editor-in-same-tab/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/settings/openeditorinsametab")
    suspend fun setOpenEditorInSameTab(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/settings/organizegrouping
     * Organize rooms grouping
     * Changes whether the calling account sees rooms arranged by room groups. It returns the value that is now  stored. Any signed-in user can call it. The call changes data, and you can repeat it with the same body. The  setting only guides the app. The room groups under `api/2.0/files/group` and the list of  `GET api/2.0/files/rooms` stay the same either way. To read the value, use the `organizeRoomsGrouping` field  of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if the caller sees rooms arranged by room groups
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setOrganizeRoomsGrouping Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-organize-rooms-grouping/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/settings/organizegrouping")
    suspend fun setOrganizeRoomsGrouping(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/showquickactions
     * Display quick actions
     * Turns the quick action buttons next to file names on or off for the calling account. Any signed-in user can  call it. The call changes data, and you can repeat it with the same body. An account that never set the value  has the buttons on. The response repeats the sent value and does not read the stored one. To read the stored  value, use the `showQuickActions` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if quick action buttons are now shown to the caller next to a file name
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for showQuickActions Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/show-quick-actions/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/showquickactions")
    suspend fun showQuickActions(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/storeforcesave
     * Change the ability to store the forcesaved files
     * Changes nothing and always returns `false`. The value means that the portal does not keep forcesaved states as  separate file versions. The call is kept for compatibility and takes no body. Any signed-in user can call it.  You can repeat it. The `storeForcesave` field of `GET api/2.0/files/settings` returns the same value.
     * Responses:
     *  - 200: Always false: forcesaved versions are not kept separately
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for storeForcesave Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/store-forcesave/
     *
     *
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/storeforcesave")
    suspend fun storeForcesave(): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/storeoriginal
     * Change the ability to upload original formats
     * Changes whether a conversion on upload keeps the original file for the calling account. It returns the value  that is now stored. If `set` is true, the portal saves the converted file next to the original. If it is  false, the converted file replaces the upload as its new version. This happens only when the caller can edit  the file. Any signed-in user can call it. The call changes data, and you can repeat it with the same body. The  setting also applies to `PUT api/2.0/files/file/{fileId}/checkconversion`. To read it, use the  `storeOriginalFiles` field of `GET api/2.0/files/settings`.
     * Responses:
     *  - 200: true if the original file is kept when an upload is converted
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for storeOriginal Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/store-original/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/storeoriginal")
    suspend fun storeOriginal(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * PUT api/2.0/files/updateifexist
     * Update a file version if it exists
     * Changes nothing and always returns `false`. The call is kept for compatibility and ignores the body. Any  signed-in user can call it. You can repeat it. The call does not make an upload update a file with the same  name. The parameters of the upload call decide what happens on a name clash. To add a version to a file, use  the update calls under `api/2.0/files/file/{fileId}`.
     * Responses:
     *  - 200: Always false: an upload does not update an existing file by name
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateFileIfExist Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-file-if-exist/
     *
     *
     * @param settingsRequestDto  (optional)
     * @return [BooleanWrapper]
     */
    @PUT("api/2.0/files/updateifexist")
    suspend fun updateFileIfExist(@Body settingsRequestDto: SettingsRequestDto? = null): Response<BooleanWrapper>

    /**
     * POST api/2.0/files/settings/defaulttemplate
     * Upload a file as the default template setting
     * Uploads a file and makes it the blank for new files of one extension. It returns all blanks after the upload.  Send the file as multipart form data and the extension in the `fileExtension` query parameter. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data and deletes the previous custom blank of that extension. So a repeated call stores a new  copy and deletes the previous one. If the extension is not in the built-in template set, the call changes  nothing. The call returns 400 if the file is missing, is larger than 100 MB, or has another extension. The  extension comparison is case-sensitive. If a PDF is not a fillable form, the call returns 403. To use a file  that is already in the portal, use `PUT api/2.0/files/settings/defaulttemplate`.
     * Responses:
     *  - 200: The blank document configured for each supported extension after the upload
     *  - 400: The uploaded file is missing or larger than the 100 MB limit, or its file name does not end with the requested extension
     *  - 403: The caller has no portal-settings right, or the uploaded PDF is not a fillable form
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for uploadDefaultTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-default-template/
     *
     *
     * @param fileExtension The extension the uploaded blank is set for, written in lower case with the leading dot, and travelling in the  query string rather than in the form. It must match the extension of the uploaded file name. Only the  extensions the portal's built-in template set covers are accepted, and  `GET api/2.0/files/settings/defaulttemplate` returns exactly that list; an extension outside it leaves the  settings unchanged instead of failing.
     * @param file The template document itself. Its file name must end with the extension named above, a PDF must be a fillable  form, and the body is capped at 100 MB - a larger one is refused while it is still streaming in.
     * @return [DefaultTemplateSettingsWrapper]
     */
    @Multipart
    @POST("api/2.0/files/settings/defaulttemplate")
    suspend fun uploadDefaultTemplate(@Query("fileExtension") fileExtension: kotlin.String, @Part file: MultipartBody.Part): Response<DefaultTemplateSettingsWrapper>

}
