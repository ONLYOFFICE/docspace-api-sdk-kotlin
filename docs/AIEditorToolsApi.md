# AIEditorToolsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**aiEditorToolsCall**](AIEditorToolsApi.md#aiEditorToolsCall) | **POST** api/2.0/ai/editor-tools/call | Call an editor tool |
| [**aiEditorToolsList**](AIEditorToolsApi.md#aiEditorToolsList) | **GET** api/2.0/ai/editor-tools/list | List editor tools |



<a id="aiEditorToolsCall"></a>
# **aiEditorToolsCall**
> AiEditorToolsCall200Response aiEditorToolsCall (AiEditorToolsCallRequest aiEditorToolsCallRequest)

Executes one DocSpace tool on behalf of the document editor's AI plugin, server-side and under the caller's own credentials, so the browser never holds the transport. `name` has to be exactly one of the tools `GET api/2.0/ai/editor-tools/list` reports (surrounding whitespace is ignored, letter case is not); anything else, including a tool the editor is not allowed to reach, is refused with 400 before anything runs. The result is always returned as a string - a structured result is serialised - because the plugin relays it to the model verbatim. A tool that fails does so inside that string as an error payload rather than as an HTTP status, so check the content before trusting it. The knowledge search runs only over the rooms in `knowledgeRoomIds` - pass the same ones the catalogue was listed with; without them the tool is unknown here.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-editor-tools-call/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiEditorToolsCallRequest** | [**AiEditorToolsCallRequest**](AiEditorToolsCallRequest.md)| The tool to run: `name` from `GET api/2.0/ai/editor-tools/list`, `arguments` matching that tool's input schema, and an optional `entityId` for the room to run it in. | |

### Return type

[**AiEditorToolsCall200Response**](AiEditorToolsCall200Response.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIEditorToolsApi::class.java)
val aiEditorToolsCallRequest : AiEditorToolsCallRequest =  // AiEditorToolsCallRequest | The tool to run: `name` from `GET api/2.0/ai/editor-tools/list`, `arguments` matching that tool's input schema, and an optional `entityId` for the room to run it in.

launch(Dispatchers.IO) {
    val result : AiEditorToolsCall200Response = webService.aiEditorToolsCall(aiEditorToolsCallRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiEditorToolsList"></a>
# **aiEditorToolsList**
> AiEditorToolsList200Response aiEditorToolsList (kotlin.String entityId, kotlin.collections.List<kotlin.Int> knowledgeRoomIds)

Returns the catalogue of DocSpace tools the document editor's AI plugin may offer the model - the same composed set the DocSpace chat sees, minus the two web-search tools the editor already reaches through its own passthrough. `entityId` scopes the catalogue to a room, which decides the room-specific tools it contains. Each entry carries exactly four fields: the tool name, its description, its input schema, and whether calling it requires an approval dialog; nothing else is exposed, because the raw listings of system servers carry transport details that must not reach a browser. The approval flag follows the same policy the chat engine applies, and a read-only tool comes back needing none - execute a tool with `POST api/2.0/ai/editor-tools/call`, which accepts only the names this catalogue reports. `knowledgeRoomIds` names the Knowledge rooms the editor's chat has connected: with at least one of them readable by the caller, and vectorization set up on the portal, the catalogue carries the knowledge search scoped to those rooms, as the DocSpace chat's does for the knowledge bases of its round. `prompt` is the system-prompt fragment the tools ship for this catalogue, the one the DocSpace chat appends to its own system prompt - the knowledge search's instructions among them.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-editor-tools-list/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **entityId** | **kotlin.String**| Room the catalogue is scoped to. Left out for a portal-wide catalogue. | [optional] |
| **knowledgeRoomIds** | [**kotlin.collections.List&lt;kotlin.Int&gt;**](kotlin.Int.md)| Knowledge rooms the editor's chat has connected, one parameter per room. With at least one Knowledge room the caller can read, and vectorization set up on the portal, the catalogue carries the knowledge search, scoped to those rooms. Values that are not positive integer ids are skipped, duplicates count once, and only the first 20 are read. | [optional] |

### Return type

[**AiEditorToolsList200Response**](AiEditorToolsList200Response.md)

### Authorization


Configure bearerAuth:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(AIEditorToolsApi::class.java)
val entityId : kotlin.String = 1234 // kotlin.String | Room the catalogue is scoped to. Left out for a portal-wide catalogue.
val knowledgeRoomIds : kotlin.collections.List<kotlin.Int> = [1234,1235] // kotlin.collections.List<kotlin.Int> | Knowledge rooms the editor's chat has connected, one parameter per room. With at least one Knowledge room the caller can read, and vectorization set up on the portal, the catalogue carries the knowledge search, scoped to those rooms. Values that are not positive integer ids are skipped, duplicates count once, and only the first 20 are read.

launch(Dispatchers.IO) {
    val result : AiEditorToolsList200Response = webService.aiEditorToolsList(entityId, knowledgeRoomIds)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

