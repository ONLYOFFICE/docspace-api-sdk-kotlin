# AuthorizationApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getAuthServices**](SettingsAuthorizationApi.md#getAuthServices) | **GET** api/2.0/settings/authservice | Get the authorization services |
| [**saveAuthKeys**](SettingsAuthorizationApi.md#saveAuthKeys) | **POST** api/2.0/settings/authservice | Save the authorization keys |
| [**testExternalDatabaseConnection**](SettingsAuthorizationApi.md#testExternalDatabaseConnection) | **POST** api/2.0/settings/authservice/externaldb/test | Test external database connection |



<a id="getAuthServices"></a>
# **getAuthServices**
> AuthServiceArrayWrapper getAuthServices ()

Returns the third-party providers that the portal can connect, such as Amazon S3, Dropbox, Google, or  Telegram. Each entry includes its keys with their saved values. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. It returns the  whole list without paging, in the display order of the providers. The list skips providers that have no keys  to set. To save keys, use `POST api/2.0/settings/authservice`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-auth-services/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**AuthServiceArrayWrapper**](AuthServiceArrayWrapper.md)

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
val webService = apiClient.createWebservice(AuthorizationApi::class.java)

launch(Dispatchers.IO) {
    val result : AuthServiceArrayWrapper = webService.getAuthServices()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="saveAuthKeys"></a>
# **saveAuthKeys**
> BooleanWrapper saveAuthKeys (SaveAuthKeysRequestDto saveAuthKeysRequestDto)

Saves the keys of one third-party provider, or clears them if every value is empty. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. It also  returns 403 for an unknown provider, or one whose keys you cannot set. The call returns 402 if the  installation hides third-party authorization. It also returns 402 for a paid provider that the plan lacks,  except on a Standalone installation. The call changes data. You can repeat it with the same body. It returns  true if any key changed, and false if all keys were the same. Clearing the keys always returns true. If the  provider rejects the keys, the call clears all its keys and returns 400. It also returns 400 if `name` or  `props` is missing. A key with no name, no value, or a too long value also returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-auth-keys/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **saveAuthKeysRequestDto** | [**SaveAuthKeysRequestDto**](SaveAuthKeysRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(AuthorizationApi::class.java)
val saveAuthKeysRequestDto : SaveAuthKeysRequestDto =  // SaveAuthKeysRequestDto | 

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.saveAuthKeys(saveAuthKeysRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="testExternalDatabaseConnection"></a>
# **testExternalDatabaseConnection**
> ConnectionTestResultWrapper testExternalDatabaseConnection (ExternalDatabaseConnectionRequestDto externalDatabaseConnectionRequestDto)

Tests a connection to an external database with the settings of the body. The call saves nothing. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call is read-only. A failed connection is not an HTTP error. The call returns 200 with `success` false and the  reason in `error`. On SaaS, an SQLite database always fails this way.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/test-external-database-connection/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **externalDatabaseConnectionRequestDto** | [**ExternalDatabaseConnectionRequestDto**](ExternalDatabaseConnectionRequestDto.md)|  | [optional] |

### Return type

[**ConnectionTestResultWrapper**](ConnectionTestResultWrapper.md)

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
val webService = apiClient.createWebservice(AuthorizationApi::class.java)
val externalDatabaseConnectionRequestDto : ExternalDatabaseConnectionRequestDto =  // ExternalDatabaseConnectionRequestDto | 

launch(Dispatchers.IO) {
    val result : ConnectionTestResultWrapper = webService.testExternalDatabaseConnection(externalDatabaseConnectionRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

