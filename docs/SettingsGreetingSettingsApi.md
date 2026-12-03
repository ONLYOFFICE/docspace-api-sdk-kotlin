# GreetingSettingsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getGreetingSettings**](SettingsGreetingSettingsApi.md#getGreetingSettings) | **GET** api/2.0/settings/greetingsettings | Get greeting settings |
| [**getIsDefaultGreetingSettings**](SettingsGreetingSettingsApi.md#getIsDefaultGreetingSettings) | **GET** api/2.0/settings/greetingsettings/isdefault | Check the default greeting settings |
| [**restoreGreetingSettings**](SettingsGreetingSettingsApi.md#restoreGreetingSettings) | **POST** api/2.0/settings/greetingsettings/restore | Restore the greeting settings |
| [**saveGreetingSettings**](SettingsGreetingSettingsApi.md#saveGreetingSettings) | **POST** api/2.0/settings/greetingsettings | Save the greeting settings |



<a id="getGreetingSettings"></a>
# **getGreetingSettings**
> StringWrapper getGreetingSettings ()

Returns the greeting title of the current portal as a plain string. The portal shows it as the welcome heading  on the sign-in page and keeps it as the portal name. Any signed-in user can call it, including a guest. The  call is read-only. The answer is never empty. If the portal has no title, the call returns the built-in  default caption in the language of the caller. So the answer cannot tell a saved title from the  default one. To check that, use `GET api/2.0/settings/greetingsettings/isdefault`. The `greetingSettings`  field of `GET api/2.0/settings` has the same string. The title is not the portal address or the white-label  logo text. To read the logo text, use `GET api/2.0/settings/whitelabel/logotext`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-greeting-settings/).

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
val webService = apiClient.createWebservice(GreetingSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.getGreetingSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getIsDefaultGreetingSettings"></a>
# **getIsDefaultGreetingSettings**
> BooleanWrapper getIsDefaultGreetingSettings ()

Returns whether the current portal shows the built-in greeting caption instead of a title of its own. Any  signed-in user can call it, including a guest. The call is read-only. It returns `true` while the portal  stores no title, and `false` after a non-empty title is saved. The portal stores no title after an empty  `title` is saved. It also stores none after `POST api/2.0/settings/greetingsettings/restore` if the  installation configures no portal name. For a missing title, `GET api/2.0/settings/greetingsettings` returns  the default caption. So only this call tells the default greeting from a custom title with the same words.  The answer covers only the greeting title. To check the white-label logos and logo text, use  `GET api/2.0/settings/whitelabel/logos/isdefault` and `GET api/2.0/settings/whitelabel/logotext/isdefault`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-greeting-settings/).

### Parameters
This endpoint does not need any parameter.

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
val webService = apiClient.createWebservice(GreetingSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.getIsDefaultGreetingSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="restoreGreetingSettings"></a>
# **restoreGreetingSettings**
> StringWrapper restoreGreetingSettings ()

Resets the greeting title of the current portal to the portal name configured for the installation. If the  installation configures no name, the stored title becomes empty. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and the change  applies immediately to every user of the portal. You can repeat it, and a second call changes nothing. It  returns the title in force after the reset. For an empty title, it returns the localized default caption.  Then `GET api/2.0/settings/greetingsettings/isdefault` returns `true`. The call does not reset the portal  logos or the white-label logo text. To reset them, use `PUT api/2.0/settings/whitelabel/logos/restore` and  `PUT api/2.0/settings/whitelabel/logotext/restore`. To set a custom title, use  `POST api/2.0/settings/greetingsettings`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-greeting-settings/).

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
val webService = apiClient.createWebservice(GreetingSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.restoreGreetingSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="saveGreetingSettings"></a>
# **saveGreetingSettings**
> StringWrapper saveGreetingSettings (GreetingSettingsRequestDto greetingSettingsRequestDto)

Replaces the greeting title of the current portal with `title` and stores it as the portal name. An empty  `title` clears the title. Then the portal shows the built-in default caption, and  `GET api/2.0/settings/greetingsettings/isdefault` returns `true`. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and the new  title applies immediately to every user of the portal. You can repeat it with the same body. On a free or  trial cloud plan, the call checks the title against the character rule of the installation. A paid cloud plan  and a server installation skip this check. The call returns a localized confirmation message, not the stored  title. To read the title, use `GET api/2.0/settings/greetingsettings`. The call returns 400 if `title` is  missing, too long, or breaks the character rule.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-greeting-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **greetingSettingsRequestDto** | [**GreetingSettingsRequestDto**](GreetingSettingsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(GreetingSettingsApi::class.java)
val greetingSettingsRequestDto : GreetingSettingsRequestDto =  // GreetingSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.saveGreetingSettings(greetingSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

