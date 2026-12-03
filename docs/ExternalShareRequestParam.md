
# ExternalShareRequestParam

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **password** | **kotlin.String** | The password chosen by the member who shared the entry, spelled exactly as they typed it. It is compared  against the stored value and never returned back; a mismatch is reported through the answer's status instead  of an error. |  [optional] |
| **proof** | **kotlin.String** | For a link of an item of a private room, in place of `password`: the ordinary base64 of the 32 bytes that the  visitor's page derives from the link's secret, and from the password when the link has one. |  [optional] |



