# PrivacyRoomApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**deleteKeys**](RoomsPrivacyRoomApi.md#deleteKeys) | **DELETE** api/2.0/privacyroom/keys/{id} | Delete an encryption key |
| [**getRoomCandidateKeys**](RoomsPrivacyRoomApi.md#getRoomCandidateKeys) | **GET** api/2.0/privacyroom/{roomId}/access/candidates | Get public keys of room invitees |
| [**getRoomMissingFileKeys**](RoomsPrivacyRoomApi.md#getRoomMissingFileKeys) | **GET** api/2.0/privacyroom/{roomId}/access/missing | Get missing file keys of a room |
| [**getUserKeys**](RoomsPrivacyRoomApi.md#getUserKeys) | **GET** api/2.0/privacyroom/keys | Get own encryption keys |
| [**getUserKeysForRoom**](RoomsPrivacyRoomApi.md#getUserKeysForRoom) | **GET** api/2.0/privacyroom/{roomId}/access | Get private room access keys |
| [**replaceKey**](RoomsPrivacyRoomApi.md#replaceKey) | **PUT** api/2.0/privacyroom/keys | Rotate an encryption key |
| [**setKeys**](RoomsPrivacyRoomApi.md#setKeys) | **POST** api/2.0/privacyroom/keys | Create an encryption key |



<a id="deleteKeys"></a>
# **deleteKeys**
> void deleteKeys (java.util.UUID id)

Deletes one encryption key pair of the calling user. The other pairs stay unchanged. Any signed-in user can call  it, except a guest. A guest gets 403. The deletion cannot be undone, and a repeated call returns 404. The call  returns 204 with no body. Before DocSpace 4.0, it returned 200 with the remaining keys. To read the remaining  keys, use `GET api/2.0/privacyroom/keys`. After the caller deletes the last key,  `GET api/2.0/privacyroom/{roomId}/access` returns 403 for all their private rooms. The rooms and their content  stay unchanged. To restore access, create a key with `POST api/2.0/privacyroom/keys`. If the caller has no  pair with this `id`, the call returns 404. A malformed `id` returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-keys/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **java.util.UUID**| The pair to delete, taken from the `id` of an entry of `GET api/2.0/privacyroom/keys`. Only the caller's own  pairs can be named here. | |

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
val webService = apiClient.createWebservice(PrivacyRoomApi::class.java)
val id : java.util.UUID = 9924256B-447C-4F19-9dbd-8ad8c39e8ff5 // java.util.UUID | The pair to delete, taken from the `id` of an entry of `GET api/2.0/privacyroom/keys`. Only the caller's own  pairs can be named here.

launch(Dispatchers.IO) {
    webService.deleteKeys(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomCandidateKeys"></a>
# **getRoomCandidateKeys**
> EncryptionKeyArrayWrapper getRoomCandidateKeys (kotlin.Int roomId, kotlin.collections.List<java.util.UUID> userIds)

Returns the public encryption keys of users that you plan to invite to a private room. Use them to encrypt the  file keys of the room for these users before you invite them. Requires the right to change the access of the  room, which the room owner and room managers have. Other callers get 403. A DocSpace admin who is not a member  also gets 403. It also returns 403 for an archived room. The call is read-only and invites nobody. To invite  the users, use `PUT api/2.0/files/rooms/{id}/share`. The answer has one entry per key and never includes  `privateKeyEnc`, even for the caller. It has no entry for a user without a key, a guest, a disabled user, or an  unknown user. A user without a key must first create one with `POST api/2.0/privacyroom/keys`. The call counts  a repeated user ID once. Without `userIds`, it returns an empty list. To get the keys of current members, use  `GET api/2.0/privacyroom/{roomId}/access`. The call returns 400 if the room is not private or `roomId` is a  folder inside a room. A malformed user ID also returns 400. If the room is unknown, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-candidate-keys/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **roomId** | **kotlin.Int**| The private room the people are invited to. Take it from the `id` of the room returned by  `POST api/2.0/files/rooms` or listed by `GET api/2.0/files/rooms`. | |
| **userIds** | [**kotlin.collections.List&lt;java.util.UUID&gt;**](java.util.UUID.md)| The people to read the keys of, repeated once per user (`userIds=...&userIds=...`). Take each from the `id` of  a user returned by `GET api/2.0/people`. | [optional] |

### Return type

[**EncryptionKeyArrayWrapper**](EncryptionKeyArrayWrapper.md)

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
val webService = apiClient.createWebservice(PrivacyRoomApi::class.java)
val roomId : kotlin.Int = 1234 // kotlin.Int | The private room the people are invited to. Take it from the `id` of the room returned by  `POST api/2.0/files/rooms` or listed by `GET api/2.0/files/rooms`.
val userIds : kotlin.collections.List<java.util.UUID> = ["9924256B-447C-4F19-9dbd-8ad8c39e8ff5"] // kotlin.collections.List<java.util.UUID> | The people to read the keys of, repeated once per user (`userIds=...&userIds=...`). Take each from the `id` of  a user returned by `GET api/2.0/people`.

launch(Dispatchers.IO) {
    val result : EncryptionKeyArrayWrapper = webService.getRoomCandidateKeys(roomId, userIds)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRoomMissingFileKeys"></a>
# **getRoomMissingFileKeys**
> RoomMissingFileKeysArrayWrapper getRoomMissingFileKeys (kotlin.Int roomId, kotlin.collections.List<java.util.UUID> userIds)

Returns the encrypted files of a private room that each user cannot open yet, in all folders of the room. An app  then writes only the missing keys with `PUT api/2.0/files/{fileId}/access`. With `userIds`, the call checks  these users, members or not, and the links of the room named there. Without `userIds`, it checks the room owner,  the members, and every working external link in the room. A link is checked only for the files it opens, and its  entry has `isLink` true. Before you change the room owner with `POST api/2.0/files/owner`, check the new owner  here. That call refuses a new owner who misses a key. Requires the right to change the access of the room, which  the room owner and room managers have. Other callers get 403. A DocSpace admin who is not a member also gets  403. It also returns 403 for an archived room. The call is read-only. The answer has one entry per user who  misses a key. An empty list means that no key is missing. The call skips files stored without encryption and IDs  of unknown users. The call returns 400 if the room is not private or `roomId` is a folder inside a room. A  malformed user ID also returns 400. If the room is unknown, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-missing-file-keys/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **roomId** | **kotlin.Int**| The private room to check. Take it from the `id` of the room returned by `POST api/2.0/files/rooms` or listed by  `GET api/2.0/files/rooms`. | |
| **userIds** | [**kotlin.collections.List&lt;java.util.UUID&gt;**](java.util.UUID.md)| The people to check, repeated once per user (`userIds=...&userIds=...`). Take each from the `id` of a user  returned by `GET api/2.0/people`. | [optional] |

### Return type

[**RoomMissingFileKeysArrayWrapper**](RoomMissingFileKeysArrayWrapper.md)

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
val webService = apiClient.createWebservice(PrivacyRoomApi::class.java)
val roomId : kotlin.Int = 1234 // kotlin.Int | The private room to check. Take it from the `id` of the room returned by `POST api/2.0/files/rooms` or listed by  `GET api/2.0/files/rooms`.
val userIds : kotlin.collections.List<java.util.UUID> = [9924256B-447C-4F19-9dbd-8ad8c39e8ff5] // kotlin.collections.List<java.util.UUID> | The people to check, repeated once per user (`userIds=...&userIds=...`). Take each from the `id` of a user  returned by `GET api/2.0/people`.

launch(Dispatchers.IO) {
    val result : RoomMissingFileKeysArrayWrapper = webService.getRoomMissingFileKeys(roomId, userIds)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getUserKeys"></a>
# **getUserKeys**
> EncryptionKeyArrayWrapper getUserKeys ()

Returns every encryption key pair of the calling user, including the encrypted private half. Any signed-in user  can call it. The call is read-only. If the caller has no key yet, the answer is an empty list or has no body. A  guest cannot create keys, so a guest gets this empty answer unless they had keys before. A user without a key  cannot be invited to a private room. To create a key, use `POST api/2.0/privacyroom/keys`. To get the keys of a  private room, use `GET api/2.0/privacyroom/{roomId}/access`. To get the keys of one file, use `GET  api/2.0/files/file/{fileId}/publickeys`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-keys/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**EncryptionKeyArrayWrapper**](EncryptionKeyArrayWrapper.md)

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
val webService = apiClient.createWebservice(PrivacyRoomApi::class.java)

launch(Dispatchers.IO) {
    val result : EncryptionKeyArrayWrapper = webService.getUserKeys()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getUserKeysForRoom"></a>
# **getUserKeysForRoom**
> EncryptionKeyArrayWrapper getUserKeysForRoom (kotlin.Int roomId)

Returns the encryption keys of all members of a private room, one entry per key. An app uses them to encrypt a  file key for every member. Requires membership in the room, with any access level, and a key of the caller's  own. Other callers get 403. A DocSpace admin who is not a member also gets 403. The call is read-only. Only the  caller's own entries include `privateKeyEnc`. The call skips entries without a public key. Each working external  link of the room or of an item in it adds one entry with `isLink` true. A link entry carries the link's id and  public key, never `privateKeyEnc`. A revoked or expired link is not listed. An archived private room still  returns its keys. To get the keys of one file, use `GET api/2.0/files/file/{fileId}/publickeys`. To get the keys  of users before you invite them, use `GET api/2.0/privacyroom/{roomId}/access/candidates`. If the room is not  private, the call returns 400. If the room is unknown or in Trash, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-keys-for-room/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **roomId** | **kotlin.Int**| The private room whose access keys are read. Take it from the `id` of the room returned by  `POST api/2.0/files/rooms` or listed by `GET api/2.0/files/rooms`. | |

### Return type

[**EncryptionKeyArrayWrapper**](EncryptionKeyArrayWrapper.md)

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
val webService = apiClient.createWebservice(PrivacyRoomApi::class.java)
val roomId : kotlin.Int = 56 // kotlin.Int | The private room whose access keys are read. Take it from the `id` of the room returned by  `POST api/2.0/files/rooms` or listed by `GET api/2.0/files/rooms`.

launch(Dispatchers.IO) {
    val result : EncryptionKeyArrayWrapper = webService.getUserKeysForRoom(roomId)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="replaceKey"></a>
# **replaceKey**
> EncryptionKeyArrayWrapper replaceKey (EncryptionKeyRequestDto encryptionKeyRequestDto)

Replaces the key material of one encryption key pair of the calling user. The call finds the pair by `id` and  leaves the other pairs unchanged. Without `id`, it replaces the pair with the all-zero `id`. The call replaces  both halves, so send the private half even when it does not change. Any signed-in user can call it, except a  guest. A guest gets 403. The call changes data, and you can repeat it with the same body. It returns every key  the caller holds after the change. After this call, `GET api/2.0/privacyroom/{roomId}/access` returns the new  public half. To create a pair, use `POST api/2.0/privacyroom/keys`. If the caller has no pair with this `id`,  the call returns 404. The call returns 400 if the body is missing, `publicKey` or `privateKeyEnc` is blank, or  a key is too long. A malformed `id` also returns 400. A 400 leaves the stored pair unchanged.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/replace-key/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **encryptionKeyRequestDto** | [**EncryptionKeyRequestDto**](EncryptionKeyRequestDto.md)|  | [optional] |

### Return type

[**EncryptionKeyArrayWrapper**](EncryptionKeyArrayWrapper.md)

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
val webService = apiClient.createWebservice(PrivacyRoomApi::class.java)
val encryptionKeyRequestDto : EncryptionKeyRequestDto =  // EncryptionKeyRequestDto | 

launch(Dispatchers.IO) {
    val result : EncryptionKeyArrayWrapper = webService.replaceKey(encryptionKeyRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="setKeys"></a>
# **setKeys**
> EncryptionKeyArrayWrapper setKeys (EncryptionKeyRequestDto encryptionKeyRequestDto)

Creates an encryption key pair for the calling user. A user needs at least one key before anyone can invite  them to a private room. Any signed-in user can call it, except a guest. A guest gets 403. The call changes data,  and a repeated call with the same `id` returns 409. A body without `id` uses the all-zero `id`, so its repeat  also returns 409. It returns 201 with every key the caller now holds. Before DocSpace 4.0, it returned 200 with  the same body. To change an existing pair, use `PUT api/2.0/privacyroom/keys`. The call returns 400 if the body  is missing, `publicKey` or `privateKeyEnc` is blank, or a key is too long. A malformed `id` also returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-keys/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **encryptionKeyRequestDto** | [**EncryptionKeyRequestDto**](EncryptionKeyRequestDto.md)|  | [optional] |

### Return type

[**EncryptionKeyArrayWrapper**](EncryptionKeyArrayWrapper.md)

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
val webService = apiClient.createWebservice(PrivacyRoomApi::class.java)
val encryptionKeyRequestDto : EncryptionKeyRequestDto =  // EncryptionKeyRequestDto | 

launch(Dispatchers.IO) {
    val result : EncryptionKeyArrayWrapper = webService.setKeys(encryptionKeyRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

