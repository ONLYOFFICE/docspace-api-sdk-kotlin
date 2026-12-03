
# FileLinkRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **linkId** | [**java.util.UUID**](java.util.UUID.md) | The link to rewrite, as reported by `GET api/2.0/files/file/{id}/links`. An identifier that is not yet in use,  the empty one included, creates a link instead. |  [optional] |
| **access** | [**FileShare**](FileShare.md) | The rights the link grants to whoever follows it. The value that denies everything revokes the link. |  [optional] |
| **expirationDate** | [**ApiDateTime**](ApiDateTime.md) | The moment the link stops working, read in the time zone of the portal. A date more than a few years ahead is  rejected as an invalid request; left out, the link does not expire on its own. |  [optional] |
| **title** | **kotlin.String** | The name the link carries in the sharing list of the file, for the people who manage it; it is not shown to  whoever follows the link. |  [optional] |
| **&#x60;internal&#x60;** | **kotlin.Boolean** | Who may follow the link: `true` admits only accounts that are signed in to the portal, `false` admits anybody  who has the address. |  [optional] |
| **primary** | **kotlin.Boolean** | Whether this link becomes the primary link of the file - the one the Copy link action of a client hands out.  A file has one primary link at a time. |  [optional] |
| **denyDownload** | **kotlin.Boolean** | What a visitor may do with the content: `true` leaves them with viewing in the browser, `false` lets them  download and print it as their rights allow. |  [optional] |
| **password** | **kotlin.String** | The secret a visitor has to type before the file opens; left out, the link opens without one. |  [optional] |
| **linkPublicKey** | **kotlin.String** | For an item of a private room: the public X25519 key of the link, made by the creator's browser, as base64 of  32 bytes. |  [optional] |
| **linkPrivateKeyEnc** | **kotlin.String** | For an item of a private room: the private key of the link, sealed by the creator's browser under the secret that  stays after `#` in the link's address, and with the password when the link has one. |  [optional] |
| **linkProofHash** | **kotlin.String** | For an item of a private room: SHA-256 of the proof value derived from the link's secret, as base64 of 32 bytes. |  [optional] |
| **passwordRequired** | **kotlin.Boolean** | For an item of a private room: whether a visitor has to type a password, which never reaches the server. |  [optional] |
| **linkSecretWraps** | [**kotlin.collections.List&lt;LinkSecretWrapRequest&gt;**](LinkSecretWrapRequest.md) | For an item of a private room: the link's secret wrapped by the browser for the room owner and room managers,  one wrap per user, so that each of them can copy the full address later. |  [optional] |



