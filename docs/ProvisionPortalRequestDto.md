
# ProvisionPortalRequestDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **provisionProvider** | [**ProvisionProviderDto**](ProvisionProviderDto.md) | The OAuth provider configuration. |  |
| **portalName** | **kotlin.String** | The portal name. |  [optional] |
| **tenantId** | **kotlin.Int** | The tenant ID. |  [optional] |
| **affiliateId** | **kotlin.String** | The affiliate ID. |  [optional] |
| **partnerId** | **kotlin.String** | The partner ID. |  [optional] |
| **campaign** | **kotlin.String** | The portal campaign. |  [optional] |
| **firstName** | **kotlin.String** | The first name of the portal owner. |  [optional] |
| **email** | **kotlin.String** | The email address of the portal owner. |  [optional] |
| **industry** | **kotlin.Int** | The tenant industry. |  [optional] |
| **language** | **kotlin.String** | The portal language. |  [optional] |
| **lastName** | **kotlin.String** | The last name of the portal owner. |  [optional] |
| **module** | **kotlin.String** | The name for the storage module to be configured. |  [optional] |
| **password** | **kotlin.String** | The password of the portal owner. |  [optional] |
| **passwordHash** | **kotlin.String** | The password hash. |  [optional] |
| **phone** | **kotlin.String** | The phone numberr of the portal owner. |  [optional] |
| **recaptchaResponse** | **kotlin.String** | The user's response to the CAPTCHA challenge. |  [optional] |
| **recaptchaType** | [**RecaptchaType**](RecaptchaType.md) | The type of CAPTCHA validation used. |  [optional] |
| **region** | **kotlin.String** | The portal region. |  [optional] |
| **awsRegion** | **kotlin.String** | The portal AWS region. |  [optional] |
| **status** | [**TenantStatus**](TenantStatus.md) | The tenant status. |  [optional] |
| **skipWelcome** | **kotlin.Boolean** | Specifies whether to send the welcome email to the user or not. |  [optional] |
| **timeZoneName** | **kotlin.String** | The portal time zone name. |  [optional] |
| **spam** | **kotlin.Boolean** | Specifies if the ONLYOFFICE newsletter is allowed or not. |  [optional] |
| **calls** | **kotlin.Boolean** | Specifies if the calls are available for the current tenant or not. |  [optional] |
| **appKey** | **kotlin.String** | The application key. |  [optional] |
| **limitedAccessSpace** | **kotlin.Boolean** | Specifies whether the access to the space management is limited or not. |  [optional] |
| **thirdPartyProfile** | **kotlin.String** | The serialized third party profile. |  [optional] |
| **provider** | **kotlin.String** | The type of authentication provider (e.g., internal, Google, Azure). |  [optional] |
| **accessToken** | **kotlin.String** | The access token used for authentication with external providers. |  [optional] |
| **codeOAuth** | **kotlin.String** | The authorization code used for obtaining OAuth tokens. |  [optional] |



