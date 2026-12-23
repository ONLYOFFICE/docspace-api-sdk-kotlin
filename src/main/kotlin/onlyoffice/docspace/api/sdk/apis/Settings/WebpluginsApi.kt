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
import onlyoffice.docspace.api.sdk.models.MemberWebPluginArrayWrapper
import onlyoffice.docspace.api.sdk.models.MemberWebPluginWrapper
import onlyoffice.docspace.api.sdk.models.SetMemberWebPluginRequest
import onlyoffice.docspace.api.sdk.models.WebPluginArrayWrapper
import onlyoffice.docspace.api.sdk.models.WebPluginRequest
import onlyoffice.docspace.api.sdk.models.WebPluginWrapper

interface WebpluginsApi {
    /**
     * POST api/2.0/settings/webplugins
     * Add a web plugin
     * Installs a web plugin from an uploaded package and switches it on. Without `personal`, the plugin serves the  portal. With `personal` set to true, it serves the caller alone. Send a `.zip` archive with `config.json` and  `plugin.js` as `multipart/form-data`. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. With `personal` set to true, any signed-in user can call it, except  a guest. A guest gets 403. The call also returns 403 while the installation turns off web plugins or their  upload. With `personal`, it also returns 403 while the installation turns off personal plugins. While the portal  limits developer tools to DocSpace admins, a personal upload by any other caller returns 403 too. The personal  plugins installed before keep working, and their owner can only switch them off or delete them. With `system` set to true, a  standalone installation installs an installation-wide plugin. Elsewhere `system` returns 403. An installation-wide  upload returns 400 while a portal plugin of any portal has its `name` or `pluginName`. A package that keeps  the `name` and `pluginName` of an installed installation-wide plugin is accepted. The check skips a portal whose  plugins cannot be read. It also misses a portal plugin uploaded at the same time. With both `system`  and `personal`, the call returns 400. The call changes data and can be repeated. A package with an installed  name replaces its files and keeps its settings. A portal plugin's domains go into the portal Content Security  Policy. A personal plugin's domains apply to the caller's pages only. Domains that would make the header too large  return 403. The call then changes nothing. A concurrent portal policy change can still give 403 after the  install. A personal upload still succeeds when the check fails or a concurrent change overtakes it. The  caller's pages then get the portal header. A personal  plugin whose `cspDomains` lists an invalid address or is too long returns 400. A bad package or manifest returns 400. A `pluginName` that another portal or installation-wide  plugin uses also returns 400. For a personal plugin, so does one that another personal plugin of the caller  uses. A personal plugin with the `name` of a portal plugin returns 400 too. A new plugin returns 400 at 100  portal plugins or 10 personal ones by default. A request that carries the session cookie or Basic credentials must come  from a portal page. Otherwise the call returns 403. A script uses a Bearer token or an API key without the  session cookie.  With `personal`, the call returns 409 while another change of the caller's personal plugins is still running.  A failure after the upload started to store the package returns 500. The plugin may or may not be installed  then, and the call can be repeated.
     * Responses:
     *  - 200: The installed web plugin, enabled, with the `url` its script is served from
     *  - 400: The uploaded package is missing, more than one file was sent, the package is of the wrong type, empty or too large, the archive or its manifest is rejected, another portal or installation-wide plugin, or another personal plugin of the caller for a personal upload, uses its `pluginName`, an installation-wide upload takes the `name` or `pluginName` of a portal plugin of any portal, a personal plugin takes the `name` or `pluginName` of a portal or installation-wide plugin or its `cspDomains` lists an invalid address or is too long, `personal` is combined with `system`, or the portal or the caller already holds the maximum number of plugins
     *  - 403: The caller has no portal-settings right, or for a personal plugin is a guest, personal plugins are switched off for the installation, or the portal limits developer tools to administrators and the caller is not a DocSpace admin; the request is not a form, the request carries the session cookie or Basic credentials and does not come from a portal page, web plugins or plugin uploads are switched off for the installation, `system` was requested outside a standalone installation, or the domains the plugin declares would push the Content Security Policy header over its size limit
     *  - 409: Another change of the personal web plugins of the same member is still in progress; nothing was changed, and the call can be repeated
     *  - 500: The upload failed after it started to store the package; the plugin may or may not be installed, and the call can be repeated
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for addWebPluginFromFile Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-web-plugin-from-file/
     *
     *
     * @param system Whether the plugin is installed for every portal of the installation rather than only this one. An  installation-wide plugin hides a portal plugin that carries the same name. (optional)
     * @param personal Whether the plugin is installed for the calling user alone rather than for the portal. (optional)
     * @return [WebPluginWrapper]
     */
    @POST("api/2.0/settings/webplugins")
    suspend fun addWebPluginFromFile(@Query("system") system: kotlin.Boolean? = null, @Query("personal") personal: kotlin.Boolean? = null): Response<WebPluginWrapper>

    /**
     * DELETE api/2.0/settings/personalwebplugins/plugins/{userId}/{name}
     * Delete a member's web plugin
     * Deletes a personal web plugin of a member together with the files of its package. Take the member from  `createBy` and the name from `name` of `GET api/2.0/settings/personalwebplugins/plugins`. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  also returns 403 while the installation turns off web plugins. It works on the plugins of every member, the  owner included. It also works while the installation forbids deleting the portal's own plugins. The call ignores  the case of the name. The call cannot be undone. It also deletes the state and the settings the member stored for the plugin. The call returns 400 if  `userId` is not a valid GUID. It returns 404 if the member has no plugin with this name. A repeated call  returns 404 too.  The call returns 409 while another change of the member's personal plugins is still running.
     * Responses:
     *  - 200: The personal web plugin of the member and the files of its package are removed
     *  - 400: The member identifier is not a valid GUID
     *  - 403: The caller has no portal-settings right, or the installation turns off web plugins
     *  - 404: The member has no personal web plugin with this manifest name
     *  - 409: Another change of the personal web plugins of the same member is still in progress; nothing was changed, and the call can be repeated
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteMemberWebPlugin Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-member-web-plugin/
     *
     *
     * @param userId The member who installed the plugin for themselves: the `id` of the `createBy` object that  `GET api/2.0/settings/personalwebplugins/plugins` returns with the plugin.
     * @param name The plugin, by the manifest name that `GET api/2.0/settings/personalwebplugins/plugins` publishes as `name`.
     * @return [Unit]
     */
    @DELETE("api/2.0/settings/personalwebplugins/plugins/{userId}/{name}")
    suspend fun deleteMemberWebPlugin(@Path("userId") userId: java.util.UUID, @Path("name") name: kotlin.String): Response<Unit>

    /**
     * DELETE api/2.0/settings/webplugins/{name}
     * Delete a web plugin
     * Deletes a web plugin together with the files of its package. Without `personal`, it deletes a portal plugin.  With `personal` set to true, it deletes one of the caller's personal plugins. A portal plugin of the same name  stays installed. Take the name, in any case, from the `name` field of `GET api/2.0/settings/webplugins`.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. With `personal` set to true, any signed-in user can call it, except a guest. A guest gets 403. The call  also returns 403 while the installation turns off web plugins. With `personal`, it also returns 403 while the  installation turns off personal plugins. A portal plugin also needs plugin deletion on. A plugin with `system` set to true is installation-wide. Only a standalone installation can  delete it, from every portal. Elsewhere the call returns 403. The call cannot be undone. It deletes the stored  state and settings of the plugin. For a portal plugin, it also removes its domains from the portal Content  Security Policy. Uploading the package again with `POST api/2.0/settings/webplugins` restores the plugin without  its old settings. If no plugin has this name or its files are missing, the call returns 404. A repeated call  also returns 404.  With `personal`, the call returns 409 while another change of the caller's personal plugins is still running.
     * Responses:
     *  - 200: The web plugin and the files of its package are removed
     *  - 403: Web plugins are switched off; for a portal plugin plugin deletion is switched off, the caller has no portal-settings right, or the plugin is installation-wide outside a standalone installation; for a personal plugin the caller is a guest or personal plugins are switched off for the installation
     *  - 404: No web plugin with this manifest name is installed at the level asked for, or the files of its package are missing from storage
     *  - 409: Another change of the personal web plugins of the same member is still in progress; nothing was changed, and the call can be repeated
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteWebPlugin Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-web-plugin/
     *
     *
     * @param name The plugin to act on, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`, matched  without regard to case. It is neither the localized display name nor the JavaScript object name in  `pluginName`.
     * @param personal Whether the plugin addressed is the calling user's personal plugin rather than a plugin of the portal. (optional)
     * @return [Unit]
     */
    @DELETE("api/2.0/settings/webplugins/{name}")
    suspend fun deleteWebPlugin(@Path("name") name: kotlin.String, @Query("personal") personal: kotlin.Boolean? = null): Response<Unit>

    /**
     * GET api/2.0/settings/personalwebplugins/plugins
     * List members' web plugins
     * Returns the personal web plugins that the members of the portal installed for themselves. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  also returns 403 while the installation turns off web plugins. The call is read-only. The list includes  plugins hidden by a portal plugin, and the plugins kept while the installation turns off personal plugins. It  also includes the  plugins of deleted members. It is empty when the installation keeps no storage for personal plugins. The plugins  come without the `settings` field. The `enabled` field is the state stored for the member. A plugin hidden by a  portal plugin keeps that state but does not run. The list is ordered by `name`, then by the member's ID. The  call pages with `startIndex` and `count`, up to 100 plugins a page. The response gives the number of all the  members' plugins in `total`. If `count` or `startIndex` is out of its range, the call returns 400. After a portal restore,  the list can miss the restored plugins for up to an hour. An upload of a new personal  plugin is refused once its member holds 10 by default. To switch a plugin off for its member, use  `PUT api/2.0/settings/personalwebplugins/plugins/{userId}/{name}`.
     * Responses:
     *  - 200: One page of the personal web plugins of all members, each with its member in `createBy`, with the total count reported beside them
     *  - 400: The `count` or `startIndex` is outside its allowed range
     *  - 403: The caller has no portal-settings right, or the installation turns off web plugins
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getMembersWebPlugins Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-members-web-plugins/
     *
     *
     * @param count How many plugins one page may hold. The maximum is also the default. (optional)
     * @param startIndex How many plugins to skip before the page begins, in the order of the list. Advance it by `count` to read the  next page. (optional)
     * @return [MemberWebPluginArrayWrapper]
     */
    @GET("api/2.0/settings/personalwebplugins/plugins")
    suspend fun getMembersWebPlugins(@Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null): Response<MemberWebPluginArrayWrapper>

    /**
     * GET api/2.0/settings/webplugins/{name}
     * Get a web plugin by name
     * Returns one web plugin by its manifest name. Without `personal`, the call searches the portal plugins,  including the installation-wide ones. With `personal` set to true, it searches only the caller's personal  plugins. Take the name from the `name` field of `GET api/2.0/settings/webplugins`. The call ignores the case of  the name. Any signed-in user can call it. With `personal`, a guest gets 403. With `personal`, every caller also gets  403 while the installation turns off personal plugins. If the installation turns off web plugins, the call returns 403. The call is  read-only, except that it switches off a plugin whose stored settings cannot be decrypted. The response  includes the `enabled` state and the `settings` stored for the plugin. If no  plugin has this name, the call returns 404. To change the state of the plugin, use  `PUT api/2.0/settings/webplugins/{name}`.
     * Responses:
     *  - 200: The requested web plugin with the state stored for it
     *  - 403: Web plugins are switched off for the installation, or `personal=true` was sent by a guest or while personal plugins are switched off for the installation
     *  - 404: No web plugin with this manifest name is installed at the level asked for
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getWebPlugin Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-plugin/
     *
     *
     * @param name The plugin to act on, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`, matched  without regard to case. It is neither the localized display name nor the JavaScript object name in  `pluginName`.
     * @param personal Whether the plugin addressed is the calling user's personal plugin rather than a plugin of the portal. (optional)
     * @return [WebPluginWrapper]
     */
    @GET("api/2.0/settings/webplugins/{name}")
    suspend fun getWebPlugin(@Path("name") name: kotlin.String, @Query("personal") personal: kotlin.Boolean? = null): Response<WebPluginWrapper>

    /**
     * GET api/2.0/settings/webplugins
     * Get web plugins
     * Returns the web plugins available to the caller. The installation-wide plugins come first, then the portal  plugins, then the caller's personal plugins. The list leaves out a portal plugin with the name of an  installation-wide plugin. It also leaves out a personal plugin whose `name` or `pluginName` a plugin above uses.  With `personal` set to true, the call returns only the caller's personal plugins, the hidden ones included. Any  signed-in user can call it. With `personal`, a guest gets 403. With `personal`, every caller also gets 403 while  the installation turns off personal plugins. If the installation turns off web plugins, the call returns 403. The call is read-only, except that it  switches off a plugin whose stored settings cannot be decrypted. Without `personal`, it refreshes the caller's  personal Content Security Policy. It also sets or clears the `asc_personal_csp` cookie that  `GET api/2.0/security/csp` reads. Each entry includes the `enabled` state and the `settings` stored for the  plugin. The `personal` field marks the caller's own. With `enabled` set, the call returns only the plugins in  that state. An empty list means that there are no plugins of this kind. The list has no paging. It holds at most 100  portal and installation-wide plugins by default. To get one plugin, use  `GET api/2.0/settings/webplugins/{name}`.
     * Responses:
     *  - 200: The web plugins available to the caller, the installation-wide ones first and the personal ones last
     *  - 403: Web plugins are switched off for the installation, or `personal=true` was sent by a guest or while personal plugins are switched off for the installation
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getWebPlugins Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-plugins/
     *
     *
     * @param enabled Which plugins are kept: `true` the ones switched on, `false` the ones switched off. Omitting it lists every  installed plugin whatever its state. (optional)
     * @param personal Whether to list the calling user's personal plugins alone instead of every plugin available to the caller. (optional)
     * @return [WebPluginArrayWrapper]
     */
    @GET("api/2.0/settings/webplugins")
    suspend fun getWebPlugins(@Query("enabled") enabled: kotlin.Boolean? = null, @Query("personal") personal: kotlin.Boolean? = null): Response<WebPluginArrayWrapper>

    /**
     * PUT api/2.0/settings/webplugins/{name}/refresh
     * Refresh a web plugin
     * Reloads a web plugin whose files someone replaced in storage without an upload. For example, a deployment can  put a new version of an installation-wide plugin in storage. Take the name from the `name` field of  `GET api/2.0/settings/webplugins`. The call ignores the case of the name. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. If the installation turns  off web plugins, the call also returns 403. The call compares the version it serves with the `version` of the  manifest in storage. The server reloads the plugin list if they differ or the plugin appeared or disappeared.  For an installation-wide plugin, it reloads the list of every portal. The call changes data only then, so you  can repeat it. It does not change the stored state, the settings, or the portal Content Security Policy. After a  reload, the members of this portal get their personal policy computed anew. The call does not check personal  plugins. The call returns the plugin as the portal serves it after the check. If no plugin  has this name after the check, the call returns 404. To install a new version, use  `POST api/2.0/settings/webplugins`.
     * Responses:
     *  - 200: The web plugin as served after the version check
     *  - 403: The caller has no portal-settings right, or web plugins are switched off for the installation
     *  - 404: No web plugin with this manifest name is available in the portal after the check
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for refreshWebPlugin Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/refresh-web-plugin/
     *
     *
     * @param name The plugin to check, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`. It is neither  the localized display name nor the JavaScript object name in `pluginName`.
     * @return [WebPluginWrapper]
     */
    @PUT("api/2.0/settings/webplugins/{name}/refresh")
    suspend fun refreshWebPlugin(@Path("name") name: kotlin.String): Response<WebPluginWrapper>

    /**
     * PUT api/2.0/settings/personalwebplugins/plugins/{userId}/{name}
     * Switch a member's web plugin
     * Switches a personal web plugin of a member on or off for that member. Take the member from `createBy` and the  name from `name` of `GET api/2.0/settings/personalwebplugins/plugins`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call also returns 403  while the installation turns off web plugins. It works on the plugins of every member, the owner included. The  call changes data, and you can repeat it with the same body. A call that keeps the state changes nothing.  The call ignores the case of the name. It keeps the settings the member saved. The member can switch the  plugin on again. A member who is not a DocSpace admin cannot while the portal limits developer tools to  administrators. Nor can a guest, or anyone while the installation turns off personal plugins. The call returns 400 if `userId` is not a valid GUID or the body  cannot be read. It returns 404 if the member has no plugin with this name. To remove the plugin, use  `DELETE api/2.0/settings/personalwebplugins/plugins/{userId}/{name}`.  The call returns 409 while another change of the member's personal plugins is still running.
     * Responses:
     *  - 200: The personal web plugin of the member after the change
     *  - 400: The member identifier is not a valid GUID, or the request body cannot be read
     *  - 403: The caller has no portal-settings right, or the installation turns off web plugins
     *  - 404: The member has no personal web plugin with this manifest name
     *  - 409: Another change of the personal web plugins of the same member is still in progress; nothing was changed, and the call can be repeated
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setMemberWebPlugin Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-member-web-plugin/
     *
     *
     * @param userId The member who installed the plugin for themselves: the `id` of the `createBy` object that  `GET api/2.0/settings/personalwebplugins/plugins` returns with the plugin.
     * @param name The plugin, by the manifest name that `GET api/2.0/settings/personalwebplugins/plugins` publishes as `name`.
     * @param setMemberWebPluginRequest The state the plugin is to have for the member.
     * @return [MemberWebPluginWrapper]
     */
    @PUT("api/2.0/settings/personalwebplugins/plugins/{userId}/{name}")
    suspend fun setMemberWebPlugin(@Path("userId") userId: java.util.UUID, @Path("name") name: kotlin.String, @Body setMemberWebPluginRequest: SetMemberWebPluginRequest): Response<MemberWebPluginWrapper>

    /**
     * PUT api/2.0/settings/webplugins/{name}
     * Update a web plugin
     * Switches an installed web plugin on or off and saves its settings string. Without `personal`, it changes a  portal plugin. With `personal` set to true, it changes one of the caller's personal plugins. Take the name, in  any case, from the `name` field of `GET api/2.0/settings/webplugins`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. With `personal` set to true,  any signed-in user can call it, except a guest. A guest gets 403. The call also returns 403 while the  installation turns off web plugins. With `personal`, it also returns 403 while the installation turns off  personal plugins. While the portal limits developer tools to DocSpace admins, other callers can only switch a  personal plugin off. A call with `enabled` true or with other settings returns 403.  The call changes data. The body replaces the stored state and settings, so you can repeat the  call with the same body. Switching a portal plugin on adds its manifest domains to the portal Content Security Policy. Switching it  off removes them. Switching a plugin on can add domains that make a policy header too large. Then the call  returns 403 and changes nothing. A concurrent portal policy change can still give 403 after the switch. A  personal switch-on still succeeds when the check fails or a concurrent change overtakes it. The caller's pages  then get the portal header. A personal plugin keeps its state for the caller alone. The call returns  400 if the body has no `settings` or `settings` is too long. If no plugin has this name, the call returns 404. To install a plugin, use  `POST api/2.0/settings/webplugins`.  With `personal`, the call returns 409 while another change of the caller's personal plugins is still running.
     * Responses:
     *  - 200: The state and the settings of the web plugin are saved
     *  - 400: The request body cannot be read or has no `settings`, or `settings` is longer than 4096 characters
     *  - 403: The caller has no portal-settings right, or for a personal plugin is a guest, personal plugins are switched off for the installation, or the portal limits developer tools to administrators and a caller who is not a DocSpace admin sends `enabled` true or other settings; web plugins are switched off for the installation, or switching the plugin on would push the Content Security Policy header over its size limit
     *  - 404: No web plugin with this manifest name is installed at the level asked for
     *  - 409: Another change of the personal web plugins of the same member is still in progress; nothing was changed, and the call can be repeated
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateWebPlugin Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-web-plugin/
     *
     *
     * @param name The plugin to change, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`, matched  without regard to case. It is neither the localized display name nor the JavaScript object name in  `pluginName`, so it cannot be read off the interface.
     * @param webPluginRequest The whole state the plugin is to have afterwards. It replaces what was stored instead of merging into it, so  both the enabled flag and the settings have to be sent every time.
     * @param personal Whether the plugin to change is the calling user's personal plugin rather than a plugin of the portal. (optional)
     * @return [Unit]
     */
    @PUT("api/2.0/settings/webplugins/{name}")
    suspend fun updateWebPlugin(@Path("name") name: kotlin.String, @Body webPluginRequest: WebPluginRequest, @Query("personal") personal: kotlin.Boolean? = null): Response<Unit>

}
