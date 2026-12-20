# GTO HJS 更新日志 / Changelog

## 6.0-pre1-for-gtocore-0.6.0-dev33 - 2026-12-20

### 中文

#### feat

- 新增 LV 大型太阳能发电站与太阳能板配方。六圈面板先转向，再通过连杆升降对准钢塔，可切换发电和产汽。
- 新增一站式净化水处理厂、液体消毒过滤器机械方块及其 EV 组装机配方。八条处理配方沿用原版水质档位和满额产水比例，按 100 倍批量处理。

### English

#### feat

- Add the LV Large Solar Power Station and solar panel crafting recipe. Six rings of panels turn toward the steel tower and raise or lower their plates. The controller switches between power and steam.
- Add the All-in-One Water Treatment Plant and the Liquid Sterilizing Filter Casing with their EV assembler recipes. Eight treatment recipes preserve the native water grades and successful yield at 100 times the batch size.

## 6.0-dev6_fix2-for-gtocore-0.6.0-dev33 - 2026-12-20

### 中文

#### fix

- 修复 GTO 后台配方注册尚未完成时触发的客户端启动崩溃。

### English

#### fix

- Fix a client startup crash that could occur while GTO was still registering recipes in the background.

## 6.0-dev6_fix1-for-gtocore-0.6.0-dev33 - 2026-12-12

### 中文

#### fix

- 修复普通 AE 元件包初始化失败，旧超大接口的方块和面板替换为 ME 接口 (II) 的对应形态。
- 新初始化的超级 AE 元件包预装虚拟成分提供机，替换原有的虚拟物品供应机。

### English

#### fix

- Fix Normal AE Component Pack initialization by replacing the old Oversize Interface block and cable part with both forms of ME Interface (II).
- Newly initialized Super AE Component Packs include the Virtual Ingredient Provider in place of the Virtual Item Supply Machine.

## 6.0-dev6-for-gtocore-0.6.0-dev33 - 2026-12-12

### 中文

#### fix

- 修复自定义配方时长倍率导致的魔力转换器等配方注册崩溃。深度化学扭曲仪和超维度生化工厂的派生配方按原配方的实际耗时计算，避免重复应用倍率。

### English

#### fix

- Fix startup crashes while registering Mana Converter and other recipes with a custom recipe duration multiplier. Derived recipes for the Deep Chemical Distorter and Hyperdimensional Biochemical Factory use the source recipe's effective duration to avoid applying the multiplier twice.

## 6.0-dev5-for-gtocore-0.6.0-dev33 - 2026-12-12

### 中文

#### feat

- HJS 任务章节现内嵌在模组 JAR 中；安装 FTB Quests 后，若章节尚不存在，游戏会在标准配置目录生成一份干净的初始任务模板，不包含玩家完成或领取记录，也不会修改既有章节或世界进度。

### English

#### feat

- The HJS quest chapter is now embedded in the mod JAR. When FTB Quests is installed, a clean starter template is created in the standard config directory if the chapter is absent. It contains no player completion or claim records and does not modify an existing chapter or world progress.

## 6.0-dev4-for-gtocore-0.6.0-dev33 - 2026-12-11

首个 GTO 0.6.0-dev33 版本记录 / First release record for GTO 0.6.0-dev33.

### 中文

#### feat

- 完成 GTO 0.6.0-dev33 适配，更新 Forge 47.4.29、GTCEu 26.11.26、GTOCore/GTOLib 26.11.10 和 Java 21 构建链，保留既有机器、配方、任务模板和资源内容。
- 将主要源码迁移到 Kotlin，并保留既有 Java 注册入口、Mixin、注册 ID、存档数据和玩家可见行为。

#### fix

- 修复 Forge 47.4.29 加载 HJS Mixin 配置时的兼容性问题。
- 修复大型花药台注册魔力花园、燃料和 Botania 配方模式时的启动崩溃，以及相关 Core 配方数据加载失败。
- 修复自适应电网终端的库存类型检查导致的启动崩溃。
- 修复 ME 超级样板总成和超级通配符样板总成的输出能力注册导致的启动失败。
- 修复大型花药台装配配方和工作台配方使用旧物品别名导致的初始化失败，统一使用 `botania:fluix_mana_pool`。
- 修复跨配方机器在高并行与高线程组合下的执行预算溢出。
- 修复超维度生化工厂派生配方输入校验导致的启动崩溃。
- 修复铂系精炼矩阵的 EMI 配方分类显示原始键而非本地化名称的问题。

### English

#### feat

- Completed the GTO 0.6.0-dev33 adaptation with Forge 47.4.29, GTCEu 26.11.26, GTOCore/GTOLib 26.11.10 and the Java 21 build chain while retaining the existing machines, recipes, quest templates and resources.
- Migrated most source files to Kotlin while preserving the existing Java registration entry points, Mixins, registry IDs, saved data and player-visible behavior.

#### fix

- Fix HJS Mixin configuration compatibility with Forge 47.4.29.
- Fix startup crashes when the Large Petal Apothecary registers its mana garden, fuel and Botania recipe modes, including the related Core recipe-data failure.
- Fix a startup crash in the Adaptive Grid Terminal inventory check.
- Fix a startup failure when registering output abilities for the ME Super Pattern Buffer and its wildcard variant.
- Fix recipe initialization by using Botania's canonical `botania:fluix_mana_pool` item in the Large Petal Apothecary assembler and crafting recipes.
- Fix cross-recipe execution-budget overflow with high parallel and thread settings.
- Fix a startup crash when validating derived Hyperdimensional Biochemical Factory recipe inputs.
- Fix the Platinum Refining Matrix EMI category showing the raw recipe key instead of its localized name.
