
# AiQueueMessagesRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **queueId** | **kotlin.String** | The `queueId` of the running round's request: `send-with-stream`, `approve-tool-call` or `deny-tool-call`. |  |
| **messages** | [**kotlin.collections.List&lt;AiQueueMessagesRequestMessagesInner&gt;**](AiQueueMessagesRequestMessagesInner.md) | The messages queued since the round's request left, oldest first. Each is a user message with text or an attachment, at most 5 file and 5 image parts. |  |



