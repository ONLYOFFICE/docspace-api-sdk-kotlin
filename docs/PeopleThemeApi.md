# ThemeApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**changePortalTheme**](PeopleThemeApi.md#changePortalTheme) | **PUT** api/2.0/people/theme | Change the portal theme |
| [**getPortalTheme**](PeopleThemeApi.md#getPortalTheme) | **GET** api/2.0/people/theme | Get the portal theme |



<a id="changePortalTheme"></a>
# **changePortalTheme**
> DarkThemeSettingsWrapper changePortalTheme (DarkThemeSettingsRequestDto darkThemeSettingsRequestDto)

Changes the interface theme of the caller to `Base`, `Dark`, or `System`. The theme belongs to the account, not  to the portal. Any signed-in user can call it, including a guest. The call changes data. You can repeat it with  the same body. It returns the saved theme. If the body has no `theme`, the call returns 400. The `theme` field  of `GET api/2.0/people/@self` has the same value.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/change-portal-theme/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **darkThemeSettingsRequestDto** | [**DarkThemeSettingsRequestDto**](DarkThemeSettingsRequestDto.md)|  | [optional] |

### Return type

[**DarkThemeSettingsWrapper**](DarkThemeSettingsWrapper.md)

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
val webService = apiClient.createWebservice(ThemeApi::class.java)
val darkThemeSettingsRequestDto : DarkThemeSettingsRequestDto =  // DarkThemeSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : DarkThemeSettingsWrapper = webService.changePortalTheme(darkThemeSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="getPortalTheme"></a>
# **getPortalTheme**
> DarkThemeSettingsWrapper getPortalTheme ()

Returns the interface theme of the caller, which is `Base`, `Dark`, or `System`. The theme belongs to the  account, not to the portal. Any signed-in user can call it, including a guest. The call is read-only. If the  caller has never chosen a theme, the call returns `System`. The `theme` field of `GET api/2.0/people/@self` has  the same value.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-theme/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**DarkThemeSettingsWrapper**](DarkThemeSettingsWrapper.md)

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
val webService = apiClient.createWebservice(ThemeApi::class.java)

launch(Dispatchers.IO) {
    val result : DarkThemeSettingsWrapper = webService.getPortalTheme()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

