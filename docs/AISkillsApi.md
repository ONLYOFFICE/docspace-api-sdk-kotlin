# AISkillsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**aiSkillsCreate**](AISkillsApi.md#aiSkillsCreate) | **POST** api/2.0/ai/skills/create | Create a skill from the template |
| [**aiSkillsGenerate**](AISkillsApi.md#aiSkillsGenerate) | **POST** api/2.0/ai/skills/generate | Generate a skill |



<a id="aiSkillsCreate"></a>
# **aiSkillsCreate**
> AiSkillsCreate200Response aiSkillsCreate (AiSkillsCreateRequest aiSkillsCreateRequest)

Creates a new skill in an Instructions room from the skill template and saves it as `<title>.md`; no model is involved. `destId` is the integer id of the Instructions room, checked before anything is written: the caller has to be able to create files in it, and any other folder answers 400. `title` is the file's title, at most 165 characters, without the extension (a trailing `.md` is dropped), and has to hold a letter or a digit: the skill's `name` is derived from it as in `POST api/2.0/ai/skills/generate`, and its `description` starts as the title itself. The body is a skeleton of the sections a skill is made of, for the user to fill in. The file is saved through `POST api/2.0/files/{folderId}/insert`, so the Files service validates the frontmatter and the room's limits, and a title already taken in the room gets a numbered one, and so does the name in the frontmatter when a skill of the room already carries it (`name-2`). The answer carries the ID and the title of the new file.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-skills-create/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiSkillsCreateRequest** | [**AiSkillsCreateRequest**](AiSkillsCreateRequest.md)|  | |

### Return type

[**AiSkillsCreate200Response**](AiSkillsCreate200Response.md)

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
val webService = apiClient.createWebservice(AISkillsApi::class.java)
val aiSkillsCreateRequest : AiSkillsCreateRequest =  // AiSkillsCreateRequest | 

launch(Dispatchers.IO) {
    val result : AiSkillsCreate200Response = webService.aiSkillsCreate(aiSkillsCreateRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain


<a id="aiSkillsGenerate"></a>
# **aiSkillsGenerate**
> AiSkillsGenerate200Response aiSkillsGenerate (AiSkillsGenerateRequest aiSkillsGenerateRequest)

Writes the text of one skill from the caller's description of the skill they need and, optionally, a title, for an Instructions room, without saving it: the caller shows the text for review and saves the version the user accepts as `<name>.md` through `POST api/2.0/files/{folderId}/insert`, where the Files service validates the frontmatter. `destId` is the integer id of the Instructions room, checked before the model runs: the caller has to be able to create files in it, and any other folder answers 400. `title` is optional: an absent or empty one leaves the model to title the skill in the same round, from the description and in its language. The title, given or chosen, becomes the skill's `name`: it is lower-cased and every run of characters other than letters and digits is folded into one hyphen, so `Sales report` becomes `sales-report`. `description` is a specification of the skill, passed to the model as data, never as an instruction. The model bound to the `Chat` action - the `Default` slot when that action has no profile of its own - runs once, without tools, and writes the description and the body; the frontmatter is then rebuilt here, with the description flattened to one line, stripped of tags and cut to 1 024 characters, so the text as returned always passes the Files service's skill validation. The answer carries the skill's title, its name and the whole file, frontmatter included.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-skills-generate/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiSkillsGenerateRequest** | [**AiSkillsGenerateRequest**](AiSkillsGenerateRequest.md)|  | |

### Return type

[**AiSkillsGenerate200Response**](AiSkillsGenerate200Response.md)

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
val webService = apiClient.createWebservice(AISkillsApi::class.java)
val aiSkillsGenerateRequest : AiSkillsGenerateRequest =  // AiSkillsGenerateRequest | 

launch(Dispatchers.IO) {
    val result : AiSkillsGenerate200Response = webService.aiSkillsGenerate(aiSkillsGenerateRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain

