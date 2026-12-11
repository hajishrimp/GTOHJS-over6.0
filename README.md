# GTO HJS

> [!WARNING]
> 本项目部分代码、文档、材质和任务内容由 AI 辅助生成或制作，可能包含错误、安全问题，或与上游 API 和许可证不兼容。使用、修改或再分发前请先检查和测试。

当前版本为 `6.0-dev4-for-gtocore-0.6.0-dev33`，发布包为 `gtohjs-6.0-dev4-for-gtocore-0.6.0-dev33.zip`。本版以既有功能基线完成 GTO 0.6.0-dev33 适配，保留既有机器、配方、任务模板和资源，并修复 dev33 启动、配方注册、跨配方执行预算和 EMI 分类翻译问题。[本版完整更新日志](CHANGELOG.md#6.0-dev4-for-gtocore-0.6.0-dev33---2026-12-11)

本版将主要 Mod 源码迁移至 Kotlin，并保留既有 Java 注册入口、Mixin、注册 ID 和存档行为。[Kotlin 迁移记录（英文）](docs/review_2026-11-21_round3_kotlin.md)

电路装配线 b 位的皮卡优机械方块，以及装配线和进阶装配线的脱氧钢机械方块，均可替换为任意类型的 ME 样板总成，详见[装配线替换支持记录（英文）](docs/70_assembly_line_pattern_buffer_casings.md)。游戏内验收以对应功能文档为准。

- [完整英文 README](README_EN.md)
- [完整中文 README](README_ZH.md)
- [中英文完整变更记录](CHANGELOG.md)
- [最新 GitHub 发布](https://github.com/hajishrimp/GTOHJS-over6.0/releases/latest)
- [开发文档索引（英文）](docs/README_ZH_EN.md)
- [构建依赖说明（英文）](libs/README.md)

GTO HJS 为 Minecraft 1.20.1 Forge 版 GregTech Odyssey 0.6.0-dev33 扩展额外的机器、配方、任务和资源。

## 完整内容索引

- 保留既有物品、配方编辑器、结构导出器、真空覆盖、预装 AE 元件包、整体青铜框架和世界碎片；新增 `gtocore:net_data_stick` 与 `gtohjs:infinite_wireless_energy_storage_unit`。
- 保留原有 22 个 `gtocore` 机器或仓室定义，新增 7 台 GTL 衍生多方块机器与 5 个自适配电网仓室/终端。
- 1 个 `gtohjs` 覆盖定义：真空覆盖，可为单方块机器或多方块维护仓提供真空等级 1-3。
- 保留原有 3 个配方类型，并新增铂精炼、奇异增殖、雷电加工 3 个配方类型。
- 本版保留的清单统计了 768 条注册或代理的配方，包括 254 条碎片世界采集、408 条多辊式轧机批量配方、71 条 Botania 代理、22 条工作台有序配方、4 条化学污泥、1 条污泥电解、3 条稀土、2 条 ME 总成和 3 条导入机器配方。[后续配方变更](CHANGELOG.md)
- ME 机制：物品/流体组合输入总成、最多 1,800 或 64 个槽位的可配置样板网格、双向 ME 输出、离线持久化和重试、可滚动的五行机器模式页、每个样板独立催化剂和机器级共享催化剂。
- 机器机制：包含搅拌机和离心机的 17 模式、最终耗时 1t 的通用蒸汽厂；高级机器的自定义并行和线程；固定 524,288 并行的超维度机器；16 台发电机的进阶发电阵列，发电倍率固定为 2 倍，阵列附加无线损耗为 0，dev33 电网仍结算基础损耗；可容纳 16/64 台锅炉的蒸汽阵列；面向玩家的 `0..3600 K` 电磁热力控制，其控制器本地采用零环境温度校准，使实际温度等于设定 K 值；仓室和机器形态共用相同的目标温度 UI，不增加当前模式文字；默认 `300 K` 的零能源机器形态；使用普通螺丝刀切换形态并只显示目标形态消息；唯一的居中 `gtocore:heater -> gtocore:electromagnetic_thermal_control_hatch` 工作台配方；可选择空气/氧气/氮气的进气仓；三级真空覆盖支持；概率输入输出重写；Botania 配方代理和运行时配方显示同步。
- 热力仓和进气仓外观：热力仓前面只使用用户提供的八帧普通覆盖并保留侧面温度计；两个进气仓等级都显示完整的上下进气格栅。
- 开发工具：机器和工作台配方初稿生成、中键编辑物品/流体数量、两点多方块扫描和 Java 结构导出。导出器不包含预览页面。
- 元件包：普通包和超级包分别包含 129 和 17 种物品；每种物品数量为 `16,777,216`；电量为 `20,000`；使用独立的外部存储 UUID，不迁移或修改已移除的三种元件包实例。

`ME Placement Tool for gto` 是完全独立发布的 Mod，不是 GTOHJS 的依赖。GTOHJS 不引用它的运行时物品 ID，两个 Mod 可以单独安装。

当前清洁源码包包含开发文档、注册模板、项目规则和索引；第三方 Mod JAR、Gradle 缓存、运行日志和临时逆向工程输出不会放入清洁源码副本。

## 许可与第三方声明

源代码使用 [LGPL-3.0-only](LICENSE) 许可证。GTOHJS 原创材质和任务内容使用 CC BY-NC-SA 4.0 许可证；第三方资源不重新授权，继续遵循各自上游项目的许可条款。

以下许可摘要、原创内容许可和第三方来源声明已经完整整合到本 README；不再保留独立的许可或来源文件。

### 原创材质与任务内容许可

SPDX 标识符： `CC-BY-NC-SA-4.0`

除[下方第三方声明](#第三方资源声明)列出的内容外，GTOHJS 贡献者拥有的原创材质、美术作品和任务内容采用 [知识共享署名—非商业性使用—相同方式共享 4.0 国际许可（CC BY-NC-SA 4.0）](https://creativecommons.org/licenses/by-nc-sa/4.0/).

可在署名、非商业性使用和相同方式共享条件下分享与改编这些内容。署名应注明 `GTO HJS contributors`，并链接到获取内容的项目源码页面。如本摘要与许可正文存在差异，以 [CC BY-NC-SA 4.0 许可正文](https://creativecommons.org/licenses/by-nc-sa/4.0/legalcode)为准。

此内容许可不适用于 Java、JavaScript、JSON、Gradle 脚本或其他程序源码；程序源码采用根目录 `LICENSE` 中的 `LGPL-3.0-only` 许可，也不因此重新授权第三方内容。第三方资源来源与上游条款见[第三方资源声明](#第三方资源声明)。

### 第三方资源声明

GTOHJS 原创材质与任务内容采用[上方说明的原创内容许可](#原创材质与任务内容许可)。从其他 Mod 复制或改编的资源不属于该许可范围，继续遵循上游条款。以下声明记录其来源，不替代或扩大上游许可。

#### ExtendedAE 配方编辑器图标

- GTOHJS 资源： `assets/gtohjs/textures/item/recipe_editor.png`
- 上游资源： `assets/expatternprovider/textures/item/pattern_modifier.png`
- 上游项目： [ExtendedAE](https://github.com/GlodBlock/ExtendedAE)，版本 1.4.17
- 使用关系：逐字节复制。GTOCore 0.5.6-beta 的配方编辑器物品模型也引用此上游资源。
- 许可记录：已检查的 ExtendedAE Forge 构件在 `META-INF/mods.toml` 中声明 `LGPL-3.0`。

#### GTOCore 整体青铜框架

- GTOHJS 资源： `assets/gtohjs/textures/block/casings/integral_bronze_framework.png`
- 上游资源： `assets/gtocore/textures/block/casings/integral_framework/ulv.png`
- 上游项目： [GTOCore](https://github.com/GregTech-Odyssey/GTOCore)，版本 0.5.6-beta
- 使用关系：为 GTOHJS 整体青铜框架重新着色并改编。
- 许可记录：已检查的 GTOCore 源码仓库在 `LICENSE` 中包含 GNU 宽通用公共许可证第 3 版正文。

#### GTOCore 与 GTCEu 可配置仓室及覆盖图层

- GTOHJS 资源：`assets/gtohjs/textures/block/machines/electromagnetic_thermal_control_hatch/` 内的普通正面动画及 `assets/gtohjs/textures/block/cover/vacuum_cover.png`。进气仓直接引用 Core 图层；未使用的自定义进气贴图和电磁发光贴图已移除。下方保留早期组合素材的来源记录。
- 上游资源： GTCEu IV 并行仓、HV 物品磁铁及高级物品检测覆盖材质；GTOCore MV 加速仓、无限进气仓和高压蒸汽真空泵材质。
- 上游项目： [GregTech CEu Modern](https://github.com/GregTechCEu/GregTech-Modern) 与 [GTOCore](https://github.com/GregTech-Odyssey/GTOCore)，来自 GTO 0.5.6-beta 依赖集。
- 使用关系：通过裁剪、重新着色和组合制作。电磁仓保留 IV 并行仓中心与 HV 磁铁上半部，使用 MV 加速仓的蓝色动画作为发光磁场；进气仓上半部保留无限进气仓百叶图案；真空覆盖组合检测覆盖底图和真空泵侧面玻璃，添加蓝色边框与 `#` 标记。
- 许可记录：已检查的 GTOCore 源码仓库在 `LICENSE` 中包含 GNU 宽通用公共许可证第 3 版正文。 GTCEu 资源继续遵循上游项目许可。

#### GTLCore 世界碎片与采集机图层

- GTOHJS 资源： `assets/gtohjs/textures/item/world_fragments_*.png`以及 `assets/gtohjs/textures/block/machines/fragment_world_collection_machine/*`
- 上游资源： 对应的 `assets/gtlcore/textures/item/world_fragments_*` 以及 `assets/gtceu/textures/block/machines/fragment_world_collection_machine/*` 文件
- 上游项目： [GTLCore](https://github.com/nutant233/GTLCore)，版本 `1.2.2.9-fix4`，随 GregTech Leisure 1.4.5.1 分发
- 使用关系：复制材质；GTOHJS 物品模型 JSON 仅将材质命名空间从 `gtlcore` 改为 `gtohjs`。
- 许可记录：已检查的 GTLCore 构件在 `META-INF/mods.toml` 中声明 `LGPLv3.0`。

版权归各上游贡献者所有。
