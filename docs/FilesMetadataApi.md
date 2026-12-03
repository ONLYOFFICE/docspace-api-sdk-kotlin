# MetadataApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**assignFileTemplates**](FilesMetadataApi.md#assignFileTemplates) | **PUT** api/2.0/files/metadata/file/{fileId}/templates | Assign templates to a file |
| [**assignFolderTemplates**](FilesMetadataApi.md#assignFolderTemplates) | **PUT** api/2.0/files/metadata/folder/{folderId}/templates | Assign templates to a folder |
| [**createField**](FilesMetadataApi.md#createField) | **POST** api/2.0/files/metadata/templates/{templateId}/fields | Add a metadata field |
| [**createTemplate**](FilesMetadataApi.md#createTemplate) | **POST** api/2.0/files/metadata/templates | Create a metadata template |
| [**deleteField**](FilesMetadataApi.md#deleteField) | **DELETE** api/2.0/files/metadata/templates/{templateId}/fields/{fieldId} | Delete a metadata field |
| [**deleteTemplate**](FilesMetadataApi.md#deleteTemplate) | **DELETE** api/2.0/files/metadata/templates/{templateId} | Delete a metadata template |
| [**getCascadeProgress**](FilesMetadataApi.md#getCascadeProgress) | **GET** api/2.0/files/metadata/folder/{folderId}/templates/progress | Get cascade progress |
| [**getFileMetadata**](FilesMetadataApi.md#getFileMetadata) | **GET** api/2.0/files/metadata/file/{fileId} | Get file metadata |
| [**getFolderMetadata**](FilesMetadataApi.md#getFolderMetadata) | **GET** api/2.0/files/metadata/folder/{folderId} | Get folder metadata |
| [**getTemplate**](FilesMetadataApi.md#getTemplate) | **GET** api/2.0/files/metadata/templates/{templateId} | Get a metadata template |
| [**getTemplates**](FilesMetadataApi.md#getTemplates) | **GET** api/2.0/files/metadata/templates | Get metadata templates |
| [**setFileCustomFields**](FilesMetadataApi.md#setFileCustomFields) | **PUT** api/2.0/files/metadata/file/{fileId}/customfields | Set file custom fields |
| [**setFileValues**](FilesMetadataApi.md#setFileValues) | **PUT** api/2.0/files/metadata/file/{fileId}/values | Set file metadata values |
| [**setFolderCustomFields**](FilesMetadataApi.md#setFolderCustomFields) | **PUT** api/2.0/files/metadata/folder/{folderId}/customfields | Set folder custom fields |
| [**setFolderValues**](FilesMetadataApi.md#setFolderValues) | **PUT** api/2.0/files/metadata/folder/{folderId}/values | Set folder metadata values |
| [**unassignFileTemplate**](FilesMetadataApi.md#unassignFileTemplate) | **DELETE** api/2.0/files/metadata/file/{fileId}/templates/{templateId} | Unassign a template from a file |
| [**unassignFolderTemplate**](FilesMetadataApi.md#unassignFolderTemplate) | **DELETE** api/2.0/files/metadata/folder/{folderId}/templates/{templateId} | Unassign a template from a folder |
| [**updateField**](FilesMetadataApi.md#updateField) | **PUT** api/2.0/files/metadata/templates/{templateId}/fields/{fieldId} | Update a metadata field |
| [**updateFolderTemplate**](FilesMetadataApi.md#updateFolderTemplate) | **PUT** api/2.0/files/metadata/folder/{folderId}/templates/{templateId} | Update a template assignment on a folder |
| [**updateTemplate**](FilesMetadataApi.md#updateTemplate) | **PUT** api/2.0/files/metadata/templates/{templateId} | Update a metadata template |



<a id="assignFileTemplates"></a>
# **assignFileTemplates**
> void assignFileTemplates (kotlin.Int fileId, AssignMetadataTemplates assignMetadataTemplates)

Assigns metadata templates to a file. After this call, fill their fields with  `PUT api/2.0/files/metadata/file/{fileId}/values`. Requires editing access to the file. Other callers get 403. The  call changes data but writes no values. You can repeat it with the same body. The call skips templates that the  file already has, and an empty list changes nothing. If the file or any template does not exist, the call returns  404 and assigns nothing. The call returns 400 if the body has no `templateIds`. To remove a template, use  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/assign-file-templates/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file ID. | |
| **assignMetadataTemplates** | [**AssignMetadataTemplates**](AssignMetadataTemplates.md)| The parameters for assigning templates. | |

### Return type

null (empty response body)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val fileId : kotlin.Int = 1 // kotlin.Int | The file ID.
val assignMetadataTemplates : AssignMetadataTemplates =  // AssignMetadataTemplates | The parameters for assigning templates.

launch(Dispatchers.IO) {
    webService.assignFileTemplates(fileId, assignMetadataTemplates)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="assignFolderTemplates"></a>
# **assignFolderTemplates**
> MetadataOperationWrapper assignFolderTemplates (kotlin.Int folderId, AssignMetadataTemplates assignMetadataTemplates)

Assigns metadata templates to a folder or a room. With `cascade` true, it also passes them down to the content.  Requires the right to create content in the folder, or a room manager for a room itself. Other callers  get 403. The root folders of sections also return 403. The call changes data but writes no values.  With `cascade` false, the assignment ends in the request. The response is then a completed operation without an  ID. With `cascade` true, the call also queues a pass over all folders and files below. The pass assigns the  templates and copies the values of the folder. The response is that pass with the `templateIds` it passes down.  Repeat `GET api/2.0/files/metadata/folder/{folderId}/templates/progress` until `isCompleted` is true. A failed  pass reports its `error` there. The `conflictResolveType` value `Skip` keeps an existing value below, and  `Overwrite` replaces it with the folder value. A folder below that cascades the same template keeps its own values for its  content. A template that already cascades keeps cascading. To turn a cascade off, use  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. You can repeat the call. With `cascade`  true, each call queues a new pass. It runs after the earlier passes in the same room or section. If a pass with  the same templates and `conflictResolveType` has not started yet, the call returns it instead. An empty list  changes nothing. If the folder or any template does not exist, the call returns 404. The call returns 400 if the  body has no `templateIds`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/assign-folder-templates/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder ID. | |
| **assignMetadataTemplates** | [**AssignMetadataTemplates**](AssignMetadataTemplates.md)| The parameters for assigning templates. | |

### Return type

[**MetadataOperationWrapper**](MetadataOperationWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder ID.
val assignMetadataTemplates : AssignMetadataTemplates =  // AssignMetadataTemplates | The parameters for assigning templates.

launch(Dispatchers.IO) {
    val result : MetadataOperationWrapper = webService.assignFolderTemplates(folderId, assignMetadataTemplates)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createField"></a>
# **createField**
> MetadataFieldWrapper createField (kotlin.Int templateId, MetadataFieldRequest metadataFieldRequest)

Adds a field to a metadata template. Requires a DocSpace admin. Other callers get 403. The call changes data. A  repeated call returns 400, since the field name is then taken. A field without `order` goes after the last field  of the template. Entries with the template get the field without a value. The response is the created field with  the generated option IDs. If no template has this ID, the call returns 404. The call returns 400 if the name is  empty, over 255 characters, or taken in any case. It also returns 400 for an unknown type or wrong options. A  choice field needs at least one option, and its options must be unique. Other field types take no options.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-field/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **templateId** | **kotlin.Int**| The template ID. | |
| **metadataFieldRequest** | [**MetadataFieldRequest**](MetadataFieldRequest.md)| The parameters of the field. | |

### Return type

[**MetadataFieldWrapper**](MetadataFieldWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val templateId : kotlin.Int = 1 // kotlin.Int | The template ID.
val metadataFieldRequest : MetadataFieldRequest =  // MetadataFieldRequest | The parameters of the field.

launch(Dispatchers.IO) {
    val result : MetadataFieldWrapper = webService.createField(templateId, metadataFieldRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="createTemplate"></a>
# **createTemplate**
> MetadataTemplateWrapper createTemplate (CreateMetadataTemplateRequestDto createMetadataTemplateRequestDto)

Creates a metadata template of the portal together with its fields. Requires a DocSpace admin. Other callers  get 403. The call changes data. A repeated call returns 400, since the name is then taken. A field without `order` goes  after the fields with one, in the order of the request. The response is the created template with the generated  option IDs. The values of `PUT api/2.0/files/metadata/file/{fileId}/values` refer to these IDs. To add fields  later, use `POST api/2.0/files/metadata/templates/{templateId}/fields`. The call compares names regardless of case.  It returns 400 if `fields` is empty, or the name is empty, `System`, or taken. It also returns 400 for a name  over 255 characters, repeated field names, an unknown field type, or wrong options. A choice field needs at least  one option, and its options must be unique. Other field types take no options. If any field is invalid, the call  creates nothing.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-template/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createMetadataTemplateRequestDto** | [**CreateMetadataTemplateRequestDto**](CreateMetadataTemplateRequestDto.md)|  | [optional] |

### Return type

[**MetadataTemplateWrapper**](MetadataTemplateWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val createMetadataTemplateRequestDto : CreateMetadataTemplateRequestDto =  // CreateMetadataTemplateRequestDto | 

launch(Dispatchers.IO) {
    val result : MetadataTemplateWrapper = webService.createTemplate(createMetadataTemplateRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteField"></a>
# **deleteField**
> void deleteField (kotlin.Int templateId, kotlin.Int fieldId)

Deletes a metadata field with its values on all files, folders, and rooms. Requires a DocSpace admin. Other callers  get 403. The deletion cannot be undone. The template and its other fields stay. A template always keeps at least  one field. If this is the last field, the call returns 400 and deletes nothing. To delete the whole template, use  `DELETE api/2.0/files/metadata/templates/{templateId}`. If the template has no field with this ID, the call  returns 404. So a repeated call also returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-field/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **templateId** | **kotlin.Int**| The template ID. | |
| **fieldId** | **kotlin.Int**| The field ID. | |

### Return type

null (empty response body)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val templateId : kotlin.Int = 1 // kotlin.Int | The template ID.
val fieldId : kotlin.Int = 1 // kotlin.Int | The field ID.

launch(Dispatchers.IO) {
    webService.deleteField(templateId, fieldId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="deleteTemplate"></a>
# **deleteTemplate**
> void deleteTemplate (kotlin.Int templateId)

Deletes a metadata template with its fields, assignments, and the values of its fields on all files, folders,  and rooms. Requires a DocSpace admin. Other callers get 403. The deletion cannot be undone, and the call asks for  no confirmation. All entries lose the template immediately. The call returns 404 for an unknown ID, so a repeated  call also returns 404. To remove the template from one entry only, use  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}` or  `DELETE api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-template/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **templateId** | **kotlin.Int**| The template ID. | |

### Return type

null (empty response body)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val templateId : kotlin.Int = 1 // kotlin.Int | The template ID.

launch(Dispatchers.IO) {
    webService.deleteTemplate(templateId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getCascadeProgress"></a>
# **getCascadeProgress**
> MetadataOperationWrapper getCascadeProgress (kotlin.Int folderId)

Returns the running cascade pass of a folder, or the most recent one if none is running. A pass starts with  `PUT api/2.0/files/metadata/folder/{folderId}/templates` or  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. Requires read access to the folder. Other  callers get 403. The call is read-only. This is the call to poll. Repeat it until `isCompleted` is true. The  `templateIds` field names the templates of the pass. The `progress` field is the share of the subtree done. A  failed pass has an `error`. A completed pass without an error has written all its templates and values. If the  folder has no pass to report, the response is a completed operation with empty `templateIds`. If no folder or room  has this ID, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-cascade-progress/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

### Return type

[**MetadataOperationWrapper**](MetadataOperationWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : MetadataOperationWrapper = webService.getCascadeProgress(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFileMetadata"></a>
# **getFileMetadata**
> EntryMetadataWrapper getFileMetadata (kotlin.Int fileId)

Returns the metadata templates of a file with their fields and values, and the custom text fields of the file. A  template can be assigned directly or inherited from a cascading folder above. The response does not tell these  apart. Requires read access to the file. Other callers get 403. An anonymous caller can use an external link to  the file or to a folder above it. Pass the link key in the `Request-Token` header or the `share` query parameter.  Without a session or a link key, the call returns 401. The call is read-only. A field without a value on the file  has no `value`. For a file, `cascade` is always false, and `conflictResolveType` is absent. The custom fields are  name and value pairs outside any template. A file without metadata returns empty lists. The `hasMetadataFields`  flag is true if a visible template has a field or the file has a custom field. After a write,  `PUT api/2.0/files/metadata/file/{fileId}/values` returns the same object. If no file has this ID, the call  returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-metadata/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. | |

### Return type

[**EntryMetadataWrapper**](EntryMetadataWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val fileId : kotlin.Int = 10 // kotlin.Int | The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.

launch(Dispatchers.IO) {
    val result : EntryMetadataWrapper = webService.getFileMetadata(fileId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getFolderMetadata"></a>
# **getFolderMetadata**
> EntryMetadataWrapper getFolderMetadata (kotlin.Int folderId)

Returns the metadata templates of a folder or a room with their fields and values, and its custom text fields. A  template can be assigned directly or inherited from a cascading folder above. Requires read access to the folder.  Other callers get 403. An anonymous caller can use an external link to the folder or to a folder above it. Pass  the link key in the `Request-Token` header or the `share` query parameter. Without a session or a link key, the  call returns 401. The call is read-only. A field without a value on the folder has no `value`. A template has  `cascade` true if this folder passes it down to its content. Then `conflictResolveType` gives the rule for  existing values. Otherwise, `conflictResolveType` is absent. The custom fields are name and value pairs outside any  template. A folder without metadata returns empty lists. The `hasMetadataFields` flag is true if a visible  template has a field or the folder has a custom field. To turn a cascade on or off, use  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. If no folder or room has this ID, the call  returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-metadata/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. | |

### Return type

[**EntryMetadataWrapper**](EntryMetadataWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.

launch(Dispatchers.IO) {
    val result : EntryMetadataWrapper = webService.getFolderMetadata(folderId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getTemplate"></a>
# **getTemplate**
> MetadataTemplateWrapper getTemplate (kotlin.Int templateId)

Returns one metadata template with its fields and the options of its choice fields. The fields come in display  order. Any signed-in user can call it. The call is read-only. Use it to get the names and fields of the IDs  in `assignedMetadataTemplates` of a file or a folder. If no template has this ID, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-template/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **templateId** | **kotlin.Int**| The template ID. | |

### Return type

[**MetadataTemplateWrapper**](MetadataTemplateWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val templateId : kotlin.Int = 1 // kotlin.Int | The template ID.

launch(Dispatchers.IO) {
    val result : MetadataTemplateWrapper = webService.getTemplate(templateId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getTemplates"></a>
# **getTemplates**
> MetadataTemplateArrayWrapper getTemplates (kotlin.Boolean visible)

Returns the metadata templates of the portal with their fields. A template is a set of fields that describes a file,  a folder, or a room. Any signed-in user can call it. The call is read-only. Every caller gets the same list. The  templates come in the order of their creation. Their fields come in display order, with the options of choice  fields. Without `visible`, the call returns both shown and hidden templates. The author and the last editor of a  template come as user objects. An empty list means the portal has no templates. The custom text fields of entries  are not templates, and the call does not return them. To read them, use `GET api/2.0/files/metadata/file/{fileId}`  or `GET api/2.0/files/metadata/folder/{folderId}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-templates/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **visible** | **kotlin.Boolean**| Filters the templates by their visibility. | [optional] |

### Return type

[**MetadataTemplateArrayWrapper**](MetadataTemplateArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val visible : kotlin.Boolean = true // kotlin.Boolean | Filters the templates by their visibility.

launch(Dispatchers.IO) {
    val result : MetadataTemplateArrayWrapper = webService.getTemplates(visible)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="setFileCustomFields"></a>
# **setFileCustomFields**
> CustomFieldValueArrayWrapper setFileCustomFields (kotlin.Int fileId, SetCustomFields setCustomFields)

Sets the custom text fields of a file. These are name and value pairs that need no template. Requires editing  access to the file. Other callers get 403. The call changes data, and you can repeat it with the same body. The  call matches names regardless of case. A listed name gets the value, and a null or empty value removes the field.  The call leaves the names that are not listed unchanged. A new name creates the field for the whole portal. When no  entry has a value for a name, the portal deletes that field. The text search and the `metadataFilters` of listings  find the values. The response is the custom fields of the file after the write. The call returns 400 for an empty  list, or a blank or repeated name. It also returns 400 for a name over 255 characters or a value over 8000. It  also returns 400 if the file would have more than 50 custom fields. If no file has this ID, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-custom-fields/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file ID. | |
| **setCustomFields** | [**SetCustomFields**](SetCustomFields.md)| The custom fields to set. | |

### Return type

[**CustomFieldValueArrayWrapper**](CustomFieldValueArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val fileId : kotlin.Int = 1 // kotlin.Int | The file ID.
val setCustomFields : SetCustomFields =  // SetCustomFields | The custom fields to set.

launch(Dispatchers.IO) {
    val result : CustomFieldValueArrayWrapper = webService.setFileCustomFields(fileId, setCustomFields)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFileValues"></a>
# **setFileValues**
> EntryMetadataWrapper setFileValues (kotlin.Int fileId, SetMetadataValues setMetadataValues)

Writes the values of metadata fields on a file. Requires editing access to the file. Other callers get 403. An  anonymous caller can use an external link that grants editing. Pass the link key in the `Request-Token` header or  the `share` query parameter. A link for viewing, commenting, reviewing, or form filling gets 403. Without a session  or a link key, the call returns 401. The call changes data, and you can repeat it with the same body. Each field  must belong to a template of the file, assigned with `PUT api/2.0/files/metadata/file/{fileId}/templates` or  inherited. Fill only the member for the field type: `stringValue`, `numberValue`, `dateValue`, or `optionIds`. A  text value has at most 8000 characters. A single-choice field takes one option. An empty value clears the field.  The metadata filters of listings find the new values immediately. To set the custom text fields, use  `PUT api/2.0/files/metadata/file/{fileId}/customFields`. The response is the whole metadata of the file, as  `GET api/2.0/files/metadata/file/{fileId}` returns it. The call returns 400 if a value does not fit the field type  or limits. It also returns 400 for a field listed twice, a custom field, or a field of another template. If any  value is invalid, the call writes nothing. If the file or a field does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-values/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file ID. | |
| **setMetadataValues** | [**SetMetadataValues**](SetMetadataValues.md)| The parameters for setting values. | |

### Return type

[**EntryMetadataWrapper**](EntryMetadataWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val fileId : kotlin.Int = 1 // kotlin.Int | The file ID.
val setMetadataValues : SetMetadataValues =  // SetMetadataValues | The parameters for setting values.

launch(Dispatchers.IO) {
    val result : EntryMetadataWrapper = webService.setFileValues(fileId, setMetadataValues)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFolderCustomFields"></a>
# **setFolderCustomFields**
> CustomFieldValueArrayWrapper setFolderCustomFields (kotlin.Int folderId, SetCustomFields setCustomFields)

Sets the custom text fields of a folder or a room. These are name and value pairs that need no template. Requires  the right to create content in the folder, or a room manager for a room itself. Other callers  get 403. The root folders of sections also return 403. The call changes data, and you can repeat it with the same  body. The call matches names regardless of case. A listed name gets the value, and a null or empty value removes  the field. The call leaves the names that are not listed unchanged. A new name creates the field for the whole  portal. When no entry has a value for a name, the portal deletes that field. The custom fields never cascade to the  content of the folder. The response is the custom fields of the folder after the write. The call returns 400 for  an empty list, or a blank or repeated name. It also returns 400 for a name over 255 characters or a value  over 8000. It also returns 400 if the folder would have more than 50 custom fields. If no folder or room has this ID,  the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-custom-fields/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder ID. | |
| **setCustomFields** | [**SetCustomFields**](SetCustomFields.md)| The custom fields to set. | |

### Return type

[**CustomFieldValueArrayWrapper**](CustomFieldValueArrayWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder ID.
val setCustomFields : SetCustomFields =  // SetCustomFields | The custom fields to set.

launch(Dispatchers.IO) {
    val result : CustomFieldValueArrayWrapper = webService.setFolderCustomFields(folderId, setCustomFields)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setFolderValues"></a>
# **setFolderValues**
> EntryMetadataWrapper setFolderValues (kotlin.Int folderId, SetMetadataValues setMetadataValues)

Writes the values of metadata fields on a folder or a room. Requires the right to create content in the folder,  or a room manager for a room itself. Other callers get 403. The root folders of sections also  return 403. The call changes data, and you can repeat it with the same body. Each field must belong to a template  of the folder, assigned with `PUT api/2.0/files/metadata/folder/{folderId}/templates` or inherited. Fill only the  member for the field type: `stringValue`, `numberValue`, `dateValue`, or `optionIds`. A text value has at most  8000 characters. A single-choice field takes one option. An empty value clears the field. The call writes on the  folder only. To pass the new values down, run the cascade again with `Overwrite`. To set the custom text fields,  use `PUT api/2.0/files/metadata/folder/{folderId}/customFields`. The response is the whole metadata of the folder.  The call returns 400 if a value does not fit the field type or limits. It also returns 400 for a field listed  twice, a custom field, or a field of another template. If any value is invalid, the call writes nothing. If the  folder or a field does not exist, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-values/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder ID. | |
| **setMetadataValues** | [**SetMetadataValues**](SetMetadataValues.md)| The parameters for setting values. | |

### Return type

[**EntryMetadataWrapper**](EntryMetadataWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder ID.
val setMetadataValues : SetMetadataValues =  // SetMetadataValues | The parameters for setting values.

launch(Dispatchers.IO) {
    val result : EntryMetadataWrapper = webService.setFolderValues(folderId, setMetadataValues)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="unassignFileTemplate"></a>
# **unassignFileTemplate**
> void unassignFileTemplate (kotlin.Int fileId, kotlin.Int templateId)

Removes a metadata template from a file, together with the values of its fields. Requires editing access to the  file. Other callers get 403. The deletion of the values cannot be undone. The template stays on the portal and on other  entries. The call also removes a template inherited from a cascading folder. A later cascade from that folder  assigns it again. A repeated call changes nothing. If the file or the template does not exist, the call  returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/unassign-file-template/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fileId** | **kotlin.Int**| The file ID. | |
| **templateId** | **kotlin.Int**| The template ID. | |

### Return type

null (empty response body)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val fileId : kotlin.Int = 1 // kotlin.Int | The file ID.
val templateId : kotlin.Int = 1 // kotlin.Int | The template ID.

launch(Dispatchers.IO) {
    webService.unassignFileTemplate(fileId, templateId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="unassignFolderTemplate"></a>
# **unassignFolderTemplate**
> void unassignFolderTemplate (kotlin.Int folderId, kotlin.Int templateId)

Removes a metadata template from a folder or a room, together with the values of its fields. Requires the right to  create content in the folder, or a room manager for a room itself. Other callers get 403. The root folders  of sections also return 403. The deletion of the values cannot be undone. If this folder cascaded the  template, the cascade stops here. A running pass also stops for this template. The folders and files below keep  the template and their values as direct assignments. To remove it from them, call this operation or  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}` on each entry. To stop the cascade but keep  the template and values on the folder, use `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`.  Set `cascade` to false there. A repeated call changes nothing. If the folder or the template does not exist, the  call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/unassign-folder-template/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder ID. | |
| **templateId** | **kotlin.Int**| The template ID. | |

### Return type

null (empty response body)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder ID.
val templateId : kotlin.Int = 1 // kotlin.Int | The template ID.

launch(Dispatchers.IO) {
    webService.unassignFolderTemplate(folderId, templateId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="updateField"></a>
# **updateField**
> MetadataFieldWrapper updateField (kotlin.Int templateId, kotlin.Int fieldId, UpdateMetadataFieldRequest updateMetadataFieldRequest)

Changes the name, the type, the options, or the display order of a metadata field. Requires a DocSpace admin.  Other callers get 403. The call changes data. A property left out keeps its value. The `options` list replaces  all options of the field. Send a new option without an ID. The response gives it a new ID. So a repeat replaces  the options of the first call with new options and new IDs. If an entry has selected one of them by then, the  repeat returns 400. To repeat safely, send the options with the IDs from the response. The values already written  stay as they are. The call returns 400 if another field of the template has the new name in any case. It also  returns 400 if you change the type of a field with values. It also returns 400 if you remove an option that an  entry has selected, or if the field is invalid. If the template has no field with this ID, the call returns 404.  A field of another template also returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-field/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **templateId** | **kotlin.Int**| The template ID. | |
| **fieldId** | **kotlin.Int**| The field ID. | |
| **updateMetadataFieldRequest** | [**UpdateMetadataFieldRequest**](UpdateMetadataFieldRequest.md)| The parameters of the field update. | |

### Return type

[**MetadataFieldWrapper**](MetadataFieldWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val templateId : kotlin.Int = 1 // kotlin.Int | The template ID.
val fieldId : kotlin.Int = 1 // kotlin.Int | The field ID.
val updateMetadataFieldRequest : UpdateMetadataFieldRequest =  // UpdateMetadataFieldRequest | The parameters of the field update.

launch(Dispatchers.IO) {
    val result : MetadataFieldWrapper = webService.updateField(templateId, fieldId, updateMetadataFieldRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateFolderTemplate"></a>
# **updateFolderTemplate**
> MetadataOperationWrapper updateFolderTemplate (kotlin.Int folderId, kotlin.Int templateId, UpdateFolderMetadataTemplateRequest updateFolderMetadataTemplateRequest)

Turns the cascade of a metadata template on a folder or a room on or off. The template stays on the folder. First,  assign the template with `PUT api/2.0/files/metadata/folder/{folderId}/templates`, or inherit it from a folder  above. Requires the right to create content in the folder, or a room manager for a room itself. Other  callers get 403. The root folders of sections also return 403. The call changes data. With `cascade` true, the  template cascades with the given `conflictResolveType`. An inherited assignment becomes the folder's own. The call  queues a pass, even if the cascade was already on. The response is that pass. Repeat  `GET api/2.0/files/metadata/folder/{folderId}/templates/progress` until `isCompleted` is true. With `cascade`  false or left out, the call turns the cascade off. The folder then keeps the template and its values. The entries  below keep them as their own assignments. New entries no longer inherit the template from this folder. A running  pass stops at its next batch. The response is then a completed operation without an ID, and the call ignores  `conflictResolveType`. You can repeat the call. With `cascade` true, each call queues a new pass. It runs after  the earlier passes in the same room or section. If a pass of this template with the same `conflictResolveType`  has not started yet, the call returns it instead. The call returns 404 if the folder or template does not exist,  or the template is not on the folder. If the body cannot be read, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-folder-template/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **folderId** | **kotlin.Int**| The folder ID. | |
| **templateId** | **kotlin.Int**| The ID of a template the folder already carries. | |
| **updateFolderMetadataTemplateRequest** | [**UpdateFolderMetadataTemplateRequest**](UpdateFolderMetadataTemplateRequest.md)| The new state of the assignment. | |

### Return type

[**MetadataOperationWrapper**](MetadataOperationWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val folderId : kotlin.Int = 1 // kotlin.Int | The folder ID.
val templateId : kotlin.Int = 1 // kotlin.Int | The ID of a template the folder already carries.
val updateFolderMetadataTemplateRequest : UpdateFolderMetadataTemplateRequest =  // UpdateFolderMetadataTemplateRequest | The new state of the assignment.

launch(Dispatchers.IO) {
    val result : MetadataOperationWrapper = webService.updateFolderTemplate(folderId, templateId, updateFolderMetadataTemplateRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateTemplate"></a>
# **updateTemplate**
> MetadataTemplateWrapper updateTemplate (kotlin.Int templateId, UpdateMetadataTemplate updateMetadataTemplate)

Renames a metadata template or changes whether it is shown in the pickers. Requires a DocSpace admin. Other  callers get 403. The call changes data, and you can repeat it with the same body. A property left out keeps its  value. This call does not change the fields. To change a field, use  `PUT api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}`. With `visible` false, the template keeps its  assignments and values. Its fields leave the pickers, the filling, and the default text search. An entry with the  template then has `hasMetadataFields` false if no other visible template or custom field gives it fields. With  `visible` true, the call reverses this. The response is the whole template with its fields. If no template has  this ID, the call returns 404. The call returns 400 if another template has the new name in any case. It also  returns 400 for a name over 255 characters.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-template/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **templateId** | **kotlin.Int**| The template ID. | |
| **updateMetadataTemplate** | [**UpdateMetadataTemplate**](UpdateMetadataTemplate.md)| The parameters for updating the template. | |

### Return type

[**MetadataTemplateWrapper**](MetadataTemplateWrapper.md)

### Authorization


Configure Basic:
    ApiClient().setCredentials("USERNAME", "PASSWORD")
Configure Bearer:
    ApiClient().setBearerToken("TOKEN")

### Example
```kotlin
// Import classes:
//import onlyoffice.docspace.api.sdk.*
//import onlyoffice.docspace.api.sdk.infrastructure.*
//import onlyoffice.docspace.api.sdk.models.*

val apiClient = ApiClient()
apiClient.setCredentials("USERNAME", "PASSWORD")
apiClient.setBearerToken("TOKEN")
val webService = apiClient.createWebservice(MetadataApi::class.java)
val templateId : kotlin.Int = 1 // kotlin.Int | The template ID.
val updateMetadataTemplate : UpdateMetadataTemplate =  // UpdateMetadataTemplate | The parameters for updating the template.

launch(Dispatchers.IO) {
    val result : MetadataTemplateWrapper = webService.updateTemplate(templateId, updateMetadataTemplate)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

