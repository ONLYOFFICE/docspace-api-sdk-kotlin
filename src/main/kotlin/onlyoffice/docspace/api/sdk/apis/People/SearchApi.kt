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

import onlyoffice.docspace.api.sdk.models.AccountEntryArrayWrapper
import onlyoffice.docspace.api.sdk.models.AccountLoginType
import onlyoffice.docspace.api.sdk.models.AccountSearchArea
import onlyoffice.docspace.api.sdk.models.EmployeeActivationStatus
import onlyoffice.docspace.api.sdk.models.EmployeeArrayWrapper
import onlyoffice.docspace.api.sdk.models.EmployeeFullArrayWrapper
import onlyoffice.docspace.api.sdk.models.EmployeeStatus
import onlyoffice.docspace.api.sdk.models.EmployeeType
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.Payments
import onlyoffice.docspace.api.sdk.models.QuotaFilter
import onlyoffice.docspace.api.sdk.models.SortOrder

interface SearchApi {
    /**
     * GET api/2.0/accounts/file/{id}/search
     * Search accounts for a file
     * Returns the users and groups that match a search, with whether each one has access to the file. Requires the right  to change the access of the file. Other callers get 403. If no file has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. A user or a guest can call it for their own file. They find only the group Everyone and  the accounts they work with. These are the owners and members of their rooms, directly or through a group.  Accounts with their own record that gives access also count. A record on a parent folder counts too. For another  account, they get only the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can  filter by the `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count`  is out of range, the call returns 400.
     * Responses:
     *  - 200: The matching users and groups, each with its access state for the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No file has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAccountsEntriesWithFilesShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-files-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
     * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
     * @return [AccountEntryArrayWrapper]
     */
    @GET("api/2.0/accounts/file/{id}/search")
    suspend fun getAccountsEntriesWithFilesShared(@Path("id") id: kotlin.Int, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<AccountEntryArrayWrapper>

    /**
     * GET api/2.0/accounts/file/{id}/search
     * Search accounts for a file (third-party storage)
     * Returns the users and groups that match a search, with whether each one has access to the file. Requires the right  to change the access of the file. Other callers get 403. If no file has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. A user or a guest can call it for their own file. They find only the group Everyone and  the accounts they work with. These are the owners and members of their rooms, directly or through a group.  Accounts with their own record that gives access also count. A record on a parent folder counts too. For another  account, they get only the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can  filter by the `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count`  is out of range, the call returns 400.
     * Responses:
     *  - 200: The matching users and groups, each with its access state for the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No file has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAccountsEntriesWithFilesShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-files-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
     * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
     * @return [AccountEntryArrayWrapper]
     */
    @GET("api/2.0/accounts/file/{id}/search")
    suspend fun getAccountsEntriesWithFilesShared(@Path("id") id: kotlin.String, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<AccountEntryArrayWrapper>

    /**
     * GET api/2.0/accounts/folder/{id}/search
     * Search accounts for a folder
     * Returns the users and groups that match a search, with whether each one has access to the folder. Requires the  right to change the access of the folder. Other callers get 403. If no folder has the ID, the call returns 404.  The call is read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches  users by first name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user  must match every term between spaces. With `filterSeparator`, a user may match any one term. Groups always match  the whole text, and they include the system group Everyone. The call returns groups first, sorted by name, and  then users. The `count` and `startIndex` parameters page over both together, and the total counts both. The  `excludeShared` flag keeps only accounts without access and wins over `includeShared`. The `includeShared` flag  filters only users, so groups without access still appear. Groups ignore the user filters, such as  `employeeStatus`, `area`, and `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related  to them. With `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner  and for an account with a record that denies access. A user or a guest can call it for their own folder. They find  only the group Everyone and the accounts they work with. These are the owners and members of their rooms, directly  or through a group. Accounts with their own record that gives access also count. A record on a parent folder  counts too. For another account, they get only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400.
     * Responses:
     *  - 200: The matching users and groups, each with its access state for the folder
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No folder has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAccountsEntriesWithFoldersShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-folders-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
     * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
     * @return [AccountEntryArrayWrapper]
     */
    @GET("api/2.0/accounts/folder/{id}/search")
    suspend fun getAccountsEntriesWithFoldersShared(@Path("id") id: kotlin.Int, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<AccountEntryArrayWrapper>

    /**
     * GET api/2.0/accounts/folder/{id}/search
     * Search accounts for a folder (third-party storage)
     * Returns the users and groups that match a search, with whether each one has access to the folder. Requires the  right to change the access of the folder. Other callers get 403. If no folder has the ID, the call returns 404.  The call is read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches  users by first name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user  must match every term between spaces. With `filterSeparator`, a user may match any one term. Groups always match  the whole text, and they include the system group Everyone. The call returns groups first, sorted by name, and  then users. The `count` and `startIndex` parameters page over both together, and the total counts both. The  `excludeShared` flag keeps only accounts without access and wins over `includeShared`. The `includeShared` flag  filters only users, so groups without access still appear. Groups ignore the user filters, such as  `employeeStatus`, `area`, and `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related  to them. With `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner  and for an account with a record that denies access. A user or a guest can call it for their own folder. They find  only the group Everyone and the accounts they work with. These are the owners and members of their rooms, directly  or through a group. Accounts with their own record that gives access also count. A record on a parent folder  counts too. For another account, they get only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400.
     * Responses:
     *  - 200: The matching users and groups, each with its access state for the folder
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No folder has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAccountsEntriesWithFoldersShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-folders-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
     * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
     * @return [AccountEntryArrayWrapper]
     */
    @GET("api/2.0/accounts/folder/{id}/search")
    suspend fun getAccountsEntriesWithFoldersShared(@Path("id") id: kotlin.String, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<AccountEntryArrayWrapper>

    /**
     * GET api/2.0/accounts/room/{id}/search
     * Search accounts for a room
     * Returns the users and groups that match a search, with whether each one has access to the room. Requires the right  to change the access of the room. Other callers get 403. If no room has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. Only a DocSpace admin can filter by the `inviterId` of another account. For other  callers, the call ignores such an `inviterId`. If `count` is out of range, the call returns 400.
     * Responses:
     *  - 200: The matching users and groups, each with its access state for the room
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No room has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAccountsEntriesWithRoomsShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-rooms-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
     * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
     * @return [AccountEntryArrayWrapper]
     */
    @GET("api/2.0/accounts/room/{id}/search")
    suspend fun getAccountsEntriesWithRoomsShared(@Path("id") id: kotlin.Int, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<AccountEntryArrayWrapper>

    /**
     * GET api/2.0/accounts/room/{id}/search
     * Search accounts for a room (third-party storage)
     * Returns the users and groups that match a search, with whether each one has access to the room. Requires the right  to change the access of the room. Other callers get 403. If no room has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. Only a DocSpace admin can filter by the `inviterId` of another account. For other  callers, the call ignores such an `inviterId`. If `count` is out of range, the call returns 400.
     * Responses:
     *  - 200: The matching users and groups, each with its access state for the room
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: No permissions to perform this action
     *  - 404: No room has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getAccountsEntriesWithRoomsShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-rooms-shared/
     *
     *
     * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
     * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
     * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
     * @return [AccountEntryArrayWrapper]
     */
    @GET("api/2.0/accounts/room/{id}/search")
    suspend fun getAccountsEntriesWithRoomsShared(@Path("id") id: kotlin.String, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<AccountEntryArrayWrapper>

    /**
     * GET api/2.0/people/@search/{query}
     * Search users
     * Searches the active accounts of the portal by the term in the path. Requires a DocSpace admin. Other callers get  403, including a room admin. The call skips pending and disabled accounts. The call is read-only. It returns all  matches with full profiles, without paging or a total. With `filterBy` set to `group`, `filterValue` is a group  ID. The call then keeps only the members of that group. If it is not a group ID, the call returns 400. To  search in all states, use `GET api/2.0/people/filter`.
     * Responses:
     *  - 200: The full profiles of the matching active accounts
     *  - 400: `filterValue` is not a group ID while `filterBy` is `group`
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getSearch Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-search/
     *
     *
     * @param query The term to look for, taken from the route. Only accounts with the `Active` status are searched.
     * @param filterBy The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter. (optional)
     * @param filterValue The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/@search/{query}")
    suspend fun getSearch(@Path("query") query: kotlin.String, @Query("filterBy") filterBy: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeFullArrayWrapper>


    /**
    * enum for parameter employeeTypes
    */
    enum class EmployeeTypesGetSimpleByFilter(val value: kotlin.Int) {
        @Json(name = "0") All(0),
        @Json(name = "1") RoomAdmin(1),
        @Json(name = "2") Guest(2),
        @Json(name = "3") DocSpaceAdmin(3),
        @Json(name = "4") User(4)
    }

    /**
     * GET api/2.0/people/simple/filter
     * Filter users in brief
     * Returns a page of the accounts that match all the given filters, with short profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. A DocSpace admin sees more accounts  than a room admin. The call is read-only. The response has the total number of matches. If `count` is out of  range, the call returns 400. If both are set, `employeeType` wins over `employeeTypes`. With `withoutGroup`, the  call ignores `groupId`. The `area` filter cancels the type filters that contradict it. For full profiles with  the same filters, use `GET api/2.0/people/filter`.
     * Responses:
     *  - 200: A page of matching accounts, with their short profiles
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller is a member or a guest
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getSimpleByFilter Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-simple-by-filter/
     *
     *
     * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
     * @param groupId Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set. (optional)
     * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
     * @param employeeType Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped. (optional)
     * @param employeeTypes Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent. (optional)
     * @param isAdministrator Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators. (optional)
     * @param payments Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both. (optional)
     * @param accountLoginType Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them. (optional)
     * @param quotaFilter Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both. (optional)
     * @param withoutGroup Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant. (optional)
     * @param excludeGroup Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`. (optional)
     * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
     * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
     * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all. (optional)
     * @return [EmployeeArrayWrapper]
     */
    @GET("api/2.0/people/simple/filter")
    suspend fun getSimpleByFilter(@Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("groupId") groupId: java.util.UUID? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("employeeType") employeeType: EmployeeType? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<kotlin.Int>? = null, @Query("isAdministrator") isAdministrator: kotlin.Boolean? = null, @Query("payments") payments: Payments? = null, @Query("accountLoginType") accountLoginType: AccountLoginType? = null, @Query("quotaFilter") quotaFilter: QuotaFilter? = null, @Query("withoutGroup") withoutGroup: kotlin.Boolean? = null, @Query("excludeGroup") excludeGroup: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeArrayWrapper>

    /**
     * GET api/2.0/people/file/{id}
     * Search users for a file
     * Returns the portal accounts that match a search, with whether each one has access to the file. Any signed-in user  with read access to the file can call it, except a guest. Other callers get 403. If no file has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. Only a caller with the right to change the access learns who has access. For  other callers, `shared` is always false, and `includeShared` returns an empty list with a total of 0. For them,  `excludeShared` removes no account. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. If the user learns who has access, accounts with their own  record that gives access also count. A record on a parent folder counts too. For another account, a user gets only  the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can filter by the  `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count` is out of  range, the call returns 400. To search users and groups together, use `GET api/2.0/accounts/file/{id}/search`.
     * Responses:
     *  - 200: The matching accounts, each with its access state for the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller is a guest or cannot read the file
     *  - 404: No file has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getUsersWithFilesShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-files-shared/
     *
     *
     * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
     * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
     * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/file/{id}")
    suspend fun getUsersWithFilesShared(@Path("id") id: kotlin.Int, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeFullArrayWrapper>

    /**
     * GET api/2.0/people/file/{id}
     * Search users for a file (third-party storage)
     * Returns the portal accounts that match a search, with whether each one has access to the file. Any signed-in user  with read access to the file can call it, except a guest. Other callers get 403. If no file has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. Only a caller with the right to change the access learns who has access. For  other callers, `shared` is always false, and `includeShared` returns an empty list with a total of 0. For them,  `excludeShared` removes no account. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. If the user learns who has access, accounts with their own  record that gives access also count. A record on a parent folder counts too. For another account, a user gets only  the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can filter by the  `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count` is out of  range, the call returns 400. To search users and groups together, use `GET api/2.0/accounts/file/{id}/search`.
     * Responses:
     *  - 200: The matching accounts, each with its access state for the file
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller is a guest or cannot read the file
     *  - 404: No file has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getUsersWithFilesShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-files-shared/
     *
     *
     * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
     * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
     * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/file/{id}")
    suspend fun getUsersWithFilesShared(@Path("id") id: kotlin.String, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeFullArrayWrapper>

    /**
     * GET api/2.0/people/folder/{id}
     * Search users for a folder
     * Returns the portal accounts that match a search, with whether each one has access to the folder. Any signed-in  user with read access to the folder can call it, except a guest. Other callers get 403. If no folder has the ID,  the call returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the  other filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it  returns only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each  profile shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it,  and `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With  `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an  account with a record that denies access. Only a caller with the right to change the access learns who has access.  A member of a room also learns it if the folder is that room. For other callers, `shared` is always false, and  `includeShared` returns an empty list with a total of 0. For them, `excludeShared` removes no account. A user sees  only the accounts they work with. These are the owners and members of the user's rooms, directly or through a  group. If the user learns who has access, accounts with their own record that gives access also count. A record on  a parent folder counts too. For another account, a user gets only the id, names, email, avatars, type flags,  status, and `shared`. Only a DocSpace admin can filter by the `inviterId` of another account. For other callers,  the call ignores such an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups  together, use `GET api/2.0/accounts/folder/{id}/search`.
     * Responses:
     *  - 200: The matching accounts, each with its access state for the folder
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller is a guest or cannot read the folder
     *  - 404: No folder has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getUsersWithFoldersShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-folders-shared/
     *
     *
     * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
     * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
     * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/folder/{id}")
    suspend fun getUsersWithFoldersShared(@Path("id") id: kotlin.Int, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeFullArrayWrapper>

    /**
     * GET api/2.0/people/folder/{id}
     * Search users for a folder (third-party storage)
     * Returns the portal accounts that match a search, with whether each one has access to the folder. Any signed-in  user with read access to the folder can call it, except a guest. Other callers get 403. If no folder has the ID,  the call returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the  other filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it  returns only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each  profile shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it,  and `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With  `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an  account with a record that denies access. Only a caller with the right to change the access learns who has access.  A member of a room also learns it if the folder is that room. For other callers, `shared` is always false, and  `includeShared` returns an empty list with a total of 0. For them, `excludeShared` removes no account. A user sees  only the accounts they work with. These are the owners and members of the user's rooms, directly or through a  group. If the user learns who has access, accounts with their own record that gives access also count. A record on  a parent folder counts too. For another account, a user gets only the id, names, email, avatars, type flags,  status, and `shared`. Only a DocSpace admin can filter by the `inviterId` of another account. For other callers,  the call ignores such an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups  together, use `GET api/2.0/accounts/folder/{id}/search`.
     * Responses:
     *  - 200: The matching accounts, each with its access state for the folder
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller is a guest or cannot read the folder
     *  - 404: No folder has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getUsersWithFoldersShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-folders-shared/
     *
     *
     * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
     * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
     * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/folder/{id}")
    suspend fun getUsersWithFoldersShared(@Path("id") id: kotlin.String, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeFullArrayWrapper>

    /**
     * GET api/2.0/people/room/{id}
     * Search users for a room
     * Returns the portal accounts that match a search, with whether each one has access to the room. Any signed-in user  with read access to the room can call it, except a guest. Other callers get 403. If no room has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. Accounts with their own record on the room that gives access  also count. For another account, a user gets only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups together, use `GET  api/2.0/accounts/room/{id}/search`.
     * Responses:
     *  - 200: The matching accounts, each with its access state for the room
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller is a guest or cannot read the room
     *  - 404: No room has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getUsersWithRoomShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-room-shared/
     *
     *
     * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
     * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
     * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/room/{id}")
    suspend fun getUsersWithRoomShared(@Path("id") id: kotlin.Int, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeFullArrayWrapper>

    /**
     * GET api/2.0/people/room/{id}
     * Search users for a room (third-party storage)
     * Returns the portal accounts that match a search, with whether each one has access to the room. Any signed-in user  with read access to the room can call it, except a guest. Other callers get 403. If no room has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. Accounts with their own record on the room that gives access  also count. For another account, a user gets only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups together, use `GET  api/2.0/accounts/room/{id}/search`.
     * Responses:
     *  - 200: The matching accounts, each with its access state for the room
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller is a guest or cannot read the room
     *  - 404: No room has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getUsersWithRoomShared Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-room-shared/
     *
     *
     * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
     * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
     * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
     * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
     * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
     * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
     * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/room/{id}")
    suspend fun getUsersWithRoomShared(@Path("id") id: kotlin.String, @Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("excludeShared") excludeShared: kotlin.Boolean? = null, @Query("includeShared") includeShared: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<EmployeeType>? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeFullArrayWrapper>


    /**
    * enum for parameter employeeTypes
    */
    enum class EmployeeTypesSearchUsersByExtendedFilter(val value: kotlin.Int) {
        @Json(name = "0") All(0),
        @Json(name = "1") RoomAdmin(1),
        @Json(name = "2") Guest(2),
        @Json(name = "3") DocSpaceAdmin(3),
        @Json(name = "4") User(4)
    }

    /**
     * GET api/2.0/people/filter
     * Filter users in detail
     * Returns a page of the accounts that match all the given filters, with full profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. A DocSpace admin sees more accounts  than a room admin. The call is read-only and works on an unpaid portal. The response has the total number of  matches. If `count` is out of range, the call returns 400. If both are set, `employeeType` wins over  `employeeTypes`. With `withoutGroup`, the call ignores `groupId`. The `area` filter cancels the type filters  that contradict it. For short profiles with the same filters, use `GET api/2.0/people/simple/filter`.
     * Responses:
     *  - 200: A page of matching accounts, with their full profiles
     *  - 400: A parameter has the wrong type, or the `count` is outside its allowed range
     *  - 403: The caller is a member or a guest
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for searchUsersByExtendedFilter Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-extended-filter/
     *
     *
     * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
     * @param groupId Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set. (optional)
     * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
     * @param employeeType Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped. (optional)
     * @param employeeTypes Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent. (optional)
     * @param isAdministrator Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators. (optional)
     * @param payments Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both. (optional)
     * @param accountLoginType Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them. (optional)
     * @param quotaFilter Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both. (optional)
     * @param withoutGroup Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant. (optional)
     * @param excludeGroup Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`. (optional)
     * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
     * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
     * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it. (optional)
     * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
     * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
     * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
     * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
     * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
     * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/filter")
    suspend fun searchUsersByExtendedFilter(@Query("employeeStatus") employeeStatus: EmployeeStatus? = null, @Query("groupId") groupId: java.util.UUID? = null, @Query("activationStatus") activationStatus: EmployeeActivationStatus? = null, @Query("employeeType") employeeType: EmployeeType? = null, @Query("employeeTypes") employeeTypes: @JvmSuppressWildcards kotlin.collections.List<kotlin.Int>? = null, @Query("isAdministrator") isAdministrator: kotlin.Boolean? = null, @Query("payments") payments: Payments? = null, @Query("accountLoginType") accountLoginType: AccountLoginType? = null, @Query("quotaFilter") quotaFilter: QuotaFilter? = null, @Query("withoutGroup") withoutGroup: kotlin.Boolean? = null, @Query("excludeGroup") excludeGroup: kotlin.Boolean? = null, @Query("invitedByMe") invitedByMe: kotlin.Boolean? = null, @Query("inviterId") inviterId: java.util.UUID? = null, @Query("area") area: AccountSearchArea? = null, @Query("count") count: kotlin.Int? = null, @Query("startIndex") startIndex: kotlin.Int? = null, @Query("sortBy") sortBy: kotlin.String? = null, @Query("sortOrder") sortOrder: SortOrder? = null, @Query("filterSeparator") filterSeparator: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeFullArrayWrapper>

    /**
     * GET api/2.0/people/search
     * Search users by query
     * Searches the active accounts of the portal by the term in `query`. Requires a DocSpace admin. Other callers get  403, including a room admin. The call skips pending and disabled accounts. The call is read-only. It returns all  matches with full profiles, without paging or a total. It has no group filter. To filter by group, use  `GET api/2.0/people/@search/{query}`. To search in all states, use `GET api/2.0/people/filter`.
     * Responses:
     *  - 200: The full profiles of the matching active accounts
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for searchUsersByQuery Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-query/
     *
     *
     * @param query The term to look for. Only accounts with the `Active` status are searched, and this is the only parameter the  operation reads. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/search")
    suspend fun searchUsersByQuery(@Query("query") query: kotlin.String? = null): Response<EmployeeFullArrayWrapper>

    /**
     * GET api/2.0/people/status/{status}/search
     * Search users by status filter
     * Searches the accounts with the status from the route. The term in `query` must be in the name, user name, email,  or contacts. Requires a DocSpace admin. Other callers get 403, including a room admin. The call is read-only. It  matches the term as a substring and ignores case. If `query` is missing, the call returns 400. With `filterBy`  set to `group`, `filterValue` is a group ID. The call then keeps only the members of that group. If it is not a  group ID, the call returns 400. The list has no paging, no total, and no fixed order. For a page with a total,  use `GET api/2.0/people/filter`.
     * Responses:
     *  - 200: The full profiles of the matching accounts
     *  - 400: A parameter has the wrong type, `query` is missing, or `filterValue` is not a group ID while `filterBy` is `group`
     *  - 403: The caller is not a DocSpace administrator
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for searchUsersByStatus Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-status/
     *
     *
     * @param status The account state to search in, taken from the route: `Active` for working accounts, `Terminated` for  disabled ones, `Pending` for open invitations, or `All` for every state.
     * @param query The term to look for, matched as a case-insensitive substring of the first name, the last name, the user  name, the email and the contacts. It is required in practice, because the search cannot run without it. (optional)
     * @param filterBy The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter. (optional)
     * @param filterValue The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted. (optional)
     * @return [EmployeeFullArrayWrapper]
     */
    @GET("api/2.0/people/status/{status}/search")
    suspend fun searchUsersByStatus(@Path("status") status: EmployeeStatus, @Query("query") query: kotlin.String? = null, @Query("filterBy") filterBy: kotlin.String? = null, @Query("filterValue") filterValue: kotlin.String? = null): Response<EmployeeFullArrayWrapper>

}
