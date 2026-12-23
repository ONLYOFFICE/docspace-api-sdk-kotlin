
# DocumentServerLicenseDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **originalLicense** | **kotlin.String** | The text of the license file. Missing if only the license fields are known. |  [optional] |
| **branding** | **kotlin.Boolean** | Whether the license allows branding. |  [optional] |
| **customization** | **kotlin.Boolean** | Whether the license allows customization. |  [optional] |
| **timeLimited** | **kotlin.Boolean** | The `timelimited` flag of the license. It can be false for a license that has an end date, such as a trial. |  [optional] |
| **startDate** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The date when the license starts, in UTC. |  [optional] |
| **endDate** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The date when the license ends, in UTC. |  [optional] |
| **trial** | **kotlin.Boolean** | Whether the license is a trial. |  [optional] |
| **customerId** | **kotlin.String** | The ID of the customer that owns the license. |  [optional] |
| **resourceKey** | **kotlin.String** | The key that identifies the license. |  [optional] |
| **usersCount** | **kotlin.Int** | The number of users the license allows. 0 if the license does not count users. |  [optional] |
| **usersExpire** | **kotlin.Int** | The number of days after which a user frees the place in the license. |  [optional] |
| **connections** | **kotlin.Int** | The number of simultaneous connections the license allows. 0 if the license does not count them. |  [optional] |
| **signature** | **kotlin.String** | The signature of the license. |  [optional] |
| **docspaceDev** | **kotlin.Boolean** | The `docspace_dev` flag of the license. False if the license has no such flag, which can be the case for  a Docs Developer license too. |  [optional] |
| **advancedApi** | **kotlin.Boolean** | Whether the license allows the Automation API. |  [optional] |



