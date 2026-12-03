# ActiveConnectionsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getAllActiveConnections**](SecurityActiveConnectionsApi.md#getAllActiveConnections) | **GET** api/2.0/security/activeconnections | Get active connections |
| [**logOutActiveConnection**](SecurityActiveConnectionsApi.md#logOutActiveConnection) | **PUT** api/2.0/security/activeconnections/logout/{loginEventId} | Log out one connection |
| [**logOutAllActiveConnectionsChangePassword**](SecurityActiveConnectionsApi.md#logOutAllActiveConnectionsChangePassword) | **PUT** api/2.0/security/activeconnections/logoutallchangepassword | Log out and reset password |
| [**logOutAllActiveConnectionsForUser**](SecurityActiveConnectionsApi.md#logOutAllActiveConnectionsForUser) | **PUT** api/2.0/security/activeconnections/logoutall/{userId} | Log out a user everywhere |
| [**logOutAllExceptThisConnection**](SecurityActiveConnectionsApi.md#logOutAllExceptThisConnection) | **PUT** api/2.0/security/activeconnections/logoutallexceptthis | Log out other connections |



<a id="getAllActiveConnections"></a>
# **getAllActiveConnections**
> ActiveConnectionsWrapper getAllActiveConnections ()

Returns the active connections of the calling user on this portal. Each item is an active sign-in from the last  year, except one case without a cookie. Any signed-in user can call it, including a guest. The list never shows  other users' connections, even to a DocSpace admin. The call is read-only. Items come newest first. If the  request has a portal cookie, its connection comes first. That item shows the browser, platform, IP address, and  location of this request. The `loginEvent` field holds the ID of that connection. Without the cookie, for  example with a token in the `Authorization` header, `loginEvent` is 0. Then, if the user has no active  connections, the list has one item for this request. To end one connection, pass its `id` to `PUT  api/2.0/security/activeconnections/logout/{loginEventId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-active-connections/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**ActiveConnectionsWrapper**](ActiveConnectionsWrapper.md)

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
val webService = apiClient.createWebservice(ActiveConnectionsApi::class.java)

launch(Dispatchers.IO) {
    val result : ActiveConnectionsWrapper = webService.getAllActiveConnections()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="logOutActiveConnection"></a>
# **logOutActiveConnection**
> BooleanWrapper logOutActiveConnection (kotlin.Int loginEventId)

Ends one active connection of a user on this portal.  Its token and cookie stop working, and this cannot be undone.  Other connections stay open.  Take `loginEventId` from the `id` of an item of `GET api/2.0/security/activeconnections`.  The `loginEvent` field of that call shows your own connection, so you can avoid ending it.  Any signed-in user can end their own connections, including a guest.  Only a DocSpace admin can end a connection of another user.  Other callers get 403.  The call returns `true` when it ended the connection.  It returns `false` if this portal has no such active connection or the call failed.  So a repeated call returns `false`.  To end all other connections in one call, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-active-connection/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **loginEventId** | **kotlin.Int**| The sign-in to act on, by login event ID. Take it from the `id` of an item of  `GET api/2.0/security/activeconnections`, which also marks the connection the caller is using, so a client  can avoid picking its own. | |

### Return type

[**BooleanWrapper**](BooleanWrapper.md)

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
val webService = apiClient.createWebservice(ActiveConnectionsApi::class.java)
val loginEventId : kotlin.Int = 12345 // kotlin.Int | The sign-in to act on, by login event ID. Take it from the `id` of an item of  `GET api/2.0/security/activeconnections`, which also marks the connection the caller is using, so a client  can avoid picking its own.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.logOutActiveConnection(loginEventId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="logOutAllActiveConnectionsChangePassword"></a>
# **logOutAllActiveConnectionsChangePassword**
> StringWrapper logOutAllActiveConnectionsChangePassword ()

Ends all active connections of the calling user and returns a link to set a new password.  Use it after a suspicious sign-in.  Any signed-in user can call it for their own account, including a guest.  To end the connections of another user, use `PUT api/2.0/security/activeconnections/logoutall/{userId}`.  Every token and cookie issued to the user before the call stops working.  This cannot be undone.  The response sets a new auth cookie, so a cookie-based caller stays signed in.  The call does not change the password or email the link.  The link opens the page that sets the new password through `PUT api/2.0/people/{userId}/password`.  You can repeat the call, but each call makes the earlier link invalid.  Repeat it with the new cookie, not with the first token.  If the call fails, it still returns 200 with an empty result, so call it again.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-active-connections-change-password/).

### Parameters
This endpoint does not need any parameter.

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
val webService = apiClient.createWebservice(ActiveConnectionsApi::class.java)

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.logOutAllActiveConnectionsChangePassword()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="logOutAllActiveConnectionsForUser"></a>
# **logOutAllActiveConnectionsForUser**
> void logOutAllActiveConnectionsForUser (java.util.UUID userId)

Ends all active connections of one portal user.  Every token and cookie issued to that user before the call stops working.  This cannot be undone.  Any signed-in user can end their own connections, including a guest.  Only a DocSpace admin can end the connections of another user.  Other callers get 403.  You can repeat the call.  A user with no connections, or an unknown ID, also returns 200.  The response has no body.  If callers end their own connections, the response sets a new auth cookie, so they stay signed in.  The account stays active, and the password stays valid.  To keep the current connection, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-active-connections-for-user/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **java.util.UUID**| The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. Acting on an account  other than the caller's own generally needs administrator rights. | |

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
val webService = apiClient.createWebservice(ActiveConnectionsApi::class.java)
val userId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. Acting on an account  other than the caller's own generally needs administrator rights.

launch(Dispatchers.IO) {
    webService.logOutAllActiveConnectionsForUser(userId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="logOutAllExceptThisConnection"></a>
# **logOutAllExceptThisConnection**
> StringWrapper logOutAllExceptThisConnection ()

Ends all active connections of the calling user except the connection of this request.  Any signed-in user can call it, including a guest.  The call keeps the connection in the portal cookie of the request.  Without the cookie, for example with a token in the `Authorization` header, it ends every connection.  To see which connection stays, first read `loginEvent` of `GET api/2.0/security/activeconnections`.  The tokens and cookies of the ended connections stop working.  This cannot be undone, but you can repeat the call.  It returns the display name of the calling user.  If the call fails, it still returns 200 with an empty result.  Then you cannot tell which connections it ended.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-except-this-connection/).

### Parameters
This endpoint does not need any parameter.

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
val webService = apiClient.createWebservice(ActiveConnectionsApi::class.java)

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.logOutAllExceptThisConnection()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

