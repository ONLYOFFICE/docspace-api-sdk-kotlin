
# EncryptionKeyDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | [**java.util.UUID**](java.util.UUID.md) | Names the pair inside its owner's key set. Pass it back to rotate the pair or to delete it; the all-zero value  belongs to a client that stores its keys without sending an identifier. |  [optional] |
| **userId** | [**java.util.UUID**](java.util.UUID.md) | The member the pair belongs to. In the key set of a room or of a file this is how the caller tells its own  entries, the ones carrying a private half, from those of the other members. |  [optional] |
| **date** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | When this key material was written. Rotating the pair refreshes it, so it dates the material that is being  reported rather than the first appearance of the identifier. A pair stored before key sets existed (the one with  the all-zero identifier) has no recorded date and reports `0001-01-01T00:00:00` until it is rotated. The entry  of a link (`isLink` true) has no date of its own and reports the time of the answer. |  [optional] |
| **publicKey** | **kotlin.String** | The public half of the pair, the half a client encrypts file keys with. A pair whose public half is missing  is treated as no access and left out of a room's or a file's key set. |  [optional] |
| **privateKeyEnc** | **kotlin.String** | The private half, encrypted with its owner's password. It is filled in only when the pair belongs to the  calling user; on another member's entry it comes back empty, because the private half is not handed out. |  [optional] |
| **cryptoEngineId** | **kotlin.String** | The crypto engine this material was issued for, as a braced GUID. The engine is portal-wide, so the same value  comes back for every key of every member. |  [optional] |
| **isLink** | **kotlin.Boolean** | True when the entry is an external link of a private room or of an item in it, not a member's key. Then  `id` and `userId` are the link's id, `publicKey` is its public key, and there is never a private half. A client  wraps the key of a file for each link that covers the file. The field is absent for a member's key. |  [optional] |
| **fileKeyEnc** | **kotlin.String** | The key of the file, wrapped for the link by the member who issued it. It is present only on the link entry that  a visitor of a link gets for a file. Null means that no member has wrapped the key for the link yet, so the file  cannot be opened through the link for now. |  [optional] |



