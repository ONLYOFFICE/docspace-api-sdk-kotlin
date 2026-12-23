# PortalApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**changeStatus**](APISystemPortalApi.md#changeStatus) | **PUT** apisystem/portal/status | Change a portal status |
| [**checkExistingNamePortal**](APISystemPortalApi.md#checkExistingNamePortal) | **POST** apisystem/portal/validateportalname | Validate the portal name |
| [**createDocumentServerLicenseQuotaReport**](APISystemPortalApi.md#createDocumentServerLicenseQuotaReport) | **POST** apisystem/portal/licensequota/report | Generate the Document Server license quota report |
| [**getDocumentServerLicenseQuota**](APISystemPortalApi.md#getDocumentServerLicenseQuota) | **GET** apisystem/portal/licensequota | Get an Document Server license quota |
| [**getPortals**](APISystemPortalApi.md#getPortals) | **GET** apisystem/portal/get | Get portals |
| [**provision**](APISystemPortalApi.md#provision) | **POST** apisystem/portal/provision | Provision a portal with an OAuth provider |
| [**register**](APISystemPortalApi.md#register) | **POST** apisystem/portal/register | Register a portal |
| [**registerByEmail**](APISystemPortalApi.md#registerByEmail) | **POST** apisystem/portal/registerbyemail | Register a portal by email |
| [**registerByOAuth**](APISystemPortalApi.md#registerByOAuth) | **POST** apisystem/portal/registerbyoauth | Register a portal by OAuth |
| [**remove**](APISystemPortalApi.md#remove) | **DELETE** apisystem/portal/remove | Remove a portal |
| [**signInToPortal**](APISystemPortalApi.md#signInToPortal) | **POST** apisystem/portal/signin | Sign in to the portal |



<a id="changeStatus"></a>
# **changeStatus**
> PortalStatusResponseDto changeStatus (TenantModel tenantModel)

Changes a portal activation status with a value specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/change-status/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalStatusResponseDto**](PortalStatusResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val tenantModel : TenantModel =  // TenantModel | 

launch(Dispatchers.IO) {
    val result : PortalStatusResponseDto = webService.changeStatus(tenantModel)
}
```

### HTTP request headers

 - **Content-Type**: application/json, application/xml, text/xml, application/*+xml
 - **Accept**: application/json


<a id="checkExistingNamePortal"></a>
# **checkExistingNamePortal**
> PortalNameValidationResponseDto checkExistingNamePortal (TenantModel tenantModel)

Checks if the specified name is available to create a portal.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-existing-name-portal/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalNameValidationResponseDto**](PortalNameValidationResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val tenantModel : TenantModel =  // TenantModel | 

launch(Dispatchers.IO) {
    val result : PortalNameValidationResponseDto = webService.checkExistingNamePortal(tenantModel)
}
```

### HTTP request headers

 - **Content-Type**: application/json, application/xml, text/xml, application/*+xml
 - **Accept**: application/json


<a id="createDocumentServerLicenseQuotaReport"></a>
# **createDocumentServerLicenseQuotaReport**
> LicenseQuotaReportResponseDto createDocumentServerLicenseQuotaReport (kotlin.Boolean useCache)

Generates the Document Server license quota report.  Raises the `file.created` webhook for the report file it saves into the caller's personal section, unless there is no license quota data to report.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-document-server-license-quota-report/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **useCache** | **kotlin.Boolean**|  | [optional] [default to true] |

### Return type

[**LicenseQuotaReportResponseDto**](LicenseQuotaReportResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val useCache : kotlin.Boolean = true // kotlin.Boolean | 

launch(Dispatchers.IO) {
    val result : LicenseQuotaReportResponseDto = webService.createDocumentServerLicenseQuotaReport(useCache)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getDocumentServerLicenseQuota"></a>
# **getDocumentServerLicenseQuota**
> LicenseQuotaResponseDto getDocumentServerLicenseQuota (kotlin.Boolean useCache)

Returns an Document Server license quota.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-document-server-license-quota/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **useCache** | **kotlin.Boolean**|  | [optional] [default to true] |

### Return type

[**LicenseQuotaResponseDto**](LicenseQuotaResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val useCache : kotlin.Boolean = true // kotlin.Boolean | 

launch(Dispatchers.IO) {
    val result : LicenseQuotaResponseDto = webService.getDocumentServerLicenseQuota(useCache)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getPortals"></a>
# **getPortals**
> PortalListResponseDto getPortals (kotlin.String portalName, kotlin.Int tenantId, kotlin.String affiliateId, kotlin.String partnerId, kotlin.String campaign, kotlin.String firstName, kotlin.String email, kotlin.Int industry, kotlin.String language, kotlin.String lastName, kotlin.String module, kotlin.String password, kotlin.String passwordHash, kotlin.String phone, kotlin.String recaptchaResponse, RecaptchaType recaptchaType, kotlin.String region, kotlin.String awsRegion, TenantStatus status, kotlin.Boolean skipWelcome, kotlin.String timeZoneName, kotlin.Boolean spam, kotlin.Boolean calls, kotlin.String appKey, kotlin.Boolean limitedAccessSpace, kotlin.String thirdPartyProfile, kotlin.String provider, kotlin.String accessToken, kotlin.String codeOAuth, kotlin.Boolean statistics)

Returns a list of all the portals registered for the user with the email address specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portals/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **portalName** | **kotlin.String**| The portal name. | [optional] |
| **tenantId** | **kotlin.Int**| The tenant ID. | [optional] |
| **affiliateId** | **kotlin.String**| The affiliate ID. | [optional] |
| **partnerId** | **kotlin.String**| The partner ID. | [optional] |
| **campaign** | **kotlin.String**| The portal campaign. | [optional] |
| **firstName** | **kotlin.String**| The first name of the portal owner. | [optional] |
| **email** | **kotlin.String**| The email address of the portal owner. | [optional] |
| **industry** | **kotlin.Int**| The tenant industry. | [optional] |
| **language** | **kotlin.String**| The portal language. | [optional] |
| **lastName** | **kotlin.String**| The last name of the portal owner. | [optional] |
| **module** | **kotlin.String**| The name for the storage module to be configured. | [optional] |
| **password** | **kotlin.String**| The password of the portal owner. | [optional] |
| **passwordHash** | **kotlin.String**| The password hash. | [optional] |
| **phone** | **kotlin.String**| The phone numberr of the portal owner. | [optional] |
| **recaptchaResponse** | **kotlin.String**| The user's response to the CAPTCHA challenge. | [optional] |
| **recaptchaType** | [**RecaptchaType**](.md)| The type of CAPTCHA validation used. | [optional] [enum: 0, 1, 2, 3] |
| **region** | **kotlin.String**| The portal region. | [optional] |
| **awsRegion** | **kotlin.String**| The portal AWS region. | [optional] |
| **status** | [**TenantStatus**](.md)| The tenant status. | [optional] [enum: 0, 1, 2, 3, 4, 5, 6, 7] |
| **skipWelcome** | **kotlin.Boolean**| Specifies whether to send the welcome email to the user or not. | [optional] |
| **timeZoneName** | **kotlin.String**| The portal time zone name. | [optional] |
| **spam** | **kotlin.Boolean**| Specifies if the ONLYOFFICE newsletter is allowed or not. | [optional] |
| **calls** | **kotlin.Boolean**| Specifies if the calls are available for the current tenant or not. | [optional] |
| **appKey** | **kotlin.String**| The application key. | [optional] |
| **limitedAccessSpace** | **kotlin.Boolean**| Specifies whether the access to the space management is limited or not. | [optional] |
| **thirdPartyProfile** | **kotlin.String**| The serialized third party profile. | [optional] |
| **provider** | **kotlin.String**| The type of authentication provider (e.g., internal, Google, Azure). | [optional] |
| **accessToken** | **kotlin.String**| The access token used for authentication with external providers. | [optional] |
| **codeOAuth** | **kotlin.String**| The authorization code used for obtaining OAuth tokens. | [optional] |
| **statistics** | **kotlin.Boolean**|  | [optional] |

### Return type

[**PortalListResponseDto**](PortalListResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val portalName : kotlin.String = myportal // kotlin.String | The portal name.
val tenantId : kotlin.Int = 1 // kotlin.Int | The tenant ID.
val affiliateId : kotlin.String = af123456 // kotlin.String | The affiliate ID.
val partnerId : kotlin.String = partner123 // kotlin.String | The partner ID.
val campaign : kotlin.String = personal // kotlin.String | The portal campaign.
val firstName : kotlin.String = John // kotlin.String | The first name of the portal owner.
val email : kotlin.String = john.doe@example.com // kotlin.String | The email address of the portal owner.
val industry : kotlin.Int = 0 // kotlin.Int | The tenant industry.
val language : kotlin.String = en-US // kotlin.String | The portal language.
val lastName : kotlin.String = Doe // kotlin.String | The last name of the portal owner.
val module : kotlin.String = files // kotlin.String | The name for the storage module to be configured.
val password : kotlin.String = yourPassword1! // kotlin.String | The password of the portal owner.
val passwordHash : kotlin.String = VGhpcyBpcyBhIHRlc3Q= // kotlin.String | The password hash.
val phone : kotlin.String = +15551234567 // kotlin.String | The phone numberr of the portal owner.
val recaptchaResponse : kotlin.String = 03AGdBq24rvY... // kotlin.String | The user's response to the CAPTCHA challenge.
val recaptchaType : RecaptchaType = 0 // RecaptchaType | The type of CAPTCHA validation used.
val region : kotlin.String = us-east // kotlin.String | The portal region.
val awsRegion : kotlin.String = us-east-1 // kotlin.String | The portal AWS region.
val status : TenantStatus = 0 // TenantStatus | The tenant status.
val skipWelcome : kotlin.Boolean = false // kotlin.Boolean | Specifies whether to send the welcome email to the user or not.
val timeZoneName : kotlin.String = UTC // kotlin.String | The portal time zone name.
val spam : kotlin.Boolean = true // kotlin.Boolean | Specifies if the ONLYOFFICE newsletter is allowed or not.
val calls : kotlin.Boolean = true // kotlin.Boolean | Specifies if the calls are available for the current tenant or not.
val appKey : kotlin.String = app-key-123 // kotlin.String | The application key.
val limitedAccessSpace : kotlin.Boolean = false // kotlin.Boolean | Specifies whether the access to the space management is limited or not.
val thirdPartyProfile : kotlin.String = {"id":"12345","provider":"google"} // kotlin.String | The serialized third party profile.
val provider : kotlin.String = google // kotlin.String | The type of authentication provider (e.g., internal, Google, Azure).
val accessToken : kotlin.String = ya29.a0AfH6SMBx... // kotlin.String | The access token used for authentication with external providers.
val codeOAuth : kotlin.String = 4/0AY0e-g7... // kotlin.String | The authorization code used for obtaining OAuth tokens.
val statistics : kotlin.Boolean = true // kotlin.Boolean | 

launch(Dispatchers.IO) {
    val result : PortalListResponseDto = webService.getPortals(portalName, tenantId, affiliateId, partnerId, campaign, firstName, email, industry, language, lastName, module, password, passwordHash, phone, recaptchaResponse, recaptchaType, region, awsRegion, status, skipWelcome, timeZoneName, spam, calls, appKey, limitedAccessSpace, thirdPartyProfile, provider, accessToken, codeOAuth, statistics)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="provision"></a>
# **provision**
> PortalRegistrationResponseDto provision (ProvisionPortalRequestDto provisionPortalRequestDto)

Registers a new portal and immediately configures the specified OAuth provider, so the owner can sign in  without a password. Supports any provider registered in the system.  Provider keys are matched to the consumer's managed keys by conventional suffix (clientId, clientSecret,  baseUrl, redirectUrl/redirectUri).

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/provision/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **provisionPortalRequestDto** | [**ProvisionPortalRequestDto**](ProvisionPortalRequestDto.md)|  | [optional] |

### Return type

[**PortalRegistrationResponseDto**](PortalRegistrationResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val provisionPortalRequestDto : ProvisionPortalRequestDto =  // ProvisionPortalRequestDto | 

launch(Dispatchers.IO) {
    val result : PortalRegistrationResponseDto = webService.provision(provisionPortalRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json, application/xml, text/xml, application/*+xml
 - **Accept**: application/json


<a id="register"></a>
# **register**
> PortalRegistrationResponseDto register (TenantModel tenantModel)

Creates a portal with its owner account from the request body. The answer has a sign-in link for the owner in  `reference` and the new portal in `tenant`. The call changes data. Do not repeat it. A repeated call with the  same `portalName` returns 400. The call returns 400 if a field is invalid or too long. A password that breaks  the password policy also returns 400. It also returns 400 for a taken portal name or a wrong reCAPTCHA  response. Too many registrations from one network address also return 400. If the server fails while saving  the portal or after it, the call returns 500. A portal saved before that failure stays registered.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/register/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalRegistrationResponseDto**](PortalRegistrationResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val tenantModel : TenantModel =  // TenantModel | 

launch(Dispatchers.IO) {
    val result : PortalRegistrationResponseDto = webService.register(tenantModel)
}
```

### HTTP request headers

 - **Content-Type**: application/json, application/xml, text/xml, application/*+xml
 - **Accept**: application/json


<a id="registerByEmail"></a>
# **registerByEmail**
> PortalRegistrationResponseDto registerByEmail (TenantModel tenantModel)

Registers a new portal by email with the parameters specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-email/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalRegistrationResponseDto**](PortalRegistrationResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val tenantModel : TenantModel =  // TenantModel | 

launch(Dispatchers.IO) {
    val result : PortalRegistrationResponseDto = webService.registerByEmail(tenantModel)
}
```

### HTTP request headers

 - **Content-Type**: application/json, application/xml, text/xml, application/*+xml
 - **Accept**: application/json


<a id="registerByOAuth"></a>
# **registerByOAuth**
> PortalRegistrationResponseDto registerByOAuth (TenantModel tenantModel)

Registers a new portal by OAuth with the parameters specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-oauth/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalRegistrationResponseDto**](PortalRegistrationResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val tenantModel : TenantModel =  // TenantModel | 

launch(Dispatchers.IO) {
    val result : PortalRegistrationResponseDto = webService.registerByOAuth(tenantModel)
}
```

### HTTP request headers

 - **Content-Type**: application/json, application/xml, text/xml, application/*+xml
 - **Accept**: application/json


<a id="remove"></a>
# **remove**
> PortalRemovalResponseDto remove (kotlin.String portalName, kotlin.Int tenantId, kotlin.String affiliateId, kotlin.String partnerId, kotlin.String campaign, kotlin.String firstName, kotlin.String email, kotlin.Int industry, kotlin.String language, kotlin.String lastName, kotlin.String module, kotlin.String password, kotlin.String passwordHash, kotlin.String phone, kotlin.String recaptchaResponse, RecaptchaType recaptchaType, kotlin.String region, kotlin.String awsRegion, TenantStatus status, kotlin.Boolean skipWelcome, kotlin.String timeZoneName, kotlin.Boolean spam, kotlin.Boolean calls, kotlin.String appKey, kotlin.Boolean limitedAccessSpace, kotlin.String thirdPartyProfile, kotlin.String provider, kotlin.String accessToken, kotlin.String codeOAuth)

Deletes a portal with a name specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/remove/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **portalName** | **kotlin.String**| The portal name. | [optional] |
| **tenantId** | **kotlin.Int**| The tenant ID. | [optional] |
| **affiliateId** | **kotlin.String**| The affiliate ID. | [optional] |
| **partnerId** | **kotlin.String**| The partner ID. | [optional] |
| **campaign** | **kotlin.String**| The portal campaign. | [optional] |
| **firstName** | **kotlin.String**| The first name of the portal owner. | [optional] |
| **email** | **kotlin.String**| The email address of the portal owner. | [optional] |
| **industry** | **kotlin.Int**| The tenant industry. | [optional] |
| **language** | **kotlin.String**| The portal language. | [optional] |
| **lastName** | **kotlin.String**| The last name of the portal owner. | [optional] |
| **module** | **kotlin.String**| The name for the storage module to be configured. | [optional] |
| **password** | **kotlin.String**| The password of the portal owner. | [optional] |
| **passwordHash** | **kotlin.String**| The password hash. | [optional] |
| **phone** | **kotlin.String**| The phone numberr of the portal owner. | [optional] |
| **recaptchaResponse** | **kotlin.String**| The user's response to the CAPTCHA challenge. | [optional] |
| **recaptchaType** | [**RecaptchaType**](.md)| The type of CAPTCHA validation used. | [optional] [enum: 0, 1, 2, 3] |
| **region** | **kotlin.String**| The portal region. | [optional] |
| **awsRegion** | **kotlin.String**| The portal AWS region. | [optional] |
| **status** | [**TenantStatus**](.md)| The tenant status. | [optional] [enum: 0, 1, 2, 3, 4, 5, 6, 7] |
| **skipWelcome** | **kotlin.Boolean**| Specifies whether to send the welcome email to the user or not. | [optional] |
| **timeZoneName** | **kotlin.String**| The portal time zone name. | [optional] |
| **spam** | **kotlin.Boolean**| Specifies if the ONLYOFFICE newsletter is allowed or not. | [optional] |
| **calls** | **kotlin.Boolean**| Specifies if the calls are available for the current tenant or not. | [optional] |
| **appKey** | **kotlin.String**| The application key. | [optional] |
| **limitedAccessSpace** | **kotlin.Boolean**| Specifies whether the access to the space management is limited or not. | [optional] |
| **thirdPartyProfile** | **kotlin.String**| The serialized third party profile. | [optional] |
| **provider** | **kotlin.String**| The type of authentication provider (e.g., internal, Google, Azure). | [optional] |
| **accessToken** | **kotlin.String**| The access token used for authentication with external providers. | [optional] |
| **codeOAuth** | **kotlin.String**| The authorization code used for obtaining OAuth tokens. | [optional] |

### Return type

[**PortalRemovalResponseDto**](PortalRemovalResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val portalName : kotlin.String = myportal // kotlin.String | The portal name.
val tenantId : kotlin.Int = 1 // kotlin.Int | The tenant ID.
val affiliateId : kotlin.String = af123456 // kotlin.String | The affiliate ID.
val partnerId : kotlin.String = partner123 // kotlin.String | The partner ID.
val campaign : kotlin.String = personal // kotlin.String | The portal campaign.
val firstName : kotlin.String = John // kotlin.String | The first name of the portal owner.
val email : kotlin.String = john.doe@example.com // kotlin.String | The email address of the portal owner.
val industry : kotlin.Int = 0 // kotlin.Int | The tenant industry.
val language : kotlin.String = en-US // kotlin.String | The portal language.
val lastName : kotlin.String = Doe // kotlin.String | The last name of the portal owner.
val module : kotlin.String = files // kotlin.String | The name for the storage module to be configured.
val password : kotlin.String = yourPassword1! // kotlin.String | The password of the portal owner.
val passwordHash : kotlin.String = VGhpcyBpcyBhIHRlc3Q= // kotlin.String | The password hash.
val phone : kotlin.String = +15551234567 // kotlin.String | The phone numberr of the portal owner.
val recaptchaResponse : kotlin.String = 03AGdBq24rvY... // kotlin.String | The user's response to the CAPTCHA challenge.
val recaptchaType : RecaptchaType = 0 // RecaptchaType | The type of CAPTCHA validation used.
val region : kotlin.String = us-east // kotlin.String | The portal region.
val awsRegion : kotlin.String = us-east-1 // kotlin.String | The portal AWS region.
val status : TenantStatus = 0 // TenantStatus | The tenant status.
val skipWelcome : kotlin.Boolean = false // kotlin.Boolean | Specifies whether to send the welcome email to the user or not.
val timeZoneName : kotlin.String = UTC // kotlin.String | The portal time zone name.
val spam : kotlin.Boolean = true // kotlin.Boolean | Specifies if the ONLYOFFICE newsletter is allowed or not.
val calls : kotlin.Boolean = true // kotlin.Boolean | Specifies if the calls are available for the current tenant or not.
val appKey : kotlin.String = app-key-123 // kotlin.String | The application key.
val limitedAccessSpace : kotlin.Boolean = false // kotlin.Boolean | Specifies whether the access to the space management is limited or not.
val thirdPartyProfile : kotlin.String = {"id":"12345","provider":"google"} // kotlin.String | The serialized third party profile.
val provider : kotlin.String = google // kotlin.String | The type of authentication provider (e.g., internal, Google, Azure).
val accessToken : kotlin.String = ya29.a0AfH6SMBx... // kotlin.String | The access token used for authentication with external providers.
val codeOAuth : kotlin.String = 4/0AY0e-g7... // kotlin.String | The authorization code used for obtaining OAuth tokens.

launch(Dispatchers.IO) {
    val result : PortalRemovalResponseDto = webService.remove(portalName, tenantId, affiliateId, partnerId, campaign, firstName, email, industry, language, lastName, module, password, passwordHash, phone, recaptchaResponse, recaptchaType, region, awsRegion, status, skipWelcome, timeZoneName, spam, calls, appKey, limitedAccessSpace, thirdPartyProfile, provider, accessToken, codeOAuth)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="signInToPortal"></a>
# **signInToPortal**
> PortalSignInResponseDto signInToPortal (TenantModel tenantModel)

Returns the portals of the installation where an account has the email address and password hash of the body.  Each item has a sign-in link for that portal. With a third-party profile in the body, the call lists the portals  of that profile instead. Anyone can call it without signing in. The call changes no data and does not sign the  caller in. It counts each call as an attempt of the network address. After too many attempts, the call needs a  reCAPTCHA response. Without  one, the call returns 403. With a wrong one, it returns 401. If no portal has an account with these  credentials, the call returns 401. If `email` or `passwordHash` is empty, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/sign-in-to-portal/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalSignInResponseDto**](PortalSignInResponseDto.md)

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
val webService = apiClient.createWebservice(PortalApi::class.java)
val tenantModel : TenantModel =  // TenantModel | 

launch(Dispatchers.IO) {
    val result : PortalSignInResponseDto = webService.signInToPortal(tenantModel)
}
```

### HTTP request headers

 - **Content-Type**: application/json, application/xml, text/xml, application/*+xml
 - **Accept**: application/json

