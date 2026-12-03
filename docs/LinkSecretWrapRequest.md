
# LinkSecretWrapRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **userId** | [**java.util.UUID**](java.util.UUID.md) | The room owner or a room manager the wrap is made for. Obtain the managers with `GET api/2.0/files/rooms/{id}/share`. |  [optional] |
| **publicKeyId** | [**java.util.UUID**](java.util.UUID.md) | The id of that user's public key the secret is wrapped for, as `GET api/2.0/privacyroom/{roomId}/access` lists it. |  [optional] |
| **wrap** | **kotlin.String** | The secret of the link wrapped for that public key by the browser. |  [optional] |



