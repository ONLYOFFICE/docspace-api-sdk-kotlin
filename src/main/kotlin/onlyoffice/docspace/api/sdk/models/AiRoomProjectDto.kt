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

import onlyoffice.docspace.api.sdk.models.LogoDto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * An AI agent that uses a knowledge base or a skill set as a source.
 *
 * @param id ID of the agent, the `id` that the AI agent calls take, such as `GET api/2.0/files/rooms/{id}/sources`.
 * @param title Agent title.
 * @param logo The addresses of the agent logo in four sizes, together with the colour and the built-in cover that are  drawn when no logo was uploaded. An agent without a logo answers with four empty addresses rather than with  null.
 */


data class AiRoomProjectDto (

    @Json(name = "id")
    val id: kotlin.Int,

    @Json(name = "title")
    val title: kotlin.String?,

    @Json(name = "logo")
    val logo: LogoDto? = null

) {


}

