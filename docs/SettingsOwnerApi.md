# OwnerApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**sendOwnerChangeInstructions**](SettingsOwnerApi.md#sendOwnerChangeInstructions) | **POST** api/2.0/settings/owner | Start the portal owner change |
| [**updatePortalOwner**](SettingsOwnerApi.md#updatePortalOwner) | **PUT** api/2.0/settings/owner | Confirm the portal owner change |



<a id="sendOwnerChangeInstructions"></a>
# **sendOwnerChangeInstructions**
> OwnerChangeInstructionsWrapper sendOwnerChangeInstructions (OwnerIdSettingsRequestDto ownerIdSettingsRequestDto)

Starts moving the portal to another owner. The portal sends a confirmation letter to the portal owner's email  address. Ownership moves only after `PUT api/2.0/settings/owner` with the link from this letter. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. A DocSpace  admin who is not the portal owner gets 200 with `status` 0 and a refusal text. The call also returns `status` 0  for an unknown or inactive new owner. So read `status`, not the HTTP code. On success, `status` is 1. The  `message` then shows the owner's address as an HTML `mailto:` link. Do not repeat the call. Each successful call  sends a new letter with a new link. Earlier links keep working until ownership moves. A link works for seven days  by default. The call returns 400 if `ownerId` is missing or the owner's email address is not confirmed. To check  the address, read `activationStatus` from `GET api/2.0/people/@self`. It also returns 403 if the new owner is a  guest. To change a user type instead, use `PUT api/2.0/people/type/{type}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-owner-change-instructions/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerIdSettingsRequestDto** | [**OwnerIdSettingsRequestDto**](OwnerIdSettingsRequestDto.md)|  | [optional] |

### Return type

[**OwnerChangeInstructionsWrapper**](OwnerChangeInstructionsWrapper.md)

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
val webService = apiClient.createWebservice(OwnerApi::class.java)
val ownerIdSettingsRequestDto : OwnerIdSettingsRequestDto =  // OwnerIdSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : OwnerChangeInstructionsWrapper = webService.sendOwnerChangeInstructions(ownerIdSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updatePortalOwner"></a>
# **updatePortalOwner**
> void updatePortalOwner (OwnerIdSettingsRequestDto ownerIdSettingsRequestDto)

Completes the portal owner change that `POST api/2.0/settings/owner` started. The user in `ownerId` becomes the  portal owner. Sign the request with the confirmation link from that letter, not with a session. A signed-in  caller without this link gets 403, even the portal owner. A caller with neither a session nor this link gets  401. Pass the link's `type`, `key`, `uid`, and `encemail` parameters in the `confirm` header. An invalid or  expired link returns 401. A link expires after seven days by default. It also becomes invalid when its address  no longer belongs to the portal owner. A deleted or disabled `uid` account has the same effect. To check that  the link still works, use `POST api/2.0/authentication/confirm`. The call changes data, and a repeated call with  the same link returns 401. If the new owner is not a DocSpace admin yet, the call makes them one first. The  previous owner keeps their account and role but loses the owner's rights. The call returns no body. To read the  new `ownerId`, use `GET api/2.0/settings` as a signed-in user. After this call, a new transfer needs the new  owner. If no user has the ID in `ownerId`, the call returns 404. If the new owner is a guest or not active, the  call returns 403. It also returns 403 if the `encemail` of the link does not name the portal owner. If  promoting the new owner needs a paid seat that the portal lacks, the call returns 402. It also returns 402 in  that case if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. Then ownership does  not move. Without `ownerId`, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-portal-owner/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerIdSettingsRequestDto** | [**OwnerIdSettingsRequestDto**](OwnerIdSettingsRequestDto.md)|  | [optional] |

### Return type

null (empty response body)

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
val webService = apiClient.createWebservice(OwnerApi::class.java)
val ownerIdSettingsRequestDto : OwnerIdSettingsRequestDto =  // OwnerIdSettingsRequestDto | 

launch(Dispatchers.IO) {
    webService.updatePortalOwner(ownerIdSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

