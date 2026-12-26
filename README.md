# TorosamyTags

按权限解锁、可佩戴的彩色头衔（称号）系统，支持 PlaceholderAPI 显示与 TorosamyCore 脚本扩展。

## 功能特性

- **头衔由配置定义**：在 `tags.yml` 中为每个头衔设置显示文本（支持 `&` 颜色代码）与解锁权限。
- **权限即解锁**：只有拥有该头衔 `permission` 的玩家才能佩戴；未配置权限时自动使用 `default-permission-prefix.<头衔名>`。
- **佩戴与卸下**：`/tags set <头衔>` 佩戴，`/tags set <头衔> <玩家>` 由管理员替他人佩戴，`/tags clear <玩家>` 卸下。
- **持久化**：玩家佩戴记录保存在 `player.yml`，可按开关在玩家加入时重新读取、退出时写回。
- **脚本扩展**：头衔可附带 `commands`、`denyCommands`、`holders` 脚本字段，交给 TorosamyCore 脚本引擎处理。
- **占位符显示**：`%deluxetags_tag%` 输出玩家当前头衔文本；未佩戴时输出 `not-set-holder` 配置的内容。
- **预置示例**：内置一份示例 `tags.yml`，包含「屠龙者」「骨灰级玩家」等头衔，可直接修改或删除。

## 环境要求

| 项目 | 要求 |
| --- | --- |
| 服务端 | Paper（`api-version: 1.13`，构建依赖 `paper-api 26.3`） |
| 前置插件 | TorosamyCore（必需）；PlaceholderAPI（插件启动时会注册 `%deluxetags_tag%` 变量） |

## 安装

1. 将 TorosamyCore 与本插件的 `.jar` 放入 `plugins/` 目录，并安装 PlaceholderAPI。
2. 启动服务器，插件会自动生成 `config.yml`、`lang.yml`、`tags.yml`、`player.yml`。
3. 编辑 `tags.yml` 增删头衔，并用权限插件把对应 `permission` 授予玩家或权限组。
4. 执行 `/tags reload` 重新加载头衔与玩家数据。
5. 玩家使用 `/tags set <头衔>` 佩戴。

## 指令

| 指令 | 说明 | 所需权限 |
| --- | --- | --- |
| `/tags set <头衔>` | 为自己佩戴指定头衔 | `torosamytags.set` |
| `/tags set <头衔> <玩家>` | 为指定玩家佩戴头衔 | `torosamytags.set.other` |
| `/tags clear <玩家>` | 卸下指定玩家的头衔 | `torosamytags.clear` |
| `/tags reload` | 重载配置、头衔列表与玩家数据 | `torosamytags.reload` |

## 权限

| 权限节点 | 说明 | 默认 |
| --- | --- | --- |
| `torosamytags.set` | 使用 `/tags set` 佩戴头衔 | 仅 OP |
| `torosamytags.set.other` | 使用 `/tags set <头衔> <玩家>` 为他人佩戴 | 仅 OP |
| `torosamytags.clear` | 使用 `/tags clear` 卸下头衔 | 仅 OP |
| `torosamytags.reload` | 使用 `/tags reload` 重载插件 | 仅 OP |
| `deluxetags.tag.<头衔名>` | 佩戴对应头衔的资格（`tags.yml` 中每个头衔的 `permission`） | 需权限插件授予 |

插件未在 `plugin.yml` 中声明权限，前三个节点默认只有 OP 拥有；头衔自身的权限由 `tags.yml` 定义（示例中统一为 `deluxetags.tag.<头衔名>`），需要授予玩家后才能佩戴。例如：

```
/lp group default permission set torosamytags.set true
/lp user Steve permission set deluxetags.tag.屠龙者 true
```

## 配置文件

运行时生成 `config.yml`、`lang.yml`、`tags.yml`、`player.yml`。

### config.yml

```yaml
default-tag-holder: "&7&l默认占位"
not-set-holder: "&7&l初出茅庐"
default-permission-prefix: "deluxetags.tag"
join-refresh: false
quit-refresh: true
```

| 配置项 | 说明 |
| --- | --- |
| `default-tag-holder` | 头衔未填写 `tag` 时使用的显示文本 |
| `not-set-holder` | 玩家未佩戴头衔时，`%deluxetags_tag%` 输出的文本 |
| `default-permission-prefix` | 头衔未写 `permission` 时的权限前缀，最终节点为 `<前缀>.<头衔名>` |
| `join-refresh` | 为 `true` 时，玩家加入会从 `player.yml` 重新读取其头衔 |
| `quit-refresh` | 为 `true` 时，玩家退出会把其头衔写回 `player.yml` |

### tags.yml

键名为头衔名，每个头衔支持以下字段：

```yaml
屠龙者:
  tag: '&6&l屠龙者'
  permission: deluxetags.tag.屠龙者
```

| 字段 | 说明 |
| --- | --- |
| `tag` | 实际显示的头衔文本，支持 `&` 颜色代码 |
| `permission` | 佩戴该头衔所需的权限节点；省略时使用 `default-permission-prefix.<头衔名>` |
| `commands` | 该头衔附带的脚本列表（可选） |
| `denyCommands` | 脚本引擎使用的条件拒绝脚本集合（可选） |
| `holders` | 脚本引擎使用的占位符映射（可选） |

### player.yml

玩家头衔数据，格式为 `玩家名: 头衔名`：

```yaml
Steve: 屠龙者
Alex: 农场主
```

文件中的键为玩家名，值为头衔名；手动编辑后执行 `/tags reload` 生效。

### lang.yml

所有提示文本都在这里，支持 `&` 颜色代码：

```yaml
load-tags-message: "&b[服务器娘]&a插件 &eTorosamyTags &a成功加载 &e%amount% &a个成就喵~"
refuse-set-tag: "&b[服务器娘]&c你暂时还没有拥有这个头衔"
set-tag-successful: "&b[服务器娘]&a成功将 &e%old_tag% &a更改为 &e%new_tag%&a"
```

## 常见问题

**Q：提示「你暂时还没有拥有这个头衔」？**
玩家缺少该头衔的 `permission`，请按 `tags.yml` 中的节点授予权限。

**Q：头衔显示为「初出茅庐」或空白？**
玩家尚未佩戴头衔，`%deluxetags_tag%` 会输出 `not-set-holder`；让玩家执行 `/tags set <头衔>` 即可。

**Q：修改 `tags.yml` 后没有生效？**
执行 `/tags reload` 重新加载头衔列表与玩家数据，无需重启服务器。

**Q：玩家改名字后头衔还在吗？**
数据以玩家名为键保存在 `player.yml`，改名后会被视为新玩家，需要重新佩戴或手动修改文件。

**Q：怎么区分玩家有没有佩戴？**
使用 PlaceholderAPI 变量 `%deluxetags_tag%`（Identifier 为 `deluxetags`），可在聊天、计分板等插件中调用。

**Q：删除了某个头衔，佩戴它的玩家会怎样？**
`/tags reload` 后该头衔不再存在，读取时会被跳过，该玩家被视为未佩戴，`%deluxetags_tag%` 回退为 `not-set-holder` 文本。
