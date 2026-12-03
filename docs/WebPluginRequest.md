
# WebPluginRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **settings** | **kotlin.String** | The configuration the plugin reads at run time, as a JSON document serialised into a string. Its shape is  defined by the plugin and not by the portal. It replaces whatever was stored rather than merging into it, so  send `{}` when there is nothing to keep. |  |
| **enabled** | **kotlin.Boolean** | Whether the plugin runs: for the whole portal, or for its owner alone when it is a personal plugin. |  [optional] |



