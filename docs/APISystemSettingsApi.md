# SettingsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**checkApiSystemDomain**](APISystemSettingsApi.md#checkApiSystemDomain) | **POST** apisystem/settings/checkdomain | Check the domain name |
| [**getApiSystemSettings**](APISystemSettingsApi.md#getApiSystemSettings) | **GET** apisystem/settings/get | Get settings |
| [**saveApiSystemSettings**](APISystemSettingsApi.md#saveApiSystemSettings) | **POST** apisystem/settings/save | Save settings |



<a id="checkApiSystemDomain"></a>
# **checkApiSystemDomain**
> DomainCheckResponseDto checkApiSystemDomain (DomainModel domainModel)

Checks whether a host name points to this server.  The call resolves `hostName` through DNS and compares the addresses with the addresses of the server.  It returns `value` as true if any address matches. If a lookup fails, `value` is false.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The call is read-only. The call returns 400 if the body cannot be read.  It also returns 400 if `hostName` is empty, too long, or not a DNS host name.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-api-system-domain/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **domainModel** | [**DomainModel**](DomainModel.md)|  | [optional] |

### Return type

[**DomainCheckResponseDto**](DomainCheckResponseDto.md)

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
val webService = apiClient.createWebservice(SettingsApi::class.java)
val domainModel : DomainModel =  // DomainModel | 

launch(Dispatchers.IO) {
    val result : DomainCheckResponseDto = webService.checkApiSystemDomain(domainModel)
}
```

### HTTP request headers

 - **Content-Type**: application/json, application/xml, text/xml, application/*+xml
 - **Accept**: application/json


<a id="getApiSystemSettings"></a>
# **getApiSystemSettings**
> PortalSettingResponseDto getApiSystemSettings (kotlin.String portalName, kotlin.Int tenantId, kotlin.String key, kotlin.String &#x60;value&#x60;)

Returns the stored value of one portal setting by its `key`. Name the portal by `portalName` or `tenantId`.  A `tenantId` of -1 means the whole installation. Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call is read-only. If the setting is not stored, the answer has no `settings` field.  The call returns 400 if `portalName` or `key` is too long, or no portal is named or found.  It also returns 400 if `key` is empty.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-api-system-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **portalName** | **kotlin.String**| The portal name. | [optional] |
| **tenantId** | **kotlin.Int**| The tenant ID. | [optional] |
| **key** | **kotlin.String**| The settings parameter key. | [optional] |
| **&#x60;value&#x60;** | **kotlin.String**| The settings parameter value. | [optional] |

### Return type

[**PortalSettingResponseDto**](PortalSettingResponseDto.md)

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
val webService = apiClient.createWebservice(SettingsApi::class.java)
val portalName : kotlin.String = myportal // kotlin.String | The portal name.
val tenantId : kotlin.Int = 1 // kotlin.Int | The tenant ID.
val key : kotlin.String = SmtpSettings // kotlin.String | The settings parameter key.
val `value` : kotlin.String = sample value // kotlin.String | The settings parameter value.

launch(Dispatchers.IO) {
    val result : PortalSettingResponseDto = webService.getApiSystemSettings(portalName, tenantId, key, `value`)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="saveApiSystemSettings"></a>
# **saveApiSystemSettings**
> PortalSettingResponseDto saveApiSystemSettings (SettingsModel settingsModel)

Saves the value of one portal setting by its `key` and returns the saved value.  Name the portal by `portalName` or `tenantId`. A `tenantId` of -1 means the whole installation.  Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call replaces the stored value, and you can repeat it with the same body.  The call returns 400 if the body cannot be read, or `portalName` or `key` is too long.  It also returns 400 if no portal is named or found, or `key` or `value` is empty.  It also returns 400 if `key` is `BaseDomain` and `value` is not a DNS host name.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-api-system-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **settingsModel** | [**SettingsModel**](SettingsModel.md)|  | [optional] |

### Return type

[**PortalSettingResponseDto**](PortalSettingResponseDto.md)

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
val webService = apiClient.createWebservice(SettingsApi::class.java)
val settingsModel : SettingsModel =  // SettingsModel | 

launch(Dispatchers.IO) {
    val result : PortalSettingResponseDto = webService.saveApiSystemSettings(settingsModel)
}
```

### HTTP request headers

 - **Content-Type**: application/json, application/xml, text/xml, application/*+xml
 - **Accept**: application/json

