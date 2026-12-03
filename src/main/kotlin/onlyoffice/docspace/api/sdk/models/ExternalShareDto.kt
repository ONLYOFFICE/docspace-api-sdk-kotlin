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

package onlyoffice.docspace.api.sdk.models

import onlyoffice.docspace.api.sdk.models.ExternalShareStatus
import onlyoffice.docspace.api.sdk.models.FileEntryType

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The outcome of validating an external share link and the entry it points at.
 *
 * @param status How validating the link went. It is the first field to read: a refused link is reported here with the answer  still arriving as a success. A link that resolved describes both the entry and the link, one that is waiting  for its password describes only the entry (for a link of an item in a private room, only to a member of the  room), and one that failed outright leaves the rest of the object empty.
 * @param tenantId The portal the link belongs to, which matters for a client that works with more than one. It stays 0 for a  link that did not resolve.
 * @param shared True when the entry now sits in the calling account's own lists - it was already shared with that account, or  resolving the link has just put it there. It stays false for a visitor browsing without an account, who  reaches the entry through the link alone.
 * @param linkId The link the token belongs to, which is also the subject under which the link appears among the sharing rights  of the entry. It is an empty identifier when the link did not resolve.
 * @param isAuthenticated Whether the request carried a signed-in account. It says nothing about that account's rights on the entry, so  it must not be read as permission - it is false for every anonymous visitor and true for any member, even one  who is a stranger to the room.
 * @param id The identifier of the room, folder or file the link points at, always rendered as a string even where the  portal stores it as a number. It is null when the link could not be resolved, and while a link of an item in  a private room waits for its proof, unless the caller is a member of the room.
 * @param title The title of the entry the link points at, which the visitor gets before they are let in. It is null when the  link could not be resolved, and while a link of an item in a private room waits for its proof, unless the  caller is a member of the room.
 * @param type Whether the link points at a folder - a room counts as one - or at a single file. It is null when the link  could not be resolved, and while a link of an item in a private room waits for its proof, unless the caller  is a member of the room.
 * @param entityId The identifier of the entry that was asked about through the request's file or folder parameter, echoed back  once it was found under the link's target. It is null when nothing was asked about, when the entry lies  outside what the link opens, and while a link of an item in a private room waits for its proof, unless the  caller is a member of the room.
 * @param entityTitle The title of that entry, null under the same conditions as its identifier.
 * @param entityType Whether that entry is a folder or a file, null under the same conditions as its identifier.
 * @param isRoom True when the link opens a whole room rather than one entry inside it. It is null for a link to a file, for a  link that did not resolve, and while a link of an item in a private room waits for its proof, unless the  caller is a member of the room.
 * @param isRoomMember Whether the signed-in caller already has rights of their own on the room that holds the entry, as opposed to  reaching it through this link. It is false for an anonymous visitor and for a member who has never been  invited.
 * @param isPrivate True when the link belongs to an item of a private room. Such a link opens only against a proof sent to  `POST api/2.0/files/share/{key}/password`, never against an ordinary password. The field is absent for other  links.
 * @param passwordRequired For a link of an item of a private room: true when the visitor has to type a password to derive the proof,  false when the address alone gives it. The field is absent for other links.
 * @param linkPrivateKeyEnc The private key of the link, sealed under the link's secret, as the creator's browser stored it. It is present  only in the answer to the request whose proof opened the link; the server cannot open it.
 */


data class ExternalShareDto (

    @Json(name = "status")
    val status: ExternalShareStatus,

    @Json(name = "tenantId")
    val tenantId: kotlin.Int,

    @Json(name = "shared")
    val shared: kotlin.Boolean,

    @Json(name = "linkId")
    val linkId: java.util.UUID,

    @Json(name = "isAuthenticated")
    val isAuthenticated: kotlin.Boolean,

    @Json(name = "id")
    val id: kotlin.String? = null,

    @Json(name = "title")
    val title: kotlin.String? = null,

    @Json(name = "type")
    val type: FileEntryType? = null,

    @Json(name = "entityId")
    val entityId: kotlin.String? = null,

    @Json(name = "entityTitle")
    val entityTitle: kotlin.String? = null,

    @Json(name = "entityType")
    val entityType: FileEntryType? = null,

    @Json(name = "isRoom")
    val isRoom: kotlin.Boolean? = null,

    @Json(name = "isRoomMember")
    val isRoomMember: kotlin.Boolean? = null,

    @Json(name = "isPrivate")
    val isPrivate: kotlin.Boolean? = null,

    @Json(name = "passwordRequired")
    val passwordRequired: kotlin.Boolean? = null,

    @Json(name = "linkPrivateKeyEnc")
    val linkPrivateKeyEnc: kotlin.String? = null

) {


}

