# ProfilesApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addMember**](PeopleProfilesApi.md#addMember) | **POST** api/2.0/people | Add a user |
| [**checkUserExistsByEmail**](PeopleProfilesApi.md#checkUserExistsByEmail) | **GET** api/2.0/people/exists | Check whether an email is taken |
| [**deleteMember**](PeopleProfilesApi.md#deleteMember) | **DELETE** api/2.0/people/{userId} | Delete a user |
| [**deleteProfile**](PeopleProfilesApi.md#deleteProfile) | **DELETE** api/2.0/people/@self | Close my own profile |
| [**getAllProfiles**](PeopleProfilesApi.md#getAllProfiles) | **GET** api/2.0/people | Get the active profiles |
| [**getClaims**](PeopleProfilesApi.md#getClaims) | **GET** api/2.0/people/tokendiagnostics | Get user claims |
| [**getProfileByEmail**](PeopleProfilesApi.md#getProfileByEmail) | **GET** api/2.0/people/email | Get a profile by user email |
| [**getProfileByUserId**](PeopleProfilesApi.md#getProfileByUserId) | **GET** api/2.0/people/{userId} | Get a profile by user ID |
| [**getSelfProfile**](PeopleProfilesApi.md#getSelfProfile) | **GET** api/2.0/people/@self | Get my profile |
| [**inviteUsers**](PeopleProfilesApi.md#inviteUsers) | **POST** api/2.0/people/invite | Invite users |
| [**removeUsers**](PeopleProfilesApi.md#removeUsers) | **PUT** api/2.0/people/delete | Delete users |
| [**resendUserInvites**](PeopleProfilesApi.md#resendUserInvites) | **PUT** api/2.0/people/invite | Resend activation emails |
| [**updateMember**](PeopleProfilesApi.md#updateMember) | **PUT** api/2.0/people/{userId} | Update a user |
| [**updateMemberCulture**](PeopleProfilesApi.md#updateMemberCulture) | **PUT** api/2.0/people/{userId}/culture | Update a user culture |



<a id="addMember"></a>
# **addMember**
> EmployeeFullWrapper addMember (MemberRequestDto memberRequestDto)

Creates an account in the portal. An admin can add a person directly, or a person can accept an invitation link.  To accept a link, set `fromInviteLink` to true and pass the `key` of the link. The link then sets the account  type, and the call ignores `type`. If the link is invalid or expired, the call returns 403. Without a link, a  room admin can create a user, and a DocSpace admin can also create a room admin. Only the portal owner can  create a DocSpace admin. Other callers get 403. Without a link, the `Guest` type also returns 403. The call also  returns 403 if the portal does not allow inviting members, or guests for a guest link. The call changes data. A  repeated call with the same email returns 400. With an invitation link that `POST api/2.0/people/invite`  emailed, a repeat returns 403. If `password` breaks the portal password policy, the call returns 400. It also  returns 400 if the first and last names are not valid. Without `password` and `passwordHash`, the portal sets a  random password that nobody knows. Without a free paid seat, the call creates a user instead. If the user limit  is also reached, it returns 402. So check the type flags of the returned profile, such as `isRoomAdmin`. If the  tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows, creating an account of any type  returns 402. The call also downloads the avatar from `files`. If the portal refuses that URL, the call returns  403 and creates no account. If its server returns an error, the call also returns 403. Any failed download keeps  the created account. To invite several people by email, use `POST api/2.0/people/invite`.  Raises the `user.created` webhook after the portal saves the avatar from `files`, if any, but not if the download fails.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/add-member/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **memberRequestDto** | [**MemberRequestDto**](MemberRequestDto.md)|  | [optional] |

### Return type

[**EmployeeFullWrapper**](EmployeeFullWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val memberRequestDto : MemberRequestDto =  // MemberRequestDto | 

launch(Dispatchers.IO) {
    val result : EmployeeFullWrapper = webService.addMember(memberRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="checkUserExistsByEmail"></a>
# **checkUserExistsByEmail**
> UserExistsResponseWrapper checkUserExistsByEmail (kotlin.String email, kotlin.String encemail, kotlin.String culture)

Returns whether an email address belongs to an account, and the status of that account. Pass the address in  `email`, or encrypted in `encemail` as an invitation link has it. If both are missing, the call returns 400. It  also returns 400 for a malformed address or one over 255 characters. Any signed-in user can call it, including a  guest. The token of an invitation link or a guest sharing link also works. The call is read-only and works on an  unpaid portal. If no account has the address, the response has no `status`. The call does not say who owns the  address. For the profile, use `GET api/2.0/people/email`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-user-exists-by-email/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **email** | **kotlin.String**| The user email address. | [optional] |
| **encemail** | **kotlin.String**| The user encrypted email address. | [optional] |
| **culture** | **kotlin.String**| Culture | [optional] |

### Return type

[**UserExistsResponseWrapper**](UserExistsResponseWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val email : kotlin.String = john.doe@example.com // kotlin.String | The user email address.
val encemail : kotlin.String = encrypted_email_string // kotlin.String | The user encrypted email address.
val culture : kotlin.String = en-US // kotlin.String | Culture

launch(Dispatchers.IO) {
    val result : UserExistsResponseWrapper = webService.checkUserExistsByEmail(email, encemail, culture)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="deleteMember"></a>
# **deleteMember**
> EmployeeFullWrapper deleteMember (kotlin.String userId)

Deletes an account and queues the deletion of its data. First disable the account with the `Terminated` status  of `PUT api/2.0/people/status/{status}`. Otherwise the call returns 403. Requires a DocSpace admin. Other  callers get 403. Only the portal owner can delete a DocSpace admin. The call also returns 403 for a system  account or an LDAP account. If no account has the ID, the call returns 404. The call cannot be undone, and a  repeated call returns 404. The account disappears immediately, with its avatar, group memberships, file shares,  and OAuth apps. A queued job then deletes its data, including its chat threads in AI projects with their files.  To track the job, use `GET api/2.0/people/remove/progress/{userId}`. If the account shared files from its own  section, the job moves them to a new folder of the caller. A private room stays with the account if neither the  caller nor the portal owner holds an encryption key. Then `keptPrivateRoomIds` of the progress names it. To move  rooms and shared files to another user first, use `POST api/2.0/people/reassign/start`. While a reassignment of  the account's data runs, the call returns 409. If the OAuth service does not answer or fails, the call returns  502 and deletes nothing. If the data deletion queue is busy, the call returns 503 and keeps the account. The  call returns the profile as it was before the deletion. To delete several accounts, use `PUT  api/2.0/people/delete`.  Raises the `user.deleted` webhook. Raises the `folder.created` webhook once the data deletion job creates a folder for the files that the account shared.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-member/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **kotlin.String**| The user ID. | |

### Return type

[**EmployeeFullWrapper**](EmployeeFullWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val userId : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The user ID.

launch(Dispatchers.IO) {
    val result : EmployeeFullWrapper = webService.deleteMember(userId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="deleteProfile"></a>
# **deleteProfile**
> EmployeeFullWrapper deleteProfile ()

Disables the account of the caller at the request of its owner. This is the second step of self-removal. The  first step, `PUT api/2.0/people/self/delete`, emails the confirmation link. Sign the request with the  confirmation token from that link. The portal owner and an LDAP account get 403. If the account no longer  exists, the call returns 401. The call changes data, and a repeated call with the same token returns 401. It  sets the `Terminated` status, ends all sessions of the account, and notifies the DocSpace admins. It also  deletes the file keys of private rooms of the account. The owner of a private room gets 403. The account then  cannot sign in. The call keeps its rooms, files, and group memberships. A DocSpace admin can then delete  the account with `DELETE api/2.0/people/{userId}`. Until then, `PUT api/2.0/people/status/{status}` can enable  it again. The call returns the profile with the new status.  Raises the `user.updated` webhook and not `user.deleted`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-profile/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**EmployeeFullWrapper**](EmployeeFullWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)

launch(Dispatchers.IO) {
    val result : EmployeeFullWrapper = webService.deleteProfile()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAllProfiles"></a>
# **getAllProfiles**
> EmployeeFullArrayWrapper getAllProfiles (kotlin.Int count, kotlin.Int startIndex, kotlin.String filterBy, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterSeparator, kotlin.String filterValue)

Returns a page of the active accounts of the portal, with full profiles. The list has no disabled accounts and  no pending invitations. For them, use `GET api/2.0/people/status/{status}`. Requires a room admin, a DocSpace  admin, or an admin of the People module. Other callers get 403. The call is read-only. The response has the  total number of matches. If `count` is out of range, the call returns 400. With `filterBy` set to `group`,  `filterValue` is a group ID. The call then also matches that ID against names and emails, so it usually finds  nothing. To filter by group, use `GET api/2.0/people/filter` with `groupId`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-profiles/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. | [optional] |
| **filterBy** | **kotlin.String**| The only recognised value is `group`, which makes `filterValue` the ID of the group to keep the members of.  Any other value, and omitting the field, applies no group filter. | [optional] |
| **sortBy** | **kotlin.String**| What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction of the ordering: `Ascending`, which is the default, or `Descending`. | [optional] [enum: 0, 1] |
| **filterSeparator** | **kotlin.String**| The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. | [optional] |
| **filterValue** | **kotlin.String**| The text to match against the name and the email of the account, case-insensitively. Omit it to apply no  text filter. | [optional] |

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response.
val filterBy : kotlin.String = group // kotlin.String | The only recognised value is `group`, which makes `filterValue` the ID of the group to keep the members of.  Any other value, and omitting the field, applies no group filter.
val sortBy : kotlin.String = DisplayName // kotlin.String | What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`.
val sortOrder : SortOrder = Ascending // SortOrder | The direction of the ordering: `Ascending`, which is the default, or `Descending`.
val filterSeparator : kotlin.String = , // kotlin.String | The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match.
val filterValue : kotlin.String = John // kotlin.String | The text to match against the name and the email of the account, case-insensitively. Omit it to apply no  text filter.

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.getAllProfiles(count, startIndex, filterBy, sortBy, sortOrder, filterSeparator, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getClaims"></a>
# **getClaims**
> TokenDiagnosticsWrapper getClaims ()

Returns the account name and all claims of the token or cookie that authenticated the current request. Use it to  find out which account a token belongs to and which scopes and roles it has. Any signed-in user can call it,  including a guest. It reports only on the caller. The call is read-only. Each claim comes as one `type:value`  string, in the order of authentication. The name `Unknown Name` means that the identity has no name claim. To  read the profile of the caller, use `GET api/2.0/people/@self`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-claims/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**TokenDiagnosticsWrapper**](TokenDiagnosticsWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)

launch(Dispatchers.IO) {
    val result : TokenDiagnosticsWrapper = webService.getClaims()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getProfileByEmail"></a>
# **getProfileByEmail**
> EmployeeFullWrapper getProfileByEmail (kotlin.String email, kotlin.String encemail, kotlin.String culture)

Returns the full profile of the account with an email address. Pass the address in `email`, or encrypted in  `encemail` as an invitation link has it. If both are missing, the call returns 400. It also returns 400 for a  malformed address or one over 255 characters. Any signed-in user can call it. If the caller cannot see the  account, the call returns 403. A guest, for example, sees only the accounts related to it. If no account has the  address, the call returns 404. The call is read-only. The `culture` parameter only sets the language of the  error message. To check an address without the right to see its owner, use `GET api/2.0/people/exists`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-profile-by-email/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **email** | **kotlin.String**| The user email address. | [optional] |
| **encemail** | **kotlin.String**| The user encrypted email address. | [optional] |
| **culture** | **kotlin.String**| Culture | [optional] |

### Return type

[**EmployeeFullWrapper**](EmployeeFullWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val email : kotlin.String = john.doe@example.com // kotlin.String | The user email address.
val encemail : kotlin.String = encrypted_email_string // kotlin.String | The user encrypted email address.
val culture : kotlin.String = en-US // kotlin.String | Culture

launch(Dispatchers.IO) {
    val result : EmployeeFullWrapper = webService.getProfileByEmail(email, encemail, culture)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getProfileByUserId"></a>
# **getProfileByUserId**
> EmployeeFullWrapper getProfileByUserId (kotlin.String userId)

Returns the profile of an account by its user name or ID. The call looks for a user name first, then for an ID.  Any signed-in user can call it. If the caller cannot see the account, the call returns 403. A guest, for  example, sees only the accounts related to it. If nothing matches, the call returns 404. A request with the  token of an invitation link skips the visibility check. It gets a short profile with only the identifying  fields. The call is read-only and works on an unpaid portal. For the profile of the caller, use  `GET api/2.0/people/@self`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-profile-by-user-id/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **kotlin.String**| The user ID. | |

### Return type

[**EmployeeFullWrapper**](EmployeeFullWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val userId : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The user ID.

launch(Dispatchers.IO) {
    val result : EmployeeFullWrapper = webService.getProfileByUserId(userId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSelfProfile"></a>
# **getSelfProfile**
> EmployeeFullWrapper getSelfProfile ()

Returns the profile of the caller, with session details that no other call returns. Any signed-in user can call  it, including a guest. The call is read-only and works on an unpaid portal. Only this call fills `theme`,  `pluginTheme`, `loginEventId`, `hasPersonalFolder`, and `authCookieLifetime`. The `authCookieLifetime` field has  the seconds left in the session. The call fills it only if less than a day is left or the portal has a custom  session lifetime. So an empty value does not mean an endless session. To read another account, use  `GET api/2.0/people/{userId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-self-profile/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**EmployeeFullWrapper**](EmployeeFullWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)

launch(Dispatchers.IO) {
    val result : EmployeeFullWrapper = webService.getSelfProfile()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="inviteUsers"></a>
# **inviteUsers**
> EmployeeArrayWrapper inviteUsers (InviteUsersRequestDto inviteUsersRequestDto)

Invites people to the portal by email. For each new address, the call creates a pending account and emails it an  invitation link. Requires a room admin or a DocSpace admin. Other callers get 403. Only a DocSpace admin can  invite a room admin, and only the portal owner can invite a DocSpace admin. The `Guest` type and a portal that  does not allow inviting members also return 403. For an address that already has an account, the call sends no  email. It links that account to the caller and raises its type if needed. The call changes data. A repeated call  sends no new emails, since the accounts then exist. Its seat check still counts each room admin and DocSpace  admin in the body. So a repeat can return 402. If the pending account was deleted, a new invitation to its  address soon after the first sends no email. The first link still works. If the invitations need more paid seats  than the tariff has left, the call returns 402 and sends nothing. It also returns 402 if the tariff is  restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The call returns 400 for a malformed or  punycode address, or for the address of a disabled account. An address linked to a third-party profile of  another account also returns 400. The call handles the addresses in order. So a 400 or 403 in the middle leaves  the earlier invitations sent. The call returns every pending account that the caller can see, not only the new  ones. The portal limits the rate of these calls. To send an invitation again, use `PUT api/2.0/people/invite`.  Raises the `user.invited` webhook for every address without an account, not for an existing account whose type it raises.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/invite-users/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **inviteUsersRequestDto** | [**InviteUsersRequestDto**](InviteUsersRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val inviteUsersRequestDto : InviteUsersRequestDto =  // InviteUsersRequestDto | 

launch(Dispatchers.IO) {
    val result : EmployeeArrayWrapper = webService.inviteUsers(inviteUsersRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="removeUsers"></a>
# **removeUsers**
> EmployeeFullArrayWrapper removeUsers (UpdateMembersRequestDto updateMembersRequestDto)

Deletes several accounts and queues the deletion of their data. First disable each account with the `Terminated`  status of `PUT api/2.0/people/status/{status}`. If any listed account is still active, the call returns 403 and  deletes nothing. Requires a DocSpace admin. Other callers get 403. Only the portal owner can delete a DocSpace  admin. The call skips the others without an error. It ignores system and LDAP accounts and leaves them out of  the response. It does the same with the IDs of deleted and unknown accounts. The call cannot be undone. A repeat  deletes nothing more and returns only the listed accounts that still exist. The call returns the listed  accounts, including the skipped DocSpace admins. To check a deletion, read the account with `GET  api/2.0/people/{userId}`. A queued job deletes the data of each account, including its chat threads in AI  projects. To track it, use `GET api/2.0/people/remove/progress/{userId}`. If an account shared files from its  own section, the job moves them to a new folder of the caller. A private room stays with the account if neither  the caller nor the portal owner holds an encryption key. Then `keptPrivateRoomIds` of the progress names it. To  move rooms and shared files to another user first, use `POST api/2.0/people/reassign/start`. While a  reassignment of the data of a listed account runs, the call returns 409. If `userIds` is missing, the call  returns 400. The call deletes the accounts one by one. If the OAuth service refuses, the call stops with 403. If  it fails, the call stops with 502. The accounts before that one in the list stay deleted. If the data deletion  queue is busy, the call returns 503 and keeps that account.  Raises the `user.deleted` webhook for every account it deletes, not for a skipped one. Raises the `folder.created` webhook for every deleted account that shared files, once the job creates a folder for them.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-users/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **updateMembersRequestDto** | [**UpdateMembersRequestDto**](UpdateMembersRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val updateMembersRequestDto : UpdateMembersRequestDto =  // UpdateMembersRequestDto | 

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.removeUsers(updateMembersRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="resendUserInvites"></a>
# **resendUserInvites**
> EmployeeFullArrayWrapper resendUserInvites (UpdateMembersRequestDto updateMembersRequestDto)

Sends the invitation or activation email again to accounts that have not finished joining. With `resendAll`  set to true, the call reaches every pending account and ignores `userIds`. Requires a room admin or a DocSpace  admin for this mode. Other callers get 403. Without it, the call reaches only the listed accounts. A user or a  guest can list only their own ID, and other IDs return 403. A pending invitation gets a new invitation link.  An account that has not confirmed its email gets activation instructions. The call skips active and disabled  accounts, and accounts the caller cannot invite, without an error. The call changes data and sends emails. By  default, an account that got this email in the last 10 minutes gets no new one. Its earlier link stays valid. So  you can repeat the call. A later repeat sends the emails again. The response lists only the targeted accounts  that the caller can see. So it is not a delivery report. If `userIds` is missing and `resendAll` is false, the  call returns 400. To invite a new address, use `POST api/2.0/people/invite`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/resend-user-invites/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **updateMembersRequestDto** | [**UpdateMembersRequestDto**](UpdateMembersRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val updateMembersRequestDto : UpdateMembersRequestDto =  // UpdateMembersRequestDto | 

launch(Dispatchers.IO) {
    val result : EmployeeFullArrayWrapper = webService.resendUserInvites(updateMembersRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateMember"></a>
# **updateMember**
> EmployeeFullWrapper updateMember (kotlin.String userId, UpdateMemberRequestDto updateMemberRequestDto)

Updates an account. The fields it applies depend on whose account it is. On their own account, a caller can  change the names, location, comment, `spam`, contacts, groups, and avatar. The call then ignores `disable` and  `isUser`. On another account, the call applies only `disable` and `isUser` and ignores all other fields. Any  signed-in user can call it for their own account. For another account, it requires a DocSpace admin, and other  callers get 403. Only the portal owner can edit another DocSpace admin, and nobody else can edit the portal  owner. The call changes groups only if the caller can edit groups. For an LDAP or SSO account, it keeps the  names and location. If the names are not valid, the call returns 400. With `disable` set to true, the account  gets the `Terminated` status, and its sessions end. The portal also deletes its file keys of private rooms. If  the account owns a private room, the call returns 403 and saves nothing. Deletion with  `DELETE api/2.0/people/{userId}` requires this status. With `isUser` set to true, the account becomes a guest,  and false makes it a user again. A new guest leaves every private room and loses its file keys and key pair. If  the account owns a private room, `isUser` returns 403. To make such an owner a guest, use  `POST api/2.0/people/type` with a recipient. If the tariff or quota has no free seat for this, the call returns  402. It also returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The  call ignores a request to make the portal owner, a DocSpace admin, or a module admin a guest. If the portal  refuses the `files` URL or its server returns an error, the call returns 403. If no account has the ID, the call  returns 404. The call changes data. You can repeat it with the same body. It returns the profile after the  update. To change the language, use `PUT api/2.0/people/{userId}/culture`. To change the type, use  `PUT api/2.0/people/type/{type}`.  Raises the `user.updated` webhook on every call for the caller's own account, even one that changes nothing. Raises the `user.updated` webhook for another account when `disable` is sent or `isUser` changes the type.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-member/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **kotlin.String**| The user ID. | |
| **updateMemberRequestDto** | [**UpdateMemberRequestDto**](UpdateMemberRequestDto.md)| The request parameters for updating the user information. | |

### Return type

[**EmployeeFullWrapper**](EmployeeFullWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val userId : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The user ID.
val updateMemberRequestDto : UpdateMemberRequestDto =  // UpdateMemberRequestDto | The request parameters for updating the user information.

launch(Dispatchers.IO) {
    val result : EmployeeFullWrapper = webService.updateMember(userId, updateMemberRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateMemberCulture"></a>
# **updateMemberCulture**
> EmployeeFullWrapper updateMemberCulture (kotlin.String userId, UpdateMemberCultureRequest updateMemberCultureRequest)

Changes the interface language of the caller. The language applies to the portal and to the emails of the  account. The ID in the route must be the ID of the caller. Any signed-in user can call it for their own account.  For another account, the call returns 403, even for an admin. The culture must be enabled on the portal.  Otherwise the call returns 400. If no account has the ID, the call returns 404. The call changes data. You can  repeat it with the same body. It returns the profile with the new `cultureName`. To change other fields, use  `PUT api/2.0/people/{userId}`.  Raises the `user.updated` webhook even when the culture does not change.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-member-culture/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **kotlin.String**| The user ID. | |
| **updateMemberCultureRequest** | [**UpdateMemberCultureRequest**](UpdateMemberCultureRequest.md)| The culture name parameters. | [optional] |

### Return type

[**EmployeeFullWrapper**](EmployeeFullWrapper.md)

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
val webService = apiClient.createWebservice(ProfilesApi::class.java)
val userId : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The user ID.
val updateMemberCultureRequest : UpdateMemberCultureRequest =  // UpdateMemberCultureRequest | The culture name parameters.

launch(Dispatchers.IO) {
    val result : EmployeeFullWrapper = webService.updateMemberCulture(userId, updateMemberCultureRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

