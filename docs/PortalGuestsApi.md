# GuestsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getGuestSharingLink**](PortalGuestsApi.md#getGuestSharingLink) | **GET** api/2.0/people/guests/{userId}/share | Get a guest sharing link |



<a id="getGuestSharingLink"></a>
# **getGuestSharingLink**
> StringWrapper getGuestSharingLink (java.util.UUID userId)

Returns a link that lets another admin add a guest of the caller to their own guest list. Any signed-in user can  call it, except a guest. A guest gets 403. If the caller cannot see the account, the call also returns 403. If  the account is not a guest, the call returns 400. If no account has the ID, the call returns 404. The call is  read-only. It returns a short confirmation link. Give it to the room admin or DocSpace admin who should get the  guest. They accept it with `POST api/2.0/people/guests/share/approve`. The link has a token that expires, so  create it right before use.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-guest-sharing-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **java.util.UUID**| The ID of the guest to be handed over, taken from the route. The account has to exist, has to be a guest, and  has to be one the caller can see. | |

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
val webService = apiClient.createWebservice(GuestsApi::class.java)
val userId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the guest to be handed over, taken from the route. The account has to exist, has to be a guest, and  has to be one the caller can see.

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.getGuestSharingLink(userId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

