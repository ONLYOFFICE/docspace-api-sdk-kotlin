# AccessToDevToolsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**setTenantDevToolsAccessSettings**](SecurityAccessToDevToolsApi.md#setTenantDevToolsAccessSettings) | **POST** api/2.0/settings/devtoolsaccess | Set the Developer Tools access settings |



<a id="setTenantDevToolsAccessSettings"></a>
# **setTenantDevToolsAccessSettings**
> TenantDevToolsAccessSettingsWrapper setTenantDevToolsAccessSettings (TenantDevToolsAccessSettingsRequestDto tenantDevToolsAccessSettingsRequestDto)

Sets whether the portal blocks the developer tools for the user type `user`. The tools are API keys, OAuth  apps, and webhooks. Room admins and DocSpace admins keep access. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data. You can repeat  it with the same body. The change applies to all users immediately. It returns the saved setting.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-dev-tools-access-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantDevToolsAccessSettingsRequestDto** | [**TenantDevToolsAccessSettingsRequestDto**](TenantDevToolsAccessSettingsRequestDto.md)|  | [optional] |

### Return type

[**TenantDevToolsAccessSettingsWrapper**](TenantDevToolsAccessSettingsWrapper.md)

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
val webService = apiClient.createWebservice(AccessToDevToolsApi::class.java)
val tenantDevToolsAccessSettingsRequestDto : TenantDevToolsAccessSettingsRequestDto =  // TenantDevToolsAccessSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : TenantDevToolsAccessSettingsWrapper = webService.setTenantDevToolsAccessSettings(tenantDevToolsAccessSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

