# BackupApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**cancelBackup**](BackupApi.md#cancelBackup) | **POST** api/2.0/backup/cancelbackup | Cancel the running backup |
| [**createBackupSchedule**](BackupApi.md#createBackupSchedule) | **POST** api/2.0/backup/createbackupschedule | Create the backup schedule |
| [**deleteBackup**](BackupApi.md#deleteBackup) | **DELETE** api/2.0/backup/deletebackup/{id} | Delete the backup |
| [**deleteBackupHistory**](BackupApi.md#deleteBackupHistory) | **DELETE** api/2.0/backup/deletebackuphistory | Delete the backup history |
| [**deleteBackupSchedule**](BackupApi.md#deleteBackupSchedule) | **DELETE** api/2.0/backup/deletebackupschedule | Delete the backup schedule |
| [**getBackupHistory**](BackupApi.md#getBackupHistory) | **GET** api/2.0/backup/getbackuphistory | Get the backup history |
| [**getBackupProgress**](BackupApi.md#getBackupProgress) | **GET** api/2.0/backup/getbackupprogress | Get the backup progress |
| [**getBackupSchedule**](BackupApi.md#getBackupSchedule) | **GET** api/2.0/backup/getbackupschedule | Get the backup schedule |
| [**getBackupsCount**](BackupApi.md#getBackupsCount) | **GET** api/2.0/backup/getbackupscount | Get the number of backups |
| [**getBackupsCounts**](BackupApi.md#getBackupsCounts) | **GET** api/2.0/backup/getbackupscountbypaid | Get free and paid backup counts |
| [**getBackupsServiceState**](BackupApi.md#getBackupsServiceState) | **GET** api/2.0/backup/getservicestate | Check whether backups are enabled |
| [**getRestoreProgress**](BackupApi.md#getRestoreProgress) | **GET** api/2.0/backup/getrestoreprogress | Get the restoring progress |
| [**startBackup**](BackupApi.md#startBackup) | **POST** api/2.0/backup/startbackup | Start the backup |
| [**startBackupRestore**](BackupApi.md#startBackupRestore) | **POST** api/2.0/backup/startrestore | Start the restoring process |



<a id="cancelBackup"></a>
# **cancelBackup**
> BooleanWrapper cancelBackup ()

Cancels the backup job of the portal and removes it from the queue. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call changes  data. It returns `true` if it removed a job and `false` if there was none. A repeated call returns  `false`. After this call, `GET api/2.0/backup/getbackupprogress` returns no job, not a job with the  `Canceled` status. The call cannot cancel a restore.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/cancel-backup/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**BooleanWrapper**](BooleanWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.cancelBackup()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="createBackupSchedule"></a>
# **createBackupSchedule**
> BooleanWrapper createBackupSchedule (CreateBackupScheduleRequestDto createBackupScheduleRequestDto)

Creates the backup schedule of the portal, or replaces the current one. A portal has at most one  schedule. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. With `dump`, a caller without the space access permission also gets 403. The call  changes data. You can repeat it with the same body. It returns `true`. If the free backups of the month  are spent and the paid service is off, the scheduler deletes the schedule. It then sends a notice that  the scheduled backup failed. The call returns 400 if `cronParams` is missing or a value is out of range.  A weekly or monthly schedule without `day` also returns 400. It also returns 400 if `storageParams` has  no key that the storage needs, or repeats a key. An item of `storageParams` without a key or a value also  returns 400. On a portal that is not a standalone installation, `Local` storage also returns 400. It also  returns 400 for an unknown `module` or a `Documents` folder ID that is not a number. If the target folder does not exist,  the call returns 404.  It returns 403 if you cannot create files in the folder. The root folders of rooms, the archive, and  room templates also return 403. If the plan has no free backups and the paid backup service is off, the  call returns 402. It also returns 402 if the portal subscription has expired or is not paid.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-backup-schedule/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createBackupScheduleRequestDto** | [**CreateBackupScheduleRequestDto**](CreateBackupScheduleRequestDto.md)|  | [optional] |

### Return type

[**BooleanWrapper**](BooleanWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val createBackupScheduleRequestDto : CreateBackupScheduleRequestDto =  // CreateBackupScheduleRequestDto | 

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.createBackupSchedule(createBackupScheduleRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="deleteBackup"></a>
# **deleteBackup**
> BooleanWrapper deleteBackup (java.util.UUID id)

Deletes a backup. The call first deletes its history record, then its archive in the storage. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. For a server-wide backup, a caller without the space access permission also gets 403. The call  changes data and cannot be undone. It returns `true` even if it deletes nothing, for example for a  backup of another portal or a repeated call. If the call cannot reach the storage, the archive stays  there without a record. To check what is left, use `GET api/2.0/backup/getbackuphistory`. If no backup  ever had this ID, the call returns 404. If the portal subscription has expired or is not paid, the call  returns 402.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-backup/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **java.util.UUID**| The ID of the backup to delete, taken from the route. It is the `id` of a record listed by  `GET api/2.0/backup/getbackuphistory`, which is also the `taskId` the backup was started with. | |

### Return type

[**BooleanWrapper**](BooleanWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val id : java.util.UUID = 11111111-1111-1111-1111-111111111111 // java.util.UUID | The ID of the backup to delete, taken from the route. It is the `id` of a record listed by  `GET api/2.0/backup/getbackuphistory`, which is also the `taskId` the backup was started with.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.deleteBackup(id)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="deleteBackupHistory"></a>
# **deleteBackupHistory**
> BooleanWrapper deleteBackupHistory (kotlin.Boolean dump)

Deletes all backups of the portal, both the history records and the archives. The call keeps the backup  schedule. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. With `dump`, a caller without the space access permission also gets 403. The call  changes data and cannot be undone. If an archive fails to delete, the call goes on, and the archive  stays in the storage without a record. It always returns `true`, so you can repeat it. To check what is  left, use `GET api/2.0/backup/getbackuphistory`. If the portal subscription has expired or is not paid,  the call returns 402.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-backup-history/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dump** | **kotlin.Boolean**| Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. | [optional] |

### Return type

[**BooleanWrapper**](BooleanWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val dump : kotlin.Boolean = false // kotlin.Boolean | Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.deleteBackupHistory(dump)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="deleteBackupSchedule"></a>
# **deleteBackupSchedule**
> BooleanWrapper deleteBackupSchedule (kotlin.Boolean dump)

Deletes the backup schedule of the portal, so scheduled backups stop. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. With `dump`, a  caller without the space access permission also gets 403. The call changes data. It always returns  `true`, even if there was no schedule, so you can repeat it. The call keeps the backups that the  schedule created. To delete them, use `DELETE api/2.0/backup/deletebackup/{id}`. If the portal  subscription has expired or is not paid, the call returns 402.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-backup-schedule/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dump** | **kotlin.Boolean**| Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. | [optional] |

### Return type

[**BooleanWrapper**](BooleanWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val dump : kotlin.Boolean = false // kotlin.Boolean | Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data.

launch(Dispatchers.IO) {
    val result : BooleanWrapper = webService.deleteBackupSchedule(dump)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getBackupHistory"></a>
# **getBackupHistory**
> BackupHistoryRecordArrayWrapper getBackupHistory (kotlin.Boolean dump)

Returns the backups of the portal whose archive is still in its storage. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. With `dump`, a caller  without the space access permission also gets 403. The call changes data. It deletes the record of each backup  whose archive is gone, in the Trash, or unreadable. It skips a backup only when its storage cannot be opened,  and keeps its record. You can repeat the call. The list has no set order, so sort it by `createdOn`. If the  portal subscription has expired or is not paid, the call returns 402.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backup-history/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dump** | **kotlin.Boolean**| Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. | [optional] |

### Return type

[**BackupHistoryRecordArrayWrapper**](BackupHistoryRecordArrayWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val dump : kotlin.Boolean = false // kotlin.Boolean | Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data.

launch(Dispatchers.IO) {
    val result : BackupHistoryRecordArrayWrapper = webService.getBackupHistory(dump)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getBackupProgress"></a>
# **getBackupProgress**
> BackupProgressWrapper getBackupProgress (kotlin.Boolean dump)

Returns the state of the backup job of the portal. A portal has at most one backup job. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  With `dump`, a caller without the space access permission also gets 403. The call is read-only. This is  the call to poll after `POST api/2.0/backup/startbackup`. Repeat it until `isCompleted` is true. If  there is no job, the call returns 200 without the `response` field.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backup-progress/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dump** | **kotlin.Boolean**| Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. | [optional] |

### Return type

[**BackupProgressWrapper**](BackupProgressWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val dump : kotlin.Boolean = false // kotlin.Boolean | Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data.

launch(Dispatchers.IO) {
    val result : BackupProgressWrapper = webService.getBackupProgress(dump)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getBackupSchedule"></a>
# **getBackupSchedule**
> ScheduleWrapper getBackupSchedule (kotlin.Boolean dump)

Returns the backup schedule of the portal. A portal has at most one schedule. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  With `dump`, a caller without the space access permission also gets 403. The call is read-only. If no  schedule is set, the call returns 200 without the `response` field. If the portal subscription has  expired or is not paid, the call returns 402. To set the schedule, use  `POST api/2.0/backup/createbackupschedule`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backup-schedule/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dump** | **kotlin.Boolean**| Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data. | [optional] |

### Return type

[**ScheduleWrapper**](ScheduleWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val dump : kotlin.Boolean = false // kotlin.Boolean | Applies the operation to the whole server rather than to the current portal, which requires the space  access permission and works on a standalone installation only. Server-wide backups and schedules are  kept apart from the ones of a portal, so the two values address different data.

launch(Dispatchers.IO) {
    val result : ScheduleWrapper = webService.getBackupSchedule(dump)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getBackupsCount"></a>
# **getBackupsCount**
> Int32Wrapper getBackupsCount (java.time.OffsetDateTime from, java.time.OffsetDateTime to, kotlin.Boolean paid)

Returns how many free backups the portal created in a period, or paid ones if `paid` is true. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. With no parameters, it returns the count that the free monthly allowance  is checked against. The count includes deleted backups. To list the stored backups, use  `GET api/2.0/backup/getbackuphistory`. The call returns 400 if `from` is later than `to` or a value  cannot be parsed.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backups-count/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **from** | **java.time.OffsetDateTime**| The start of the period, in UTC and inclusive. It defaults to the first day of the current calendar  month at 00:00 UTC, and it has to be no later than `to`. | [optional] |
| **to** | **java.time.OffsetDateTime**| The end of the period, in UTC and inclusive. It defaults to the moment of the call. | [optional] |
| **paid** | **kotlin.Boolean**| Counts the backups charged to the portal wallet when true, and the ones covered by the free monthly  allowance when false, which is the default. It is read only by  `GET api/2.0/backup/getbackupscount` and is ignored by  `GET api/2.0/backup/getbackupscountbypaid`, which always reports both. | [optional] |

### Return type

[**Int32Wrapper**](Int32Wrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val from : java.time.OffsetDateTime = 2026-03-01T00:00:00Z // java.time.OffsetDateTime | The start of the period, in UTC and inclusive. It defaults to the first day of the current calendar  month at 00:00 UTC, and it has to be no later than `to`.
val to : java.time.OffsetDateTime = 2026-03-31T23:59:59Z // java.time.OffsetDateTime | The end of the period, in UTC and inclusive. It defaults to the moment of the call.
val paid : kotlin.Boolean = false // kotlin.Boolean | Counts the backups charged to the portal wallet when true, and the ones covered by the free monthly  allowance when false, which is the default. It is read only by  `GET api/2.0/backup/getbackupscount` and is ignored by  `GET api/2.0/backup/getbackupscountbypaid`, which always reports both.

launch(Dispatchers.IO) {
    val result : Int32Wrapper = webService.getBackupsCount(from, to, paid)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getBackupsCounts"></a>
# **getBackupsCounts**
> BackupsCountResultWrapper getBackupsCounts (java.time.OffsetDateTime from, java.time.OffsetDateTime to, kotlin.Boolean paid)

Returns the number of free and of paid backups that the portal created in a period. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  The call is read-only. It ignores `paid` and always returns both numbers. The counts include deleted  backups. The call returns 400 if `from` is later than `to` or a value cannot be parsed.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backups-counts/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **from** | **java.time.OffsetDateTime**| The start of the period, in UTC and inclusive. It defaults to the first day of the current calendar  month at 00:00 UTC, and it has to be no later than `to`. | [optional] |
| **to** | **java.time.OffsetDateTime**| The end of the period, in UTC and inclusive. It defaults to the moment of the call. | [optional] |
| **paid** | **kotlin.Boolean**| Counts the backups charged to the portal wallet when true, and the ones covered by the free monthly  allowance when false, which is the default. It is read only by  `GET api/2.0/backup/getbackupscount` and is ignored by  `GET api/2.0/backup/getbackupscountbypaid`, which always reports both. | [optional] |

### Return type

[**BackupsCountResultWrapper**](BackupsCountResultWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val from : java.time.OffsetDateTime = 2026-03-01T00:00:00Z // java.time.OffsetDateTime | The start of the period, in UTC and inclusive. It defaults to the first day of the current calendar  month at 00:00 UTC, and it has to be no later than `to`.
val to : java.time.OffsetDateTime = 2026-03-31T23:59:59Z // java.time.OffsetDateTime | The end of the period, in UTC and inclusive. It defaults to the moment of the call.
val paid : kotlin.Boolean = false // kotlin.Boolean | Counts the backups charged to the portal wallet when true, and the ones covered by the free monthly  allowance when false, which is the default. It is read only by  `GET api/2.0/backup/getbackupscount` and is ignored by  `GET api/2.0/backup/getbackupscountbypaid`, which always reports both.

launch(Dispatchers.IO) {
    val result : BackupsCountResultWrapper = webService.getBackupsCounts(from, to, paid)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getBackupsServiceState"></a>
# **getBackupsServiceState**
> BackupServiceStateWrapper getBackupsServiceState ()

Returns whether the paid backup service is on for the portal. While it is on, the portal wallet pays for  backups beyond the free monthly allowance. This is a wallet setting, not whether the backup service  works. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call is read-only. When `POST api/2.0/backup/startbackup` charges a backup to  the wallet, the portal turns the service on. While the service is off,  `POST api/2.0/backup/createbackupschedule` returns 402 on a plan without free backups. The scheduler  then also deletes the schedule after the free backups of the month are spent.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-backups-service-state/).

### Parameters
This endpoint does not need any parameter.

### Return type

[**BackupServiceStateWrapper**](BackupServiceStateWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)

launch(Dispatchers.IO) {
    val result : BackupServiceStateWrapper = webService.getBackupsServiceState()
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="getRestoreProgress"></a>
# **getRestoreProgress**
> BackupProgressWrapper getRestoreProgress (kotlin.Boolean dump)

Returns the state of the restore job of the portal. Anyone can call it without signing in. It also works  while the portal is being restored and other calls are refused. The call is read-only. This is the call  to poll after `POST api/2.0/backup/startrestore`. Repeat it until `isCompleted` is true. Without `dump`,  the call returns any restore job of the portal, including a server-wide one. If there is no job, the  call returns 200 without the `response` field.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-restore-progress/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dump** | **kotlin.Boolean**| Which restoring job to look for, read as three states rather than as a flag: leave it out for  whichever job concerns this portal, including a server-wide one, send false for the job of this  portal alone, and send true for the server-wide job. On a portal that is not a standalone  installation the value is forced to false. | [optional] |

### Return type

[**BackupProgressWrapper**](BackupProgressWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val dump : kotlin.Boolean = false // kotlin.Boolean | Which restoring job to look for, read as three states rather than as a flag: leave it out for  whichever job concerns this portal, including a server-wide one, send false for the job of this  portal alone, and send true for the server-wide job. On a portal that is not a standalone  installation the value is forced to false.

launch(Dispatchers.IO) {
    val result : BackupProgressWrapper = webService.getRestoreProgress(dump)
}
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


<a id="startBackup"></a>
# **startBackup**
> BackupProgressWrapper startBackup (StartBackupRequestDto startBackupRequestDto)

Starts a backup of the portal and returns the queued job. Requires the EditPortalSettings permission, which the  portal owner and DocSpace admins have. Other callers get 403. With `dump`, a caller without the space access  permission also gets 403. The call queues work. To follow the job, poll `GET api/2.0/backup/getbackupprogress`  until `isCompleted` is true. Do not repeat it while a backup runs. A repeat returns the running job. But after  the free backups of the month, it opens another payment session in the wallet. Once the job ends, a repeated  call makes another backup. After the portal spends its free backups of the month, the call charges each backup  to the portal wallet. It then also turns on the paid backup service. If the wallet cannot pay for the backup,  the call returns 402. It also returns 402 if a spending limit of the caller refuses the charge. It also  returns 402 for a `Documents` backup if the portal is over its storage quota. The  call returns 400 if `folderId` is missing or does not match `storageType`. It also returns 400 if an item of  `storageParams` has no key or value, or repeats a key. If `Local` storage has no `filePath`, the call also  returns 400. On a portal that is not a standalone installation, `Local` storage also returns 400. If the target  folder does not exist, the call returns 404. It returns 403 if you cannot create files in the folder. The root  folders of rooms, the archive, and room templates also return 403.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/start-backup/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startBackupRequestDto** | [**StartBackupRequestDto**](StartBackupRequestDto.md)|  | [optional] |

### Return type

[**BackupProgressWrapper**](BackupProgressWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val startBackupRequestDto : StartBackupRequestDto =  // StartBackupRequestDto | 

launch(Dispatchers.IO) {
    val result : BackupProgressWrapper = webService.startBackup(startBackupRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="startBackupRestore"></a>
# **startBackupRestore**
> BackupProgressWrapper startBackupRestore (StartBackupRestoreRequestDto startBackupRestoreRequestDto)

Starts restoring the portal from a backup and returns the queued job. The restore replaces the current  data of the portal. The source is a backup from the history, or a file in `storageParams` if `backupId`  is not a GUID. An all-zero `backupId` selects no backup, so the job fails. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  With `dump`, a caller without the space access permission also gets 403. The call queues work and  cannot be undone. While the restore runs, most API calls return 403. To follow the job, poll  `GET api/2.0/backup/getrestoreprogress` until `isCompleted` is true. You cannot cancel a restore  through the API. A repeated call during the restore returns 403 or the running job. After the restore ends, a  repeated call restores the portal again. If the plan does not allow restoring, the call returns 402. The call  returns 400 if `backupId` is missing, or it is not a GUID and `storageParams` has no `filePath`. It also returns  400 if an item of `storageParams` has no key or value, or repeats a key. The call returns 404 if the backup, the  file, or its folder does not exist. For `Local` storage, a missing uploaded archive also returns 404. It returns  403 if you cannot create files in the folder of the backup file.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/start-backup-restore/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startBackupRestoreRequestDto** | [**StartBackupRestoreRequestDto**](StartBackupRestoreRequestDto.md)|  | [optional] |

### Return type

[**BackupProgressWrapper**](BackupProgressWrapper.md)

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
val webService = apiClient.createWebservice(BackupApi::class.java)
val startBackupRestoreRequestDto : StartBackupRestoreRequestDto =  // StartBackupRestoreRequestDto | 

launch(Dispatchers.IO) {
    val result : BackupProgressWrapper = webService.startBackupRestore(startBackupRestoreRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

