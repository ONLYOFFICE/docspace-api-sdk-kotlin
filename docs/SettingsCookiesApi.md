# CookiesApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getCookieSettings**](SettingsCookiesApi.md#getCookieSettings) | **GET** api/2.0/settings/cookiesettings | Get the cookie lifetime settings |
| [**updateCookieSettings**](SettingsCookiesApi.md#updateCookieSettings) | **PUT** api/2.0/settings/cookiesettings | Update the cookie lifetime settings |



<a id="getCookieSettings"></a>
# **getCookieSettings**
> CookieSettingsWrapper getCookieSettings ()

Returns how long a sign-in session of the portal stays valid. The answer has `lifeTime` in minutes and the  `enabled` flag that turns this limit on. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. The call is read-only. The pair is for the whole portal, not for  the calling user. A portal that nobody has configured returns `lifeTime` 1440, one day, with `enabled` false.  Read the two fields together. While `enabled` is false, the portal ignores the number and a session lasts a  year. If `lifeTime` is 0 and `enabled` is true, sessions never expire on their own. If the installation hides  the cookie section, the call returns the default pair instead of the stored one. The `cookieSettingsEnabled`  field of `GET api/2.0/settings` has the same flag without the number. To change the pair, use  `PUT api/2.0/settings/cookiesettings`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-cookie-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**CookieSettingsWrapper**](CookieSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CookiesApi::class.java)

launch(Dispatchers.IO) {
    val result : CookieSettingsWrapper = webService.getCookieSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="updateCookieSettings"></a>
# **updateCookieSettings**
> StringWrapper updateCookieSettings (CookieSettingsRequestDto cookieSettingsRequestDto)

Changes how long a sign-in session of the portal stays valid. Send the limit in minutes as `lifeTime`, and turn  it on with `enabled`. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins  have. Other callers get 403. If the installation hides the cookie section, the call saves nothing and  returns 402. The call changes a `lifeTime` over 9999 to 9999. A value of 0 or less clears the number. With  `enabled` true, sessions then never expire on their own. Any positive `lifeTime` ends every session issued  before the call. If `enabled` is also true, the portal closes their connections. The call signs the caller in  again and returns a new session cookie. Use that cookie for later calls. The call changes data. Each repeat  with a positive `lifeTime` ends all sessions again, and a repeat with 0 or less ends no session. It returns a  localized confirmation message. To read the stored pair, use `GET api/2.0/settings/cookiesettings`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-cookie-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **cookieSettingsRequestDto** | [**CookieSettingsRequestDto**](CookieSettingsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(CookiesApi::class.java)
val cookieSettingsRequestDto : CookieSettingsRequestDto =  // CookieSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.updateCookieSettings(cookieSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

