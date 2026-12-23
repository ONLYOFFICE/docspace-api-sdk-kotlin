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


package onlyoffice.docspace.api.sdk.apis.People

import onlyoffice.docspace.api.sdk.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.squareup.moshi.Json

import onlyoffice.docspace.api.sdk.models.ErrorApiResponse
import onlyoffice.docspace.api.sdk.models.FileUploadResultWrapper
import onlyoffice.docspace.api.sdk.models.ThumbnailsDataWrapper
import onlyoffice.docspace.api.sdk.models.ThumbnailsRequest
import onlyoffice.docspace.api.sdk.models.UpdatePhotoMemberRequest

import okhttp3.MultipartBody

interface PhotosApi {
    /**
     * POST api/2.0/people/{userId}/photo/thumbnails
     * Create photo thumbnails
     * Crops the avatar of your own profile and rebuilds all its thumbnail sizes.  This is the second step of changing an avatar by hand.  With `tmpFile`, the call crops the temporary image from `POST api/2.0/people/{userId}/photo` with `autosave`  off. Then it makes the result the main photo and deletes the temporary file.  Without `tmpFile`, the call crops the current photo of the profile again.  A `width` and `height` of 0 keep the whole image.  Any signed-in user can call it for their own profile only.  A call for another profile returns 403, even from a DocSpace admin.  The call changes data and replaces the previous crop.  You can repeat it without `tmpFile` and with new coordinates.  A repeated call with the same `tmpFile` returns 404.  The call returns the URLs of every size, as `GET api/2.0/people/{userId}/photo` does.  If no user has the ID or no temporary file has the name in `tmpFile`, the call returns 404. If `tmpFile` is  empty or not an image, the call returns 400. A too large image also returns 400.
     * Responses:
     *  - 200: The URLs of the rebuilt photo sizes
     *  - 400: `tmpFile` names an empty file or a file that is not an image, or the image is too large to process
     *  - 403: The ID in the route is not the calling account, the account may not edit its own profile, or `x` equals the width of the image or `y` its height
     *  - 404: No user has the specified ID, or no temporary file has the name given in `tmpFile`
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for createMemberPhotoThumbnails Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-member-photo-thumbnails/
     *
     *
     * @param userId The profile whose avatar is cropped, taken from the route. Either the ID of the account or its user name is  accepted, and it has to be the calling account, because a profile photo can only be changed by its owner.
     * @param thumbnailsRequest The crop rectangle, and optionally the temporary image to crop.
     * @return [ThumbnailsDataWrapper]
     */
    @POST("api/2.0/people/{userId}/photo/thumbnails")
    suspend fun createMemberPhotoThumbnails(@Path("userId") userId: kotlin.String, @Body thumbnailsRequest: ThumbnailsRequest): Response<ThumbnailsDataWrapper>

    /**
     * DELETE api/2.0/people/{userId}/photo
     * Delete a user photo
     * Deletes the avatar of your own profile, so the profile shows the default image.  Any signed-in user can call it for their own profile only.  A call for another profile returns 403, even from a DocSpace admin.  The call deletes the stored image and all its sizes, and this cannot be undone.  You can repeat the call, even when the profile has no avatar.  It returns the URLs of every size, which now point to the default image.  To set a new avatar, use `POST api/2.0/people/{userId}/photo`.  If no user has the ID, the call returns 404.  Raises the `user.updated` webhook even when the profile had no avatar.
     * Responses:
     *  - 200: The URLs of every photo size, now pointing at the default image
     *  - 403: The ID in the route is not the calling account, or the account may not edit its own profile
     *  - 404: No user has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for deleteMemberPhoto Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-member-photo/
     *
     *
     * @param userId The profile whose avatar the operation addresses, taken from the route. Either the ID of the account or its  user name is accepted. Reading a photo works for any account the caller may see, while deleting one only  works for the calling account itself.
     * @return [ThumbnailsDataWrapper]
     */
    @DELETE("api/2.0/people/{userId}/photo")
    suspend fun deleteMemberPhoto(@Path("userId") userId: kotlin.String): Response<ThumbnailsDataWrapper>

    /**
     * GET api/2.0/people/{userId}/photo
     * Get a user photo
     * Returns the URLs of the avatar of a profile in every size the portal keeps.  Any signed-in user can call it for an account they can see.  If the caller cannot see the account, the call returns 403.  A guest sees only the accounts related to them.  The call is read-only.  A profile without its own avatar gets the URLs of the default image.  The URLs change with the avatar. Request them again before each use.  To change the avatar, use `POST api/2.0/people/{userId}/photo` for a file or  `PUT api/2.0/people/{userId}/photo` for a URL.  To delete it, use `DELETE api/2.0/people/{userId}/photo`.  If no user has the ID, the call returns 404.
     * Responses:
     *  - 200: The URLs of the photo in every size, or of the default image when the profile has no photo
     *  - 403: The caller is not allowed to see the requested account
     *  - 404: No user has the specified ID
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for getMemberPhoto Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-member-photo/
     *
     *
     * @param userId The profile whose avatar the operation addresses, taken from the route. Either the ID of the account or its  user name is accepted. Reading a photo works for any account the caller may see, while deleting one only  works for the calling account itself.
     * @return [ThumbnailsDataWrapper]
     */
    @GET("api/2.0/people/{userId}/photo")
    suspend fun getMemberPhoto(@Path("userId") userId: kotlin.String): Response<ThumbnailsDataWrapper>

    /**
     * PUT api/2.0/people/{userId}/photo
     * Update a user photo
     * Sets the avatar of your own profile from an image that the portal downloads from the URL in `files`.  Any signed-in user can call it for their own profile only.  A call for another profile returns 403, even from a DocSpace admin.  The URL is absolute or relative to the portal.  It must use HTTPS. Only a request that came over HTTP may pass an HTTP URL.  The call changes data and replaces the avatar and all its sizes.  You can repeat it with the same body.  If `files` is the URL the profile already uses, the call keeps the current image.  To send the image bytes, use `POST api/2.0/people/{userId}/photo`.  To delete the avatar, use `DELETE api/2.0/people/{userId}/photo`.  If `files` is empty, the call returns 400.  It also returns 403 if the portal refuses the URL or the server behind it returns an error.  If no user has the ID, the call returns 404.  Raises the `user.updated` webhook on every call, even when `files` is the current avatar.
     * Responses:
     *  - 200: The URLs of the photo sizes built from the downloaded image
     *  - 400: The request body cannot be read, the files field is empty, or the image at `files` is empty, too large or not an image
     *  - 403: The ID in the route is not the calling account, the account may not edit its own profile, the URL was refused, or the server behind it answered with an error status
     *  - 404: No user has the specified ID
     *  - 502: The address in `files` did not answer or timed out
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for updateMemberPhoto Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-member-photo/
     *
     *
     * @param userId The profile whose avatar is replaced, taken from the route. Either the ID of the account or its user name is  accepted, and it has to be the calling account, because a profile photo can only be changed by its owner.
     * @param updatePhotoMemberRequest The address of the image to use as the new avatar.
     * @return [ThumbnailsDataWrapper]
     */
    @PUT("api/2.0/people/{userId}/photo")
    suspend fun updateMemberPhoto(@Path("userId") userId: kotlin.String, @Body updatePhotoMemberRequest: UpdatePhotoMemberRequest): Response<ThumbnailsDataWrapper>

    /**
     * POST api/2.0/people/{userId}/photo
     * Upload a user photo
     * Uploads an image as the avatar of your own profile, or as a temporary file.  With `autosave` set to true, the image immediately becomes the avatar.  The call builds all its sizes and returns their URLs in `data`.  Each URL has a `hash` parameter that changes with the avatar. So an app can cache these URLs.  With `autosave` false, the call only saves a temporary file and returns it in `data`.  Pass this value as `tmpFile` to `POST api/2.0/people/{userId}/photo/thumbnails` to choose the crop.  The profile does not change until that call succeeds.  Any signed-in user can call it for their own profile only.  A call for another profile gets 200 with `success` set to false.  With `autosave` true, the call changes data. You can repeat it with the same file.  The image must be PNG or JPEG and fit the image size limit.  The call reports every error in the body, with the status 200.  It sets `success` to false and puts the reason in `message`.  This covers a missing file, a wrong format, and a too large image.  So check `success`, not the status.  Raises the `user.updated` webhook only when `autosave` is true and the image is saved to the profile.
     * Responses:
     *  - 200: The upload result: on success the photo URLs or the temporary file name in data, and on failure success set to false with the reason in message
     *  - 401: Unauthorized
     *  - 429: Too Many Requests.
     *  - 500: Internal Server Error.
     *  - 400: Bad Request.
     *  - 502: Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *  - 503: Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON.
     *
     * REST API Reference for uploadMemberPhoto Operation
     * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-member-photo/
     *
     *
     * @param userId The profile whose avatar is uploaded, taken from the route. Either the ID of the account or its user name is  accepted, and it has to be the calling account, because a profile photo can only be changed by its owner.
     * @param file The image itself, sent as a multipart form field. It has to be a raster format the portal can read and stay  within the portal limit on image size; sending no file makes the operation answer with `success` false rather  than an error status.
     * @param autosave Set it to true to make the uploaded image the avatar right away. With the default false the image is only  stored as a temporary file whose name comes back in `data`, and it has to be passed to  `POST api/2.0/people/{userId}/photo/thumbnails` to take effect. (optional)
     * @return [FileUploadResultWrapper]
     */
    @Multipart
    @POST("api/2.0/people/{userId}/photo")
    suspend fun uploadMemberPhoto(@Path("userId") userId: kotlin.String, @Part file: MultipartBody.Part, @Part("autosave") autosave: kotlin.Boolean? = null): Response<FileUploadResultWrapper>

}
