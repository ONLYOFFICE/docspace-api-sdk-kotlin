
# CspDto

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **domains** | **kotlin.collections.List&lt;kotlin.String&gt;** | The external hosts an administrator has allowed, each in the form it was saved in - a bare host, a host  with a scheme, or a wildcard such as `*.example.com`. An empty list means nobody has added one, not that  the portal serves no policy. |  |
| **header** | **kotlin.String** | The complete policy value the portal sends to browsers, assembled from `domains` together with the  portal's own sources and the integrations it has switched on. It is therefore wider than `domains` alone,  and is filled in even while that list is empty. In the answer of `GET api/2.0/security/csp` to a signed-in  member with the `asc_personal_csp` cookie it also holds the domains of the member's enabled personal plugins,  unless a portal or installation-wide plugin hides them or the header would pass its size limit. A guest gets  none of them, and nobody does while the installation turns off personal plugins. |  |
| **privateLinkHeader** | **kotlin.String** | The policy value of the page that opens a link of an item of a private room: only the portal's own sources, its  storage and its Document Server, without `domains`, plugins or integrations, so no third-party script can read  the secret that the address of such a link carries after `#`. The portal's other pages use `header`. |  |



