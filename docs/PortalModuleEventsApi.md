# ModuleEventsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**sendModuleEvent**](PortalModuleEventsApi.md#sendModuleEvent) | **POST** api/2.0/portal/moduleevents | Send a module event |



<a id="sendModuleEvent"></a>
# **sendModuleEvent**
> void sendModuleEvent (kotlin.String xModuleKey, SendModuleEventRequest sendModuleEventRequest)

Sends one event from an integration module to the open DocSpace pages of the request host's portal. Set  exactly one addressee, `user` or `room`. With `user`, only that portal user's open sessions receive it. With  `room`, everyone in the portal subscribed to `plugin-{module}-{room}` receives it. Browsers receive the  socket event `plugin:{module}:{event}` with `{ message }`. The key, not the body, sets `{module}`. Anyone  can call it without signing in, with the module key in the `X-Module-Key` header. A missing or unknown key  returns 401. The installation administrator issues each key for a list of portals. A key not allowed for  this portal returns 403. The call only queues the event for delivery and stores nothing. A user with no open  session never sees the event. Each repeated call delivers the event again. If the portal's payment has  lapsed, the call returns 402. If `user` names no active user of this portal, the call returns 404. The call  returns 400 for a missing body, an invalid event or room name, or not exactly one addressee. A body over  64 KB returns 413.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-module-event/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **xModuleKey** | **kotlin.String**| The secret key the installation administrator issued to the module. It is not a user or portal credential:  the module the event belongs to is the one this key is configured for, so the key is the module's identity. | [optional] |
| **sendModuleEventRequest** | [**SendModuleEventRequest**](SendModuleEventRequest.md)| The event to deliver. | [optional] |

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
val webService = apiClient.createWebservice(ModuleEventsApi::class.java)
val xModuleKey : kotlin.String = mk_Q2hhdE1vZHVsZUtleTIwMjYtMTAtMjM // kotlin.String | The secret key the installation administrator issued to the module. It is not a user or portal credential:  the module the event belongs to is the one this key is configured for, so the key is the module's identity.
val sendModuleEventRequest : SendModuleEventRequest =  // SendModuleEventRequest | The event to deliver.

launch(Dispatchers.IO) {
    webService.sendModuleEvent(xModuleKey, sendModuleEventRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

