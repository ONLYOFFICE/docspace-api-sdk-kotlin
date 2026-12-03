# IPRestrictionsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getIpRestrictions**](SettingsIPRestrictionsApi.md#getIpRestrictions) | **GET** api/2.0/settings/iprestrictions | Get IP restrictions |
| [**readIpRestrictionsSettings**](SettingsIPRestrictionsApi.md#readIpRestrictionsSettings) | **GET** api/2.0/settings/iprestrictions/settings | Get IP restriction settings |
| [**saveIpRestrictions**](SettingsIPRestrictionsApi.md#saveIpRestrictions) | **PUT** api/2.0/settings/iprestrictions | Save IP restrictions |
| [**updateIpRestrictionsSettings**](SettingsIPRestrictionsApi.md#updateIpRestrictionsSettings) | **PUT** api/2.0/settings/iprestrictions/settings | Update IP restriction settings |



<a id="getIpRestrictions"></a>
# **getIpRestrictions**
> IpRestrictionArrayWrapper getIpRestrictions ()

Returns the IP restriction list of the current portal, the addresses allowed to reach it. Each entry has its `id`  and the `forAdmin` flag. An entry with `forAdmin` admits only DocSpace admins. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only and  honours `If-None-Match`. The list has no defined order. On a portal without restrictions, the list is empty, and  an empty list blocks nobody. The portal owner and the installation's own networks are never blocked. If it holds  the `ETag` of an earlier answer, unchanged addresses return 304 with an empty body. The `ETag` covers only the  addresses, so a change of `forAdmin` alone also returns 304. To check whether the restrictions are enforced, use  `GET api/2.0/settings/iprestrictions/settings`. To replace the whole list, use  `PUT api/2.0/settings/iprestrictions`. It takes addresses, not the IDs returned here. You cannot add or delete a  single entry.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-ip-restrictions/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**IpRestrictionArrayWrapper**](IpRestrictionArrayWrapper.md)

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
val webService = apiClient.createWebservice(IPRestrictionsApi::class.java)

launch(Dispatchers.IO) {
    val result : IpRestrictionArrayWrapper = webService.getIpRestrictions()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="readIpRestrictionsSettings"></a>
# **readIpRestrictionsSettings**
> IpRestrictionsSettingsWrapper readIpRestrictionsSettings ()

Returns whether the IP restrictions of the current portal are enforced, and when the setting last changed.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only and honours `If-Modified-Since`. If it holds the `Last-Modified` of an earlier  answer, an unchanged setting returns 304 with an empty body. On a portal nobody has configured, `enable` is  `false`. A `true` flag blocks nothing while the address list is empty. To read the addresses, use  `GET api/2.0/settings/iprestrictions`. The installation configuration can also turn enforcement off for all its  portals. The portal owner and the installation's own networks are never blocked. To change the flag, use  `PUT api/2.0/settings/iprestrictions/settings`. It also replaces the address list, so resend the addresses in  force.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/read-ip-restrictions-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**IpRestrictionsSettingsWrapper**](IpRestrictionsSettingsWrapper.md)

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
val webService = apiClient.createWebservice(IPRestrictionsApi::class.java)

launch(Dispatchers.IO) {
    val result : IpRestrictionsSettingsWrapper = webService.readIpRestrictionsSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="saveIpRestrictions"></a>
# **saveIpRestrictions**
> IpRestrictionsWrapper saveIpRestrictions (IpRestrictionsDto ipRestrictionsDto)

Replaces the whole IP restriction list of the current portal and stores the enforcement flag. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  changes data, and you can repeat it with the same body. It deletes every stored entry that the body does not  repeat. The new list applies to new requests immediately. An omitted `enable` is on for a list with addresses and  off for an empty one. The call returns 400 if the body has no `ipRestrictions` or `enable` is `true` with an empty  list. It also returns 400 if an entry is not a single IPv4 or IPv6 address. Ranges and CIDR blocks also  return 400. The portal owner and the installation's own networks are never blocked. So a DocSpace admin who leaves  out their own address locks themselves out. The answer echoes the request, so it has no entry IDs, and an omitted  `enable` stays empty. To read the stored list, use `GET api/2.0/settings/iprestrictions`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-ip-restrictions/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ipRestrictionsDto** | [**IpRestrictionsDto**](IpRestrictionsDto.md)|  | [optional] |

### Return type

[**IpRestrictionsWrapper**](IpRestrictionsWrapper.md)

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
val webService = apiClient.createWebservice(IPRestrictionsApi::class.java)
val ipRestrictionsDto : IpRestrictionsDto =  // IpRestrictionsDto | 

launch(Dispatchers.IO) {
    val result : IpRestrictionsWrapper = webService.saveIpRestrictions(ipRestrictionsDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateIpRestrictionsSettings"></a>
# **updateIpRestrictionsSettings**
> IpRestrictionsWrapper updateIpRestrictionsSettings (IpRestrictionsDto ipRestrictionsDto)

Stores the enforcement flag of the IP restrictions of the current portal, together with the whole address list. It  works exactly like `PUT api/2.0/settings/iprestrictions`. So to change only the flag, resend the addresses in  force. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call changes data, and you can repeat it with the same body. It deletes every stored entry that the  body does not repeat. The new list applies to new requests immediately. An omitted `enable` is on for a list with  addresses and off for an empty one. The call returns 400 if the body has no `ipRestrictions` or `enable` is `true`  with an empty list. It also returns 400 if an entry is not a single IPv4 or IPv6 address. Ranges and CIDR blocks  also return 400. The portal owner and the installation's own networks are never blocked. So a DocSpace admin who  leaves out their own address locks themselves out. The answer echoes the request, so it has no entry IDs, and an  omitted `enable` stays empty. To read the stored list, use `GET api/2.0/settings/iprestrictions`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-ip-restrictions-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ipRestrictionsDto** | [**IpRestrictionsDto**](IpRestrictionsDto.md)|  | [optional] |

### Return type

[**IpRestrictionsWrapper**](IpRestrictionsWrapper.md)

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
val webService = apiClient.createWebservice(IPRestrictionsApi::class.java)
val ipRestrictionsDto : IpRestrictionsDto =  // IpRestrictionsDto | 

launch(Dispatchers.IO) {
    val result : IpRestrictionsWrapper = webService.updateIpRestrictionsSettings(ipRestrictionsDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

