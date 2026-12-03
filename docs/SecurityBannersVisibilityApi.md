# BannersVisibilityApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**setTenantBannerSettings**](SecurityBannersVisibilityApi.md#setTenantBannerSettings) | **POST** api/2.0/settings/banner | Set the banners visibility |



<a id="setTenantBannerSettings"></a>
# **setTenantBannerSettings**
> TenantBannerSettingsWrapper setTenantBannerSettings (TenantBannerSettingsRequestDto tenantBannerSettingsRequestDto)

Sets whether the portal hides its promotional banners from all users. The flag works only on a Standalone  installation, and SaaS portals always show the banners. If the installation has no Enterprise license, the  call returns 402. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call changes data. You can repeat it with the same body. It returns the saved  setting.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-banner-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantBannerSettingsRequestDto** | [**TenantBannerSettingsRequestDto**](TenantBannerSettingsRequestDto.md)|  | [optional] |

### Return type

[**TenantBannerSettingsWrapper**](TenantBannerSettingsWrapper.md)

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
val webService = apiClient.createWebservice(BannersVisibilityApi::class.java)
val tenantBannerSettingsRequestDto : TenantBannerSettingsRequestDto =  // TenantBannerSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : TenantBannerSettingsWrapper = webService.setTenantBannerSettings(tenantBannerSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

