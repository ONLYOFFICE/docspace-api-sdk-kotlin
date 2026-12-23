# ThirdPartyApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getThirdPartyCode**](ThirdPartyApi.md#getThirdPartyCode) | **GET** api/2.0/thirdparty/{provider} | Get provider consent URL |



<a id="getThirdPartyCode"></a>
# **getThirdPartyCode**
> StringWrapper getThirdPartyCode (LoginProvider provider)

Returns the OAuth 2.0 consent URL of an external provider as a string. The user opens it in a browser to give  the portal access to their account. First, save the client ID, secret, and redirect URI of the provider with  `POST api/2.0/settings/authservice`. Without them, the URL has no `client_id`, and the provider refuses it.  Any signed-in user can call it. The call is read-only. The URL also asks for the scopes the portal needs, such  as Drive with offline access for Google. Its `state` points to the `thirdparty/{provider}/code` page of the  portal. There, the provider returns the code, or an error if the user declines. Only Google, Dropbox,  DocuSign, Box, OneDrive, WordPress, and GitHub produce a URL. The installation must register each of them. For any  other provider, the call returns 200 with no URL. If the provider is not a valid value, the call returns 400.  With `desktop=true` in the query, the call copies the query string into `state` for the callback. This call  does not exchange the code. To connect a storage account, pass the code as `token` to `POST api/2.0/files/thirdparty`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-third-party-code/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **provider** | [**LoginProvider**](.md)| The provider whose consent screen is wanted. Only Google, Dropbox, Docusign, Box, OneDrive, Wordpress and  Github produce a URL; any other provider is answered with 200 and no URL rather than an error. The provider  credentials have to be saved with `POST api/2.0/settings/authservice` first, or the URL comes back without a  client identifier and the provider refuses it. | [enum: 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14] |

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
val webService = apiClient.createWebservice(ThirdPartyApi::class.java)
val provider : LoginProvider =  // LoginProvider | The provider whose consent screen is wanted. Only Google, Dropbox, Docusign, Box, OneDrive, Wordpress and  Github produce a URL; any other provider is answered with 200 and no URL rather than an error. The provider  credentials have to be saved with `POST api/2.0/settings/authservice` first, or the URL comes back without a  client identifier and the provider refuses it.

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.getThirdPartyCode(provider)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

