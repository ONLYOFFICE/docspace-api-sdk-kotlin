 /*
 * (c) Copyright Ascensio System SIA 2026
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package onlyoffice.docspace.api.sdk.apis.Files

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.AssignMetadataTemplates
import onlyoffice.docspace.api.sdk.models.CreateMetadataTemplateRequestDto
import onlyoffice.docspace.api.sdk.models.CustomFieldValueArrayWrapper
import onlyoffice.docspace.api.sdk.models.EntryMetadataWrapper
import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.MetadataFieldRequest
import onlyoffice.docspace.api.sdk.models.MetadataFieldWrapper
import onlyoffice.docspace.api.sdk.models.MetadataOperationWrapper
import onlyoffice.docspace.api.sdk.models.MetadataTemplateArrayWrapper
import onlyoffice.docspace.api.sdk.models.MetadataTemplateWrapper
import onlyoffice.docspace.api.sdk.models.SetCustomFields
import onlyoffice.docspace.api.sdk.models.SetMetadataValues
import onlyoffice.docspace.api.sdk.models.UpdateFolderMetadataTemplateRequest
import onlyoffice.docspace.api.sdk.models.UpdateMetadataFieldRequest
import onlyoffice.docspace.api.sdk.models.UpdateMetadataTemplate

interface MetadataApi {
    /**
     * PUT api/2.0/files/metadata/file/{fileId}/templates
     * Assign templates to a file
     * Assigns metadata templates to a file. After this call, fill their fields with  `PUT api/2.0/files/metadata/file/{fileId}/values`. Requires editing access to the file. Other callers get 403. The  call changes data but writes no values. You can repeat it with the same body. The call skips templates that the  file already has, and an empty list changes nothing. If the file or any template does not exist, the call returns  404 and assigns nothing. The call returns 400 if the body has no `templateIds`. To remove a template, use  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}`.
     * Responses:
     *  - 200: The templates are assigned to the file, the ones it already carried are skipped; the response carries no content
     *  - 400: The request body cannot be read or has no `templateIds`
     *  - 403: The caller cannot edit the file
     *  - 404: The file or one of the templates does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for assignFileTemplates Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/assign-file-templates/
     *
     *
     * @param fileId The file ID.
     * @param assignMetadataTemplates The parameters for assigning templates.
     * @return [Unit]
     */
    @PUT("api/2.0/files/metadata/file/{fileId}/templates")
    suspend fun assignFileTemplates(@Path("fileId") fileId: kotlin.Int, @Body assignMetadataTemplates: AssignMetadataTemplates): Response<Unit>

    /**
     * PUT api/2.0/files/metadata/folder/{folderId}/templates
     * Assign templates to a folder
     * Assigns metadata templates to a folder or a room. With `cascade` true, it also passes them down to the content.  Requires the right to create content in the folder, or a room manager for a room itself. Other callers  get 403. The root folders of sections also return 403. The call changes data but writes no values.  With `cascade` false, the assignment ends in the request. The response is then a completed operation without an  ID. With `cascade` true, the call also queues a pass over all folders and files below. The pass assigns the  templates and copies the values of the folder. The response is that pass with the `templateIds` it passes down.  Repeat `GET api/2.0/files/metadata/folder/{folderId}/templates/progress` until `isCompleted` is true. A failed  pass reports its `error` there. The `conflictResolveType` value `Skip` keeps an existing value below, and  `Overwrite` replaces it with the folder value. A folder below that cascades the same template keeps its own values for its  content. A template that already cascades keeps cascading. To turn a cascade off, use  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. You can repeat the call. With `cascade`  true, each call queues a new pass. It runs after the earlier passes in the same room or section. If a pass with  the same templates and `conflictResolveType` has not started yet, the call returns it instead. An empty list  changes nothing. If the folder or any template does not exist, the call returns 404. The call returns 400 if the  body has no `templateIds`.
     * Responses:
     *  - 200: Cascade operation status; a completed operation without an ID when no cascade is requested
     *  - 400: The request body cannot be read or has no `templateIds`
     *  - 403: The caller cannot create in the folder, or is not the manager of the room
     *  - 404: The folder or one of the templates does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for assignFolderTemplates Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/assign-folder-templates/
     *
     *
     * @param folderId The folder ID.
     * @param assignMetadataTemplates The parameters for assigning templates.
     * @return [MetadataOperationWrapper]
     */
    @PUT("api/2.0/files/metadata/folder/{folderId}/templates")
    suspend fun assignFolderTemplates(@Path("folderId") folderId: kotlin.Int, @Body assignMetadataTemplates: AssignMetadataTemplates): Response<MetadataOperationWrapper>

    /**
     * POST api/2.0/files/metadata/templates/{templateId}/fields
     * Add a metadata field
     * Adds a field to a metadata template. Requires a DocSpace admin. Other callers get 403. The call changes data. A  repeated call returns 400, since the field name is then taken. A field without `order` goes after the last field  of the template. Entries with the template get the field without a value. The response is the created field with  the generated option IDs. If no template has this ID, the call returns 404. The call returns 400 if the name is  empty, over 255 characters, or taken in any case. It also returns 400 for an unknown type or wrong options. A  choice field needs at least one option, and its options must be unique. Other field types take no options.
     * Responses:
     *  - 200: The created field with the generated identifiers of its options
     *  - 400: Invalid field: an empty, repeated or too long name, an unknown type, options on a non-choice field or a choice field without options
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: No metadata template with this identifier exists on the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createField Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-field/
     *
     *
     * @param templateId The template ID.
     * @param metadataFieldRequest The parameters of the field.
     * @return [MetadataFieldWrapper]
     */
    @POST("api/2.0/files/metadata/templates/{templateId}/fields")
    suspend fun createField(@Path("templateId") templateId: kotlin.Int, @Body metadataFieldRequest: MetadataFieldRequest): Response<MetadataFieldWrapper>

    /**
     * POST api/2.0/files/metadata/templates
     * Create a metadata template
     * Creates a metadata template of the portal together with its fields. Requires a DocSpace admin. Other callers  get 403. The call changes data. A repeated call returns 400, since the name is then taken. A field without `order` goes  after the fields with one, in the order of the request. The response is the created template with the generated  option IDs. The values of `PUT api/2.0/files/metadata/file/{fileId}/values` refer to these IDs. To add fields  later, use `POST api/2.0/files/metadata/templates/{templateId}/fields`. The call compares names regardless of case.  It returns 400 if `fields` is empty, or the name is empty, `System`, or taken. It also returns 400 for a name  over 255 characters, repeated field names, an unknown field type, or wrong options. A choice field needs at least  one option, and its options must be unique. Other field types take no options. If any field is invalid, the call  creates nothing.
     * Responses:
     *  - 200: The created template with its fields and the generated identifiers of their options
     *  - 400: An invalid template or field: no fields, a name in use, reserved or too long, an unknown field type, duplicate field names or wrong options
     *  - 403: The caller is not a DocSpace admin
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-template/
     *
     *
     * @param createMetadataTemplateRequestDto  (optional)
     * @return [MetadataTemplateWrapper]
     */
    @POST("api/2.0/files/metadata/templates")
    suspend fun createTemplate(@Body createMetadataTemplateRequestDto: CreateMetadataTemplateRequestDto? = null): Response<MetadataTemplateWrapper>

    /**
     * DELETE api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}
     * Delete a metadata field
     * Deletes a metadata field with its values on all files, folders, and rooms. Requires a DocSpace admin. Other callers  get 403. The deletion cannot be undone. The template and its other fields stay. A template always keeps at least  one field. If this is the last field, the call returns 400 and deletes nothing. To delete the whole template, use  `DELETE api/2.0/files/metadata/templates/{templateId}`. If the template has no field with this ID, the call  returns 404. So a repeated call also returns 404.
     * Responses:
     *  - 200: The field and every value written for it are deleted; the response carries no content
     *  - 400: The field is the last one of the template; delete the template instead
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: The template does not exist, or it has no field with this identifier
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteField Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-field/
     *
     *
     * @param templateId The template ID.
     * @param fieldId The field ID.
     * @return [Unit]
     */
    @DELETE("api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}")
    suspend fun deleteField(@Path("templateId") templateId: kotlin.Int, @Path("fieldId") fieldId: kotlin.Int): Response<Unit>

    /**
     * DELETE api/2.0/files/metadata/templates/{templateId}
     * Delete a metadata template
     * Deletes a metadata template with its fields, assignments, and the values of its fields on all files, folders,  and rooms. Requires a DocSpace admin. Other callers get 403. The deletion cannot be undone, and the call asks for  no confirmation. All entries lose the template immediately. The call returns 404 for an unknown ID, so a repeated  call also returns 404. To remove the template from one entry only, use  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}` or  `DELETE api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`.
     * Responses:
     *  - 200: The template, its fields, its assignments and their values are deleted; the response carries no content
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: No metadata template with this identifier exists on the portal, or it was already deleted
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-template/
     *
     *
     * @param templateId The template ID.
     * @return [Unit]
     */
    @DELETE("api/2.0/files/metadata/templates/{templateId}")
    suspend fun deleteTemplate(@Path("templateId") templateId: kotlin.Int): Response<Unit>

    /**
     * GET api/2.0/files/metadata/folder/{folderId}/templates/progress
     * Get cascade progress
     * Returns the running cascade pass of a folder, or the most recent one if none is running. A pass starts with  `PUT api/2.0/files/metadata/folder/{folderId}/templates` or  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. Requires read access to the folder. Other  callers get 403. The call is read-only. This is the call to poll. Repeat it until `isCompleted` is true. The  `templateIds` field names the templates of the pass. The `progress` field is the share of the subtree done. A  failed pass has an `error`. A completed pass without an error has written all its templates and values. If the  folder has no pass to report, the response is a completed operation with empty `templateIds`. If no folder or room  has this ID, the call returns 404.
     * Responses:
     *  - 200: Cascade operation status; a completed operation without an ID when the folder has no cascade to report
     *  - 403: The caller cannot read the folder
     *  - 404: No folder or room with this identifier exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getCascadeProgress Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-cascade-progress/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [MetadataOperationWrapper]
     */
    @GET("api/2.0/files/metadata/folder/{folderId}/templates/progress")
    suspend fun getCascadeProgress(@Path("folderId") folderId: kotlin.Int): Response<MetadataOperationWrapper>

    /**
     * GET api/2.0/files/metadata/file/{fileId}
     * Get file metadata
     * Returns the metadata templates of a file with their fields and values, and the custom text fields of the file. A  template can be assigned directly or inherited from a cascading folder above. The response does not tell these  apart. Requires read access to the file. Other callers get 403. An anonymous caller can use an external link to  the file or to a folder above it. Pass the link key in the `Request-Token` header or the `share` query parameter.  Without a session or a link key, the call returns 401. The call is read-only. A field without a value on the file  has no `value`. For a file, `cascade` is always false, and `conflictResolveType` is absent. The custom fields are  name and value pairs outside any template. A file without metadata returns empty lists. The `hasMetadataFields`  flag is true if a visible template has a field or the file has a custom field. After a write,  `PUT api/2.0/files/metadata/file/{fileId}/values` returns the same object. If no file has this ID, the call  returns 404.
     * Responses:
     *  - 200: The templates assigned to the file with their fields and values, and the custom fields of the file
     *  - 401: The caller has neither a session nor an external link key
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: No file with this identifier exists
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFileMetadata Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-metadata/
     *
     *
     * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string.
     * @return [EntryMetadataWrapper]
     */
    @GET("api/2.0/files/metadata/file/{fileId}")
    suspend fun getFileMetadata(@Path("fileId") fileId: kotlin.Int): Response<EntryMetadataWrapper>

    /**
     * GET api/2.0/files/metadata/folder/{folderId}
     * Get folder metadata
     * Returns the metadata templates of a folder or a room with their fields and values, and its custom text fields. A  template can be assigned directly or inherited from a cascading folder above. Requires read access to the folder.  Other callers get 403. An anonymous caller can use an external link to the folder or to a folder above it. Pass  the link key in the `Request-Token` header or the `share` query parameter. Without a session or a link key, the  call returns 401. The call is read-only. A field without a value on the folder has no `value`. A template has  `cascade` true if this folder passes it down to its content. Then `conflictResolveType` gives the rule for  existing values. Otherwise, `conflictResolveType` is absent. The custom fields are name and value pairs outside any  template. A folder without metadata returns empty lists. The `hasMetadataFields` flag is true if a visible  template has a field or the folder has a custom field. To turn a cascade on or off, use  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. If no folder or room has this ID, the call  returns 404.
     * Responses:
     *  - 200: The templates assigned to the folder with their fields, values and cascade state, and the custom fields of the folder
     *  - 401: The caller has neither a session nor an external link key
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: No folder or room with this identifier exists
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getFolderMetadata Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-metadata/
     *
     *
     * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string.
     * @return [EntryMetadataWrapper]
     */
    @GET("api/2.0/files/metadata/folder/{folderId}")
    suspend fun getFolderMetadata(@Path("folderId") folderId: kotlin.Int): Response<EntryMetadataWrapper>

    /**
     * GET api/2.0/files/metadata/templates/{templateId}
     * Get a metadata template
     * Returns one metadata template with its fields and the options of its choice fields. The fields come in display  order. Any signed-in user can call it. The call is read-only. Use it to get the names and fields of the IDs  in `assignedMetadataTemplates` of a file or a folder. If no template has this ID, the call returns 404.
     * Responses:
     *  - 200: The template with its fields in display order and the options of its choice fields
     *  - 404: No metadata template with this identifier exists on the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-template/
     *
     *
     * @param templateId The template ID.
     * @return [MetadataTemplateWrapper]
     */
    @GET("api/2.0/files/metadata/templates/{templateId}")
    suspend fun getTemplate(@Path("templateId") templateId: kotlin.Int): Response<MetadataTemplateWrapper>

    /**
     * GET api/2.0/files/metadata/templates
     * Get metadata templates
     * Returns the metadata templates of the portal with their fields. A template is a set of fields that describes a file,  a folder, or a room. Any signed-in user can call it. The call is read-only. Every caller gets the same list. The  templates come in the order of their creation. Their fields come in display order, with the options of choice  fields. Without `visible`, the call returns both shown and hidden templates. The author and the last editor of a  template come as user objects. An empty list means the portal has no templates. The custom text fields of entries  are not templates, and the call does not return them. To read them, use `GET api/2.0/files/metadata/file/{fileId}`  or `GET api/2.0/files/metadata/folder/{folderId}`.
     * Responses:
     *  - 200: List of metadata templates
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getTemplates Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-templates/
     *
     *
     * @param visible Filters the templates by their visibility. (optional)
     * @return [MetadataTemplateArrayWrapper]
     */
    @GET("api/2.0/files/metadata/templates")
    suspend fun getTemplates(@Query("visible") visible: kotlin.Boolean? = null): Response<MetadataTemplateArrayWrapper>

    /**
     * PUT api/2.0/files/metadata/file/{fileId}/customfields
     * Set file custom fields
     * Sets the custom text fields of a file. These are name and value pairs that need no template. Requires editing  access to the file. Other callers get 403. The call changes data, and you can repeat it with the same body. The  call matches names regardless of case. A listed name gets the value, and a null or empty value removes the field.  The call leaves the names that are not listed unchanged. A new name creates the field for the whole portal. When no  entry has a value for a name, the portal deletes that field. The text search and the `metadataFilters` of listings  find the values. The response is the custom fields of the file after the write. The call returns 400 for an empty  list, or a blank or repeated name. It also returns 400 for a name over 255 characters or a value over 8000. It  also returns 400 if the file would have more than 50 custom fields. If no file has this ID, the call returns 404.
     * Responses:
     *  - 200: The custom fields of the file with their values
     *  - 400: Invalid custom fields or too many of them
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: No file with this identifier exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFileCustomFields Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-custom-fields/
     *
     *
     * @param fileId The file ID.
     * @param setCustomFields The custom fields to set.
     * @return [CustomFieldValueArrayWrapper]
     */
    @PUT("api/2.0/files/metadata/file/{fileId}/customfields")
    suspend fun setFileCustomFields(@Path("fileId") fileId: kotlin.Int, @Body setCustomFields: SetCustomFields): Response<CustomFieldValueArrayWrapper>

    /**
     * PUT api/2.0/files/metadata/file/{fileId}/values
     * Set file metadata values
     * Writes the values of metadata fields on a file. Requires editing access to the file. Other callers get 403. An  anonymous caller can use an external link that grants editing. Pass the link key in the `Request-Token` header or  the `share` query parameter. A link for viewing, commenting, reviewing, or form filling gets 403. Without a session  or a link key, the call returns 401. The call changes data, and you can repeat it with the same body. Each field  must belong to a template of the file, assigned with `PUT api/2.0/files/metadata/file/{fileId}/templates` or  inherited. Fill only the member for the field type: `stringValue`, `numberValue`, `dateValue`, or `optionIds`. A  text value has at most 8000 characters. A single-choice field takes one option. An empty value clears the field.  The metadata filters of listings find the new values immediately. To set the custom text fields, use  `PUT api/2.0/files/metadata/file/{fileId}/customFields`. The response is the whole metadata of the file, as  `GET api/2.0/files/metadata/file/{fileId}` returns it. The call returns 400 if a value does not fit the field type  or limits. It also returns 400 for a field listed twice, a custom field, or a field of another template. If any  value is invalid, the call writes nothing. If the file or a field does not exist, the call returns 404.
     * Responses:
     *  - 200: The metadata of the file after the write: the assigned templates with the values of their fields, and the custom fields
     *  - 400: A value does not match the field type or exceeds the number limit, a field is listed twice or is a custom field, or the field belongs to a template the file does not have
     *  - 401: The caller has neither a session nor an external link key
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: The file or a field does not exist
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFileValues Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-values/
     *
     *
     * @param fileId The file ID.
     * @param setMetadataValues The parameters for setting values.
     * @return [EntryMetadataWrapper]
     */
    @PUT("api/2.0/files/metadata/file/{fileId}/values")
    suspend fun setFileValues(@Path("fileId") fileId: kotlin.Int, @Body setMetadataValues: SetMetadataValues): Response<EntryMetadataWrapper>

    /**
     * PUT api/2.0/files/metadata/folder/{folderId}/customfields
     * Set folder custom fields
     * Sets the custom text fields of a folder or a room. These are name and value pairs that need no template. Requires  the right to create content in the folder, or a room manager for a room itself. Other callers  get 403. The root folders of sections also return 403. The call changes data, and you can repeat it with the same  body. The call matches names regardless of case. A listed name gets the value, and a null or empty value removes  the field. The call leaves the names that are not listed unchanged. A new name creates the field for the whole  portal. When no entry has a value for a name, the portal deletes that field. The custom fields never cascade to the  content of the folder. The response is the custom fields of the folder after the write. The call returns 400 for  an empty list, or a blank or repeated name. It also returns 400 for a name over 255 characters or a value  over 8000. It also returns 400 if the folder would have more than 50 custom fields. If no folder or room has this ID,  the call returns 404.
     * Responses:
     *  - 200: The custom fields of the folder with their values
     *  - 400: Invalid custom fields or too many of them
     *  - 403: The caller cannot create in the folder, or is not the manager of the room
     *  - 404: No folder or room with this identifier exists
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFolderCustomFields Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-custom-fields/
     *
     *
     * @param folderId The folder ID.
     * @param setCustomFields The custom fields to set.
     * @return [CustomFieldValueArrayWrapper]
     */
    @PUT("api/2.0/files/metadata/folder/{folderId}/customfields")
    suspend fun setFolderCustomFields(@Path("folderId") folderId: kotlin.Int, @Body setCustomFields: SetCustomFields): Response<CustomFieldValueArrayWrapper>

    /**
     * PUT api/2.0/files/metadata/folder/{folderId}/values
     * Set folder metadata values
     * Writes the values of metadata fields on a folder or a room. Requires the right to create content in the folder,  or a room manager for a room itself. Other callers get 403. The root folders of sections also  return 403. The call changes data, and you can repeat it with the same body. Each field must belong to a template  of the folder, assigned with `PUT api/2.0/files/metadata/folder/{folderId}/templates` or inherited. Fill only the  member for the field type: `stringValue`, `numberValue`, `dateValue`, or `optionIds`. A text value has at most  8000 characters. A single-choice field takes one option. An empty value clears the field. The call writes on the  folder only. To pass the new values down, run the cascade again with `Overwrite`. To set the custom text fields,  use `PUT api/2.0/files/metadata/folder/{folderId}/customFields`. The response is the whole metadata of the folder.  The call returns 400 if a value does not fit the field type or limits. It also returns 400 for a field listed  twice, a custom field, or a field of another template. If any value is invalid, the call writes nothing. If the  folder or a field does not exist, the call returns 404.
     * Responses:
     *  - 200: The metadata of the folder after the write: the assigned templates with the values of their fields, and the custom fields
     *  - 400: A value does not match the field type or exceeds the number limit, a field is listed twice or is a custom field, or the field belongs to a template the folder does not have
     *  - 403: The caller cannot create in the folder, or is not the manager of the room
     *  - 404: The folder or a field does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for setFolderValues Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-values/
     *
     *
     * @param folderId The folder ID.
     * @param setMetadataValues The parameters for setting values.
     * @return [EntryMetadataWrapper]
     */
    @PUT("api/2.0/files/metadata/folder/{folderId}/values")
    suspend fun setFolderValues(@Path("folderId") folderId: kotlin.Int, @Body setMetadataValues: SetMetadataValues): Response<EntryMetadataWrapper>

    /**
     * DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}
     * Unassign a template from a file
     * Removes a metadata template from a file, together with the values of its fields. Requires editing access to the  file. Other callers get 403. The deletion of the values cannot be undone. The template stays on the portal and on other  entries. The call also removes a template inherited from a cascading folder. A later cascade from that folder  assigns it again. A repeated call changes nothing. If the file or the template does not exist, the call  returns 404.
     * Responses:
     *  - 200: The template and the values of its fields are removed from the file; the response carries no content
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: The file or the template does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unassignFileTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unassign-file-template/
     *
     *
     * @param fileId The file ID.
     * @param templateId The template ID.
     * @return [Unit]
     */
    @DELETE("api/2.0/files/metadata/file/{fileId}/templates/{templateId}")
    suspend fun unassignFileTemplate(@Path("fileId") fileId: kotlin.Int, @Path("templateId") templateId: kotlin.Int): Response<Unit>

    /**
     * DELETE api/2.0/files/metadata/folder/{folderId}/templates/{templateId}
     * Unassign a template from a folder
     * Removes a metadata template from a folder or a room, together with the values of its fields. Requires the right to  create content in the folder, or a room manager for a room itself. Other callers get 403. The root folders  of sections also return 403. The deletion of the values cannot be undone. If this folder cascaded the  template, the cascade stops here. A running pass also stops for this template. The folders and files below keep  the template and their values as direct assignments. To remove it from them, call this operation or  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}` on each entry. To stop the cascade but keep  the template and values on the folder, use `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`.  Set `cascade` to false there. A repeated call changes nothing. If the folder or the template does not exist, the  call returns 404.
     * Responses:
     *  - 200: The template and its values are removed from the folder, and a cascade of it from this folder stops; the response carries no content
     *  - 403: The caller cannot create in the folder, or is not the manager of the room
     *  - 404: The folder or the template does not exist
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for unassignFolderTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unassign-folder-template/
     *
     *
     * @param folderId The folder ID.
     * @param templateId The template ID.
     * @return [Unit]
     */
    @DELETE("api/2.0/files/metadata/folder/{folderId}/templates/{templateId}")
    suspend fun unassignFolderTemplate(@Path("folderId") folderId: kotlin.Int, @Path("templateId") templateId: kotlin.Int): Response<Unit>

    /**
     * PUT api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}
     * Update a metadata field
     * Changes the name, the type, the options, or the display order of a metadata field. Requires a DocSpace admin.  Other callers get 403. The call changes data. A property left out keeps its value. The `options` list replaces  all options of the field. Send a new option without an ID. The response gives it a new ID. So a repeat replaces  the options of the first call with new options and new IDs. If an entry has selected one of them by then, the  repeat returns 400. To repeat safely, send the options with the IDs from the response. The values already written  stay as they are. The call returns 400 if another field of the template has the new name in any case. It also  returns 400 if you change the type of a field with values. It also returns 400 if you remove an option that an  entry has selected, or if the field is invalid. If the template has no field with this ID, the call returns 404.  A field of another template also returns 404.
     * Responses:
     *  - 200: The field after the change, with a generated identifier for every new option
     *  - 400: Invalid field, a name another field of the template has, a type change on a field with values or the removal of an option in use
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: The template does not exist, or it has no field with this identifier
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateField Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-field/
     *
     *
     * @param templateId The template ID.
     * @param fieldId The field ID.
     * @param updateMetadataFieldRequest The parameters of the field update.
     * @return [MetadataFieldWrapper]
     */
    @PUT("api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}")
    suspend fun updateField(@Path("templateId") templateId: kotlin.Int, @Path("fieldId") fieldId: kotlin.Int, @Body updateMetadataFieldRequest: UpdateMetadataFieldRequest): Response<MetadataFieldWrapper>

    /**
     * PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}
     * Update a template assignment on a folder
     * Turns the cascade of a metadata template on a folder or a room on or off. The template stays on the folder. First,  assign the template with `PUT api/2.0/files/metadata/folder/{folderId}/templates`, or inherit it from a folder  above. Requires the right to create content in the folder, or a room manager for a room itself. Other  callers get 403. The root folders of sections also return 403. The call changes data. With `cascade` true, the  template cascades with the given `conflictResolveType`. An inherited assignment becomes the folder's own. The call  queues a pass, even if the cascade was already on. The response is that pass. Repeat  `GET api/2.0/files/metadata/folder/{folderId}/templates/progress` until `isCompleted` is true. With `cascade`  false or left out, the call turns the cascade off. The folder then keeps the template and its values. The entries  below keep them as their own assignments. New entries no longer inherit the template from this folder. A running  pass stops at its next batch. The response is then a completed operation without an ID, and the call ignores  `conflictResolveType`. You can repeat the call. With `cascade` true, each call queues a new pass. It runs after  the earlier passes in the same room or section. If a pass of this template with the same `conflictResolveType`  has not started yet, the call returns it instead. The call returns 404 if the folder or template does not exist,  or the template is not on the folder. If the body cannot be read, the call returns 400.
     * Responses:
     *  - 200: Cascade operation status; a completed operation without an ID when the cascade was turned off
     *  - 400: The request body cannot be read
     *  - 403: The caller cannot create in the folder, or is not the manager of the room
     *  - 404: The folder or the template does not exist, or the template is not assigned to the folder
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateFolderTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-folder-template/
     *
     *
     * @param folderId The folder ID.
     * @param templateId The ID of a template the folder already carries.
     * @param updateFolderMetadataTemplateRequest The new state of the assignment.
     * @return [MetadataOperationWrapper]
     */
    @PUT("api/2.0/files/metadata/folder/{folderId}/templates/{templateId}")
    suspend fun updateFolderTemplate(@Path("folderId") folderId: kotlin.Int, @Path("templateId") templateId: kotlin.Int, @Body updateFolderMetadataTemplateRequest: UpdateFolderMetadataTemplateRequest): Response<MetadataOperationWrapper>

    /**
     * PUT api/2.0/files/metadata/templates/{templateId}
     * Update a metadata template
     * Renames a metadata template or changes whether it is shown in the pickers. Requires a DocSpace admin. Other  callers get 403. The call changes data, and you can repeat it with the same body. A property left out keeps its  value. This call does not change the fields. To change a field, use  `PUT api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}`. With `visible` false, the template keeps its  assignments and values. Its fields leave the pickers, the filling, and the default text search. An entry with the  template then has `hasMetadataFields` false if no other visible template or custom field gives it fields. With  `visible` true, the call reverses this. The response is the whole template with its fields. If no template has  this ID, the call returns 404. The call returns 400 if another template has the new name in any case. It also  returns 400 for a name over 255 characters.
     * Responses:
     *  - 200: The whole template after the change, with its fields as they were
     *  - 400: A template with this name already exists, or the name is too long
     *  - 403: You don't have enough permission to perform the operation
     *  - 404: No metadata template with this identifier exists on the portal
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateTemplate Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-template/
     *
     *
     * @param templateId The template ID.
     * @param updateMetadataTemplate The parameters for updating the template.
     * @return [MetadataTemplateWrapper]
     */
    @PUT("api/2.0/files/metadata/templates/{templateId}")
    suspend fun updateTemplate(@Path("templateId") templateId: kotlin.Int, @Body updateMetadataTemplate: UpdateMetadataTemplate): Response<MetadataTemplateWrapper>

}
