
# LinkSecretWrapDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **publicKeyId** | [**java.util.UUID**](java.util.UUID.md) | The id of the reader's public key the secret was wrapped for. When it is not the reader's current key, the wrap  opens only with the earlier private key. |  [optional] |
| **wrap** | **kotlin.String** | The wrapped secret, which the reader's private key opens; the secret completes the address of the link after `#`. |  [optional] |



