# GroupApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addGroup**](GroupApi.md#addGroup) | **POST** api/2.0/group | Add a new group |
| [**addMembersTo**](GroupApi.md#addMembersTo) | **PUT** api/2.0/group/{id}/members | Add group members |
| [**deleteGroup**](GroupApi.md#deleteGroup) | **DELETE** api/2.0/group/{id} | Delete a group |
| [**getGroup**](GroupApi.md#getGroup) | **GET** api/2.0/group/{id} | Get a group |
| [**getGroupByUserId**](GroupApi.md#getGroupByUserId) | **GET** api/2.0/group/user/{userId} | Get user groups |
| [**getGroups**](GroupApi.md#getGroups) | **GET** api/2.0/group | Get groups |
| [**moveMembersTo**](GroupApi.md#moveMembersTo) | **PUT** api/2.0/group/{fromId}/members/{toId} | Move group members |
| [**removeMembersFrom**](GroupApi.md#removeMembersFrom) | **DELETE** api/2.0/group/{id}/members | Remove group members |
| [**setGroupManager**](GroupApi.md#setGroupManager) | **PUT** api/2.0/group/{id}/manager | Set a group manager |
| [**setMembersTo**](GroupApi.md#setMembersTo) | **POST** api/2.0/group/{id}/members | Replace group members |
| [**updateGroup**](GroupApi.md#updateGroup) | **PUT** api/2.0/group/{id} | Update a group |



<a id="addGroup"></a>
# **addGroup**
> GroupWrapper addGroup (GroupRequestDto groupRequestDto)

Creates a group with a name and, optionally, a manager and members. The manager also becomes a member.  Requires a DocSpace admin. Other callers get 403. A room admin can read groups but also gets 403 here. The  call changes data. Do not repeat it. Group names are not unique, so each call creates another group. The  response is the new group with its members. The call returns 400 if the name is missing, blank, or too long.  It also returns 400 if the manager or any member is a guest, a disabled account, or an unknown ID. In that  case, the call creates nothing.  Raises the `group.created` webhook once for the new group, without `user.*` webhooks for its members.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/add-group/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **groupRequestDto** | [**GroupRequestDto**](GroupRequestDto.md)|  | [optional] |

### Return type

[**GroupWrapper**](GroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val groupRequestDto : GroupRequestDto =  // GroupRequestDto | 

launch(Dispatchers.IO) {
    val result : GroupWrapper = webService.addGroup(groupRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="addMembersTo"></a>
# **addMembersTo**
> GroupWrapper addMembersTo (java.util.UUID id, MembersRequest membersRequest)

Adds the listed accounts to a group and keeps its current members. Requires a DocSpace admin. Other callers  get 403. A room admin can read groups but also gets 403 here. The call changes data. You can repeat it with  the same body. The call skips a guest, a disabled account, an unknown ID, and a current member. An empty list  changes nothing. The response is the group with its members after the call. If no group has this ID, the call  returns 404. This call does not change the manager. To set the manager, use  `PUT api/2.0/group/{id}/manager`. To replace all members, use `POST api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the call adds an account, without `user.*` webhooks for it.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/add-members-to/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **java.util.UUID**| The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. | |
| **membersRequest** | [**MembersRequest**](MembersRequest.md)| The accounts to add, replace with, or remove. | |

### Return type

[**GroupWrapper**](GroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val id : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404.
val membersRequest : MembersRequest =  // MembersRequest | The accounts to add, replace with, or remove.

launch(Dispatchers.IO) {
    val result : GroupWrapper = webService.addMembersTo(id, membersRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteGroup"></a>
# **deleteGroup**
> void deleteGroup (java.util.UUID id)

Deletes a group and removes its access to rooms, folders, and files. Members who had access only through the  group lose it. The call keeps the accounts of the members. Requires a DocSpace admin. Other callers get 403.  The deletion cannot be undone. A repeated call returns 404. The call returns 204 with no body. If no group  has this ID, the call returns 404. To empty a group without deleting it, use  `DELETE api/2.0/group/{id}/members`.  Raises the `group.deleted` webhook once for the deleted group, without `user.*` webhooks for its former members.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-group/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **java.util.UUID**| The ID of the group to delete, taken from the route. It has to be a group that has not been deleted already,  otherwise the operation answers 404. | |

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val id : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the group to delete, taken from the route. It has to be a group that has not been deleted already,  otherwise the operation answers 404.

launch(Dispatchers.IO) {
    webService.deleteGroup(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getGroup"></a>
# **getGroup**
> GroupWrapper getGroup (java.util.UUID id, kotlin.Boolean includeMembers)

Returns one group by its ID, with its name, its manager, and its members. Requires a DocSpace admin or a room  admin. Other callers get 403. The call is read-only. Set `includeMembers` to false to leave out the members  of a large group. If no group has this ID or the group is deleted, the call returns 404. To find a group by  name, use `GET api/2.0/group`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-group/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **java.util.UUID**| The ID of the group to read, taken from the route. It has to be a group that has not been deleted, otherwise  the operation answers 404. | |
| **includeMembers** | **kotlin.Boolean**| Whether to fill in the member list of the group. It defaults to true, so set it to false when only the name  and the manager are needed and the group may be large. | [optional] |

### Return type

[**GroupWrapper**](GroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val id : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the group to read, taken from the route. It has to be a group that has not been deleted, otherwise  the operation answers 404.
val includeMembers : kotlin.Boolean = true // kotlin.Boolean | Whether to fill in the member list of the group. It defaults to true, so set it to false when only the name  and the manager are needed and the group may be large.

launch(Dispatchers.IO) {
    val result : GroupWrapper = webService.getGroup(id, includeMembers)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getGroupByUserId"></a>
# **getGroupByUserId**
> GroupSummaryArrayWrapper getGroupByUserId (java.util.UUID userId)

Returns all groups that an account belongs to, as ID and name pairs. Requires a DocSpace admin or a room  admin. Other callers get 403, even for their own groups. The call is read-only and does not page the list.  The entries have no manager and no members. An empty list means the account is in no group or does not  exist. To read one group in full, use `GET api/2.0/group/{id}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-group-by-user-id/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **java.util.UUID**| The ID of the account whose groups are listed, taken from the route. An ID that matches no account yields an  empty list rather than 404. | |

### Return type

[**GroupSummaryArrayWrapper**](GroupSummaryArrayWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val userId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the account whose groups are listed, taken from the route. An ID that matches no account yields an  empty list rather than 404.

launch(Dispatchers.IO) {
    val result : GroupSummaryArrayWrapper = webService.getGroupByUserId(userId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getGroups"></a>
# **getGroups**
> GroupArrayWrapper getGroups (java.util.UUID userId, kotlin.Boolean manager, kotlin.Int count, kotlin.Int startIndex, kotlin.String sortBy, SortOrder sortOrder, kotlin.String filterValue)

Returns the groups of the portal, one page at a time. Each entry has the ID, the name, and the manager, but no  members. Requires a DocSpace admin or a room admin. Other callers get 403. The call is read-only. The  response reports the total number of matching groups, so you can page with `count` and `startIndex`. The  call matches `filterValue` against any part of the group name and ignores case. With `userId`, it keeps only  the groups of that account. With `manager` set to true, it keeps only the groups that account manages. An  unknown `sortBy` value orders the groups by title. The call returns 400 if `count` is out of range or a  parameter has the wrong type. To read the members of one group, use `GET api/2.0/group/{id}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **java.util.UUID**| Keeps only the groups the account with this ID takes part in. Omit it to search every group of the portal. | [optional] |
| **manager** | **kotlin.Boolean**| Narrows `userId` down to the groups that account manages, instead of every group it belongs to. It has no  effect on its own and defaults to false. | [optional] |
| **count** | **kotlin.Int**| The size of the page. It defaults to 100, which is also the largest value the operation accepts. | [optional] |
| **startIndex** | **kotlin.Int**| The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. | [optional] |
| **sortBy** | **kotlin.String**| What to order the groups by: `Title`, `Manager` or `MembersCount`, compared without regard to case. Any other  value, and omitting the field, orders by title. | [optional] |
| **sortOrder** | [**SortOrder**](.md)| The direction of the ordering: `Ascending`, which is the default, or `Descending`. | [optional] [enum: 0, 1] |
| **filterValue** | **kotlin.String**| The text to match against the group name. Omit it to get every group. | [optional] |

### Return type

[**GroupArrayWrapper**](GroupArrayWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val userId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | Keeps only the groups the account with this ID takes part in. Omit it to search every group of the portal.
val manager : kotlin.Boolean = false // kotlin.Boolean | Narrows `userId` down to the groups that account manages, instead of every group it belongs to. It has no  effect on its own and defaults to false.
val count : kotlin.Int = 25 // kotlin.Int | The size of the page. It defaults to 100, which is also the largest value the operation accepts.
val startIndex : kotlin.Int = 0 // kotlin.Int | The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response.
val sortBy : kotlin.String = Title // kotlin.String | What to order the groups by: `Title`, `Manager` or `MembersCount`, compared without regard to case. Any other  value, and omitting the field, orders by title.
val sortOrder : SortOrder = Ascending // SortOrder | The direction of the ordering: `Ascending`, which is the default, or `Descending`.
val filterValue : kotlin.String = Marketing // kotlin.String | The text to match against the group name. Omit it to get every group.

launch(Dispatchers.IO) {
    val result : GroupArrayWrapper = webService.getGroups(userId, manager, count, startIndex, sortBy, sortOrder, filterValue)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="moveMembersTo"></a>
# **moveMembersTo**
> GroupWrapper moveMembersTo (java.util.UUID fromId, java.util.UUID toId)

Moves the members of one group to another group. The source group stays, without these members. Requires a  DocSpace admin. Other callers get 403. A room admin can read groups but also gets 403 here. The call changes  data, and you can repeat it. If both IDs are the same, the call changes nothing. The destination group keeps  its manager. If the manager of the source group leaves it, the source group has no manager after the call.  The call skips disabled members, so they stay in the source group. A guest member leaves the source group  but does not join the destination. The response is the destination group with its members. If no group has  one of the IDs, the call returns 404. To move only some members, use `PUT api/2.0/group/{id}/members` and  `DELETE api/2.0/group/{id}/members`. To delete the source group, use `DELETE api/2.0/group/{id}`.  Raises the `group.updated` webhook for the source group if the two IDs differ and the source has enabled members. Raises the `group.updated` webhook for the destination group only when its members change, without `user.*` webhooks.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/move-members-to/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fromId** | **java.util.UUID**| The ID of the group the members are taken from. It is emptied but not deleted, and it has to be a group that  has not been deleted already. | |
| **toId** | **java.util.UUID**| The ID of the group the members are moved into. It is the group the answer describes, and it has to be a  group that has not been deleted already. | |

### Return type

[**GroupWrapper**](GroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val fromId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the group the members are taken from. It is emptied but not deleted, and it has to be a group that  has not been deleted already.
val toId : java.util.UUID = 11111111-1111-1111-1111-111111111111 // java.util.UUID | The ID of the group the members are moved into. It is the group the answer describes, and it has to be a  group that has not been deleted already.

launch(Dispatchers.IO) {
    val result : GroupWrapper = webService.moveMembersTo(fromId, toId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="removeMembersFrom"></a>
# **removeMembersFrom**
> GroupWrapper removeMembersFrom (java.util.UUID id, MembersRequest membersRequest)

Removes the listed accounts from a group and keeps the other members. The accounts stay, but they lose the  access they had through the group. Requires a DocSpace admin. Other callers get 403. A room admin can read  groups but also gets 403 here. The call changes data. You can repeat it with the same body. The call skips  an ID that is not a member or matches no account. If the list includes the manager, the group is left without  one. An empty list changes nothing. The response is the group  with the remaining members. If no group has this ID, the call returns 404. To remove all members, list them  all here.  Raises the `group.updated` webhook only when the call removes a member, without `user.*` webhooks for it.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-members-from/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **java.util.UUID**| The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. | |
| **membersRequest** | [**MembersRequest**](MembersRequest.md)| The accounts to add, replace with, or remove. | |

### Return type

[**GroupWrapper**](GroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val id : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404.
val membersRequest : MembersRequest =  // MembersRequest | The accounts to add, replace with, or remove.

launch(Dispatchers.IO) {
    val result : GroupWrapper = webService.removeMembersFrom(id, membersRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setGroupManager"></a>
# **setGroupManager**
> GroupWrapper setGroupManager (java.util.UUID id, SetManagerRequest setManagerRequest)

Makes an account the manager of a group and replaces the previous manager. The account also becomes a member.  The previous manager stays a member. Requires a DocSpace admin. Other callers get 403. A room admin can read  groups but also gets 403 here. The call changes data. You can repeat it with the same body. If the account is  a guest or disabled, the call changes nothing. The response is the group with its manager. The call returns  404 if no group has this ID or no account has `userId`. It also returns 400 if `userId` is missing. To  change the members, use `PUT api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the manager or the members change, without `user.*` webhooks for them.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-group-manager/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **java.util.UUID**| The ID of the group whose manager is set, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. | |
| **setManagerRequest** | [**SetManagerRequest**](SetManagerRequest.md)| The account to make the manager of the group. | |

### Return type

[**GroupWrapper**](GroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val id : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the group whose manager is set, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404.
val setManagerRequest : SetManagerRequest =  // SetManagerRequest | The account to make the manager of the group.

launch(Dispatchers.IO) {
    val result : GroupWrapper = webService.setGroupManager(id, setManagerRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setMembersTo"></a>
# **setMembersTo**
> GroupWrapper setMembersTo (java.util.UUID id, MembersRequest membersRequest)

Replaces the members of a group with the listed accounts. Requires a DocSpace admin. Other callers get 403. A  room admin can read groups but also gets 403 here. The call changes data. You can repeat it with the same  body. First, the call removes the current members, except disabled ones. Then it adds the listed accounts. It  skips a guest, a disabled account, or an unknown ID. These two steps are not atomic. So a failure between  them can leave the group empty. The response is the group with the members it ends up with. If no group has  this ID, the call returns 404. The call returns 400 if the list is missing, empty, or has no account that can  be a member. In that case, the group does not change. To add or remove a few accounts, use  `PUT api/2.0/group/{id}/members` or `DELETE api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the members or the manager change, without `user.*` webhooks for them.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-members-to/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **java.util.UUID**| The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. | |
| **membersRequest** | [**MembersRequest**](MembersRequest.md)| The accounts to add, replace with, or remove. | |

### Return type

[**GroupWrapper**](GroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val id : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404.
val membersRequest : MembersRequest =  // MembersRequest | The accounts to add, replace with, or remove.

launch(Dispatchers.IO) {
    val result : GroupWrapper = webService.setMembersTo(id, membersRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateGroup"></a>
# **updateGroup**
> GroupWrapper updateGroup (java.util.UUID id, UpdateGroupRequest updateGroupRequest)

Changes the name and the manager of a group, and adds or removes members, in one call. Requires a DocSpace  admin. Other callers get 403. A room admin can read groups but also gets 403 here. The call changes data. You  can repeat it with the same body. A field that you leave out keeps its current value. The call cannot clear the  manager through `groupManager`. If `membersToRemove` lists the manager, the group is left without one. It skips  a guest, a disabled account, or an unknown ID in `groupManager` and `membersToAdd`. It also skips an ID in  `membersToRemove` that is not a member. The call adds members first and then removes them. So an account in both  lists ends up removed. The response is the group after the update. Compare it with the request to see what the  call skipped. If no group has this ID, the call returns 404. The call returns 400 if `groupName` is too long.  Raises the `group.updated` webhook only when the name, the manager, or the members change, without `user.*` webhooks.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-group/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **java.util.UUID**| The ID of the group to update, taken from the route. It has to be a group that has not been deleted,  otherwise the operation answers 404. | |
| **updateGroupRequest** | [**UpdateGroupRequest**](UpdateGroupRequest.md)| The fields to change. Every field is optional and the ones that are left out keep their current values, so an  empty object changes nothing. | |

### Return type

[**GroupWrapper**](GroupWrapper.md)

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
val webService = apiClient.createWebservice(GroupApi::class.java)
val id : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the group to update, taken from the route. It has to be a group that has not been deleted,  otherwise the operation answers 404.
val updateGroupRequest : UpdateGroupRequest =  // UpdateGroupRequest | The fields to change. Every field is optional and the ones that are left out keep their current values, so an  empty object changes nothing.

launch(Dispatchers.IO) {
    val result : GroupWrapper = webService.updateGroup(id, updateGroupRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

