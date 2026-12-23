# LoginHistoryApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createLoginHistoryReport**](SecurityLoginHistoryApi.md#createLoginHistoryReport) | **POST** api/2.0/security/audit/login/report | Start login history report |
| [**getLastLoginEvents**](SecurityLoginHistoryApi.md#getLastLoginEvents) | **GET** api/2.0/security/audit/login/last | Get recent login events |
| [**getLoginEventsByFilter**](SecurityLoginHistoryApi.md#getLoginEventsByFilter) | **GET** api/2.0/security/audit/login/filter | Get filtered login events |
| [**getLoginHistoryReport**](SecurityLoginHistoryApi.md#getLoginHistoryReport) | **GET** api/2.0/security/audit/login/report | Get login history report status |
| [**terminateLoginHistoryReport**](SecurityLoginHistoryApi.md#terminateLoginHistoryReport) | **DELETE** api/2.0/security/audit/login/report | Terminate login history report |



<a id="createLoginHistoryReport"></a>
# **createLoginHistoryReport**
> DocumentBuilderTaskWrapper createLoginHistoryReport (AuditReportFormat format, java.time.OffsetDateTime from, java.time.OffsetDateTime to)

Starts a background job that builds a login history report of the portal, and returns the job state. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In  a cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. Without `from` and `to`, the report covers the login  history lifetime of `GET api/2.0/security/audit/settings/lifetime`, up to now.  The call moves an earlier `from` to the start of the lifetime and a future `to` to now. It ignores the other  filters of `GET api/2.0/security/audit/login/filter`. The call queues work. Repeat  `GET api/2.0/security/audit/login/report` until `isCompleted` is true. The portal saves the file in the  caller's My documents section. An XLSX report keeps at most 200,000 of the most recent events by default, and  fewer for long events. Its header says how many events it left out. A CSV report has every event of the  period. If a CSV file is too large for the editor, `resultFileUrl` downloads it instead of opening it. Each  caller has one job per report kind. While the job runs, a repeated call returns that job and starts no second  one. After the job ends, a repeated call builds a new file. To cancel the job, use  `DELETE api/2.0/security/audit/login/report`. The call returns 400 if the period ends before it starts or lies  entirely outside the lifetime.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-login-history-report/).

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
val webService = apiClient.createWebservice(LoginHistoryApi::class.java)
val format : AuditReportFormat = Xlsx // AuditReportFormat | The format the report file is written in: a spreadsheet workbook, which is the default, or a comma-separated  text file.
val from : java.time.OffsetDateTime = 2026-09-01T00:00:00Z // java.time.OffsetDateTime | The earliest moment a reported event may have been recorded at, read as a UTC instant.
val to : java.time.OffsetDateTime = 2026-09-30T23:59:59Z // java.time.OffsetDateTime | The latest moment a reported event may have been recorded at, read as a UTC instant in the same way as `from`.

launch(Dispatchers.IO) {
    val result : DocumentBuilderTaskWrapper = webService.createLoginHistoryReport(format, from, to)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getLastLoginEvents"></a>
# **getLastLoginEvents**
> LoginEventArrayWrapper getLastLoginEvents ()

Returns the 20 most recent login events of the portal, newest first. The list includes successful sign-ins,  sign-outs, and failed attempts. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login  history and audit trail section is turned off. The call is read-only. In `actionText`, the call cuts every  inserted value to 50 characters. An empty list means the portal has recorded no login events. To filter by  user, action, or period, or to page through the history, use `GET api/2.0/security/audit/login/filter`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-last-login-events/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**LoginEventArrayWrapper**](LoginEventArrayWrapper.md)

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
val webService = apiClient.createWebservice(LoginHistoryApi::class.java)

launch(Dispatchers.IO) {
    val result : LoginEventArrayWrapper = webService.getLastLoginEvents()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getLoginEventsByFilter"></a>
# **getLoginEventsByFilter**
> LoginEventArrayWrapper getLoginEventsByFilter (java.util.UUID userId, MessageAction action, java.time.OffsetDateTime from, java.time.OffsetDateTime to, kotlin.Int count, kotlin.Int startIndex)

Returns the login events of the portal that match the query filters, newest first. You can filter by user,  login action, and period. An omitted filter matches everything. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. Without the audit option of the  pricing plan, the call ignores the filters. It then returns the 20 most recent events. In a cloud installation,  the call returns 402 if the login history and audit trail section is turned off. The call is read-only. It applies the filters first and the  page window of `startIndex` and `count` after them. So a full page means more matching events may exist, and  there is no total count. To get the values of `action`, use `GET api/2.0/security/audit/types`. The call  returns 400 for a parameter of the wrong type, a `count` out of range, or an invalid date.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-login-events-by-filter/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **java.util.UUID**| The user whose sign-in attempts are kept, given by portal user ID. Leave it at the empty GUID to keep the  events of every user. | [optional] |
| **action** | [**MessageAction**](.md)| The sign-in action recorded, spelled as `GET api/2.0/security/audit/types` lists it under `actions` - a  successful login, a failed one, a logout. The default value keeps every action. | [optional] [enum: 1000, 1001, 1002, 1003, 1004, 1005, 1006, 1007, 1008, 1009, 1010, 1011, 1012, 1013, 1014, 1015, 1016, 1017, 1018, 1019, 1020, 1021, 1022, 1023, 1024, 1025, 1026, 1027, 1028, 1029, 4000, 4001, 4002, 4003, 4004, 4005, 4006, 4007, 4008, 4009, 4010, 4011, 4012, 4013, 4014, 4015, 4016, 4017, 4018, 4019, 4020, 4021, 4022, 4023, 4024, 4025, 4026, 4027, 4028, 4029, 4030, 4031, 4032, 4033, 4034, 4035, 4036, 4037, 5000, 5001, 5002, 5003, 5004, 5005, 5006, 5007, 5008, 5009, 5010, 5011, 5012, 5013, 5014, 5015, 5016, 5017, 5018, 5019, 5020, 5021, 5022, 5023, 5024, 5025, 5026, 5027, 5028, 5029, 5030, 5031, 5032, 5033, 5034, 5035, 5036, 5037, 5038, 5039, 5040, 5041, 5042, 5043, 5044, 5045, 5046, 5047, 5048, 5049, 5050, 5053, 5054, 5055, 5056, 5057, 5058, 5059, 5060, 5061, 5062, 5063, 5064, 5065, 5066, 5068, 5069, 5070, 5071, 5072, 5073, 5074, 5075, 5076, 5077, 5078, 5079, 5080, 5081, 5082, 5083, 5084, 5085, 5086, 5087, 5088, 5089, 5090, 5091, 5092, 5093, 5094, 5095, 5096, 5097, 5098, 5099, 5100, 5101, 5102, 5103, 5104, 5105, 5106, 5107, 5108, 5109, 5110, 5111, 5112, 5113, 5114, 5115, 5116, 5117, 5118, 5119, 5120, 5121, 5122, 5123, 5124, 5125, 5126, 5127, 5128, 5129, 5130, 5131, 5132, 5133, 5150, 5151, 5152, 5153, 5154, 5155, 5156, 5157, 5158, 5159, 5160, 5161, 5162, 5163, 5164, 5165, 5166, 5167, 5168, 5169, 5170, 5171, 5172, 5173, 5174, 5201, 5202, 5203, 5204, 5205, 5206, 5207, 5208, 5209, 5300, 5301, 5302, 5303, 5304, 5305, 5306, 5307, 5308, 5309, 5501, 5502, 5503, 6000, 6001, 6002, 6003, 6004, 6005, 6006, 6007, 6008, 6009, 6010, 6011, 6012, 6013, 6014, 6015, 6016, 6017, 6018, 6019, 6020, 6021, 6022, 6023, 6024, 6025, 6026, 6027, 6028, 6029, 6030, 6031, 6032, 6033, 6034, 6035, 6036, 6037, 6038, 6039, 6040, 6041, 6042, 6043, 6044, 6045, 6046, 6047, 6048, 6049, 6050, 6051, 6052, 6053, 6054, 6055, 6056, 6057, 6058, 6059, 6060, 6061, 6062, 6063, 6064, 6065, 6066, 6067, 6068, 6069, 6070, 6071, 6072, 6073, 6074, 6075, 6076, 6077, 6078, 6079, 6080, 6081, 6082, 6083, 6084, 6085, 6086, 6087, 6088, 6089, 6090, 6091, 6092, 6093, 6094, 6095, 6096, 6097, 6098, 6099, 6100, 6101, 6102, 6103, 6104, 6105, 6106, 6107, 6108, 6109, 6110, 6111, 6112, 6113, 6114, 6115, 6116, 6117, 6119, 6120, 6121, 6122, 6123, 6124, 6125, 6126, 6127, 6130, 6131, 7000, 7001, 7002, 7003, 7004, 7005, 9901, 9902, 9903, 9904, 9905, 9906, 9907, 9908, 9909, -1] |
| **from** | **java.time.OffsetDateTime**| The earliest moment an event may have been recorded at, read as a UTC instant. The `date` of the events that  come back is in the portal time zone instead, so the two do not line up on a portal that is not on UTC. | [optional] |
| **to** | **java.time.OffsetDateTime**| The latest moment an event may have been recorded at, read as a UTC instant in the same way as `from`. | [optional] |
| **count** | **kotlin.Int**| How many events one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them. | [optional] |
| **startIndex** | **kotlin.Int**| How many events to skip before the page begins, counting from the newest. It is applied to the log before  the filters, so a page can hold fewer events than `count` while older matches still exist. | [optional] |

### Return type

[**LoginEventArrayWrapper**](LoginEventArrayWrapper.md)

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
val webService = apiClient.createWebservice(LoginHistoryApi::class.java)
val userId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The user whose sign-in attempts are kept, given by portal user ID. Leave it at the empty GUID to keep the  events of every user.
val action : MessageAction = FileCreated // MessageAction | The sign-in action recorded, spelled as `GET api/2.0/security/audit/types` lists it under `actions` - a  successful login, a failed one, a logout. The default value keeps every action.
val from : java.time.OffsetDateTime = 2024-01-15T10:30:00Z // java.time.OffsetDateTime | The earliest moment an event may have been recorded at, read as a UTC instant. The `date` of the events that  come back is in the portal time zone instead, so the two do not line up on a portal that is not on UTC.
val to : java.time.OffsetDateTime = 2024-01-15T10:30:00Z // java.time.OffsetDateTime | The latest moment an event may have been recorded at, read as a UTC instant in the same way as `from`.
val count : kotlin.Int = 1 // kotlin.Int | How many events one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them.
val startIndex : kotlin.Int = 1 // kotlin.Int | How many events to skip before the page begins, counting from the newest. It is applied to the log before  the filters, so a page can hold fewer events than `count` while older matches still exist.

launch(Dispatchers.IO) {
    val result : LoginEventArrayWrapper = webService.getLoginEventsByFilter(userId, action, from, to, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getLoginHistoryReport"></a>
# **getLoginHistoryReport**
> DocumentBuilderTaskWrapper getLoginHistoryReport ()

Returns the state of the caller's login history report job. This is the call to poll after  `POST api/2.0/security/audit/login/report`. Repeat it until `isCompleted` is true. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In a  cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. The call is read-only and shows only the caller's own  job, never the report of another admin. The audit trail report has its own status call,  `GET api/2.0/security/audit/events/report`. An empty answer means the caller has no login history report job.  After a failed build, `error` holds the failure message. After a successful build, `resultFileId`,  `resultFileName`, and `resultFileUrl` describe the file. The portal saves the file in the caller's My  documents section. After the next report of this kind starts, the call no longer shows the finished job.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-login-history-report/).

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
val webService = apiClient.createWebservice(LoginHistoryApi::class.java)

launch(Dispatchers.IO) {
    val result : DocumentBuilderTaskWrapper = webService.getLoginHistoryReport()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="terminateLoginHistoryReport"></a>
# **terminateLoginHistoryReport**
> void terminateLoginHistoryReport ()

Cancels the caller's login history report job and removes it from the queue. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. In a cloud installation,  the call returns 402 if the pricing plan has no audit option. It also returns 402 if the login history and  audit trail section is turned off. The call queues the cancellation for the service that builds reports. So a  200 response means that the service got the request, not that the job has stopped. To check, repeat  `GET api/2.0/security/audit/login/report` until it returns an empty answer. The call affects only the caller's  own login history report. To cancel the audit trail report, use `DELETE api/2.0/security/audit/events/report`.  You can repeat the call, and a call with no running job is not an error. A job cancelled before it saved the  file leaves nothing in My documents. To build the report again, use  `POST api/2.0/security/audit/login/report`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-login-history-report/).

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
val webService = apiClient.createWebservice(LoginHistoryApi::class.java)

launch(Dispatchers.IO) {
    webService.terminateLoginHistoryReport()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

