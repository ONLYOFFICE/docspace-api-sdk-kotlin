# ThirdPartyAccountsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getThirdPartyAuthProviders**](PeopleThirdPartyAccountsApi.md#getThirdPartyAuthProviders) | **GET** api/2.0/people/thirdparty/providers | Get third-party providers |
| [**linkThirdPartyAccount**](PeopleThirdPartyAccountsApi.md#linkThirdPartyAccount) | **PUT** api/2.0/people/thirdparty/linkaccount | Link a third-party account |
| [**signupThirdPartyAccount**](PeopleThirdPartyAccountsApi.md#signupThirdPartyAccount) | **POST** api/2.0/people/thirdparty/signup | Sign up with a provider |
| [**unlinkThirdPartyAccount**](PeopleThirdPartyAccountsApi.md#unlinkThirdPartyAccount) | **DELETE** api/2.0/people/thirdparty/unlinkaccount | Unlink a third-party account |



<a id="getThirdPartyAuthProviders"></a>
# **getThirdPartyAuthProviders**
> AccountInfoArrayWrapper getThirdPartyAuthProviders (kotlin.Boolean inviteView, kotlin.Boolean settingsView, kotlin.String clientCallback, kotlin.String fromOnly)

Returns the third-party identity providers that the portal has turned on. Each item has the URL that starts  sign-in with that provider. Anyone can call it without signing in. The call is read-only. An empty list means  that the portal has no provider turned on. The `linked` field shows if the provider is linked to the account  of the caller. For an anonymous caller, `linked` is always false. The portal sets the order, but a caller in  China gets `weixin` first. If `fromOnly` is set, the call keeps only that provider. The value `openid`  selects `google`. With `inviteView`, the call leaves out the providers that cannot accept an invitation. With  `settingsView` or `inviteView`, the URLs always open in a popup. Otherwise, a URL redirects only for a mobile  browser or the desktop app. To link a provider to your account, use  `PUT api/2.0/people/thirdparty/linkaccount`. To create an account through a provider, use  `POST api/2.0/people/thirdparty/signup`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-third-party-auth-providers/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **inviteView** | **kotlin.Boolean**| Set it to true when the list is rendered on an invitation page: the providers that cannot be used to accept an  invitation, `twitter` and `appleid`, are then left out. It defaults to false, which returns every enabled  provider. | [optional] |
| **settingsView** | **kotlin.Boolean**| Set it to true when the list is rendered on a settings page, to get login URLs that open in a popup window.  With the default false the URL still opens in a popup for a desktop browser, and switches to a redirect only  for a mobile browser or for the DocSpace desktop application. | [optional] |
| **clientCallback** | **kotlin.String**| The name of the client-side function the popup calls back when the provider authorization finishes. It is  placed into the returned URLs as they are, and it is only used by the popup mode. | [optional] |
| **fromOnly** | **kotlin.String**| Keeps only the named provider, compared case-insensitively against the lowercase provider names such as  `google` or `microsoft`; the special value `openid` selects `google`. Omit it to get every enabled provider. | [optional] |

### Return type

[**AccountInfoArrayWrapper**](AccountInfoArrayWrapper.md)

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
val webService = apiClient.createWebservice(ThirdPartyAccountsApi::class.java)
val inviteView : kotlin.Boolean = false // kotlin.Boolean | Set it to true when the list is rendered on an invitation page: the providers that cannot be used to accept an  invitation, `twitter` and `appleid`, are then left out. It defaults to false, which returns every enabled  provider.
val settingsView : kotlin.Boolean = false // kotlin.Boolean | Set it to true when the list is rendered on a settings page, to get login URLs that open in a popup window.  With the default false the URL still opens in a popup for a desktop browser, and switches to a redirect only  for a mobile browser or for the DocSpace desktop application.
val clientCallback : kotlin.String = onAuthCallback // kotlin.String | The name of the client-side function the popup calls back when the provider authorization finishes. It is  placed into the returned URLs as they are, and it is only used by the popup mode.
val fromOnly : kotlin.String = google // kotlin.String | Keeps only the named provider, compared case-insensitively against the lowercase provider names such as  `google` or `microsoft`; the special value `openid` selects `google`. Omit it to get every enabled provider.

launch(Dispatchers.IO) {
    val result : AccountInfoArrayWrapper = webService.getThirdPartyAuthProviders(inviteView, settingsView, clientCallback, fromOnly)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="linkThirdPartyAccount"></a>
# **linkThirdPartyAccount**
> void linkThirdPartyAccount (LinkAccountRequestDto linkAccountRequestDto)

Links a third-party identity to the account of the caller. After this call, the account can sign in through  that provider. First, complete the sign-in that a URL of `GET api/2.0/people/thirdparty/providers` starts.  Then pass the `serializedProfile` that this sign-in returns. Any signed-in user can call it. If the portal  tariff does not include third-party sign-in, the call returns 403. A standalone installation always includes  it. The call changes data and returns no body. The call returns 400 if `serializedProfile` is empty, comes  from another portal, or is already linked to an account. It also returns 400 if the sign-in at the provider  ended with an error. So a repeated call returns 400. If the user  cancelled the sign-in at the provider, the call returns 200 and links nothing. To check the link, read  `linked` in `GET api/2.0/people/thirdparty/providers`. To delete a link, use  `DELETE api/2.0/people/thirdparty/unlinkaccount`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/link-third-party-account/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **linkAccountRequestDto** | [**LinkAccountRequestDto**](LinkAccountRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(ThirdPartyAccountsApi::class.java)
val linkAccountRequestDto : LinkAccountRequestDto =  // LinkAccountRequestDto | 

launch(Dispatchers.IO) {
    webService.linkThirdPartyAccount(linkAccountRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="signupThirdPartyAccount"></a>
# **signupThirdPartyAccount**
> EmployeeWrapper signupThirdPartyAccount (SignupAccountRequestDto signupAccountRequestDto)

Creates an account from a third-party identity and accepts the invitation of `key`. So a person can join by  signing in with a provider instead of a password. Pass the `serializedProfile` that the provider sign-in  returns. Anyone can call it without signing in. Instead, the call needs the key of a valid invitation link. If  the link is invalid or expired, the call returns 403. The invitation link sets the user type of the new  account. The value of `employeeType` only selects the kind of link to check. The call changes data. If an  account already has this identity or its email, the call links the provider to that account. It then returns  that account. It creates no second one. So a repeated call with a valid key returns the same profile and sends no  emails. If that account is not activated yet, the call returns 403. For a room invitation link, the call also  adds the account to the room. A repeat gives the account the room role of the link again. Each call with a room  link counts as one use of the link. So after the last allowed use of the link, a repeat returns 403. The call  returns 200 with an empty body if the user cancelled the sign-in. The body is also empty if the portal fails to  create the account. So check the body, not only the status. A `weixin` or `nextcloud` identity has no email. For  it, the portal generates an email. The account then stays in the `AutoGenerated` activation state. The call  returns 400 if `key` or `serializedProfile` is missing. A `serializedProfile` from another portal also returns 400. It also  returns 400 if the sign-in at the provider ended with an error. An identity without an email the portal can use  also returns 400. If the room of the invitation link has as many members as the plan allows, the call returns 402.  Raises the `user.created` webhook only when the call creates a new account.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/signup-third-party-account/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **signupAccountRequestDto** | [**SignupAccountRequestDto**](SignupAccountRequestDto.md)|  | [optional] |

### Return type

[**EmployeeWrapper**](EmployeeWrapper.md)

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
val webService = apiClient.createWebservice(ThirdPartyAccountsApi::class.java)
val signupAccountRequestDto : SignupAccountRequestDto =  // SignupAccountRequestDto | 

launch(Dispatchers.IO) {
    val result : EmployeeWrapper = webService.signupThirdPartyAccount(signupAccountRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="unlinkThirdPartyAccount"></a>
# **unlinkThirdPartyAccount**
> void unlinkThirdPartyAccount (kotlin.String provider)

Deletes the link between the account of the caller and a third-party provider. A later sign-in through that  provider links the account again if the provider returns its email. The account itself stays, with its password.  Any signed-in user can call it. The call changes data and returns no body. If the provider is not linked, the  call changes nothing and returns 200. So you can repeat it. To link the provider again, use `PUT  api/2.0/people/thirdparty/linkaccount`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-third-party-account/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **provider** | **kotlin.String**| The name of the provider to unlink, in the lowercase form `GET api/2.0/people/thirdparty/providers` returns,  such as `google` or `microsoft`. A name that is not linked to the calling profile is accepted and changes  nothing. | [optional] |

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
val webService = apiClient.createWebservice(ThirdPartyAccountsApi::class.java)
val provider : kotlin.String = google // kotlin.String | The name of the provider to unlink, in the lowercase form `GET api/2.0/people/thirdparty/providers` returns,  such as `google` or `microsoft`. A name that is not linked to the calling profile is accepted and changes  nothing.

launch(Dispatchers.IO) {
    webService.unlinkThirdPartyAccount(provider)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

