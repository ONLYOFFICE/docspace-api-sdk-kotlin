# SearchApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getAccountsEntriesWithFilesShared**](PeopleSearchApi.md#getAccountsEntriesWithFilesShared) | **GET** api/2.0/accounts/file/{id}/search | Search accounts for a file |
| [**getAccountsEntriesWithFilesShared**](PeopleSearchApi.md#getAccountsEntriesWithFilesShared-thirdparty) | **GET** api/2.0/accounts/file/{id}/search | Search accounts for a file (third-party storage) |
| [**getAccountsEntriesWithFoldersShared**](PeopleSearchApi.md#getAccountsEntriesWithFoldersShared) | **GET** api/2.0/accounts/folder/{id}/search | Search accounts for a folder |
| [**getAccountsEntriesWithFoldersShared**](PeopleSearchApi.md#getAccountsEntriesWithFoldersShared-thirdparty) | **GET** api/2.0/accounts/folder/{id}/search | Search accounts for a folder (third-party storage) |
| [**getAccountsEntriesWithRoomsShared**](PeopleSearchApi.md#getAccountsEntriesWithRoomsShared) | **GET** api/2.0/accounts/room/{id}/search | Search accounts for a room |
| [**getAccountsEntriesWithRoomsShared**](PeopleSearchApi.md#getAccountsEntriesWithRoomsShared-thirdparty) | **GET** api/2.0/accounts/room/{id}/search | Search accounts for a room (third-party storage) |
| [**getSearch**](PeopleSearchApi.md#getSearch) | **GET** api/2.0/people/@search/{query} | Search users |
| [**getSimpleByFilter**](PeopleSearchApi.md#getSimpleByFilter) | **GET** api/2.0/people/simple/filter | Filter users in brief |
| [**getUsersWithFilesShared**](PeopleSearchApi.md#getUsersWithFilesShared) | **GET** api/2.0/people/file/{id} | Search users for a file |
| [**getUsersWithFilesShared**](PeopleSearchApi.md#getUsersWithFilesShared-thirdparty) | **GET** api/2.0/people/file/{id} | Search users for a file (third-party storage) |
| [**getUsersWithFoldersShared**](PeopleSearchApi.md#getUsersWithFoldersShared) | **GET** api/2.0/people/folder/{id} | Search users for a folder |
| [**getUsersWithFoldersShared**](PeopleSearchApi.md#getUsersWithFoldersShared-thirdparty) | **GET** api/2.0/people/folder/{id} | Search users for a folder (third-party storage) |
| [**getUsersWithRoomShared**](PeopleSearchApi.md#getUsersWithRoomShared) | **GET** api/2.0/people/room/{id} | Search users for a room |
| [**getUsersWithRoomShared**](PeopleSearchApi.md#getUsersWithRoomShared-thirdparty) | **GET** api/2.0/people/room/{id} | Search users for a room (third-party storage) |
| [**searchUsersByExtendedFilter**](PeopleSearchApi.md#searchUsersByExtendedFilter) | **GET** api/2.0/people/filter | Filter users in detail |
| [**searchUsersByQuery**](PeopleSearchApi.md#searchUsersByQuery) | **GET** api/2.0/people/search | Search users by query |
| [**searchUsersByStatus**](PeopleSearchApi.md#searchUsersByStatus) | **GET** api/2.0/people/status/{status}/search | Search users by status filter |



<a id="getAccountsEntriesWithFilesShared"></a>
# **getAccountsEntriesWithFilesShared**
> AccountEntryArrayWrapper getAccountsEntriesWithFilesShared (kotlin.Int id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the users and groups that match a search, with whether each one has access to the file. Requires the right  to change the access of the file. Other callers get 403. If no file has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. A user or a guest can call it for their own file. They find only the group Everyone and  the accounts they work with. These are the owners and members of their rooms, directly or through a group.  Accounts with their own record that gives access also count. A record on a parent folder counts too. For another  account, they get only the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can  filter by the `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count`  is out of range, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-files-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. | [optional] |

### Return type

[**AccountEntryArrayWrapper**](AccountEntryArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.Int = 1234 // kotlin.Int | The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account.

launch(Dispatchers.IO) {
    val result : AccountEntryArrayWrapper = webService.getAccountsEntriesWithFilesShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAccountsEntriesWithFilesShared-thirdparty"></a>
# **getAccountsEntriesWithFilesShared** (third-party storage)
> AccountEntryArrayWrapper getAccountsEntriesWithFilesShared (kotlin.String id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the users and groups that match a search, with whether each one has access to the file. Requires the right  to change the access of the file. Other callers get 403. If no file has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. A user or a guest can call it for their own file. They find only the group Everyone and  the accounts they work with. These are the owners and members of their rooms, directly or through a group.  Accounts with their own record that gives access also count. A record on a parent folder counts too. For another  account, they get only the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can  filter by the `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count`  is out of range, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-files-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. | [optional] |

### Return type

[**AccountEntryArrayWrapper**](AccountEntryArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account.

launch(Dispatchers.IO) {
    val result : AccountEntryArrayWrapper = webService.getAccountsEntriesWithFilesShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAccountsEntriesWithFoldersShared"></a>
# **getAccountsEntriesWithFoldersShared**
> AccountEntryArrayWrapper getAccountsEntriesWithFoldersShared (kotlin.Int id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the users and groups that match a search, with whether each one has access to the folder. Requires the  right to change the access of the folder. Other callers get 403. If no folder has the ID, the call returns 404.  The call is read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches  users by first name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user  must match every term between spaces. With `filterSeparator`, a user may match any one term. Groups always match  the whole text, and they include the system group Everyone. The call returns groups first, sorted by name, and  then users. The `count` and `startIndex` parameters page over both together, and the total counts both. The  `excludeShared` flag keeps only accounts without access and wins over `includeShared`. The `includeShared` flag  filters only users, so groups without access still appear. Groups ignore the user filters, such as  `employeeStatus`, `area`, and `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related  to them. With `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner  and for an account with a record that denies access. A user or a guest can call it for their own folder. They find  only the group Everyone and the accounts they work with. These are the owners and members of their rooms, directly  or through a group. Accounts with their own record that gives access also count. A record on a parent folder  counts too. For another account, they get only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-folders-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. | [optional] |

### Return type

[**AccountEntryArrayWrapper**](AccountEntryArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.Int = 1234 // kotlin.Int | The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account.

launch(Dispatchers.IO) {
    val result : AccountEntryArrayWrapper = webService.getAccountsEntriesWithFoldersShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAccountsEntriesWithFoldersShared-thirdparty"></a>
# **getAccountsEntriesWithFoldersShared** (third-party storage)
> AccountEntryArrayWrapper getAccountsEntriesWithFoldersShared (kotlin.String id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the users and groups that match a search, with whether each one has access to the folder. Requires the  right to change the access of the folder. Other callers get 403. If no folder has the ID, the call returns 404.  The call is read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches  users by first name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user  must match every term between spaces. With `filterSeparator`, a user may match any one term. Groups always match  the whole text, and they include the system group Everyone. The call returns groups first, sorted by name, and  then users. The `count` and `startIndex` parameters page over both together, and the total counts both. The  `excludeShared` flag keeps only accounts without access and wins over `includeShared`. The `includeShared` flag  filters only users, so groups without access still appear. Groups ignore the user filters, such as  `employeeStatus`, `area`, and `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related  to them. With `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner  and for an account with a record that denies access. A user or a guest can call it for their own folder. They find  only the group Everyone and the accounts they work with. These are the owners and members of their rooms, directly  or through a group. Accounts with their own record that gives access also count. A record on a parent folder  counts too. For another account, they get only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-folders-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. | [optional] |

### Return type

[**AccountEntryArrayWrapper**](AccountEntryArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account.

launch(Dispatchers.IO) {
    val result : AccountEntryArrayWrapper = webService.getAccountsEntriesWithFoldersShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAccountsEntriesWithRoomsShared"></a>
# **getAccountsEntriesWithRoomsShared**
> AccountEntryArrayWrapper getAccountsEntriesWithRoomsShared (kotlin.Int id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the users and groups that match a search, with whether each one has access to the room. Requires the right  to change the access of the room. Other callers get 403. If no room has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. Only a DocSpace admin can filter by the `inviterId` of another account. For other  callers, the call ignores such an `inviterId`. If `count` is out of range, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-rooms-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. | [optional] |

### Return type

[**AccountEntryArrayWrapper**](AccountEntryArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.Int = 1234 // kotlin.Int | The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = ["RoomAdmin","Guest"] // kotlin.collections.List<EmployeeType> | Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account.

launch(Dispatchers.IO) {
    val result : AccountEntryArrayWrapper = webService.getAccountsEntriesWithRoomsShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAccountsEntriesWithRoomsShared-thirdparty"></a>
# **getAccountsEntriesWithRoomsShared** (third-party storage)
> AccountEntryArrayWrapper getAccountsEntriesWithRoomsShared (kotlin.String id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the users and groups that match a search, with whether each one has access to the room. Requires the right  to change the access of the room. Other callers get 403. If no room has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. Only a DocSpace admin can filter by the `inviterId` of another account. For other  callers, the call ignores such an `inviterId`. If `count` is out of range, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-rooms-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. | [optional] |

### Return type

[**AccountEntryArrayWrapper**](AccountEntryArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = ["RoomAdmin","Guest"] // kotlin.collections.List<EmployeeType> | Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account.

launch(Dispatchers.IO) {
    val result : AccountEntryArrayWrapper = webService.getAccountsEntriesWithRoomsShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSearch"></a>
# **getSearch**
> EmployeeFullArrayWrapper getSearch (kotlin.String query, kotlin.String filterBy, kotlin.String filterValue)

Searches the active accounts of the portal by the term in the path. Requires a DocSpace admin. Other callers get  403, including a room admin. The call skips pending and disabled accounts. The call is read-only. It returns all  matches with full profiles, without paging or a total. With `filterBy` set to `group`, `filterValue` is a group  ID. The call then keeps only the members of that group. If it is not a group ID, the call returns 400. To  search in all states, use `GET api/2.0/people/filter`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-search/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **query** | **kotlin.String**| The term to look for, taken from the route. Only accounts with the `Active` status are searched. | |
| **filterBy** | **kotlin.String**| The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter. | [optional] |
| **filterValue** | **kotlin.String**| The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val query : kotlin.String = John // kotlin.String | The term to look for, taken from the route. Only accounts with the `Active` status are searched.
val filterBy : kotlin.String = group // kotlin.String | The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter.
val filterValue : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.getSearch(query, filterBy, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSimpleByFilter"></a>
# **getSimpleByFilter**
> EmployeeArrayWrapper getSimpleByFilter (EmployeeStatus employeeStatus, java.util.UUID groupId, EmployeeActivationStatus activationStatus, EmployeeType employeeType, kotlin.collections.List<kotlin.Int> employeeTypes, kotlin.Boolean isAdministrator, Payments payments, AccountLoginType accountLoginType, QuotaFilter quotaFilter, kotlin.Boolean withoutGroup, kotlin.Boolean excludeGroup, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterSeparator, kotlin.String filterValue)

Returns a page of the accounts that match all the given filters, with short profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. A DocSpace admin sees more accounts  than a room admin. The call is read-only. The response has the total number of matches. If `count` is out of  range, the call returns 400. If both are set, `employeeType` wins over `employeeTypes`. With `withoutGroup`, the  call ignores `groupId`. The `area` filter cancels the type filters that contradict it. For full profiles with  the same filters, use `GET api/2.0/people/filter`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-simple-by-filter/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **groupId** | **java.util.UUID**| Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set. | [optional] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **employeeType** | [**EmployeeType**](.md)| Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped. | [optional] [enum: All, RoomAdmin, Guest, DocSpaceAdmin, User] |
| **employeeTypes** | [**kotlin.collections.List&lt;kotlin.Int&gt;**](kotlin.Int.md)| Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent. | [optional] [enum: 0, 1, 2, 3, 4] |
| **isAdministrator** | **kotlin.Boolean**| Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators. | [optional] |
| **payments** | [**Payments**](.md)| Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both. | [optional] [enum: 0, 1] |
| **accountLoginType** | [**AccountLoginType**](.md)| Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them. | [optional] [enum: 0, 1, 2] |
| **quotaFilter** | [**QuotaFilter**](.md)| Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both. | [optional] [enum: 0, 1, 2] |
| **withoutGroup** | **kotlin.Boolean**| Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant. | [optional] |
| **excludeGroup** | **kotlin.Boolean**| Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it. | [optional] [enum: 0, 1, 2] |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. | [optional] |
| **sortBy** | **kotlin.String**| What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction of the ordering: `Ascending`, which is the default, or `Descending`. | [optional] [enum: 0, 1] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all. | [optional] |

### Return type

[**EmployeeArrayWrapper**](EmployeeArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state.
val groupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state.
val employeeType : EmployeeType = RoomAdmin // EmployeeType | Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped.
val employeeTypes : kotlin.collections.List<kotlin.Int> = [RoomAdmin, Guest] // kotlin.collections.List<kotlin.Int> | Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent.
val isAdministrator : kotlin.Boolean = false // kotlin.Boolean | Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators.
val payments : Payments = Paid // Payments | Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both.
val accountLoginType : AccountLoginType = Standart // AccountLoginType | Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them.
val quotaFilter : QuotaFilter = Custom // QuotaFilter | Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both.
val withoutGroup : kotlin.Boolean = false // kotlin.Boolean | Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant.
val excludeGroup : kotlin.Boolean = false // kotlin.Boolean | Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response.
val sortBy : kotlin.String = DisplayName // kotlin.String | What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`.
val sortOrder : SortOrder = Ascending // SortOrder | The direction of the ordering: `Ascending`, which is the default, or `Descending`.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all.

launch(Dispatchers.IO) {
    val result : EmployeeArrayWrapper = webService.getSimpleByFilter(employeeStatus, groupId, activationStatus, employeeType, employeeTypes, isAdministrator, payments, accountLoginType, quotaFilter, withoutGroup, excludeGroup, invitedByMe, inviterId, area, count, startIndex, sortBy, sortOrder, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getUsersWithFilesShared"></a>
# **getUsersWithFilesShared**
> EmployeeFullArrayWrapper getUsersWithFilesShared (kotlin.Int id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the portal accounts that match a search, with whether each one has access to the file. Any signed-in user  with read access to the file can call it, except a guest. Other callers get 403. If no file has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. Only a caller with the right to change the access learns who has access. For  other callers, `shared` is always false, and `includeShared` returns an empty list with a total of 0. For them,  `excludeShared` removes no account. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. If the user learns who has access, accounts with their own  record that gives access also count. A record on a parent folder counts too. For another account, a user gets only  the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can filter by the  `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count` is out of  range, the call returns 400. To search users and groups together, use `GET api/2.0/accounts/file/{id}/search`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-files-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.Int = 1234 // kotlin.Int | The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.getUsersWithFilesShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getUsersWithFilesShared-thirdparty"></a>
# **getUsersWithFilesShared** (third-party storage)
> EmployeeFullArrayWrapper getUsersWithFilesShared (kotlin.String id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the portal accounts that match a search, with whether each one has access to the file. Any signed-in user  with read access to the file can call it, except a guest. Other callers get 403. If no file has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. Only a caller with the right to change the access learns who has access. For  other callers, `shared` is always false, and `includeShared` returns an empty list with a total of 0. For them,  `excludeShared` removes no account. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. If the user learns who has access, accounts with their own  record that gives access also count. A record on a parent folder counts too. For another account, a user gets only  the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can filter by the  `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count` is out of  range, the call returns 400. To search users and groups together, use `GET api/2.0/accounts/file/{id}/search`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-files-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.String = sbox-42-L1JlcG9ydC5kb2N4 // kotlin.String | The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.getUsersWithFilesShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getUsersWithFoldersShared"></a>
# **getUsersWithFoldersShared**
> EmployeeFullArrayWrapper getUsersWithFoldersShared (kotlin.Int id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the portal accounts that match a search, with whether each one has access to the folder. Any signed-in  user with read access to the folder can call it, except a guest. Other callers get 403. If no folder has the ID,  the call returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the  other filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it  returns only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each  profile shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it,  and `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With  `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an  account with a record that denies access. Only a caller with the right to change the access learns who has access.  A member of a room also learns it if the folder is that room. For other callers, `shared` is always false, and  `includeShared` returns an empty list with a total of 0. For them, `excludeShared` removes no account. A user sees  only the accounts they work with. These are the owners and members of the user's rooms, directly or through a  group. If the user learns who has access, accounts with their own record that gives access also count. A record on  a parent folder counts too. For another account, a user gets only the id, names, email, avatars, type flags,  status, and `shared`. Only a DocSpace admin can filter by the `inviterId` of another account. For other callers,  the call ignores such an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups  together, use `GET api/2.0/accounts/folder/{id}/search`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-folders-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.Int = 1234 // kotlin.Int | The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.getUsersWithFoldersShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getUsersWithFoldersShared-thirdparty"></a>
# **getUsersWithFoldersShared** (third-party storage)
> EmployeeFullArrayWrapper getUsersWithFoldersShared (kotlin.String id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the portal accounts that match a search, with whether each one has access to the folder. Any signed-in  user with read access to the folder can call it, except a guest. Other callers get 403. If no folder has the ID,  the call returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the  other filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it  returns only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each  profile shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it,  and `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With  `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an  account with a record that denies access. Only a caller with the right to change the access learns who has access.  A member of a room also learns it if the folder is that room. For other callers, `shared` is always false, and  `includeShared` returns an empty list with a total of 0. For them, `excludeShared` removes no account. A user sees  only the accounts they work with. These are the owners and members of the user's rooms, directly or through a  group. If the user learns who has access, accounts with their own record that gives access also count. A record on  a parent folder counts too. For another account, a user gets only the id, names, email, avatars, type flags,  status, and `shared`. Only a DocSpace admin can filter by the `inviterId` of another account. For other callers,  the call ignores such an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups  together, use `GET api/2.0/accounts/folder/{id}/search`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-folders-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.getUsersWithFoldersShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getUsersWithRoomShared"></a>
# **getUsersWithRoomShared**
> EmployeeFullArrayWrapper getUsersWithRoomShared (kotlin.Int id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the portal accounts that match a search, with whether each one has access to the room. Any signed-in user  with read access to the room can call it, except a guest. Other callers get 403. If no room has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. Accounts with their own record on the room that gives access  also count. For another account, a user gets only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups together, use `GET  api/2.0/accounts/room/{id}/search`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-room-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.Int = 1234 // kotlin.Int | The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.getUsersWithRoomShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getUsersWithRoomShared-thirdparty"></a>
# **getUsersWithRoomShared** (third-party storage)
> EmployeeFullArrayWrapper getUsersWithRoomShared (kotlin.String id, EmployeeStatus employeeStatus, EmployeeActivationStatus activationStatus, kotlin.Boolean excludeShared, kotlin.Boolean includeShared, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.collections.List<EmployeeType> employeeTypes, kotlin.Int count, kotlin.Int startIndex, kotlin.String filterSeparator, kotlin.String filterValue)

Returns the portal accounts that match a search, with whether each one has access to the room. Any signed-in user  with read access to the room can call it, except a guest. Other callers get 403. If no room has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. Accounts with their own record on the room that gives access  also count. For another account, a user gets only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups together, use `GET  api/2.0/accounts/room/{id}/search`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-room-shared/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. | |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **excludeShared** | **kotlin.Boolean**| Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. | [optional] |
| **includeShared** | **kotlin.Boolean**| Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. | [optional] [enum: 0, 1, 2] |
| **employeeTypes** | [**kotlin.collections.List&lt;EmployeeType&gt;**](EmployeeType.md)| Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. | [optional] |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. | [optional] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val id : kotlin.String = sbox-42 // kotlin.String | The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage.
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state.
val excludeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false.
val includeShared : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to.
val employeeTypes : kotlin.collections.List<EmployeeType> = [RoomAdmin, Guest] // kotlin.collections.List<EmployeeType> | Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.getUsersWithRoomShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="searchUsersByExtendedFilter"></a>
# **searchUsersByExtendedFilter**
> EmployeeFullArrayWrapper searchUsersByExtendedFilter (EmployeeStatus employeeStatus, java.util.UUID groupId, EmployeeActivationStatus activationStatus, EmployeeType employeeType, kotlin.collections.List<kotlin.Int> employeeTypes, kotlin.Boolean isAdministrator, Payments payments, AccountLoginType accountLoginType, QuotaFilter quotaFilter, kotlin.Boolean withoutGroup, kotlin.Boolean excludeGroup, kotlin.Boolean invitedByMe, java.util.UUID inviterId, AccountSearchArea area, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterSeparator, kotlin.String filterValue)

Returns a page of the accounts that match all the given filters, with full profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. A DocSpace admin sees more accounts  than a room admin. The call is read-only and works on an unpaid portal. The response has the total number of  matches. If `count` is out of range, the call returns 400. If both are set, `employeeType` wins over  `employeeTypes`. With `withoutGroup`, the call ignores `groupId`. The `area` filter cancels the type filters  that contradict it. For short profiles with the same filters, use `GET api/2.0/people/simple/filter`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-extended-filter/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **employeeStatus** | [**EmployeeStatus**](.md)| Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. | [optional] [enum: 1, 2, 4, 5, 7] |
| **groupId** | **java.util.UUID**| Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set. | [optional] |
| **activationStatus** | [**EmployeeActivationStatus**](.md)| Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. | [optional] [enum: 0, 1, 2, 4] |
| **employeeType** | [**EmployeeType**](.md)| Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped. | [optional] [enum: All, RoomAdmin, Guest, DocSpaceAdmin, User] |
| **employeeTypes** | [**kotlin.collections.List&lt;kotlin.Int&gt;**](kotlin.Int.md)| Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent. | [optional] [enum: 0, 1, 2, 3, 4] |
| **isAdministrator** | **kotlin.Boolean**| Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators. | [optional] |
| **payments** | [**Payments**](.md)| Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both. | [optional] [enum: 0, 1] |
| **accountLoginType** | [**AccountLoginType**](.md)| Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them. | [optional] [enum: 0, 1, 2] |
| **quotaFilter** | [**QuotaFilter**](.md)| Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both. | [optional] [enum: 0, 1, 2] |
| **withoutGroup** | **kotlin.Boolean**| Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant. | [optional] |
| **excludeGroup** | **kotlin.Boolean**| Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`. | [optional] |
| **invitedByMe** | **kotlin.Boolean**| Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. | [optional] |
| **inviterId** | **java.util.UUID**| Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. | [optional] |
| **area** | [**AccountSearchArea**](.md)| The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it. | [optional] [enum: 0, 1, 2] |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. | [optional] |
| **sortBy** | **kotlin.String**| What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction of the ordering: `Ascending`, which is the default, or `Descending`. | [optional] [enum: 0, 1] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val employeeStatus : EmployeeStatus = Active // EmployeeStatus | Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state.
val groupId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set.
val activationStatus : EmployeeActivationStatus = Activated // EmployeeActivationStatus | Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state.
val employeeType : EmployeeType = RoomAdmin // EmployeeType | Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped.
val employeeTypes : kotlin.collections.List<kotlin.Int> = ["RoomAdmin","Guest"] // kotlin.collections.List<kotlin.Int> | Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent.
val isAdministrator : kotlin.Boolean = false // kotlin.Boolean | Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators.
val payments : Payments = Paid // Payments | Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both.
val accountLoginType : AccountLoginType = Standart // AccountLoginType | Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them.
val quotaFilter : QuotaFilter = Custom // QuotaFilter | Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both.
val withoutGroup : kotlin.Boolean = false // kotlin.Boolean | Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant.
val excludeGroup : kotlin.Boolean = false // kotlin.Boolean | Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`.
val invitedByMe : kotlin.Boolean = false // kotlin.Boolean | Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation.
val inviterId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation.
val area : AccountSearchArea = All // AccountSearchArea | The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response.
val sortBy : kotlin.String = DisplayName // kotlin.String | What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`.
val sortOrder : SortOrder = Ascending // SortOrder | The direction of the ordering: `Ascending`, which is the default, or `Descending`.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.searchUsersByExtendedFilter(employeeStatus, groupId, activationStatus, employeeType, employeeTypes, isAdministrator, payments, accountLoginType, quotaFilter, withoutGroup, excludeGroup, invitedByMe, inviterId, area, count, startIndex, sortBy, sortOrder, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="searchUsersByQuery"></a>
# **searchUsersByQuery**
> EmployeeFullArrayWrapper searchUsersByQuery (kotlin.String query)

Searches the active accounts of the portal by the term in `query`. Requires a DocSpace admin. Other callers get  403, including a room admin. The call skips pending and disabled accounts. The call is read-only. It returns all  matches with full profiles, without paging or a total. It has no group filter. To filter by group, use  `GET api/2.0/people/@search/{query}`. To search in all states, use `GET api/2.0/people/filter`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-query/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **query** | **kotlin.String**| The term to look for. Only accounts with the `Active` status are searched, and this is the only parameter the  operation reads. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val query : kotlin.String = John // kotlin.String | The term to look for. Only accounts with the `Active` status are searched, and this is the only parameter the  operation reads.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.searchUsersByQuery(query)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="searchUsersByStatus"></a>
# **searchUsersByStatus**
> EmployeeFullArrayWrapper searchUsersByStatus (EmployeeStatus status, kotlin.String query, kotlin.String filterBy, kotlin.String filterValue)

Searches the accounts with the status from the route. The term in `query` must be in the name, user name, email,  or contacts. Requires a DocSpace admin. Other callers get 403, including a room admin. The call is read-only. It  matches the term as a substring and ignores case. If `query` is missing, the call returns 400. With `filterBy`  set to `group`, `filterValue` is a group ID. The call then keeps only the members of that group. If it is not a  group ID, the call returns 400. The list has no paging, no total, and no fixed order. For a page with a total,  use `GET api/2.0/people/filter`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-status/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **status** | [**EmployeeStatus**](.md)| The account state to search in, taken from the route: `Active` for working accounts, `Terminated` for  disabled ones, `Pending` for open invitations, or `All` for every state. | [enum: 1, 2, 4, 5, 7] |
| **query** | **kotlin.String**| The term to look for, matched as a case-insensitive substring of the first name, the last name, the user  name, the email and the contacts. It is required in practice, because the search cannot run without it. | [optional] |
| **filterBy** | **kotlin.String**| The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter. | [optional] |
| **filterValue** | **kotlin.String**| The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted. | [optional] |

### Return type

[**EmployeeFullArrayWrapper**](EmployeeFullArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(SearchApi::class.java)
val status : EmployeeStatus = Active // EmployeeStatus | The account state to search in, taken from the route: `Active` for working accounts, `Terminated` for  disabled ones, `Pending` for open invitations, or `All` for every state.
val query : kotlin.String = John // kotlin.String | The term to look for, matched as a case-insensitive substring of the first name, the last name, the user  name, the email and the contacts. It is required in practice, because the search cannot run without it.
val filterBy : kotlin.String = group // kotlin.String | The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter.
val filterValue : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.searchUsersByStatus(status, query, filterBy, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

