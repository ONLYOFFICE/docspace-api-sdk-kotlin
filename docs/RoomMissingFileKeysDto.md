
# RoomMissingFileKeysDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **userId** | [**java.util.UUID**](java.util.UUID.md) | The user the keys are missing for. |  |
| **fileIds** | **kotlin.collections.List&lt;kotlin.Int&gt;** | The encrypted files that hold no key for this user, anywhere in the room. Never empty: a user who has every key  is not listed at all. |  |
| **isLink** | **kotlin.Boolean** | True when `userId` is the id of an external link, not of a user. Its `fileIds` are then the encrypted files the  link opens that hold no wrap for it. The field is absent for a user. |  [optional] |



