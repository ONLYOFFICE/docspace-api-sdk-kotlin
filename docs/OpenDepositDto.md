
# OpenDepositDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **status** | [**OpenDepositStatus**](OpenDepositStatus.md) | The state of the wallet top-ups that are not finished yet. When one waits for the payer and another is in the  bank, it is `ActionRequired`. |  [optional] |
| **deposits** | [**kotlin.collections.List&lt;OpenDepositItemDto&gt;**](OpenDepositItemDto.md) | The top-ups that are not finished yet, oldest first. It is empty when none is open, which is when `status` is  `None`. |  [optional] |



