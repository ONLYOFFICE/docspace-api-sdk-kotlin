# onlyoffice.docspace.api.sdk

The ONLYOFFICE DocSpace SDK for Kotlin is a library that provides tools for integrating and managing DocSpace features within your applications. It simplifies interaction with the DocSpace API by offering ready-to-use methods and models.

For more information, please visit [https://helpdesk.onlyoffice.com/hc/en-us](https://helpdesk.onlyoffice.com/hc/en-us)

## Requires

* Kotlin 1.7.21
* Gradle 7.5

## Build

First, create the gradle wrapper script:

```
gradle wrapper
```

Then, run:

```
./gradlew check assemble
```

This runs all tests and packages the library.

## Features/Implementation Notes

* Supports JSON inputs/outputs, File inputs, and Form inputs.
* Supports collection formats for query parameters: csv, tsv, ssv, pipes.
* Some Kotlin and Java types are fully qualified to avoid conflicts with types defined in OpenAPI definitions.
* Implementation of ApiClient is intended to reduce method counts, specifically to benefit Android targets.

## Documentation for Authorization


Authentication schemes defined for the API:
<a id="cookieAuth"></a>
### cookieAuth

- **Type**: API key
- **API key parameter name**: asc_auth_key
- **Location**: Cookie

<a id="bearerAuth"></a>
### bearerAuth

- **Type**: HTTP Bearer Token authentication

<a id="asc_auth_key"></a>
### asc_auth_key

- **Type**: API key
- **API key parameter name**: asc_auth_key
- **Location**: Cookie

<a id="Basic"></a>
### Basic

- **Type**: HTTP basic authentication

<a id="Bearer"></a>
### Bearer

- **Type**: HTTP Bearer Token authentication (JWT)

<a id="ApiKeyBearer"></a>
### ApiKeyBearer

- **Type**: API key
- **API key parameter name**: ApiKeyBearer
- **Location**: HTTP header

<a id="OAuth2"></a>
### OAuth2

- **Type**: OAuth
- **Flow**: accessCode
- **Authorization URL**: {{authBaseUrl}}/oauth2/authorize
- **Token Url**: {{authBaseUrl}}/oauth2/token
- **Scopes**: 
  - read: Read access to protected resources
  - write: Write access to protected resources

<a id="OpenId"></a>
### OpenId

- **Type**: OpenId Connect
- **OpenId Connect URL**: {{authBaseUrl}}/.well-known/openid-configuration

<a id="x-signature"></a>
### x-signature

- **Type**: API key
- **API key parameter name**: x-signature
- **Location**: Cookie


## Rate Limiting

All API responses may include the following rate limiting headers:

| Header | Description |
|--------|-------------|
| `X-RateLimit-Limit` | Sliding window rate limit: 1500 requests per minute per user/IP. |
| `X-RateLimit-Remaining` | Number of requests remaining in the current sliding window (1500 req/min). Concurrent limits also apply: 50 parallel GET requests, 15 parallel POST/PUT requests. |
| `X-RateLimit-Reset` | Unix timestamp (seconds) when the current sliding window rate limit resets. |
| `Retry-After` | Seconds to wait before retrying. Up to 60s for the sliding window (1500 req/min), up to 86400s for the daily POST/PUT limit (10000/day). |

<a id="documentation-for-api-endpoints"></a>
## Documentation for API Endpoints

All URIs are relative to *https://your-docspace.onlyoffice.com*

### API Endoints tables:

<details>
  <summary>AI</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AIAIApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIAIApi.md#aiapprovetoolcall"><strong>aiApproveToolCall</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/ai/approve-tool-call</td>
        <td>Approve tool call</td>
      </tr>
      <tr>
        <td><a href="docs/AIAIApi.md#aidenytoolcall"><strong>aiDenyToolCall</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/ai/deny-tool-call</td>
        <td>Deny tool call</td>
      </tr>
      <tr>
        <td><a href="docs/AIAIApi.md#aiqueuemessages"><strong>aiQueueMessages</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/ai/queue-messages</td>
        <td>Queue messages for a running reply</td>
      </tr>
      <tr>
        <td><a href="docs/AIAIApi.md#airegeneratestream"><strong>aiRegenerateStream</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/ai/regenerate-stream</td>
        <td>Regenerate stream</td>
      </tr>
      <tr>
        <td><a href="docs/AIAIApi.md#aisend"><strong>aiSend</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/ai/send</td>
        <td>Run an AI action</td>
      </tr>
      <tr>
        <td><a href="docs/AIAIApi.md#aisendcustom"><strong>aiSendCustom</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/ai/send-custom</td>
        <td>Send custom</td>
      </tr>
      <tr>
        <td><a href="docs/AIAIApi.md#aisendwithstream"><strong>aiSendWithStream</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/ai/send-with-stream</td>
        <td>Send with stream</td>
      </tr>
      <tr>
        <td><a href="docs/AIAIApi.md#aisendwithstreamopenai"><strong>aiSendWithStreamOpenAI</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/ai/send-with-stream-openai</td>
        <td>Stream a chat in OpenAI format</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIAssignmentsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIAssignmentsApi.md#aiassignmentsassign"><strong>aiAssignmentsAssign</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/assignments/assign</td>
        <td>Bind a profile to an action</td>
      </tr>
      <tr>
        <td><a href="docs/AIAssignmentsApi.md#aiassignmentsbulkassign"><strong>aiAssignmentsBulkAssign</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/assignments/bulk-assign</td>
        <td>Bulk assign</td>
      </tr>
      <tr>
        <td><a href="docs/AIAssignmentsApi.md#aiassignmentscascadeprofiledelete"><strong>aiAssignmentsCascadeProfileDelete</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/assignments/cascade-profile-delete</td>
        <td>Cascade profile delete</td>
      </tr>
      <tr>
        <td><a href="docs/AIAssignmentsApi.md#aiassignmentsgetallassignments"><strong>aiAssignmentsGetAllAssignments</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/assignments/get-all-assignments</td>
        <td>Get all assignments</td>
      </tr>
      <tr>
        <td><a href="docs/AIAssignmentsApi.md#aiassignmentsgetassignment"><strong>aiAssignmentsGetAssignment</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/assignments/get-assignment</td>
        <td>Get assignment</td>
      </tr>
      <tr>
        <td><a href="docs/AIAssignmentsApi.md#aiassignmentsresolveforaction"><strong>aiAssignmentsResolveForAction</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/assignments/resolve-for-action</td>
        <td>Resolve for action</td>
      </tr>
      <tr>
        <td><a href="docs/AIAssignmentsApi.md#aiassignmentstryresolveforaction"><strong>aiAssignmentsTryResolveForAction</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/assignments/try-resolve-for-action</td>
        <td>Try resolve for action</td>
      </tr>
      <tr>
        <td><a href="docs/AIAssignmentsApi.md#aiassignmentsunassign"><strong>aiAssignmentsUnassign</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/assignments/unassign</td>
        <td>Clear an action's profile</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIAttachmentsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIAttachmentsApi.md#aiattachmentsdelete"><strong>aiAttachmentsDelete</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/attachments/delete</td>
        <td>Delete one attachment</td>
      </tr>
      <tr>
        <td><a href="docs/AIAttachmentsApi.md#aiattachmentsdeletemany"><strong>aiAttachmentsDeleteMany</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/attachments/delete-many</td>
        <td>Delete many</td>
      </tr>
      <tr>
        <td><a href="docs/AIAttachmentsApi.md#aiattachmentsget"><strong>aiAttachmentsGet</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/attachments/get</td>
        <td>Get one attachment</td>
      </tr>
      <tr>
        <td><a href="docs/AIAttachmentsApi.md#aiattachmentsgetmany"><strong>aiAttachmentsGetMany</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/attachments/get-many</td>
        <td>Get many</td>
      </tr>
      <tr>
        <td><a href="docs/AIAttachmentsApi.md#aiattachmentsgetsuggestedquestions"><strong>aiAttachmentsGetSuggestedQuestions</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/attachments/suggested-questions</td>
        <td>Get suggested questions</td>
      </tr>
      <tr>
        <td><a href="docs/AIAttachmentsApi.md#aiattachmentslinktomessage"><strong>aiAttachmentsLinkToMessage</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/attachments/link-to-message</td>
        <td>Link to message</td>
      </tr>
      <tr>
        <td><a href="docs/AIAttachmentsApi.md#aiattachmentssavefile"><strong>aiAttachmentsSaveFile</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/attachments/save-file</td>
        <td>Save file</td>
      </tr>
      <tr>
        <td><a href="docs/AIAttachmentsApi.md#aiattachmentssavefilesmany"><strong>aiAttachmentsSaveFilesMany</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/attachments/save-files-many</td>
        <td>Save files many</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIBYOKApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIBYOKApi.md#aibyokkeysdelete"><strong>aiByokKeysDelete</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/byok/{id}</td>
        <td>Delete a BYOK key</td>
      </tr>
      <tr>
        <td><a href="docs/AIBYOKApi.md#aibyokkeyslist"><strong>aiByokKeysList</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/byok</td>
        <td>List BYOK keys</td>
      </tr>
      <tr>
        <td><a href="docs/AIBYOKApi.md#aibyokkeysset"><strong>aiByokKeysSet</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/byok/{id}</td>
        <td>Set a BYOK key</td>
      </tr>
      <tr>
        <td><a href="docs/AIBYOKApi.md#aibyokproviders"><strong>aiByokProviders</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/byok/providers</td>
        <td>List BYOK providers</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIContextApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIContextApi.md#aicontextgetcontextfolders"><strong>aiContextGetContextFolders</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/context/get-context-folders</td>
        <td>Get context folders</td>
      </tr>
      <tr>
        <td><a href="docs/AIContextApi.md#aicontextgetknowledgefolders"><strong>aiContextGetKnowledgeFolders</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/context/get-knowledge-folders</td>
        <td>Get knowledge folders</td>
      </tr>
      <tr>
        <td><a href="docs/AIContextApi.md#aicontextgetroomskill"><strong>aiContextGetRoomSkill</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/context/get-room-skill</td>
        <td>Get room skill</td>
      </tr>
      <tr>
        <td><a href="docs/AIContextApi.md#aicontextgetroomskills"><strong>aiContextGetRoomSkills</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/context/get-room-skills</td>
        <td>Get room skills</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIEditorToolsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIEditorToolsApi.md#aieditortoolscall"><strong>aiEditorToolsCall</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/editor-tools/call</td>
        <td>Call an editor tool</td>
      </tr>
      <tr>
        <td><a href="docs/AIEditorToolsApi.md#aieditortoolslist"><strong>aiEditorToolsList</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/editor-tools/list</td>
        <td>List editor tools</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIExportApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIExportApi.md#aiexporttexttodocx"><strong>aiExportTextToDocx</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/text-to-docx</td>
        <td>Start markdown export</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIMetadataApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIMetadataApi.md#aimetafill"><strong>aiMetaFill</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/meta/fill</td>
        <td>Fill metadata values</td>
      </tr>
      <tr>
        <td><a href="docs/AIMetadataApi.md#aimetagenerate"><strong>aiMetaGenerate</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/meta/generate</td>
        <td>Generate metadata fields</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIOpenAIPassthroughApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIOpenAIPassthroughApi.md#aiopenaichatcompletions"><strong>aiOpenaiChatCompletions</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/openai/{profileId}/v1/chat/completions</td>
        <td>OpenAI chat completions passthrough</td>
      </tr>
      <tr>
        <td><a href="docs/AIOpenAIPassthroughApi.md#aiopenaiimagesgenerations"><strong>aiOpenaiImagesGenerations</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/openai/{profileId}/v1/images/generations</td>
        <td>OpenAI image generation passthrough</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIPreferencesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIPreferencesApi.md#aipreferencescleardeepmode"><strong>aiPreferencesClearDeepMode</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/preferences/clear-deep-mode</td>
        <td>Clear deep mode</td>
      </tr>
      <tr>
        <td><a href="docs/AIPreferencesApi.md#aipreferencesgetdeepmode"><strong>aiPreferencesGetDeepMode</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/preferences/get-deep-mode</td>
        <td>Get deep mode</td>
      </tr>
      <tr>
        <td><a href="docs/AIPreferencesApi.md#aipreferencesgetreasoninglevel"><strong>aiPreferencesGetReasoningLevel</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/preferences/get-reasoning-level</td>
        <td>Get reasoning level</td>
      </tr>
      <tr>
        <td><a href="docs/AIPreferencesApi.md#aipreferencesgettoolpermissionmode"><strong>aiPreferencesGetToolPermissionMode</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/preferences/get-tool-permission-mode</td>
        <td>Get tool permission mode</td>
      </tr>
      <tr>
        <td><a href="docs/AIPreferencesApi.md#aipreferencesisdeepmodeset"><strong>aiPreferencesIsDeepModeSet</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/preferences/is-deep-mode-set</td>
        <td>Is deep mode set</td>
      </tr>
      <tr>
        <td><a href="docs/AIPreferencesApi.md#aipreferencessetdeepmode"><strong>aiPreferencesSetDeepMode</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/preferences/set-deep-mode</td>
        <td>Set deep mode</td>
      </tr>
      <tr>
        <td><a href="docs/AIPreferencesApi.md#aipreferencessetreasoninglevel"><strong>aiPreferencesSetReasoningLevel</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/preferences/set-reasoning-level</td>
        <td>Set reasoning level</td>
      </tr>
      <tr>
        <td><a href="docs/AIPreferencesApi.md#aipreferencessettoolpermissionmode"><strong>aiPreferencesSetToolPermissionMode</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/preferences/set-tool-permission-mode</td>
        <td>Set tool permission mode</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIProfilesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIProfilesApi.md#aiprofilescreate"><strong>aiProfilesCreate</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/profiles/create</td>
        <td>Create a provider profile</td>
      </tr>
      <tr>
        <td><a href="docs/AIProfilesApi.md#aiprofilesdelete"><strong>aiProfilesDelete</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/profiles/delete</td>
        <td>Delete a provider profile</td>
      </tr>
      <tr>
        <td><a href="docs/AIProfilesApi.md#aiprofilesgetbyid"><strong>aiProfilesGetById</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/profiles/get-by-id</td>
        <td>Get a provider profile</td>
      </tr>
      <tr>
        <td><a href="docs/AIProfilesApi.md#aiprofileslist"><strong>aiProfilesList</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/profiles/list</td>
        <td>List provider profiles</td>
      </tr>
      <tr>
        <td><a href="docs/AIProfilesApi.md#aiprofileslistmodels"><strong>aiProfilesListModels</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/profiles/list-models</td>
        <td>List models</td>
      </tr>
      <tr>
        <td><a href="docs/AIProfilesApi.md#aiprofileslistprovidermodels"><strong>aiProfilesListProviderModels</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/profiles/list-provider-models</td>
        <td>List provider models</td>
      </tr>
      <tr>
        <td><a href="docs/AIProfilesApi.md#aiprofilestestconnection"><strong>aiProfilesTestConnection</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/profiles/test-connection</td>
        <td>Test a profile's provider</td>
      </tr>
      <tr>
        <td><a href="docs/AIProfilesApi.md#aiprofilesupdate"><strong>aiProfilesUpdate</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/profiles/update</td>
        <td>Update a provider profile</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIPromptsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptscreate"><strong>aiPromptsCreate</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/prompts/create</td>
        <td>Save a prompt</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptscreatefolder"><strong>aiPromptsCreateFolder</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/prompts/create-folder</td>
        <td>Create folder</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptsdelete"><strong>aiPromptsDelete</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/prompts/delete</td>
        <td>Delete a saved prompt</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptsdeletefolder"><strong>aiPromptsDeleteFolder</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/prompts/delete-folder</td>
        <td>Delete folder</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptsexport"><strong>aiPromptsExport</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/prompts/export</td>
        <td>Export the prompt library</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptsgetbyid"><strong>aiPromptsGetById</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/prompts/get-by-id</td>
        <td>Get a saved prompt</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptsgetfolderbyid"><strong>aiPromptsGetFolderById</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/prompts/get-folder-by-id</td>
        <td>Get a prompt folder</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptsimportbundle"><strong>aiPromptsImportBundle</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/prompts/import-bundle</td>
        <td>Import bundle</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptslist"><strong>aiPromptsList</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/prompts/list</td>
        <td>List saved prompts</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptslistfolders"><strong>aiPromptsListFolders</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/prompts/list-folders</td>
        <td>List folders</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptsmove"><strong>aiPromptsMove</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/prompts/move</td>
        <td>Move a prompt to a folder</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptsrenamefolder"><strong>aiPromptsRenameFolder</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/prompts/rename-folder</td>
        <td>Rename folder</td>
      </tr>
      <tr>
        <td><a href="docs/AIPromptsApi.md#aipromptsupdate"><strong>aiPromptsUpdate</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/prompts/update</td>
        <td>Update a saved prompt</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AISettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingsget"><strong>aiSettingsGet</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/config</td>
        <td>Get AI settings</td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingsgetdocumentagent"><strong>aiSettingsGetDocumentAgent</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/document-agent/settings</td>
        <td>Get the document agent settings</td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingsgetpluginagent"><strong>aiSettingsGetPluginAgent</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/plugin-agent</td>
        <td>Get the availability of the plugin agent</td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingsgettoolmode"><strong>aiSettingsGetToolMode</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/config/tool-mode</td>
        <td>Get the tool permission mode</td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingsgetuser"><strong>aiSettingsGetUser</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/config/user</td>
        <td>Get user AI settings</td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingsgetvectorization"><strong>aiSettingsGetVectorization</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/config/vectorization</td>
        <td>Get vectorization settings</td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingssetdocumentagent"><strong>aiSettingsSetDocumentAgent</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/document-agent/settings</td>
        <td>Set the document agent settings</td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingssettoolmode"><strong>aiSettingsSetToolMode</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/config/tool-mode</td>
        <td>Set the tool permission mode</td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingssetuser"><strong>aiSettingsSetUser</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/config/user</td>
        <td>Update user AI settings</td>
      </tr>
      <tr>
        <td><a href="docs/AISettingsApi.md#aisettingssetvectorization"><strong>aiSettingsSetVectorization</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/config/vectorization</td>
        <td>Update vectorization settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AISkillsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AISkillsApi.md#aiskillscreate"><strong>aiSkillsCreate</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/skills/create</td>
        <td>Create a skill from the template</td>
      </tr>
      <tr>
        <td><a href="docs/AISkillsApi.md#aiskillsgenerate"><strong>aiSkillsGenerate</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/skills/generate</td>
        <td>Generate a skill</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AITemplatesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AITemplatesApi.md#aitemplatesinstall"><strong>aiTemplatesInstall</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/templates/install</td>
        <td>Install a template</td>
      </tr>
      <tr>
        <td><a href="docs/AITemplatesApi.md#aitemplateslist"><strong>aiTemplatesList</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/templates</td>
        <td>Get the templates</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIThreadsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsappendusermessage"><strong>aiThreadsAppendUserMessage</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/threads/append-user-message</td>
        <td>Append user message</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsclearmessages"><strong>aiThreadsClearMessages</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/threads/clear-messages</td>
        <td>Clear messages</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadscreate"><strong>aiThreadsCreate</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/threads/create</td>
        <td>Create a chat thread</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsdelete"><strong>aiThreadsDelete</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/threads/delete</td>
        <td>Delete a chat thread</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsdeletemessage"><strong>aiThreadsDeleteMessage</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/threads/delete-message</td>
        <td>Delete message</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsgetbyid"><strong>aiThreadsGetById</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/threads/get-by-id</td>
        <td>Get a chat thread</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsgetmessagebyid"><strong>aiThreadsGetMessageById</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/threads/get-message-by-id</td>
        <td>Get one chat message</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadslist"><strong>aiThreadsList</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/threads/list</td>
        <td>List chat threads</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsopenorcreate"><strong>aiThreadsOpenOrCreate</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/threads/open-or-create</td>
        <td>Open or create</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsreadmessages"><strong>aiThreadsReadMessages</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/threads/read-messages</td>
        <td>Read messages</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsregeneratetitle"><strong>aiThreadsRegenerateTitle</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/threads/regenerate-title</td>
        <td>Regenerate title</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsrename"><strong>aiThreadsRename</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/threads/rename</td>
        <td>Rename a chat thread</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadstouch"><strong>aiThreadsTouch</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/threads/touch</td>
        <td>Bump a thread's activity</td>
      </tr>
      <tr>
        <td><a href="docs/AIThreadsApi.md#aithreadsupdatemessage"><strong>aiThreadsUpdateMessage</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/threads/update-message</td>
        <td>Update message</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIToolsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolsaddcustomserver"><strong>aiToolsAddCustomServer</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/tools/add-custom-server</td>
        <td>Add custom server</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolsgetallowalways"><strong>aiToolsGetAllowAlways</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/tools/get-allow-always</td>
        <td>Get allow always</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolsgetcustomserver"><strong>aiToolsGetCustomServer</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/tools/get-custom-server</td>
        <td>Get custom server</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolsgetdisabled"><strong>aiToolsGetDisabled</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/tools/get-disabled</td>
        <td>Get disabled</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolsisallowalways"><strong>aiToolsIsAllowAlways</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/tools/is-allow-always</td>
        <td>Is allow always</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolsistooldisabled"><strong>aiToolsIsToolDisabled</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/tools/is-tool-disabled</td>
        <td>Is tool disabled</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolslistcustomservers"><strong>aiToolsListCustomServers</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/tools/list-custom-servers</td>
        <td>List custom servers</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolslistsystemtools"><strong>aiToolsListSystemTools</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/tools/list-system-tools</td>
        <td>List system tools</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolsremovecustomserver"><strong>aiToolsRemoveCustomServer</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/tools/remove-custom-server</td>
        <td>Remove custom server</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolsreplaceallcustomservers"><strong>aiToolsReplaceAllCustomServers</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/tools/replace-all-custom-servers</td>
        <td>Replace all custom servers</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolssetallowalways"><strong>aiToolsSetAllowAlways</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/tools/set-allow-always</td>
        <td>Set allow always</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolssetdisabled"><strong>aiToolsSetDisabled</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/tools/set-disabled</td>
        <td>Set disabled</td>
      </tr>
      <tr>
        <td><a href="docs/AIToolsApi.md#aitoolsupdatecustomserver"><strong>aiToolsUpdateCustomServer</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/tools/update-custom-server</td>
        <td>Update custom server</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIVectorizationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIVectorizationApi.md#aivectorizationstarttask"><strong>aiVectorizationStartTask</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/vectorization/tasks</td>
        <td>Start a vectorization task</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIWebSearchApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AIWebSearchApi.md#aiwebsearchclear"><strong>aiWebSearchClear</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/ai/web-search/clear</td>
        <td>Clear the web-search configuration</td>
      </tr>
      <tr>
        <td><a href="docs/AIWebSearchApi.md#aiwebsearchconfigure"><strong>aiWebSearchConfigure</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/web-search/configure</td>
        <td>Configure and verify web search</td>
      </tr>
      <tr>
        <td><a href="docs/AIWebSearchApi.md#aiwebsearchgetactiveconfig"><strong>aiWebSearchGetActiveConfig</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/web-search/get-active-config</td>
        <td>Get active config</td>
      </tr>
      <tr>
        <td><a href="docs/AIWebSearchApi.md#aiwebsearchisconfigured"><strong>aiWebSearchIsConfigured</strong></a></td>
        <td><strong>GET</strong> api/2.0/ai/web-search/is-configured</td>
        <td>Is configured</td>
      </tr>
      <tr>
        <td><a href="docs/AIWebSearchApi.md#aiwebsearchpassthroughcontents"><strong>aiWebSearchPassthroughContents</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/websearch/v1/contents</td>
        <td>Web page contents passthrough</td>
      </tr>
      <tr>
        <td><a href="docs/AIWebSearchApi.md#aiwebsearchpassthroughsearch"><strong>aiWebSearchPassthroughSearch</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/websearch/v1/search</td>
        <td>Web search passthrough</td>
      </tr>
      <tr>
        <td><a href="docs/AIWebSearchApi.md#aiwebsearchsetactiveconfig"><strong>aiWebSearchSetActiveConfig</strong></a></td>
        <td><strong>PUT</strong> api/2.0/ai/web-search/set-active-config</td>
        <td>Set active config</td>
      </tr>
      <tr>
        <td><a href="docs/AIWebSearchApi.md#aiwebsearchtestconnection"><strong>aiWebSearchTestConnection</strong></a></td>
        <td><strong>POST</strong> api/2.0/ai/web-search/test-connection</td>
        <td>Test a web-search provider</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>APISystem</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>PortalApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#changestatus"><strong>changeStatus</strong></a></td>
        <td><strong>PUT</strong> apisystem/portal/status</td>
        <td>Change a portal status</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#checkexistingnameportal"><strong>checkExistingNamePortal</strong></a></td>
        <td><strong>POST</strong> apisystem/portal/validateportalname</td>
        <td>Validate the portal name</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#createdocumentserverlicensequotareport"><strong>createDocumentServerLicenseQuotaReport</strong></a></td>
        <td><strong>POST</strong> apisystem/portal/licensequota/report</td>
        <td>Generate the Document Server license quota report</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#getdocumentserverlicensequota"><strong>getDocumentServerLicenseQuota</strong></a></td>
        <td><strong>GET</strong> apisystem/portal/licensequota</td>
        <td>Get an Document Server license quota</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#getportals"><strong>getPortals</strong></a></td>
        <td><strong>GET</strong> apisystem/portal/get</td>
        <td>Get portals</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#provision"><strong>provision</strong></a></td>
        <td><strong>POST</strong> apisystem/portal/provision</td>
        <td>Provision a portal with an OAuth provider</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#register"><strong>register</strong></a></td>
        <td><strong>POST</strong> apisystem/portal/register</td>
        <td>Register a portal</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#registerbyemail"><strong>registerByEmail</strong></a></td>
        <td><strong>POST</strong> apisystem/portal/registerbyemail</td>
        <td>Register a portal by email</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#registerbyoauth"><strong>registerByOAuth</strong></a></td>
        <td><strong>POST</strong> apisystem/portal/registerbyoauth</td>
        <td>Register a portal by OAuth</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#remove"><strong>remove</strong></a></td>
        <td><strong>DELETE</strong> apisystem/portal/remove</td>
        <td>Remove a portal</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemPortalApi.md#signintoportal"><strong>signInToPortal</strong></a></td>
        <td><strong>POST</strong> apisystem/portal/signin</td>
        <td>Sign in to the portal</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/APISystemSettingsApi.md#checkapisystemdomain"><strong>checkApiSystemDomain</strong></a></td>
        <td><strong>POST</strong> apisystem/settings/checkdomain</td>
        <td>Check the domain name</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemSettingsApi.md#getapisystemsettings"><strong>getApiSystemSettings</strong></a></td>
        <td><strong>GET</strong> apisystem/settings/get</td>
        <td>Get settings</td>
      </tr>
      <tr>
        <td><a href="docs/APISystemSettingsApi.md#saveapisystemsettings"><strong>saveApiSystemSettings</strong></a></td>
        <td><strong>POST</strong> apisystem/settings/save</td>
        <td>Save settings</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>ApiKeys</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>ApiKeysApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#createapikey"><strong>createApiKey</strong></a></td>
        <td><strong>POST</strong> api/2.0/keys</td>
        <td>Create a user API key</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#deleteapikey"><strong>deleteApiKey</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/keys/{keyId}</td>
        <td>Delete an API key</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#getallpermissions"><strong>getAllPermissions</strong></a></td>
        <td><strong>GET</strong> api/2.0/keys/permissions</td>
        <td>Get API key permissions</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#getapikey"><strong>getApiKey</strong></a></td>
        <td><strong>GET</strong> api/2.0/keys/@self</td>
        <td>Get the current API key</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#getapikeys"><strong>getApiKeys</strong></a></td>
        <td><strong>GET</strong> api/2.0/keys</td>
        <td>Get the API keys</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#updateapikey"><strong>updateApiKey</strong></a></td>
        <td><strong>PUT</strong> api/2.0/keys/{keyId}</td>
        <td>Update an API key</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Apps</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AppsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#get"><strong>get</strong></a></td>
        <td><strong>GET</strong> api/2.0/apps/{id}</td>
        <td>Get an app</td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#getall"><strong>getAll</strong></a></td>
        <td><strong>GET</strong> api/2.0/apps</td>
        <td>Get all apps</td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#getsettings"><strong>getSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/apps/{id}/settings</td>
        <td>Get app settings</td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#setenabled"><strong>setEnabled</strong></a></td>
        <td><strong>PUT</strong> api/2.0/apps/{id}/enabled</td>
        <td>Enable or disable an app</td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#setsettings"><strong>setSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/apps/{id}/settings</td>
        <td>Save app settings</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Authentication</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AuthenticationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#authenticateme"><strong>authenticateMe</strong></a></td>
        <td><strong>POST</strong> api/2.0/authentication</td>
        <td>Authenticate a user</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#authenticatemefrombodywithcode"><strong>authenticateMeFromBodyWithCode</strong></a></td>
        <td><strong>POST</strong> api/2.0/authentication/{code}</td>
        <td>Authenticate a user by code</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#checkconfirm"><strong>checkConfirm</strong></a></td>
        <td><strong>POST</strong> api/2.0/authentication/confirm</td>
        <td>Check a confirmation link</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#getisauthentificated"><strong>getIsAuthentificated</strong></a></td>
        <td><strong>GET</strong> api/2.0/authentication</td>
        <td>Check authentication</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#logout"><strong>logout</strong></a></td>
        <td><strong>POST</strong> api/2.0/authentication/logout</td>
        <td>Log out</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#savemobilephone"><strong>saveMobilePhone</strong></a></td>
        <td><strong>POST</strong> api/2.0/authentication/setphone</td>
        <td>Set a mobile phone</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#sendsmscode"><strong>sendSmsCode</strong></a></td>
        <td><strong>POST</strong> api/2.0/authentication/sendsms</td>
        <td>Send SMS code</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Backup</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>BackupApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#cancelbackup"><strong>cancelBackup</strong></a></td>
        <td><strong>POST</strong> api/2.0/backup/cancelbackup</td>
        <td>Cancel the running backup</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#createbackupschedule"><strong>createBackupSchedule</strong></a></td>
        <td><strong>POST</strong> api/2.0/backup/createbackupschedule</td>
        <td>Create the backup schedule</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#deletebackup"><strong>deleteBackup</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/backup/deletebackup/{id}</td>
        <td>Delete the backup</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#deletebackuphistory"><strong>deleteBackupHistory</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/backup/deletebackuphistory</td>
        <td>Delete the backup history</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#deletebackupschedule"><strong>deleteBackupSchedule</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/backup/deletebackupschedule</td>
        <td>Delete the backup schedule</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackuphistory"><strong>getBackupHistory</strong></a></td>
        <td><strong>GET</strong> api/2.0/backup/getbackuphistory</td>
        <td>Get the backup history</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupprogress"><strong>getBackupProgress</strong></a></td>
        <td><strong>GET</strong> api/2.0/backup/getbackupprogress</td>
        <td>Get the backup progress</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupschedule"><strong>getBackupSchedule</strong></a></td>
        <td><strong>GET</strong> api/2.0/backup/getbackupschedule</td>
        <td>Get the backup schedule</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupscount"><strong>getBackupsCount</strong></a></td>
        <td><strong>GET</strong> api/2.0/backup/getbackupscount</td>
        <td>Get the number of backups</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupscounts"><strong>getBackupsCounts</strong></a></td>
        <td><strong>GET</strong> api/2.0/backup/getbackupscountbypaid</td>
        <td>Get free and paid backup counts</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupsservicestate"><strong>getBackupsServiceState</strong></a></td>
        <td><strong>GET</strong> api/2.0/backup/getservicestate</td>
        <td>Check whether backups are enabled</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getrestoreprogress"><strong>getRestoreProgress</strong></a></td>
        <td><strong>GET</strong> api/2.0/backup/getrestoreprogress</td>
        <td>Get the restoring progress</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#startbackup"><strong>startBackup</strong></a></td>
        <td><strong>POST</strong> api/2.0/backup/startbackup</td>
        <td>Start the backup</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#startbackuprestore"><strong>startBackupRestore</strong></a></td>
        <td><strong>POST</strong> api/2.0/backup/startrestore</td>
        <td>Start the restoring process</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Capabilities</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>CapabilitiesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/CapabilitiesApi.md#getportalcapabilities"><strong>getPortalCapabilities</strong></a></td>
        <td><strong>GET</strong> api/2.0/capabilities</td>
        <td>Get portal capabilities</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Docs</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>DocsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/DocsApi.md#convertfile"><strong>convertFile</strong></a></td>
        <td><strong>POST</strong> api/2.0/docs/converter</td>
        <td>Convert a file</td>
      </tr>
      <tr>
        <td><a href="docs/DocsApi.md#fillform"><strong>fillForm</strong></a></td>
        <td><strong>POST</strong> api/2.0/docs/fillform</td>
        <td>Fill a form</td>
      </tr>
      <tr>
        <td><a href="docs/DocsApi.md#getformfields"><strong>getFormFields</strong></a></td>
        <td><strong>GET</strong> api/2.0/docs/formfields/{fileId}</td>
        <td>Get form fields</td>
      </tr>
      <tr>
        <td><a href="docs/DocsApi.md#runbuilderscript"><strong>runBuilderScript</strong></a></td>
        <td><strong>POST</strong> api/2.0/docs/builder</td>
        <td>Run a document builder script</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Files</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>FilesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#addfiletorecent"><strong>addFileToRecent</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{fileId}/recent</td>
        <td>Add a file to Recent</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#addtemplates"><strong>addTemplates</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/templates</td>
        <td>Add template files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#changeversionhistory"><strong>changeVersionHistory</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}/history</td>
        <td>Change version history</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#checkfillformdraft"><strong>checkFillFormDraft</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/masterform/{fileId}/checkfillformdraft</td>
        <td>Open a form draft for filling</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#copyfileas"><strong>copyFileAs</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{fileId}/copyas</td>
        <td>Copy a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createeditsession"><strong>createEditSession</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{fileId}/edit_session</td>
        <td>Create the editing session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createfile"><strong>createFile</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/file</td>
        <td>Create a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createfileinmydocuments"><strong>createFileInMyDocuments</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/@my/file</td>
        <td>Create a file in My documents</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createfileprimaryexternallink"><strong>createFilePrimaryExternalLink</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{id}/link</td>
        <td>Create the file primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createhtmlfile"><strong>createHtmlFile</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/html</td>
        <td>Create an HTML file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createhtmlfileinmydocuments"><strong>createHtmlFileInMyDocuments</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/@my/html</td>
        <td>Create an HTML file in My documents</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createtextfile"><strong>createTextFile</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/text</td>
        <td>Create a text file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createtextfileinmydocuments"><strong>createTextFileInMyDocuments</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/@my/text</td>
        <td>Create a text file in My documents</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createthumbnails"><strong>createThumbnails</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/thumbnails</td>
        <td>Queue file thumbnails</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#deletefile"><strong>deleteFile</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/file/{fileId}</td>
        <td>Delete a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#deleterecent"><strong>deleteRecent</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/recent</td>
        <td>Delete recent files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#deletetemplates"><strong>deleteTemplates</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/templates</td>
        <td>Delete template files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#generatexlsx"><strong>generateXlsx</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{fileId}/xlsx</td>
        <td>Generate a form answers report</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getallformroles"><strong>getAllFormRoles</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/formroles</td>
        <td>Get form roles</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#geteditdiffurl"><strong>getEditDiffUrl</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/edit/diff</td>
        <td>Get changes URL</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getedithistory"><strong>getEditHistory</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/edit/history</td>
        <td>Get version history</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getencryptioninfo"><strong>getEncryptionInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/{fileId}/access</td>
        <td>Get file encryption information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfilehistory"><strong>getFileHistory</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/log</td>
        <td>Get file history</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfileinfo"><strong>getFileInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}</td>
        <td>Get file information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfilelinks"><strong>getFileLinks</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{id}/links</td>
        <td>Get file external links</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfileprimaryexternallink"><strong>getFilePrimaryExternalLink</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{id}/link</td>
        <td>Get the file primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfileversioninfo"><strong>getFileVersionInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/history</td>
        <td>Get file versions</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfillresult"><strong>getFillResult</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/fillresult</td>
        <td>Get form-filling result</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getformsubmissions"><strong>getFormSubmissions</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/submissions</td>
        <td>Get form submission results</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getpresignedfileuri"><strong>getPresignedFileUri</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/presigned</td>
        <td>Get a signed download address</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getpresigneduri"><strong>getPresignedUri</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/presigneduri</td>
        <td>Get file download link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getprotectedfileusers"><strong>getProtectedFileUsers</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/protectusers</td>
        <td>Get users for document protection</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getreferencedata"><strong>getReferenceData</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/referencedata</td>
        <td>Resolve a spreadsheet reference</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#gettemplategalleryavailable"><strong>getTemplateGalleryAvailable</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/templategallery/available</td>
        <td>Check the template gallery</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getxlsx"><strong>getXlsx</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/xlsx</td>
        <td>Get form report generation status</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#isformpdf"><strong>isFormPDF</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/isformpdf</td>
        <td>Check the PDF file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#lockfile"><strong>lockFile</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}/lock</td>
        <td>Lock a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#manageformfilling"><strong>manageFormFilling</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}/manageformfilling</td>
        <td>Perform form filling action</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#openeditfile"><strong>openEditFile</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/openedit</td>
        <td>Get the editor configuration</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#restorefileversion"><strong>restoreFileVersion</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{fileId}/restoreversion</td>
        <td>Restore a file version</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#saveeditingfilefromform"><strong>saveEditingFileFromForm</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}/saveediting</td>
        <td>Save edited file content</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#savefileaspdf"><strong>saveFileAsPdf</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{id}/saveaspdf</td>
        <td>Save a file as PDF</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#saveformrolemapping"><strong>saveFormRoleMapping</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{fileId}/formrolemapping</td>
        <td>Save form role mapping</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setcustomfiltertag"><strong>setCustomFilterTag</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}/customfilter</td>
        <td>Set the Custom Filter editing mode</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setencryptioninfo"><strong>setEncryptionInfo</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/{fileId}/access</td>
        <td>Set file encryption information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setfileexternallink"><strong>setFileExternalLink</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{id}/links</td>
        <td>Set a file external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setfileorder"><strong>setFileOrder</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/{fileId}/order</td>
        <td>Set file order</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setfilesorder"><strong>setFilesOrder</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/order</td>
        <td>Set order of files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setformfieldchanges"><strong>setFormFieldChanges</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}/fieldchanges</td>
        <td>Report renamed form fields</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#starteditfile"><strong>startEditFile</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{fileId}/startedit</td>
        <td>Open an editing session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#startfillingfile"><strong>startFillingFile</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}/startfilling</td>
        <td>Start filling a form</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#togglefilefavorite"><strong>toggleFileFavorite</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/favorites/{fileId}</td>
        <td>Set the file favorite status</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#trackeditfile"><strong>trackEditFile</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/trackeditfile</td>
        <td>Track an editing session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#updatefile"><strong>updateFile</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}</td>
        <td>Update a file</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>FoldersApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#checkupload"><strong>checkUpload</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/upload/check</td>
        <td>Check for upload conflicts</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#createfolder"><strong>createFolder</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/folder/{folderId}</td>
        <td>Create a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#createfolderprimaryexternallink"><strong>createFolderPrimaryExternalLink</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/folder/{id}/link</td>
        <td>Create the folder primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#createreportfolderhistory"><strong>createReportFolderHistory</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/folder/{folderId}/log/report</td>
        <td>Start the folder history report generation</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#deletefolder"><strong>deleteFolder</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/folder/{folderId}</td>
        <td>Delete a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#generatexlsxbyfolder"><strong>generateXlsxByFolder</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/folder/{folderId}/xlsx</td>
        <td>Generate XLSX report by folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfavoritesfolder"><strong>getFavoritesFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/@favorites</td>
        <td>Get the Favorites section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfilesusedspace"><strong>getFilesUsedSpace</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/filesusedspace</td>
        <td>Get used space of files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolder"><strong>getFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/{folderId}/formfilter</td>
        <td>Get folder form filter</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderbyfolderid"><strong>getFolderByFolderId</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/{folderId}</td>
        <td>Get a folder by ID</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderhistory"><strong>getFolderHistory</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/folder/{folderId}/log</td>
        <td>Get folder history</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderinfo"><strong>getFolderInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/folder/{folderId}</td>
        <td>Get folder information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderlinks"><strong>getFolderLinks</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/folder/{id}/links</td>
        <td>Get folder external links</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderpath"><strong>getFolderPath</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/folder/{folderId}/path</td>
        <td>Get the folder path</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderprimaryexternallink"><strong>getFolderPrimaryExternalLink</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/folder/{id}/link</td>
        <td>Get the folder primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolders"><strong>getFolders</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/{folderId}/subfolders</td>
        <td>Get subfolders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getformsfolder"><strong>getFormsFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/@forms</td>
        <td>Get the Forms section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getmyfolder"><strong>getMyFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/@my</td>
        <td>Get the My documents section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getnewfolderitems"><strong>getNewFolderItems</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/{folderId}/news</td>
        <td>Get new folder items</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getprivateroomsfolder"><strong>getPrivateRoomsFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/@encrypted</td>
        <td>Get the private rooms section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getrecentfolder"><strong>getRecentFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/recent</td>
        <td>Get the Recent section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getreportfolderhistory"><strong>getReportFolderHistory</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/folder/{folderId}/log/report</td>
        <td>Get the folder history report generation status</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getrootfolders"><strong>getRootFolders</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/@root</td>
        <td>Get filtered sections</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#gettrashfolder"><strong>getTrashFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/@trash</td>
        <td>Get the Trash section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#insertfile"><strong>insertFile</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/insert</td>
        <td>Insert a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#insertfiletomyfrombody"><strong>insertFileToMyFromBody</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/@my/insert</td>
        <td>Insert a file into My documents</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#renamefolder"><strong>renameFolder</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/folder/{folderId}</td>
        <td>Rename a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#searchfolder"><strong>searchFolder</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/search</td>
        <td>Search a folder by metadata</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#setfolderorder"><strong>setFolderOrder</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/folder/{folderId}/order</td>
        <td>Set folder order</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#setfolderprimaryexternallink"><strong>setFolderPrimaryExternalLink</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/folder/{id}/links</td>
        <td>Set the folder external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#terminatereportfolderhistory"><strong>terminateReportFolderHistory</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/folder/{folderId}/log/report</td>
        <td>Terminate the folder history report generation</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#uploadfile"><strong>uploadFile</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/upload</td>
        <td>Upload a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#uploadfiletomy"><strong>uploadFileToMy</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/@my/upload</td>
        <td>Upload a file to My documents</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>MetadataApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#assignfiletemplates"><strong>assignFileTemplates</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/metadata/file/{fileId}/templates</td>
        <td>Assign templates to a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#assignfoldertemplates"><strong>assignFolderTemplates</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/metadata/folder/{folderId}/templates</td>
        <td>Assign templates to a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#createfield"><strong>createField</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/metadata/templates/{templateId}/fields</td>
        <td>Add a metadata field</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#createtemplate"><strong>createTemplate</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/metadata/templates</td>
        <td>Create a metadata template</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#deletefield"><strong>deleteField</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}</td>
        <td>Delete a metadata field</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#deletetemplate"><strong>deleteTemplate</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/metadata/templates/{templateId}</td>
        <td>Delete a metadata template</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#getcascadeprogress"><strong>getCascadeProgress</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/metadata/folder/{folderId}/templates/progress</td>
        <td>Get cascade progress</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#getfilemetadata"><strong>getFileMetadata</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/metadata/file/{fileId}</td>
        <td>Get file metadata</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#getfoldermetadata"><strong>getFolderMetadata</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/metadata/folder/{folderId}</td>
        <td>Get folder metadata</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#gettemplate"><strong>getTemplate</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/metadata/templates/{templateId}</td>
        <td>Get a metadata template</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#gettemplates"><strong>getTemplates</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/metadata/templates</td>
        <td>Get metadata templates</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#setfilecustomfields"><strong>setFileCustomFields</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/metadata/file/{fileId}/customfields</td>
        <td>Set file custom fields</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#setfilevalues"><strong>setFileValues</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/metadata/file/{fileId}/values</td>
        <td>Set file metadata values</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#setfoldercustomfields"><strong>setFolderCustomFields</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/metadata/folder/{folderId}/customfields</td>
        <td>Set folder custom fields</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#setfoldervalues"><strong>setFolderValues</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/metadata/folder/{folderId}/values</td>
        <td>Set folder metadata values</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#unassignfiletemplate"><strong>unassignFileTemplate</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/metadata/file/{fileId}/templates/{templateId}</td>
        <td>Unassign a template from a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#unassignfoldertemplate"><strong>unassignFolderTemplate</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/metadata/folder/{folderId}/templates/{templateId}</td>
        <td>Unassign a template from a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#updatefield"><strong>updateField</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}</td>
        <td>Update a metadata field</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#updatefoldertemplate"><strong>updateFolderTemplate</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/metadata/folder/{folderId}/templates/{templateId}</td>
        <td>Update a template assignment on a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#updatetemplate"><strong>updateTemplate</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/metadata/templates/{templateId}</td>
        <td>Update a metadata template</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>OperationsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#abortuploadsession"><strong>abortUploadSession</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/{folderId}/session/{sessionId}</td>
        <td>Abort an upload session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#addfavorites"><strong>addFavorites</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/favorites</td>
        <td>Add favorite files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#bulkdownload"><strong>bulkDownload</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/fileops/bulkdownload</td>
        <td>Bulk download</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#checkconversionstatus"><strong>checkConversionStatus</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/checkconversion</td>
        <td>Get conversion status</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#checkmoveorcopybatchitems"><strong>checkMoveOrCopyBatchItems</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/fileops/move</td>
        <td>Check move or copy conflicts</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#checkmoveorcopydestfolder"><strong>checkMoveOrCopyDestFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/fileops/checkdestfolder</td>
        <td>Check the destination folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#copybatchitems"><strong>copyBatchItems</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/fileops/copy</td>
        <td>Copy files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#createuploadsession"><strong>createUploadSession</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/upload/create_session</td>
        <td>Chunked upload</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#createuploadsessioninfolder"><strong>createUploadSessionInFolder</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/session</td>
        <td>Create an upload session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#deletebatchitems"><strong>deleteBatchItems</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/fileops/delete</td>
        <td>Delete files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#deletefavoritesfrombody"><strong>deleteFavoritesFromBody</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/favorites</td>
        <td>Delete favorite files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#deletefileversions"><strong>deleteFileVersions</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/fileops/deleteversion</td>
        <td>Delete file versions</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#duplicatebatchitems"><strong>duplicateBatchItems</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/fileops/duplicate</td>
        <td>Duplicate files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#emptytrash"><strong>emptyTrash</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/fileops/emptytrash</td>
        <td>Empty the Trash folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#finalizesession"><strong>finalizeSession</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/{folderId}/session/{sessionId}/finalize</td>
        <td>Finalize an upload session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#getoperationstatuses"><strong>getOperationStatuses</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/fileops</td>
        <td>Get active file operations</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#getoperationstatusesbytype"><strong>getOperationStatusesByType</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/fileops/{operationType}</td>
        <td>Get file operations by type</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#markasread"><strong>markAsRead</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/fileops/markasread</td>
        <td>Mark files and folders as read</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#movebatchitems"><strong>moveBatchItems</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/fileops/move</td>
        <td>Move files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#startfileconversion"><strong>startFileConversion</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}/checkconversion</td>
        <td>Start file conversion</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#terminatetasks"><strong>terminateTasks</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/fileops/terminate/{id}</td>
        <td>Cancel file operations</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#updatefilecomment"><strong>updateFileComment</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{fileId}/comment</td>
        <td>Update a comment</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#uploadasyncsession"><strong>uploadAsyncSession</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/session/{sessionId}/upload</td>
        <td>Upload a numbered chunk</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#uploadsession"><strong>uploadSession</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/{folderId}/session/{sessionId}</td>
        <td>Upload the next chunk</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>QuotaApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesQuotaApi.md#resetroomquota"><strong>resetRoomQuota</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/resetquota</td>
        <td>Reset the room quota limit</td>
      </tr>
      <tr>
        <td><a href="docs/FilesQuotaApi.md#updateroomsquota"><strong>updateRoomsQuota</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/roomquota</td>
        <td>Change the room quota limit</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changeaccesstothirdparty"><strong>changeAccessToThirdparty</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/thirdparty</td>
        <td>Change the third-party settings access</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changeautomaticallycleanup"><strong>changeAutomaticallyCleanUp</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/autocleanup</td>
        <td>Update the trash bin auto-clearing setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changedefaultaccessrights"><strong>changeDefaultAccessRights</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/dafaultaccessrights</td>
        <td>Change the default access rights</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changedeleteconfirm"><strong>changeDeleteConfirm</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/changedeleteconfrim</td>
        <td>Ask for delete confirmation</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changedownloadzip"><strong>changeDownloadZip</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/downloadtargz</td>
        <td>Change the download archive format</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changeexternalsharingsettings"><strong>changeExternalSharingSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/externalsharingsettings</td>
        <td>Configure external sharing</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#checkdocserviceurl"><strong>checkDocServiceUrl</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/docservice</td>
        <td>Set the document service address</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#displayfileextension"><strong>displayFileExtension</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/displayfileextension</td>
        <td>Display a file extension</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#displayrecent"><strong>displayRecent</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/displayrecent</td>
        <td>Show the Recent section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#externalshare"><strong>externalShare</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/external</td>
        <td>Change the external sharing ability</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#externalsharesocialmedia"><strong>externalShareSocialMedia</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/externalsocialmedia</td>
        <td>Change the external sharing ability on social networks</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#forcesave"><strong>forcesave</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/forcesave</td>
        <td>Change the forcesaving ability</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getautomaticallycleanup"><strong>getAutomaticallyCleanUp</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/settings/autocleanup</td>
        <td>Get the trash bin auto-clearing setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getdefaulttemplates"><strong>getDefaultTemplates</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/settings/defaulttemplate</td>
        <td>Get the default template setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getdocserviceurl"><strong>getDocServiceUrl</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/docservice</td>
        <td>Get the document service address</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getfilesmodule"><strong>getFilesModule</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/info</td>
        <td>Get the Documents module information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getfilessettings"><strong>getFilesSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/settings</td>
        <td>Get file settings</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#hideconfirmcanceloperation"><strong>hideConfirmCancelOperation</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/hideconfirmcanceloperation</td>
        <td>Hide confirmation dialog when canceling operations</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#hideconfirmconvert"><strong>hideConfirmConvert</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/hideconfirmconvert</td>
        <td>Hide the confirmation dialog when converting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#hideconfirmroomlifetime"><strong>hideConfirmRoomLifetime</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/hideconfirmroomlifetime</td>
        <td>Hide confirmation dialog when changing room lifetime settings</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#keepnewfilename"><strong>keepNewFileName</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/keepnewfilename</td>
        <td>Keep the default file name</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#privateroomlinks"><strong>privateRoomLinks</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/external/encrypted</td>
        <td>Change the private room links setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#resetdefaulttemplate"><strong>resetDefaultTemplate</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/settings/defaulttemplate</td>
        <td>Reset the default template setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#setdeeplinkhandlingmode"><strong>setDeepLinkHandlingMode</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/deeplinkhandlingmode</td>
        <td>Set the deep link handling mode</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#setdefaulttemplate"><strong>setDefaultTemplate</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/defaulttemplate</td>
        <td>Change the default template setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#setopeneditorinsametab"><strong>setOpenEditorInSameTab</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/openeditorinsametab</td>
        <td>Open document in the same browser tab</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#setorganizeroomsgrouping"><strong>setOrganizeRoomsGrouping</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/settings/organizegrouping</td>
        <td>Organize rooms grouping</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#showquickactions"><strong>showQuickActions</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/showquickactions</td>
        <td>Display quick actions</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#storeforcesave"><strong>storeForcesave</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/storeforcesave</td>
        <td>Change the ability to store the forcesaved files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#storeoriginal"><strong>storeOriginal</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/storeoriginal</td>
        <td>Change the ability to upload original formats</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#updatefileifexist"><strong>updateFileIfExist</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/updateifexist</td>
        <td>Update a file version if it exists</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#uploaddefaulttemplate"><strong>uploadDefaultTemplate</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/settings/defaulttemplate</td>
        <td>Upload a file as the default template setting</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SharingApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#applyexternalsharepassword"><strong>applyExternalSharePassword</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/share/{key}/password</td>
        <td>Unlock a password-protected link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#changefileowner"><strong>changeFileOwner</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/owner</td>
        <td>Change the room or file owner</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getencryptionaccess"><strong>getEncryptionAccess</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/publickeys</td>
        <td>Get file encryption keys</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getexternalsharedata"><strong>getExternalShareData</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/share/{key}</td>
        <td>Resolve an external share link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getfilesecurityinfo"><strong>getFileSecurityInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{id}/share</td>
        <td>Get file sharing rights</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getfoldersecurityinfo"><strong>getFolderSecurityInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/folder/{id}/share</td>
        <td>Get folder sharing rights</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getgroupsmemberswithfilesecurity"><strong>getGroupsMembersWithFileSecurity</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/group/{groupId}/share</td>
        <td>Get file access of group members</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getgroupsmemberswithfoldersecurity"><strong>getGroupsMembersWithFolderSecurity</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/folder/{folderId}/group/{groupId}/share</td>
        <td>Get folder access of group members</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getsecurityinfo"><strong>getSecurityInfo</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/share</td>
        <td>Get sharing rights in batch</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getsharedusers"><strong>getSharedUsers</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/file/{fileId}/sharedusers</td>
        <td>Get users to mention in a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#removesecurityinfo"><strong>removeSecurityInfo</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/share</td>
        <td>Remove sharing rights in batch</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#sendeditornotify"><strong>sendEditorNotify</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/file/{fileId}/sendeditornotify</td>
        <td>Notify mentioned users</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#setfilesecurityinfo"><strong>setFileSecurityInfo</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/file/{id}/share</td>
        <td>Share a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#setfoldersecurityinfo"><strong>setFolderSecurityInfo</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/folder/{id}/share</td>
        <td>Share a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#setsecurityinfo"><strong>setSecurityInfo</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/share</td>
        <td>Set sharing rights in batch</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ThirdPartyIntegrationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#deletethirdparty"><strong>deleteThirdParty</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/thirdparty/{providerId}</td>
        <td>Remove a third-party account</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getallproviders"><strong>getAllProviders</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/thirdparty/providers</td>
        <td>Get all third-party providers</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getbackupthirdpartyaccount"><strong>getBackupThirdPartyAccount</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/thirdparty/backup</td>
        <td>Get the third-party backup folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getcapabilities"><strong>getCapabilities</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/thirdparty/capabilities</td>
        <td>Get third-party provider capabilities</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getcommonthirdpartyfolders"><strong>getCommonThirdPartyFolders</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/thirdparty/common</td>
        <td>Get common third-party folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getthirdpartyaccounts"><strong>getThirdPartyAccounts</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/thirdparty</td>
        <td>Get the third-party accounts</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#savethirdparty"><strong>saveThirdParty</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/thirdparty</td>
        <td>Connect a third-party account</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#savethirdpartybackup"><strong>saveThirdPartyBackup</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/thirdparty/backup</td>
        <td>Connect the third-party backup storage</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Group</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>GroupApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#addgroup"><strong>addGroup</strong></a></td>
        <td><strong>POST</strong> api/2.0/group</td>
        <td>Add a new group</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#addmembersto"><strong>addMembersTo</strong></a></td>
        <td><strong>PUT</strong> api/2.0/group/{id}/members</td>
        <td>Add group members</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#deletegroup"><strong>deleteGroup</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/group/{id}</td>
        <td>Delete a group</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#getgroup"><strong>getGroup</strong></a></td>
        <td><strong>GET</strong> api/2.0/group/{id}</td>
        <td>Get a group</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#getgroupbyuserid"><strong>getGroupByUserId</strong></a></td>
        <td><strong>GET</strong> api/2.0/group/user/{userId}</td>
        <td>Get user groups</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#getgroups"><strong>getGroups</strong></a></td>
        <td><strong>GET</strong> api/2.0/group</td>
        <td>Get groups</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#movemembersto"><strong>moveMembersTo</strong></a></td>
        <td><strong>PUT</strong> api/2.0/group/{fromId}/members/{toId}</td>
        <td>Move group members</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#removemembersfrom"><strong>removeMembersFrom</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/group/{id}/members</td>
        <td>Remove group members</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#setgroupmanager"><strong>setGroupManager</strong></a></td>
        <td><strong>PUT</strong> api/2.0/group/{id}/manager</td>
        <td>Set a group manager</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#setmembersto"><strong>setMembersTo</strong></a></td>
        <td><strong>POST</strong> api/2.0/group/{id}/members</td>
        <td>Replace group members</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#updategroup"><strong>updateGroup</strong></a></td>
        <td><strong>PUT</strong> api/2.0/group/{id}</td>
        <td>Update a group</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SearchApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/GroupSearchApi.md#getgroupswithfilesshared"><strong>getGroupsWithFilesShared</strong></a></td>
        <td><strong>GET</strong> api/2.0/group/file/{id}</td>
        <td>Search groups for a file</td>
      </tr>
      <tr>
        <td><a href="docs/GroupSearchApi.md#getgroupswithfoldersshared"><strong>getGroupsWithFoldersShared</strong></a></td>
        <td><strong>GET</strong> api/2.0/group/folder/{id}</td>
        <td>Search groups for a folder</td>
      </tr>
      <tr>
        <td><a href="docs/GroupSearchApi.md#getgroupswithroomsshared"><strong>getGroupsWithRoomsShared</strong></a></td>
        <td><strong>GET</strong> api/2.0/group/room/{id}</td>
        <td>Search groups for a room</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Migration</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>MigrationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#cancelmigration"><strong>cancelMigration</strong></a></td>
        <td><strong>POST</strong> api/2.0/migration/cancel</td>
        <td>Cancel migration</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#clearmigration"><strong>clearMigration</strong></a></td>
        <td><strong>POST</strong> api/2.0/migration/clear</td>
        <td>Clear migration</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#finishmigration"><strong>finishMigration</strong></a></td>
        <td><strong>POST</strong> api/2.0/migration/finish</td>
        <td>Finish migration</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#getmigrationlogs"><strong>getMigrationLogs</strong></a></td>
        <td><strong>GET</strong> api/2.0/migration/logs</td>
        <td>Get migration logs</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#getmigrationstatus"><strong>getMigrationStatus</strong></a></td>
        <td><strong>GET</strong> api/2.0/migration/status</td>
        <td>Get migration status</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#listmigrations"><strong>listMigrations</strong></a></td>
        <td><strong>GET</strong> api/2.0/migration/list</td>
        <td>Get available migrators</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#startmigration"><strong>startMigration</strong></a></td>
        <td><strong>POST</strong> api/2.0/migration/migrate</td>
        <td>Start migration</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#uploadandinitializemigration"><strong>uploadAndInitializeMigration</strong></a></td>
        <td><strong>POST</strong> api/2.0/migration/init/{migratorName}</td>
        <td>Parse migration archive</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>OAuth20</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AuthorizationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20AuthorizationApi.md#authorizeoauth"><strong>authorizeOAuth</strong></a></td>
        <td><strong>GET</strong> oauth2/authorize</td>
        <td>Start the authorization flow</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20AuthorizationApi.md#exchangetoken"><strong>exchangeToken</strong></a></td>
        <td><strong>POST</strong> oauth2/token</td>
        <td>Exchange the authorization code</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20AuthorizationApi.md#submitconsent"><strong>submitConsent</strong></a></td>
        <td><strong>POST</strong> oauth2/authorize</td>
        <td>Submit the consent decision</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ClientManagementApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#changeactivation"><strong>changeActivation</strong></a></td>
        <td><strong>PATCH</strong> api/2.0/oauth2/clients/{clientId}/activation</td>
        <td>Change client activation status</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#createclient"><strong>createClient</strong></a></td>
        <td><strong>POST</strong> api/2.0/oauth2/clients</td>
        <td>Create a new OAuth2 client</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#deleteclient"><strong>deleteClient</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/oauth2/clients/{clientId}</td>
        <td>Delete an OAuth2 client</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#deletetenantclients"><strong>deleteTenantClients</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/oauth2/clients/tenant</td>
        <td>Delete all tenant OAuth2 clients</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#deleteuserclients"><strong>deleteUserClients</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/oauth2/clients</td>
        <td>Delete all user OAuth2 clients</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#regeneratesecret"><strong>regenerateSecret</strong></a></td>
        <td><strong>PATCH</strong> api/2.0/oauth2/clients/{clientId}/regenerate</td>
        <td>Regenerate client secret</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#revokeuserclient"><strong>revokeUserClient</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/oauth2/clients/{clientId}/revoke</td>
        <td>Revoke client consent</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#updateclient"><strong>updateClient</strong></a></td>
        <td><strong>PUT</strong> api/2.0/oauth2/clients/{clientId}</td>
        <td>Update an existing OAuth2 client</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ClientQueryingApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getclient"><strong>getClient</strong></a></td>
        <td><strong>GET</strong> api/2.0/oauth2/clients/{clientId}</td>
        <td>Get client details</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getclientinfo"><strong>getClientInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/oauth2/clients/{clientId}/info</td>
        <td>Get client info</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getclients"><strong>getClients</strong></a></td>
        <td><strong>GET</strong> api/2.0/oauth2/clients</td>
        <td>List clients</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getclientsinfo"><strong>getClientsInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/oauth2/clients/info</td>
        <td>List client info</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getconsents"><strong>getConsents</strong></a></td>
        <td><strong>GET</strong> api/2.0/oauth2/clients/consents</td>
        <td>List user consents</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getpublicclientinfo"><strong>getPublicClientInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/oauth2/clients/{clientId}/public/info</td>
        <td>Get public client info</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>DiscoveryApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20DiscoveryApi.md#handleoptions"><strong>handleOptions</strong></a></td>
        <td><strong>OPTIONS</strong> .well-known/oauth-authorization-server</td>
        <td>Probe the discovery endpoint</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ScopeManagementApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ScopeManagementApi.md#getscopes"><strong>getScopes</strong></a></td>
        <td><strong>GET</strong> api/2.0/oauth2/scopes</td>
        <td>List available OAuth2 scopes</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>People</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>EmailApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleEmailApi.md#changeuseremail"><strong>changeUserEmail</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/{userId}/email</td>
        <td>Change a user email</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleEmailApi.md#sendemailchangeinstructions"><strong>sendEmailChangeInstructions</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/email</td>
        <td>Send instructions to change email</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>GuestsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleGuestsApi.md#approveguestsharelink"><strong>approveGuestShareLink</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/guests/share/approve</td>
        <td>Approve a guest sharing link</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleGuestsApi.md#deleteguests"><strong>deleteGuests</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/people/guests</td>
        <td>Remove guest relations</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PasswordApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePasswordApi.md#changeuserpassword"><strong>changeUserPassword</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/{userId}/password</td>
        <td>Change a user password</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePasswordApi.md#senduserpassword"><strong>sendUserPassword</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/password</td>
        <td>Remind a user password</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PhotosApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#creatememberphotothumbnails"><strong>createMemberPhotoThumbnails</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/{userId}/photo/thumbnails</td>
        <td>Create photo thumbnails</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#deletememberphoto"><strong>deleteMemberPhoto</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/people/{userId}/photo</td>
        <td>Delete a user photo</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#getmemberphoto"><strong>getMemberPhoto</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/{userId}/photo</td>
        <td>Get a user photo</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#updatememberphoto"><strong>updateMemberPhoto</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/{userId}/photo</td>
        <td>Update a user photo</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#uploadmemberphoto"><strong>uploadMemberPhoto</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/{userId}/photo</td>
        <td>Upload a user photo</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ProfilesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#addmember"><strong>addMember</strong></a></td>
        <td><strong>POST</strong> api/2.0/people</td>
        <td>Add a user</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#checkuserexistsbyemail"><strong>checkUserExistsByEmail</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/exists</td>
        <td>Check whether an email is taken</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#deletemember"><strong>deleteMember</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/people/{userId}</td>
        <td>Delete a user</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#deleteprofile"><strong>deleteProfile</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/people/@self</td>
        <td>Close my own profile</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getallprofiles"><strong>getAllProfiles</strong></a></td>
        <td><strong>GET</strong> api/2.0/people</td>
        <td>Get the active profiles</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getclaims"><strong>getClaims</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/tokendiagnostics</td>
        <td>Get user claims</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getprofilebyemail"><strong>getProfileByEmail</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/email</td>
        <td>Get a profile by user email</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getprofilebyuserid"><strong>getProfileByUserId</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/{userId}</td>
        <td>Get a profile by user ID</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getselfprofile"><strong>getSelfProfile</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/@self</td>
        <td>Get my profile</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#inviteusers"><strong>inviteUsers</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/invite</td>
        <td>Invite users</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#removeusers"><strong>removeUsers</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/delete</td>
        <td>Delete users</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#resenduserinvites"><strong>resendUserInvites</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/invite</td>
        <td>Resend activation emails</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#updatemember"><strong>updateMember</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/{userId}</td>
        <td>Update a user</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#updatememberculture"><strong>updateMemberCulture</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/{userId}/culture</td>
        <td>Update a user culture</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>QuotaApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleQuotaApi.md#resetusersquota"><strong>resetUsersQuota</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/resetquota</td>
        <td>Reset a user quota limit</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleQuotaApi.md#updateuserquota"><strong>updateUserQuota</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/userquota</td>
        <td>Change a user quota limit</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SearchApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getaccountsentrieswithfilesshared"><strong>getAccountsEntriesWithFilesShared</strong></a></td>
        <td><strong>GET</strong> api/2.0/accounts/file/{id}/search</td>
        <td>Search accounts for a file</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getaccountsentrieswithfoldersshared"><strong>getAccountsEntriesWithFoldersShared</strong></a></td>
        <td><strong>GET</strong> api/2.0/accounts/folder/{id}/search</td>
        <td>Search accounts for a folder</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getaccountsentrieswithroomsshared"><strong>getAccountsEntriesWithRoomsShared</strong></a></td>
        <td><strong>GET</strong> api/2.0/accounts/room/{id}/search</td>
        <td>Search accounts for a room</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getsearch"><strong>getSearch</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/@search/{query}</td>
        <td>Search users</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getsimplebyfilter"><strong>getSimpleByFilter</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/simple/filter</td>
        <td>Filter users in brief</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getuserswithfilesshared"><strong>getUsersWithFilesShared</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/file/{id}</td>
        <td>Search users for a file</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getuserswithfoldersshared"><strong>getUsersWithFoldersShared</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/folder/{id}</td>
        <td>Search users for a folder</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getuserswithroomshared"><strong>getUsersWithRoomShared</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/room/{id}</td>
        <td>Search users for a room</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#searchusersbyextendedfilter"><strong>searchUsersByExtendedFilter</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/filter</td>
        <td>Filter users in detail</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#searchusersbyquery"><strong>searchUsersByQuery</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/search</td>
        <td>Search users by query</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#searchusersbystatus"><strong>searchUsersByStatus</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/status/{status}/search</td>
        <td>Search users by status filter</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ThemeApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThemeApi.md#changeportaltheme"><strong>changePortalTheme</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/theme</td>
        <td>Change the portal theme</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThemeApi.md#getportaltheme"><strong>getPortalTheme</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/theme</td>
        <td>Get the portal theme</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ThirdPartyAccountsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThirdPartyAccountsApi.md#getthirdpartyauthproviders"><strong>getThirdPartyAuthProviders</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/thirdparty/providers</td>
        <td>Get third-party providers</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThirdPartyAccountsApi.md#linkthirdpartyaccount"><strong>linkThirdPartyAccount</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/thirdparty/linkaccount</td>
        <td>Link a third-party account</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThirdPartyAccountsApi.md#signupthirdpartyaccount"><strong>signupThirdPartyAccount</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/thirdparty/signup</td>
        <td>Sign up with a provider</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThirdPartyAccountsApi.md#unlinkthirdpartyaccount"><strong>unlinkThirdPartyAccount</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/people/thirdparty/unlinkaccount</td>
        <td>Unlink a third-party account</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>UserDataApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#getdeletepersonalfolderprogress"><strong>getDeletePersonalFolderProgress</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/delete/personal/progress</td>
        <td>Get the personal folder deletion progress</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#getreassignprogress"><strong>getReassignProgress</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/reassign/progress/{userId}</td>
        <td>Get the reassignment progress</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#getremoveprogress"><strong>getRemoveProgress</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/remove/progress/{userId}</td>
        <td>Get the deletion progress</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#necessaryreassign"><strong>necessaryReassign</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/reassign/necessary</td>
        <td>Check data for reassignment need</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#sendinstructionstodelete"><strong>sendInstructionsToDelete</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/self/delete</td>
        <td>Send the deletion instructions</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#startdeletepersonalfolder"><strong>startDeletePersonalFolder</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/delete/personal/start</td>
        <td>Delete the personal folder</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#startreassign"><strong>startReassign</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/reassign/start</td>
        <td>Start the data reassignment</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#startremove"><strong>startRemove</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/remove/start</td>
        <td>Start the data deletion</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#terminatereassign"><strong>terminateReassign</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/reassign/terminate</td>
        <td>Terminate the data reassignment</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#terminateremove"><strong>terminateRemove</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/remove/terminate</td>
        <td>Terminate the data deletion</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>UserStatusApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserStatusApi.md#getbystatus"><strong>getByStatus</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/status/{status}</td>
        <td>Get profiles by status</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserStatusApi.md#updateuseractivationstatus"><strong>updateUserActivationStatus</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/activationstatus/{activationStatus}</td>
        <td>Set my activation status</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserStatusApi.md#updateuserstatus"><strong>updateUserStatus</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/status/{status}</td>
        <td>Change a user status</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>UserTypeApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserTypeApi.md#getusertypeupdateprogress"><strong>getUserTypeUpdateProgress</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/type/progress/{userId}</td>
        <td>Get the user type change progress</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserTypeApi.md#startusertypeupdate"><strong>startUserTypeUpdate</strong></a></td>
        <td><strong>POST</strong> api/2.0/people/type</td>
        <td>Start updating user type</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserTypeApi.md#terminateusertypeupdate"><strong>terminateUserTypeUpdate</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/type/terminate</td>
        <td>Terminate updating user type</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserTypeApi.md#updateusertype"><strong>updateUserType</strong></a></td>
        <td><strong>PUT</strong> api/2.0/people/type/{type}</td>
        <td>Change a user type</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Portal</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>GuestsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalGuestsApi.md#getguestsharinglink"><strong>getGuestSharingLink</strong></a></td>
        <td><strong>GET</strong> api/2.0/people/guests/{userId}/share</td>
        <td>Get a guest sharing link</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ModuleEventsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalModuleEventsApi.md#sendmoduleevent"><strong>sendModuleEvent</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/moduleevents</td>
        <td>Send a module event</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PaymentApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#applypromocode"><strong>applyPromoCode</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/promocode</td>
        <td>Redeem a promo code</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#calculatewalletpayment"><strong>calculateWalletPayment</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/payment/calculatewallet</td>
        <td>Calculate the wallet payment amount</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#changetenantwalletservicestate"><strong>changeTenantWalletServiceState</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/servicestate</td>
        <td>Switch a wallet service</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#createcustomermonthlyusagereport"><strong>createCustomerMonthlyUsageReport</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/customer/usage/monthly/report</td>
        <td>Start the monthly usage report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#createcustomeroperationsreport"><strong>createCustomerOperationsReport</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/customer/operationsreport</td>
        <td>Start the operations report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#createcustomerserviceusagereport"><strong>createCustomerServiceUsageReport</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/customer/usage/report</td>
        <td>Start the service usage report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#createservicelimit"><strong>createServiceLimit</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/servicelimit</td>
        <td>Create a service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#deleteservicelimit"><strong>deleteServiceLimit</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/portal/payment/servicelimit/{id}</td>
        <td>Delete a service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#disableparticipantservicelimits"><strong>disableParticipantServiceLimits</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/payment/servicelimit/participants/disable</td>
        <td>Disable the user service limits</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getaccountingserviceprices"><strong>getAccountingServicePrices</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/accounting/prices/{serviceName}</td>
        <td>Get the service prices from the accounting service</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getactiveservices"><strong>getActiveServices</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/activeservices</td>
        <td>Get the active wallet services</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getaiprices"><strong>getAiPrices</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/ai-prices</td>
        <td>Get AI model prices</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcheckoutsetupurl"><strong>getCheckoutSetupUrl</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/checkoutsetupurl</td>
        <td>Get the checkout setup page URL</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerbalance"><strong>getCustomerBalance</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/balance</td>
        <td>Get the customer balance</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerdeposits"><strong>getCustomerDeposits</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/deposits</td>
        <td>Get the wallet top-ups</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomergoodwill"><strong>getCustomerGoodwill</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/goodwill</td>
        <td>Get the bonus balance</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerinfo"><strong>getCustomerInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customerinfo</td>
        <td>Get the customer information</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomermonthlyusage"><strong>getCustomerMonthlyUsage</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/usage/monthly</td>
        <td>Get the customer monthly usage</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomermonthlyusagereport"><strong>getCustomerMonthlyUsageReport</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/usage/monthly/report</td>
        <td>Get the monthly usage report status</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomeroperations"><strong>getCustomerOperations</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/operations</td>
        <td>Get the wallet operations</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomeroperationsreport"><strong>getCustomerOperationsReport</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/operationsreport</td>
        <td>Get the operations report status</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerserviceusage"><strong>getCustomerServiceUsage</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/usage</td>
        <td>Get the customer service usage</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerserviceusagereport"><strong>getCustomerServiceUsageReport</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/usage/report</td>
        <td>Get the service usage report status</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getdepositinvoice"><strong>getDepositInvoice</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/customer/deposits/{id}/invoice</td>
        <td>Get the top-up invoice</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getglobalservicelimit"><strong>getGlobalServiceLimit</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/servicelimit/global</td>
        <td>Get the global service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getopendeposit"><strong>getOpenDeposit</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/deposit/open</td>
        <td>Get the open top-up status</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getparticipantservicelimits"><strong>getParticipantServiceLimits</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/servicelimit/participants</td>
        <td>Get the user service limits</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getpaymentaccount"><strong>getPaymentAccount</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/account</td>
        <td>Get the billing account page</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getpaymentcurrencies"><strong>getPaymentCurrencies</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/currencies</td>
        <td>Get the billing currencies</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getpaymentquotas"><strong>getPaymentQuotas</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/quotas</td>
        <td>Get the purchasable quotas</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getpaymenturl"><strong>getPaymentUrl</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/payment/url</td>
        <td>Get the payment page URL</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getportalprices"><strong>getPortalPrices</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/prices</td>
        <td>Get the product prices</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getquotapaymentinformation"><strong>getQuotaPaymentInformation</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/quota</td>
        <td>Get the current plan and limits</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getrestrictedaimodels"><strong>getRestrictedAiModels</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/ai-model/restrictions</td>
        <td>Get restricted AI models</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getservicelimit"><strong>getServiceLimit</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/servicelimit/{id}</td>
        <td>Get a service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getsubscriptionbalanceinfo"><strong>getSubscriptionBalanceInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/subscription/balance</td>
        <td>Get the subscription balance information</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#gettenantwalletservicesettings"><strong>getTenantWalletServiceSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/servicessettings</td>
        <td>Get the wallet service settings</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#gettenantwalletsettings"><strong>getTenantWalletSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/topupsettings</td>
        <td>Get the auto top-up settings</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#gettotalservicelimit"><strong>getTotalServiceLimit</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/servicelimit/total</td>
        <td>Get the portal service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getwalletservice"><strong>getWalletService</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/walletservice</td>
        <td>Get a wallet service</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getwalletservices"><strong>getWalletServices</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/payment/walletservices</td>
        <td>Get wallet services</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#movesubscriptiontowallet"><strong>moveSubscriptionToWallet</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/subscription/movetowallet</td>
        <td>Move the subscription to the wallet</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#sendpaymentrequest"><strong>sendPaymentRequest</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/request</td>
        <td>Contact the sales team</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#setparticipantservicelimits"><strong>setParticipantServiceLimits</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/payment/servicelimit/participants</td>
        <td>Set the user service limits</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#setrestrictedaimodels"><strong>setRestrictedAiModels</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/payment/ai-model/restrictions</td>
        <td>Set restricted AI models</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#settenantwalletsettings"><strong>setTenantWalletSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/topupsettings</td>
        <td>Set the auto top-up settings</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#terminatecustomermonthlyusagereport"><strong>terminateCustomerMonthlyUsageReport</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/portal/payment/customer/usage/monthly/report</td>
        <td>Terminate the monthly usage report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#terminatecustomeroperationsreport"><strong>terminateCustomerOperationsReport</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/portal/payment/customer/operationsreport</td>
        <td>Terminate the operations report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#terminatecustomerserviceusagereport"><strong>terminateCustomerServiceUsageReport</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/portal/payment/customer/usage/report</td>
        <td>Terminate the service usage report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#topupdeposit"><strong>topUpDeposit</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/payment/deposit</td>
        <td>Top up the wallet</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#updatepayment"><strong>updatePayment</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/payment/update</td>
        <td>Change the subscription quantity</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#updateservicelimit"><strong>updateServiceLimit</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/payment/servicelimit</td>
        <td>Update a service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#updatewalletpayment"><strong>updateWalletPayment</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/payment/updatewallet</td>
        <td>Change a wallet service quantity</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>QuotaApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getportalquota"><strong>getPortalQuota</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/quota</td>
        <td>Get the portal quota</td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getportaltariff"><strong>getPortalTariff</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/tariff</td>
        <td>Get the portal tariff</td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getportalusedspace"><strong>getPortalUsedSpace</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/usedspace</td>
        <td>Get the portal used space</td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getrightquota"><strong>getRightQuota</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/quota/right</td>
        <td>Get the recommended quota</td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getupcomingpayments"><strong>getUpcomingPayments</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/tariff/upcoming</td>
        <td>Get upcoming payments</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#continueportal"><strong>continuePortal</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/continue</td>
        <td>Restore a portal</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#deleteportal"><strong>deletePortal</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/portal/delete</td>
        <td>Delete a portal</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#getportalinformation"><strong>getPortalInformation</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal</td>
        <td>Get portal information</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#getportalpath"><strong>getPortalPath</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/path</td>
        <td>Get a path to the portal</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#senddeleteinstructions"><strong>sendDeleteInstructions</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/delete</td>
        <td>Send removal instructions</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#sendsuspendinstructions"><strong>sendSuspendInstructions</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/suspend</td>
        <td>Send suspension instructions</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#suspendportal"><strong>suspendPortal</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/suspend</td>
        <td>Deactivate a portal</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#unblockportal"><strong>unblockPortal</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/unblock</td>
        <td>Unblock a portal</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>UsersApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#createinvitationlink"><strong>createInvitationLink</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/users/invitationlink</td>
        <td>Create an invitation link</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#deleteinvitationlink"><strong>deleteInvitationLink</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/portal/users/invitationlink</td>
        <td>Delete an invitation link</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#getinvitationlink"><strong>getInvitationLink</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/users/invite/{employeeType}</td>
        <td>Get a legacy invitation link</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#getinvitationlinkbyemployeetype"><strong>getInvitationLinkByEmployeeType</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/users/invitationlink/{employeeType}</td>
        <td>Get an invitation link by role</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#getportaluserscount"><strong>getPortalUsersCount</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/userscount</td>
        <td>Get a number of portal users</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#getuserbyid"><strong>getUserById</strong></a></td>
        <td><strong>GET</strong> api/2.0/portal/users/{userId}</td>
        <td>Get a portal user</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#markgiftmessageasread"><strong>markGiftMessageAsRead</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/present/mark</td>
        <td>Mark a gift message as read</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#sendcongratulations"><strong>sendCongratulations</strong></a></td>
        <td><strong>POST</strong> api/2.0/portal/sendcongratulations</td>
        <td>Send congratulations</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#updateinvitationlink"><strong>updateInvitationLink</strong></a></td>
        <td><strong>PUT</strong> api/2.0/portal/users/invitationlink</td>
        <td>Update an invitation link</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Rooms</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>RoomsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#addroomtags"><strong>addRoomTags</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}/tags</td>
        <td>Attach tags to a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#archiveroom"><strong>archiveRoom</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}/archive</td>
        <td>Archive a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#changeroomcover"><strong>changeRoomCover</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/{id}/cover</td>
        <td>Change the room cover</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroom"><strong>createRoom</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms</td>
        <td>Create a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomfromtemplate"><strong>createRoomFromTemplate</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/fromtemplate</td>
        <td>Create a room from the template</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomlogo"><strong>createRoomLogo</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/{id}/logo</td>
        <td>Set the room logo</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomtag"><strong>createRoomTag</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/tags</td>
        <td>Create a room tag</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomtemplate"><strong>createRoomTemplate</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/roomtemplate</td>
        <td>Create a room template</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomthirdparty"><strong>createRoomThirdParty</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/thirdparty/{id}</td>
        <td>Create a third-party room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#deletecustomtags"><strong>deleteCustomTags</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/tags</td>
        <td>Delete the custom room tags</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#deleteroom"><strong>deleteRoom</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/rooms/{id}</td>
        <td>Remove a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#deleteroomlogo"><strong>deleteRoomLogo</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/rooms/{id}/logo</td>
        <td>Remove a room logo</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#deleteroomtags"><strong>deleteRoomTags</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/rooms/{id}/tags</td>
        <td>Detach tags from a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getexternaldbsyncstatus"><strong>getExternalDbSyncStatus</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/externaldbsync</td>
        <td>Get external DB sync status</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getnewroomitems"><strong>getNewRoomItems</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/news</td>
        <td>Get new items in a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getpublicsettings"><strong>getPublicSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/roomtemplate/{id}/public</td>
        <td>Get room template public access</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomaifolder"><strong>getRoomAiFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/ai</td>
        <td>Get the skills folder of an Instructions room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomcovers"><strong>getRoomCovers</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/covers</td>
        <td>Get room cover gallery</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomcreatingstatus"><strong>getRoomCreatingStatus</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/fromtemplate/status</td>
        <td>Get the room creation progress</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomindexexport"><strong>getRoomIndexExport</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/indexexport</td>
        <td>Get the room index export</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroominfo"><strong>getRoomInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}</td>
        <td>Get room information</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomlinks"><strong>getRoomLinks</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/links</td>
        <td>Get the room links</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomsecurityinfo"><strong>getRoomSecurityInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/share</td>
        <td>Get the room access rights</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomtagsinfo"><strong>getRoomTagsInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/tags</td>
        <td>Get available room tags</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomtemplatecreatingstatus"><strong>getRoomTemplateCreatingStatus</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/roomtemplate/status</td>
        <td>Get room template creation status</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomsfolder"><strong>getRoomsFolder</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms</td>
        <td>Get rooms</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomsnewitems"><strong>getRoomsNewItems</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/news</td>
        <td>Get new items in all rooms</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomsprimaryexternallink"><strong>getRoomsPrimaryExternalLink</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/link</td>
        <td>Get the room primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#hastaglinks"><strong>hasTagLinks</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/tags/{tagName}/haslinks</td>
        <td>Check room tag usage</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#pinroom"><strong>pinRoom</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}/pin</td>
        <td>Pin a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#reorderroom"><strong>reorderRoom</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}/reorder</td>
        <td>Reorder room contents</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#resendemailinvitations"><strong>resendEmailInvitations</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/{id}/resend</td>
        <td>Resend the room invitations</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#searchrooms"><strong>searchRooms</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/search</td>
        <td>Search the rooms by metadata</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#setpublicsettings"><strong>setPublicSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/roomtemplate/public</td>
        <td>Set room template public access</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#setroomlink"><strong>setRoomLink</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}/links</td>
        <td>Set the room external or invitation link</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#setroomsecurity"><strong>setRoomSecurity</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}/share</td>
        <td>Set the room access rights</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#startexternaldbsync"><strong>startExternalDbSync</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/{id}/externaldbsync</td>
        <td>Start external DB sync</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#startroomindexexport"><strong>startRoomIndexExport</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/{id}/indexexport</td>
        <td>Start the room index export</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#terminateroomindexexport"><strong>terminateRoomIndexExport</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/rooms/indexexport</td>
        <td>Terminate the room index export</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#unarchiveroom"><strong>unarchiveRoom</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}/unarchive</td>
        <td>Unarchive a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#unpinroom"><strong>unpinRoom</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}/unpin</td>
        <td>Unpin a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#updateroom"><strong>updateRoom</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}</td>
        <td>Update a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#updateroomtag"><strong>updateRoomTag</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/tags</td>
        <td>Rename a room tag</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#uploadroomlogo"><strong>uploadRoomLogo</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/logos</td>
        <td>Upload a room logo image</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#createknowledgebasefromroom"><strong>createKnowledgeBaseFromRoom</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/{id}/knowledgebase</td>
        <td>Create knowledge base from a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#getknowledgebasecreatingstatus"><strong>getKnowledgeBaseCreatingStatus</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/knowledgebase/status</td>
        <td>Get the knowledge base creation progress</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#getknowledgebasesourcesummary"><strong>getKnowledgeBaseSourceSummary</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/knowledgebase/summary</td>
        <td>Get the knowledge base source summary</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#getprojectmodel"><strong>getProjectModel</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/model</td>
        <td>Get the AI agent model</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#getprojectsources"><strong>getProjectSources</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/sources</td>
        <td>Get the AI agent sources</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#getroomprojects"><strong>getRoomProjects</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/projects</td>
        <td>Get the AI agents of a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#getroomskills"><strong>getRoomSkills</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/skills</td>
        <td>Get the skills of an AI room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#getroomsskills"><strong>getRoomsSkills</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/skills</td>
        <td>Get the skills of skill sets</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#getthreadartifacts"><strong>getThreadArtifacts</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/threads/{threadId}/artifacts</td>
        <td>Get the AI thread artifacts</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#getthreadattachments"><strong>getThreadAttachments</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/rooms/{id}/threads/{threadId}/attachments</td>
        <td>Get the AI thread attachments</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#linkprojectsources"><strong>linkProjectSources</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/rooms/{id}/sources</td>
        <td>Link sources to an AI agent</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#setprojectmodel"><strong>setProjectModel</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/rooms/{id}/model</td>
        <td>Set the AI agent model</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAIApi.md#unlinkprojectsources"><strong>unlinkProjectSources</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/rooms/{id}/sources</td>
        <td>Unlink sources from an AI agent</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>GroupsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#addroomgroup"><strong>addRoomGroup</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/group</td>
        <td>Add a new room group</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#changeroomgroupicon"><strong>changeRoomGroupIcon</strong></a></td>
        <td><strong>POST</strong> api/2.0/files/group/{id}/icon</td>
        <td>Change room group icon</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#deleteroomgroup"><strong>deleteRoomGroup</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/files/group/{id}</td>
        <td>Delete a room group</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#getroomgroupinfo"><strong>getRoomGroupInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/group/{id}</td>
        <td>Get room group info</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#getroomgroups"><strong>getRoomGroups</strong></a></td>
        <td><strong>GET</strong> api/2.0/files/group</td>
        <td>List room groups</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#updateroomgroup"><strong>updateRoomGroup</strong></a></td>
        <td><strong>PUT</strong> api/2.0/files/group/{id}</td>
        <td>Update room group</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PrivacyRoomApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#deletekeys"><strong>deleteKeys</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/privacyroom/keys/{id}</td>
        <td>Delete an encryption key</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#getroomcandidatekeys"><strong>getRoomCandidateKeys</strong></a></td>
        <td><strong>GET</strong> api/2.0/privacyroom/{roomId}/access/candidates</td>
        <td>Get public keys of room invitees</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#getroommissingfilekeys"><strong>getRoomMissingFileKeys</strong></a></td>
        <td><strong>GET</strong> api/2.0/privacyroom/{roomId}/access/missing</td>
        <td>Get missing file keys of a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#getuserkeys"><strong>getUserKeys</strong></a></td>
        <td><strong>GET</strong> api/2.0/privacyroom/keys</td>
        <td>Get own encryption keys</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#getuserkeysforroom"><strong>getUserKeysForRoom</strong></a></td>
        <td><strong>GET</strong> api/2.0/privacyroom/{roomId}/access</td>
        <td>Get private room access keys</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#replacekey"><strong>replaceKey</strong></a></td>
        <td><strong>PUT</strong> api/2.0/privacyroom/keys</td>
        <td>Rotate an encryption key</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#setkeys"><strong>setKeys</strong></a></td>
        <td><strong>POST</strong> api/2.0/privacyroom/keys</td>
        <td>Create an encryption key</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Security</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AccessToDevToolsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAccessToDevToolsApi.md#settenantdevtoolsaccesssettings"><strong>setTenantDevToolsAccessSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/devtoolsaccess</td>
        <td>Set the Developer Tools access settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ActiveConnectionsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#getallactiveconnections"><strong>getAllActiveConnections</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/activeconnections</td>
        <td>Get active connections</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#logoutactiveconnection"><strong>logOutActiveConnection</strong></a></td>
        <td><strong>PUT</strong> api/2.0/security/activeconnections/logout/{loginEventId}</td>
        <td>Log out one connection</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#logoutallactiveconnectionschangepassword"><strong>logOutAllActiveConnectionsChangePassword</strong></a></td>
        <td><strong>PUT</strong> api/2.0/security/activeconnections/logoutallchangepassword</td>
        <td>Log out and reset password</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#logoutallactiveconnectionsforuser"><strong>logOutAllActiveConnectionsForUser</strong></a></td>
        <td><strong>PUT</strong> api/2.0/security/activeconnections/logoutall/{userId}</td>
        <td>Log out a user everywhere</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#logoutallexceptthisconnection"><strong>logOutAllExceptThisConnection</strong></a></td>
        <td><strong>PUT</strong> api/2.0/security/activeconnections/logoutallexceptthis</td>
        <td>Log out other connections</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AuditTrailDataApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#createaudittrailreport"><strong>createAuditTrailReport</strong></a></td>
        <td><strong>POST</strong> api/2.0/security/audit/events/report</td>
        <td>Start audit trail report</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getauditeventsbyfilter"><strong>getAuditEventsByFilter</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/audit/events/filter</td>
        <td>Get filtered audit events</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getauditsettings"><strong>getAuditSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/audit/settings/lifetime</td>
        <td>Get audit lifetime settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getaudittrailmappers"><strong>getAuditTrailMappers</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/audit/mappers</td>
        <td>Get audit trail mappers</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getaudittrailreport"><strong>getAuditTrailReport</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/audit/events/report</td>
        <td>Get audit trail report status</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getaudittrailtypes"><strong>getAuditTrailTypes</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/audit/types</td>
        <td>Get audit trail types</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getlastauditevents"><strong>getLastAuditEvents</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/audit/events/last</td>
        <td>Get recent audit events</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#setauditsettings"><strong>setAuditSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/security/audit/settings/lifetime</td>
        <td>Set audit lifetime settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#terminateaudittrailreport"><strong>terminateAuditTrailReport</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/security/audit/events/report</td>
        <td>Terminate audit trail report</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>BannersVisibilityApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityBannersVisibilityApi.md#settenantbannersettings"><strong>setTenantBannerSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/banner</td>
        <td>Set the banners visibility</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>CSPApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityCSPApi.md#configurecsp"><strong>configureCsp</strong></a></td>
        <td><strong>POST</strong> api/2.0/security/csp</td>
        <td>Configure CSP settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityCSPApi.md#getcspsettings"><strong>getCspSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/csp</td>
        <td>Get CSP settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>FirebaseApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityFirebaseApi.md#docregisterpusnnotificationdevice"><strong>docRegisterPusnNotificationDevice</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/push/docregisterdevice</td>
        <td>Register a push device</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityFirebaseApi.md#subscribedocumentspushnotification"><strong>subscribeDocumentsPushNotification</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/push/docsubscribe</td>
        <td>Set push subscription</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>LoginHistoryApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#createloginhistoryreport"><strong>createLoginHistoryReport</strong></a></td>
        <td><strong>POST</strong> api/2.0/security/audit/login/report</td>
        <td>Start login history report</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#getlastloginevents"><strong>getLastLoginEvents</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/audit/login/last</td>
        <td>Get recent login events</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#getlogineventsbyfilter"><strong>getLoginEventsByFilter</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/audit/login/filter</td>
        <td>Get filtered login events</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#getloginhistoryreport"><strong>getLoginHistoryReport</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/audit/login/report</td>
        <td>Get login history report status</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#terminateloginhistoryreport"><strong>terminateLoginHistoryReport</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/security/audit/login/report</td>
        <td>Terminate login history report</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>OAuth2Api</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityOAuth2Api.md#generatejwttoken"><strong>generateJwtToken</strong></a></td>
        <td><strong>GET</strong> api/2.0/security/oauth2/token</td>
        <td>Generate JWT token</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SMTPSettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySMTPSettingsApi.md#getsmtpoperationstatus"><strong>getSmtpOperationStatus</strong></a></td>
        <td><strong>GET</strong> api/2.0/smtpsettings/smtp/test/status</td>
        <td>Get SMTP test status</td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySMTPSettingsApi.md#getsmtpsettings"><strong>getSmtpSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/smtpsettings/smtp</td>
        <td>Get SMTP settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySMTPSettingsApi.md#resetsmtpsettings"><strong>resetSmtpSettings</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/smtpsettings/smtp</td>
        <td>Reset SMTP settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySMTPSettingsApi.md#savesmtpsettings"><strong>saveSmtpSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/smtpsettings/smtp</td>
        <td>Save SMTP settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySMTPSettingsApi.md#testsmtpsettings"><strong>testSmtpSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/smtpsettings/smtp/test</td>
        <td>Test SMTP settings</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Settings</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AccessToDevToolsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsAccessToDevToolsApi.md#gettenantaccessdevtoolssettings"><strong>getTenantAccessDevToolsSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/devtoolsaccess</td>
        <td>Get the Developer Tools access settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AuthorizationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsAuthorizationApi.md#getauthservices"><strong>getAuthServices</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/authservice</td>
        <td>Get the authorization services</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsAuthorizationApi.md#saveauthkeys"><strong>saveAuthKeys</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/authservice</td>
        <td>Save the authorization keys</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsAuthorizationApi.md#testexternaldatabaseconnection"><strong>testExternalDatabaseConnection</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/authservice/externaldb/test</td>
        <td>Test external database connection</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>BannersVisibilityApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsBannersVisibilityApi.md#gettenantbannersettings"><strong>getTenantBannerSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/banner</td>
        <td>Get the banners visibility</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>CommonSettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#closeadminhelper"><strong>closeAdminHelper</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/closeadminhelper</td>
        <td>Close the admin helper</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#completewizard"><strong>completeWizard</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/wizard/complete</td>
        <td>Complete the Wizard settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#configuredeeplink"><strong>configureDeepLink</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/deeplink</td>
        <td>Configure the deep link settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#deleteportalcolortheme"><strong>deletePortalColorTheme</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/colortheme</td>
        <td>Delete a color theme</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getdeeplinksettings"><strong>getDeepLinkSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/deeplink</td>
        <td>Get the deep link settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getpaymentsettings"><strong>getPaymentSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/payment</td>
        <td>Get the payment settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getportalcolortheme"><strong>getPortalColorTheme</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/colortheme</td>
        <td>Get a color theme</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getportalhostname"><strong>getPortalHostname</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/machine</td>
        <td>Get the portal hostname</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getportallogo"><strong>getPortalLogo</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/logo</td>
        <td>Get a portal logo</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getportalsettings"><strong>getPortalSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings</td>
        <td>Get the portal settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getsocketsettings"><strong>getSocketSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/socket</td>
        <td>Get the socket settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getsupportedcultures"><strong>getSupportedCultures</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/cultures</td>
        <td>Get supported languages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#gettenantaiaccesssettings"><strong>getTenantAiAccessSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/ai-access</td>
        <td>Get the AI access settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#gettenantuserinvitationsettings"><strong>getTenantUserInvitationSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/invitationsettings</td>
        <td>Get the user invitation settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#gettimezones"><strong>getTimeZones</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/timezones</td>
        <td>Get time zones</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#savedefaultfolder"><strong>saveDefaultFolder</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/defaultfolder</td>
        <td>Set the default folder</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#savednssettings"><strong>saveDnsSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/dns</td>
        <td>Save the DNS settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#savemaildomainsettings"><strong>saveMailDomainSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/maildomainsettings</td>
        <td>Save the mail domain settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#saveportalcolortheme"><strong>savePortalColorTheme</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/colortheme</td>
        <td>Save a color theme</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#settenantaiaccesssettings"><strong>setTenantAiAccessSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/ai-access</td>
        <td>Set the AI access settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#updateemailactivationsettings"><strong>updateEmailActivationSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/emailactivation</td>
        <td>Update the email activation settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#updateinvitationsettings"><strong>updateInvitationSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/invitationsettings</td>
        <td>Update the user invitation settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>CookiesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCookiesApi.md#getcookiesettings"><strong>getCookieSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/cookiesettings</td>
        <td>Get the cookie lifetime settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCookiesApi.md#updatecookiesettings"><strong>updateCookieSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/cookiesettings</td>
        <td>Update the cookie lifetime settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>DocsCloudApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#calculatedevpack"><strong>calculateDevPack</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/docscloud/calculatedevpack</td>
        <td>Calculate the Docs Connect Dev Pack switch cost</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#createtenantquotareport"><strong>createTenantQuotaReport</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/docscloud/tenant/quota/report</td>
        <td>Start the Docs Connect quota report</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenant"><strong>getTenant</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/docscloud/tenant</td>
        <td>Get the Docs Connect tenant</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantconfig"><strong>getTenantConfig</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/docscloud/tenant/config</td>
        <td>Get the Docs Connect tenant configuration</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantinfo"><strong>getTenantInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/docscloud/tenant/info</td>
        <td>Get the Docs Connect tenant information</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantquota"><strong>getTenantQuota</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/docscloud/tenant/quota</td>
        <td>Get the Docs Connect tenant quota</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantquotareport"><strong>getTenantQuotaReport</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/docscloud/tenant/quota/report</td>
        <td>Get the Docs Connect quota report status</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantusage"><strong>getTenantUsage</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/docscloud/tenant/usage</td>
        <td>Get the Docs Connect tenant usage</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#startdocscloudtrial"><strong>startDocsCloudTrial</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/docscloud/trial</td>
        <td>Start the Docs Connect trial</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#switchtodevpack"><strong>switchToDevPack</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/docscloud/switchtodevpack</td>
        <td>Switch Docs Connect to Docs Connect Dev Pack</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#terminatetenantquotareport"><strong>terminateTenantQuotaReport</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/docscloud/tenant/quota/report</td>
        <td>Terminate the Docs Connect quota report</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#updatetenantconfig"><strong>updateTenantConfig</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/docscloud/tenant/config</td>
        <td>Update the Docs Connect tenant configuration</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>EncryptionApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsEncryptionApi.md#getstorageencryptionprogress"><strong>getStorageEncryptionProgress</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/encryption/progress</td>
        <td>Get the storage encryption progress</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsEncryptionApi.md#getstorageencryptionsettings"><strong>getStorageEncryptionSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/encryption/settings</td>
        <td>Get the storage encryption settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsEncryptionApi.md#startstorageencryption"><strong>startStorageEncryption</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/encryption/start</td>
        <td>Start the storage encryption</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>GreetingSettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsGreetingSettingsApi.md#getgreetingsettings"><strong>getGreetingSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/greetingsettings</td>
        <td>Get greeting settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsGreetingSettingsApi.md#getisdefaultgreetingsettings"><strong>getIsDefaultGreetingSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/greetingsettings/isdefault</td>
        <td>Check the default greeting settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsGreetingSettingsApi.md#restoregreetingsettings"><strong>restoreGreetingSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/greetingsettings/restore</td>
        <td>Restore the greeting settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsGreetingSettingsApi.md#savegreetingsettings"><strong>saveGreetingSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/greetingsettings</td>
        <td>Save the greeting settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>IPRestrictionsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsIPRestrictionsApi.md#getiprestrictions"><strong>getIpRestrictions</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/iprestrictions</td>
        <td>Get IP restrictions</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsIPRestrictionsApi.md#readiprestrictionssettings"><strong>readIpRestrictionsSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/iprestrictions/settings</td>
        <td>Get IP restriction settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsIPRestrictionsApi.md#saveiprestrictions"><strong>saveIpRestrictions</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/iprestrictions</td>
        <td>Save IP restrictions</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsIPRestrictionsApi.md#updateiprestrictionssettings"><strong>updateIpRestrictionsSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/iprestrictions/settings</td>
        <td>Update IP restriction settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>LicenseApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLicenseApi.md#acceptlicense"><strong>acceptLicense</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/license/accept</td>
        <td>Activate a license</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLicenseApi.md#getislicenserequired"><strong>getIsLicenseRequired</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/license/required</td>
        <td>Check if a license is required</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLicenseApi.md#refreshlicense"><strong>refreshLicense</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/license/refresh</td>
        <td>Refresh the license</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLicenseApi.md#uploadlicense"><strong>uploadLicense</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/license</td>
        <td>Upload a license</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>LoginSettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLoginSettingsApi.md#getloginsettings"><strong>getLoginSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/security/loginsettings</td>
        <td>Get login settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLoginSettingsApi.md#setdefaultloginsettings"><strong>setDefaultLoginSettings</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/security/loginsettings</td>
        <td>Reset login settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLoginSettingsApi.md#updateloginsettings"><strong>updateLoginSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/security/loginsettings</td>
        <td>Update login settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>MessagesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsMessagesApi.md#enableadminmessagesettings"><strong>enableAdminMessageSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/messagesettings</td>
        <td>Enable or disable administrator messages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsMessagesApi.md#sendadminmail"><strong>sendAdminMail</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/sendadmmail</td>
        <td>Send a message to the administrator</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsMessagesApi.md#sendjoininvitemail"><strong>sendJoinInviteMail</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/sendjoininvite</td>
        <td>Send an invitation email</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>NotificationsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#getnotificationchannels"><strong>getNotificationChannels</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/notification/channels</td>
        <td>Get notification channels</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#getnotificationsettings"><strong>getNotificationSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/notification/{type}</td>
        <td>Check notification availability</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#getroomsnotificationsettings"><strong>getRoomsNotificationSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/notification/rooms</td>
        <td>Get muted rooms</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#setnotificationsettings"><strong>setNotificationSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/notification</td>
        <td>Set notification status</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#setroomsnotificationstatus"><strong>setRoomsNotificationStatus</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/notification/rooms</td>
        <td>Mute or unmute a room</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>OwnerApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsOwnerApi.md#sendownerchangeinstructions"><strong>sendOwnerChangeInstructions</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/owner</td>
        <td>Start the portal owner change</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsOwnerApi.md#updateportalowner"><strong>updatePortalOwner</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/owner</td>
        <td>Confirm the portal owner change</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>QuotaApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsQuotaApi.md#getuserquotasettings"><strong>getUserQuotaSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/userquotasettings</td>
        <td>Get the user quota settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsQuotaApi.md#saveaiagentquotasettings"><strong>saveAiAgentQuotaSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/aiagentquotasettings</td>
        <td>Save the AI Agent quota settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsQuotaApi.md#saveroomquotasettings"><strong>saveRoomQuotaSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/roomquotasettings</td>
        <td>Save the room quota settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsQuotaApi.md#settenantquotasettings"><strong>setTenantQuotaSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/tenantquotasettings</td>
        <td>Save the tenant quota settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>RebrandingApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#deleteadditionalwhitelabelsettings"><strong>deleteAdditionalWhiteLabelSettings</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/rebranding/additional</td>
        <td>Delete the additional white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#deletecompanywhitelabelsettings"><strong>deleteCompanyWhiteLabelSettings</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/rebranding/company</td>
        <td>Delete the company white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getadditionalwhitelabelsettings"><strong>getAdditionalWhiteLabelSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/rebranding/additional</td>
        <td>Get the additional white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getcompanywhitelabelsettings"><strong>getCompanyWhiteLabelSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/rebranding/company</td>
        <td>Get the company white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getenablewhitelabel"><strong>getEnableWhitelabel</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/enablewhitelabel</td>
        <td>Check the white label availability</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getisdefaultwhitelabellogotext"><strong>getIsDefaultWhiteLabelLogoText</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/whitelabel/logotext/isdefault</td>
        <td>Check the default logo text</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getisdefaultwhitelabellogos"><strong>getIsDefaultWhiteLabelLogos</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/whitelabel/logos/isdefault</td>
        <td>Check the default white label logos</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getlicensordata"><strong>getLicensorData</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/companywhitelabel</td>
        <td>Get the licensor data</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getwhitelabellogotext"><strong>getWhiteLabelLogoText</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/whitelabel/logotext</td>
        <td>Get the white label logo text</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getwhitelabellogos"><strong>getWhiteLabelLogos</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/whitelabel/logos</td>
        <td>Get the white label logos</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#restorewhitelabellogotext"><strong>restoreWhiteLabelLogoText</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/whitelabel/logotext/restore</td>
        <td>Restore the white label logo text</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#restorewhitelabellogos"><strong>restoreWhiteLabelLogos</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/whitelabel/logos/restore</td>
        <td>Restore the white label logos</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#saveadditionalwhitelabelsettings"><strong>saveAdditionalWhiteLabelSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/rebranding/additional</td>
        <td>Save the additional white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#savecompanywhitelabelsettings"><strong>saveCompanyWhiteLabelSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/rebranding/company</td>
        <td>Save the company white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#savewhitelabellogotext"><strong>saveWhiteLabelLogoText</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/whitelabel/logotext/save</td>
        <td>Save the white label logo text</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#savewhitelabelsettings"><strong>saveWhiteLabelSettings</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/whitelabel/logos/save</td>
        <td>Save the white label logos</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#savewhitelabelsettingsfromfiles"><strong>saveWhiteLabelSettingsFromFiles</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/whitelabel/logos/savefromfiles</td>
        <td>Save the logos from files</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SSOApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSSOApi.md#getdefaultssosettingsv2"><strong>getDefaultSsoSettingsV2</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/ssov2/default</td>
        <td>Get the default SSO settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSSOApi.md#getssosettingsv2"><strong>getSsoSettingsV2</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/ssov2</td>
        <td>Get the SSO settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSSOApi.md#getssosettingsv2constants"><strong>getSsoSettingsV2Constants</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/ssov2/constants</td>
        <td>Get the SSO settings constants</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSSOApi.md#resetssosettingsv2"><strong>resetSsoSettingsV2</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/ssov2</td>
        <td>Reset the SSO settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSSOApi.md#savessosettingsv2"><strong>saveSsoSettingsV2</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/ssov2</td>
        <td>Save the SSO settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SecurityApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getenabledmodules"><strong>getEnabledModules</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/security/modules</td>
        <td>Get enabled modules</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getisproductadministrator"><strong>getIsProductAdministrator</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/security/administrator</td>
        <td>Check product administrator</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getpasswordsettings"><strong>getPasswordSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/security/password</td>
        <td>Get password settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getproductadministrators"><strong>getProductAdministrators</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/security/administrator/{productId}</td>
        <td>Get product administrators</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getwebitemsecurityinfo"><strong>getWebItemSecurityInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/security/{id}</td>
        <td>Check module availability</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getwebitemsettingssecurityinfo"><strong>getWebItemSettingsSecurityInfo</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/security</td>
        <td>Get module access settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#setaccesstowebitems"><strong>setAccessToWebItems</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/security/access</td>
        <td>Set access to modules in bulk</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#setproductadministrator"><strong>setProductAdministrator</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/security/administrator</td>
        <td>Set product administrator</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#setwebitemsecurity"><strong>setWebItemSecurity</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/security</td>
        <td>Set module access</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#updatepasswordsettings"><strong>updatePasswordSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/security/password</td>
        <td>Update password settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>StatisticsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStatisticsApi.md#getspaceusagestatistics"><strong>getSpaceUsageStatistics</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/statistics/spaceusage/{id}</td>
        <td>Get the space usage statistics</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>StorageApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getallbackupstorages"><strong>getAllBackupStorages</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/storage/backup</td>
        <td>Get the backup storages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getallcdnstorages"><strong>getAllCdnStorages</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/storage/cdn</td>
        <td>Get the CDN storages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getallstorages"><strong>getAllStorages</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/storage</td>
        <td>Get the portal storages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getamazons3regions"><strong>getAmazonS3Regions</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/storage/s3/regions</td>
        <td>Get the Amazon S3 regions</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getstorageprogress"><strong>getStorageProgress</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/storage/progress</td>
        <td>Get the storage migration progress</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#resetcdntodefault"><strong>resetCdnToDefault</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/storage/cdn</td>
        <td>Reset the CDN storage settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#resetstoragetodefault"><strong>resetStorageToDefault</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/storage</td>
        <td>Reset the storage settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#updatecdnstorage"><strong>updateCdnStorage</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/storage/cdn</td>
        <td>Update the CDN storage</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#updatestorage"><strong>updateStorage</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/storage</td>
        <td>Switch the portal storage</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>TFASettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTFASettingsApi.md#gettfaappcodes"><strong>getTfaAppCodes</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/tfaappcodes</td>
        <td>Get the TFA backup codes</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTFASettingsApi.md#gettfaconfirmdata"><strong>getTfaConfirmData</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/tfaapp/confirm</td>
        <td>Get TFA confirmation data</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTFASettingsApi.md#gettfasettings"><strong>getTfaSettings</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/tfaapp</td>
        <td>Get the TFA settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTFASettingsApi.md#tfaappgeneratesetupcode"><strong>tfaAppGenerateSetupCode</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/tfaapp/setup</td>
        <td>Generate the TFA setup code</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTFASettingsApi.md#tfavalidateauthcode"><strong>tfaValidateAuthCode</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/tfaapp/validate</td>
        <td>Validate the TFA code</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTFASettingsApi.md#unlinktfaapp"><strong>unlinkTfaApp</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/tfaappnewapp</td>
        <td>Unlink the TFA application</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTFASettingsApi.md#updatetfaappcodes"><strong>updateTfaAppCodes</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/tfaappnewcodes</td>
        <td>Regenerate the TFA backup codes</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTFASettingsApi.md#updatetfasettings"><strong>updateTfaSettings</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/tfaapp</td>
        <td>Update the TFA settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTFASettingsApi.md#updatetfasettingslink"><strong>updateTfaSettingsLink</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/tfaappwithlink</td>
        <td>Update TFA settings with a link</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>TelegramApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTelegramApi.md#checktelegram"><strong>checkTelegram</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/telegram/check</td>
        <td>Check the Telegram connection</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTelegramApi.md#linktelegram"><strong>linkTelegram</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/telegram/link</td>
        <td>Get the Telegram link</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTelegramApi.md#unlinktelegram"><strong>unlinkTelegram</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/telegram/link</td>
        <td>Unlink Telegram</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>WebhooksApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#createwebhook"><strong>createWebhook</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/webhook</td>
        <td>Create a webhook</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#enablewebhook"><strong>enableWebhook</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/webhook/enable</td>
        <td>Switch a webhook on or off</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#gettenantwebhooks"><strong>getTenantWebhooks</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/webhook</td>
        <td>Get the portal webhooks</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#getwebhooktriggers"><strong>getWebhookTriggers</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/webhook/triggers</td>
        <td>Get the webhook triggers</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#getwebhookslogs"><strong>getWebhooksLogs</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/webhooks/log</td>
        <td>Get the webhook delivery log</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#removewebhook"><strong>removeWebhook</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/webhook/{id}</td>
        <td>Remove a webhook</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#retrywebhook"><strong>retryWebhook</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/webhook/{id}/retry</td>
        <td>Retry a webhook delivery</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#retrywebhooks"><strong>retryWebhooks</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/webhook/retry</td>
        <td>Retry webhook deliveries</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#updatewebhook"><strong>updateWebhook</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/webhook</td>
        <td>Update a webhook</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>WebpluginsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#addwebpluginfromfile"><strong>addWebPluginFromFile</strong></a></td>
        <td><strong>POST</strong> api/2.0/settings/webplugins</td>
        <td>Add a web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#deletememberwebplugin"><strong>deleteMemberWebPlugin</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/personalwebplugins/plugins/{userId}/{name}</td>
        <td>Delete a member's web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#deletewebplugin"><strong>deleteWebPlugin</strong></a></td>
        <td><strong>DELETE</strong> api/2.0/settings/webplugins/{name}</td>
        <td>Delete a web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#getmemberswebplugins"><strong>getMembersWebPlugins</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/personalwebplugins/plugins</td>
        <td>List members' web plugins</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#getwebplugin"><strong>getWebPlugin</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/webplugins/{name}</td>
        <td>Get a web plugin by name</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#getwebplugins"><strong>getWebPlugins</strong></a></td>
        <td><strong>GET</strong> api/2.0/settings/webplugins</td>
        <td>Get web plugins</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#refreshwebplugin"><strong>refreshWebPlugin</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/webplugins/{name}/refresh</td>
        <td>Refresh a web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#setmemberwebplugin"><strong>setMemberWebPlugin</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/personalwebplugins/plugins/{userId}/{name}</td>
        <td>Switch a member's web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#updatewebplugin"><strong>updateWebPlugin</strong></a></td>
        <td><strong>PUT</strong> api/2.0/settings/webplugins/{name}</td>
        <td>Update a web plugin</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>ThirdParty</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>ThirdPartyApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/ThirdPartyApi.md#getthirdpartycode"><strong>getThirdPartyCode</strong></a></td>
        <td><strong>GET</strong> api/2.0/thirdparty/{provider}</td>
        <td>Get provider consent URL</td>
      </tr>
    </tbody>
  </table>

</details>

<details>
<a id="documentation-for-models"></a>
## Documentation for Models

 - [onlyoffice.docspace.api.sdk.models.AccessRequestKeyDto](docs/AccessRequestKeyDto.md)
 - [onlyoffice.docspace.api.sdk.models.AccountEntryArrayWrapper](docs/AccountEntryArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AccountEntryDto](docs/AccountEntryDto.md)
 - [onlyoffice.docspace.api.sdk.models.AccountInfoArrayWrapper](docs/AccountInfoArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AccountInfoDto](docs/AccountInfoDto.md)
 - [onlyoffice.docspace.api.sdk.models.AccountLoginType](docs/AccountLoginType.md)
 - [onlyoffice.docspace.api.sdk.models.AccountSearchArea](docs/AccountSearchArea.md)
 - [onlyoffice.docspace.api.sdk.models.AceShortArrayWrapper](docs/AceShortArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AceShortDto](docs/AceShortDto.md)
 - [onlyoffice.docspace.api.sdk.models.ActionLinkActionRequest](docs/ActionLinkActionRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ActionLinkRequest](docs/ActionLinkRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ActionType](docs/ActionType.md)
 - [onlyoffice.docspace.api.sdk.models.ActiveConnectionsDto](docs/ActiveConnectionsDto.md)
 - [onlyoffice.docspace.api.sdk.models.ActiveConnectionsItemDto](docs/ActiveConnectionsItemDto.md)
 - [onlyoffice.docspace.api.sdk.models.ActiveConnectionsWrapper](docs/ActiveConnectionsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ActiveServiceArrayWrapper](docs/ActiveServiceArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ActiveServiceDto](docs/ActiveServiceDto.md)
 - [onlyoffice.docspace.api.sdk.models.AdditionalResourcesDto](docs/AdditionalResourcesDto.md)
 - [onlyoffice.docspace.api.sdk.models.AdditionalResourcesWrapper](docs/AdditionalResourcesWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AdditionalWhiteLabelSettingsDto](docs/AdditionalWhiteLabelSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.AdditionalWhiteLabelSettingsRequestDto](docs/AdditionalWhiteLabelSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.AdditionalWhiteLabelSettingsWrapper](docs/AdditionalWhiteLabelSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AdminMessageBaseSettingsRequestDto](docs/AdminMessageBaseSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.AdminMessageSettingsRequestDto](docs/AdminMessageSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiActionArgs](docs/AiActionArgs.md)
 - [onlyoffice.docspace.api.sdk.models.AiActionArgsPrompt](docs/AiActionArgsPrompt.md)
 - [onlyoffice.docspace.api.sdk.models.AiActionType](docs/AiActionType.md)
 - [onlyoffice.docspace.api.sdk.models.AiApproveToolCallRequest](docs/AiApproveToolCallRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiAssignmentMutationResult](docs/AiAssignmentMutationResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiAssignmentsAssignRequest](docs/AiAssignmentsAssignRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiAssignmentsCascadeProfileDeleteRequest](docs/AiAssignmentsCascadeProfileDeleteRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiAssignmentsExpanded](docs/AiAssignmentsExpanded.md)
 - [onlyoffice.docspace.api.sdk.models.AiAssignmentsGetAllAssignments200Response](docs/AiAssignmentsGetAllAssignments200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiAttachment](docs/AiAttachment.md)
 - [onlyoffice.docspace.api.sdk.models.AiAttachmentFormKeysInner](docs/AiAttachmentFormKeysInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiAttachmentsLinkToMessageRequest](docs/AiAttachmentsLinkToMessageRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiAttachmentsSaveFileRequest](docs/AiAttachmentsSaveFileRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiAttachmentsSaveFileRequestInput](docs/AiAttachmentsSaveFileRequestInput.md)
 - [onlyoffice.docspace.api.sdk.models.AiAttachmentsSaveFilesManyRequest](docs/AiAttachmentsSaveFilesManyRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiBuiltinProviderType](docs/AiBuiltinProviderType.md)
 - [onlyoffice.docspace.api.sdk.models.AiBulkAssignmentResult](docs/AiBulkAssignmentResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiBulkAssignmentResultErrorsInner](docs/AiBulkAssignmentResultErrorsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiByokKey](docs/AiByokKey.md)
 - [onlyoffice.docspace.api.sdk.models.AiByokKeyInput](docs/AiByokKeyInput.md)
 - [onlyoffice.docspace.api.sdk.models.AiByokModel](docs/AiByokModel.md)
 - [onlyoffice.docspace.api.sdk.models.AiByokProvider](docs/AiByokProvider.md)
 - [onlyoffice.docspace.api.sdk.models.AiChatErrorPayload](docs/AiChatErrorPayload.md)
 - [onlyoffice.docspace.api.sdk.models.AiChatEvent](docs/AiChatEvent.md)
 - [onlyoffice.docspace.api.sdk.models.AiChatPriceDto](docs/AiChatPriceDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiChatToolPermissionMode](docs/AiChatToolPermissionMode.md)
 - [onlyoffice.docspace.api.sdk.models.AiChatToolPrefsScope](docs/AiChatToolPrefsScope.md)
 - [onlyoffice.docspace.api.sdk.models.AiConfigDto](docs/AiConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiContextFolder](docs/AiContextFolder.md)
 - [onlyoffice.docspace.api.sdk.models.AiContextRoom](docs/AiContextRoom.md)
 - [onlyoffice.docspace.api.sdk.models.AiContextRoomKind](docs/AiContextRoomKind.md)
 - [onlyoffice.docspace.api.sdk.models.AiContextRoomRef](docs/AiContextRoomRef.md)
 - [onlyoffice.docspace.api.sdk.models.AiCreateProfileInput](docs/AiCreateProfileInput.md)
 - [onlyoffice.docspace.api.sdk.models.AiCreatePromptInput](docs/AiCreatePromptInput.md)
 - [onlyoffice.docspace.api.sdk.models.AiDocspaceProfile](docs/AiDocspaceProfile.md)
 - [onlyoffice.docspace.api.sdk.models.AiEditorToolsCall200Response](docs/AiEditorToolsCall200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiEditorToolsCallRequest](docs/AiEditorToolsCallRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiEditorToolsCallRequestKnowledgeRoomIdsInner](docs/AiEditorToolsCallRequestKnowledgeRoomIdsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiEditorToolsList200Response](docs/AiEditorToolsList200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiEditorToolsList200ResponseToolsInner](docs/AiEditorToolsList200ResponseToolsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiEmbeddingPriceDto](docs/AiEmbeddingPriceDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiEmbeddingProviderType](docs/AiEmbeddingProviderType.md)
 - [onlyoffice.docspace.api.sdk.models.AiEntryMetadata](docs/AiEntryMetadata.md)
 - [onlyoffice.docspace.api.sdk.models.AiEntryMetadataCustomFieldsInner](docs/AiEntryMetadataCustomFieldsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiEntryMetadataField](docs/AiEntryMetadataField.md)
 - [onlyoffice.docspace.api.sdk.models.AiEntryMetadataFieldOptionsInner](docs/AiEntryMetadataFieldOptionsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiEntryMetadataTemplatesInner](docs/AiEntryMetadataTemplatesInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiEntryPricingDtoAiChatPriceDto](docs/AiEntryPricingDtoAiChatPriceDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiEntryPricingDtoAiEmbeddingPriceDto](docs/AiEntryPricingDtoAiEmbeddingPriceDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiEntryPricingDtoAiImagePriceDto](docs/AiEntryPricingDtoAiImagePriceDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiEntryPricingDtoDecimal](docs/AiEntryPricingDtoDecimal.md)
 - [onlyoffice.docspace.api.sdk.models.AiErrorCode](docs/AiErrorCode.md)
 - [onlyoffice.docspace.api.sdk.models.AiErrorData](docs/AiErrorData.md)
 - [onlyoffice.docspace.api.sdk.models.AiErrorResponse](docs/AiErrorResponse.md)
 - [onlyoffice.docspace.api.sdk.models.AiExportTextToDocx202Response](docs/AiExportTextToDocx202Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiExportTextToDocxRequest](docs/AiExportTextToDocxRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiExportTextToDocxRequestFolderId](docs/AiExportTextToDocxRequestFolderId.md)
 - [onlyoffice.docspace.api.sdk.models.AiFolderContextRef](docs/AiFolderContextRef.md)
 - [onlyoffice.docspace.api.sdk.models.AiFolderMutationResult](docs/AiFolderMutationResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiImagePriceDto](docs/AiImagePriceDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiImportError](docs/AiImportError.md)
 - [onlyoffice.docspace.api.sdk.models.AiImportMode](docs/AiImportMode.md)
 - [onlyoffice.docspace.api.sdk.models.AiImportResult](docs/AiImportResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiImportResultImported](docs/AiImportResultImported.md)
 - [onlyoffice.docspace.api.sdk.models.AiKnowledgeRoomRef](docs/AiKnowledgeRoomRef.md)
 - [onlyoffice.docspace.api.sdk.models.AiMCPItem](docs/AiMCPItem.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaFill200Response](docs/AiMetaFill200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaFill200ResponseFilledInner](docs/AiMetaFill200ResponseFilledInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaFill200ResponseFilledInnerValue](docs/AiMetaFill200ResponseFilledInnerValue.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaFill200ResponseSourcesInner](docs/AiMetaFill200ResponseSourcesInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaFill200ResponseUnresolvedInner](docs/AiMetaFill200ResponseUnresolvedInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaFillRequest](docs/AiMetaFillRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerate200Response](docs/AiMetaGenerate200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerate200ResponseFieldsInner](docs/AiMetaGenerate200ResponseFieldsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerate200ResponseSkippedInner](docs/AiMetaGenerate200ResponseSkippedInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerate200ResponseSourcesInner](docs/AiMetaGenerate200ResponseSourcesInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerate402Response](docs/AiMetaGenerate402Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerate422Response](docs/AiMetaGenerate422Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerate422ResponseAnyOf](docs/AiMetaGenerate422ResponseAnyOf.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerate422ResponseAnyOfSkippedInner](docs/AiMetaGenerate422ResponseAnyOfSkippedInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerate502Response](docs/AiMetaGenerate502Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerateRequest](docs/AiMetaGenerateRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetaGenerateRequestId](docs/AiMetaGenerateRequestId.md)
 - [onlyoffice.docspace.api.sdk.models.AiMetadataValue](docs/AiMetadataValue.md)
 - [onlyoffice.docspace.api.sdk.models.AiModel](docs/AiModel.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenAIChatCompletionChunk](docs/AiOpenAIChatCompletionChunk.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenAIChoiceDelta](docs/AiOpenAIChoiceDelta.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenAIChunkChoice](docs/AiOpenAIChunkChoice.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenAIFinishReason](docs/AiOpenAIFinishReason.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenAIStreamChunk](docs/AiOpenAIStreamChunk.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenAIStreamError](docs/AiOpenAIStreamError.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenAIStreamErrorError](docs/AiOpenAIStreamErrorError.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenAIToolCallDelta](docs/AiOpenAIToolCallDelta.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenAIToolCallDeltaFunction](docs/AiOpenAIToolCallDeltaFunction.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenOrCreateResult](docs/AiOpenOrCreateResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenaiChatCompletions400Response](docs/AiOpenaiChatCompletions400Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenaiChatCompletions400ResponseError](docs/AiOpenaiChatCompletions400ResponseError.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenaiImagesGenerations403Response](docs/AiOpenaiImagesGenerations403Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiOpenaiImagesGenerations403ResponseError](docs/AiOpenaiImagesGenerations403ResponseError.md)
 - [onlyoffice.docspace.api.sdk.models.AiPreferencesSetDeepModeRequest](docs/AiPreferencesSetDeepModeRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiPreferencesSetReasoningLevelRequest](docs/AiPreferencesSetReasoningLevelRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiPreferencesSetToolPermissionModeRequest](docs/AiPreferencesSetToolPermissionModeRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiPriceCurrencyDto](docs/AiPriceCurrencyDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiPricesDto](docs/AiPricesDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiPricesWrapper](docs/AiPricesWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AiProfile](docs/AiProfile.md)
 - [onlyoffice.docspace.api.sdk.models.AiProfileMutationResult](docs/AiProfileMutationResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiProfilesCreate400Response](docs/AiProfilesCreate400Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiProfilesGetById200Response](docs/AiProfilesGetById200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiProfilesListProviderModels400Response](docs/AiProfilesListProviderModels400Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiProfilesListProviderModels400ResponseAnyOf](docs/AiProfilesListProviderModels400ResponseAnyOf.md)
 - [onlyoffice.docspace.api.sdk.models.AiProfilesListProviderModelsRequest](docs/AiProfilesListProviderModelsRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiProfilesTestConnection200Response](docs/AiProfilesTestConnection200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiProfilesTestConnection200ResponseAnyOf](docs/AiProfilesTestConnection200ResponseAnyOf.md)
 - [onlyoffice.docspace.api.sdk.models.AiProjectModelDto](docs/AiProjectModelDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiProjectModelWrapper](docs/AiProjectModelWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AiProjectSourceDto](docs/AiProjectSourceDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiProjectSourcesDto](docs/AiProjectSourcesDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiProjectSourcesWrapper](docs/AiProjectSourcesWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AiPrompt](docs/AiPrompt.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptBundle](docs/AiPromptBundle.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptFolder](docs/AiPromptFolder.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptMutationResult](docs/AiPromptMutationResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptsCreate400Response](docs/AiPromptsCreate400Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptsCreateFolder400Response](docs/AiPromptsCreateFolder400Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptsImportBundle400Response](docs/AiPromptsImportBundle400Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptsImportBundleRequest](docs/AiPromptsImportBundleRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptsImportBundleRequestOptions](docs/AiPromptsImportBundleRequestOptions.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptsMoveRequest](docs/AiPromptsMoveRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptsRenameFolderRequest](docs/AiPromptsRenameFolderRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptsUpdateRequest](docs/AiPromptsUpdateRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiPromptsUpdateRequestUpdates](docs/AiPromptsUpdateRequestUpdates.md)
 - [onlyoffice.docspace.api.sdk.models.AiProvider](docs/AiProvider.md)
 - [onlyoffice.docspace.api.sdk.models.AiProviderType](docs/AiProviderType.md)
 - [onlyoffice.docspace.api.sdk.models.AiQueueMessages200Response](docs/AiQueueMessages200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiQueueMessagesRequest](docs/AiQueueMessagesRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiQueueMessagesRequestMessagesInner](docs/AiQueueMessagesRequestMessagesInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiReasoningDepth](docs/AiReasoningDepth.md)
 - [onlyoffice.docspace.api.sdk.models.AiReasoningLevel](docs/AiReasoningLevel.md)
 - [onlyoffice.docspace.api.sdk.models.AiReasoningSupport](docs/AiReasoningSupport.md)
 - [onlyoffice.docspace.api.sdk.models.AiRegenerateStreamRequest](docs/AiRegenerateStreamRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiResolvedAssignment](docs/AiResolvedAssignment.md)
 - [onlyoffice.docspace.api.sdk.models.AiRoomProjectArrayWrapper](docs/AiRoomProjectArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AiRoomProjectDto](docs/AiRoomProjectDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiRoomSkill](docs/AiRoomSkill.md)
 - [onlyoffice.docspace.api.sdk.models.AiSend409Response](docs/AiSend409Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiSendCustomRequest](docs/AiSendCustomRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiSendRequest](docs/AiSendRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiSendStreamBody](docs/AiSendStreamBody.md)
 - [onlyoffice.docspace.api.sdk.models.AiSendWithStream200Response](docs/AiSendWithStream200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiSettingsDto](docs/AiSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiSettingsGetDocumentAgent200Response](docs/AiSettingsGetDocumentAgent200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiSettingsGetPluginAgent200Response](docs/AiSettingsGetPluginAgent200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiSettingsSetDocumentAgent200Response](docs/AiSettingsSetDocumentAgent200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiSettingsWrapper](docs/AiSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillDto](docs/AiSkillDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillsCreate200Response](docs/AiSkillsCreate200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillsCreateRequest](docs/AiSkillsCreateRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillsCreateRequestDestId](docs/AiSkillsCreateRequestDestId.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillsDto](docs/AiSkillsDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillsGenerate200Response](docs/AiSkillsGenerate200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillsGenerateRequest](docs/AiSkillsGenerateRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillsGenerateRequestDestId](docs/AiSkillsGenerateRequestDestId.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillsRoomDto](docs/AiSkillsRoomDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiSkillsWrapper](docs/AiSkillsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AiStreamErrorEvent](docs/AiStreamErrorEvent.md)
 - [onlyoffice.docspace.api.sdk.models.AiSuccessResponse](docs/AiSuccessResponse.md)
 - [onlyoffice.docspace.api.sdk.models.AiSuggestedQuestion](docs/AiSuggestedQuestion.md)
 - [onlyoffice.docspace.api.sdk.models.AiSuggestedQuestionsResult](docs/AiSuggestedQuestionsResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiSummaryDto](docs/AiSummaryDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiSummaryModelDto](docs/AiSummaryModelDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiSummaryRoomDto](docs/AiSummaryRoomDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesInstall200Response](docs/AiTemplatesInstall200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesInstall200ResponseSkillSetsInner](docs/AiTemplatesInstall200ResponseSkillSetsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesInstall400Response](docs/AiTemplatesInstall400Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesInstall400ResponseAnyOf](docs/AiTemplatesInstall400ResponseAnyOf.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesInstall400ResponseAnyOfAgent](docs/AiTemplatesInstall400ResponseAnyOfAgent.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesInstall400ResponseAnyOfSkillSetsInner](docs/AiTemplatesInstall400ResponseAnyOfSkillSetsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesInstall400ResponseAnyOfUnconfirmed](docs/AiTemplatesInstall400ResponseAnyOfUnconfirmed.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesInstallRequest](docs/AiTemplatesInstallRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesList200Response](docs/AiTemplatesList200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesList200ResponseAgentsInner](docs/AiTemplatesList200ResponseAgentsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiTemplatesList200ResponseSkillSetsInner](docs/AiTemplatesList200ResponseSkillSetsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiThread](docs/AiThread.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadMessageLike](docs/AiThreadMessageLike.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadMessageLikeContent](docs/AiThreadMessageLikeContent.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadMessageLikeContentAnyOfInner](docs/AiThreadMessageLikeContentAnyOfInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadMessageLikeContentAnyOfInnerAudio](docs/AiThreadMessageLikeContentAnyOfInnerAudio.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadMessageLikeContentAnyOfInnerInterrupt](docs/AiThreadMessageLikeContentAnyOfInnerInterrupt.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadMessageLikeStatus](docs/AiThreadMessageLikeStatus.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsAppendUserMessage200Response](docs/AiThreadsAppendUserMessage200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsAppendUserMessageRequest](docs/AiThreadsAppendUserMessageRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsCreateRequest](docs/AiThreadsCreateRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsOpenOrCreateRequest](docs/AiThreadsOpenOrCreateRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsOpenOrCreateRequestEntityMeta](docs/AiThreadsOpenOrCreateRequestEntityMeta.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsRegenerateTitle200Response](docs/AiThreadsRegenerateTitle200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsRegenerateTitleRequest](docs/AiThreadsRegenerateTitleRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsRenameRequest](docs/AiThreadsRenameRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsTouchRequest](docs/AiThreadsTouchRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiThreadsUpdateMessageRequest](docs/AiThreadsUpdateMessageRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolAnnotations](docs/AiToolAnnotations.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolCallData](docs/AiToolCallData.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolPermissionMode](docs/AiToolPermissionMode.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolPermissionModeDto](docs/AiToolPermissionModeDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolPermissionModeWrapper](docs/AiToolPermissionModeWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsAddCustomServerRequest](docs/AiToolsAddCustomServerRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsBulkResult](docs/AiToolsBulkResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsBulkResultErrorsInner](docs/AiToolsBulkResultErrorsInner.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsListSystemTools200Response](docs/AiToolsListSystemTools200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsMutationResult](docs/AiToolsMutationResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsRemoveCustomServerRequest](docs/AiToolsRemoveCustomServerRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsReplaceAllCustomServersRequest](docs/AiToolsReplaceAllCustomServersRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsSetAllowAlwaysRequest](docs/AiToolsSetAllowAlwaysRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsSetDisabledRequest](docs/AiToolsSetDisabledRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiToolsUpdateCustomServerRequest](docs/AiToolsUpdateCustomServerRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiUserSettingsDto](docs/AiUserSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiUserSettingsWrapper](docs/AiUserSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AiVectorizationSettingsDto](docs/AiVectorizationSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.AiVectorizationSettingsWrapper](docs/AiVectorizationSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AiVectorizationStartTask200Response](docs/AiVectorizationStartTask200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiVectorizationStartTaskRequest](docs/AiVectorizationStartTaskRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiWebSearchConfig](docs/AiWebSearchConfig.md)
 - [onlyoffice.docspace.api.sdk.models.AiWebSearchConfigure400Response](docs/AiWebSearchConfigure400Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiWebSearchConfigureRequest](docs/AiWebSearchConfigureRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiWebSearchMutationResult](docs/AiWebSearchMutationResult.md)
 - [onlyoffice.docspace.api.sdk.models.AiWebSearchSetActiveConfigRequest](docs/AiWebSearchSetActiveConfigRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AiWebSearchTestConnection200Response](docs/AiWebSearchTestConnection200Response.md)
 - [onlyoffice.docspace.api.sdk.models.AiWebSearchTestConnection200ResponseAnyOf](docs/AiWebSearchTestConnection200ResponseAnyOf.md)
 - [onlyoffice.docspace.api.sdk.models.AmazonS3RegionArrayWrapper](docs/AmazonS3RegionArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AmazonS3RegionDto](docs/AmazonS3RegionDto.md)
 - [onlyoffice.docspace.api.sdk.models.AnonymousConfigDto](docs/AnonymousConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.ApiDateTime](docs/ApiDateTime.md)
 - [onlyoffice.docspace.api.sdk.models.ApiKeyResponseArrayWrapper](docs/ApiKeyResponseArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ApiKeyResponseDto](docs/ApiKeyResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.ApiKeyResponseWrapper](docs/ApiKeyResponseWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AppArrayWrapper](docs/AppArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AppDto](docs/AppDto.md)
 - [onlyoffice.docspace.api.sdk.models.AppWrapper](docs/AppWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ApplyFilterOption](docs/ApplyFilterOption.md)
 - [onlyoffice.docspace.api.sdk.models.ApplyPromoCodeRequestDto](docs/ApplyPromoCodeRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ArchiveRoomRequest](docs/ArchiveRoomRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ArrayArrayWrapper](docs/ArrayArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AssignMetadataTemplates](docs/AssignMetadataTemplates.md)
 - [onlyoffice.docspace.api.sdk.models.AuditEventArrayWrapper](docs/AuditEventArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AuditEventDto](docs/AuditEventDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuditReportFormat](docs/AuditReportFormat.md)
 - [onlyoffice.docspace.api.sdk.models.AuditTrailActionDto](docs/AuditTrailActionDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuditTrailModuleDto](docs/AuditTrailModuleDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuditTrailProductArrayWrapper](docs/AuditTrailProductArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AuditTrailProductDto](docs/AuditTrailProductDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuditTrailTypesDto](docs/AuditTrailTypesDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuditTrailTypesWrapper](docs/AuditTrailTypesWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AuthKeyDto](docs/AuthKeyDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuthKeyRequest](docs/AuthKeyRequest.md)
 - [onlyoffice.docspace.api.sdk.models.AuthRequestDto](docs/AuthRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuthServiceArrayWrapper](docs/AuthServiceArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AuthServiceDto](docs/AuthServiceDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuthWithCodeRequestDto](docs/AuthWithCodeRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuthenticationTokenDto](docs/AuthenticationTokenDto.md)
 - [onlyoffice.docspace.api.sdk.models.AuthenticationTokenWrapper](docs/AuthenticationTokenWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AutoCleanUpDataDto](docs/AutoCleanUpDataDto.md)
 - [onlyoffice.docspace.api.sdk.models.AutoCleanUpDataWrapper](docs/AutoCleanUpDataWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.AutoCleanupRequestDto](docs/AutoCleanupRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.BackupCronRequest](docs/BackupCronRequest.md)
 - [onlyoffice.docspace.api.sdk.models.BackupHistoryRecordArrayWrapper](docs/BackupHistoryRecordArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.BackupHistoryRecordDto](docs/BackupHistoryRecordDto.md)
 - [onlyoffice.docspace.api.sdk.models.BackupPeriod](docs/BackupPeriod.md)
 - [onlyoffice.docspace.api.sdk.models.BackupProgressDto](docs/BackupProgressDto.md)
 - [onlyoffice.docspace.api.sdk.models.BackupProgressEnum](docs/BackupProgressEnum.md)
 - [onlyoffice.docspace.api.sdk.models.BackupProgressWrapper](docs/BackupProgressWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.BackupServiceStateDto](docs/BackupServiceStateDto.md)
 - [onlyoffice.docspace.api.sdk.models.BackupServiceStateWrapper](docs/BackupServiceStateWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.BackupStorageType](docs/BackupStorageType.md)
 - [onlyoffice.docspace.api.sdk.models.BackupsCountResultDto](docs/BackupsCountResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.BackupsCountResultWrapper](docs/BackupsCountResultWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.BalanceDto](docs/BalanceDto.md)
 - [onlyoffice.docspace.api.sdk.models.BalanceWrapper](docs/BalanceWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.BaseBatchRequestDto](docs/BaseBatchRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.BaseBatchRequestDtoAllOfFileIds](docs/BaseBatchRequestDtoAllOfFileIds.md)
 - [onlyoffice.docspace.api.sdk.models.BaseBatchRequestDtoAllOfFolderIds](docs/BaseBatchRequestDtoAllOfFolderIds.md)
 - [onlyoffice.docspace.api.sdk.models.BatchRequestDto](docs/BatchRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.BatchRequestDtoAllOfDestFolderId](docs/BatchRequestDtoAllOfDestFolderId.md)
 - [onlyoffice.docspace.api.sdk.models.BatchRequestDtoAllOfFileIds](docs/BatchRequestDtoAllOfFileIds.md)
 - [onlyoffice.docspace.api.sdk.models.BatchRequestDtoAllOfFolderIds](docs/BatchRequestDtoAllOfFolderIds.md)
 - [onlyoffice.docspace.api.sdk.models.BatchTagsRequestDto](docs/BatchTagsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.BooleanWrapper](docs/BooleanWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CapabilitiesDto](docs/CapabilitiesDto.md)
 - [onlyoffice.docspace.api.sdk.models.CapabilitiesWrapper](docs/CapabilitiesWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ChangeClientActivationRequest](docs/ChangeClientActivationRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ChangeEmailRequest](docs/ChangeEmailRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ChangeHistoryRequest](docs/ChangeHistoryRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ChangeOwnerRequestDto](docs/ChangeOwnerRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ChangePasswordRequest](docs/ChangePasswordRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ChangeWalletServiceStateRequestDto](docs/ChangeWalletServiceStateRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ChatSettings](docs/ChatSettings.md)
 - [onlyoffice.docspace.api.sdk.models.ChatSettingsDto](docs/ChatSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.CheckConfirmRequestDto](docs/CheckConfirmRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CheckConversionRequestDto](docs/CheckConversionRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CheckDestFolderDto](docs/CheckDestFolderDto.md)
 - [onlyoffice.docspace.api.sdk.models.CheckDestFolderResult](docs/CheckDestFolderResult.md)
 - [onlyoffice.docspace.api.sdk.models.CheckDestFolderWrapper](docs/CheckDestFolderWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CheckDocServiceUrlRequestDto](docs/CheckDocServiceUrlRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CheckFillFormDraftRequest](docs/CheckFillFormDraftRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CheckUploadRequest](docs/CheckUploadRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ChunkedUploadSessionDto](docs/ChunkedUploadSessionDto.md)
 - [onlyoffice.docspace.api.sdk.models.ChunkedUploadSessionResultDto](docs/ChunkedUploadSessionResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.ChunkedUploadSessionResultWrapper](docs/ChunkedUploadSessionResultWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ChunkedUploadSessionWrapper](docs/ChunkedUploadSessionWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ClientInfoResponse](docs/ClientInfoResponse.md)
 - [onlyoffice.docspace.api.sdk.models.ClientResponse](docs/ClientResponse.md)
 - [onlyoffice.docspace.api.sdk.models.ClientSecretResponse](docs/ClientSecretResponse.md)
 - [onlyoffice.docspace.api.sdk.models.CoEditingConfigDto](docs/CoEditingConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.CoEditingConfigMode](docs/CoEditingConfigMode.md)
 - [onlyoffice.docspace.api.sdk.models.ColorThemeColorsDto](docs/ColorThemeColorsDto.md)
 - [onlyoffice.docspace.api.sdk.models.ColorThemeColorsRequestDto](docs/ColorThemeColorsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CompanyWhiteLabelSettingsDto](docs/CompanyWhiteLabelSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.CompanyWhiteLabelSettingsRequestDto](docs/CompanyWhiteLabelSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CompanyWhiteLabelSettingsWrapper](docs/CompanyWhiteLabelSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ConfigurationDto](docs/ConfigurationDto.md)
 - [onlyoffice.docspace.api.sdk.models.ConfigurationWrapper](docs/ConfigurationWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ConfirmData](docs/ConfirmData.md)
 - [onlyoffice.docspace.api.sdk.models.ConfirmDto](docs/ConfirmDto.md)
 - [onlyoffice.docspace.api.sdk.models.ConfirmType](docs/ConfirmType.md)
 - [onlyoffice.docspace.api.sdk.models.ConfirmWrapper](docs/ConfirmWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ConnectionTestResultDto](docs/ConnectionTestResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.ConnectionTestResultWrapper](docs/ConnectionTestResultWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.Contact](docs/Contact.md)
 - [onlyoffice.docspace.api.sdk.models.ConversationResultArrayWrapper](docs/ConversationResultArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ConversationResultDto](docs/ConversationResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.ConvertDocumentLayoutRequest](docs/ConvertDocumentLayoutRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ConvertDocumentRendererRequest](docs/ConvertDocumentRendererRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ConvertFileRequestDto](docs/ConvertFileRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ConvertPdfRequest](docs/ConvertPdfRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ConvertSpreadsheetLayoutRequest](docs/ConvertSpreadsheetLayoutRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ConvertSpreadsheetMarginsRequest](docs/ConvertSpreadsheetMarginsRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ConvertSpreadsheetPageSizeRequest](docs/ConvertSpreadsheetPageSizeRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ConvertThumbnailRequest](docs/ConvertThumbnailRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CookieSettingsDto](docs/CookieSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.CookieSettingsRequestDto](docs/CookieSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CookieSettingsWrapper](docs/CookieSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CopyAsRequest](docs/CopyAsRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CopyAsRequestDestFolderId](docs/CopyAsRequestDestFolderId.md)
 - [onlyoffice.docspace.api.sdk.models.CoverRequestDto](docs/CoverRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CoversResultArrayWrapper](docs/CoversResultArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CoversResultDto](docs/CoversResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.CreateApiKeyRequestDto](docs/CreateApiKeyRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CreateBackupScheduleRequestDto](docs/CreateBackupScheduleRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CreateClientRequest](docs/CreateClientRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CreateFileRequest](docs/CreateFileRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CreateFileRequestTemplateId](docs/CreateFileRequestTemplateId.md)
 - [onlyoffice.docspace.api.sdk.models.CreateFolderRequest](docs/CreateFolderRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CreateKnowledgeBaseFromRoomRequest](docs/CreateKnowledgeBaseFromRoomRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CreateMetadataTemplateRequestDto](docs/CreateMetadataTemplateRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CreateRoomFromTemplateDto](docs/CreateRoomFromTemplateDto.md)
 - [onlyoffice.docspace.api.sdk.models.CreateRoomRequestDto](docs/CreateRoomRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CreateServiceLimitRequestDto](docs/CreateServiceLimitRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CreateTagRequestDto](docs/CreateTagRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CreateTextOrHtmlFileRequest](docs/CreateTextOrHtmlFileRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CreateThirdPartyRoomRequest](docs/CreateThirdPartyRoomRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CreateWebhooksConfigRequestDto](docs/CreateWebhooksConfigRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CronParamsDto](docs/CronParamsDto.md)
 - [onlyoffice.docspace.api.sdk.models.CspDto](docs/CspDto.md)
 - [onlyoffice.docspace.api.sdk.models.CspRequestDto](docs/CspRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CspWrapper](docs/CspWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CurrenciesArrayWrapper](docs/CurrenciesArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CurrenciesDto](docs/CurrenciesDto.md)
 - [onlyoffice.docspace.api.sdk.models.CurrentLicenseInfo](docs/CurrentLicenseInfo.md)
 - [onlyoffice.docspace.api.sdk.models.CustomColorThemeDto](docs/CustomColorThemeDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomColorThemeRequestDto](docs/CustomColorThemeRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomColorThemesSettingsDto](docs/CustomColorThemesSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomColorThemesSettingsRequestDto](docs/CustomColorThemesSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomColorThemesSettingsWrapper](docs/CustomColorThemesSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CustomFieldRequest](docs/CustomFieldRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CustomFieldValueArrayWrapper](docs/CustomFieldValueArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CustomFieldValueDto](docs/CustomFieldValueDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomFilterRequest](docs/CustomFilterRequest.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerConfigDto](docs/CustomerConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerInfoDto](docs/CustomerInfoDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerInfoWrapper](docs/CustomerInfoWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerMonthlyUsageArrayWrapper](docs/CustomerMonthlyUsageArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerMonthlyUsageDto](docs/CustomerMonthlyUsageDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerMonthlyUsageReportRequestDto](docs/CustomerMonthlyUsageReportRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerOperationsReportRequestDto](docs/CustomerOperationsReportRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerServiceUsageDto](docs/CustomerServiceUsageDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerServiceUsageReportDto](docs/CustomerServiceUsageReportDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerServiceUsageReportRequestDto](docs/CustomerServiceUsageReportRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.CustomerServiceUsageReportWrapper](docs/CustomerServiceUsageReportWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.CustomizationConfigDto](docs/CustomizationConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.DarkThemeSettingsDto](docs/DarkThemeSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.DarkThemeSettingsRequestDto](docs/DarkThemeSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DarkThemeSettingsType](docs/DarkThemeSettingsType.md)
 - [onlyoffice.docspace.api.sdk.models.DarkThemeSettingsWrapper](docs/DarkThemeSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DateToAutoCleanUp](docs/DateToAutoCleanUp.md)
 - [onlyoffice.docspace.api.sdk.models.DeepLinkConfigurationRequestDto](docs/DeepLinkConfigurationRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DeepLinkDto](docs/DeepLinkDto.md)
 - [onlyoffice.docspace.api.sdk.models.DeepLinkHandlingMode](docs/DeepLinkHandlingMode.md)
 - [onlyoffice.docspace.api.sdk.models.DeepLinkHandlingModeWrapper](docs/DeepLinkHandlingModeWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DeepLinkSettingsRequestDto](docs/DeepLinkSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DefaultProductRequestDto](docs/DefaultProductRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DefaultTemplateItemDto](docs/DefaultTemplateItemDto.md)
 - [onlyoffice.docspace.api.sdk.models.DefaultTemplateSettingsDto](docs/DefaultTemplateSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.DefaultTemplateSettingsRequestDto](docs/DefaultTemplateSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DefaultTemplateSettingsRequestDtoSelectedFile](docs/DefaultTemplateSettingsRequestDtoSelectedFile.md)
 - [onlyoffice.docspace.api.sdk.models.DefaultTemplateSettingsResetRequestDto](docs/DefaultTemplateSettingsResetRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DefaultTemplateSettingsWrapper](docs/DefaultTemplateSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DeleteBatchRequestDto](docs/DeleteBatchRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DeleteBatchRequestDtoAllOfFileIds](docs/DeleteBatchRequestDtoAllOfFileIds.md)
 - [onlyoffice.docspace.api.sdk.models.DeleteBatchRequestDtoAllOfFolderIds](docs/DeleteBatchRequestDtoAllOfFolderIds.md)
 - [onlyoffice.docspace.api.sdk.models.DeleteFileRequest](docs/DeleteFileRequest.md)
 - [onlyoffice.docspace.api.sdk.models.DeleteFolderRequest](docs/DeleteFolderRequest.md)
 - [onlyoffice.docspace.api.sdk.models.DeleteRoomRequest](docs/DeleteRoomRequest.md)
 - [onlyoffice.docspace.api.sdk.models.DeleteVersionBatchRequestDto](docs/DeleteVersionBatchRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DepositDto](docs/DepositDto.md)
 - [onlyoffice.docspace.api.sdk.models.DepositInitiator](docs/DepositInitiator.md)
 - [onlyoffice.docspace.api.sdk.models.DepositReportDto](docs/DepositReportDto.md)
 - [onlyoffice.docspace.api.sdk.models.DepositReportWrapper](docs/DepositReportWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DisplayRequestDto](docs/DisplayRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DistributedTaskStatus](docs/DistributedTaskStatus.md)
 - [onlyoffice.docspace.api.sdk.models.DnsSettingsRequestDto](docs/DnsSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocServiceUrlDto](docs/DocServiceUrlDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocServiceUrlWrapper](docs/DocServiceUrlWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudConfigDto](docs/DocsCloudConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudConfigRequestDto](docs/DocsCloudConfigRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudConfigWrapper](docs/DocsCloudConfigWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudDevPackRequestDto](docs/DocsCloudDevPackRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudIpFilterConfigDto](docs/DocsCloudIpFilterConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudIpFilterConfigRequest](docs/DocsCloudIpFilterConfigRequest.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudIpFilterRuleDto](docs/DocsCloudIpFilterRuleDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudIpFilterRuleRequest](docs/DocsCloudIpFilterRuleRequest.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudLicenseInfoDto](docs/DocsCloudLicenseInfoDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudPaymentDto](docs/DocsCloudPaymentDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudQuotaDto](docs/DocsCloudQuotaDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudQuotaUserDto](docs/DocsCloudQuotaUserDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudQuotaWrapper](docs/DocsCloudQuotaWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudSecurityConfigDto](docs/DocsCloudSecurityConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudSecurityConfigRequest](docs/DocsCloudSecurityConfigRequest.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudServerConfigDto](docs/DocsCloudServerConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudServerConfigRequest](docs/DocsCloudServerConfigRequest.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudServerInfoDto](docs/DocsCloudServerInfoDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudStatsDto](docs/DocsCloudStatsDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudTenantDto](docs/DocsCloudTenantDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudTenantInfoDto](docs/DocsCloudTenantInfoDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudTenantInfoWrapper](docs/DocsCloudTenantInfoWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudTenantWrapper](docs/DocsCloudTenantWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudUsageDto](docs/DocsCloudUsageDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudUsageWrapper](docs/DocsCloudUsageWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudUserStatsDto](docs/DocsCloudUserStatsDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudUsersLimitDto](docs/DocsCloudUsersLimitDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudWopiConfigDto](docs/DocsCloudWopiConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocsCloudWopiConfigRequest](docs/DocsCloudWopiConfigRequest.md)
 - [onlyoffice.docspace.api.sdk.models.DocumentBuilderTaskDto](docs/DocumentBuilderTaskDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocumentBuilderTaskWrapper](docs/DocumentBuilderTaskWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DocumentConfigDto](docs/DocumentConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocumentOptionsDto](docs/DocumentOptionsDto.md)
 - [onlyoffice.docspace.api.sdk.models.DocumentServerLicenseDto](docs/DocumentServerLicenseDto.md)
 - [onlyoffice.docspace.api.sdk.models.DomainCheckResponseDto](docs/DomainCheckResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.DomainModel](docs/DomainModel.md)
 - [onlyoffice.docspace.api.sdk.models.DomainNameRulesDto](docs/DomainNameRulesDto.md)
 - [onlyoffice.docspace.api.sdk.models.DoubleNullableWrapper](docs/DoubleNullableWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DoubleWrapper](docs/DoubleWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.DownloadRequestDto](docs/DownloadRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DownloadRequestDtoAllOfFileIds](docs/DownloadRequestDtoAllOfFileIds.md)
 - [onlyoffice.docspace.api.sdk.models.DownloadRequestDtoAllOfFolderIds](docs/DownloadRequestDtoAllOfFolderIds.md)
 - [onlyoffice.docspace.api.sdk.models.DownloadRequestItemDto](docs/DownloadRequestItemDto.md)
 - [onlyoffice.docspace.api.sdk.models.DownloadRequestItemDtoKey](docs/DownloadRequestItemDtoKey.md)
 - [onlyoffice.docspace.api.sdk.models.DraftLocation](docs/DraftLocation.md)
 - [onlyoffice.docspace.api.sdk.models.DuplicateRequestDto](docs/DuplicateRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.DuplicateRequestDtoAllOfFileIds](docs/DuplicateRequestDtoAllOfFileIds.md)
 - [onlyoffice.docspace.api.sdk.models.DuplicateRequestDtoAllOfFolderIds](docs/DuplicateRequestDtoAllOfFolderIds.md)
 - [onlyoffice.docspace.api.sdk.models.EditHistoryArrayWrapper](docs/EditHistoryArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EditHistoryAuthorDto](docs/EditHistoryAuthorDto.md)
 - [onlyoffice.docspace.api.sdk.models.EditHistoryChangesDto](docs/EditHistoryChangesDto.md)
 - [onlyoffice.docspace.api.sdk.models.EditHistoryDataDto](docs/EditHistoryDataDto.md)
 - [onlyoffice.docspace.api.sdk.models.EditHistoryDataWrapper](docs/EditHistoryDataWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EditHistoryDto](docs/EditHistoryDto.md)
 - [onlyoffice.docspace.api.sdk.models.EditHistoryUrlDto](docs/EditHistoryUrlDto.md)
 - [onlyoffice.docspace.api.sdk.models.EditorConfigurationDto](docs/EditorConfigurationDto.md)
 - [onlyoffice.docspace.api.sdk.models.EditorToolCallParametersDto](docs/EditorToolCallParametersDto.md)
 - [onlyoffice.docspace.api.sdk.models.EditorToolCallStateDto](docs/EditorToolCallStateDto.md)
 - [onlyoffice.docspace.api.sdk.models.EditorType](docs/EditorType.md)
 - [onlyoffice.docspace.api.sdk.models.EmailActivationSettingsDto](docs/EmailActivationSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.EmailActivationSettingsRequestDto](docs/EmailActivationSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.EmailActivationSettingsWrapper](docs/EmailActivationSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EmailInvitationDto](docs/EmailInvitationDto.md)
 - [onlyoffice.docspace.api.sdk.models.EmailMemberRequestDto](docs/EmailMemberRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.EmbeddedConfigDto](docs/EmbeddedConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.EmployeeActivationStatus](docs/EmployeeActivationStatus.md)
 - [onlyoffice.docspace.api.sdk.models.EmployeeArrayWrapper](docs/EmployeeArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EmployeeDto](docs/EmployeeDto.md)
 - [onlyoffice.docspace.api.sdk.models.EmployeeFullArrayWrapper](docs/EmployeeFullArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EmployeeFullDto](docs/EmployeeFullDto.md)
 - [onlyoffice.docspace.api.sdk.models.EmployeeFullWrapper](docs/EmployeeFullWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EmployeeStatus](docs/EmployeeStatus.md)
 - [onlyoffice.docspace.api.sdk.models.EmployeeType](docs/EmployeeType.md)
 - [onlyoffice.docspace.api.sdk.models.EmployeeWrapper](docs/EmployeeWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EnabledModuleArrayWrapper](docs/EnabledModuleArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EnabledModuleDto](docs/EnabledModuleDto.md)
 - [onlyoffice.docspace.api.sdk.models.EncryptionKeyArrayWrapper](docs/EncryptionKeyArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EncryptionKeyDto](docs/EncryptionKeyDto.md)
 - [onlyoffice.docspace.api.sdk.models.EncryptionKeyRequestDto](docs/EncryptionKeyRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.EncryptionSettingsDto](docs/EncryptionSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.EncryptionSettingsWrapper](docs/EncryptionSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EncryptionStatus](docs/EncryptionStatus.md)
 - [onlyoffice.docspace.api.sdk.models.EntityQuotaDto](docs/EntityQuotaDto.md)
 - [onlyoffice.docspace.api.sdk.models.EntityQuotaSettingsDto](docs/EntityQuotaSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.EntityQuotaSettingsWrapper](docs/EntityQuotaSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EntryFieldDto](docs/EntryFieldDto.md)
 - [onlyoffice.docspace.api.sdk.models.EntryMetadataDto](docs/EntryMetadataDto.md)
 - [onlyoffice.docspace.api.sdk.models.EntryMetadataWrapper](docs/EntryMetadataWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.EntryTemplateDto](docs/EntryTemplateDto.md)
 - [onlyoffice.docspace.api.sdk.models.EntryType](docs/EntryType.md)
 - [onlyoffice.docspace.api.sdk.models.ErrorApiResponse](docs/ErrorApiResponse.md)
 - [onlyoffice.docspace.api.sdk.models.ErrorApiResponseError](docs/ErrorApiResponseError.md)
 - [onlyoffice.docspace.api.sdk.models.ExchangeToken200Response](docs/ExchangeToken200Response.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalDatabaseConnectionRequestDto](docs/ExternalDatabaseConnectionRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalDatabaseType](docs/ExternalDatabaseType.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalDbSyncFormResultDto](docs/ExternalDbSyncFormResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalDbSyncTaskDto](docs/ExternalDbSyncTaskDto.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalDbSyncTaskWrapper](docs/ExternalDbSyncTaskWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalResourceDto](docs/ExternalResourceDto.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalResourcesDto](docs/ExternalResourcesDto.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalShareDto](docs/ExternalShareDto.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalShareRequestParam](docs/ExternalShareRequestParam.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalShareStatus](docs/ExternalShareStatus.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalShareWrapper](docs/ExternalShareWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalSharingSettingsDto](docs/ExternalSharingSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalSharingSettingsRequestDto](docs/ExternalSharingSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ExternalSharingSettingsWrapper](docs/ExternalSharingSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FeatureUsedDto](docs/FeatureUsedDto.md)
 - [onlyoffice.docspace.api.sdk.models.FeedbackConfigDto](docs/FeedbackConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.FieldError](docs/FieldError.md)
 - [onlyoffice.docspace.api.sdk.models.FileArrayWrapper](docs/FileArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileConflictResolveType](docs/FileConflictResolveType.md)
 - [onlyoffice.docspace.api.sdk.models.FileDto](docs/FileDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileDtoAllOfViewAccessibility](docs/FileDtoAllOfViewAccessibility.md)
 - [onlyoffice.docspace.api.sdk.models.FileEncryptionInfoDto](docs/FileEncryptionInfoDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileEncryptionInfoWrapper](docs/FileEncryptionInfoWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileEntryArrayWrapper](docs/FileEntryArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileEntryBaseArrayWrapper](docs/FileEntryBaseArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileEntryBaseDto](docs/FileEntryBaseDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileEntryBaseWrapper](docs/FileEntryBaseWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileEntryDto](docs/FileEntryDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileEntryDtoAllOfAvailableShareRights](docs/FileEntryDtoAllOfAvailableShareRights.md)
 - [onlyoffice.docspace.api.sdk.models.FileEntryDtoAllOfSecurity](docs/FileEntryDtoAllOfSecurity.md)
 - [onlyoffice.docspace.api.sdk.models.FileEntryDtoAllOfShareSettings](docs/FileEntryDtoAllOfShareSettings.md)
 - [onlyoffice.docspace.api.sdk.models.FileEntryType](docs/FileEntryType.md)
 - [onlyoffice.docspace.api.sdk.models.FileKeysDto](docs/FileKeysDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileKeysWrittenDto](docs/FileKeysWrittenDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileKeysWrittenWrapper](docs/FileKeysWrittenWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileLinkDto](docs/FileLinkDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileLinkRequest](docs/FileLinkRequest.md)
 - [onlyoffice.docspace.api.sdk.models.FileLinkWrapper](docs/FileLinkWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileOperationArrayWrapper](docs/FileOperationArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileOperationDto](docs/FileOperationDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileOperationRequestBaseDto](docs/FileOperationRequestBaseDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileOperationType](docs/FileOperationType.md)
 - [onlyoffice.docspace.api.sdk.models.FileOperationWrapper](docs/FileOperationWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileReferenceDataDto](docs/FileReferenceDataDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileReferenceDto](docs/FileReferenceDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileReferenceWrapper](docs/FileReferenceWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileShare](docs/FileShare.md)
 - [onlyoffice.docspace.api.sdk.models.FileShareArrayWrapper](docs/FileShareArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileShareDto](docs/FileShareDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileShareLink](docs/FileShareLink.md)
 - [onlyoffice.docspace.api.sdk.models.FileShareParams](docs/FileShareParams.md)
 - [onlyoffice.docspace.api.sdk.models.FileShareResponseArrayWrapper](docs/FileShareResponseArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileShareWrapper](docs/FileShareWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileStatus](docs/FileStatus.md)
 - [onlyoffice.docspace.api.sdk.models.FileType](docs/FileType.md)
 - [onlyoffice.docspace.api.sdk.models.FileUploadResultDto](docs/FileUploadResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.FileUploadResultWrapper](docs/FileUploadResultWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FileWrapper](docs/FileWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FilesSettingsDto](docs/FilesSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.FilesSettingsDtoInternalFormats](docs/FilesSettingsDtoInternalFormats.md)
 - [onlyoffice.docspace.api.sdk.models.FilesSettingsWrapper](docs/FilesSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FilesStatisticsFolder](docs/FilesStatisticsFolder.md)
 - [onlyoffice.docspace.api.sdk.models.FilesStatisticsResultDto](docs/FilesStatisticsResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.FilesStatisticsResultWrapper](docs/FilesStatisticsResultWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FillFormRequestDto](docs/FillFormRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.FillingFormResultDto](docs/FillingFormResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.FillingFormResultWrapper](docs/FillingFormResultWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FilterType](docs/FilterType.md)
 - [onlyoffice.docspace.api.sdk.models.FinishDto](docs/FinishDto.md)
 - [onlyoffice.docspace.api.sdk.models.FirebaseDeviceDto](docs/FirebaseDeviceDto.md)
 - [onlyoffice.docspace.api.sdk.models.FirebaseDeviceWrapper](docs/FirebaseDeviceWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FirebaseDto](docs/FirebaseDto.md)
 - [onlyoffice.docspace.api.sdk.models.FirebaseRequestDto](docs/FirebaseRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.FolderArrayWrapper](docs/FolderArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FolderContentArrayWrapper](docs/FolderContentArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FolderContentDto](docs/FolderContentDto.md)
 - [onlyoffice.docspace.api.sdk.models.FolderContentWrapper](docs/FolderContentWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FolderDto](docs/FolderDto.md)
 - [onlyoffice.docspace.api.sdk.models.FolderLinkRequest](docs/FolderLinkRequest.md)
 - [onlyoffice.docspace.api.sdk.models.FolderMetadataSearch](docs/FolderMetadataSearch.md)
 - [onlyoffice.docspace.api.sdk.models.FolderType](docs/FolderType.md)
 - [onlyoffice.docspace.api.sdk.models.FolderWrapper](docs/FolderWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FormFieldDto](docs/FormFieldDto.md)
 - [onlyoffice.docspace.api.sdk.models.FormFieldKeyChangeRequest](docs/FormFieldKeyChangeRequest.md)
 - [onlyoffice.docspace.api.sdk.models.FormFieldType](docs/FormFieldType.md)
 - [onlyoffice.docspace.api.sdk.models.FormFieldsDto](docs/FormFieldsDto.md)
 - [onlyoffice.docspace.api.sdk.models.FormFieldsWrapper](docs/FormFieldsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FormFillingManageAction](docs/FormFillingManageAction.md)
 - [onlyoffice.docspace.api.sdk.models.FormFillingStatus](docs/FormFillingStatus.md)
 - [onlyoffice.docspace.api.sdk.models.FormGalleryDto](docs/FormGalleryDto.md)
 - [onlyoffice.docspace.api.sdk.models.FormMetadataDto](docs/FormMetadataDto.md)
 - [onlyoffice.docspace.api.sdk.models.FormResultsDto](docs/FormResultsDto.md)
 - [onlyoffice.docspace.api.sdk.models.FormRoleArrayWrapper](docs/FormRoleArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FormRoleDto](docs/FormRoleDto.md)
 - [onlyoffice.docspace.api.sdk.models.FormRoleRequest](docs/FormRoleRequest.md)
 - [onlyoffice.docspace.api.sdk.models.FormSubmissionsDto](docs/FormSubmissionsDto.md)
 - [onlyoffice.docspace.api.sdk.models.FormSubmissionsWrapper](docs/FormSubmissionsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FormsItemArrayWrapper](docs/FormsItemArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.FormsItemDataDto](docs/FormsItemDataDto.md)
 - [onlyoffice.docspace.api.sdk.models.FormsItemDto](docs/FormsItemDto.md)
 - [onlyoffice.docspace.api.sdk.models.GenerateDocxToolCallParametersDto](docs/GenerateDocxToolCallParametersDto.md)
 - [onlyoffice.docspace.api.sdk.models.GenerateFormToolCallParametersDto](docs/GenerateFormToolCallParametersDto.md)
 - [onlyoffice.docspace.api.sdk.models.GeneratePresentationToolCallParametersDto](docs/GeneratePresentationToolCallParametersDto.md)
 - [onlyoffice.docspace.api.sdk.models.GetPortalPrices200Response](docs/GetPortalPrices200Response.md)
 - [onlyoffice.docspace.api.sdk.models.GetPortalPrices200ResponseLinksInner](docs/GetPortalPrices200ResponseLinksInner.md)
 - [onlyoffice.docspace.api.sdk.models.GetReferenceDataDto](docs/GetReferenceDataDto.md)
 - [onlyoffice.docspace.api.sdk.models.GobackConfigDto](docs/GobackConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.GoodwillBalanceDto](docs/GoodwillBalanceDto.md)
 - [onlyoffice.docspace.api.sdk.models.GoodwillBalanceWrapper](docs/GoodwillBalanceWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.GoodwillLotDto](docs/GoodwillLotDto.md)
 - [onlyoffice.docspace.api.sdk.models.GreetingSettingsRequestDto](docs/GreetingSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.GroupArrayWrapper](docs/GroupArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.GroupDto](docs/GroupDto.md)
 - [onlyoffice.docspace.api.sdk.models.GroupMemberSecurityArrayWrapper](docs/GroupMemberSecurityArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.GroupMemberSecurityDto](docs/GroupMemberSecurityDto.md)
 - [onlyoffice.docspace.api.sdk.models.GroupRequestDto](docs/GroupRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.GroupSummaryArrayWrapper](docs/GroupSummaryArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.GroupSummaryDto](docs/GroupSummaryDto.md)
 - [onlyoffice.docspace.api.sdk.models.GroupWrapper](docs/GroupWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.HideConfirmConvertRequestDto](docs/HideConfirmConvertRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.HistoryActionDto](docs/HistoryActionDto.md)
 - [onlyoffice.docspace.api.sdk.models.HistoryArrayWrapper](docs/HistoryArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.HistoryDataDto](docs/HistoryDataDto.md)
 - [onlyoffice.docspace.api.sdk.models.HistoryDto](docs/HistoryDto.md)
 - [onlyoffice.docspace.api.sdk.models.ICompressWrapper](docs/ICompressWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.IconRequest](docs/IconRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ImageSizeDto](docs/ImageSizeDto.md)
 - [onlyoffice.docspace.api.sdk.models.ImportableApiEntity](docs/ImportableApiEntity.md)
 - [onlyoffice.docspace.api.sdk.models.InfoConfigDto](docs/InfoConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.Int32Wrapper](docs/Int32Wrapper.md)
 - [onlyoffice.docspace.api.sdk.models.Int64Wrapper](docs/Int64Wrapper.md)
 - [onlyoffice.docspace.api.sdk.models.InvitationLinkCreateRequestDto](docs/InvitationLinkCreateRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.InvitationLinkDeleteRequestDto](docs/InvitationLinkDeleteRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.InvitationLinkDto](docs/InvitationLinkDto.md)
 - [onlyoffice.docspace.api.sdk.models.InvitationLinkUpdateRequestDto](docs/InvitationLinkUpdateRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.InvitationLinkWrapper](docs/InvitationLinkWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.InviteUsersRequestDto](docs/InviteUsersRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.IpRestrictionArrayWrapper](docs/IpRestrictionArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.IpRestrictionDto](docs/IpRestrictionDto.md)
 - [onlyoffice.docspace.api.sdk.models.IpRestrictionEntryDto](docs/IpRestrictionEntryDto.md)
 - [onlyoffice.docspace.api.sdk.models.IpRestrictionsDto](docs/IpRestrictionsDto.md)
 - [onlyoffice.docspace.api.sdk.models.IpRestrictionsSettingsDto](docs/IpRestrictionsSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.IpRestrictionsSettingsWrapper](docs/IpRestrictionsSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.IpRestrictionsWrapper](docs/IpRestrictionsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.IsDefaultWhiteLabelLogosArrayWrapper](docs/IsDefaultWhiteLabelLogosArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.IsDefaultWhiteLabelLogosDto](docs/IsDefaultWhiteLabelLogosDto.md)
 - [onlyoffice.docspace.api.sdk.models.IsDefaultWhiteLabelLogosWrapper](docs/IsDefaultWhiteLabelLogosWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ItemKeyValuePairBooleanString](docs/ItemKeyValuePairBooleanString.md)
 - [onlyoffice.docspace.api.sdk.models.ItemKeyValuePairBooleanStringWrapper](docs/ItemKeyValuePairBooleanStringWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ItemKeyValuePairObjectObject](docs/ItemKeyValuePairObjectObject.md)
 - [onlyoffice.docspace.api.sdk.models.ItemKeyValuePairStringBoolean](docs/ItemKeyValuePairStringBoolean.md)
 - [onlyoffice.docspace.api.sdk.models.ItemKeyValuePairStringLogoRequestDto](docs/ItemKeyValuePairStringLogoRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ItemKeyValuePairStringString](docs/ItemKeyValuePairStringString.md)
 - [onlyoffice.docspace.api.sdk.models.JsonValueWrapper](docs/JsonValueWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.KnowledgeBaseCreatingStatusArrayWrapper](docs/KnowledgeBaseCreatingStatusArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.KnowledgeBaseCreatingStatusDto](docs/KnowledgeBaseCreatingStatusDto.md)
 - [onlyoffice.docspace.api.sdk.models.KnowledgeBaseCreatingStatusWrapper](docs/KnowledgeBaseCreatingStatusWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.KnowledgeBaseSkipReason](docs/KnowledgeBaseSkipReason.md)
 - [onlyoffice.docspace.api.sdk.models.KnowledgeBaseSkippedFilesDto](docs/KnowledgeBaseSkippedFilesDto.md)
 - [onlyoffice.docspace.api.sdk.models.KnowledgeBaseSourceFileDto](docs/KnowledgeBaseSourceFileDto.md)
 - [onlyoffice.docspace.api.sdk.models.KnowledgeBaseSourceSummaryDto](docs/KnowledgeBaseSourceSummaryDto.md)
 - [onlyoffice.docspace.api.sdk.models.KnowledgeBaseSourceSummaryWrapper](docs/KnowledgeBaseSourceSummaryWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.LicenseQuotaReportResponseDto](docs/LicenseQuotaReportResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.LicenseQuotaResponseDto](docs/LicenseQuotaResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.LicensorDetailsArrayWrapper](docs/LicensorDetailsArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.LicensorDetailsDto](docs/LicensorDetailsDto.md)
 - [onlyoffice.docspace.api.sdk.models.LicensorDetailsWrapper](docs/LicensorDetailsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.LinkAccountRequestDto](docs/LinkAccountRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.LinkAiProjectSourcesRequest](docs/LinkAiProjectSourcesRequest.md)
 - [onlyoffice.docspace.api.sdk.models.LinkSecretWrapDto](docs/LinkSecretWrapDto.md)
 - [onlyoffice.docspace.api.sdk.models.LinkSecretWrapRequest](docs/LinkSecretWrapRequest.md)
 - [onlyoffice.docspace.api.sdk.models.LinkType](docs/LinkType.md)
 - [onlyoffice.docspace.api.sdk.models.LocationType](docs/LocationType.md)
 - [onlyoffice.docspace.api.sdk.models.LockFileRequest](docs/LockFileRequest.md)
 - [onlyoffice.docspace.api.sdk.models.LoginEventArrayWrapper](docs/LoginEventArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.LoginEventDto](docs/LoginEventDto.md)
 - [onlyoffice.docspace.api.sdk.models.LoginProvider](docs/LoginProvider.md)
 - [onlyoffice.docspace.api.sdk.models.LoginSettingsDto](docs/LoginSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.LoginSettingsRequestDto](docs/LoginSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.LoginSettingsWrapper](docs/LoginSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.LogoConfigDto](docs/LogoConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.LogoCoverDto](docs/LogoCoverDto.md)
 - [onlyoffice.docspace.api.sdk.models.LogoDto](docs/LogoDto.md)
 - [onlyoffice.docspace.api.sdk.models.LogoRequest](docs/LogoRequest.md)
 - [onlyoffice.docspace.api.sdk.models.LogoRequestDto](docs/LogoRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.MailDomainSettingsRequestDto](docs/MailDomainSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ManageFormFillingDto](docs/ManageFormFillingDto.md)
 - [onlyoffice.docspace.api.sdk.models.MemberRequestDto](docs/MemberRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.MemberWebPluginArrayWrapper](docs/MemberWebPluginArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.MemberWebPluginDto](docs/MemberWebPluginDto.md)
 - [onlyoffice.docspace.api.sdk.models.MemberWebPluginWrapper](docs/MemberWebPluginWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.MembersRequest](docs/MembersRequest.md)
 - [onlyoffice.docspace.api.sdk.models.MentionArrayWrapper](docs/MentionArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.MentionDto](docs/MentionDto.md)
 - [onlyoffice.docspace.api.sdk.models.MentionMessageRequest](docs/MentionMessageRequest.md)
 - [onlyoffice.docspace.api.sdk.models.MessageAction](docs/MessageAction.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataConflictResolveType](docs/MetadataConflictResolveType.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataFieldDto](docs/MetadataFieldDto.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataFieldOptionDto](docs/MetadataFieldOptionDto.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataFieldOptionRequest](docs/MetadataFieldOptionRequest.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataFieldRequest](docs/MetadataFieldRequest.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataFieldType](docs/MetadataFieldType.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataFieldWrapper](docs/MetadataFieldWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataFilterConditionRequest](docs/MetadataFilterConditionRequest.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataMatchDto](docs/MetadataMatchDto.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataOperationDto](docs/MetadataOperationDto.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataOperationWrapper](docs/MetadataOperationWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataTemplateArrayWrapper](docs/MetadataTemplateArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataTemplateDto](docs/MetadataTemplateDto.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataTemplateWrapper](docs/MetadataTemplateWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataValueDto](docs/MetadataValueDto.md)
 - [onlyoffice.docspace.api.sdk.models.MetadataValueRequest](docs/MetadataValueRequest.md)
 - [onlyoffice.docspace.api.sdk.models.MigratingApiFiles](docs/MigratingApiFiles.md)
 - [onlyoffice.docspace.api.sdk.models.MigratingApiGroup](docs/MigratingApiGroup.md)
 - [onlyoffice.docspace.api.sdk.models.MigratingApiUser](docs/MigratingApiUser.md)
 - [onlyoffice.docspace.api.sdk.models.MigrationApiInfo](docs/MigrationApiInfo.md)
 - [onlyoffice.docspace.api.sdk.models.MigrationStatusDto](docs/MigrationStatusDto.md)
 - [onlyoffice.docspace.api.sdk.models.MigrationStatusWrapper](docs/MigrationStatusWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.MobilePhoneActivationStatus](docs/MobilePhoneActivationStatus.md)
 - [onlyoffice.docspace.api.sdk.models.MobileRequestDto](docs/MobileRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.Module](docs/Module.md)
 - [onlyoffice.docspace.api.sdk.models.ModuleWrapper](docs/ModuleWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.MultiSizeLogoCoverDto](docs/MultiSizeLogoCoverDto.md)
 - [onlyoffice.docspace.api.sdk.models.NewItemsDtoFileEntryBaseDto](docs/NewItemsDtoFileEntryBaseDto.md)
 - [onlyoffice.docspace.api.sdk.models.NewItemsDtoRoomNewItemsDto](docs/NewItemsDtoRoomNewItemsDto.md)
 - [onlyoffice.docspace.api.sdk.models.NewItemsFileEntryBaseArrayWrapper](docs/NewItemsFileEntryBaseArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.NewItemsRoomNewItemsArrayWrapper](docs/NewItemsRoomNewItemsArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.NotificationChannelDto](docs/NotificationChannelDto.md)
 - [onlyoffice.docspace.api.sdk.models.NotificationChannelStatusDto](docs/NotificationChannelStatusDto.md)
 - [onlyoffice.docspace.api.sdk.models.NotificationChannelStatusWrapper](docs/NotificationChannelStatusWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.NotificationSettingsDto](docs/NotificationSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.NotificationSettingsRequestDto](docs/NotificationSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.NotificationSettingsWrapper](docs/NotificationSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.NotificationType](docs/NotificationType.md)
 - [onlyoffice.docspace.api.sdk.models.ObjectArrayWrapper](docs/ObjectArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.OpenDepositDto](docs/OpenDepositDto.md)
 - [onlyoffice.docspace.api.sdk.models.OpenDepositItemDto](docs/OpenDepositItemDto.md)
 - [onlyoffice.docspace.api.sdk.models.OpenDepositStatus](docs/OpenDepositStatus.md)
 - [onlyoffice.docspace.api.sdk.models.OpenDepositWrapper](docs/OpenDepositWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.OperationDto](docs/OperationDto.md)
 - [onlyoffice.docspace.api.sdk.models.OperationOrderType](docs/OperationOrderType.md)
 - [onlyoffice.docspace.api.sdk.models.OperationSourceDto](docs/OperationSourceDto.md)
 - [onlyoffice.docspace.api.sdk.models.OperationStatus](docs/OperationStatus.md)
 - [onlyoffice.docspace.api.sdk.models.OperationTokenUsageDto](docs/OperationTokenUsageDto.md)
 - [onlyoffice.docspace.api.sdk.models.OperationType](docs/OperationType.md)
 - [onlyoffice.docspace.api.sdk.models.OrderByDto](docs/OrderByDto.md)
 - [onlyoffice.docspace.api.sdk.models.OrderRequestDto](docs/OrderRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.OrdersItemRequestDto](docs/OrdersItemRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.OrdersRequestDto](docs/OrdersRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.OwnerChangeInstructionsDto](docs/OwnerChangeInstructionsDto.md)
 - [onlyoffice.docspace.api.sdk.models.OwnerChangeInstructionsWrapper](docs/OwnerChangeInstructionsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.OwnerIdSettingsRequestDto](docs/OwnerIdSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.PageableClientInfoResponse](docs/PageableClientInfoResponse.md)
 - [onlyoffice.docspace.api.sdk.models.PageableClientResponse](docs/PageableClientResponse.md)
 - [onlyoffice.docspace.api.sdk.models.PageableModificationResponse](docs/PageableModificationResponse.md)
 - [onlyoffice.docspace.api.sdk.models.PageableResponse](docs/PageableResponse.md)
 - [onlyoffice.docspace.api.sdk.models.PasswordHashSettingsDto](docs/PasswordHashSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.PasswordSettingsDto](docs/PasswordSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.PasswordSettingsRequestDto](docs/PasswordSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.PasswordSettingsWrapper](docs/PasswordSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.PaymentCalculationDto](docs/PaymentCalculationDto.md)
 - [onlyoffice.docspace.api.sdk.models.PaymentCalculationWrapper](docs/PaymentCalculationWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.PaymentMethodStatus](docs/PaymentMethodStatus.md)
 - [onlyoffice.docspace.api.sdk.models.PaymentSettingsDto](docs/PaymentSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.PaymentSettingsWrapper](docs/PaymentSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.PaymentUrlRequestDto](docs/PaymentUrlRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.Payments](docs/Payments.md)
 - [onlyoffice.docspace.api.sdk.models.PermissionsConfigDto](docs/PermissionsConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.PluginsConfigDto](docs/PluginsConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.PluginsDto](docs/PluginsDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalListResponseDto](docs/PortalListResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalNameValidationResponseDto](docs/PortalNameValidationResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalRegistrationResponseDto](docs/PortalRegistrationResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalRemovalResponseDto](docs/PortalRemovalResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalSettingResponseDto](docs/PortalSettingResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalSignInLinkDto](docs/PortalSignInLinkDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalSignInResponseDto](docs/PortalSignInResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalStatusResponseDto](docs/PortalStatusResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalUserDto](docs/PortalUserDto.md)
 - [onlyoffice.docspace.api.sdk.models.PortalUserWrapper](docs/PortalUserWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.PriceDto](docs/PriceDto.md)
 - [onlyoffice.docspace.api.sdk.models.PriceStatus](docs/PriceStatus.md)
 - [onlyoffice.docspace.api.sdk.models.PriceTimeUnit](docs/PriceTimeUnit.md)
 - [onlyoffice.docspace.api.sdk.models.ProblemDetail](docs/ProblemDetail.md)
 - [onlyoffice.docspace.api.sdk.models.ProductAdministratorDto](docs/ProductAdministratorDto.md)
 - [onlyoffice.docspace.api.sdk.models.ProductAdministratorWrapper](docs/ProductAdministratorWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ProductQuantityType](docs/ProductQuantityType.md)
 - [onlyoffice.docspace.api.sdk.models.ProductType](docs/ProductType.md)
 - [onlyoffice.docspace.api.sdk.models.PromoCodeDto](docs/PromoCodeDto.md)
 - [onlyoffice.docspace.api.sdk.models.PromoCodeStatus](docs/PromoCodeStatus.md)
 - [onlyoffice.docspace.api.sdk.models.PromoCodeWrapper](docs/PromoCodeWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ProviderArrayWrapper](docs/ProviderArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ProviderDto](docs/ProviderDto.md)
 - [onlyoffice.docspace.api.sdk.models.ProviderFilter](docs/ProviderFilter.md)
 - [onlyoffice.docspace.api.sdk.models.ProvisionPortalRequestDto](docs/ProvisionPortalRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ProvisionProviderDto](docs/ProvisionProviderDto.md)
 - [onlyoffice.docspace.api.sdk.models.QuantityRequestDto](docs/QuantityRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.QuotaArrayWrapper](docs/QuotaArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.QuotaDto](docs/QuotaDto.md)
 - [onlyoffice.docspace.api.sdk.models.QuotaFilter](docs/QuotaFilter.md)
 - [onlyoffice.docspace.api.sdk.models.QuotaScope](docs/QuotaScope.md)
 - [onlyoffice.docspace.api.sdk.models.QuotaSettingsRequestDto](docs/QuotaSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.QuotaSettingsRequestDtoDefaultQuota](docs/QuotaSettingsRequestDtoDefaultQuota.md)
 - [onlyoffice.docspace.api.sdk.models.QuotaState](docs/QuotaState.md)
 - [onlyoffice.docspace.api.sdk.models.QuotaUsageDto](docs/QuotaUsageDto.md)
 - [onlyoffice.docspace.api.sdk.models.QuotaWrapper](docs/QuotaWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.RecaptchaType](docs/RecaptchaType.md)
 - [onlyoffice.docspace.api.sdk.models.RecentConfigDto](docs/RecentConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.RegStatus](docs/RegStatus.md)
 - [onlyoffice.docspace.api.sdk.models.ReportDto](docs/ReportDto.md)
 - [onlyoffice.docspace.api.sdk.models.ReportWrapper](docs/ReportWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.RequestLocation](docs/RequestLocation.md)
 - [onlyoffice.docspace.api.sdk.models.RestrictedAiModelsDto](docs/RestrictedAiModelsDto.md)
 - [onlyoffice.docspace.api.sdk.models.RestrictedAiModelsWrapper](docs/RestrictedAiModelsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ReviewConfigDto](docs/ReviewConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomDataLifetimeDto](docs/RoomDataLifetimeDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomDataLifetimePeriod](docs/RoomDataLifetimePeriod.md)
 - [onlyoffice.docspace.api.sdk.models.RoomFromTemplateStatusDto](docs/RoomFromTemplateStatusDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomFromTemplateStatusWrapper](docs/RoomFromTemplateStatusWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.RoomGroupArrayWrapper](docs/RoomGroupArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.RoomGroupDto](docs/RoomGroupDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomGroupRequestDto](docs/RoomGroupRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomGroupWrapper](docs/RoomGroupWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.RoomInvitation](docs/RoomInvitation.md)
 - [onlyoffice.docspace.api.sdk.models.RoomInvitationRequest](docs/RoomInvitationRequest.md)
 - [onlyoffice.docspace.api.sdk.models.RoomLinkRequest](docs/RoomLinkRequest.md)
 - [onlyoffice.docspace.api.sdk.models.RoomMissingFileKeysArrayWrapper](docs/RoomMissingFileKeysArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.RoomMissingFileKeysDto](docs/RoomMissingFileKeysDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomNewItemsDto](docs/RoomNewItemsDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomPrivacyFilter](docs/RoomPrivacyFilter.md)
 - [onlyoffice.docspace.api.sdk.models.RoomSecurityDto](docs/RoomSecurityDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomSecurityError](docs/RoomSecurityError.md)
 - [onlyoffice.docspace.api.sdk.models.RoomSecurityWrapper](docs/RoomSecurityWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.RoomTemplateDto](docs/RoomTemplateDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomTemplateStatusDto](docs/RoomTemplateStatusDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomTemplateStatusWrapper](docs/RoomTemplateStatusWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.RoomType](docs/RoomType.md)
 - [onlyoffice.docspace.api.sdk.models.RoomsMetadataSearchRequestDto](docs/RoomsMetadataSearchRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomsNotificationSettingsDto](docs/RoomsNotificationSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.RoomsNotificationSettingsWrapper](docs/RoomsNotificationSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.RoomsNotificationsSettingsRequestDto](docs/RoomsNotificationsSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.RunBuilderScriptOutputRequest](docs/RunBuilderScriptOutputRequest.md)
 - [onlyoffice.docspace.api.sdk.models.RunBuilderScriptRequestDto](docs/RunBuilderScriptRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.RunBuilderScriptRequestDtoArgument](docs/RunBuilderScriptRequestDtoArgument.md)
 - [onlyoffice.docspace.api.sdk.models.SalesRequestDto](docs/SalesRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SaveAdditionalResourcesRequest](docs/SaveAdditionalResourcesRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SaveAsPdfRequest](docs/SaveAsPdfRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SaveAuthKeysRequestDto](docs/SaveAuthKeysRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SaveCompanyInfoRequest](docs/SaveCompanyInfoRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SaveFormRoleMappingDto](docs/SaveFormRoleMappingDto.md)
 - [onlyoffice.docspace.api.sdk.models.ScheduleDto](docs/ScheduleDto.md)
 - [onlyoffice.docspace.api.sdk.models.ScheduleWrapper](docs/ScheduleWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ScopeResponse](docs/ScopeResponse.md)
 - [onlyoffice.docspace.api.sdk.models.SearchArea](docs/SearchArea.md)
 - [onlyoffice.docspace.api.sdk.models.SecurityArrayWrapper](docs/SecurityArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.SecurityDto](docs/SecurityDto.md)
 - [onlyoffice.docspace.api.sdk.models.SecurityInfoRequestDto](docs/SecurityInfoRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SecurityInfoSimpleRequestDto](docs/SecurityInfoSimpleRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SecurityRequestDto](docs/SecurityRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SendModuleEventRequest](docs/SendModuleEventRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ServiceLimitDto](docs/ServiceLimitDto.md)
 - [onlyoffice.docspace.api.sdk.models.ServiceLimitOrderBy](docs/ServiceLimitOrderBy.md)
 - [onlyoffice.docspace.api.sdk.models.ServiceLimitPeriod](docs/ServiceLimitPeriod.md)
 - [onlyoffice.docspace.api.sdk.models.ServiceLimitReportDto](docs/ServiceLimitReportDto.md)
 - [onlyoffice.docspace.api.sdk.models.ServiceLimitReportWrapper](docs/ServiceLimitReportWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ServiceLimitScope](docs/ServiceLimitScope.md)
 - [onlyoffice.docspace.api.sdk.models.ServiceLimitUsageDto](docs/ServiceLimitUsageDto.md)
 - [onlyoffice.docspace.api.sdk.models.ServiceLimitWrapper](docs/ServiceLimitWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ServicePriceArrayWrapper](docs/ServicePriceArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ServicePriceDto](docs/ServicePriceDto.md)
 - [onlyoffice.docspace.api.sdk.models.SessionRequest](docs/SessionRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SetAppEnabledRequest](docs/SetAppEnabledRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SetAppSettingsRequest](docs/SetAppSettingsRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SetAuditLifetimeSettingsRequest](docs/SetAuditLifetimeSettingsRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SetCustomFields](docs/SetCustomFields.md)
 - [onlyoffice.docspace.api.sdk.models.SetDeepLinkHandlingModeRequestDto](docs/SetDeepLinkHandlingModeRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SetFormFieldChangesRequest](docs/SetFormFieldChangesRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SetManagerRequest](docs/SetManagerRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SetMemberWebPluginRequest](docs/SetMemberWebPluginRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SetMetadataValues](docs/SetMetadataValues.md)
 - [onlyoffice.docspace.api.sdk.models.SetParticipantServiceLimitsRequestDto](docs/SetParticipantServiceLimitsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SetPublicDto](docs/SetPublicDto.md)
 - [onlyoffice.docspace.api.sdk.models.SetRestrictedAiModelsRequestDto](docs/SetRestrictedAiModelsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SetWalletTopUpSettingsRequest](docs/SetWalletTopUpSettingsRequest.md)
 - [onlyoffice.docspace.api.sdk.models.SettingsDto](docs/SettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.SettingsModel](docs/SettingsModel.md)
 - [onlyoffice.docspace.api.sdk.models.SettingsRequestDto](docs/SettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SettingsWrapper](docs/SettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ShareFilterType](docs/ShareFilterType.md)
 - [onlyoffice.docspace.api.sdk.models.SignupAccountRequestDto](docs/SignupAccountRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SmtpOperationStatusDto](docs/SmtpOperationStatusDto.md)
 - [onlyoffice.docspace.api.sdk.models.SmtpOperationStatusWrapper](docs/SmtpOperationStatusWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.SmtpSettingsDto](docs/SmtpSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.SmtpSettingsWrapper](docs/SmtpSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.SocketSettingsDto](docs/SocketSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.SocketSettingsWrapper](docs/SocketSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.SortOrder](docs/SortOrder.md)
 - [onlyoffice.docspace.api.sdk.models.SortedByType](docs/SortedByType.md)
 - [onlyoffice.docspace.api.sdk.models.SsoBindingTypeDto](docs/SsoBindingTypeDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoCertificateDto](docs/SsoCertificateDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoEncryptAlgorithmTypeDto](docs/SsoEncryptAlgorithmTypeDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoFieldMappingDto](docs/SsoFieldMappingDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoIdpCertificateActionTypeDto](docs/SsoIdpCertificateActionTypeDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoIdpCertificateAdvancedDto](docs/SsoIdpCertificateAdvancedDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoIdpSettingsDto](docs/SsoIdpSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoNameIdFormatTypeDto](docs/SsoNameIdFormatTypeDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoSettingsConstantsDto](docs/SsoSettingsConstantsDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoSettingsConstantsWrapper](docs/SsoSettingsConstantsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.SsoSettingsDto](docs/SsoSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoSettingsRequestDto](docs/SsoSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoSettingsWrapper](docs/SsoSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.SsoSigningAlgorithmTypeDto](docs/SsoSigningAlgorithmTypeDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoSpCertificateActionTypeDto](docs/SsoSpCertificateActionTypeDto.md)
 - [onlyoffice.docspace.api.sdk.models.SsoSpCertificateAdvancedDto](docs/SsoSpCertificateAdvancedDto.md)
 - [onlyoffice.docspace.api.sdk.models.StartBackupRequestDto](docs/StartBackupRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.StartBackupRestoreRequestDto](docs/StartBackupRestoreRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.StartEditRequest](docs/StartEditRequest.md)
 - [onlyoffice.docspace.api.sdk.models.StartFillingForm](docs/StartFillingForm.md)
 - [onlyoffice.docspace.api.sdk.models.StartFillingMode](docs/StartFillingMode.md)
 - [onlyoffice.docspace.api.sdk.models.StartReassignRequestDto](docs/StartReassignRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.StartUpdateUserTypeDto](docs/StartUpdateUserTypeDto.md)
 - [onlyoffice.docspace.api.sdk.models.StorageArrayWrapper](docs/StorageArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.StorageDto](docs/StorageDto.md)
 - [onlyoffice.docspace.api.sdk.models.StorageEncryptionRequestDto](docs/StorageEncryptionRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.StorageFilter](docs/StorageFilter.md)
 - [onlyoffice.docspace.api.sdk.models.StorageRequestDto](docs/StorageRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.StorageSettingsDto](docs/StorageSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.StorageSettingsWrapper](docs/StorageSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.StringArrayWrapper](docs/StringArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.StringWrapper](docs/StringWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.StudioDefaultPageSettingsDto](docs/StudioDefaultPageSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.StudioDefaultPageSettingsWrapper](docs/StudioDefaultPageSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.SubAccountDto](docs/SubAccountDto.md)
 - [onlyoffice.docspace.api.sdk.models.SubjectType](docs/SubjectType.md)
 - [onlyoffice.docspace.api.sdk.models.SubmitFormDto](docs/SubmitFormDto.md)
 - [onlyoffice.docspace.api.sdk.models.SubscriptionBalanceDto](docs/SubscriptionBalanceDto.md)
 - [onlyoffice.docspace.api.sdk.models.SubscriptionBalanceWrapper](docs/SubscriptionBalanceWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TariffDto](docs/TariffDto.md)
 - [onlyoffice.docspace.api.sdk.models.TariffQuotaDto](docs/TariffQuotaDto.md)
 - [onlyoffice.docspace.api.sdk.models.TariffState](docs/TariffState.md)
 - [onlyoffice.docspace.api.sdk.models.TariffWrapper](docs/TariffWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TaskProgressResponseDto](docs/TaskProgressResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.TaskProgressResponseWrapper](docs/TaskProgressResponseWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TelegramStatusDto](docs/TelegramStatusDto.md)
 - [onlyoffice.docspace.api.sdk.models.TelegramStatusWrapper](docs/TelegramStatusWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TemplatesConfigDto](docs/TemplatesConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.TemplatesRequestDto](docs/TemplatesRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantAiAccessSettingsDto](docs/TenantAiAccessSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantAiAccessSettingsRequestDto](docs/TenantAiAccessSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantAiAccessSettingsWrapper](docs/TenantAiAccessSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantAuditSettingsDto](docs/TenantAuditSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantAuditSettingsRequestDto](docs/TenantAuditSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantAuditSettingsWrapper](docs/TenantAuditSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantBannerSettingsDto](docs/TenantBannerSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantBannerSettingsRequestDto](docs/TenantBannerSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantBannerSettingsWrapper](docs/TenantBannerSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantDeepLinkSettingsDto](docs/TenantDeepLinkSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantDeepLinkSettingsWrapper](docs/TenantDeepLinkSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantDevToolsAccessSettingsDto](docs/TenantDevToolsAccessSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantDevToolsAccessSettingsRequestDto](docs/TenantDevToolsAccessSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantDevToolsAccessSettingsWrapper](docs/TenantDevToolsAccessSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantDto](docs/TenantDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantIndustry](docs/TenantIndustry.md)
 - [onlyoffice.docspace.api.sdk.models.TenantModel](docs/TenantModel.md)
 - [onlyoffice.docspace.api.sdk.models.TenantOwnerDto](docs/TenantOwnerDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantQuotaDto](docs/TenantQuotaDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantQuotaFeatureDto](docs/TenantQuotaFeatureDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantQuotaSettingsDto](docs/TenantQuotaSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantQuotaSettingsRequestDto](docs/TenantQuotaSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantQuotaSettingsWrapper](docs/TenantQuotaSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantQuotaWrapper](docs/TenantQuotaWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantResponseDto](docs/TenantResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantStatus](docs/TenantStatus.md)
 - [onlyoffice.docspace.api.sdk.models.TenantTrustedDomainsType](docs/TenantTrustedDomainsType.md)
 - [onlyoffice.docspace.api.sdk.models.TenantUserInvitationSettingsDto](docs/TenantUserInvitationSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantUserInvitationSettingsRequestDto](docs/TenantUserInvitationSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantUserInvitationSettingsWrapper](docs/TenantUserInvitationSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantWalletService](docs/TenantWalletService.md)
 - [onlyoffice.docspace.api.sdk.models.TenantWalletServiceSettingsDto](docs/TenantWalletServiceSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantWalletServiceSettingsWrapper](docs/TenantWalletServiceSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantWalletSettingsDto](docs/TenantWalletSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantWalletSettingsRequestDto](docs/TenantWalletSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantWalletSettingsWrapper](docs/TenantWalletSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TenantWizardSettingsDto](docs/TenantWizardSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TenantWrapper](docs/TenantWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TerminateRequestDto](docs/TerminateRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TfaAppCodeArrayWrapper](docs/TfaAppCodeArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TfaAppCodeDto](docs/TfaAppCodeDto.md)
 - [onlyoffice.docspace.api.sdk.models.TfaConfirmDataDto](docs/TfaConfirmDataDto.md)
 - [onlyoffice.docspace.api.sdk.models.TfaConfirmDataWrapper](docs/TfaConfirmDataWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TfaRequestDto](docs/TfaRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TfaSettingsArrayWrapper](docs/TfaSettingsArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TfaSettingsDto](docs/TfaSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TfaSetupCodeDto](docs/TfaSetupCodeDto.md)
 - [onlyoffice.docspace.api.sdk.models.TfaSetupCodeWrapper](docs/TfaSetupCodeWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TfaType](docs/TfaType.md)
 - [onlyoffice.docspace.api.sdk.models.TfaValidateRequestDto](docs/TfaValidateRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyAccountArrayWrapper](docs/ThirdPartyAccountArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyAccountDto](docs/ThirdPartyAccountDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyBackupRequestDto](docs/ThirdPartyBackupRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyCheckConversionRequestDto](docs/ThirdPartyCheckConversionRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyChunkedUploadSessionDto](docs/ThirdPartyChunkedUploadSessionDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyChunkedUploadSessionResultDto](docs/ThirdPartyChunkedUploadSessionResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyChunkedUploadSessionResultWrapper](docs/ThirdPartyChunkedUploadSessionResultWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyChunkedUploadSessionWrapper](docs/ThirdPartyChunkedUploadSessionWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyConfigurationDto](docs/ThirdPartyConfigurationDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyConfigurationWrapper](docs/ThirdPartyConfigurationWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyDraftLocation](docs/ThirdPartyDraftLocation.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyFileArrayWrapper](docs/ThirdPartyFileArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyFileDto](docs/ThirdPartyFileDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyFileEntryDto](docs/ThirdPartyFileEntryDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyFileWrapper](docs/ThirdPartyFileWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyFolderArrayWrapper](docs/ThirdPartyFolderArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyFolderContentDto](docs/ThirdPartyFolderContentDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyFolderContentWrapper](docs/ThirdPartyFolderContentWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyFolderDto](docs/ThirdPartyFolderDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyFolderWrapper](docs/ThirdPartyFolderWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyRequestDto](docs/ThirdPartyRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartySaveAsPdfRequest](docs/ThirdPartySaveAsPdfRequest.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyUploadSessionResponseDto](docs/ThirdPartyUploadSessionResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThirdPartyUploadSessionResponseWrapper](docs/ThirdPartyUploadSessionResponseWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.Thumbnail](docs/Thumbnail.md)
 - [onlyoffice.docspace.api.sdk.models.ThumbnailsDataDto](docs/ThumbnailsDataDto.md)
 - [onlyoffice.docspace.api.sdk.models.ThumbnailsDataWrapper](docs/ThumbnailsDataWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.ThumbnailsRequest](docs/ThumbnailsRequest.md)
 - [onlyoffice.docspace.api.sdk.models.TimeBoundDto](docs/TimeBoundDto.md)
 - [onlyoffice.docspace.api.sdk.models.TimezoneArrayWrapper](docs/TimezoneArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TimezoneDto](docs/TimezoneDto.md)
 - [onlyoffice.docspace.api.sdk.models.TokenDiagnosticsDto](docs/TokenDiagnosticsDto.md)
 - [onlyoffice.docspace.api.sdk.models.TokenDiagnosticsWrapper](docs/TokenDiagnosticsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.TopUpDepositRequestDto](docs/TopUpDepositRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.TransactionInfoDto](docs/TransactionInfoDto.md)
 - [onlyoffice.docspace.api.sdk.models.TurnOnAdminMessageSettingsRequestDto](docs/TurnOnAdminMessageSettingsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UnlinkAiProjectSourcesRequest](docs/UnlinkAiProjectSourcesRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpcomingPaymentArrayWrapper](docs/UpcomingPaymentArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.UpcomingPaymentDto](docs/UpcomingPaymentDto.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateAiProjectModelRequest](docs/UpdateAiProjectModelRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateApiKeyRequest](docs/UpdateApiKeyRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateClientRequest](docs/UpdateClientRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateCommentRequest](docs/UpdateCommentRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateFileRequest](docs/UpdateFileRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateFolderMetadataTemplateRequest](docs/UpdateFolderMetadataTemplateRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateGroupRequest](docs/UpdateGroupRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateMemberCultureRequest](docs/UpdateMemberCultureRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateMemberRequestDto](docs/UpdateMemberRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateMembersQuotaRequestDto](docs/UpdateMembersQuotaRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateMembersQuotaRequestDtoQuota](docs/UpdateMembersQuotaRequestDtoQuota.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateMembersRequestDto](docs/UpdateMembersRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateMetadataFieldRequest](docs/UpdateMetadataFieldRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateMetadataTemplate](docs/UpdateMetadataTemplate.md)
 - [onlyoffice.docspace.api.sdk.models.UpdatePhotoMemberRequest](docs/UpdatePhotoMemberRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateRoomGroupRequest](docs/UpdateRoomGroupRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateRoomRequest](docs/UpdateRoomRequest.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateRoomsQuotaRequestDto](docs/UpdateRoomsQuotaRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateRoomsRoomIdsRequestDto](docs/UpdateRoomsRoomIdsRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateServiceLimitRequestDto](docs/UpdateServiceLimitRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateTagRequestDto](docs/UpdateTagRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UpdateWebhooksConfigRequestDto](docs/UpdateWebhooksConfigRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UploadResultDto](docs/UploadResultDto.md)
 - [onlyoffice.docspace.api.sdk.models.UploadResultWrapper](docs/UploadResultWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.UploadSessionResponseDto](docs/UploadSessionResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.UploadSessionResponseWrapper](docs/UploadSessionResponseWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.UsageSpaceStatItemArrayWrapper](docs/UsageSpaceStatItemArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.UsageSpaceStatItemDto](docs/UsageSpaceStatItemDto.md)
 - [onlyoffice.docspace.api.sdk.models.UserConfigDto](docs/UserConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.UserExistsResponseDto](docs/UserExistsResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.UserExistsResponseWrapper](docs/UserExistsResponseWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.UserInvitation](docs/UserInvitation.md)
 - [onlyoffice.docspace.api.sdk.models.UserInvitationRequestDto](docs/UserInvitationRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.UserServiceLimitDto](docs/UserServiceLimitDto.md)
 - [onlyoffice.docspace.api.sdk.models.ValidationErrorResponse](docs/ValidationErrorResponse.md)
 - [onlyoffice.docspace.api.sdk.models.ValidationResult](docs/ValidationResult.md)
 - [onlyoffice.docspace.api.sdk.models.VectorizationStatus](docs/VectorizationStatus.md)
 - [onlyoffice.docspace.api.sdk.models.WalletQuantityRequestDto](docs/WalletQuantityRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.WalletServiceArrayWrapper](docs/WalletServiceArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WalletServiceDto](docs/WalletServiceDto.md)
 - [onlyoffice.docspace.api.sdk.models.WalletServiceWrapper](docs/WalletServiceWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WatermarkAdditions](docs/WatermarkAdditions.md)
 - [onlyoffice.docspace.api.sdk.models.WatermarkDto](docs/WatermarkDto.md)
 - [onlyoffice.docspace.api.sdk.models.WatermarkOnDrawDto](docs/WatermarkOnDrawDto.md)
 - [onlyoffice.docspace.api.sdk.models.WatermarkParagraphDto](docs/WatermarkParagraphDto.md)
 - [onlyoffice.docspace.api.sdk.models.WatermarkRequestDto](docs/WatermarkRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.WatermarkTextRunDto](docs/WatermarkTextRunDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebItemSecurityRequestDto](docs/WebItemSecurityRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebItemsSecurityRequestDto](docs/WebItemsSecurityRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebPluginArrayWrapper](docs/WebPluginArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WebPluginBaseDto](docs/WebPluginBaseDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebPluginDto](docs/WebPluginDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebPluginRequest](docs/WebPluginRequest.md)
 - [onlyoffice.docspace.api.sdk.models.WebPluginWrapper](docs/WebPluginWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WebhookGroupStatus](docs/WebhookGroupStatus.md)
 - [onlyoffice.docspace.api.sdk.models.WebhookRetryRequestDto](docs/WebhookRetryRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebhookTrigger](docs/WebhookTrigger.md)
 - [onlyoffice.docspace.api.sdk.models.WebhookTriggerArrayWrapper](docs/WebhookTriggerArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WebhookTriggerDto](docs/WebhookTriggerDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebhooksConfigDto](docs/WebhooksConfigDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebhooksConfigWithStatusArrayWrapper](docs/WebhooksConfigWithStatusArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WebhooksConfigWithStatusDto](docs/WebhooksConfigWithStatusDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebhooksConfigWrapper](docs/WebhooksConfigWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WebhooksLogArrayWrapper](docs/WebhooksLogArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WebhooksLogDto](docs/WebhooksLogDto.md)
 - [onlyoffice.docspace.api.sdk.models.WebhooksLogWrapper](docs/WebhooksLogWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WhiteLabelItemArrayWrapper](docs/WhiteLabelItemArrayWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.WhiteLabelItemDto](docs/WhiteLabelItemDto.md)
 - [onlyoffice.docspace.api.sdk.models.WhiteLabelItemPathDto](docs/WhiteLabelItemPathDto.md)
 - [onlyoffice.docspace.api.sdk.models.WhiteLabelItemSizeDto](docs/WhiteLabelItemSizeDto.md)
 - [onlyoffice.docspace.api.sdk.models.WhiteLabelLogoType](docs/WhiteLabelLogoType.md)
 - [onlyoffice.docspace.api.sdk.models.WhiteLabelRequestDto](docs/WhiteLabelRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.WizardRequestDto](docs/WizardRequestDto.md)
 - [onlyoffice.docspace.api.sdk.models.WizardSettingsDto](docs/WizardSettingsDto.md)
 - [onlyoffice.docspace.api.sdk.models.WizardSettingsWrapper](docs/WizardSettingsWrapper.md)
 - [onlyoffice.docspace.api.sdk.models.XlsxReportResponseDto](docs/XlsxReportResponseDto.md)
 - [onlyoffice.docspace.api.sdk.models.XlsxReportResponseWrapper](docs/XlsxReportResponseWrapper.md)

</details>

## Author

support@onlyoffice.com
