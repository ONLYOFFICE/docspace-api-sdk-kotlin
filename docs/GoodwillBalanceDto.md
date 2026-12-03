
# GoodwillBalanceDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **accountNumber** | **kotlin.Int** | The account number. |  [optional] |
| **subAccountNumber** | **kotlin.Int** | The sub-account number. |  [optional] |
| **accountName** | **kotlin.String** | The account name. |  [optional] |
| **accountCurrency** | **kotlin.String** | The account currency. |  [optional] |
| **subAccounts** | [**kotlin.collections.List&lt;SubAccountDto&gt;**](SubAccountDto.md) | A list of sub-accounts. |  [optional] |
| **lastCredit** | [**TransactionInfoDto**](TransactionInfoDto.md) | The most recent credit transaction applied to the account. |  [optional] |
| **lots** | [**kotlin.collections.List&lt;GoodwillLotDto&gt;**](GoodwillLotDto.md) | The bonus credits not spent in full, in the order they are spent. A credit may stay here after its `expiresAt`  until the accounting service writes it off, and is no longer spent then. An empty list means no bonus is left;  null means the accounting service sent no list of credits, and only the sub-account amounts are known. |  [optional] |



