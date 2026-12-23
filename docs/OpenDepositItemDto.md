
# OpenDepositItemDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The identifier of the top-up's invoice at the payment provider, for support and for reconciliation with the  bank statement. |  [optional] |
| **status** | [**OpenDepositStatus**](OpenDepositStatus.md) | The state of this one top-up: `Processing` while the bank settles it, `ActionRequired` while it waits for the  payer. |  [optional] |
| **amount** | **kotlin.Double** | The amount the top-up adds to the wallet, before tax, in `currency`. Show this amount to the payer rather than  `chargedAmount`. |  [optional] |
| **currency** | **kotlin.String** | The currency of `amount`, as an upper-case three-letter ISO 4217 code. |  [optional] |
| **chargedAmount** | **kotlin.Double** | What the bank actually charges for the top-up, with tax, in `chargedCurrency`. It differs from `amount` for a  taxed or a SEPA payment, and is meant for reconciliation rather than for display. |  [optional] |
| **chargedCurrency** | **kotlin.String** | The currency of `chargedAmount`, as an upper-case three-letter ISO 4217 code. A SEPA transfer is charged in  `EUR` whatever `currency` is. |  [optional] |
| **created** | [**ApiDateTime**](ApiDateTime.md) | When the top-up's invoice was created, as an ISO 8601 timestamp that carries its own offset: that of the  portal's time zone, written as `Z` for a portal in UTC. |  [optional] |
| **url** | **kotlin.String** | The provider's page of the invoice, where the payer can see the payment and, when `status` is `ActionRequired`,  finish it. |  [optional] |



