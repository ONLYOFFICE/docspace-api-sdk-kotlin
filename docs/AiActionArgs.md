
# AiActionArgs

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **tools** | [**kotlin.collections.List&lt;AiMCPItem&gt;**](AiMCPItem.md) | Extra tools offered to the model for this request. |  [optional] |
| **isReasoning** | **kotlin.Boolean** | Legacy extended-thinking switch; stands for `medium`. `reasoningLevel` wins when both are set. |  [optional] |
| **reasoningLevel** | [**AiReasoningLevel**](AiReasoningLevel.md) | Depth of extended thinking for the round; providers clamp it to what the model accepts. |  [optional] |
| **prompt** | [**AiActionArgsPrompt**](AiActionArgsPrompt.md) |  |  [optional] |
| **toolInstructions** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** | Usage notes of the MCP servers the caller holds the connection to, keyed by server type; folded into the system prompt as advisory text. |  [optional] |
| **contextRooms** | [**kotlin.collections.List&lt;AiContextRoomRef&gt;**](AiContextRoomRef.md) | Instructions rooms connected to the chat as context, each with the skills the round may use. |  [optional] |
| **knowledgeRooms** | [**kotlin.collections.List&lt;AiKnowledgeRoomRef&gt;**](AiKnowledgeRoomRef.md) | Knowledge rooms connected to the chat; the knowledge search tool of the round is limited to them. Each `id` has to be a DocSpace room id. The first 20 distinct ids are used and any further entry is ignored. |  [optional] |
| **knowledgeRoom** | [**AiKnowledgeRoomRef**](AiKnowledgeRoomRef.md) | A single knowledge room, as an older client sends it. Read only when `knowledgeRooms` is absent; send `knowledgeRooms` instead. |  [optional] |
| **folderContexts** | [**kotlin.collections.List&lt;AiFolderContextRef&gt;**](AiFolderContextRef.md) | The folders and rooms connected to the chat as the round's data sources. Each is read again under the caller's credentials, so only its `id` is trusted; one that is gone or that the caller cannot read is left out. The first 20 distinct ids are used and any further entry is ignored. |  [optional] |
| **folderContext** | [**AiFolderContextRef**](AiFolderContextRef.md) | A single data source, as an older client sends it. Read as a list of one when `folderContexts` is absent; send `folderContexts` instead. |  [optional] |
| **entityId** | **kotlin.String** | The entry the round is attributed to. A hint, resolved against the caller's own access. |  [optional] |



