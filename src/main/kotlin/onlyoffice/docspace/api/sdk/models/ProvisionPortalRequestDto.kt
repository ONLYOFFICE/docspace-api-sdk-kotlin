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

import onlyoffice.docspace.api.sdk.models.ProvisionProviderDto
import onlyoffice.docspace.api.sdk.models.RecaptchaType
import onlyoffice.docspace.api.sdk.models.TenantStatus

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The request parameters for provisioning a portal with an OAuth provider.
 *
 * @param provisionProvider The OAuth provider configuration.
 * @param portalName The portal name.
 * @param tenantId The tenant ID.
 * @param affiliateId The affiliate ID.
 * @param partnerId The partner ID.
 * @param campaign The portal campaign.
 * @param firstName The first name of the portal owner.
 * @param email The email address of the portal owner.
 * @param industry The tenant industry.
 * @param language The portal language.
 * @param lastName The last name of the portal owner.
 * @param module The name for the storage module to be configured.
 * @param password The password of the portal owner.
 * @param passwordHash The password hash.
 * @param phone The phone numberr of the portal owner.
 * @param recaptchaResponse The user's response to the CAPTCHA challenge.
 * @param recaptchaType The type of CAPTCHA validation used.
 * @param region The portal region.
 * @param awsRegion The portal AWS region.
 * @param status The tenant status.
 * @param skipWelcome Specifies whether to send the welcome email to the user or not.
 * @param timeZoneName The portal time zone name.
 * @param spam Specifies if the ONLYOFFICE newsletter is allowed or not.
 * @param calls Specifies if the calls are available for the current tenant or not.
 * @param appKey The application key.
 * @param limitedAccessSpace Specifies whether the access to the space management is limited or not.
 * @param thirdPartyProfile The serialized third party profile.
 * @param provider The type of authentication provider (e.g., internal, Google, Azure).
 * @param accessToken The access token used for authentication with external providers.
 * @param codeOAuth The authorization code used for obtaining OAuth tokens.
 */


data class ProvisionPortalRequestDto (

    @Json(name = "provisionProvider")
    val provisionProvider: ProvisionProviderDto,

    @Json(name = "portalName")
    val portalName: kotlin.String? = null,

    @Json(name = "tenantId")
    val tenantId: kotlin.Int? = null,

    @Json(name = "affiliateId")
    val affiliateId: kotlin.String? = null,

    @Json(name = "partnerId")
    val partnerId: kotlin.String? = null,

    @Json(name = "campaign")
    val campaign: kotlin.String? = null,

    @Json(name = "firstName")
    val firstName: kotlin.String? = null,

    @Json(name = "email")
    val email: kotlin.String? = null,

    @Json(name = "industry")
    val industry: kotlin.Int? = null,

    @Json(name = "language")
    val language: kotlin.String? = null,

    @Json(name = "lastName")
    val lastName: kotlin.String? = null,

    @Json(name = "module")
    val module: kotlin.String? = null,

    @Json(name = "password")
    val password: kotlin.String? = null,

    @Json(name = "passwordHash")
    val passwordHash: kotlin.String? = null,

    @Json(name = "phone")
    val phone: kotlin.String? = null,

    @Json(name = "recaptchaResponse")
    val recaptchaResponse: kotlin.String? = null,

    @Json(name = "recaptchaType")
    val recaptchaType: RecaptchaType? = null,

    @Json(name = "region")
    val region: kotlin.String? = null,

    @Json(name = "awsRegion")
    val awsRegion: kotlin.String? = null,

    @Json(name = "status")
    val status: TenantStatus? = null,

    @Json(name = "skipWelcome")
    val skipWelcome: kotlin.Boolean? = null,

    @Json(name = "timeZoneName")
    val timeZoneName: kotlin.String? = null,

    @Json(name = "spam")
    val spam: kotlin.Boolean? = null,

    @Json(name = "calls")
    val calls: kotlin.Boolean? = null,

    @Json(name = "appKey")
    val appKey: kotlin.String? = null,

    @Json(name = "limitedAccessSpace")
    val limitedAccessSpace: kotlin.Boolean? = null,

    @Json(name = "thirdPartyProfile")
    val thirdPartyProfile: kotlin.String? = null,

    @Json(name = "provider")
    val provider: kotlin.String? = null,

    @Json(name = "accessToken")
    val accessToken: kotlin.String? = null,

    @Json(name = "codeOAuth")
    val codeOAuth: kotlin.String? = null

) {


}

