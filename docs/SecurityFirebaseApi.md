# FirebaseApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**docRegisterPusnNotificationDevice**](SecurityFirebaseApi.md#docRegisterPusnNotificationDevice) | **POST** api/2.0/settings/push/docregisterdevice | Register a push device |
| [**subscribeDocumentsPushNotification**](SecurityFirebaseApi.md#subscribeDocumentsPushNotification) | **PUT** api/2.0/settings/push/docsubscribe | Set push subscription |



<a id="docRegisterPusnNotificationDevice"></a>
# **docRegisterPusnNotificationDevice**
> FirebaseDeviceWrapper docRegisterPusnNotificationDevice (FirebaseRequestDto firebaseRequestDto)

Registers a mobile device of the calling user for push notifications of the Documents app. First get the  device's Firebase token on the device. The call stores the token with the initial `isSubscribed` state. Any  signed-in user can call it, including a guest. Each registration belongs to the caller and the current portal.  The call changes data, and you can repeat it with the same body. If the token is already registered, the call  returns the stored registration unchanged. It then ignores `isSubscribed`. To turn an existing registration on  or off, use `PUT api/2.0/settings/push/docsubscribe`. In the response, `application` is always `doc`. Only a  subscribed device gets room activity messages, such as an invitation to a room or a new document. The  installation also needs Firebase credentials to send them. If `firebaseDeviceToken` is longer than 255  characters, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/doc-register-pusn-notification-device/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **firebaseRequestDto** | [**FirebaseRequestDto**](FirebaseRequestDto.md)|  | [optional] |

### Return type

[**FirebaseDeviceWrapper**](FirebaseDeviceWrapper.md)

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
val webService = apiClient.createWebservice(FirebaseApi::class.java)
val firebaseRequestDto : FirebaseRequestDto =  // FirebaseRequestDto | 

launch(Dispatchers.IO) {
    val result : FirebaseDeviceWrapper = webService.docRegisterPusnNotificationDevice(firebaseRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="subscribeDocumentsPushNotification"></a>
# **subscribeDocumentsPushNotification**
> FirebaseDeviceWrapper subscribeDocumentsPushNotification (FirebaseRequestDto firebaseRequestDto)

Changes the push subscription of one registered device of the calling user in the Documents app. Send the  device's Firebase token with `isSubscribed` true to turn notifications on, or false to turn them off. First  register the device with `POST api/2.0/settings/push/docregisterdevice`. Any signed-in user can call it,  including a guest. The call matches only registrations of the caller on the current portal. It changes only  the subscription state, never the token. The call changes data, and you can repeat it with the same body. It  returns the updated registration. An empty response means that no registration of the caller has this token.  Then nothing changes, so register the device and call again. A device that is turned off keeps its token but  gets no messages. Other devices of the same account do not change. The kinds of notification an account gets  are a separate setting, returned by `GET api/2.0/settings/notification/{type}`. If the request body cannot be  read, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/subscribe-documents-push-notification/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **firebaseRequestDto** | [**FirebaseRequestDto**](FirebaseRequestDto.md)|  | [optional] |

### Return type

[**FirebaseDeviceWrapper**](FirebaseDeviceWrapper.md)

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
val webService = apiClient.createWebservice(FirebaseApi::class.java)
val firebaseRequestDto : FirebaseRequestDto =  // FirebaseRequestDto | 

launch(Dispatchers.IO) {
    val result : FirebaseDeviceWrapper = webService.subscribeDocumentsPushNotification(firebaseRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

