
# TenantResponseDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **created** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | Gets the date and time when the tenant was created, in UTC. |  |
| **domain** | **kotlin.String** | Gets the tenant domain name. |  |
| **industry** | [**TenantIndustry**](TenantIndustry.md) | Gets the industry type associated with the tenant.  Represents the business or organizational sector that the tenant operates in. |  |
| **language** | **kotlin.String** | Gets the language code of the tenant. |  |
| **name** | **kotlin.String** | Gets or sets the name of the tenant. |  |
| **ownerId** | [**java.util.UUID**](java.util.UUID.md) | Gets the unique identifier of the tenant owner. |  |
| **portalName** | **kotlin.String** | Gets the portal alias name used to identify and access the tenant.  This is the subdomain or unique identifier portion of the portal URL. |  |
| **status** | **kotlin.String** | Gets the tenant status. |  |
| **tenantId** | **kotlin.Int** | Gets the unique identifier of the tenant. |  |
| **timeZoneId** | **kotlin.String** | Gets or initializes the IANA time zone identifier for the tenant. |  |
| **timeZoneName** | **kotlin.String** | Gets the display name of the tenant's time zone. |  |
| **customQuota** | **kotlin.Long** | Gets the custom quota value for the tenant in bytes.  Returns -1 if the quota is unlimited (when MaxTotalSize is long.MaxValue).  Returns the custom quota if it's enabled and less than or equal to the tariff's maximum total size.  Otherwise, returns the tariff's maximum total size. |  |
| **mappedDomain** | **kotlin.String** | Gets or initializes the custom domain name that is mapped to this tenant. |  [optional] |
| **hostedRegion** | **kotlin.String** | Gets or initializes the region where the tenant is hosted. |  [optional] |
| **paymentId** | **kotlin.String** | Gets or sets the unique identifier for the payment associated with the tenant. |  [optional] |
| **partnerId** | **kotlin.String** | Gets or initializes the identifier of the partner associated with the tenant. |  [optional] |
| **quotaUsage** | [**QuotaUsageDto**](QuotaUsageDto.md) | Gets or sets the quota usage information for the tenant.  Contains details about storage, paid users, guests, rooms, AI rooms, and their respective limits.  Filled only when `portal/get` is called with `statistics` set to true; missing otherwise. |  [optional] |
| **owner** | [**TenantOwnerDto**](TenantOwnerDto.md) | Gets or initializes the tenant owner information.  Filled only when `portal/get` is called with `statistics` set to true; missing otherwise.  Also missing if the account of the owner is not found. |  [optional] |
| **wizardSettings** | [**TenantWizardSettingsDto**](TenantWizardSettingsDto.md) | Gets or initializes the wizard settings for the tenant.  Contains the completion status of the setup wizard and its date.  Filled only when `portal/get` is called with `statistics` set to true; missing otherwise. |  [optional] |



