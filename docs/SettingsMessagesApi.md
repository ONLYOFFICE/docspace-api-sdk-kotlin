# MessagesApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**enableAdminMessageSettings**](SettingsMessagesApi.md#enableAdminMessageSettings) | **POST** api/2.0/settings/messagesettings | Enable or disable administrator messages |
| [**sendAdminMail**](SettingsMessagesApi.md#sendAdminMail) | **POST** api/2.0/settings/sendadmmail | Send a message to the administrator |
| [**sendJoinInviteMail**](SettingsMessagesApi.md#sendJoinInviteMail) | **POST** api/2.0/settings/sendjoininvite | Send an invitation email |



<a id="enableAdminMessageSettings"></a>
# **enableAdminMessageSettings**
> StringWrapper enableAdminMessageSettings (TurnOnAdminMessageSettingsRequestDto turnOnAdminMessageSettingsRequestDto)

Turns on or off the contact form of the sign-in page for visitors who cannot get into the portal. The form  sends their message to the DocSpace admins. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. Send `turnOn` as `true` to show the form, or `false` to hide  it. The change covers the whole portal and applies to the next sign-in page. The call changes data, and you  can repeat it with the same body. It returns a localized confirmation message, not the stored flag. To read  the flag without signing in, use `GET api/2.0/settings` and its `enableAdmMess` field. That field is also  `true` while the portal's payment has lapsed, even if the form is turned off here. The form sends messages  with `POST api/2.0/settings/sendadmmail`. This setting does not change the notifications that admins get as  portal members. To subscribe to those, use `POST api/2.0/settings/notification`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/enable-admin-message-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **turnOnAdminMessageSettingsRequestDto** | [**TurnOnAdminMessageSettingsRequestDto**](TurnOnAdminMessageSettingsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(MessagesApi::class.java)
val turnOnAdminMessageSettingsRequestDto : TurnOnAdminMessageSettingsRequestDto =  // TurnOnAdminMessageSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.enableAdminMessageSettings(turnOnAdminMessageSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="sendAdminMail"></a>
# **sendAdminMail**
> StringWrapper sendAdminMail (AdminMessageSettingsRequestDto adminMessageSettingsRequestDto)

Sends a message to the DocSpace admins from someone who cannot get into the portal. This is the contact form  of the sign-in page. First, turn the form on with `POST api/2.0/settings/messagesettings`. While the portal's  payment has lapsed, the form works without that. The `enableAdmMess` field of `GET api/2.0/settings` shows  whether the form works. If the form is off, the call returns 405. Anyone can call it without signing in. The  call returns 400 if `email` is not a valid address or `message` is empty without its markup.  If the caller is not signed in and the installation has a CAPTCHA, `recaptchaResponse` must carry a solved  challenge. If it is missing or not accepted, the call returns 403. The call queues the letter to the admins  subscribed to admin notifications. So a success means that the portal accepted the message, not that anyone  read it. It returns a localized confirmation message. Do not repeat it, since each call sends another letter.  The portal limits attempts per network address. More attempts return 429.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-admin-mail/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **adminMessageSettingsRequestDto** | [**AdminMessageSettingsRequestDto**](AdminMessageSettingsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(MessagesApi::class.java)
val adminMessageSettingsRequestDto : AdminMessageSettingsRequestDto =  // AdminMessageSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.sendAdminMail(adminMessageSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="sendJoinInviteMail"></a>
# **sendJoinInviteMail**
> StringWrapper sendJoinInviteMail (AdminMessageBaseSettingsRequestDto adminMessageBaseSettingsRequestDto)

Sends an email with a join link to the address in the request. This is the self-registration behind the  register link of the sign-in page. First, the portal needs a trusted-domain policy, which  `POST api/2.0/settings/maildomainsettings` saves. Without one, the call returns 405 to every caller. The  `enabledJoin` field of `GET api/2.0/settings` shows whether the portal has such a policy. Anyone can call it  without signing in. The call returns 400 if `email` is not a valid ASCII address or already belongs to a  member. It also returns 400 if the address is outside the trusted domains of the policy. The invitee becomes a  member only after following the link. The trusted-domain settings make the new member a user or a room admin.  When the portal's paid places are taken, the new member is always a user. If the installation limits  invitations, each sent email spends one of `invitationLimit`. A success returns a localized confirmation  message. Do not repeat the call. Each call sends another email. After 11 calls from one network address, each  less than 2 minutes after the one before, the call returns 429.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-join-invite-mail/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **adminMessageBaseSettingsRequestDto** | [**AdminMessageBaseSettingsRequestDto**](AdminMessageBaseSettingsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(MessagesApi::class.java)
val adminMessageBaseSettingsRequestDto : AdminMessageBaseSettingsRequestDto =  // AdminMessageBaseSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.sendJoinInviteMail(adminMessageBaseSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

