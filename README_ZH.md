# GTO HJS

GTO HJS 是 Minecraft 1.20.1 Forge 版 GregTech Odyssey 0.6.0-dev33 的扩展，保留既有机器、配方、内嵌任务章节和资源内容，并适配 dev33 的注册与运行时 API。

> [!WARNING]
> 本项目部分代码、文档、材质和任务内容由 AI 辅助生成或制作，可能包含错误、安全问题，或与上游 API 和许可证不兼容。使用、修改或再分发前请先检查和测试。

[项目首页](README.md) | [English README](README_EN.md) | [开发文档索引（英文）](docs/README_ZH_EN.md) | [中英文变更记录](CHANGELOG.md) | [最新 GitHub 发布](https://github.com/hajishrimp/GTOHJS-over6.0/releases/latest)

项目通过 GTOCore 原生注册流程添加物品、方块、机器、多方块部件、配方类型和配方，不修改 GTOCore 或 EMI 文件。

[大型太阳能发电站](docs/77_solar_power_station.md)可在 LV 阶段搭建。工作台上方放太阳能集热管道机械方块，下方放钢框架，制成一块 Ad Astra 太阳能板。控制器由 LV 组装机制造。成型后，六圈共 216 块面板先转向钢塔，再通过连杆升降和板面俯仰对准脱氧钢十字塔顶下方的集热器。控制器可切换发电和用水产汽，发电上限为 EV 1 A。塔底 36 个机壳位置可安装任意档位的输入仓、输出仓和动力仓。拆解后面板恢复原模型和独立发电。

一站式净化水处理厂使用空间站控制器外观，底层无需铺水。八条固定配方沿用原版各段电压档位和满额产水比例，处理批量扩大至原方案的 100 倍。需要一个维护仓，可安装一个并行仓和一个线程仓。[结构和配方（英文）](docs/76_water_purification_plant.md)

适用的 GTOHJS 配方会遵循 GTO 的自定义配方时间乘数。派生配方根据原配方的实际耗时计算，保留原有加工时长比例。[dev33 配方时长适配（英文）](docs/DEV33_ADAPTATION.md#custom-gto-recipe-duration)

当前源码版本为 `6.0-pre1-for-gtocore-0.6.0-dev33`，新增大型太阳能发电站、一站式净化水处理厂和液体消毒过滤器机械方块。[中英文更新日志](CHANGELOG.md#60-pre1-for-gtocore-060-dev33---2026-12-20)

电路装配线 b 位的皮卡优机械方块，以及装配线和进阶装配线的脱氧钢机械方块，均可替换为任意类型的 ME 样板总成，包括镜像和催化类型，参见[装配线替换支持记录（英文）](docs/70_assembly_line_pattern_buffer_casings.md)。既有闪存修复见[闪存交互与佩戴绑定记录（英文）](docs/68_network_flash_interactions_and_equipped_binding.md)。既有构建和首次进入新存档的记录不代表后续功能均通过游戏验收；材质、界面、传输速率、提示、成型与加工仍以对应功能文档的验证边界为准。既有内容见[移植与架构记录（英文）](docs/45_dev19_to_056_port_and_architecture.md)和[版本发布报告（英文）](docs/74_dev4_release_report.md)。

铂系精炼矩阵的 EMI 配方分类现显示本地化名称 `铂系精炼`，不再显示原始 `gtceu.platinum_refining` 键。

四台加工机器允许使用催化样板总成以外的输入仓，并在控制器上独立选择配方类型。超维度生化工厂派生提取、反应和培养配方，耗时减半、EU/t 不变，机器标记不消耗；培养配方按净化、无菌、绝对洁净维护等级筛选。构建、部署和待验收项目见[控制器输入与生化配方记录（英文）](docs/49_controller_inputs_and_biochemical_recipes.md)。

四台 IV 加工巨构的 X/Q 仓室位可选装真空接口。把真空泵放在接口的水平相邻位置即可为机器提供真空。[dev33 真空接口支持（英文）](docs/DEV33_ADAPTATION.md#iv-multiblock-vacuum-interfaces)

跨配方机器的共享原生并行读取路径现会限制有效并行数，防止“并行数 × 线程数”超出有符号 64 位整数范围。机器继续使用原生读取接口与工厂。[评审修复与验证记录（英文）](docs/72_dev33_review_and_cross_recipe_budget.md)

## 运行与开发依赖

| 组件 | 版本或范围 |
| --- | --- |
| Minecraft | 1.20.1 |
| Forge | 47.4.29 |
| Java | JDK 21，字节码目标 Java 21 |
| GTCEu | 26.11.26 |
| GTOCore 与 GTOLib | GTO 0.6.0-dev33 整合包中的 26.11.10 |
| AE2 | 15.2611.17 |
| Configuration | 3.1.1，提供游戏内配置界面 |

大型花药台使用 Botania 提供的 `botania:fluix_mana_pool`，并依赖整合包中的相关 GTO 集成。使用原版 dev33 整合包中的模组 JAR 和编译参考包进行构建。[构建输入与检查（英文）](docs/DEV33_ADAPTATION.md#build-and-verification)

`ME Placement Tool for gto` 是独立 Mod，不是 GTOHJS 的依赖，可按需单独安装。

## 安装与构建

关闭客户端后，将生产版 GTOHJS JAR 放入 GTO 0.6.0-dev33 实例的 `mods` 目录，移除旧版 GTOHJS JAR。

若已安装 FTB Quests，首次启动会在该文件不存在时，从 JAR 内嵌资源生成
`config/ftbquests/quests/chapters/gto_hjs.snbt`。内嵌文件是干净的初始模板，
不包含玩家完成或领取记录。GTOHJS 不覆盖既有章节，不修改世界进度，也不会
安装或替换 45 个上游 GTO 章节。说明见[内嵌任务章节契约（英文）](docs/75_embedded_ftb_quests_chapter.md)。

将本目录作为独立的 IDEA Gradle 工程打开。使用 Java 21、Gradle 9.8.2 Wrapper，以及本地被 Git 忽略的 `libs/dev33` 和 `libs/dev33-reference` 构建输入。第三方依赖 JAR 不提交、不上传；见[构建依赖说明](libs/README.md)。

```powershell
$env:JAVA_HOME = '<JDK 21 路径>'
./gradlew clean build remapDev33Production -Pdev33ModsDir=libs/dev33 -Pdev33ReferenceDir=libs/dev33-reference --console=plain
```

生产版 JAR 输出至 `build/production-libs/gtohjs-6.0-pre1-for-gtocore-0.6.0-dev33.jar`。

本版将大部分 Mod 源码迁移至 Kotlin。[Kotlin 迁移记录（英文）](docs/review_2026-11-21_round3_kotlin.md)

## 独立物品与方块

| 名称 | 注册 ID | 功能 |
| --- | --- | --- |
| GTOHJS 配方编辑器 | `gtohjs:recipe_editor` | 在 GT 配方机器或原版工作台上打开 dev33 原生配方编辑器。 |
| 自定义多方块结构导出器 | `gtohjs:multiblock_structure_generator` | 选择长方体区域，导出 GTO 多方块 Java 初稿。 |
| 真空覆盖 | `gtohjs:vacuum_cover` | 安装于单方块机器或维护仓，提供 1—3 级真空。 |
| 普通 AE 元件包 | `gtohjs:normal_ae_component_pack` | 预装 129 种 AE 与附属元件。 |
| 超级 AE 元件包 | `gtohjs:super_ae_component_pack` | 预装 17 种超级样板缓存与装配元件。 |
| 整体青铜框架 | `gtohjs:integral_bronze_framework` | 独立结构方块，具有模型、材质、战利品表和合成配方。 |

### 世界碎片

| 名称 | 注册 ID | 名称 | 注册 ID |
| --- | --- | --- | --- |
| 主世界碎片 | `gtohjs:world_fragments_overworld` | 下界碎片 | `gtohjs:world_fragments_nether` |
| 末地碎片 | `gtohjs:world_fragments_end` | 远古世界碎片 | `gtohjs:world_fragments_reactor` |
| 月球碎片 | `gtohjs:world_fragments_moon` | 火星碎片 | `gtohjs:world_fragments_mars` |
| 金星碎片 | `gtohjs:world_fragments_venus` | 水星碎片 | `gtohjs:world_fragments_mercury` |
| 谷神星碎片 | `gtohjs:world_fragments_ceres` | 木卫一碎片 | `gtohjs:world_fragments_io` |
| 木卫三碎片 | `gtohjs:world_fragments_ganymede` | 冥王星碎片 | `gtohjs:world_fragments_pluto` |
| 土卫二碎片 | `gtohjs:world_fragments_enceladus` | 土卫六碎片 | `gtohjs:world_fragments_titan` |
| 霜原星碎片 | `gtohjs:world_fragments_glacio` | 巴纳德 C 碎片 | `gtohjs:world_fragments_barnarda` |

### AE 元件包机制

两种包均使用 AE2 256K 便携物品存储元件外观，初始电量和最大电量均为 `20,000`。每种物品预装 `16,777,216` 个，不受普通交互式 256K 插入容量限制。每个新包分配独立的 GTO 外部存储 UUID，不能拆回元件；不会迁移或修改已移除的三种旧物品实例。新增 `gtohjs:*` 物品使用彩色“由 GTO HJS 添加”来源提示，注入的 `gtocore` 机器通过受控列表加入。

## 机器与多方块部件

以下是既有 22 个注册于 `gtocore` 命名空间的定义：

| 名称 | 注册 ID | 核心行为 |
| --- | --- | --- |
| 碎片世界采集机 | `gtocore:ulv_fragment_world_collection_machine` | ULV 单方块采集机，支持分级超频。 |
| 大型碎片世界采集机 | `gtocore:large_fragment_world_collection_machine` | 仅物品输入输出；能耗 256 倍、耗时 0.25 倍；并行范围 `1..9,007,199,254,740,991`。 |
| 通用蒸汽厂 | `gtocore:universal_steam_factory` | 蒸汽驱动，17 种模式，支持 MV 及以下配方，最终耗时 1t。 |
| 一站式稀土处理厂 | `gtocore:one_stop_rare_earth_processing_plant` | 6 物品/9 流体输入，18 物品/3 流体输出，支持并行与加速，必须维护。 |
| 超维度锻炉 | `gtocore:hyperdimensional_forge` | 无能耗，仅运行土高炉配方，固定 524,288 并行、1t。 |
| 超维度蒸汽炉 | `gtocore:hyperdimensional_steam_furnace` | 蒸汽熔炉配方，固定 524,288 并行、1t，无需蒸汽排气仓。 |
| 超维度冶炼炉 | `gtocore:hyperdimensional_smelter` | 满足温度后运行电力高炉或合金炉配方；独立设置并行与线程，耗时 1t。 |
| 超维度化工厂 | `gtocore:hyperdimensional_chemical_factory` | 大型化学反应釜与聚合模式，无需外部热源，四级真空，自定义并行与线程，耗时 1t。 |
| 进阶发电阵列 | `gtocore:advanced_generator_array` | 最多 16 台受支持的蒸汽、燃烧、燃气、半流质、火箭及硅岩发电机。固定 2 倍发电，阵列附加无线损耗为 0，原生电网仍结算基础损耗。 |
| 蒸汽阵列 | `gtocore:steam_array` | 最多 16 台低压固体或液体锅炉，无预热，蒸汽产量 1.5 倍。 |
| 进阶蒸汽阵列 | `gtocore:advanced_steam_array` | 最多 64 台低压/高压固体、液体或太阳能锅炉；太阳能需日照，产量 1.5 倍。 |
| 进阶炼金釜 | `gtocore:advanced_alchemy_cauldron` | 概率输入需存在但不消耗，概率输出必定成功；必须维护，禁止热力仓，不能泡澡。 |
| 大型花药台 | `gtocore:large_petal_apothecary` | 魔力花园、魔力花园燃料及大型花药台模式，代理 Botania 花药台配方。 |
| ME 输入总成 | `gtocore:me_input_assembly` | 合并 ME 物品与流体输入，分别提供 16 个配置槽。 |
| ME 储备输入总成 | `gtocore:me_stocking_input_assembly` | 从 ME 储备物品和流体；螺丝刀切换关闭、双输入、仅物品、仅流体。 |
| ME 超级样板总成 | `gtocore:me_super_pattern_buffer` | 默认 `9×6×6=324` 槽，最多 `18×10×10=1800` 槽，双向输入输出，逐槽隔离。 |
| ME 超级样板总成代理 | `gtocore:me_super_pattern_buffer_proxy` | 代理样板槽和双向输入输出；仅正确绑定自定义超级总成时转发输出。 |
| ME 超级通配样板总成 | `gtocore:me_super_wildcard_pattern_buffer` | 默认单页 `3×3`，最多 `8×8`；保留通配搜索与黑名单，精确定位来源槽。 |
| 电磁热力控制仓（部件） | `gtocore:electromagnetic_thermal_control_hatch` | MV 热力部件，范围 `0..3600 K`，普通螺丝刀右键切换为机器形态。 |
| 电磁热力控制仓（机器） | `gtocore:electromagnetic_thermal_control_machine` | MV 零能耗热源，默认 `300 K`；主界面设定温度，侧栏设置输出面，螺丝刀切回部件。 |
| 高级无限进气仓 | `gtocore:advanced_infinite_intake_hatch` | MV 外壳，容量 `1,024,000 mB`，可选空气、氧气、氮气；配方输入与外部双向流体能力。 |
| 终极无限进气仓 | `gtocore:ultimate_infinite_intake_hatch` | IV 外壳，容量 `2,147,483,647 mB`，每 tick 补满选定气体。 |

### GTL 衍生新增内容

七台新增多方块机器为 `gtocore:neutron_control_factory`、`gtocore:platinum_refining_matrix`、`gtocore:dragon_field_proliferation_core`、`gtocore:plasma_machine_tool`、`gtocore:hadron_catalytic_refinery`、`gtocore:quantum_mass_spectrum_array` 和 `gtocore:superconducting_fusion_assembler`。专属配方类型为 `gtceu:platinum_refining` 和 `gtceu:exotic_proliferation`。聚变装配机还支持原生激光焊接与拆包，等离子机床支持织布机配方，量子阵列支持覆膜机配方；不受支持的雷电加工模式已移除。

四个自适配输入/输出及激光仓与一个终端沿用 `gtocore:adaptive_net_*` ID。无线塔可在钢机壳位置安装自适配终端，在原生能源单元位置安装无限无线能源塔存储单元。传输接入所选无线塔归属和维度对应的 dev33 电网，并遵循各仓的频率、模板、电压、电流、缓存和速率限制。数据棒为 `gtocore:net_data_stick`，单元为 `gtohjs:infinite_wireless_energy_storage_unit`。使用 `/gtohjs netmap` 和 `/gtohjs dumptemplates` 查询网络和模板。

### 模式与多方块机制

- 进阶发电阵列开启无线模式后，同队伍、同维度的零损耗 MAX 储能档可全额接收输出。成型无线塔可安装无限无线能源塔存储单元。MAX 储能档须有足够容量和吞吐，混用有损单元或转入其他储能档时按电网规则结算。 [dev33 无线结算](docs/DEV33_ADAPTATION.md#remaining-056-behavior)
- 通用蒸汽厂有卷板、轧制、线材轧制、织布、流体固化、车床、提取、打包、拆包、挤压、冲压、多辊轧制、锻锤、化学浸洗、电路组装、搅拌、离心共 17 种模式；模式页最多显示五行，可滚动。
- 电磁热力控制的机器与部件分别注册。普通螺丝刀右键切换，Shift 不切换；仓室转机器会中断关联配方并清空物品和流体。提示仅显示目标形态。
- 两种形态共用目标温度界面，范围 `0..3600 K`，不增加当前模式行；机器不消耗燃料或电力，无其他供能模式，默认 `300 K`，每服务端 tick 恢复设定温度。侧栏仅提供热输出面和覆盖设置。
- 输入、存档与形态传递均使用 K；局部热处理器环境项为 `0 K`，热容为 `2.0`。`0/300/1800/3600 K` 对应内部值 `0/600/3600/7200`，读回温度与设定一致。
- 两形态保留白色温度说明及黄色仓室/机器模式说明，共用八帧普通前覆盖和动画定义；忽略旧发光前覆盖，保留侧面温度计。唯一合成为居中放置 `gtocore:heater -> gtocore:electromagnetic_thermal_control_hatch`，放置后用螺丝刀切换形态。
- 高级进气仓每 20 tick 生成一秒气体，换气前需排空；终极仓每 tick 补满，换过滤器时清空旧气体，前方无遮挡即填入新气体。配方能力为 `IO.IN`，外部为 `IO.BOTH`，可向外输出但不属于配方输出仓；Shift+螺丝刀不能转为普通输出仓。
- 进气仓启停位于左侧配置面板左下角；过滤页仅有空气、氧气和气态氮，遮挡或关闭时停止生成。两种等级均使用原生无限进气仓完整上下格栅，仅 MV/IV 外壳不同。
- 真空覆盖仅安装于普通单方块机器或维护仓，满足 1—3 级而非四级真空；不支持其他控制器或部件，安装和拆除会刷新配方逻辑。
- 超维度冶炼炉支持电力高炉和合金炉；超维度化工厂仅支持大型化学反应釜和聚合。二者并行上限为 `9,007,199,254,740,991`，线程上限为 `2,147,483,647`，独立设置，并以 `long` 乘积检查溢出，不受线圈容量公式限制。
- 冶炼炉最多两个能源或激光输入，必须一个维护仓和一个消声仓；化工厂最多两个能源或激光输入、两个催化剂仓，必须一个维护仓。
- 超维度机器禁止并行、加速、线程和超频仓；结构空气位置使用忽略谓词，放置普通方块不会触发重新验证。
- 两种蒸汽阵列仅接受输入输出仓室，无预热和冷却；进阶阵列额外检查太阳能锅炉集热位置的日照。
- 大型花药台的 Botania 代理配方为 `16 EU/t`、`100t`，不消耗或产出魔力。

## ME 样板与输出机制

- 两种 ME 输入总成提供物品、流体和双输入能力；储备总成直接从已连接 ME 网络提取配方输入。
- 三种超级样板部件同时提供物品/流体输入输出及双输入/双输出能力。
- 产物使用完整 AE 键与 `long` 数量写入网络；堵塞或离线输出持久化，每 20 tick 重试。
- 样板槽只能访问本槽私有电路、物品及流体催化剂，以及机器级共享催化剂，不能读取其他槽的私有催化剂。
- 通配总成通过身份和等价详情将生成样板映射回唯一来源槽；来源不明或有歧义时拒绝执行，不回退到第零槽。
- 两种样板总成模式选择器最多显示五行，可滚动；机器类型从连接的控制器动态读取。

## 游戏内配置

通过“Mods → GTO HJS → Config”打开，修改后重启生效。

| 选项 | 默认值 | 范围 |
| --- | --- | --- |
| 超级样板总成每行槽数 | 9 | 1—18 |
| 超级样板总成每页行数 | 6 | 1—10 |
| 超级样板总成最大页数 | 6 | 1—10 |
| 超级通配样板总成每行槽数 | 3 | 3—8 |
| 超级通配样板总成每页行数 | 3 | 3—8，固定一页 |

扩容按线性槽位顺序保留样板和配置；缩容仅保留容纳范围内的槽，超出部分会删除。仅超级样板总成会随列数动态加宽，原生 GTO 总成和超级通配总成保持原生宽度。

## 开发工具

### GTOHJS 配方编辑器

右键 GT 配方机器或原版工作台可打开 dev33 原生编辑器。点击 **导出 Java** 可把机器或原版工作台配方保存为 `<游戏目录>/gtohjs/recipe` 中的 Java 注册类。原生游戏日志输出和机器配方二进制导出也可使用。

### 自定义多方块结构导出器

支持蒸汽/电力机器、两点选区，以及控制器、输入、输出、维护、并行、加速替代方块。电力模式允许能源仓上限 `1..64`、输入输出上限 `-1..64` 和维护/并行/加速开关；蒸汽模式强制禁用后三项。

各轴最多 32 格，总体积最多 32,768 格。空气导出为空格和忽略谓词，可在空位放置任意方块。Java 初稿使用 dev33 的 `Piece`、`Symbols` 和 `Structure` API，按后侧优先、每层从上到下导出至 `<游戏目录>/gtohjs/structures`。工具支持扫描和生成 Java 初稿。

## 专属配方类型

| 配方类型 | 输入输出限制 | 用途 |
| --- | --- | --- |
| `gtceu:one_stop_rare_earth_processing` | 物品 6 入/18 出，流体 9 入/3 出 | 一站式稀土处理。 |
| `gtceu:large_petal_apothecary` | 物品 17 入/1 出，无流体 | Botania 花药台代理。 |
| `gtceu:fragment_world_collection` | 物品 3 入/12 出，流体 1 入/1 出 | 世界碎片、矿石、流体与特殊资源采集。 |
| `gtceu:advanced_alchemy_cycles` | 物品 13 入/1 出，流体 7 入/3 出 | 高级炼金锅稳定盖亚魂、合批产出三种英雄流体。 |

## 配方内容

本页列出 770 条注册或代理配方。相关资料见[中英文变更记录](CHANGELOG.md)与[开发文档索引（英文）](docs/README_ZH_EN.md)。

| 类别 | 数量 | 内容 |
| --- | ---: | --- |
| 碎片世界采集 | 254 | 15 条碎片转换、101 条矿石、130 条流体、7 条特殊资源及 1 条大马士革钢粉配方。 |
| 多辊轧机批量配方 | 408 | 为同时具有锭和粉的材料注册 `64 锭 -> 64 粉`，`16 EU/t`，耗时 `max(1, 材料质量/2)`；锻锤不再保留 HJS 批量配方。 |
| Botania 花药台代理 | 71 | `16 EU/t`、`100t`，无魔力输入输出。 |
| 工作台有序合成 | 22 | 最终 ID 为 `gtohjs:shaped/<路径>`。 |
| 化学反应釜铂族污泥 | 4 | 黝铜矿、辉铜矿、斑铜矿、硫铂矿处理。 |
| 铂族污泥电解 | 1 | 36 污泥粉产出铂/钯/钌/铱各 4、锇 2、铑 3；`2048 EU/t`、`1000t`。 |
| 一站式稀土处理 | 3 | 独居石、氟碳镧铈矿、稀土氧化物分离，`1920 EU/t`。 |
| ME 输入总成合成 | 2 | 普通总成 `480 EU/t, 300t`；储备总成 `30720 EU/t, 300t`。 |
| 导入机器合成 | 3 | 大型花药台组装机配方；超维度化工厂和冶炼炉装配线配方，后二者使用 ZPM 电路标签。 |
| 高级炼金循环 | 2 | 每批产出 4 个盖亚魂，或同时产出三种英雄流体各 2,000 mB。[循环详情（英文）](docs/DEV33_ADAPTATION.md#advanced-alchemy-cauldron-cycles) |

碎片采集省略 GTO 中不存在的三种概率晶体输出；缺失的纯钛钻头映射为 `gtocore:titanium_ti64_drill_head`。大型采集机没有流体仓位置，流体采集在单方块机器中运行。

22 条有序配方包括整体青铜框架、一站式稀土处理厂、通用蒸汽厂、进阶炼金釜、进阶发电阵列、两种蒸汽阵列、福鲁伊克斯魔力池、LV/MV 机器外壳、超维度锻炉与蒸汽炉、碎片采集兼容项、大型与 ULV 碎片采集机、超级样板总成及代理、超级通配样板总成、电磁热力控制仓、两种无限进气仓和真空覆盖。保留的最终 ID 包括 `gtohjs:shaped/electromagnetic_thermal_control_hatch`、`gtohjs:shaped/advanced_infinite_intake_hatch`、`gtohjs:shaped/ultimate_infinite_intake_hatch` 和 `gtohjs:shaped/vacuum_cover`。

## 兼容性与文档范围

注册遵循 GTO 原生生命周期，加载后检查注册身份、配方、结构与能力。样板网格、动态宽度、滚动模式页、代理输出和隔离修复仅作用于对应 GTOHJS 机器。大型花药台将 71 条代理配方同步至 GTO 客户端配方缓存显示，不修改 EMI 源码。

清洁源码包包含开发文档、注册模板、规则与索引；公开镜像是否包含内部文档在发布时另行决定。已移除的自定义车床、大型自定义切割机、终极终端与导出器预览不会因历史翻译键而重新注册。

## 许可证边界与第三方声明

GTOHJS 自有源代码使用 [LGPL-3.0-only](LICENSE)；原创材质、美术作品和任务内容使用 `CC-BY-NC-SA-4.0`。GTOCore 和 GTOLib 是外部依赖，本项目不对其重新授权。既有检查记录中的 GTOLib 构件标注为 `All Right Reserved`，本项目不授予重新发布或修改 GTOLib 源码的权限。完整程序许可正文见[LICENSE](LICENSE)，第三方资源继续遵循其上游条款。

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
