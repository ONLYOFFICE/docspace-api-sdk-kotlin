# OAuth2Api

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**generateJwtToken**](SecurityOAuth2Api.md#generateJwtToken) | **GET** api/2.0/security/oauth2/token | Generate JWT token |



<a id="generateJwtToken"></a>
# **generateJwtToken**
> StringWrapper generateJwtToken ()

Issues a JWT that identifies the caller to the identity service. That service stores the OAuth2 apps of the  installation. Any signed-in user can call it, including a guest. The token always describes the caller, never  another user. The installation signs it with its own key, and it expires after five minutes. The token  carries the user ID, name, and email, and the portal ID and address. It also says if the caller is a DocSpace  admin or a guest. Last, it says if the developer tools setting opens OAuth2 apps to all users. Send the token  to the identity service in the `x-signature` header. This API does not accept it instead of the token of  `POST api/2.0/authentication`. The call is read-only and returns the token as a plain string. Request a new  token before each exchange instead of storing it.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/generate-jwt-token/).

### Parameters
This endpoint does not need any parameter.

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
val webService = apiClient.createWebservice(OAuth2Api::class.java)

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.generateJwtToken()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

