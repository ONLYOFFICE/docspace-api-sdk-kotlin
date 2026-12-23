
# QuotaUsageDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **tenantId** | **kotlin.Int** | The ID of the portal. |  [optional] |
| **tenantAlias** | **kotlin.String** | The short name of the portal. |  [optional] |
| **tenantDomain** | **kotlin.String** | The domain name of the portal: the custom domain if one is mapped to the portal. |  [optional] |
| **storageSize** | **kotlin.Long** | The storage limit of the portal, in bytes. 9223372036854775807 if the plan sets no limit. |  [optional] |
| **usedSize** | **kotlin.Long** | The storage the portal uses, in bytes. |  [optional] |
| **maxRoomAdminsCount** | **kotlin.Int** | The largest allowed number of paid users: the owner, DocSpace admins and room admins.  2147483647 if the plan sets no limit. |  [optional] |
| **roomAdminCount** | **kotlin.Int** | The number of paid users: the owner, DocSpace admins and room admins. Disabled accounts are not counted. |  [optional] |
| **maxUsers** | **kotlin.Long** | The largest allowed number of guests. -1 means no limit. |  [optional] |
| **usersCount** | **kotlin.Long** | The number of guests. Disabled accounts are not counted, and neither are accounts of the user type. |  [optional] |
| **maxRoomsCount** | **kotlin.Int** | The largest allowed number of rooms. -1 means no limit. |  [optional] |
| **roomsCount** | **kotlin.Int** | The number of rooms, form rooms and private rooms included.  Archived rooms, room templates and the rooms counted in `aiAgentsCount` are left out. |  [optional] |
| **maxAIAgentsCount** | **kotlin.Int** | The largest allowed value of `aiAgentsCount`. -1 means no limit. |  [optional] |
| **aiAgentsCount** | **kotlin.Int** | The number of AI projects, Knowledge rooms and Instructions rooms.  The agents of the AI Agents section are not counted. |  [optional] |



