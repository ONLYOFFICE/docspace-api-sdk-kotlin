
# AiMCPItem

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** | Tool name as registered on the MCP server (e.g. `web_search`, `insert_text`). |  |
| **description** | **kotlin.String** | Human-readable description shown to the AI model and in the tools list UI. |  |
| **inputSchema** | [**kotlin.Any**](.md) | JSON Schema describing the tool's input parameters. |  |
| **enabled** | **kotlin.Boolean** | Whether this tool is currently enabled. Disabled tools are hidden from the AI model. |  [optional] |
| **serverType** | **kotlin.String** | The server or tool group the tool belongs to (an MCP server name or a host tool group ID): the key a disabled tool is stored under, so a tool sent in `actionArgs.tools` is still matched to its group. |  [optional] |
| **requireApproval** | **kotlin.Boolean** | Whether the tool asks for approval before it runs, under the `auto` tool permission mode: `false` runs it without asking; `true` or absent leaves it to the always-allow list and the tool's MCP annotations (see `annotations`). Under `ask` every call asks and under `allow` none does, whatever this says. Host tools default to `false`; MCP and custom-server tools leave it unset. |  [optional] |
| **annotations** | [**AiToolAnnotations**](AiToolAnnotations.md) | The MCP tool annotations as the server declared them in `tools/list`; never sent to the model. Under the `auto` tool permission mode a tool that cannot destroy anything runs without approval - one annotated `readOnlyHint: true`, or one with an explicit `destructiveHint: false`; a destructive tool, and one with no annotations (the protocol's default is destructive), keeps asking. |  [optional] |
| **strict** | **kotlin.Boolean** | Hold the model's arguments to `inputSchema` (`strict` of OpenAI and Anthropic tools). Set by the chat action for a closed schema on a profile whose provider takes it. |  [optional] |
| **inputExamples** | [**kotlin.collections.List&lt;kotlin.Any&gt;**](kotlin.Any.md) | Sample arguments of a correct call, each one valid against `inputSchema`. Sent as `input_examples` to a provider that takes them (Anthropic refuses the request when an example does not fit the schema); ignored elsewhere. |  [optional] |
| **deferLoading** | **kotlin.Boolean** | Hold the tool back from the model until the provider's own tool search finds it. A source may set it either way to overrule the engine's own choice (every tool of an MCP server); the engine clears it on a profile whose provider cannot load a tool on demand. |  [optional] |
| **allowedCallers** | [**inline**](#kotlin.collections.List&lt;AllowedCallers&gt;) | Who may call the tool: the model itself (`direct`), code it wrote and the provider runs (`programmatic`), or both. Set by the engine when the host switched programmatic tool calling on, for the tools that run without an approval dialog; cleared on a profile whose provider runs no programs. Absent means direct calls only. |  [optional] |


<a id="kotlin.collections.List<AllowedCallers>"></a>
## Enum: allowedCallers
| Name | Value |
| ---- | ----- |
| allowedCallers | direct, programmatic |



