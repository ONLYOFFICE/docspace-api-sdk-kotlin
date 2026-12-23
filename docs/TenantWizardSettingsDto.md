
# TenantWizardSettingsDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **completed** | **kotlin.Boolean** | False while the setup wizard waits for the owner. True if the owner completed it, or the portal was  registered without it. |  [optional] |
| **lastModified** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The date and time when the state was saved, in UTC, while `completed` is false. If `completed` is true, no state  is stored, and this is the time when the server read it, not the time of completion. The first portal of a new  server installation has no saved date until then: 0001-01-01T00:00:00Z. |  [optional] |



