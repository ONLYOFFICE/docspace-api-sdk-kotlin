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

import onlyoffice.docspace.api.sdk.models.QuotaUsageDto
import onlyoffice.docspace.api.sdk.models.TenantIndustry
import onlyoffice.docspace.api.sdk.models.TenantOwnerDto
import onlyoffice.docspace.api.sdk.models.TenantWizardSettingsDto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Tenant information response
 *
 * @param created Gets the date and time when the tenant was created, in UTC.
 * @param domain Gets the tenant domain name.
 * @param industry Gets the industry type associated with the tenant.  Represents the business or organizational sector that the tenant operates in.
 * @param language Gets the language code of the tenant.
 * @param name Gets or sets the name of the tenant.
 * @param ownerId Gets the unique identifier of the tenant owner.
 * @param portalName Gets the portal alias name used to identify and access the tenant.  This is the subdomain or unique identifier portion of the portal URL.
 * @param status Gets the tenant status.
 * @param tenantId Gets the unique identifier of the tenant.
 * @param timeZoneId Gets or initializes the IANA time zone identifier for the tenant.
 * @param timeZoneName Gets the display name of the tenant's time zone.
 * @param customQuota Gets the custom quota value for the tenant in bytes.  Returns -1 if the quota is unlimited (when MaxTotalSize is long.MaxValue).  Returns the custom quota if it's enabled and less than or equal to the tariff's maximum total size.  Otherwise, returns the tariff's maximum total size.
 * @param mappedDomain Gets or initializes the custom domain name that is mapped to this tenant.
 * @param hostedRegion Gets or initializes the region where the tenant is hosted.
 * @param paymentId Gets or sets the unique identifier for the payment associated with the tenant.
 * @param partnerId Gets or initializes the identifier of the partner associated with the tenant.
 * @param quotaUsage Gets or sets the quota usage information for the tenant.  Contains details about storage, paid users, guests, rooms, AI rooms, and their respective limits.  Filled only when `portal/get` is called with `statistics` set to true; missing otherwise.
 * @param owner Gets or initializes the tenant owner information.  Filled only when `portal/get` is called with `statistics` set to true; missing otherwise.  Also missing if the account of the owner is not found.
 * @param wizardSettings Gets or initializes the wizard settings for the tenant.  Contains the completion status of the setup wizard and its date.  Filled only when `portal/get` is called with `statistics` set to true; missing otherwise.
 */


data class TenantResponseDto (

    @Json(name = "created")
    val created: java.time.OffsetDateTime,

    @Json(name = "domain")
    val domain: kotlin.String?,

    @Json(name = "industry")
    val industry: TenantIndustry,

    @Json(name = "language")
    val language: kotlin.String?,

    @Json(name = "name")
    val name: kotlin.String?,

    @Json(name = "ownerId")
    val ownerId: java.util.UUID,

    @Json(name = "portalName")
    val portalName: kotlin.String?,

    @Json(name = "status")
    val status: kotlin.String?,

    @Json(name = "tenantId")
    val tenantId: kotlin.Int,

    @Json(name = "timeZoneId")
    val timeZoneId: kotlin.String?,

    @Json(name = "timeZoneName")
    val timeZoneName: kotlin.String?,

    @Json(name = "customQuota")
    val customQuota: kotlin.Long,

    @Json(name = "mappedDomain")
    val mappedDomain: kotlin.String? = null,

    @Json(name = "hostedRegion")
    val hostedRegion: kotlin.String? = null,

    @Json(name = "paymentId")
    val paymentId: kotlin.String? = null,

    @Json(name = "partnerId")
    val partnerId: kotlin.String? = null,

    @Json(name = "quotaUsage")
    val quotaUsage: QuotaUsageDto? = null,

    @Json(name = "owner")
    val owner: TenantOwnerDto? = null,

    @Json(name = "wizardSettings")
    val wizardSettings: TenantWizardSettingsDto? = null

) {


}

