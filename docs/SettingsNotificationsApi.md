# NotificationsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getNotificationChannels**](SettingsNotificationsApi.md#getNotificationChannels) | **GET** api/2.0/settings/notification/channels | Get notification channels |
| [**getNotificationSettings**](SettingsNotificationsApi.md#getNotificationSettings) | **GET** api/2.0/settings/notification/{type} | Check notification availability |
| [**getRoomsNotificationSettings**](SettingsNotificationsApi.md#getRoomsNotificationSettings) | **GET** api/2.0/settings/notification/rooms | Get muted rooms |
| [**setNotificationSettings**](SettingsNotificationsApi.md#setNotificationSettings) | **POST** api/2.0/settings/notification | Set notification status |
| [**setRoomsNotificationStatus**](SettingsNotificationsApi.md#setRoomsNotificationStatus) | **POST** api/2.0/settings/notification/rooms | Mute or unmute a room |



<a id="getNotificationChannels"></a>
# **getNotificationChannels**
> NotificationChannelStatusWrapper getNotificationChannels ()

Returns the channels this installation can use to deliver notifications, each with `isEnabled`. The channel  names are `email.sender` for letters and `telegram.sender` for Telegram messages. The list describes the  installation and the portal, so every user gets the same answer. Any signed-in user can call it, including a  guest. The call is read-only. A channel appears only if the notification service configures a sender with that  name. An empty list means the configuration names no channel this build supports. The call always reports  `email.sender` as enabled when it is listed. It reports `telegram.sender` as enabled only while the portal  stores a Telegram bot name and token. To store them, use `POST api/2.0/settings/authservice`. An enabled  channel says nothing about the caller. To get Telegram messages, a user also connects their own Telegram  account. To get the link, use `GET api/2.0/settings/telegram/link`. To check the result, use  `GET api/2.0/settings/telegram/check`. To read which kinds of notification a user receives, use  `GET api/2.0/settings/notification/{type}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-notification-channels/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**NotificationChannelStatusWrapper**](NotificationChannelStatusWrapper.md)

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
val webService = apiClient.createWebservice(NotificationsApi::class.java)

launch(Dispatchers.IO) {
    val result : NotificationChannelStatusWrapper = webService.getNotificationChannels()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getNotificationSettings"></a>
# **getNotificationSettings**
> NotificationSettingsWrapper getNotificationSettings (NotificationType type)

Returns whether one kind of notification is turned on for the calling user. Set the kind in the route `type`.  Kinds 0 and 1 are the new-item badges and the room activity letters. Kinds 2 and 3 are the daily feed digest  and the tips letters. Any signed-in user can call it, including a guest. The call is read-only and reads only  the caller's own settings. Badges are on by default. Kinds 1, 2, and 3 are off until  `POST api/2.0/settings/notification` turns them on. The call returns 400 if `type` is not one of these kinds.  To list the muted rooms, use `GET api/2.0/settings/notification/rooms`. To list the delivery channels, use  `GET api/2.0/settings/notification/channels`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-notification-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **type** | [**NotificationType**](.md)| The kind of notification being asked about. A value outside the defined set fails the call rather than  falling back to a default. | [enum: 0, 1, 2, 3] |

### Return type

[**NotificationSettingsWrapper**](NotificationSettingsWrapper.md)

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
val webService = apiClient.createWebservice(NotificationsApi::class.java)
val type : NotificationType = 0 // NotificationType | The kind of notification being asked about. A value outside the defined set fails the call rather than  falling back to a default.

launch(Dispatchers.IO) {
    val result : NotificationSettingsWrapper = webService.getNotificationSettings(type)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomsNotificationSettings"></a>
# **getRoomsNotificationSettings**
> RoomsNotificationSettingsWrapper getRoomsNotificationSettings ()

Returns the IDs of the rooms the calling user has muted, as `disabledRooms`. Any signed-in user can call it,  including a guest. The call is read-only and reads only the caller's own list. An empty list means no room is  muted. The list is in the order the rooms were added, without paging. It holds the IDs as  `POST api/2.0/settings/notification/rooms` stored them. So it can hold numeric portal room IDs and string IDs  of third-party rooms. An ID stays in the list after its room is deleted. For a muted room, the portal leaves  its activity out of the hourly room digest and the daily feed. It also skips that room's immediate letters.  The Files responses hide its new-item counters. Muting a room changes nothing for its other members. To turn  whole kinds of notification on or off, use `POST api/2.0/settings/notification`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-notification-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**RoomsNotificationSettingsWrapper**](RoomsNotificationSettingsWrapper.md)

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
val webService = apiClient.createWebservice(NotificationsApi::class.java)

launch(Dispatchers.IO) {
    val result : RoomsNotificationSettingsWrapper = webService.getRoomsNotificationSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="setNotificationSettings"></a>
# **setNotificationSettings**
> NotificationSettingsWrapper setNotificationSettings (NotificationSettingsRequestDto notificationSettingsRequestDto)

Turns one kind of notification on or off for the calling user. Kinds 0 and 1 of `type` are the new-item badges  and the room activity letters. Kinds 2 and 3 are the daily feed digest and the tips letters. Any signed-in  user can call it, including a guest. It changes data only in the caller's own settings. You can repeat it  with the same body. With badges off, the Files responses show `new` as 0 and mark files as muted. With room  activity off, the hourly room digest and immediate room letters, such as mentions, stop. Turning off  kind 2 or 3 stops the daily digest or the tips letters. The call returns the request as sent, not the stored  state. If `type` is not one of these kinds, the call stores nothing but still returns it. So check the result  with `GET api/2.0/settings/notification/{type}`. The call returns 400 if the body cannot be read or has no  `type`. To mute a single room, use `POST api/2.0/settings/notification/rooms`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-notification-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **notificationSettingsRequestDto** | [**NotificationSettingsRequestDto**](NotificationSettingsRequestDto.md)|  | [optional] |

### Return type

[**NotificationSettingsWrapper**](NotificationSettingsWrapper.md)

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
val webService = apiClient.createWebservice(NotificationsApi::class.java)
val notificationSettingsRequestDto : NotificationSettingsRequestDto =  // NotificationSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : NotificationSettingsWrapper = webService.setNotificationSettings(notificationSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setRoomsNotificationStatus"></a>
# **setRoomsNotificationStatus**
> RoomsNotificationSettingsWrapper setRoomsNotificationStatus (RoomsNotificationsSettingsRequestDto roomsNotificationsSettingsRequestDto)

Mutes or unmutes one room for the calling user. Set `mute` to true to mute the room, or to false to unmute it.  Any signed-in user can call it, including a guest. It changes data only in the caller's own list. One call  changes one room. A repeated call with the same body changes nothing. Name the room in `roomsId`, as a numeric  portal room ID or a string ID of a third-party room. The call checks neither that the room exists nor that the  caller can access it. So it stores a mistyped ID as sent. For a muted room, the portal leaves its activity out  of the hourly room digest and the daily feed. It also skips that room's immediate letters. The Files responses  hide its new-item counters. They stop offering the `mute` action on rooms when badges, room activity, and the  daily feed are all off. This call still works then. It returns the whole updated list, like  `GET api/2.0/settings/notification/rooms`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-rooms-notification-status/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **roomsNotificationsSettingsRequestDto** | [**RoomsNotificationsSettingsRequestDto**](RoomsNotificationsSettingsRequestDto.md)|  | [optional] |

### Return type

[**RoomsNotificationSettingsWrapper**](RoomsNotificationSettingsWrapper.md)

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
val webService = apiClient.createWebservice(NotificationsApi::class.java)
val roomsNotificationsSettingsRequestDto : RoomsNotificationsSettingsRequestDto =  // RoomsNotificationsSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : RoomsNotificationSettingsWrapper = webService.setRoomsNotificationStatus(roomsNotificationsSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

