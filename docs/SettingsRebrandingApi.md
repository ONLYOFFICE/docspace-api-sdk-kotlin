# RebrandingApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**deleteAdditionalWhiteLabelSettings**](SettingsRebrandingApi.md#deleteAdditionalWhiteLabelSettings) | **DELETE** api/2.0/settings/rebranding/additional | Delete the additional white label settings |
| [**deleteCompanyWhiteLabelSettings**](SettingsRebrandingApi.md#deleteCompanyWhiteLabelSettings) | **DELETE** api/2.0/settings/rebranding/company | Delete the company white label settings |
| [**getAdditionalWhiteLabelSettings**](SettingsRebrandingApi.md#getAdditionalWhiteLabelSettings) | **GET** api/2.0/settings/rebranding/additional | Get the additional white label settings |
| [**getCompanyWhiteLabelSettings**](SettingsRebrandingApi.md#getCompanyWhiteLabelSettings) | **GET** api/2.0/settings/rebranding/company | Get the company white label settings |
| [**getEnableWhitelabel**](SettingsRebrandingApi.md#getEnableWhitelabel) | **GET** api/2.0/settings/enablewhitelabel | Check the white label availability |
| [**getIsDefaultWhiteLabelLogoText**](SettingsRebrandingApi.md#getIsDefaultWhiteLabelLogoText) | **GET** api/2.0/settings/whitelabel/logotext/isdefault | Check the default logo text |
| [**getIsDefaultWhiteLabelLogos**](SettingsRebrandingApi.md#getIsDefaultWhiteLabelLogos) | **GET** api/2.0/settings/whitelabel/logos/isdefault | Check the default white label logos |
| [**getLicensorData**](SettingsRebrandingApi.md#getLicensorData) | **GET** api/2.0/settings/companywhitelabel | Get the licensor data |
| [**getWhiteLabelLogoText**](SettingsRebrandingApi.md#getWhiteLabelLogoText) | **GET** api/2.0/settings/whitelabel/logotext | Get the white label logo text |
| [**getWhiteLabelLogos**](SettingsRebrandingApi.md#getWhiteLabelLogos) | **GET** api/2.0/settings/whitelabel/logos | Get the white label logos |
| [**restoreWhiteLabelLogoText**](SettingsRebrandingApi.md#restoreWhiteLabelLogoText) | **PUT** api/2.0/settings/whitelabel/logotext/restore | Restore the white label logo text |
| [**restoreWhiteLabelLogos**](SettingsRebrandingApi.md#restoreWhiteLabelLogos) | **PUT** api/2.0/settings/whitelabel/logos/restore | Restore the white label logos |
| [**saveAdditionalWhiteLabelSettings**](SettingsRebrandingApi.md#saveAdditionalWhiteLabelSettings) | **POST** api/2.0/settings/rebranding/additional | Save the additional white label settings |
| [**saveCompanyWhiteLabelSettings**](SettingsRebrandingApi.md#saveCompanyWhiteLabelSettings) | **POST** api/2.0/settings/rebranding/company | Save the company white label settings |
| [**saveWhiteLabelLogoText**](SettingsRebrandingApi.md#saveWhiteLabelLogoText) | **POST** api/2.0/settings/whitelabel/logotext/save | Save the white label logo text |
| [**saveWhiteLabelSettings**](SettingsRebrandingApi.md#saveWhiteLabelSettings) | **POST** api/2.0/settings/whitelabel/logos/save | Save the white label logos |
| [**saveWhiteLabelSettingsFromFiles**](SettingsRebrandingApi.md#saveWhiteLabelSettingsFromFiles) | **POST** api/2.0/settings/whitelabel/logos/savefromfiles | Save the logos from files |



<a id="deleteAdditionalWhiteLabelSettings"></a>
# **deleteAdditionalWhiteLabelSettings**
> AdditionalResourcesWrapper deleteAdditionalWhiteLabelSettings ()

Deletes the stored resource flags of the installation and brings back the built-in set. The interface then  shows the help and community resources as it does by default. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. Only a self-hosted installation  without limited space access allows the call. Elsewhere, including a SaaS portal, it returns 403. Unlike the  save call, it works without a plan that includes customization. The call cannot be undone. To get the old  flags back, save them again. You can repeat it. The call returns the built-in flags that are now in effect.  The reset reaches every portal of the installation. To reset the company details, use  `DELETE api/2.0/settings/rebranding/company`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-additional-white-label-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**AdditionalResourcesWrapper**](AdditionalResourcesWrapper.md)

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)

launch(Dispatchers.IO) {
    val result : AdditionalResourcesWrapper = webService.deleteAdditionalWhiteLabelSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="deleteCompanyWhiteLabelSettings"></a>
# **deleteCompanyWhiteLabelSettings**
> LicensorDetailsWrapper deleteCompanyWhiteLabelSettings ()

Deletes the stored company details of the installation and brings back the built-in ONLYOFFICE ones. The About  page and letters then show the original vendor. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get 403. Only a self-hosted installation without limited space  access allows the call. Elsewhere, including a SaaS portal, it returns 403. Unlike the save call, it works  without a plan that includes customization. The call cannot be undone. To get the old details back, save them  again. You can repeat it. The call returns the built-in details that are now in effect. The reset reaches  every portal of the installation. To reset the help links, use  `DELETE api/2.0/settings/rebranding/additional`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-company-white-label-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**LicensorDetailsWrapper**](LicensorDetailsWrapper.md)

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)

launch(Dispatchers.IO) {
    val result : LicensorDetailsWrapper = webService.deleteCompanyWhiteLabelSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAdditionalWhiteLabelSettings"></a>
# **getAdditionalWhiteLabelSettings**
> AdditionalWhiteLabelSettingsWrapper getAdditionalWhiteLabelSettings ()

Returns which help and community resources the interface may show. An app hides the entries whose flags are  `false`. Any signed-in user can call it, even when the portal payment has lapsed. The call is read-only. The  flags apply to the whole installation, so all its portals return the same values. They do not depend on the  permissions of the caller. The answer does not include the addresses of the entries. To change the flags, use  `POST api/2.0/settings/rebranding/additional`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-additional-white-label-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**AdditionalWhiteLabelSettingsWrapper**](AdditionalWhiteLabelSettingsWrapper.md)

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)

launch(Dispatchers.IO) {
    val result : AdditionalWhiteLabelSettingsWrapper = webService.getAdditionalWhiteLabelSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getCompanyWhiteLabelSettings"></a>
# **getCompanyWhiteLabelSettings**
> CompanyWhiteLabelSettingsWrapper getCompanyWhiteLabelSettings ()

Returns the company details that the About page and letters show as the vendor. This is the form the settings  page edits. Any signed-in user can call it, even when the portal payment has lapsed. The call is read-only.  The details apply to the whole installation, so all its portals return the same values. The answer has a  `Last-Modified` header. Send that value in `If-Modified-Since` to check for changes. If nothing changed, the  call returns 304 with an empty body. To show both a reseller and the original vendor, use  `GET api/2.0/settings/companywhitelabel`. To change the details, use  `POST api/2.0/settings/rebranding/company`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-company-white-label-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**CompanyWhiteLabelSettingsWrapper**](CompanyWhiteLabelSettingsWrapper.md)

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)

launch(Dispatchers.IO) {
    val result : CompanyWhiteLabelSettingsWrapper = webService.getCompanyWhiteLabelSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getEnableWhitelabel"></a>
# **getEnableWhitelabel**
> BooleanWrapper getEnableWhitelabel ()

Returns whether the current portal can change its branding. Requires the EditPortalSettings permission, which  the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The answer is `true`  only if the installation does not hide branding and the portal plan includes customization. If it is `false`,  every branding save call returns 402. This includes the logo and logo text saves under  `api/2.0/settings/whitelabel`. It also includes the company and help link saves under  `api/2.0/settings/rebranding`. The restore and delete calls work in both cases. The installation-wide branding  also needs a self-hosted installation, which this answer does not check.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-enable-whitelabel/).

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.getEnableWhitelabel()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getIsDefaultWhiteLabelLogoText"></a>
# **getIsDefaultWhiteLabelLogoText**
> IsDefaultWhiteLabelLogosWrapper getIsDefaultWhiteLabelLogoText (kotlin.Boolean isDark, kotlin.Boolean isDefault)

Returns whether the current portal has no logo text of its own. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The answer has  `name` set to `logotext`. Its `default` is `true` while the portal has no stored text. Saving `ONLYOFFICE`  itself clears the setting, so `default` stays `true`. After `POST api/2.0/settings/whitelabel/logotext/save`  with another text, `default` becomes `false`. After `PUT api/2.0/settings/whitelabel/logotext/restore`, it  becomes `true` again. With `isDefault=true`, the call checks the installation-wide default text instead. To  check the logos, use `GET api/2.0/settings/whitelabel/logos/isdefault`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-white-label-logo-text/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isDark** | **kotlin.Boolean**| Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. | [optional] |
| **isDefault** | **kotlin.Boolean**| Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. | [optional] |

### Return type

[**IsDefaultWhiteLabelLogosWrapper**](IsDefaultWhiteLabelLogosWrapper.md)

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val isDark : kotlin.Boolean = true // kotlin.Boolean | Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image.
val isDefault : kotlin.Boolean = true // kotlin.Boolean | Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403.

launch(Dispatchers.IO) {
    val result : IsDefaultWhiteLabelLogosWrapper = webService.getIsDefaultWhiteLabelLogoText(isDark, isDefault)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getIsDefaultWhiteLabelLogos"></a>
# **getIsDefaultWhiteLabelLogos**
> IsDefaultWhiteLabelLogosArrayWrapper getIsDefaultWhiteLabelLogos (kotlin.Boolean isDark, kotlin.Boolean isDefault)

Returns whether each logo slot of the current portal has no image of its own and shows the installation default.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. The call is read-only. The list includes the notification slot 8. So it has one entry more than `GET  api/2.0/settings/whitelabel/logos`. Each entry has the slot name in `name`. Its `default` is `true` until the  portal stores an image for the slot in either theme. Slot 8 always has the same `default` as the login-page slot  2. With `isDefault=true`, the call checks the installation-wide default logos instead. To get the logo URLs, use  `GET api/2.0/settings/whitelabel/logos`. To check the logo text, use `GET  api/2.0/settings/whitelabel/logotext/isdefault`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-white-label-logos/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isDark** | **kotlin.Boolean**| Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. | [optional] |
| **isDefault** | **kotlin.Boolean**| Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. | [optional] |

### Return type

[**IsDefaultWhiteLabelLogosArrayWrapper**](IsDefaultWhiteLabelLogosArrayWrapper.md)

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val isDark : kotlin.Boolean = true // kotlin.Boolean | Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image.
val isDefault : kotlin.Boolean = true // kotlin.Boolean | Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403.

launch(Dispatchers.IO) {
    val result : IsDefaultWhiteLabelLogosArrayWrapper = webService.getIsDefaultWhiteLabelLogos(isDark, isDefault)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getLicensorData"></a>
# **getLicensorData**
> LicensorDetailsArrayWrapper getLicensorData ()

Returns the licensor details that the About page and letters show as the vendor. Any signed-in user can call  it. The call is read-only. The first item holds the details in effect. A reseller can replace them without  marking its details as the licensor. Then a second item holds the built-in ONLYOFFICE details, so the page can  show both. A single item means there is nothing else to show. The details apply to the whole installation, so  all its portals return the same list. To read the details in the form the settings page edits, use  `GET api/2.0/settings/rebranding/company`. To change them, use `POST api/2.0/settings/rebranding/company`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-licensor-data/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**LicensorDetailsArrayWrapper**](LicensorDetailsArrayWrapper.md)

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)

launch(Dispatchers.IO) {
    val result : LicensorDetailsArrayWrapper = webService.getLicensorData()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getWhiteLabelLogoText"></a>
# **getWhiteLabelLogoText**
> StringWrapper getWhiteLabelLogoText (kotlin.Boolean isDark, kotlin.Boolean isDefault)

Returns the logo text of the current portal. The answer is a string, not an object. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call is read-only. If the portal has no stored text, the call returns `ONLYOFFICE`, even if the installation  default differs. To learn whether a text is stored, use `GET api/2.0/settings/whitelabel/logotext/isdefault`.  With `isDefault=true`, the call returns the installation-wide default text instead. The text is the same for  every user and is not translated. To get public branding without signing in, use  `GET api/2.0/settings/whitelabel/logos`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-white-label-logo-text/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isDark** | **kotlin.Boolean**| Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. | [optional] |
| **isDefault** | **kotlin.Boolean**| Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. | [optional] |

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val isDark : kotlin.Boolean = true // kotlin.Boolean | Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image.
val isDefault : kotlin.Boolean = true // kotlin.Boolean | Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403.

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.getWhiteLabelLogoText(isDark, isDefault)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getWhiteLabelLogos"></a>
# **getWhiteLabelLogos**
> WhiteLabelItemArrayWrapper getWhiteLabelLogos (kotlin.Boolean isDark, kotlin.Boolean isDefault)

Returns the logo slots of the current portal with the image URLs to show. Anyone can call it without signing in.  The call takes the portal from the request address. The call is read-only. Each item has the slot number in  `type`, its name, its image size, and the URLs in `path`. If `isDark` is `true`, the call fills only `dark`. If  `isDark` is `false`, it fills only `light`. Without `isDark`, the call fills both URLs. Then `dark` is empty for  a slot without a separate dark image. The list leaves out the notification slot 8, which only letters use. With  `isDefault=true`, the call returns the installation-wide default logos instead. To learn which slots have no  image of the portal's own, use `GET api/2.0/settings/whitelabel/logos/isdefault`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-white-label-logos/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isDark** | **kotlin.Boolean**| Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. | [optional] |
| **isDefault** | **kotlin.Boolean**| Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. | [optional] |

### Return type

[**WhiteLabelItemArrayWrapper**](WhiteLabelItemArrayWrapper.md)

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val isDark : kotlin.Boolean = true // kotlin.Boolean | Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image.
val isDefault : kotlin.Boolean = true // kotlin.Boolean | Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403.

launch(Dispatchers.IO) {
    val result : WhiteLabelItemArrayWrapper = webService.getWhiteLabelLogos(isDark, isDefault)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="restoreWhiteLabelLogoText"></a>
# **restoreWhiteLabelLogoText**
> BooleanWrapper restoreWhiteLabelLogoText (kotlin.Boolean isDark, kotlin.Boolean isDefault)

Clears the logo text of the current portal. The portal then shows the built-in `ONLYOFFICE` again. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  Unlike the save call, it works without a plan that includes customization. The call cannot be undone. To get  the old text back, save it again. You can repeat the call, and it returns `true` each time. It does not change  logo images. To reset them, use `PUT api/2.0/settings/whitelabel/logos/restore`. With `isDefault=true`, the  call clears the installation-wide default text instead. Only a self-hosted installation without limited space  access allows this. Elsewhere the call returns 403.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-white-label-logo-text/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isDark** | **kotlin.Boolean**| Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. | [optional] |
| **isDefault** | **kotlin.Boolean**| Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. | [optional] |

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val isDark : kotlin.Boolean = true // kotlin.Boolean | Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image.
val isDefault : kotlin.Boolean = true // kotlin.Boolean | Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.restoreWhiteLabelLogoText(isDark, isDefault)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="restoreWhiteLabelLogos"></a>
# **restoreWhiteLabelLogos**
> BooleanWrapper restoreWhiteLabelLogos (kotlin.Boolean isDark, kotlin.Boolean isDefault)

Deletes all logo images of the current portal and brings back the built-in ones. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. Unlike  the save calls, it works without a plan that includes customization. The call deletes the stored image files,  so it cannot be undone. To get the images back, upload them again with  `POST api/2.0/settings/whitelabel/logos/save`. You can repeat the call, and it returns `true` each time. It  resets all slots together, not one by one. For a portal, it also resets the logo of older letter templates. It  does not change the logo text. To reset the text, use `PUT api/2.0/settings/whitelabel/logotext/restore`. With  `isDefault=true`, the call resets the installation-wide default logos instead. Only a self-hosted installation  without limited space access allows this. Elsewhere the call returns 403.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-white-label-logos/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isDark** | **kotlin.Boolean**| Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. | [optional] |
| **isDefault** | **kotlin.Boolean**| Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. | [optional] |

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val isDark : kotlin.Boolean = true // kotlin.Boolean | Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image.
val isDefault : kotlin.Boolean = true // kotlin.Boolean | Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.restoreWhiteLabelLogos(isDark, isDefault)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="saveAdditionalWhiteLabelSettings"></a>
# **saveAdditionalWhiteLabelSettings**
> BooleanWrapper saveAdditionalWhiteLabelSettings (AdditionalWhiteLabelSettingsRequestDto additionalWhiteLabelSettingsRequestDto)

Changes which help and community resources the interface shows. The `settings` object replaces the whole set,  so send every flag. The call stores a missing flag as `false`. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. Only a self-hosted installation  without limited space access allows the call. Elsewhere, including a SaaS portal, it returns 403. If the plan  has no customization or the installation hides branding, the call returns 402. The flags apply to the whole  installation and reach all its portals. They control only whether entries show, not their addresses. The call  changes data and returns `true`. You can repeat it with the same body. To undo the call, use  `DELETE api/2.0/settings/rebranding/additional`. If `settings` is missing, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-additional-white-label-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **additionalWhiteLabelSettingsRequestDto** | [**AdditionalWhiteLabelSettingsRequestDto**](AdditionalWhiteLabelSettingsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val additionalWhiteLabelSettingsRequestDto : AdditionalWhiteLabelSettingsRequestDto =  // AdditionalWhiteLabelSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.saveAdditionalWhiteLabelSettings(additionalWhiteLabelSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="saveCompanyWhiteLabelSettings"></a>
# **saveCompanyWhiteLabelSettings**
> BooleanWrapper saveCompanyWhiteLabelSettings (CompanyWhiteLabelSettingsRequestDto companyWhiteLabelSettingsRequestDto)

Changes the company details that the About page and letters show as the vendor. The `settings` object replaces  the whole set, so send every field. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. Only a self-hosted installation without limited space access  allows the call. Elsewhere, including a SaaS portal, it returns 403. If the plan has no customization or the  installation hides branding, the call returns 402. The details apply to the whole installation and reach all  its portals. The call always stores `isLicensor` as `false`. It stores `hideAbout` only if the plan includes  branding. The call changes data and returns `true`. You can repeat it with the same body. To undo the call,  use `DELETE api/2.0/settings/rebranding/company`. The call returns 400 if `settings`, `email`, or `site` is  missing or not valid.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-company-white-label-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **companyWhiteLabelSettingsRequestDto** | [**CompanyWhiteLabelSettingsRequestDto**](CompanyWhiteLabelSettingsRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val companyWhiteLabelSettingsRequestDto : CompanyWhiteLabelSettingsRequestDto =  // CompanyWhiteLabelSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.saveCompanyWhiteLabelSettings(companyWhiteLabelSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="saveWhiteLabelLogoText"></a>
# **saveWhiteLabelLogoText**
> BooleanWrapper saveWhiteLabelLogoText (kotlin.Boolean isDark, kotlin.Boolean isDefault, WhiteLabelRequestDto whiteLabelRequestDto)

Changes the logo text of the current portal. The portal shows it next to or instead of a logo, on the login  page, in editors, and in letters. The call reads only `logoText` from the body. An empty or blank text, or  `ONLYOFFICE` itself, clears the setting. This has the same effect as  `PUT api/2.0/settings/whitelabel/logotext/restore`. Requires the EditPortalSettings permission, which the  portal owner and DocSpace admins have. Other callers get 403. If the plan has no customization or the  installation hides branding, the call returns 402. The call changes data and returns `true`. You can repeat it  with the same body. It does not change logo images and does not draw the text into them. With  `isDefault=true`, the call changes the installation-wide default text instead. Only a self-hosted installation  without limited space access allows this. Elsewhere the call returns 403. If the text is too long, the call  returns 400. To read the text, use `GET api/2.0/settings/whitelabel/logotext`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-white-label-logo-text/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isDark** | **kotlin.Boolean**| Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. | [optional] |
| **isDefault** | **kotlin.Boolean**| Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. | [optional] |
| **whiteLabelRequestDto** | [**WhiteLabelRequestDto**](WhiteLabelRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val isDark : kotlin.Boolean = true // kotlin.Boolean | Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image.
val isDefault : kotlin.Boolean = true // kotlin.Boolean | Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403.
val whiteLabelRequestDto : WhiteLabelRequestDto =  // WhiteLabelRequestDto | 

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.saveWhiteLabelLogoText(isDark, isDefault, whiteLabelRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="saveWhiteLabelSettings"></a>
# **saveWhiteLabelSettings**
> BooleanWrapper saveWhiteLabelSettings (kotlin.Boolean isDark, kotlin.Boolean isDefault, WhiteLabelRequestDto whiteLabelRequestDto)

Replaces logo images of the current portal. The portal shows them on the login page, in the menu, in editors,  and in letters. Each `logo` entry names a slot by its `type` number from  `GET api/2.0/settings/whitelabel/logos`. A slot left out of the request keeps its image. Only slots 1, 2, 6,  7, and 8 have a dark image. For other slots, the call ignores `dark`. Saving slot 2 also rebuilds the  notification logo, slot 8, from the light image. The call reads only `logo` from the body. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. If the  plan has no customization or the installation hides branding, the call returns 402. To check this first, use  `GET api/2.0/settings/enablewhitelabel`. The call changes data and returns `true`. You can repeat it with  base64 images. The call deletes a used temporary file, so a repeat must send that image again. To undo the  call, use `PUT api/2.0/settings/whitelabel/logos/restore`. With `isDefault=true`, the call changes the  installation-wide default logos instead. Only a self-hosted installation without limited space access allows  this. Elsewhere the call returns 403. The call also returns 400 if `logoText` is too long, although it does  not store the text. To upload image files, use `POST api/2.0/settings/whitelabel/logos/savefromfiles`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-white-label-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isDark** | **kotlin.Boolean**| Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. | [optional] |
| **isDefault** | **kotlin.Boolean**| Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. | [optional] |
| **whiteLabelRequestDto** | [**WhiteLabelRequestDto**](WhiteLabelRequestDto.md)|  | [optional] |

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val isDark : kotlin.Boolean = true // kotlin.Boolean | Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image.
val isDefault : kotlin.Boolean = true // kotlin.Boolean | Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403.
val whiteLabelRequestDto : WhiteLabelRequestDto =  // WhiteLabelRequestDto | 

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.saveWhiteLabelSettings(isDark, isDefault, whiteLabelRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="saveWhiteLabelSettingsFromFiles"></a>
# **saveWhiteLabelSettingsFromFiles**
> BooleanWrapper saveWhiteLabelSettingsFromFiles (kotlin.Boolean isDark, kotlin.Boolean isDefault)

Replaces logo images of the current portal with files from a `multipart/form-data` request. The call ignores  form field names and reads each file name instead. A file name starts with the slot `type` number from  `GET api/2.0/settings/whitelabel/logos`. It ends with the image extension, as in `2.png`. A name that contains  `dark`, as in `2.dark.png`, sets the dark image of the slot. Only slots 1, 2, 6, 7, and 8 have a dark image.  For other slots, the call skips dark files. Slots without a file keep their image. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. A  request without files also returns 403. If the plan has no customization or the installation hides branding,  the call returns 402. The call changes data and returns `true`. You can repeat it with the same files. To undo  the call, use `PUT api/2.0/settings/whitelabel/logos/restore`. With `isDefault=true`, the call changes the  installation-wide default logos instead. Only a self-hosted installation without limited space access allows  this. Elsewhere the call returns 403. To send images as base64, use  `POST api/2.0/settings/whitelabel/logos/save`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-white-label-settings-from-files/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **isDark** | **kotlin.Boolean**| Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. | [optional] |
| **isDefault** | **kotlin.Boolean**| Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. | [optional] |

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
val webService = apiClient.createWebservice(RebrandingApi::class.java)
val isDark : kotlin.Boolean = true // kotlin.Boolean | Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image.
val isDefault : kotlin.Boolean = true // kotlin.Boolean | Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.saveWhiteLabelSettingsFromFiles(isDark, isDefault)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

