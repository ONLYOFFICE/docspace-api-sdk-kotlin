# SSOApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getDefaultSsoSettingsV2**](SettingsSSOApi.md#getDefaultSsoSettingsV2) | **GET** api/2.0/settings/ssov2/default | Get the default SSO settings |
| [**getSsoSettingsV2**](SettingsSSOApi.md#getSsoSettingsV2) | **GET** api/2.0/settings/ssov2 | Get the SSO settings |
| [**getSsoSettingsV2Constants**](SettingsSSOApi.md#getSsoSettingsV2Constants) | **GET** api/2.0/settings/ssov2/constants | Get the SSO settings constants |
| [**resetSsoSettingsV2**](SettingsSSOApi.md#resetSsoSettingsV2) | **DELETE** api/2.0/settings/ssov2 | Reset the SSO settings |
| [**saveSsoSettingsV2**](SettingsSSOApi.md#saveSsoSettingsV2) | **POST** api/2.0/settings/ssov2 | Save the SSO settings |



<a id="getDefaultSsoSettingsV2"></a>
# **getDefaultSsoSettingsV2**
> SsoSettingsWrapper getDefaultSsoSettingsV2 ()

Returns the built-in SSO configuration that a portal starts from. It has empty identity provider fields,  the usual SAML values, and SSO turned off. The values are the same for every portal and do not depend on the  saved configuration. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins  have. Other callers get 403. If the plan of a cloud portal does not include SSO or SSO settings are hidden,  the call returns 402. The call is read-only. To create a configuration, fill in the identity provider entity  ID, sign-in URL, and certificates of the result. Then send it to `POST api/2.0/settings/ssov2`. To reset the  saved configuration to these values, use `DELETE api/2.0/settings/ssov2`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-default-sso-settings-v2/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**SsoSettingsWrapper**](SsoSettingsWrapper.md)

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
val webService = apiClient.createWebservice(SSOApi::class.java)

launch(Dispatchers.IO) {
    val result : SsoSettingsWrapper = webService.getDefaultSsoSettingsV2()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSsoSettingsV2"></a>
# **getSsoSettingsV2**
> SsoSettingsWrapper getSsoSettingsV2 ()

Returns the SAML single sign-on (SSO) configuration of the portal. Anyone can call it without signing in.  An anonymous caller gets only `hideAuthPage`, and every other field is empty. This flag says if the sign-in  page hides the built-in login form. It is false if a cloud plan lacks SSO or SSO settings are hidden. A  signed-in caller gets the full configuration and needs the EditPortalSettings permission. The portal owner  and DocSpace admins have it. Other signed-in callers get 403. If a cloud plan lacks SSO or SSO settings are  hidden, the call returns 402 to a signed-in caller. The call is read-only. An empty  login label comes back as `Single Sign-on`. A null `enableSso` means that SSO is off. For a blank  configuration, use `GET api/2.0/settings/ssov2/default`. For the values that the SAML fields accept, use  `GET api/2.0/settings/ssov2/constants`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-sso-settings-v2/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**SsoSettingsWrapper**](SsoSettingsWrapper.md)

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
val webService = apiClient.createWebservice(SSOApi::class.java)

launch(Dispatchers.IO) {
    val result : SsoSettingsWrapper = webService.getSsoSettingsV2()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getSsoSettingsV2Constants"></a>
# **getSsoSettingsV2Constants**
> SsoSettingsConstantsWrapper getSsoSettingsV2Constants ()

Returns every value that the SAML fields of the SSO configuration accept, grouped by field. The groups are  name ID formats, bindings, signing and encryption algorithms, and certificate uses. Any signed-in user can  call it. The call is read-only. The values are SAML URNs and algorithm URIs, so copy them into the  configuration as they are. The save call `POST api/2.0/settings/ssov2` stores these fields without checks.  So a misspelled value fails only later, at sign-in. The list is the same for every portal and changes only  with a new release, so you can cache it. For a configuration with the usual values, use  `GET api/2.0/settings/ssov2/default`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-sso-settings-v2-constants/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**SsoSettingsConstantsWrapper**](SsoSettingsConstantsWrapper.md)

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
val webService = apiClient.createWebservice(SSOApi::class.java)

launch(Dispatchers.IO) {
    val result : SsoSettingsConstantsWrapper = webService.getSsoSettingsV2Constants()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="resetSsoSettingsV2"></a>
# **resetSsoSettingsV2**
> SsoSettingsWrapper resetSsoSettingsV2 ()

Deletes the SAML SSO configuration of the portal and saves the built-in default one instead. It returns the  saved configuration, which matches `GET api/2.0/settings/ssov2/default`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. If the plan of a cloud  portal does not include SSO or SSO settings are hidden, the call returns 402. The call cannot be undone, and  you can repeat it. It turns SSO off and deletes the identity provider addresses, certificates, attribute  mapping, and login label. It also unlinks every SSO account from the identity provider. These accounts  become ordinary portal accounts and keep their data and contacts. To keep a copy, first save the result of  `GET api/2.0/settings/ssov2`. To turn SSO off and keep the configuration, set `enableSso` to false in  `POST api/2.0/settings/ssov2`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-sso-settings-v2/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**SsoSettingsWrapper**](SsoSettingsWrapper.md)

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
val webService = apiClient.createWebservice(SSOApi::class.java)

launch(Dispatchers.IO) {
    val result : SsoSettingsWrapper = webService.resetSsoSettingsV2()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="saveSsoSettingsV2"></a>
# **saveSsoSettingsV2**
> SsoSettingsWrapper saveSsoSettingsV2 (SsoSettingsRequestDto ssoSettingsRequestDto)

Replaces the SAML SSO configuration of the portal with the JSON object in `serializeSettings`. It returns the  saved configuration. The object is a full configuration, not a patch. Left-out fields become empty. Start from  `GET api/2.0/settings/ssov2` or `GET api/2.0/settings/ssov2/default`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. If a cloud plan lacks SSO  or SSO settings are hidden, the call returns 402. The call changes data, and you can repeat it with the same  body. It changes a `usersType` other than room admin (1), DocSpace admin (3), or user (4) to 4. It saves an  empty login label as `Single Sign-on` and cuts a longer one to 100 characters. If `enableSso` is false or  missing, the call unlinks every SSO account from the identity provider. These accounts become ordinary portal  accounts. Turning SSO back on does not link them again. The call returns 400 if `serializeSettings` is empty,  the JSON `null`, or not valid JSON. A value of the wrong type also returns 400. It also returns 400 if the  JSON lacks `idpSettings` or `fieldMapping`. An empty entity ID, sign-in URL, first name, last name, or email  mapping also returns 400. A sign-in or sign-out URL that is not an absolute http or https address also returns  400. Then the call saves nothing. For the values of the SAML fields, use  `GET api/2.0/settings/ssov2/constants`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-sso-settings-v2/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ssoSettingsRequestDto** | [**SsoSettingsRequestDto**](SsoSettingsRequestDto.md)|  | [optional] |

### Return type

[**SsoSettingsWrapper**](SsoSettingsWrapper.md)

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
val webService = apiClient.createWebservice(SSOApi::class.java)
val ssoSettingsRequestDto : SsoSettingsRequestDto =  // SsoSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : SsoSettingsWrapper = webService.saveSsoSettingsV2(ssoSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

