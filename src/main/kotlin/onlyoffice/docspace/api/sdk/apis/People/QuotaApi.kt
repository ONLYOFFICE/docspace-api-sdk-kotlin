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


package onlyoffice.docspace.api.sdk.apis.People

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.EmployeeFullArrayWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.UpdateMembersQuotaRequestDto

interface QuotaApi {
    /**
     * PUT api/2.0/people/resetquota
     * Reset a user quota limit
     * Resets the storage limit of the listed accounts to the portal default. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. On a hosted portal, the  tariff must include storage statistics. Otherwise the call returns 402. The call reads only `userIds` from the  body. It skips system accounts without an error. The call changes data. You can repeat it with the same body. It  returns the accounts with the portal default as their limit. The call deletes nothing and frees no space. To set  a limit for an account, use `PUT api/2.0/people/userquota`.
     * Responses:
     *  - 200: The accounts that now follow the portal default limit
     *  - 402: The tariff of a hosted portal does not include the storage statistics feature
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for resetUsersQuota Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-users-quota/
     *
     *
     * @param updateMembersQuotaRequestDto  (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @PUT("api/2.0/people/resetquota")
    suspend fun resetUsersQuota(@Body updateMembersQuotaRequestDto: UpdateMembersQuotaRequestDto? = null): Response<EmployeeFullArrayWrapper>

    /**
     * PUT api/2.0/people/userquota
     * Change a user quota limit
     * Sets a storage limit for each listed account, instead of the portal default. Pass `quota` as a whole number of  bytes. The value -1 means no limit, and -2 returns the account to the portal default. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  returns 400 if `quota` is not a whole number or is over the storage the tariff allows. On a standalone  installation, it also returns 400 for a value over the portal quota. The call changes data. You can repeat it  with the same body. It skips system accounts without an error. It returns the changed accounts. A limit deletes  nothing and frees no space. While user quotas are on, an account over its limit cannot add more files. To return  accounts to the portal default, use `PUT api/2.0/people/resetquota`.
     * Responses:
     *  - 200: The accounts whose limit was changed
     *  - 400: The value is not a whole number of bytes, or it exceeds the storage the portal allows
     *  - 403: No permissions to perform this action
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateUserQuota Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-user-quota/
     *
     *
     * @param updateMembersQuotaRequestDto  (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @PUT("api/2.0/people/userquota")
    suspend fun updateUserQuota(@Body updateMembersQuotaRequestDto: UpdateMembersQuotaRequestDto? = null): Response<EmployeeFullArrayWrapper>

}
