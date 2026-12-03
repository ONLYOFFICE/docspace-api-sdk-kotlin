# PasswordApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**changeUserPassword**](PeoplePasswordApi.md#changeUserPassword) | **PUT** api/2.0/people/{userId}/password | Change a user password |
| [**sendUserPassword**](PeoplePasswordApi.md#sendUserPassword) | **POST** api/2.0/people/password | Remind a user password |



<a id="changeUserPassword"></a>
# **changeUserPassword**
> EmployeeFullWrapper changeUserPassword (java.util.UUID userId, ChangePasswordRequest changePasswordRequest)

Sets a new password for an account. This is the last step of a password change or a password recovery. Sign the  request with the confirmation token from the emailed link. An expired or used token returns 401. The account  must be `Active`. Otherwise the call returns 403. Only the portal owner can set the password of the portal  owner. If no account has the ID, the call returns 404. Send `passwordHash`, or a plain `password` that the call  checks against the password policy. The call returns 400 if both are missing or the policy rejects the password.  The call changes data. A repeated call with the token of a password change link returns 401. With the token of  an activation link, a repeat with the same password returns 400. It ends the other sessions of the account and  emails it a notice about the change. To get the recovery link, use `POST api/2.0/people/password`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/change-user-password/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **userId** | **java.util.UUID**| The ID of the account whose password is set, taken from the route. It has to match the account the  confirmation token was issued for, and the account has to be active. | |
| **changePasswordRequest** | [**ChangePasswordRequest**](ChangePasswordRequest.md)| The new password, sent either in plain text or already hashed. Exactly one of the two fields is needed. | |

### Return type

[**EmployeeFullWrapper**](EmployeeFullWrapper.md)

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
val webService = apiClient.createWebservice(PasswordApi::class.java)
val userId : java.util.UUID = 00000000-0000-0000-0000-000000000000 // java.util.UUID | The ID of the account whose password is set, taken from the route. It has to match the account the  confirmation token was issued for, and the account has to be active.
val changePasswordRequest : ChangePasswordRequest =  // ChangePasswordRequest | The new password, sent either in plain text or already hashed. Exactly one of the two fields is needed.

launch(Dispatchers.IO) {
    val result : EmployeeFullWrapper = webService.changeUserPassword(userId, changePasswordRequest)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


<a id="sendUserPassword"></a>
# **sendUserPassword**
> StringWrapper sendUserPassword (EmailMemberRequestDto emailMemberRequestDto)

Emails a password recovery link for an account. Anyone can call it without signing in. If the portal has a  CAPTCHA, a request without sign-in must pass it. Otherwise the call returns 403. Without sign-in, the call  returns the same message whether or not the address has an account. A signed-in caller can ask for their own  account. A DocSpace admin can also ask for other accounts, except the portal owner. Only the portal owner can  ask for another DocSpace admin. Other signed-in callers get 403. A signed-in caller also gets 403 if the account  is missing or disabled. The same applies to an LDAP or SSO account, or one with a generated email. If `email` is  missing, malformed, or too long, the call returns 400. The call changes data, but not the password. Do not  repeat it. Each call sends the email again, and the earlier recovery link stops working. The portal limits the  rate of these calls. The link leads to `PUT api/2.0/people/{userId}/password`, which sets the new password. The  email never contains a password.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-user-password/).

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **emailMemberRequestDto** | [**EmailMemberRequestDto**](EmailMemberRequestDto.md)|  | [optional] |

### Return type

[**StringWrapper**](StringWrapper.md)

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
val webService = apiClient.createWebservice(PasswordApi::class.java)
val emailMemberRequestDto : EmailMemberRequestDto =  // EmailMemberRequestDto | 

launch(Dispatchers.IO) {
    val result : StringWrapper = webService.sendUserPassword(emailMemberRequestDto)
}
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

