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

import onlyoffice.docspace.api.sdk.models.AiEditorToolsList200ResponseToolsInner

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 
 *
 * @param tools The tools the editor may offer, flattened across every server.
 * @param prompt The system-prompt fragment the DocSpace tools ship for this catalog - the one the DocSpace chat appends to its own system prompt, such as the knowledge search's instructions. Empty when the tools have none or it could not be read.
 */


data class AiEditorToolsList200Response (

    @Json(name = "tools")
    val tools: kotlin.collections.List<AiEditorToolsList200ResponseToolsInner>,

    @Json(name = "prompt")
    val prompt: kotlin.String

) {


}

