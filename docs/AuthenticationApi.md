# AuthenticationApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**authenticateMe**](AuthenticationApi.md#authenticateMe) | **POST** api/2.0/authentication | Authenticate a user |
| [**authenticateMeFromBodyWithCode**](AuthenticationApi.md#authenticateMeFromBodyWithCode) | **POST** api/2.0/authentication/{code} | Authenticate a user by code |
| [**checkConfirm**](AuthenticationApi.md#checkConfirm) | **POST** api/2.0/authentication/confirm | Check a confirmation link |
| [**getIsAuthentificated**](AuthenticationApi.md#getIsAuthentificated) | **GET** api/2.0/authentication | Check authentication |
| [**logout**](AuthenticationApi.md#logout) | **POST** api/2.0/authentication/logout | Log out |
| [**saveMobilePhone**](AuthenticationApi.md#saveMobilePhone) | **POST** api/2.0/authentication/setphone | Set a mobile phone |
| [**sendSmsCode**](AuthenticationApi.md#sendSmsCode) | **POST** api/2.0/authentication/sendsms | Send SMS code |



<a id="authenticateMe"></a>
# **authenticateMe**
> AuthenticationTokenWrapper authenticateMe (AuthRequestDto authRequestDto)

Signs a user in to the current portal and returns an authentication token. If the user has a second factor, the  call returns what that factor needs instead. Send `userName` with `password` or `passwordHash`, a confirmation  link in `confirmData`, or a third-party account. Anyone can call it without signing in. The call changes data.  Each successful call opens a new session. You can repeat it with the same password or third-party account. After  a sign-in with a `confirmData` link, a repeated call with this link returns 404. A new `culture` also becomes  the user's language. With SMS codes on, the answer has `sms` and no `token`. Without an activated phone number,  `confirmUrl` holds a phone activation link for `POST api/2.0/authentication/setphone`. Otherwise the call sends  an SMS code. It sends none while an earlier code is still valid. After too many codes for the number, the call  returns 403. With an authenticator app on, the answer has  `tfa` and no `token`. Before the app is connected, the answer also has its setup key in `tfaKey`. To finish such  a sign-in, send the code to `POST api/2.0/authentication/{code}`. The call returns 401 for a wrong password, an  unknown user, or a rejected third-party account. It also returns 401 if the portal does not allow third-party  sign-in. A rejected `confirmData` key or its unknown user returns 404. The call returns 403 for a disabled user,  a wrong CAPTCHA, or too many failed attempts. Failed attempts count per user name and IP address. During a  block, a solved CAPTCHA in `recaptchaResponse` lets the call through. The portal's login settings set the  attempt limit and the block time. If `confirmData.email` is not an email address, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/authenticate-me/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **authRequestDto** | [**AuthRequestDto**](AuthRequestDto.md)|  | [optional] |

### Return type

[**AuthenticationTokenWrapper**](AuthenticationTokenWrapper.md)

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
val webService = apiClient.createWebservice(AuthenticationApi::class.java)
val authRequestDto : AuthRequestDto =  // AuthRequestDto | 

launch(Dispatchers.IO) {
    val result : AuthenticationTokenWrapper = webService.authenticateMe(authRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="authenticateMeFromBodyWithCode"></a>
# **authenticateMeFromBodyWithCode**
> AuthenticationTokenWrapper authenticateMeFromBodyWithCode (kotlin.String code, AuthWithCodeRequestDto authWithCodeRequestDto)

Finishes a two-factor sign-in with a one-time code and returns the authentication token. Call it after `POST  api/2.0/authentication` returns `sms` or `tfa`. Send the same credentials again, with the code in `code`. With  SMS codes on, the call checks an SMS code. Otherwise it checks an authenticator app code or a backup code.  Anyone can call it without signing in. The call changes data. An SMS code or a backup code works only once, so a  repeated call returns 401. An app code is accepted again for up to 5 minutes, and each call opens a new session.  An accepted SMS code cancels the other codes and activates the phone number. The first accepted app code  connects the app and creates backup codes. A new `culture` also becomes the user's language. The answer has  `token`, and `sms` or `tfa` shows the checked factor. To get a new SMS code, use `POST  api/2.0/authentication/sendsms`. The call returns 401 for a wrong, empty, or expired code. It also returns 401  if the user has no second factor. After too many wrong SMS codes, even a right one returns 401, by default for  up to 10 minutes. More app code attempts than the portal's login attempt limit return 401 until one minute  passes without attempts. A wrong password or an unknown user also returns 401. The call returns 403 for a  disabled user or too many failed password attempts. A rejected key in `confirmData` returns 404. If  `confirmData.email` is not an email address, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/authenticate-me-from-body-with-code/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **code** | **kotlin.String**| The two-factor authentication code. Send the same value as the `code` of the request body, which is the one the handler reads. | |
| **authWithCodeRequestDto** | [**AuthWithCodeRequestDto**](AuthWithCodeRequestDto.md)|  | [optional] |

### Return type

[**AuthenticationTokenWrapper**](AuthenticationTokenWrapper.md)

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
val webService = apiClient.createWebservice(AuthenticationApi::class.java)
val code : kotlin.String = code_example // kotlin.String | The two-factor authentication code. Send the same value as the `code` of the request body, which is the one the handler reads.
val authWithCodeRequestDto : AuthWithCodeRequestDto =  // AuthWithCodeRequestDto | 

launch(Dispatchers.IO) {
    val result : AuthenticationTokenWrapper = webService.authenticateMeFromBodyWithCode(code, authWithCodeRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="checkConfirm"></a>
# **checkConfirm**
> ConfirmWrapper checkConfirm (CheckConfirmRequestDto checkConfirmRequestDto)

Checks the key of a confirmation link and returns whether the link can still be used. Links include  invitations, phone activation, password changes, and portal deletion. Take `key`, `type`, and the other values  from the query string of the link. If `key` is empty, the call uses the confirmation cookie of this `type`.  Anyone can call it without signing in, even on an unpaid, suspended, or blocked portal. For a signed-out  caller, the call is read-only. It does not accept an invitation or sign anyone in. A signed-in caller with a  room's shared invitation link joins that room with the link's role. The call also counts one use of that link.  A repeated call changes nothing. For a signed-in caller, a valid invitation link returns `UserExisted` instead  of `Ok`. Follow only an `Ok` result with the action of the link. For an invitation, use `POST api/2.0/people`  with `fromInviteLink`. For a sign-in link, use `POST api/2.0/authentication` with `confirmData`. If the  portal's IP restrictions block the caller, an invitation link returns 403. The call returns 400 if `email` is  not a valid email address.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-confirm/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **checkConfirmRequestDto** | [**CheckConfirmRequestDto**](CheckConfirmRequestDto.md)|  | [optional] |

### Return type

[**ConfirmWrapper**](ConfirmWrapper.md)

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
val webService = apiClient.createWebservice(AuthenticationApi::class.java)
val checkConfirmRequestDto : CheckConfirmRequestDto =  // CheckConfirmRequestDto | 

launch(Dispatchers.IO) {
    val result : ConfirmWrapper = webService.checkConfirm(checkConfirmRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="getIsAuthentificated"></a>
# **getIsAuthentificated**
> BooleanWrapper getIsAuthentificated ()

Returns whether the request carries a valid sign-in to the current portal. The call checks the authentication  cookie or the token in the `Authorization` header. Anyone can call it without signing in. It is read-only and  also works while the portal is unpaid. It returns `true` for a signed-in user and `false` in every other case.  A `false` result gives no reason. The token may be missing, malformed, expired, or revoked. To sign in again,  use `POST api/2.0/authentication`. To learn who the caller is, use `GET api/2.0/people/@self`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-authentificated/).

### Parameters
This endpoint does not need any parameter.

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
val webService = apiClient.createWebservice(AuthenticationApi::class.java)

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.getIsAuthentificated()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="logout"></a>
# **logout**
> StringWrapper logout ()

Ends the session of the authentication cookie that comes with the request. The token of that session stops  working, and the call clears the portal cookies. A token sent only in the `Authorization` header stays valid.  To end such a session, use `PUT api/2.0/security/activeconnections/logout/{loginEventId}`. Anyone can call it  without signing in. Without a session cookie, the call ends nothing. You can repeat it. Other sessions of the  user stay open. To end them, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`. For a user who  signed in through SSO, the call can return a single logout URL. It does so when SSO is on and has an SLO  address. Open this URL to end the session at the identity provider too. For other users, the result is empty.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/logout/).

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
val webService = apiClient.createWebservice(AuthenticationApi::class.java)

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.logout()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="saveMobilePhone"></a>
# **saveMobilePhone**
> AuthenticationTokenWrapper saveMobilePhone (MobileRequestDto mobileRequestDto)

Saves the phone number of a user and sends an SMS code to it. Use it when `POST api/2.0/authentication`  returns `sms` with a phone activation link in `confirmUrl`. Sign the request with the confirmation token from  that link. An anonymous call or an invalid or expired link returns 401. An authentication token alone returns  403. The call changes data. It saves the number as not activated. The number becomes activated when  `POST api/2.0/authentication/{code}` accepts a code sent to it. If a code sent to this number is still valid,  the call sends no new SMS. You can repeat it to change a number that is not activated yet. The answer has no  token. To send another code, use `POST api/2.0/authentication/sendsms`. If the number of the account is already  activated, the call returns 409 and changes nothing. A number without digits returns 400. If SMS codes are on  for the user but the portal cannot send them, the call returns 405. It still saves the number but sends no  SMS.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-mobile-phone/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **mobileRequestDto** | [**MobileRequestDto**](MobileRequestDto.md)|  | [optional] |

### Return type

[**AuthenticationTokenWrapper**](AuthenticationTokenWrapper.md)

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
val webService = apiClient.createWebservice(AuthenticationApi::class.java)
val mobileRequestDto : MobileRequestDto =  // MobileRequestDto | 

launch(Dispatchers.IO) {
    val result : AuthenticationTokenWrapper = webService.saveMobilePhone(mobileRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="sendSmsCode"></a>
# **sendSmsCode**
> AuthenticationTokenWrapper sendSmsCode (AuthRequestDto authRequestDto)

Sends a new SMS code to the stored phone number of a user. Use it to resend the code after `POST  api/2.0/authentication` returns `sms`. The call checks the credentials in the body as `POST  api/2.0/authentication` does. Anyone can call it without signing in. Each call sends another SMS and counts  toward the SMS usage of the portal. Earlier codes stay valid until they expire, by default after 10 minutes. The  first accepted code cancels every code of the number. By default, a number gets at most 6 codes until its newest  code expires or a code is accepted. You can repeat the call up to this limit. After it, wait until the newest  code expires. The answer has no token. To finish the sign-in, send the code to `POST  api/2.0/authentication/{code}`. The call returns 401 for a wrong password or an unknown user. It returns 403 for  a disabled user or after too many failed attempts. A rejected key in `confirmData` returns 404. If the user has  no stored phone number, the call returns 400. If SMS codes are off on the portal or for the user, it returns  405.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-sms-code/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **authRequestDto** | [**AuthRequestDto**](AuthRequestDto.md)|  | [optional] |

### Return type

[**AuthenticationTokenWrapper**](AuthenticationTokenWrapper.md)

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
val webService = apiClient.createWebservice(AuthenticationApi::class.java)
val authRequestDto : AuthRequestDto =  // AuthRequestDto | 

launch(Dispatchers.IO) {
    val result : AuthenticationTokenWrapper = webService.sendSmsCode(authRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

