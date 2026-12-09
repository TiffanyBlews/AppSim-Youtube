# 相对原仓库（Acrab-Agentic-Labs/AppSim-Youtube）的改动与修复记录

本分支（`fix/video-community-bugs`）基于上游 `Acrab-Agentic-Labs/AppSim-Youtube`（`master` / `c877584`）维护，记录本团队针对 GUI Agent 评测中复现的 App 缺陷所做的全部修复。

## 第一轮修复（`0a2e22e`，2026-11-24）

修复 YouTube 搜索、评论输入、底部导航与频道订阅映射缺陷：

| 文件 | 修复内容 |
|---|---|
| `SearchResultDedup.kt` | 修复中文「官方」等关键词搜索过滤与结果去重逻辑。 |
| `CommentsSheet.kt` | 为评论面板补充 `.navigationBarsPadding().imePadding()`，修复三键导航栏遮挡评论输入框及回车意外关闭评论面板的问题。 |
| `AppChrome.kt` | 为 `BottomBar` 增加 `.navigationBarsPadding()`，避免底部「You」等标签与系统三键导航栏重叠。 |
| `YoutubeApp.kt` | 修正 `creatorProfileKey` 匹配逻辑，按发布者身份精确匹配（避免 Apple Support 视频订阅错误落盘到 `apple` 频道）。 |

## 第二轮修复（2026-11-30）：底部弹窗避让导航栏、系统返回键保活与点赞图标区分

### 修复背景
在人工复核 YouTube 12 族失败轨迹时，定位出 3 个高发 App 缺陷：
1. **播放设置等底部弹窗被三键导航栏遮挡**（`H2`/`H3`/`H4`、`T31`/`T32`）：`MainActivity` 启用了 `enableEdgeToEdge()`，但 `PlaySettingsSheet`、`PlaySettingsMoreSheet`、`PlayCurrentVideoQualitySheet`、`OverflowActionsSheet` 均缺少 `.navigationBarsPadding()`，导致最底行 `More`（含 `Ambient mode` 入口）与系统 Home 键重合，点击直接回桌面。
2. **系统返回键直接杀掉 Activity 并清空交互状态**（`D2`/`F1`/`L1`/`L2`/`L4`/`C2`/`T33`）：`YoutubeApp` 与 `VideoPlayScreen` 未注册 Compose `BackHandler`，触发 `navigate_back` 会退出 App；重开后 `YoutubePresenter.init` 调用 `persistState(reset = true)` 清空 `task_state.json`，导致此前访问的 `history` 事件、初态订阅或 Watch later 修改全部丢失。
3. **未点赞与已点赞图标视觉混淆**（`A1`）：`UiIcons.kt` 将未点赞图标 `LikeIcon` 设为实心 `Icons.Rounded.ThumbUpOffAlt`，而旁边 `DislikeIcon` 为空心，导致模型误以为未点赞视频已处于点赞状态。

### 具体改动

| 文件 | 修复内容 |
|---|---|
| `app/src/main/java/com/example/youtube_sim/view/component/PlaySettingsSheets.kt` | 为 `PlaySettingsSheet` 与 `PlaySettingsMoreSheet` 的内容 `Column` 添加 `.navigationBarsPadding()`，确保 `More` 行及底部开关完整位于系统导航栏上方。 |
| `app/src/main/java/com/example/youtube_sim/view/component/PlayCurrentVideoQualitySheet.kt` | 为当前视频画质选择弹窗添加 `.navigationBarsPadding()`。 |
| `app/src/main/java/com/example/youtube_sim/view/component/OverflowMenus.kt` | 为历史记录/播放列表更多操作弹窗添加 `.navigationBarsPadding()`。 |
| `app/src/main/java/com/example/youtube_sim/view/YoutubeApp.kt` | 增加 Compose `BackHandler(enabled = state.overlay != null)`，使系统返回键在应用内逐级退回（设置子页退回设置页，其余覆盖页调用 `dismissOverlay()`），不再退出 App。 |
| `app/src/main/java/com/example/youtube_sim/view/component/VideoPlayScreen.kt` | 增加 Compose `BackHandler`，在评论、设置、更多设置或画质弹窗打开时，系统返回键优先关闭弹窗并留在视频播放页。 |
| `app/src/main/java/com/example/youtube_sim/view/component/UiIcons.kt`、`VideoPlayContent.kt` | 未点赞状态改用空心 `Icons.Outlined.ThumbUp`，已点赞状态改用实心 `Icons.Rounded.ThumbUp`，消除视觉歧义。 |

### 验证记录
- 确定性 GUI 验收：
  - `PlaySettingsSheet` 中 `More` 行实测坐标 `bottom=2193 < 2274`（完整位于导航栏上方），点击顺利打开 `PlaySettingsMoreSheet` 并切换 `Ambient mode`；
  - 从 Search 与 `PlaySettingsMoreSheet` 按系统 `Back` 均留在 `com.example.youtube_sim` 内且 `task_state.json` 完整保留历史事件；
  - 实拍未点赞播放页确认点赞图标为空心拇指，与 Dislike 风格一致。
- 端到端回归：配合 M3A 与题面修复，YouTube 原先失败的 16 道视频扩展题（`A1`/`C2`/`C4`/`D2`/`E1`/`E3`/`F1`/`F4`/`H2`/`H3`/`H4`/`I1`/`I4`/`L1`/`L2`/`L4`）在 Qwen4 Max 上达到 **16/16（100%）** 首次通过。

## 第三轮增强（2026-12-08）：按视频独立评论池与回复指定评论（Reply）

### 改动背景
- 原实现所有视频共享 4 条固定内置评论，且 `CommentsSheet` 中的 `Reply` 图标未绑定点击事件，仅支持发表一级评论，无法支撑跨视频口碑比较与指定评论回复任务（`Q`/`Z` 家族对齐 Bilibili 端）。

### 具体改动
| 文件 | 改动内容 |
|---|---|
| `HomeModels.kt` | `VideoComment` 新增默认空字段 `replies: List<VideoComment> = emptyList()`。 |
| `InteractionLogModels.kt` | 新增 `PostedReply` 与 `InteractionSnapshot.postedReplies`，在 `task_state.json` 中序列化 `posted_replies` 字段；原有 `posted_comments` 格式保持不变。 |
| `PresenterData.kt` | 新增 `canonicalVideoId()`、`commentsByCanonicalVideoId`（覆盖 15 个 canonical 视频 ID 的主题化独立评论，且保留原 4 条评论在 `I1–I4` 对应视频中确保向后兼容）与 `initialCommentsFor()`。 |
| `YoutubeContract.kt`、`YoutubePresenter.kt` | 新增 `onReplySubmitted(itemId, replyToHandle, text)`，更新目标父评论的 `replies` 与 `replyCount`，并在 `task_state.json` / `messages.json` 中记录 `reply_comment` 与 `posted_replies`。 |
| `YoutubeApp.kt`、`VideoPlayScreen.kt`、`CommentsSheet.kt` | 接入每部视频独立评论列表与 `onReplyComment` 回调；`CommentRow` 中点击 `Reply` 触发输入框顶部 `Replying to @handle` 横幅，提交后在该评论下缩进展示回复内容。 |
| `YoutubePresenterLoggingTest.kt` | 新增独立评论池向后兼容性及 `onReplySubmitted` 落盘单测。 |

## 第四轮修复（2026-12-09）：全屏视频/搜索/频道页避让系统三键导航栏

- **问题根因**：`MainActivity` 启用 `enableEdgeToEdge()`，但 `VideoPlayContent`、`SearchScreen` 与 `ChannelScreen` 的根 `LazyColumn` 缺少 `.navigationBarsPadding()`，导致列表最底部一行视频卡片与 Android 三键导航栏（Home 键）重叠，模型点击底部推荐视频或搜索/频道结果时误触系统 Home 键回到桌面。
- **改动文件**：为 `VideoPlayContent.kt`、`SearchScreen.kt`、`ChannelScreen.kt` 的根 `LazyColumn` 补充 `.navigationBarsPadding()`，确保底部卡片始终落在系统导航栏上方可安全点击区域。
