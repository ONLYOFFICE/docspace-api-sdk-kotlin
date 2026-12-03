
# FileShareLink

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | [**java.util.UUID**](java.util.UUID.md) | The identifier of the link, the one to send back as `linkId` to change or delete it. |  [optional] |
| **title** | **kotlin.String** | The name the link is listed under, which its author is free to choose and to leave empty. |  [optional] |
| **shareLink** | **kotlin.String** | The shortened address to hand out. Opening it is what turns the link into access; the address stays the same  while the link exists. |  [optional] |
| **expirationDate** | [**ApiDateTime**](ApiDateTime.md) | The moment the link stops working, written with the offset of the portal time zone. Null when the link was  left without an end. |  [optional] |
| **linkType** | [**LinkType**](LinkType.md) | Which of the two jobs the link does: letting somebody into the room as a member, or handing out the entry  itself. The counters of uses are filled in for the first kind only. |  [optional] |
| **password** | **kotlin.String** | The password a visitor has to send before the link resolves, readable only by those who may manage the link.  Empty when the link asks for none. |  [optional] |
| **passwordRequired** | **kotlin.Boolean** | For an external link of an item in a private room, whether its visitor has to type a password. Such a link  never has `password`: the password stays in the browser of whoever set it. Null on every other link. |  [optional] |
| **linkPublicKey** | **kotlin.String** | For an external link of an item in a private room, the public X25519 key of the link as base64 of 32 bytes: the  key that file keys are wrapped for when they are issued to the link. Null on every other link. |  [optional] |
| **linkSecretWrap** | [**LinkSecretWrapDto**](LinkSecretWrapDto.md) | For an external link of an item in a private room: the link's secret wrapped for the caller, who manages the  room's links. Null when no manager has wrapped it for the caller yet, and on every other link. |  [optional] |
| **managersWithoutLinkSecretWrap** | [**kotlin.collections.List&lt;java.util.UUID&gt;**](java.util.UUID.md) | For an external link of an item in a private room: the room owner and room managers the link's secret is not  wrapped for, ordered by id; a manager who has the address can wrap it for them. Empty when every one has a wrap,  null on every other link. |  [optional] |
| **denyDownload** | **kotlin.Boolean** | Whether visitors coming through this link may only read the entry in the editor and not download or print it. |  [optional] |
| **isExpired** | **kotlin.Boolean** | Whether the moment in `expirationDate` has already passed, which leaves the link in place but refuses  everybody who opens it. |  [optional] |
| **primary** | **kotlin.Boolean** | Whether this is the one link the entry always keeps: a public or a form-filling room is given it at creation,  and deleting it there only makes a new one. |  [optional] |
| **&#x60;internal&#x60;** | **kotlin.Boolean** | Whether the visitor has to sign in to the portal before the link resolves, as opposed to it being open to  anybody who has the address. |  [optional] |
| **requestToken** | **kotlin.String** | The key that stands for this link in the calls that resolve it, such as `GET api/2.0/files/share/{key}`. It is  filled in for links that hand out the entry, and empty for the ones that invite into a room. |  [optional] |
| **maxUseCount** | **kotlin.Int** | How many accounts may still join the room through this invitation link in total. Null on a link that hands out  the entry, where nothing is counted. |  [optional] |
| **currentUseCount** | **kotlin.Int** | How many accounts have already joined through this invitation link. Once it reaches `maxUseCount` the link  stops letting anybody else in. Null on a link that hands out the entry. |  [optional] |



