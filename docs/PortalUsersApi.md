# UsersApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createInvitationLink**](PortalUsersApi.md#createInvitationLink) | **POST** api/2.0/portal/users/invitationlink | Create an invitation link |
| [**deleteInvitationLink**](PortalUsersApi.md#deleteInvitationLink) | **DELETE** api/2.0/portal/users/invitationlink | Delete an invitation link |
| [**getInvitationLink**](PortalUsersApi.md#getInvitationLink) | **GET** api/2.0/portal/users/invite/{employeeType} | Get a legacy invitation link |
| [**getInvitationLinkByEmployeeType**](PortalUsersApi.md#getInvitationLinkByEmployeeType) | **GET** api/2.0/portal/users/invitationlink/{employeeType} | Get an invitation link by role |
| [**getPortalUsersCount**](PortalUsersApi.md#getPortalUsersCount) | **GET** api/2.0/portal/userscount | Get a number of portal users |
| [**getUserById**](PortalUsersApi.md#getUserById) | **GET** api/2.0/portal/users/{userId} | Get a portal user |
| [**markGiftMessageAsRead**](PortalUsersApi.md#markGiftMessageAsRead) | **POST** api/2.0/portal/present/mark | Mark a gift message as read |
| [**sendCongratulations**](PortalUsersApi.md#sendCongratulations) | **POST** api/2.0/portal/sendcongratulations | Send congratulations |
| [**updateInvitationLink**](PortalUsersApi.md#updateInvitationLink) | **PUT** api/2.0/portal/users/invitationlink | Update an invitation link |



<a id="createInvitationLink"></a>
# **createInvitationLink**
> InvitationLinkWrapper createInvitationLink (InvitationLinkCreateRequestDto invitationLinkCreateRequestDto)

Creates the invitation link of the portal for one role and returns it with the URL to share. If inviting members  is turned off in `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can create a  link for any role. A DocSpace admin can create the `RoomAdmin` and `User` links, and a room admin only the  `User` link. Other callers get 403. The call changes data. A role has at most one link, so a repeated call  returns 400. To change an existing link, use `PUT api/2.0/portal/users/invitationlink`. Without `expiration`,  the link never expires. Without `maxUseCount`, it has no use limit. The answer has the `id` that the update and  delete calls need. The call returns 400 for another role, an `expiration` in the past, or a `maxUseCount` out of  range. For a `RoomAdmin` or `DocSpaceAdmin` link, it returns 402 if no paid seat is free. It also returns 402  for such a link if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-invitation-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **invitationLinkCreateRequestDto** | [**InvitationLinkCreateRequestDto**](InvitationLinkCreateRequestDto.md)|  | [optional] |

### Return type

[**InvitationLinkWrapper**](InvitationLinkWrapper.md)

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
val webService = apiClient.createWebservice(UsersApi::class.java)
val invitationLinkCreateRequestDto : InvitationLinkCreateRequestDto =  // InvitationLinkCreateRequestDto | 

launch(Dispatchers.IO) {
    val result : InvitationLinkWrapper = webService.createInvitationLink(invitationLinkCreateRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteInvitationLink"></a>
# **deleteInvitationLink**
> StringWrapper deleteInvitationLink (InvitationLinkDeleteRequestDto invitationLinkDeleteRequestDto)

Deletes an invitation link of the portal by its `id`. Its URL then stops letting anyone join, and the accounts  that joined through it stay. If inviting members is turned off in `GET api/2.0/settings/invitationsettings`,  the call returns 403. The portal owner can delete every link. A DocSpace admin can delete the `RoomAdmin` and  `User` links, and a room admin only the `User` link. Other callers get 403. The call cannot be undone. A  repeated call or an unknown `id` returns 404. A body without `id` returns 400. A new link for the role gets a  new `id` and URL, and its use count starts from zero. To create it, use  `POST api/2.0/portal/users/invitationlink`. To stop invitations and keep the links, turn inviting off with  `PUT api/2.0/settings/invitationsettings`. The links then stop working until you turn it on again.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-invitation-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **invitationLinkDeleteRequestDto** | [**InvitationLinkDeleteRequestDto**](InvitationLinkDeleteRequestDto.md)|  | [optional] |

### Return type

[**StringWrapper**](StringWrapper.md)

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
val webService = apiClient.createWebservice(UsersApi::class.java)
val invitationLinkDeleteRequestDto : InvitationLinkDeleteRequestDto =  // InvitationLinkDeleteRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.deleteInvitationLink(invitationLinkDeleteRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="getInvitationLink"></a>
# **getInvitationLink**
> StringWrapper getInvitationLink (EmployeeType employeeType)

Returns an invitation URL for the role in `employeeType`, and is deprecated. Use  `POST api/2.0/portal/users/invitationlink` and the other operations under that path instead. Anyone who opens  the URL can join the portal with that role. The portal does not store the link, so you cannot list or revoke  it later. If inviting members is turned off in `GET api/2.0/settings/invitationsettings`, the call  returns 403. The caller needs the right to add users of that role. Only the portal owner gets a DocSpace admin  link. Other callers get an empty string instead of an error. The call is read-only, and you can repeat it.  Each call returns an equivalent link as a bare string. The link is signed for the calling account and has no  use limit. It expires with the email key lifetime of the portal, by default after 7 days.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-invitation-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **employeeType** | [**EmployeeType**](.md)| The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it. | [enum: All, RoomAdmin, Guest, DocSpaceAdmin, User] |

### Return type

[**StringWrapper**](StringWrapper.md)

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
val webService = apiClient.createWebservice(UsersApi::class.java)
val employeeType : EmployeeType = 1 // EmployeeType | The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it.

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.getInvitationLink(employeeType)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getInvitationLinkByEmployeeType"></a>
# **getInvitationLinkByEmployeeType**
> InvitationLinkWrapper getInvitationLinkByEmployeeType (EmployeeType employeeType)

Returns the invitation link of the portal for one role, with its URL, deadline, and use count. If inviting  members is turned off in `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can  read every link. A DocSpace admin can read the `RoomAdmin` and `User` links, and a room admin only the `User`  link. Other callers get 403. The call is read-only. If the role has no link yet, the call returns 200 with no  link. To create one, use `POST api/2.0/portal/users/invitationlink`. The call returns 400 for a role other than  `DocSpaceAdmin`, `RoomAdmin`, or `User`. For a `RoomAdmin` or `DocSpaceAdmin` link, it returns 402 if no paid  seat is free. It also returns 402 for such a link if the tariff is restricted, as `restricted` of  `GET api/2.0/portal/tariff` shows. It returns 402 even when the role has no link.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-invitation-link-by-employee-type/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **employeeType** | [**EmployeeType**](.md)| The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it. | [enum: All, RoomAdmin, Guest, DocSpaceAdmin, User] |

### Return type

[**InvitationLinkWrapper**](InvitationLinkWrapper.md)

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
val webService = apiClient.createWebservice(UsersApi::class.java)
val employeeType : EmployeeType = 1 // EmployeeType | The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it.

launch(Dispatchers.IO) {
    val result : InvitationLinkWrapper = webService.getInvitationLinkByEmployeeType(employeeType)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getPortalUsersCount"></a>
# **getPortalUsersCount**
> Int64Wrapper getPortalUsersCount ()

Returns how many accounts of the portal have the active status, of every user type. Disabled and deleted  accounts are not counted. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call is read-only. The answer is a number, not an object. To compare  it with the allowance, use `countUser` and `countPaidUser` of `GET api/2.0/portal/quota`. To list the accounts  or filter them by type, group, or status, use `GET api/2.0/people/filter`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-users-count/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**Int64Wrapper**](Int64Wrapper.md)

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
val webService = apiClient.createWebservice(UsersApi::class.java)

launch(Dispatchers.IO) {
    val result : Int64Wrapper = webService.getPortalUsersCount()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getUserById"></a>
# **getUserById**
> PortalUserWrapper getUserById (java.util.UUID userId)

Returns an account of the current portal by its ID, in the internal user format. Any signed-in user can read  their own profile. A DocSpace admin can read any account. A room admin can read any account except a guest  they have no relation with. A user or a guest can read only their own profile. Other callers get 403, even for  an ID that does not exist. The call is read-only. It returns 404 for an unknown ID or a system account. To  read your own profile, use `GET api/2.0/people/@self`. To get the account in the People format, with groups,  quota, and access data, use `GET api/2.0/people/{userId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-by-id/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **java.util.UUID**| The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. An ID belonging to  no account of this portal and an ID of an internal system account are both answered as not found. | |

### Return type

[**PortalUserWrapper**](PortalUserWrapper.md)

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
val webService = apiClient.createWebservice(UsersApi::class.java)
val userId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. An ID belonging to  no account of this portal and an ID of an internal system account are both answered as not found.

launch(Dispatchers.IO) {
    val result : PortalUserWrapper = webService.getUserById(userId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="markGiftMessageAsRead"></a>
# **markGiftMessageAsRead**
> void markGiftMessageAsRead ()

Marks the open-source gift message as read for the calling user, so the app stops showing it. Any signed-in  user can call it. The portal saves the flag per user, so other accounts still see the message. The call  changes data, and you can repeat it. It returns success even if saving fails. In that case, it only writes the  error to the portal log. So a success does not prove that the portal saved the flag. No operation reads the  flag or clears it again.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/mark-gift-message-as-read/).

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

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
val webService = apiClient.createWebservice(UsersApi::class.java)

launch(Dispatchers.IO) {
    webService.markGiftMessageAsRead()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="sendCongratulations"></a>
# **sendCongratulations**
> void sendCongratulations (java.util.UUID userid, kotlin.String key)

Sends the welcome email of a newly registered portal to its owner, named in `userid`. Anyone can call it  without signing in. Instead of a token, `key` must be the confirmation key of the sign-in link for that account.  The key works for one hour. The call returns 403 for another account, or a wrong, foreign, or expired key, and  then sends nothing. The call changes data. Call it once, right after registration. Each repeated call with a  valid key sends the emails again. On a hosted portal, the password link of the earlier email then stops  working. If the installation requires SMS or an authenticator app after registration, the call turns that  method on for the portal. It skips this step for an internal test address. On a hosted portal in custom mode,  the call also sends the registration data to the sales address. The call returns no data.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-congratulations/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userid** | **java.util.UUID**| The account the welcome letter is addressed to, by portal user ID. The key in `key` has to have been issued  for this same account, so the pair is what authorises the call. | |
| **key** | **kotlin.String**| The confirmation key from the sign-in link the portal issued for that account, which stands in for a token  here. It is accepted for one hour after it was created; a wrong, foreign or expired key answers 403 and sends  nothing. | |

### Return type

null (empty response body)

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
val webService = apiClient.createWebservice(UsersApi::class.java)
val userid : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The account the welcome letter is addressed to, by portal user ID. The key in `key` has to have been issued  for this same account, so the pair is what authorises the call.
val key : kotlin.String = birthday // kotlin.String | The confirmation key from the sign-in link the portal issued for that account, which stands in for a token  here. It is accepted for one hour after it was created; a wrong, foreign or expired key answers 403 and sends  nothing.

launch(Dispatchers.IO) {
    webService.sendCongratulations(userid, key)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="updateInvitationLink"></a>
# **updateInvitationLink**
> InvitationLinkWrapper updateInvitationLink (InvitationLinkUpdateRequestDto invitationLinkUpdateRequestDto)

Changes the deadline and the use limit of an invitation link by its `id`. The call applies the whole body. So a  missing `expiration` removes the deadline, and a missing `maxUseCount` removes the use limit. You cannot change  the role of a link. To do this, delete the link and create a new one. If inviting members is turned off in  `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can change every link. A  DocSpace admin can change the `RoomAdmin` and `User` links, and a room admin only the `User` link. Other  callers get 403. The call changes data, and you can repeat it with the same body. It keeps the use count of the  link. After `expiration` passes, a repeated call returns 400. The call returns the whole link as it now stands.  If no link has this `id`, the call returns 404. The call returns 400 for an `expiration` in the past or a  `maxUseCount` out of range. It also returns 400 if `maxUseCount` is lower than the `currentUseCount` of the  link.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-invitation-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **invitationLinkUpdateRequestDto** | [**InvitationLinkUpdateRequestDto**](InvitationLinkUpdateRequestDto.md)|  | [optional] |

### Return type

[**InvitationLinkWrapper**](InvitationLinkWrapper.md)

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
val webService = apiClient.createWebservice(UsersApi::class.java)
val invitationLinkUpdateRequestDto : InvitationLinkUpdateRequestDto =  // InvitationLinkUpdateRequestDto | 

launch(Dispatchers.IO) {
    val result : InvitationLinkWrapper = webService.updateInvitationLink(invitationLinkUpdateRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

