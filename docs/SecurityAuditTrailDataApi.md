# AuditTrailDataApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createAuditTrailReport**](SecurityAuditTrailDataApi.md#createAuditTrailReport) | **POST** api/2.0/security/audit/events/report | Start audit trail report |
| [**getAuditEventsByFilter**](SecurityAuditTrailDataApi.md#getAuditEventsByFilter) | **GET** api/2.0/security/audit/events/filter | Get filtered audit events |
| [**getAuditSettings**](SecurityAuditTrailDataApi.md#getAuditSettings) | **GET** api/2.0/security/audit/settings/lifetime | Get audit lifetime settings |
| [**getAuditTrailMappers**](SecurityAuditTrailDataApi.md#getAuditTrailMappers) | **GET** api/2.0/security/audit/mappers | Get audit trail mappers |
| [**getAuditTrailReport**](SecurityAuditTrailDataApi.md#getAuditTrailReport) | **GET** api/2.0/security/audit/events/report | Get audit trail report status |
| [**getAuditTrailTypes**](SecurityAuditTrailDataApi.md#getAuditTrailTypes) | **GET** api/2.0/security/audit/types | Get audit trail types |
| [**getLastAuditEvents**](SecurityAuditTrailDataApi.md#getLastAuditEvents) | **GET** api/2.0/security/audit/events/last | Get recent audit events |
| [**setAuditSettings**](SecurityAuditTrailDataApi.md#setAuditSettings) | **POST** api/2.0/security/audit/settings/lifetime | Set audit lifetime settings |
| [**terminateAuditTrailReport**](SecurityAuditTrailDataApi.md#terminateAuditTrailReport) | **DELETE** api/2.0/security/audit/events/report | Terminate audit trail report |



<a id="createAuditTrailReport"></a>
# **createAuditTrailReport**
> DocumentBuilderTaskWrapper createAuditTrailReport (AuditReportFormat format, java.time.OffsetDateTime from, java.time.OffsetDateTime to)

Starts a background job that builds an audit trail report of the portal, and returns the job state. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In  a cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. Without `from` and `to`, the report covers the audit trail  lifetime of `GET api/2.0/security/audit/settings/lifetime`, up to now. The  call moves an earlier `from` to the start of the lifetime and a future `to` to now. It ignores the other  filters of `GET api/2.0/security/audit/events/filter`. The call queues work. Repeat  `GET api/2.0/security/audit/events/report` until `isCompleted` is true. The portal saves the file in the  caller's My documents section. An XLSX report keeps at most 200,000 of the most recent events by default, and  fewer for long events. Its header says how many events it left out. A CSV report has every event of the  period. If a CSV file is too large for the editor, `resultFileUrl` downloads it instead of opening it. Each  caller has one job per report kind. While the job runs, a repeated call returns that job and starts no second  one. After the job ends, a repeated call builds a new file. To cancel the job, use  `DELETE api/2.0/security/audit/events/report`. The call returns 400 if the period ends before it starts or  lies entirely outside the lifetime.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-audit-trail-report/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **format** | [**AuditReportFormat**](.md)| The format the report file is written in: a spreadsheet workbook, which is the default, or a comma-separated  text file. | [optional] [enum: 0, 1] |
| **from** | **java.time.OffsetDateTime**| The earliest moment a reported event may have been recorded at, read as a UTC instant. | [optional] |
| **to** | **java.time.OffsetDateTime**| The latest moment a reported event may have been recorded at, read as a UTC instant in the same way as `from`. | [optional] |

### Return type

[**DocumentBuilderTaskWrapper**](DocumentBuilderTaskWrapper.md)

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
val webService = apiClient.createWebservice(AuditTrailDataApi::class.java)
val format : AuditReportFormat = Xlsx // AuditReportFormat | The format the report file is written in: a spreadsheet workbook, which is the default, or a comma-separated  text file.
val from : java.time.OffsetDateTime = 2026-09-01T00:00:00Z // java.time.OffsetDateTime | The earliest moment a reported event may have been recorded at, read as a UTC instant.
val to : java.time.OffsetDateTime = 2026-09-30T23:59:59Z // java.time.OffsetDateTime | The latest moment a reported event may have been recorded at, read as a UTC instant in the same way as `from`.

launch(Dispatchers.IO) {
    val result : DocumentBuilderTaskWrapper = webService.createAuditTrailReport(format, from, to)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAuditEventsByFilter"></a>
# **getAuditEventsByFilter**
> AuditEventArrayWrapper getAuditEventsByFilter (java.util.UUID userId, LocationType moduleType, ActionType actionType, MessageAction action, EntryType entryType, kotlin.String target, java.time.OffsetDateTime from, java.time.OffsetDateTime to, kotlin.Int count, kotlin.Int startIndex)

Returns the audit events of the portal that match the query filters, newest first. You can filter by user,  module, action, action type, entry type, target, and period. An omitted filter matches everything. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  Without the audit option of the pricing plan, the call ignores the filters. It then returns the 20 most  recent events. In a cloud installation, the call returns 402 if the login history and audit trail section is turned  off. The call is read-only. To get the filter values, use `GET api/2.0/security/audit/types` and  `GET api/2.0/security/audit/mappers`. If `action` is set, the call matches only that action and ignores  `moduleType` and `actionType`. With `action`, the call matches `target` exactly. With `entryType`, it keeps  the events whose `target` contains the value. It ignores `entryType` without `target`, and `target` without  `action` or `entryType`. The call applies the filters first and the page  window after them. So a full page means more matching events may exist, and there is no total count. The audit  trail lifetime does not limit this call. Without `from`, it returns events back to the oldest one the portal  stores. The call returns 400 for a parameter of the wrong type, a `count` out of range, or an invalid date.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-events-by-filter/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **java.util.UUID**| The user who performed the action, given by portal user ID. Leave it at the empty GUID to keep the events of  every user. | [optional] |
| **moduleType** | [**LocationType**](.md)| The module the recorded action belongs to, spelled as `GET api/2.0/security/audit/types` lists it under  `moduleTypes`. `GET api/2.0/security/audit/mappers` shows which module records which action. The default  value keeps every module. | [optional] [enum: 0, 1, 2, 3, 27, 29, 30, 31] |
| **actionType** | [**ActionType**](.md)| The kind of change the action made, spelled as `GET api/2.0/security/audit/types` lists it under  `actionTypes`. The default value keeps every kind. | [optional] [enum: 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19] |
| **action** | [**MessageAction**](.md)| The exact action recorded, spelled as the `messageAction` of `GET api/2.0/security/audit/mappers`. Naming  one narrows the answer to that single action and overrides `moduleType` and `actionType`, which stop  narrowing anything once it is set. | [optional] [enum: 1000, 1001, 1002, 1003, 1004, 1005, 1006, 1007, 1008, 1009, 1010, 1011, 1012, 1013, 1014, 1015, 1016, 1017, 1018, 1019, 1020, 1021, 1022, 1023, 1024, 1025, 1026, 1027, 1028, 1029, 4000, 4001, 4002, 4003, 4004, 4005, 4006, 4007, 4008, 4009, 4010, 4011, 4012, 4013, 4014, 4015, 4016, 4017, 4018, 4019, 4020, 4021, 4022, 4023, 4024, 4025, 4026, 4027, 4028, 4029, 4030, 4031, 4032, 4033, 4034, 4035, 4036, 4037, 5000, 5001, 5002, 5003, 5004, 5005, 5006, 5007, 5008, 5009, 5010, 5011, 5012, 5013, 5014, 5015, 5016, 5017, 5018, 5019, 5020, 5021, 5022, 5023, 5024, 5025, 5026, 5027, 5028, 5029, 5030, 5031, 5032, 5033, 5034, 5035, 5036, 5037, 5038, 5039, 5040, 5041, 5042, 5043, 5044, 5045, 5046, 5047, 5048, 5049, 5050, 5053, 5054, 5055, 5056, 5057, 5058, 5059, 5060, 5061, 5062, 5063, 5064, 5065, 5066, 5068, 5069, 5070, 5071, 5072, 5073, 5074, 5075, 5076, 5077, 5078, 5079, 5080, 5081, 5082, 5083, 5084, 5085, 5086, 5087, 5088, 5089, 5090, 5091, 5092, 5093, 5094, 5095, 5096, 5097, 5098, 5099, 5100, 5101, 5102, 5103, 5104, 5105, 5106, 5107, 5108, 5109, 5110, 5111, 5112, 5113, 5114, 5115, 5116, 5117, 5118, 5119, 5120, 5121, 5122, 5123, 5124, 5125, 5126, 5127, 5128, 5129, 5130, 5131, 5132, 5133, 5150, 5151, 5152, 5153, 5154, 5155, 5156, 5157, 5158, 5159, 5160, 5161, 5162, 5163, 5164, 5165, 5166, 5167, 5168, 5169, 5170, 5171, 5172, 5173, 5174, 5201, 5202, 5203, 5204, 5205, 5206, 5207, 5208, 5209, 5300, 5301, 5302, 5303, 5304, 5305, 5306, 5307, 5308, 5309, 5501, 5502, 5503, 6000, 6001, 6002, 6003, 6004, 6005, 6006, 6007, 6008, 6009, 6010, 6011, 6012, 6013, 6014, 6015, 6016, 6017, 6018, 6019, 6020, 6021, 6022, 6023, 6024, 6025, 6026, 6027, 6028, 6029, 6030, 6031, 6032, 6033, 6034, 6035, 6036, 6037, 6038, 6039, 6040, 6041, 6042, 6043, 6044, 6045, 6046, 6047, 6048, 6049, 6050, 6051, 6052, 6053, 6054, 6055, 6056, 6057, 6058, 6059, 6060, 6061, 6062, 6063, 6064, 6065, 6066, 6067, 6068, 6069, 6070, 6071, 6072, 6073, 6074, 6075, 6076, 6077, 6078, 6079, 6080, 6081, 6082, 6083, 6084, 6085, 6086, 6087, 6088, 6089, 6090, 6091, 6092, 6093, 6094, 6095, 6096, 6097, 6098, 6099, 6100, 6101, 6102, 6103, 6104, 6105, 6106, 6107, 6108, 6109, 6110, 6111, 6112, 6113, 6114, 6115, 6116, 6117, 6119, 6120, 6121, 6122, 6123, 6124, 6125, 6126, 6127, 6130, 6131, 7000, 7001, 7002, 7003, 7004, 7005, 9901, 9902, 9903, 9904, 9905, 9906, 9907, 9908, 9909, -1] |
| **entryType** | [**EntryType**](.md)| The kind of object the action was performed on, spelled as `GET api/2.0/security/audit/types` lists it under  `entryTypes`. Pair it with `target` to filter by object without pinning a single action. | [optional] [enum: 0, 1, 2, 23, 24, 25, 26, 27] |
| **target** | **kotlin.String**| The object the action was performed on, as the audit trail recorded it - a file name, a user account, a room  title. It is matched in full and exactly as stored, so it narrows the answer only when `action` or  `entryType` is set as well. | [optional] |
| **from** | **java.time.OffsetDateTime**| The earliest moment an event may have been recorded at, read as a UTC instant. The `date` of the events that  come back is in the portal time zone instead, so the two do not line up on a portal that is not on UTC. | [optional] |
| **to** | **java.time.OffsetDateTime**| The latest moment an event may have been recorded at, read as a UTC instant in the same way as `from`. | [optional] |
| **count** | **kotlin.Int**| How many events one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them; a full page means there may be further matches beyond it. | [optional] |
| **startIndex** | **kotlin.Int**| How many matching events to skip before the page begins, counting from the newest. Advance it by `count` to  walk backwards through the trail. | [optional] |

### Return type

[**AuditEventArrayWrapper**](AuditEventArrayWrapper.md)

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
val webService = apiClient.createWebservice(AuditTrailDataApi::class.java)
val userId : java.util.UUID = 00000000-0000-0000-0000-000000000001 // java.util.UUID | The user who performed the action, given by portal user ID. Leave it at the empty GUID to keep the events of  every user.
val moduleType : LocationType = Files // LocationType | The module the recorded action belongs to, spelled as `GET api/2.0/security/audit/types` lists it under  `moduleTypes`. `GET api/2.0/security/audit/mappers` shows which module records which action. The default  value keeps every module.
val actionType : ActionType = Create // ActionType | The kind of change the action made, spelled as `GET api/2.0/security/audit/types` lists it under  `actionTypes`. The default value keeps every kind.
val action : MessageAction = FileCreated // MessageAction | The exact action recorded, spelled as the `messageAction` of `GET api/2.0/security/audit/mappers`. Naming  one narrows the answer to that single action and overrides `moduleType` and `actionType`, which stop  narrowing anything once it is set.
val entryType : EntryType = File // EntryType | The kind of object the action was performed on, spelled as `GET api/2.0/security/audit/types` lists it under  `entryTypes`. Pair it with `target` to filter by object without pinning a single action.
val target : kotlin.String = document.docx // kotlin.String | The object the action was performed on, as the audit trail recorded it - a file name, a user account, a room  title. It is matched in full and exactly as stored, so it narrows the answer only when `action` or  `entryType` is set as well.
val from : java.time.OffsetDateTime = 2024-01-01T00:00:00Z // java.time.OffsetDateTime | The earliest moment an event may have been recorded at, read as a UTC instant. The `date` of the events that  come back is in the portal time zone instead, so the two do not line up on a portal that is not on UTC.
val to : java.time.OffsetDateTime = 2024-01-31T23:59:59Z // java.time.OffsetDateTime | The latest moment an event may have been recorded at, read as a UTC instant in the same way as `from`.
val count : kotlin.Int = 100 // kotlin.Int | How many events one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them; a full page means there may be further matches beyond it.
val startIndex : kotlin.Int = 0 // kotlin.Int | How many matching events to skip before the page begins, counting from the newest. Advance it by `count` to  walk backwards through the trail.

launch(Dispatchers.IO) {
    val result : AuditEventArrayWrapper = webService.getAuditEventsByFilter(userId, moduleType, actionType, action, entryType, target, from, to, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAuditSettings"></a>
# **getAuditSettings**
> TenantAuditSettingsWrapper getAuditSettings ()

Returns the lifetimes of the login history and the audit trail, in days. The portal deletes login events older  than the login history lifetime. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login history  and audit trail section is turned off. The call does not need the audit option of the pricing plan. The call  is read-only. The audit trail lifetime sets how far `GET api/2.0/security/audit/events/last` and the audit  trail report look back. The login history lifetime does the same for the login history report. The audit  trail lifetime deletes no events and does not limit `GET api/2.0/security/audit/events/filter`. The  installation decides how long it stores audit events. To change the lifetimes, use  `POST api/2.0/security/audit/settings/lifetime`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-settings/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**TenantAuditSettingsWrapper**](TenantAuditSettingsWrapper.md)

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
val webService = apiClient.createWebservice(AuditTrailDataApi::class.java)

launch(Dispatchers.IO) {
    val result : TenantAuditSettingsWrapper = webService.getAuditSettings()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAuditTrailMappers"></a>
# **getAuditTrailMappers**
> AuditTrailProductArrayWrapper getAuditTrailMappers (ProductType productType, LocationType moduleType)

Returns the audit actions as a tree of products, their modules, and the actions each module records. Pass  `productType` to keep one product, and `moduleType` to keep one module in each product. Omit both to get the  whole tree. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. The call needs neither the audit option of the pricing plan nor the login history and audit  trail section. The call is read-only. Each action has `messageAction`, the value of the `action` filter of  `GET api/2.0/security/audit/events/filter`. Its `actionType` and `entity` are the values of the `actionType`  and `entryType` filters there. If no product matches `productType`, the call returns an empty list, not an  error. If no module matches `moduleType`, the call returns the products with empty module lists. For flat  lists of the same names, use `GET api/2.0/security/audit/types`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-mappers/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **productType** | [**ProductType**](.md)| The product to keep, spelled as `GET api/2.0/security/audit/types` lists it under `productTypes`. Omitting  it keeps every product; a value no product matches yields an empty list rather than an error. | [optional] [enum: 2, 3, 7, 8] |
| **moduleType** | [**LocationType**](.md)| The module to keep inside the products that survive `productType`, spelled as  `GET api/2.0/security/audit/types` lists it under `moduleTypes`. Omitting it keeps every module of those  products. | [optional] [enum: 0, 1, 2, 3, 27, 29, 30, 31] |

### Return type

[**AuditTrailProductArrayWrapper**](AuditTrailProductArrayWrapper.md)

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
val webService = apiClient.createWebservice(AuditTrailDataApi::class.java)
val productType : ProductType = Documents // ProductType | The product to keep, spelled as `GET api/2.0/security/audit/types` lists it under `productTypes`. Omitting  it keeps every product; a value no product matches yields an empty list rather than an error.
val moduleType : LocationType = Files // LocationType | The module to keep inside the products that survive `productType`, spelled as  `GET api/2.0/security/audit/types` lists it under `moduleTypes`. Omitting it keeps every module of those  products.

launch(Dispatchers.IO) {
    val result : AuditTrailProductArrayWrapper = webService.getAuditTrailMappers(productType, moduleType)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAuditTrailReport"></a>
# **getAuditTrailReport**
> DocumentBuilderTaskWrapper getAuditTrailReport ()

Returns the state of the caller's audit trail report job. This is the call to poll after  `POST api/2.0/security/audit/events/report`. Repeat it until `isCompleted` is true. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In a  cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. The call is read-only and shows only the caller's own  job, never the report of another admin. The login history report has its own status call,  `GET api/2.0/security/audit/login/report`. An empty answer means the caller has no audit trail report job.  After a failed build, `error` holds the failure message. After a successful build, `resultFileId`,  `resultFileName`, and `resultFileUrl` describe the file. The portal saves the file in the caller's My  documents section. After the next report of this kind starts, the call no longer shows the finished job.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-report/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**DocumentBuilderTaskWrapper**](DocumentBuilderTaskWrapper.md)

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
val webService = apiClient.createWebservice(AuditTrailDataApi::class.java)

launch(Dispatchers.IO) {
    val result : DocumentBuilderTaskWrapper = webService.getAuditTrailReport()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getAuditTrailTypes"></a>
# **getAuditTrailTypes**
> AuditTrailTypesWrapper getAuditTrailTypes ()

Returns the names that the audit filters accept, as five flat lists. The lists are `actions`, `actionTypes`,  `productTypes`, `moduleTypes`, and `entryTypes`. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get 403. The call needs neither the audit option of the pricing  plan nor the login history and audit trail section. The call is read-only and takes no parameters. The names  change only with the portal version, so you can read them once and reuse them. Send them as the filter values  of `GET api/2.0/security/audit/events/filter` and `GET api/2.0/security/audit/login/filter`. To see which  module records which action, use `GET api/2.0/security/audit/mappers`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-types/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**AuditTrailTypesWrapper**](AuditTrailTypesWrapper.md)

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
val webService = apiClient.createWebservice(AuditTrailDataApi::class.java)

launch(Dispatchers.IO) {
    val result : AuditTrailTypesWrapper = webService.getAuditTrailTypes()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getLastAuditEvents"></a>
# **getLastAuditEvents**
> AuditEventArrayWrapper getLastAuditEvents ()

Returns the 20 most recent audit events of the portal, newest first. Audit events record what members created,  changed, deleted, shared, or set. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login  history and audit trail section is turned off. The call is read-only. It looks back  only as far as the audit trail lifetime of `GET api/2.0/security/audit/settings/lifetime`. In `actionText`,  the call cuts every inserted value to 50 characters. An empty list means the portal recorded no audit events  in that period. To filter by user, module, action, or period, use `GET api/2.0/security/audit/events/filter`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-last-audit-events/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**AuditEventArrayWrapper**](AuditEventArrayWrapper.md)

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
val webService = apiClient.createWebservice(AuditTrailDataApi::class.java)

launch(Dispatchers.IO) {
    val result : AuditEventArrayWrapper = webService.getLastAuditEvents()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="setAuditSettings"></a>
# **setAuditSettings**
> TenantAuditSettingsWrapper setAuditSettings (TenantAuditSettingsRequestDto tenantAuditSettingsRequestDto)

Sets the lifetimes of the login history and the audit trail, in days, and returns the stored values.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. In a cloud installation, the call returns 402 if the pricing plan has no audit option. It also  returns 402 if the login history and audit trail section is turned off. The call changes data and replaces  both values. So send both in `settings`, with the current value for the one that stays. To read the current  values, use `GET api/2.0/security/audit/settings/lifetime`. You can repeat the call with the same body. The  change takes effect immediately for `GET api/2.0/security/audit/events/last` and for both reports. A shorter  login history lifetime lets the daily cleanup permanently delete older login events. A shorter audit trail  lifetime deletes nothing. Older audit events stay in `GET api/2.0/security/audit/events/filter`. They return  to the recent events and the report when the lifetime grows. The call  returns 400 if the body has no `settings` or a lifetime is outside 1 to 180 days. It then saves neither value.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/set-audit-settings/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **tenantAuditSettingsRequestDto** | [**TenantAuditSettingsRequestDto**](TenantAuditSettingsRequestDto.md)|  | [optional] |

### Return type

[**TenantAuditSettingsWrapper**](TenantAuditSettingsWrapper.md)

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
val webService = apiClient.createWebservice(AuditTrailDataApi::class.java)
val tenantAuditSettingsRequestDto : TenantAuditSettingsRequestDto =  // TenantAuditSettingsRequestDto | 

launch(Dispatchers.IO) {
    val result : TenantAuditSettingsWrapper = webService.setAuditSettings(tenantAuditSettingsRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="terminateAuditTrailReport"></a>
# **terminateAuditTrailReport**
> void terminateAuditTrailReport ()

Cancels the caller's audit trail report job and removes it from the queue. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. In a cloud installation,  the call returns 402 if the pricing plan has no audit option. It also returns 402 if the login history and  audit trail section is turned off. The call queues the cancellation for the service that builds reports. So a  200 response means that the service got the request, not that the job has stopped. To check, repeat  `GET api/2.0/security/audit/events/report` until it returns an empty answer. The call affects only the  caller's own audit trail report. To cancel the login history report, use  `DELETE api/2.0/security/audit/login/report`. You can repeat the call, and a call with no running job is not  an error. A job cancelled before it saved the file leaves nothing in My documents. To build the report again,  use `POST api/2.0/security/audit/events/report`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-audit-trail-report/).

### Parameters
This endpoint does not need any parameter.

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
val webService = apiClient.createWebservice(AuditTrailDataApi::class.java)

launch(Dispatchers.IO) {
    webService.terminateAuditTrailReport()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

