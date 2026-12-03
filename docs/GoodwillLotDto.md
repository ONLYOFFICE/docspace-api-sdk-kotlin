
# GoodwillLotDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **operationId** | **kotlin.Long** | The ID of the accounting operation that credited the bonus; it tells apart two credits of the same amount and  date. |  [optional] |
| **amount** | **kotlin.Double** | The amount credited, in `currency`. It does not fall as the bonus is spent; `remaining` does. |  [optional] |
| **remaining** | **kotlin.Double** | The part of `amount` that is left to spend, in `currency`. |  [optional] |
| **currency** | **kotlin.String** | The three-character ISO 4217 currency symbol of `amount` and `remaining`. |  [optional] |
| **date** | [**ApiDateTime**](ApiDateTime.md) | The date and time the bonus was credited. It carries its own offset. |  [optional] |
| **expiresAt** | [**ApiDateTime**](ApiDateTime.md) | The date and time after which whatever is left of the bonus can no longer be spent. It carries its own offset.  Null for a bonus that never expires. |  [optional] |



