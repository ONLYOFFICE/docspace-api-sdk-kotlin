
# LicenseQuotaResponseDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **userQuota** | [**kotlin.collections.Map&lt;kotlin.String, java.time.OffsetDateTime&gt;**](java.time.OffsetDateTime.md) | The users that take a place in the license: the user ID and the date when the place becomes free, in UTC.  Empty if there are none or the Document Server gave no data. |  [optional] |
| **license** | [**DocumentServerLicenseDto**](DocumentServerLicenseDto.md) | The Document Server license. Missing if the Document Server gave no license data. |  [optional] |
| **totalUsers** | **kotlin.Int** | The number of entries in `userQuota`. |  [optional] |
| **portalUsers** | **kotlin.Int** | The number of `userQuota` entries whose ID is a GUID, as the IDs of portal accounts are. |  [optional] |
| **externalUsers** | **kotlin.Int** | The number of `userQuota` entries with any other ID, such as anonymous users of an external link. |  [optional] |
| **licenseTypeByUsers** | **kotlin.Boolean** | True if the license sets a number of users and no number of connections. False in every other case,  also when there is no license data. |  [optional] |



