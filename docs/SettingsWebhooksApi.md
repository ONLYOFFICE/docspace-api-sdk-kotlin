# WebhooksApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createWebhook**](SettingsWebhooksApi.md#createWebhook) | **POST** api/2.0/settings/webhook | Create a webhook |
| [**enableWebhook**](SettingsWebhooksApi.md#enableWebhook) | **PUT** api/2.0/settings/webhook/enable | Switch a webhook on or off |
| [**getTenantWebhooks**](SettingsWebhooksApi.md#getTenantWebhooks) | **GET** api/2.0/settings/webhook | Get the portal webhooks |
| [**getWebhookTriggers**](SettingsWebhooksApi.md#getWebhookTriggers) | **GET** api/2.0/settings/webhook/triggers | Get the webhook triggers |
| [**getWebhooksLogs**](SettingsWebhooksApi.md#getWebhooksLogs) | **GET** api/2.0/settings/webhooks/log | Get the webhook delivery log |
| [**removeWebhook**](SettingsWebhooksApi.md#removeWebhook) | **DELETE** api/2.0/settings/webhook/{id} | Remove a webhook |
| [**retryWebhook**](SettingsWebhooksApi.md#retryWebhook) | **PUT** api/2.0/settings/webhook/{id}/retry | Retry a webhook delivery |
| [**retryWebhooks**](SettingsWebhooksApi.md#retryWebhooks) | **PUT** api/2.0/settings/webhook/retry | Retry webhook deliveries |
| [**updateWebhook**](SettingsWebhooksApi.md#updateWebhook) | **PUT** api/2.0/settings/webhook | Update a webhook |



<a id="createWebhook"></a>
# **createWebhook**
> WebhooksConfigWrapper createWebhook (CreateWebhooksConfigRequestDto createWebhooksConfigRequestDto)

Creates a webhook subscription of the portal. The portal then posts a signed JSON payload to `uri` when a  subscribed event happens. Any signed-in user can call it, except a guest. A guest gets 403. If the portal  restricts the developer tools, only DocSpace admins can call it. Other callers then get 403. The call changes  data. A repeated call with the same `name` and `uri` returns 400. The response never contains the secret key.  Before saving, the call sends a HEAD request to `uri` and does not follow redirects. If you leave out `ssl`, it  is `true` for an `https` address and `false` for an `http` one. If `triggers` is 0, the subscription gets every  event that the role of its creator allows. To find the triggers your role allows, use  `GET api/2.0/settings/webhook/triggers`. A subscription delivers only while it is on, and only events that its  creator can see. The call returns 400 if `name` or `uri` is empty, a value is too long, or `uri` is not allowed.  It also returns 400 if `uri` answers the HEAD request with an error code. It also returns 400 if `secretKey`  breaks the password rules or your role does not allow a trigger. For user or group events, `targetId` must name  a user or group that you can see. If it does not, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-webhook/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createWebhooksConfigRequestDto** | [**CreateWebhooksConfigRequestDto**](CreateWebhooksConfigRequestDto.md)|  | [optional] |

### Return type

[**WebhooksConfigWrapper**](WebhooksConfigWrapper.md)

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
val webService = apiClient.createWebservice(WebhooksApi::class.java)
val createWebhooksConfigRequestDto : CreateWebhooksConfigRequestDto =  // CreateWebhooksConfigRequestDto | 

launch(Dispatchers.IO) {
    val result : WebhooksConfigWrapper = webService.createWebhook(createWebhooksConfigRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="enableWebhook"></a>
# **enableWebhook**
> WebhooksConfigWrapper enableWebhook (UpdateWebhooksConfigRequestDto updateWebhooksConfigRequestDto)

Turns a webhook subscription on or off and keeps its other parameters. The call reads only `id` and `enabled`  from the body. The schema still requires `name` and `uri`, but the call ignores their values. To change other  fields, use `PUT api/2.0/settings/webhook`. Any signed-in user can call it, except a guest. A guest gets 403.  The portal owner and DocSpace admins can switch any subscription. Other users can switch only the subscriptions  they created and get 403 for others. If the portal restricts the developer tools, users who are not DocSpace  admins get 403 too. The call changes data. You can repeat it with the same body. If no subscription has this  `id`, the call returns 404 before the access check. Turning a subscription off checks nothing. Turning it on  checks the stored values again. The call sends a HEAD request to the stored address. It checks the stored secret  against the current password rules. It checks the stored triggers against the current role of the subscription's  creator. If any of these checks fails, the call returns 400. So you cannot turn on a subscription whose address  no longer answers. A deleted `targetId` is not checked. Update the subscription first.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/enable-webhook/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **updateWebhooksConfigRequestDto** | [**UpdateWebhooksConfigRequestDto**](UpdateWebhooksConfigRequestDto.md)|  | [optional] |

### Return type

[**WebhooksConfigWrapper**](WebhooksConfigWrapper.md)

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
val webService = apiClient.createWebservice(WebhooksApi::class.java)
val updateWebhooksConfigRequestDto : UpdateWebhooksConfigRequestDto =  // UpdateWebhooksConfigRequestDto | 

launch(Dispatchers.IO) {
    val result : WebhooksConfigWrapper = webService.enableWebhook(updateWebhooksConfigRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="getTenantWebhooks"></a>
# **getTenantWebhooks**
> WebhooksConfigWithStatusArrayWrapper getTenantWebhooks ()

Returns the webhook subscriptions of the portal, each with the outcome of its last delivery. Any signed-in  user can call it, except a guest. A guest gets 403. If the portal restricts the developer tools, only DocSpace  admins can call it. Other callers then get 403. To read this setting, use  `GET api/2.0/settings/devtoolsaccess`. The portal owner and DocSpace admins see every subscription. Other  users see only the subscriptions they created. The call is read-only. The response never contains the secret  key. The list has no paging and no fixed order. An empty list means that the caller has no subscriptions. To  create a subscription, use `POST api/2.0/settings/webhook`. To read single deliveries, use  `GET api/2.0/settings/webhooks/log`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-webhooks/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**WebhooksConfigWithStatusArrayWrapper**](WebhooksConfigWithStatusArrayWrapper.md)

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
val webService = apiClient.createWebservice(WebhooksApi::class.java)

launch(Dispatchers.IO) {
    val result : WebhooksConfigWithStatusArrayWrapper = webService.getTenantWebhooks()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getWebhookTriggers"></a>
# **getWebhookTriggers**
> WebhookTriggerArrayWrapper getWebhookTriggers ()

Returns the events that a webhook subscription can listen to. Any signed-in user can call it, including a guest.  The developer tools restriction does not apply here. The call is read-only. The list is the same for every  portal and has no paging. It shows user, group, file, folder, room, form, agent, skill set, and knowledge base  events, in this order. To build `triggers`, add the `id` values of the wanted events. The entry `*` has the  value 0 and means every event that the role of the creator allows. Use it alone. The `available` field shows  whether your role can subscribe to the event. The list also includes the events that your role cannot use. The  portal refuses such an event when you create or change a subscription.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-webhook-triggers/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**WebhookTriggerArrayWrapper**](WebhookTriggerArrayWrapper.md)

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
val webService = apiClient.createWebservice(WebhooksApi::class.java)

launch(Dispatchers.IO) {
    val result : WebhookTriggerArrayWrapper = webService.getWebhookTriggers()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getWebhooksLogs"></a>
# **getWebhooksLogs**
> WebhooksLogArrayWrapper getWebhooksLogs (java.time.OffsetDateTime deliveryFrom, java.time.OffsetDateTime deliveryTo, kotlin.String hookUri, kotlin.Int configId, kotlin.Int eventId, WebhookGroupStatus groupStatus, java.util.UUID userId, WebhookTrigger trigger, kotlin.Int count, kotlin.Int startIndex)

Returns the delivery log of the portal webhooks, newest first. Each record is one delivery of an event.  Automatic retries update the same record. A manual retry adds a new record with the same `eventId`. Any  signed-in user can call it, except a guest. A guest gets 403. If the portal restricts the developer tools,  only DocSpace admins can call it. Other callers then get 403. Users who are not DocSpace admins see only the  deliveries of their own subscriptions. For them, the call replaces `userId` with their own ID. The call is  read-only. The call pages with `startIndex` and `count`, up to 100 records a page. The response gives the  number of matching records in `total`. All filters combine with AND. A `groupStatus` or `trigger` of 0 means  no filter. To get every record of one event, filter by its `eventId`. With the `id` of a manual retry record  as `eventId`, the call returns only that record. If `count` is out of its range, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-webhooks-logs/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **deliveryFrom** | **java.time.OffsetDateTime**| The earliest delivery moment a record may carry. Records of attempts still on their way have no delivery  moment yet and fall outside any bound set here. | [optional] |
| **deliveryTo** | **java.time.OffsetDateTime**| The latest delivery moment a record may carry. All the filters combine with AND, so it narrows whatever the  other ones already kept. | [optional] |
| **hookUri** | **kotlin.String**| The subscription target address, matched in full rather than as a prefix. Filtering by `configId` is the  reliable way to pick one subscription, since several may share an address. | [optional] |
| **configId** | **kotlin.Int**| The subscription whose deliveries are kept, by the `id` that `GET api/2.0/settings/webhook` reports. | [optional] |
| **eventId** | **kotlin.Int**| One event, by the `eventId` of its delivery records, which is also the `event.id` the receiver got. | [optional] |
| **groupStatus** | [**WebhookGroupStatus**](.md)| The classes of answered status to keep, as a bitmask; 0 keeps every record whatever the target answered. | [optional] [enum: 0, 1, 2, 4, 8, 16] |
| **userId** | **java.util.UUID**| The member whose subscriptions the records belong to, by portal user ID - who created the subscription, not  who caused the event. For a caller who is not a DocSpace administrator it is overwritten with the caller own  ID, so such a caller never sees another member deliveries whatever is sent here. | [optional] |
| **trigger** | [**WebhookTrigger**](.md)| The single event kind to keep; 0 keeps every kind. It names one trigger rather than a mask of several, unlike  the `triggers` a subscription is created with. | [optional] [enum: 0, 1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 262144, 524288, 1048576, 2097152, 4194304, 8388608, 16777216, 33554432, 67108864, 134217728, 268435456, 536870912, 1073741824] |
| **count** | **kotlin.Int**| How many records one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them; the number of records matching the filter comes back as `total` beside the page. | [optional] |
| **startIndex** | **kotlin.Int**| How many matching records to skip before the page begins, counting from the newest. Advance it by `count` to  walk back through the log. | [optional] |

### Return type

[**WebhooksLogArrayWrapper**](WebhooksLogArrayWrapper.md)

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
val webService = apiClient.createWebservice(WebhooksApi::class.java)
val deliveryFrom : java.time.OffsetDateTime = 2024-01-15T10:30:00Z // java.time.OffsetDateTime | The earliest delivery moment a record may carry. Records of attempts still on their way have no delivery  moment yet and fall outside any bound set here.
val deliveryTo : java.time.OffsetDateTime = 2024-01-15T10:30:00Z // java.time.OffsetDateTime | The latest delivery moment a record may carry. All the filters combine with AND, so it narrows whatever the  other ones already kept.
val hookUri : kotlin.String = https://example.com/webhook // kotlin.String | The subscription target address, matched in full rather than as a prefix. Filtering by `configId` is the  reliable way to pick one subscription, since several may share an address.
val configId : kotlin.Int = 1 // kotlin.Int | The subscription whose deliveries are kept, by the `id` that `GET api/2.0/settings/webhook` reports.
val eventId : kotlin.Int = 1 // kotlin.Int | One event, by the `eventId` of its delivery records, which is also the `event.id` the receiver got.
val groupStatus : WebhookGroupStatus = NotSent // WebhookGroupStatus | The classes of answered status to keep, as a bitmask; 0 keeps every record whatever the target answered.
val userId : java.util.UUID = {} // java.util.UUID | The member whose subscriptions the records belong to, by portal user ID - who created the subscription, not  who caused the event. For a caller who is not a DocSpace administrator it is overwritten with the caller own  ID, so such a caller never sees another member deliveries whatever is sent here.
val trigger : WebhookTrigger = 0 // WebhookTrigger | The single event kind to keep; 0 keeps every kind. It names one trigger rather than a mask of several, unlike  the `triggers` a subscription is created with.
val count : kotlin.Int = 1 // kotlin.Int | How many records one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them; the number of records matching the filter comes back as `total` beside the page.
val startIndex : kotlin.Int = 1 // kotlin.Int | How many matching records to skip before the page begins, counting from the newest. Advance it by `count` to  walk back through the log.

launch(Dispatchers.IO) {
    val result : WebhooksLogArrayWrapper = webService.getWebhooksLogs(deliveryFrom, deliveryTo, hookUri, configId, eventId, groupStatus, userId, trigger, count, startIndex)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="removeWebhook"></a>
# **removeWebhook**
> WebhooksConfigWrapper removeWebhook (kotlin.Int id)

Deletes a webhook subscription of the portal by its `id`. The portal then stops queueing its events. Any  signed-in user can call it, except a guest. A guest gets 403. The portal owner and DocSpace admins can delete  any subscription. Other users can delete only the subscriptions they created and get 403 for others. If the  portal restricts the developer tools, users who are not DocSpace admins get 403 too. The call cannot be  undone. A repeated call returns 404. The response returns the subscription as it was before the deletion,  without the secret key. To restore a subscription, create it again with `POST api/2.0/settings/webhook`. It  then gets a new `id`, and you must send the secret key again. To pause deliveries and keep the settings, use  `PUT api/2.0/settings/webhook/enable`. If no subscription has this `id`, the call returns 404.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-webhook/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The identifier of the object the operation acts on, as the listing operation of that kind of object reports  it. It has to match the shape the route declares - a GUID where the route is typed as one - since a value of  another shape does not match the route at all and is answered as not found. | |

### Return type

[**WebhooksConfigWrapper**](WebhooksConfigWrapper.md)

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
val webService = apiClient.createWebservice(WebhooksApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The identifier of the object the operation acts on, as the listing operation of that kind of object reports  it. It has to match the shape the route declares - a GUID where the route is typed as one - since a value of  another shape does not match the route at all and is answered as not found.

launch(Dispatchers.IO) {
    val result : WebhooksConfigWrapper = webService.removeWebhook(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="retryWebhook"></a>
# **retryWebhook**
> WebhooksLogWrapper retryWebhook (kotlin.Int id)

Sends one past webhook delivery again. The path `id` is a delivery record from  `GET api/2.0/settings/webhooks/log`, not a subscription. Any signed-in user can call it, except a guest. A  guest gets 403. The portal owner and DocSpace admins can retry any delivery. Other users can retry only  deliveries of their own subscriptions and get 403 for others. If the portal restricts the developer tools,  users who are not DocSpace admins get 403 too. The call queues work. It returns a new delivery record with its  own `id`, the old `eventId`, and the caller in `retriedBy`. The old record keeps its outcome. Each call queues  a new delivery and stops the deliveries queued earlier for the event. The receiver gets the same event ID in a  body that the portal signs again. To learn the outcome, poll `GET api/2.0/settings/webhooks/log` with  `eventId` set to the returned `id`. Repeat it until `nextAttemptOn` is empty. Then a set `delivery` means  success, and an empty one means that the portal gave up. On the default schedule, the portal tries six more  times over about 18 hours. The call is rate limited. More calls return 429. If `id` is 0, the call  returns 400. If no delivery record has this `id`, the call returns 404. It returns 409 and queues nothing for  an event being sent now, a disabled subscription, or an outdated record.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/retry-webhook/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**| The identifier of the object the operation acts on, as the listing operation of that kind of object reports  it. It has to match the shape the route declares - a GUID where the route is typed as one - since a value of  another shape does not match the route at all and is answered as not found. | |

### Return type

[**WebhooksLogWrapper**](WebhooksLogWrapper.md)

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
val webService = apiClient.createWebservice(WebhooksApi::class.java)
val id : kotlin.Int = 1 // kotlin.Int | The identifier of the object the operation acts on, as the listing operation of that kind of object reports  it. It has to match the shape the route declares - a GUID where the route is typed as one - since a value of  another shape does not match the route at all and is answered as not found.

launch(Dispatchers.IO) {
    val result : WebhooksLogWrapper = webService.retryWebhook(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="retryWebhooks"></a>
# **retryWebhooks**
> WebhooksLogArrayWrapper retryWebhooks (WebhookRetryRequestDto webhookRetryRequestDto)

Sends several past webhook deliveries again. The body lists delivery records from  `GET api/2.0/settings/webhooks/log` in `ids`. Any signed-in user can call it, except a guest. A guest  gets 403. If the portal restricts the developer tools, only DocSpace admins can call it. Other callers then  get 403. The call queues work. For each record, it queues a new delivery of the same event and returns the new  record. Each new record has its own `id`, the old `eventId`, and the caller in `retriedBy`. Each call also  stops the deliveries queued earlier for these events. The call retries each event once and skips other records  of the same event. It also skips unknown records and records that it cannot queue now. Users who are not  DocSpace admins can retry only records of their own subscriptions. The call skips other records for them. So  compare the response with `ids`. An empty `ids` queues nothing. Each receiver gets the same event ID in a body  that the portal signs again. To learn the outcome, poll `GET api/2.0/settings/webhooks/log` with `eventId` set  to each returned `id`. Repeat it until `nextAttemptOn` is empty. Then a set `delivery` means success, and an  empty one means that the portal gave up. The call is rate limited. More calls return 429. If `ids` has more  than 100 records, the call returns 400. To learn why the call skipped a record, use  `PUT api/2.0/settings/webhook/{id}/retry`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/retry-webhooks/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookRetryRequestDto** | [**WebhookRetryRequestDto**](WebhookRetryRequestDto.md)|  | [optional] |

### Return type

[**WebhooksLogArrayWrapper**](WebhooksLogArrayWrapper.md)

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
val webService = apiClient.createWebservice(WebhooksApi::class.java)
val webhookRetryRequestDto : WebhookRetryRequestDto =  // WebhookRetryRequestDto | 

launch(Dispatchers.IO) {
    val result : WebhooksLogArrayWrapper = webService.retryWebhooks(webhookRetryRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="updateWebhook"></a>
# **updateWebhook**
> WebhooksConfigWrapper updateWebhook (UpdateWebhooksConfigRequestDto updateWebhooksConfigRequestDto)

Changes all parameters of a webhook subscription that the body names by `id`. The call overwrites every stored  field with the body. So a left-out `enabled`, `triggers`, or `targetId` becomes `false`, 0, or empty. First  read the current values with `GET api/2.0/settings/webhook`. Then send back the values that must stay. Two  fields are exceptions. An empty `secretKey` keeps the stored secret. A left-out `ssl` keeps the stored  setting. So pass `ssl` when you move the target between `http` and `https`. Any signed-in user can call it,  except a guest. A guest gets 403. The portal owner and DocSpace admins can change any subscription. Other  users can change only the subscriptions they created and get 403 for others. If the portal restricts the  developer tools, users who are not DocSpace admins get 403 too. The call changes data. You can repeat it with  the same body. A missing `name` or `uri` returns 400 before any other check. If no subscription has this `id`,  the call returns 404 before the access check. Then the call checks the body as `POST api/2.0/settings/webhook`  does. It checks the triggers against the role of the subscription's creator, not of the caller. If a check  fails, the call returns 400. To turn a subscription on or off only, use `PUT api/2.0/settings/webhook/enable`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-webhook/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **updateWebhooksConfigRequestDto** | [**UpdateWebhooksConfigRequestDto**](UpdateWebhooksConfigRequestDto.md)|  | [optional] |

### Return type

[**WebhooksConfigWrapper**](WebhooksConfigWrapper.md)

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
val webService = apiClient.createWebservice(WebhooksApi::class.java)
val updateWebhooksConfigRequestDto : UpdateWebhooksConfigRequestDto =  // UpdateWebhooksConfigRequestDto | 

launch(Dispatchers.IO) {
    val result : WebhooksConfigWrapper = webService.updateWebhook(updateWebhooksConfigRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

