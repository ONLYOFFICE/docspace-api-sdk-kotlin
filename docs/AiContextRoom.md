
# AiContextRoom

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The room ID. |  |
| **name** | **kotlin.String** | The room title. |  |
| **path** | **kotlin.String** | Where the folder sits, as the host shows it (My documents / Reports): a folder's pill names it in full. |  [optional] |
| **kind** | [**AiContextRoomKind**](AiContextRoomKind.md) | Whether a connected data source is a room or a folder, for a host that tells them apart: the composer draws its icon and words its remove control by it. Optional - an entry without one (saved before the field existed, or from a host that does not say) is drawn as a folder. |  [optional] |



