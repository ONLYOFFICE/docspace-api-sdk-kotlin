
# PortalRemovalResponseDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **tenant** | [**TenantResponseDto**](TenantResponseDto.md) | The portal the request names. |  [optional] |
| **removed** | **kotlin.Boolean** | True if the portal is removed: its setup wizard was not completed yet. False if the portal still works  and was asked to send its owner a letter with the removal instructions. A failure to send is not reported. |  [optional] |



