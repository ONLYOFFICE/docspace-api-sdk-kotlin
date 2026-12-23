# CommonSettingsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**closeAdminHelper**](SettingsCommonSettingsApi.md#closeAdminHelper) | **PUT** api/2.0/settings/closeadminhelper | Close the admin helper |
| [**completeWizard**](SettingsCommonSettingsApi.md#completeWizard) | **PUT** api/2.0/settings/wizard/complete | Complete the Wizard settings |
| [**configureDeepLink**](SettingsCommonSettingsApi.md#configureDeepLink) | **POST** api/2.0/settings/deeplink | Configure the deep link settings |
| [**deletePortalColorTheme**](SettingsCommonSettingsApi.md#deletePortalColorTheme) | **DELETE** api/2.0/settings/colortheme | Delete a color theme |
| [**getDeepLinkSettings**](SettingsCommonSettingsApi.md#getDeepLinkSettings) | **GET** api/2.0/settings/deeplink | Get the deep link settings |
| [**getPaymentSettings**](SettingsCommonSettingsApi.md#getPaymentSettings) | **GET** api/2.0/settings/payment | Get the payment settings |
| [**getPortalColorTheme**](SettingsCommonSettingsApi.md#getPortalColorTheme) | **GET** api/2.0/settings/colortheme | Get a color theme |
| [**getPortalHostname**](SettingsCommonSettingsApi.md#getPortalHostname) | **GET** api/2.0/settings/machine | Get the portal hostname |
| [**getPortalLogo**](SettingsCommonSettingsApi.md#getPortalLogo) | **GET** api/2.0/settings/logo | Get a portal logo |
| [**getPortalSettings**](SettingsCommonSettingsApi.md#getPortalSettings) | **GET** api/2.0/settings | Get the portal settings |
| [**getSocketSettings**](SettingsCommonSettingsApi.md#getSocketSettings) | **GET** api/2.0/settings/socket | Get the socket settings |
| [**getSupportedCultures**](SettingsCommonSettingsApi.md#getSupportedCultures) | **GET** api/2.0/settings/cultures | Get supported languages |
| [**getTenantAiAccessSettings**](SettingsCommonSettingsApi.md#getTenantAiAccessSettings) | **GET** api/2.0/settings/ai-access | Get the AI access settings |
| [**getTenantUserInvitationSettings**](SettingsCommonSettingsApi.md#getTenantUserInvitationSettings) | **GET** api/2.0/settings/invitationsettings | Get the user invitation settings |
| [**getTimeZones**](SettingsCommonSettingsApi.md#getTimeZones) | **GET** api/2.0/settings/timezones | Get time zones |
| [**saveDefaultFolder**](SettingsCommonSettingsApi.md#saveDefaultFolder) | **PUT** api/2.0/settings/defaultfolder | Set the default folder |
| [**saveDnsSettings**](SettingsCommonSettingsApi.md#saveDnsSettings) | **PUT** api/2.0/settings/dns | Save the DNS settings |
| [**saveMailDomainSettings**](SettingsCommonSettingsApi.md#saveMailDomainSettings) | **POST** api/2.0/settings/maildomainsettings | Save the mail domain settings |
| [**savePortalColorTheme**](SettingsCommonSettingsApi.md#savePortalColorTheme) | **PUT** api/2.0/settings/colortheme | Save a color theme |
| [**setTenantAiAccessSettings**](SettingsCommonSettingsApi.md#setTenantAiAccessSettings) | **POST** api/2.0/settings/ai-access | Set the AI access settings |
| [**updateEmailActivationSettings**](SettingsCommonSettingsApi.md#updateEmailActivationSettings) | **PUT** api/2.0/settings/emailactivation | Update the email activation settings |
| [**updateInvitationSettings**](SettingsCommonSettingsApi.md#updateInvitationSettings) | **PUT** api/2.0/settings/invitationsettings | Update the user invitation settings |



<a id="closeAdminHelper"></a>
# **closeAdminHelper**
> void closeAdminHelper ()

Hides the admin helper tip for the calling account. It does not hide the tip for other admins. Requires a  DocSpace admin on a Standalone installation outside custom mode. In other cases, the call returns 415. The  call changes data, and you can repeat it. It returns no data.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/close-admin-helper/).

### Parameters
This endpoint does not need any parameter.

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    webService.closeAdminHelper()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="completeWizard"></a>
# **completeWizard**
> WizardSettingsWrapper completeWizard (WizardRequestDto wizardRequestDto)

Completes the first setup of the portal. It sets the email and password of the portal owner, the language, and  the time zone. It also applies the license if the installation needs one. An Enterprise installation may have no  license file while its editing service runs a trial. Then the call puts the portal's trial in force instead.  That trial ends by the day the editing service's trial ends. The license then counts as accepted. If the  portal's own trial already ended, a license file is still required. A license file activated later replaces the  trial.  If the editing service does not answer at that moment, the portal keeps its own trial and its end. Then a  license file is still required if that trial is not in force or already ended. It is also required if the  editing service last said it has no trial, or that its trial ended. Without a required file, the call returns 400  and does not complete the wizard. Sign the request with the confirmation token of the setup wizard, whose account  also needs the EditPortalSettings permission. Other callers get 403. Take the token from `wizardToken` of  `GET api/2.0/settings` before setup is complete. The call changes data. A repeated call returns 409. If the  email changes, the owner must confirm the new address. It returns the wizard settings with `completed` set. The  call returns 400 if `email` or `passwordHash` is missing, or the email is malformed. It also returns 400 if the  new password is the owner's current password. A license that is invalid or starts later also returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/complete-wizard/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **wizardRequestDto** | [**WizardRequestDto**](WizardRequestDto.md)|  | [optional] |

### Return type

[**WizardSettingsWrapper**](WizardSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val wizardRequestDto : WizardRequestDto =  // WizardRequestDto | 

launch(Dispatchers.IO) {
    val result : WizardSettingsWrapper = webService.completeWizard(wizardRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="configureDeepLink"></a>
# **configureDeepLink**
> TenantDeepLinkSettingsWrapper configureDeepLink (DeepLinkConfigurationRequestDto deepLinkConfigurationRequestDto)

Sets how mobile devices open portal links: in the browser, in the app, or by asking the user. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. You can repeat it with the same body. It returns the saved settings. To read them without  signing in, use `GET api/2.0/settings/deeplink`. Without `deepLinkSettings` or with an undefined mode, the  call returns 400 and saves nothing.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/configure-deep-link/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **deepLinkConfigurationRequestDto** | [**DeepLinkConfigurationRequestDto**](DeepLinkConfigurationRequestDto.md)|  | [optional] |

### Return type

[**TenantDeepLinkSettingsWrapper**](TenantDeepLinkSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val deepLinkConfigurationRequestDto : DeepLinkConfigurationRequestDto =  // DeepLinkConfigurationRequestDto | 

launch(Dispatchers.IO) {
    val result : TenantDeepLinkSettingsWrapper = webService.configureDeepLink(deepLinkConfigurationRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deletePortalColorTheme"></a>
# **deletePortalColorTheme**
> CustomColorThemesSettingsWrapper deletePortalColorTheme (kotlin.Int id)

Deletes a custom color theme of the portal by its ID. Requires the EditPortalSettings permission, which the  portal owner and DocSpace admins have. Other callers get 403. The call changes data, and you can repeat it.  For the ID of a built-in or a deleted theme, it changes nothing and returns no error. If the deleted theme was  selected, the portal selects the theme with the lowest remaining ID. It returns all remaining themes and the  selected one.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-portal-color-theme/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The theme to remove, by theme ID. An ID belonging to a built-in theme leaves the list untouched, and so does  one that is already gone - neither is reported as an error. Removing the theme currently in use moves the  portal to the remaining theme with the lowest ID. | |

### Return type

[**CustomColorThemesSettingsWrapper**](CustomColorThemesSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The theme to remove, by theme ID. An ID belonging to a built-in theme leaves the list untouched, and so does  one that is already gone - neither is reported as an error. Removing the theme currently in use moves the  portal to the remaining theme with the lowest ID.

launch(Dispatchers.IO) {
    val result : CustomColorThemesSettingsWrapper = webService.deletePortalColorTheme(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getDeepLinkSettings"></a>
# **getDeepLinkSettings**
> TenantDeepLinkSettingsWrapper getDeepLinkSettings ()

Returns how mobile devices open portal links: in the browser, in the app, or by asking the user. Anyone can  call it without signing in. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified`  value of the last answer. If nothing changed, it returns 304 with an empty body. To change the mode, use  `POST api/2.0/settings/deeplink`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-deep-link-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**TenantDeepLinkSettingsWrapper**](TenantDeepLinkSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : TenantDeepLinkSettingsWrapper = webService.getDeepLinkSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getPaymentSettings"></a>
# **getPaymentSettings**
> PaymentSettingsWrapper getPaymentSettings ()

Returns the payment settings of the portal: sales email, purchase URL, license state, and purchase limit.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. It works even when the portal is unpaid, so the caller can find the link to pay.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-payment-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**PaymentSettingsWrapper**](PaymentSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : PaymentSettingsWrapper = webService.getPaymentSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getPortalColorTheme"></a>
# **getPortalColorTheme**
> CustomColorThemesSettingsWrapper getPortalColorTheme ()

Returns the color themes of the portal, the selected theme, and the limit on their number. Anyone can call it  without signing in, even when the portal is unpaid, suspended, or blocked. The call is read-only. It supports  `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns 304 with  an empty body.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-color-theme/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**CustomColorThemesSettingsWrapper**](CustomColorThemesSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : CustomColorThemesSettingsWrapper = webService.getPortalColorTheme()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getPortalHostname"></a>
# **getPortalHostname**
> StringWrapper getPortalHostname ()

Returns the host name of the current request, as its `Host` header states it. Sign the request with the  confirmation token of the setup wizard. A signed-in user without the token gets 403, even a DocSpace admin. An  invalid or expired token returns 401. Take the token from `wizardToken` of `GET api/2.0/settings` before setup  is complete. The call is read-only. The value is the name that the caller connected to, such as the public  name of a proxy. It can differ from the alias or the custom domain of the portal.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-hostname/).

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.getPortalHostname()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getPortalLogo"></a>
# **getPortalLogo**
> StringWrapper getPortalLogo ()

Returns the absolute URL of the current logo of the portal. If the portal has no custom logo, the URL points  to the default DocSpace logo. Any signed-in user can call it, including a guest. The call is read-only. It  supports `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns  304 with an empty body.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-logo/).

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.getPortalLogo()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getPortalSettings"></a>
# **getPortalSettings**
> SettingsWrapper getPortalSettings (kotlin.Boolean withpassword)

Returns the general portal settings: culture, branding, feature flags, and installation type. Anyone can call  it without signing in, even when the portal is unpaid, suspended, or blocked. The call is read-only. The  fields depend on the caller. An anonymous caller gets only public fields, such as culture, branding, and setup  and join hints. A signed-in caller also gets the owner ID, time zone, invitation limit, and feature flags. A  DocSpace admin also gets the low wallet balance flag. Password hashing parameters come back to an anonymous  caller, or if `withPassword` is true. Use them to hash a password for the sign-in operations.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **withpassword** | **kotlin.Boolean**| Whether the answer also carries the salt, iteration count and hash size a client needs to hash a password  before sending it to the authentication operations. They are included for an anonymous caller anyway; for a  signed-in one they are left out unless this is set. | [optional] |

### Return type

[**SettingsWrapper**](SettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val withpassword : kotlin.Boolean = true // kotlin.Boolean | Whether the answer also carries the salt, iteration count and hash size a client needs to hash a password  before sending it to the authentication operations. They are included for an anonymous caller anyway; for a  signed-in one they are left out unless this is set.

launch(Dispatchers.IO) {
    val result : SettingsWrapper = webService.getPortalSettings(withpassword)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSocketSettings"></a>
# **getSocketSettings**
> SocketSettingsWrapper getSocketSettings ()

Returns the base URL of the real-time notification hub of the portal. Apps connect to it to get live updates.  Any signed-in user can call it, including a guest. The call is read-only. The value comes from the server  configuration, and no API operation changes it. An empty `url` means that the portal has no hub, so do not  connect.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-socket-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**SocketSettingsWrapper**](SocketSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : SocketSettingsWrapper = webService.getSocketSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSupportedCultures"></a>
# **getSupportedCultures**
> StringArrayWrapper getSupportedCultures ()

Returns the codes of the languages that the installation supports, such as `en-US`. Anyone can call it without  signing in, even when the portal is unpaid. The call is read-only. It returns the whole list without paging.  It supports `If-None-Match` with the `ETag` of the last answer. If the list did not change, it returns 304  with an empty body.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-supported-cultures/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**StringArrayWrapper**](StringArrayWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : StringArrayWrapper = webService.getSupportedCultures()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getTenantAiAccessSettings"></a>
# **getTenantAiAccessSettings**
> TenantAiAccessSettingsWrapper getTenantAiAccessSettings ()

Returns whether AI features are turned on for the portal: chat, agents, and vectorization. They are on by  default. Any signed-in user can call it, including a guest. The call is read-only. If AI is turned off, all AI  operations and folders are unavailable to every user.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-ai-access-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**TenantAiAccessSettingsWrapper**](TenantAiAccessSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : TenantAiAccessSettingsWrapper = webService.getTenantAiAccessSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getTenantUserInvitationSettings"></a>
# **getTenantUserInvitationSettings**
> TenantUserInvitationSettingsWrapper getTenantUserInvitationSettings ()

Returns whether the portal allows invitations of new members and of guests. Anyone can call it without signing  in. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified` value of the last answer.  If nothing changed, it returns 304 with an empty body.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-user-invitation-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**TenantUserInvitationSettingsWrapper**](TenantUserInvitationSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : TenantUserInvitationSettingsWrapper = webService.getTenantUserInvitationSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getTimeZones"></a>
# **getTimeZones**
> TimezoneArrayWrapper getTimeZones ()

Returns the time zones of the server, with the IANA ID and the display name of each. The list always includes  UTC and is sorted by standard UTC offset, without daylight saving time. Requires a DocSpace admin, or the  confirmation token of the setup wizard. Other signed-in users get 403. An invalid or expired token returns 401.  The call is read-only. It returns the whole list without paging. Use the returned `id` values where the portal  asks for a time zone.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-time-zones/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**TimezoneArrayWrapper**](TimezoneArrayWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : TimezoneArrayWrapper = webService.getTimeZones()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="saveDefaultFolder"></a>
# **saveDefaultFolder**
> StudioDefaultPageSettingsWrapper saveDefaultFolder (DefaultProductRequestDto defaultProductRequestDto)

Sets the section that opens first for the calling user, such as My documents, rooms, or favorites. Any  signed-in user can call it, including a guest. It does not change the setting of other users. The call changes  data. You can repeat it with the same body. It returns the saved setting. The call returns 400 for a missing  or unsupported type, or for My documents chosen by a guest.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-default-folder/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **defaultProductRequestDto** | [**DefaultProductRequestDto**](DefaultProductRequestDto.md)|  | [optional] |

### Return type

[**StudioDefaultPageSettingsWrapper**](StudioDefaultPageSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val defaultProductRequestDto : DefaultProductRequestDto =  // DefaultProductRequestDto | 

launch(Dispatchers.IO) {
    val result : StudioDefaultPageSettingsWrapper = webService.saveDefaultFolder(defaultProductRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="saveDnsSettings"></a>
# **saveDnsSettings**
> StringWrapper saveDnsSettings (DnsSettingsRequestDto dnsSettingsRequestDto)

Sets a custom domain for the portal on a Standalone installation, or removes it. The portal address then  changes to that domain. If `enable` is false or the name is empty, the call removes the custom domain. On  SaaS, the call returns 415. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call changes data. Do not repeat it with the same domain. You can repeat  a removal. After the change, CSP settings that named the old domain name the new one. The call returns 400 if  `dnsName` is not a valid domain name, or is too short or too long. A reserved name or the name of another  portal also returns 400. If the installation hides this section, the call returns 402.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-dns-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dnsSettingsRequestDto** | [**DnsSettingsRequestDto**](DnsSettingsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val dnsSettingsRequestDto : DnsSettingsRequestDto =  // DnsSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.saveDnsSettings(dnsSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="saveMailDomainSettings"></a>
# **saveMailDomainSettings**
> StringWrapper saveMailDomainSettings (MailDomainSettingsRequestDto mailDomainSettingsRequestDto)

Changes the trusted mail domains of the portal. People with an email address in these domains can join the  portal without an invitation. The `type` value picks the mode: no trusted domains, the domains of `domains`,  or any domain. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call changes data. You can repeat it with the same body. For the `Custom` mode, the  call trims and lowercases each domain. For other modes, it ignores `domains`. It returns a confirmation text,  not the saved settings. To read them, use `GET api/2.0/settings`. The call returns 400 for a missing field, an  empty `Custom` list, or an empty or malformed domain. In that case, it saves nothing.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-mail-domain-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **mailDomainSettingsRequestDto** | [**MailDomainSettingsRequestDto**](MailDomainSettingsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val mailDomainSettingsRequestDto : MailDomainSettingsRequestDto =  // MailDomainSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.saveMailDomainSettings(mailDomainSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="savePortalColorTheme"></a>
# **savePortalColorTheme**
> CustomColorThemesSettingsWrapper savePortalColorTheme (CustomColorThemesSettingsRequestDto customColorThemesSettingsRequestDto)

Adds or changes a custom color theme of the portal, or selects the theme that the portal uses. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. With `theme`, the call changes the theme with the same ID or adds a new one. A repeated  call with a theme ID of 0 adds another theme. A built-in theme ID also adds a new theme and keeps the built-in  one. If the portal already has `limit` themes, the call skips a new theme and returns no error. So compare the  returned `themes` with what you sent. With `selected`, the call applies the theme with that ID. It ignores an  ID that no theme has. It returns all themes and the selected one.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-portal-color-theme/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **customColorThemesSettingsRequestDto** | [**CustomColorThemesSettingsRequestDto**](CustomColorThemesSettingsRequestDto.md)|  | [optional] |

### Return type

[**CustomColorThemesSettingsWrapper**](CustomColorThemesSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val customColorThemesSettingsRequestDto : CustomColorThemesSettingsRequestDto =  // CustomColorThemesSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : CustomColorThemesSettingsWrapper = webService.savePortalColorTheme(customColorThemesSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setTenantAiAccessSettings"></a>
# **setTenantAiAccessSettings**
> TenantAiAccessSettingsWrapper setTenantAiAccessSettings (TenantAiAccessSettingsRequestDto tenantAiAccessSettingsRequestDto)

Turns AI features on or off for the whole portal: chat, agents, and vectorization. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. You can repeat it with the same body. Turning AI off hides the AI agents and AI rooms  folders from all users. AI rooms and their files then return 403, and AI chat operations stop working. The  call deletes nothing, so turning AI on again restores access. It returns the saved setting.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-ai-access-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantAiAccessSettingsRequestDto** | [**TenantAiAccessSettingsRequestDto**](TenantAiAccessSettingsRequestDto.md)|  | [optional] |

### Return type

[**TenantAiAccessSettingsWrapper**](TenantAiAccessSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val tenantAiAccessSettingsRequestDto : TenantAiAccessSettingsRequestDto =  // TenantAiAccessSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : TenantAiAccessSettingsWrapper = webService.setTenantAiAccessSettings(tenantAiAccessSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateEmailActivationSettings"></a>
# **updateEmailActivationSettings**
> EmailActivationSettingsWrapper updateEmailActivationSettings (EmailActivationSettingsRequestDto emailActivationSettingsRequestDto)

Sets whether the calling user sees the reminder to confirm their email address. Any signed-in user can call  it. It does not change the setting of other users. The call changes data. You can repeat it with the same  body. The call does not check whether the address is already confirmed. It returns the saved setting.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-email-activation-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **emailActivationSettingsRequestDto** | [**EmailActivationSettingsRequestDto**](EmailActivationSettingsRequestDto.md)|  | [optional] |

### Return type

[**EmailActivationSettingsWrapper**](EmailActivationSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val emailActivationSettingsRequestDto : EmailActivationSettingsRequestDto =  // EmailActivationSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : EmailActivationSettingsWrapper = webService.updateEmailActivationSettings(emailActivationSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateInvitationSettings"></a>
# **updateInvitationSettings**
> TenantUserInvitationSettingsWrapper updateInvitationSettings (TenantUserInvitationSettingsRequestDto tenantUserInvitationSettingsRequestDto)

Sets whether the portal allows invitations of new members and of guests. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call changes data. You  can repeat it with the same body. Turning invitations off blocks only new ones. Links already sent keep  working, and invited people stay. It returns the saved setting.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-invitation-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantUserInvitationSettingsRequestDto** | [**TenantUserInvitationSettingsRequestDto**](TenantUserInvitationSettingsRequestDto.md)|  | [optional] |

### Return type

[**TenantUserInvitationSettingsWrapper**](TenantUserInvitationSettingsWrapper.md)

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
val webService = apiClient.createWebservice(CommonSettingsApi::class.java)
val tenantUserInvitationSettingsRequestDto : TenantUserInvitationSettingsRequestDto =  // TenantUserInvitationSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : TenantUserInvitationSettingsWrapper = webService.updateInvitationSettings(tenantUserInvitationSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

