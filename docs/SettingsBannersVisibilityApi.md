# BannersVisibilityApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getTenantBannerSettings**](SettingsBannersVisibilityApi.md#getTenantBannerSettings) | **GET** api/2.0/settings/banner | Get the banners visibility |



<a id="getTenantBannerSettings"></a>
# **getTenantBannerSettings**
> TenantBannerSettingsWrapper getTenantBannerSettings ()

Returns whether the portal hides its promotional banners from all users. The flag works only on a Standalone  installation, and SaaS portals always show the banners. Any signed-in user can call it, including a guest. The  call is read-only. To change the flag, use `POST api/2.0/settings/banner`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-banner-settings/).

### Parameters
This endpoint does not need any parameter.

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

launch(Dispatchers.IO) {
    val result : TenantBannerSettingsWrapper = webService.getTenantBannerSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

