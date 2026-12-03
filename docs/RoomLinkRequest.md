
# RoomLinkRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **linkId** | [**java.util.UUID**](java.util.UUID.md) | Which link to change, taken from `GET api/2.0/files/rooms/{id}/links`. Leaving it out creates a link, and an  identifier the room does not know creates a link carrying that identifier. |  [optional] |
| **access** | [**FileShare**](FileShare.md) | What whoever opens the link may do in the room. The value 0 revokes the link instead of changing it, and the  levels a room accepts depend on its kind. |  [optional] |
| **expirationDate** | [**ApiDateTime**](ApiDateTime.md) | When the link stops working, written with the offset of the portal time zone. A date already past is ignored  for an external link and refused for an invitation link, and a date further ahead than the portal  allows is refused as well; leaving it out means the link does not expire. |  [optional] |
| **&#x60;internal&#x60;** | **kotlin.Boolean** | Whether the external link works only for people already signed in to the portal. With it off the link opens  the room for anyone who has the address, subject to the password. |  [optional] |
| **title** | **kotlin.String** | The name the link is shown under in the room. An empty value is accepted and the portal names the link itself,  so the answer is what tells the caller the name in use. |  [optional] |
| **linkType** | [**LinkType**](LinkType.md) | Which kind of link to create: an invitation link makes whoever opens it a member of the room, while an  external link opens the room without an account. It is fixed when the link is created and is ignored on later  changes. |  [optional] |
| **password** | **kotlin.String** | The password an external link asks for before it opens the room. An empty value leaves the link open to anyone  who has the address, and the password is never returned when links are listed. |  [optional] |
| **linkPublicKey** | **kotlin.String** | For an item of a private room: the public X25519 key of the link, made by the creator's browser, as base64 of  32 bytes. |  [optional] |
| **linkPrivateKeyEnc** | **kotlin.String** | For an item of a private room: the private key of the link, sealed by the creator's browser under the secret that  stays after `#` in the link's address, and with the password when the link has one. |  [optional] |
| **linkProofHash** | **kotlin.String** | For an item of a private room: SHA-256 of the proof value derived from the link's secret, as base64 of 32 bytes. |  [optional] |
| **passwordRequired** | **kotlin.Boolean** | For an item of a private room: whether a visitor has to type a password, which never reaches the server. |  [optional] |
| **linkSecretWraps** | [**kotlin.collections.List&lt;LinkSecretWrapRequest&gt;**](LinkSecretWrapRequest.md) | For an item of a private room: the link's secret wrapped by the browser for the room owner and room managers,  one wrap per user, so that each of them can copy the full address later. |  [optional] |
| **denyDownload** | **kotlin.Boolean** | Whether people arriving through the link are stopped from downloading and printing what they open. They can  still read the documents in the editor. |  [optional] |
| **maxUseCount** | **kotlin.Int** | How many people an invitation link may still let in before it stops working. A value below the number of  people who already used it is refused, and leaving it out puts no ceiling on the link. |  [optional] |
| **currentUseCount** | **kotlin.Int** | How many people have already joined through this invitation link. The value is kept by the portal: it is  reported back when links are listed and anything sent here is ignored. |  [optional] |



