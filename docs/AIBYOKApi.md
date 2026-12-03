# AIBYOKApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**aiByokKeysDelete**](AIBYOKApi.md#aiByokKeysDelete) | **DELETE** api/2.0/ai/byok/{id} | Delete a BYOK key |
| [**aiByokKeysList**](AIBYOKApi.md#aiByokKeysList) | **GET** api/2.0/ai/byok | List BYOK keys |
| [**aiByokKeysSet**](AIBYOKApi.md#aiByokKeysSet) | **PUT** api/2.0/ai/byok/{id} | Set a BYOK key |
| [**aiByokProviders**](AIBYOKApi.md#aiByokProviders) | **GET** api/2.0/ai/byok/providers | List BYOK providers |



<a id="aiByokKeysDelete"></a>
# **aiByokKeysDelete**
> AiSuccessResponse aiByokKeysDelete (kotlin.String id)



For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-delete/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**|  | |

### Return type

[**AiSuccessResponse**](AiSuccessResponse.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIBYOKApi::class.java)
val id : kotlin.String = id_example // kotlin.String | 

launch(Dispatchers.IO) {
    val result : AiSuccessResponse = webService.aiByokKeysDelete(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="aiByokKeysList"></a>
# **aiByokKeysList**
> kotlin.collections.List&lt;AiByokKey&gt; aiByokKeysList ()



For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-list/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**kotlin.collections.List&lt;AiByokKey&gt;**](AiByokKey.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIBYOKApi::class.java)

launch(Dispatchers.IO) {
    val result : kotlin.collections.List<AiByokKey> = webService.aiByokKeysList()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="aiByokKeysSet"></a>
# **aiByokKeysSet**
> AiByokKey aiByokKeysSet (kotlin.String id, AiByokKeyInput aiByokKeyInput)



For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-set/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**|  | |
| **aiByokKeyInput** | [**AiByokKeyInput**](AiByokKeyInput.md)|  | |

### Return type

[**AiByokKey**](AiByokKey.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIBYOKApi::class.java)
val id : kotlin.String = id_example // kotlin.String | 
val aiByokKeyInput : AiByokKeyInput =  // AiByokKeyInput | 

launch(Dispatchers.IO) {
    val result : AiByokKey = webService.aiByokKeysSet(id, aiByokKeyInput)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiByokProviders"></a>
# **aiByokProviders**
> kotlin.collections.List&lt;AiByokProvider&gt; aiByokProviders ()



For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-providers/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**kotlin.collections.List&lt;AiByokProvider&gt;**](AiByokProvider.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIBYOKApi::class.java)

launch(Dispatchers.IO) {
    val result : kotlin.collections.List<AiByokProvider> = webService.aiByokProviders()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

