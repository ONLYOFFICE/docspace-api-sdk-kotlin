# PhotosApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createMemberPhotoThumbnails**](PeoplePhotosApi.md#createMemberPhotoThumbnails) | **POST** api/2.0/people/{userId}/photo/thumbnails | Create photo thumbnails |
| [**deleteMemberPhoto**](PeoplePhotosApi.md#deleteMemberPhoto) | **DELETE** api/2.0/people/{userId}/photo | Delete a user photo |
| [**getMemberPhoto**](PeoplePhotosApi.md#getMemberPhoto) | **GET** api/2.0/people/{userId}/photo | Get a user photo |
| [**updateMemberPhoto**](PeoplePhotosApi.md#updateMemberPhoto) | **PUT** api/2.0/people/{userId}/photo | Update a user photo |
| [**uploadMemberPhoto**](PeoplePhotosApi.md#uploadMemberPhoto) | **POST** api/2.0/people/{userId}/photo | Upload a user photo |



<a id="createMemberPhotoThumbnails"></a>
# **createMemberPhotoThumbnails**
> ThumbnailsDataWrapper createMemberPhotoThumbnails (kotlin.String userId, ThumbnailsRequest thumbnailsRequest)

Crops the avatar of your own profile and rebuilds all its thumbnail sizes.  This is the second step of changing an avatar by hand.  With `tmpFile`, the call crops the temporary image from `POST api/2.0/people/{userId}/photo` with `autosave`  off. Then it makes the result the main photo and deletes the temporary file.  Without `tmpFile`, the call crops the current photo of the profile again.  A `width` and `height` of 0 keep the whole image.  Any signed-in user can call it for their own profile only.  A call for another profile returns 403, even from a DocSpace admin.  The call changes data and replaces the previous crop.  You can repeat it without `tmpFile` and with new coordinates.  A repeated call with the same `tmpFile` returns 404.  The call returns the URLs of every size, as `GET api/2.0/people/{userId}/photo` does.  If no user has the ID or no temporary file has the name in `tmpFile`, the call returns 404. If `tmpFile` is  empty or not an image, the call returns 400. A too large image also returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-member-photo-thumbnails/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **kotlin.String**| The profile whose avatar is cropped, taken from the route. Either the ID of the account or its user name is  accepted, and it has to be the calling account, because a profile photo can only be changed by its owner. | |
| **thumbnailsRequest** | [**ThumbnailsRequest**](ThumbnailsRequest.md)| The crop rectangle, and optionally the temporary image to crop. | |

### Return type

[**ThumbnailsDataWrapper**](ThumbnailsDataWrapper.md)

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
val webService = apiClient.createWebservice(PhotosApi::class.java)
val userId : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The profile whose avatar is cropped, taken from the route. Either the ID of the account or its user name is  accepted, and it has to be the calling account, because a profile photo can only be changed by its owner.
val thumbnailsRequest : ThumbnailsRequest =  // ThumbnailsRequest | The crop rectangle, and optionally the temporary image to crop.

launch(Dispatchers.IO) {
    val result : ThumbnailsDataWrapper = webService.createMemberPhotoThumbnails(userId, thumbnailsRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteMemberPhoto"></a>
# **deleteMemberPhoto**
> ThumbnailsDataWrapper deleteMemberPhoto (kotlin.String userId)

Deletes the avatar of your own profile, so the profile shows the default image.  Any signed-in user can call it for their own profile only.  A call for another profile returns 403, even from a DocSpace admin.  The call deletes the stored image and all its sizes, and this cannot be undone.  You can repeat the call, even when the profile has no avatar.  It returns the URLs of every size, which now point to the default image.  To set a new avatar, use `POST api/2.0/people/{userId}/photo`.  If no user has the ID, the call returns 404.  Raises the `user.updated` webhook even when the profile had no avatar.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-member-photo/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **kotlin.String**| The profile whose avatar the operation addresses, taken from the route. Either the ID of the account or its  user name is accepted. Reading a photo works for any account the caller may see, while deleting one only  works for the calling account itself. | |

### Return type

[**ThumbnailsDataWrapper**](ThumbnailsDataWrapper.md)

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
val webService = apiClient.createWebservice(PhotosApi::class.java)
val userId : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The profile whose avatar the operation addresses, taken from the route. Either the ID of the account or its  user name is accepted. Reading a photo works for any account the caller may see, while deleting one only  works for the calling account itself.

launch(Dispatchers.IO) {
    val result : ThumbnailsDataWrapper = webService.deleteMemberPhoto(userId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getMemberPhoto"></a>
# **getMemberPhoto**
> ThumbnailsDataWrapper getMemberPhoto (kotlin.String userId)

Returns the URLs of the avatar of a profile in every size the portal keeps.  Any signed-in user can call it for an account they can see.  If the caller cannot see the account, the call returns 403.  A guest sees only the accounts related to them.  The call is read-only.  A profile without its own avatar gets the URLs of the default image.  The URLs change with the avatar. Request them again before each use.  To change the avatar, use `POST api/2.0/people/{userId}/photo` for a file or  `PUT api/2.0/people/{userId}/photo` for a URL.  To delete it, use `DELETE api/2.0/people/{userId}/photo`.  If no user has the ID, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-member-photo/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **kotlin.String**| The profile whose avatar the operation addresses, taken from the route. Either the ID of the account or its  user name is accepted. Reading a photo works for any account the caller may see, while deleting one only  works for the calling account itself. | |

### Return type

[**ThumbnailsDataWrapper**](ThumbnailsDataWrapper.md)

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
val webService = apiClient.createWebservice(PhotosApi::class.java)
val userId : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The profile whose avatar the operation addresses, taken from the route. Either the ID of the account or its  user name is accepted. Reading a photo works for any account the caller may see, while deleting one only  works for the calling account itself.

launch(Dispatchers.IO) {
    val result : ThumbnailsDataWrapper = webService.getMemberPhoto(userId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="updateMemberPhoto"></a>
# **updateMemberPhoto**
> ThumbnailsDataWrapper updateMemberPhoto (kotlin.String userId, UpdatePhotoMemberRequest updatePhotoMemberRequest)

Sets the avatar of your own profile from an image that the portal downloads from the URL in `files`.  Any signed-in user can call it for their own profile only.  A call for another profile returns 403, even from a DocSpace admin.  The URL is absolute or relative to the portal.  It must use HTTPS. Only a request that came over HTTP may pass an HTTP URL.  The call changes data and replaces the avatar and all its sizes.  You can repeat it with the same body.  If `files` is the URL the profile already uses, the call keeps the current image.  To send the image bytes, use `POST api/2.0/people/{userId}/photo`.  To delete the avatar, use `DELETE api/2.0/people/{userId}/photo`.  If `files` is empty, the call returns 400.  It also returns 403 if the portal refuses the URL or the server behind it returns an error.  If no user has the ID, the call returns 404.  Raises the `user.updated` webhook on every call, even when `files` is the current avatar.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-member-photo/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **kotlin.String**| The profile whose avatar is replaced, taken from the route. Either the ID of the account or its user name is  accepted, and it has to be the calling account, because a profile photo can only be changed by its owner. | |
| **updatePhotoMemberRequest** | [**UpdatePhotoMemberRequest**](UpdatePhotoMemberRequest.md)| The address of the image to use as the new avatar. | |

### Return type

[**ThumbnailsDataWrapper**](ThumbnailsDataWrapper.md)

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
val webService = apiClient.createWebservice(PhotosApi::class.java)
val userId : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The profile whose avatar is replaced, taken from the route. Either the ID of the account or its user name is  accepted, and it has to be the calling account, because a profile photo can only be changed by its owner.
val updatePhotoMemberRequest : UpdatePhotoMemberRequest =  // UpdatePhotoMemberRequest | The address of the image to use as the new avatar.

launch(Dispatchers.IO) {
    val result : ThumbnailsDataWrapper = webService.updateMemberPhoto(userId, updatePhotoMemberRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="uploadMemberPhoto"></a>
# **uploadMemberPhoto**
> FileUploadResultWrapper uploadMemberPhoto (kotlin.String userId, java.io.File file, kotlin.Boolean autosave)

Uploads an image as the avatar of your own profile, or as a temporary file.  With `autosave` set to true, the image immediately becomes the avatar.  The call builds all its sizes and returns their URLs in `data`.  Each URL has a `hash` parameter that changes with the avatar. So an app can cache these URLs.  With `autosave` false, the call only saves a temporary file and returns it in `data`.  Pass this value as `tmpFile` to `POST api/2.0/people/{userId}/photo/thumbnails` to choose the crop.  The profile does not change until that call succeeds.  Any signed-in user can call it for their own profile only.  A call for another profile gets 200 with `success` set to false.  With `autosave` true, the call changes data. You can repeat it with the same file.  The image must be PNG or JPEG and fit the image size limit.  The call reports every error in the body, with the status 200.  It sets `success` to false and puts the reason in `message`.  This covers a missing file, a wrong format, and a too large image.  So check `success`, not the status.  Raises the `user.updated` webhook only when `autosave` is true and the image is saved to the profile.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-member-photo/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **kotlin.String**| The profile whose avatar is uploaded, taken from the route. Either the ID of the account or its user name is  accepted, and it has to be the calling account, because a profile photo can only be changed by its owner. | |
| **file** | **java.io.File**| The image itself, sent as a multipart form field. It has to be a raster format the portal can read and stay  within the portal limit on image size; sending no file makes the operation answer with `success` false rather  than an error status. | |
| **autosave** | **kotlin.Boolean**| Set it to true to make the uploaded image the avatar right away. With the default false the image is only  stored as a temporary file whose name comes back in `data`, and it has to be passed to  `POST api/2.0/people/{userId}/photo/thumbnails` to take effect. | [optional] |

### Return type

[**FileUploadResultWrapper**](FileUploadResultWrapper.md)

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
val webService = apiClient.createWebservice(PhotosApi::class.java)
val userId : kotlin.String = 00000000-0000-0000-0000-000000000000 // kotlin.String | The profile whose avatar is uploaded, taken from the route. Either the ID of the account or its user name is  accepted, and it has to be the calling account, because a profile photo can only be changed by its owner.
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The image itself, sent as a multipart form field. It has to be a raster format the portal can read and stay  within the portal limit on image size; sending no file makes the operation answer with `success` false rather  than an error status.
val autosave : kotlin.Boolean = true // kotlin.Boolean | Set it to true to make the uploaded image the avatar right away. With the default false the image is only  stored as a temporary file whose name comes back in `data`, and it has to be passed to  `POST api/2.0/people/{userId}/photo/thumbnails` to take effect.

launch(Dispatchers.IO) {
    val result : FileUploadResultWrapper = webService.uploadMemberPhoto(userId, file, autosave)
}
```

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

