# LoginSettingsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getLoginSettings**](SettingsLoginSettingsApi.md#getLoginSettings) | **GET** api/2.0/settings/security/loginsettings | Get login settings |
| [**setDefaultLoginSettings**](SettingsLoginSettingsApi.md#setDefaultLoginSettings) | **DELETE** api/2.0/settings/security/loginsettings | Reset login settings |
| [**updateLoginSettings**](SettingsLoginSettingsApi.md#updateLoginSettings) | **PUT** api/2.0/settings/security/loginsettings | Update login settings |



<a id="getLoginSettings"></a>
# **getLoginSettings**
> LoginSettingsWrapper getLoginSettings ()

Returns the brute-force protection of the portal sign-in. It has the tolerated failed attempts, the counting  window, and the block time. The window and the block time are in seconds. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. It  supports `If-Modified-Since` with the `Last-Modified` value of an earlier answer. If the settings have not changed  since then, the call returns 304 with an empty body. A portal that nobody configured allows 5 failed attempts in  60 seconds and blocks for 60 seconds. Then `isDefault` is `true`, and it becomes `false` when any of the three  values differs. The answer does not show which accounts or addresses are blocked now. To read past lockouts in the  login history, use `GET api/2.0/security/audit/login/filter`. To change the values, use  `PUT api/2.0/settings/security/loginsettings`. To restore the defaults, use  `DELETE api/2.0/settings/security/loginsettings`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-login-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**LoginSettingsWrapper**](LoginSettingsWrapper.md)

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
val webService = apiClient.createWebservice(LoginSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : LoginSettingsWrapper = webService.getLoginSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="setDefaultLoginSettings"></a>
# **setDefaultLoginSettings**
> LoginSettingsWrapper setDefaultLoginSettings ()

Resets the brute-force protection of the portal sign-in to the defaults. The defaults are 5 failed attempts, a  window of 60 seconds, and a block of 60 seconds. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get 403. The call changes data and takes no parameters. It  overwrites the current values without a confirmation. To keep them, first read them with  `GET api/2.0/settings/security/loginsettings`. You can repeat the call. The reset applies to attempts made after  this call. Sign-ins that are already blocked stay blocked until their block ends. Running attempt counters stay as  they are. The sign-in form asks for a captcha one attempt before the block. The call returns the restored settings  with `isDefault` set to `true`. To set your own values, use `PUT api/2.0/settings/security/loginsettings`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-default-login-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**LoginSettingsWrapper**](LoginSettingsWrapper.md)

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
val webService = apiClient.createWebservice(LoginSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : LoginSettingsWrapper = webService.setDefaultLoginSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="updateLoginSettings"></a>
# **updateLoginSettings**
> LoginSettingsWrapper updateLoginSettings (LoginSettingsRequestDto loginSettingsRequestDto)

Updates the brute-force protection of the portal sign-in. After `attemptCount` failed attempts within  `checkPeriod` seconds, the portal blocks the sign-in for `blockTime` seconds. The call replaces all three values  together. So to change one value, first read the others with `GET api/2.0/settings/security/loginsettings`.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. The call changes data, and you can repeat it with the same body. The new values apply to attempts made  after this call. Running counters and blocks stay as they are. The portal counts failed attempts per user name  and IP address. So one blocked member does not block the rest of the portal. A blocked pair cannot sign in even  with the correct password, unless it passes the CAPTCHA. The call returns 400 if the body cannot be read, or a  value is missing or out of range. It returns the stored settings and whether they match the defaults.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-login-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **loginSettingsRequestDto** | [**LoginSettingsRequestDto**](LoginSettingsRequestDto.md)|  | [optional] |

### Return type

[**LoginSettingsWrapper**](LoginSettingsWrapper.md)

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
val webService = apiClient.createWebservice(LoginSettingsApi::class.java)
val loginSettingsRequestDto : LoginSettingsRequestDto =  // LoginSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : LoginSettingsWrapper = webService.updateLoginSettings(loginSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

