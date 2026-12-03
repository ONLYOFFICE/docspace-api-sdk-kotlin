# SMTPSettingsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getSmtpOperationStatus**](SecuritySMTPSettingsApi.md#getSmtpOperationStatus) | **GET** api/2.0/smtpsettings/smtp/test/status | Get SMTP test status |
| [**getSmtpSettings**](SecuritySMTPSettingsApi.md#getSmtpSettings) | **GET** api/2.0/smtpsettings/smtp | Get SMTP settings |
| [**resetSmtpSettings**](SecuritySMTPSettingsApi.md#resetSmtpSettings) | **DELETE** api/2.0/smtpsettings/smtp | Reset SMTP settings |
| [**saveSmtpSettings**](SecuritySMTPSettingsApi.md#saveSmtpSettings) | **POST** api/2.0/smtpsettings/smtp | Save SMTP settings |
| [**testSmtpSettings**](SecuritySMTPSettingsApi.md#testSmtpSettings) | **GET** api/2.0/smtpsettings/smtp/test | Test SMTP settings |



<a id="getSmtpOperationStatus"></a>
# **getSmtpOperationStatus**
> SmtpOperationStatusWrapper getSmtpOperationStatus ()

Returns the state of the SMTP test email that `GET api/2.0/smtpsettings/smtp/test` started for the portal.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. If the SMTP settings section is turned off for the portal, the call returns 402. This is the call to  poll. Repeat it until `completed` is true. The call changes data only once. The first answer with `completed`  true deletes the finished job. So keep `error` from that answer. If `error` is empty, the mail server accepted the email. An empty answer  means that no test was started, or its result was already returned.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-smtp-operation-status/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**SmtpOperationStatusWrapper**](SmtpOperationStatusWrapper.md)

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
val webService = apiClient.createWebservice(SMTPSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : SmtpOperationStatusWrapper = webService.getSmtpOperationStatus()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSmtpSettings"></a>
# **getSmtpSettings**
> SmtpSettingsWrapper getSmtpSettings ()

Returns the SMTP settings that the portal sends its mail through. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. If the SMTP settings section is turned  off for the portal, the call returns 402. The call is read-only. If `isDefaultSettings` is true, the portal has  no settings of its own and uses those of the installation. A standalone installation then returns its values,  and a cloud portal returns empty fields. The password in `credentialsUserPassword` is always empty. So ask the  user for it before you save the settings again. To check that the mail server accepts mail, use  `GET api/2.0/smtpsettings/smtp/test`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-smtp-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**SmtpSettingsWrapper**](SmtpSettingsWrapper.md)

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
val webService = apiClient.createWebservice(SMTPSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : SmtpSettingsWrapper = webService.getSmtpSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="resetSmtpSettings"></a>
# **resetSmtpSettings**
> SmtpSettingsWrapper resetSmtpSettings ()

Deletes the SMTP settings of the portal. After this call, the portal uses the mail settings of the  installation. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. If the SMTP settings section is turned off for the portal, the call returns 402. The  call cannot be undone. To use the deleted settings again, save them with `POST api/2.0/smtpsettings/smtp`.  You can repeat the call. If the portal has no settings of its own, it changes nothing. The call returns the  settings now in use, with `isDefaultSettings` true. A standalone installation returns its values, and a cloud  portal returns empty fields. The password is always empty.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-smtp-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**SmtpSettingsWrapper**](SmtpSettingsWrapper.md)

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
val webService = apiClient.createWebservice(SMTPSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : SmtpSettingsWrapper = webService.resetSmtpSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="saveSmtpSettings"></a>
# **saveSmtpSettings**
> SmtpSettingsWrapper saveSmtpSettings (SmtpSettingsDto smtpSettingsDto)

Saves the SMTP settings of the portal and replaces the saved ones or the settings of the installation.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. If the SMTP settings section is turned off for the portal, the call returns 402. The call changes  data. You can repeat it with the same body. The portal uses the new settings for its next email. The call does not  connect to `host` or check the settings. To check them, use `GET api/2.0/smtpsettings/smtp/test` after this  call. If `port` is omitted, the portal saves `25`. The call does not save `useNtlm`, so the portal never signs  in with NTLM. It returns the saved settings with an empty password. The call returns 400 if `host` or  `senderAddress` is empty, or `senderDisplayName` is missing. It also returns 400 if `enableAuth` is true and  `credentialsUserName` or `credentialsUserPassword` is empty. It also returns 400 if a text field is too long or  `port` is out of range. Nothing is saved after a 400. To return to the settings of the installation, use  `DELETE api/2.0/smtpsettings/smtp`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-smtp-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **smtpSettingsDto** | [**SmtpSettingsDto**](SmtpSettingsDto.md)|  | [optional] |

### Return type

[**SmtpSettingsWrapper**](SmtpSettingsWrapper.md)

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
val webService = apiClient.createWebservice(SMTPSettingsApi::class.java)
val smtpSettingsDto : SmtpSettingsDto =  // SmtpSettingsDto | 

launch(Dispatchers.IO) {
    val result : SmtpSettingsWrapper = webService.saveSmtpSettings(smtpSettingsDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="testSmtpSettings"></a>
# **testSmtpSettings**
> SmtpOperationStatusWrapper testSmtpSettings ()

Starts a job that sends a test email through the saved SMTP settings of the portal. The portal sends it to the  email address of the caller. First, save the settings with `POST api/2.0/smtpsettings/smtp`. Without them, the  job uses the settings of the installation. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. If the SMTP settings section is turned off for the portal, the  call returns 402. The call queues work and sends an email. While a test runs, a repeated call returns the same  job. After the test ends, each call sends another email. The call returns before the email is sent. Repeat  `GET api/2.0/smtpsettings/smtp/test/status` until `completed` is true. Then an empty `error` means that the  mail server accepted the email. Otherwise, `error` holds the reason. A failed test does not make the request  fail. By default, the limit is 5 calls in 15 minutes per user. More calls return 429.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/test-smtp-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**SmtpOperationStatusWrapper**](SmtpOperationStatusWrapper.md)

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
val webService = apiClient.createWebservice(SMTPSettingsApi::class.java)

launch(Dispatchers.IO) {
    val result : SmtpOperationStatusWrapper = webService.testSmtpSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

