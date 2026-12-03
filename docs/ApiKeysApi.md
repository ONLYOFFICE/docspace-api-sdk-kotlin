# ApiKeysApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createApiKey**](ApiKeysApi.md#createApiKey) | **POST** api/2.0/keys | Create a user API key |
| [**deleteApiKey**](ApiKeysApi.md#deleteApiKey) | **DELETE** api/2.0/keys/{keyId} | Delete an API key |
| [**getAllPermissions**](ApiKeysApi.md#getAllPermissions) | **GET** api/2.0/keys/permissions | Get API key permissions |
| [**getApiKey**](ApiKeysApi.md#getApiKey) | **GET** api/2.0/keys/@self | Get the current API key |
| [**getApiKeys**](ApiKeysApi.md#getApiKeys) | **GET** api/2.0/keys | Get the API keys |
| [**updateApiKey**](ApiKeysApi.md#updateApiKey) | **PUT** api/2.0/keys/{keyId} | Update an API key |



<a id="createApiKey"></a>
# **createApiKey**
> ApiKeyResponseWrapper createApiKey (CreateApiKeyRequestDto createApiKeyRequestDto)

Creates an API key that authenticates requests as the caller.  Any signed-in user can call it, except a guest. A guest gets 403.  If the portal limits developer tools to DocSpace admins, other callers also get 403.  The call changes data. Do not repeat it. Each call creates a new key.  The response has the full secret in `key`. No other call returns it, so store it now.  Send it in the `Authorization` header as `Bearer sk-...`.  Pass `*` or leave out `permissions` to create a key without scope restrictions.  By default, the limit is 5 calls in 15 minutes per user. More calls return 429.  The call returns 400 if `name` is missing, empty, or too long, or if `expiresInDays` is out of range.  It also returns 400 if `permissions` is empty or has an unknown scope.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-api-key/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createApiKeyRequestDto** | [**CreateApiKeyRequestDto**](CreateApiKeyRequestDto.md)|  | [optional] |

### Return type

[**ApiKeyResponseWrapper**](ApiKeyResponseWrapper.md)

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
val webService = apiClient.createWebservice(ApiKeysApi::class.java)
val createApiKeyRequestDto : CreateApiKeyRequestDto =  // CreateApiKeyRequestDto | 

launch(Dispatchers.IO) {
    val result : ApiKeyResponseWrapper = webService.createApiKey(createApiKeyRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteApiKey"></a>
# **deleteApiKey**
> BooleanWrapper deleteApiKey (java.util.UUID keyId)

Deletes an API key. The key stops authenticating requests immediately.  Requires the creator of the key or a DocSpace admin. Other callers get 403.  The call cannot be undone, and a repeated call returns 404.  It always returns `true`.  To stop a key for a time, set `isActive` to false with `PUT api/2.0/keys/{keyId}`.  To get a new key, use `POST api/2.0/keys`.  If no key has this ID, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-api-key/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **keyId** | **java.util.UUID**| The ID of the key to delete, taken from the route. Read it from the `id` of an entry of  `GET api/2.0/keys` - it is not the secret and not the `keyPostfix`. | |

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
val webService = apiClient.createWebservice(ApiKeysApi::class.java)
val keyId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the key to delete, taken from the route. Read it from the `id` of an entry of  `GET api/2.0/keys` - it is not the secret and not the `keyPostfix`.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.deleteApiKey(keyId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAllPermissions"></a>
# **getAllPermissions**
> StringArrayWrapper getAllPermissions ()

Returns every scope that the `permissions` array of an API key accepts.  Use these values in `POST api/2.0/keys` and `PUT api/2.0/keys/{keyId}`.  Those calls accept no other value.  Any signed-in user can call it, except a guest. A guest gets 403.  The call is read-only.  The list is in alphabetical order and the same for every caller.  Besides the scopes of each area, it has `*:read`, `*:write`, and `*`.  The value `*` means a key without scope restrictions.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-permissions/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**StringArrayWrapper**](StringArrayWrapper.md)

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
val webService = apiClient.createWebservice(ApiKeysApi::class.java)

launch(Dispatchers.IO) {
    val result : StringArrayWrapper = webService.getAllPermissions()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getApiKey"></a>
# **getApiKey**
> ApiKeyResponseWrapper getApiKey ()

Returns the API key that authenticated this request.  So a key holder can read its scopes, expiry, and state without knowing its ID.  Send the key in the `Authorization` header as `Bearer sk-...`.  Any key can call it, whatever its scopes.  If the request uses a cookie or a user token, the call returns 400.  The call is read-only.  To read other keys, use `GET api/2.0/keys`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-api-key/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**ApiKeyResponseWrapper**](ApiKeyResponseWrapper.md)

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
val webService = apiClient.createWebservice(ApiKeysApi::class.java)

launch(Dispatchers.IO) {
    val result : ApiKeyResponseWrapper = webService.getApiKey()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getApiKeys"></a>
# **getApiKeys**
> ApiKeyResponseArrayWrapper getApiKeys ()

Returns the API keys that the caller can see.  A DocSpace admin gets every key of the portal. Other users get only the keys they created.  Any signed-in user can call it, except a guest. A guest gets 403.  The call is read-only.  The list includes expired and deactivated keys, so check `expiresAt` and `isActive`.  For a user, an empty list means they created no keys, not that the portal has none.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-api-keys/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**ApiKeyResponseArrayWrapper**](ApiKeyResponseArrayWrapper.md)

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
val webService = apiClient.createWebservice(ApiKeysApi::class.java)

launch(Dispatchers.IO) {
    val result : ApiKeyResponseArrayWrapper = webService.getApiKeys()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="updateApiKey"></a>
# **updateApiKey**
> BooleanWrapper updateApiKey (java.util.UUID keyId, UpdateApiKeyRequest updateApiKeyRequest)

Renames an API key, replaces its scopes, or turns it on or off. The secret stays the same.  Requires the creator of the key or a DocSpace admin. Other callers get 403.  While developer tools are limited to administrators, only a DocSpace admin can change a key.  The call changes data. You can repeat it with the same body.  It changes only the fields in the body.  A `permissions` list that contains `*` removes all scope restrictions.  With `isActive` set to false, the key stops authenticating requests but stays in the list.  The call returns `true` after a change.  For an expired key, it changes nothing and returns `false`.  To remove a key for good, use `DELETE api/2.0/keys/{keyId}`.  If no key has this ID, the call returns 404.  The call returns 400 if the name is empty, has only spaces, or is too long.  It also returns 400 if `permissions` is empty or has an unknown scope.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-api-key/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **keyId** | **java.util.UUID**| The ID of the key to update, taken from the route. Read it from the `id` of an entry of  `GET api/2.0/keys` - it is not the secret and not the `keyPostfix`. | |
| **updateApiKeyRequest** | [**UpdateApiKeyRequest**](UpdateApiKeyRequest.md)| The fields to change. Every field is optional and the ones that are left out keep their current values, so an  empty object changes nothing. | |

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
val webService = apiClient.createWebservice(ApiKeysApi::class.java)
val keyId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the key to update, taken from the route. Read it from the `id` of an entry of  `GET api/2.0/keys` - it is not the secret and not the `keyPostfix`.
val updateApiKeyRequest : UpdateApiKeyRequest =  // UpdateApiKeyRequest | The fields to change. Every field is optional and the ones that are left out keep their current values, so an  empty object changes nothing.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.updateApiKey(keyId, updateApiKeyRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

