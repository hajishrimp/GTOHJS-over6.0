# GTOHJS Documentation Index

- [Large Solar Power Station](77_solar_power_station.md) covers the LV
  recipes, capped steel cross, panel placement, rod motion, power and steam.
  大型太阳能发电站可在 LV 阶段搭建，六圈面板转向后由连杆升降聚光，可切换发电和产汽。

- [All-in-One Water Treatment Plant](76_water_purification_plant.md) covers the
  Space Station controller appearance, eight 100-fold purification shortcuts
  with native voltage tiers, service hatches and EV assembler recipes.
  一站式净化水处理厂使用空间站控制器外观，底层无需铺水，八级净化捷径按原版档位运行。

- [Liquid Sterilizing Filter Casing](DEV33_ADAPTATION.md#liquid-sterilizing-filter-casing)
  keeps the white GTCEu filter housing and uses bright leaf-green slats.
  液体消毒过滤器机械方块保留 GTCEu 过滤器的白色外壳，内部条纹为亮叶绿色，可在创造模式的建筑方块栏中找到。
- [Asynchronous client recipe initialization](DEV33_ADAPTATION.md#asynchronous-client-recipe-initialization)
  records the fix for the startup crash when Forge load completion overlaps
  GTO's background recipe registration.
- [Advanced Alchemy Cauldron cycle recipes](DEV33_ADAPTATION.md#advanced-alchemy-cauldron-cycles)
  records the combined Gaia Spirit and Hero fluid batches for dev33.
- [Dev33 AE component packs](28_preloaded_ae_component_packs.md#dev33-me-interface-ii-compatibility)
  records the native ME Interface (II) replacements, normal-pack initialization
  retry behavior, and the Virtual Ingredient Provider in the super pack.
- [Custom GTO recipe duration](DEV33_ADAPTATION.md#custom-gto-recipe-duration)
  covers the dev33 startup fix and the timing of native-derived recipes.
- [Embedded FTB Quests chapter](75_embedded_ftb_quests_chapter.md) records the
  clean starter-template installation, existing-file preservation and the
  boundary between the addon-owned chapter and 45 upstream templates.
- [Dev33 biochemical input validation repair](73_dev33_biochemical_input_validation.md) records the native slicing contract, compiled-consumer regression and production verification.
- [Platinum Refining Matrix](46_platinum_refining_matrix.md) records the localized `gtceu.platinum_refining` EMI category title and the native recipe contract.
- [GTOHJS 6.0-dev4 release report](74_dev4_release_report.md) records the player-visible fixes and the GitHub release package.
- [Registration templates](registration_templates_zh.md) collects the machine, recipe and recipe-type registration examples for the GTOHJS source layout.

- Dev33 review and cross-recipe budget safety covers the pinned dependency
  contract, shared-base Mixin, 11 compiled JVM cases, and successful Java 21
  online clean build with production JAR verification. Game startup and
  saved-world execution acceptance are pending.
  [Development record](72_dev33_review_and_cross_recipe_budget.md)

- [Dev4 recipe registry correction and Kotlin migration](DEV33_ADAPTATION.md#dev4-recipe-registry-correction): canonical Botania item references, preserved crafting and assembler outputs, seven additional Kotlin implementations, and the standalone Gradle setup.
- [GTOHJS dev33 adaptation](DEV33_ADAPTATION.md) records the Kotlin source
  layout, native API changes, the production build, verification, and
  generator-array tooltip and quest guidance. The
  [Dev2 startup fixes](DEV33_ADAPTATION.md#dev2-startup-fixes) cover Mixin
  configuration and Large Petal Apothecary registration. The dev3
  [native recipe tooling](DEV33_ADAPTATION.md#native-recipe-tooling) notes
  cover the recipe loader and adaptive terminal startup repairs.
- [Native fusion parallel support](native_fusion_parallel.md) describes the
  five fusion definitions and their shared parallel-hatch limit.

- [Third-round Kotlin migration](review_2026-11-21_round3_kotlin.md):
  handwritten recipe providers, mixed-language discovery, field-compatible
  ME configuration, native registration ABI, item drafts, persisted
  machine and adaptive-network fields, and IDEA inspection repairs.

- [Second-round code review](review_2026-11-21_round2.md):
  configuration and recipe-discovery recovery, wildcard cache and push
  behavior, client rendering separation, and pinned dependency findings.

- [Safety and maintainability review remediation](review_2026-11-21_remediation.md):
  adaptive network bounds, recipe editor validation, wildcard provider
  extraction, compatibility adapters, and registration checks.

- [Naquadah processing shortcuts](62_mineral_and_biochemical_shortcuts.md#naquadah-processing-shortcuts-2026-11-21):
  ten Deep Chemical Distorter recipes, their voltage and coil requirements,
  and removal of the wheat-to-stem-cells extractor recipe.

- [Simple space station handler registration](45_dev19_to_056_port_and_architecture.md#simple-space-station-handler-registration):
  5.8-pre2 prevents an empty recipe handler unit from crashing formation.

- `40_configurable_thermal_and_infinite_intake_hatches.md` and
  `45_dev19_to_056_port_and_architecture.md`: 5.8-pre1 dedicated-server
  chunk lookup repair for both Infinite Intake Hatches and the adaptive
  energy network terminal.

- `70_assembly_line_pattern_buffer_casings.md`: all nine ME pattern buffers
  at Circuit Assembly Line Pikyonium casing positions in 5.8-pre1 and at
  Assembly Line and Advanced Assembly Line steel positions since fix2.

- Document67 now specifies the corrected neutron power ratio:1 keV =2 EU,
  with one recipe's EU/t for adaptive1..2048 batches (2026-11-17).

- `69_5_7_spe4_vs_spe2_and_release_notes.md`: requested spe2-to-spe4 comparison,
  limited to player-visible Mod changes with concise feat/fix/delate notes.

- `68_network_flash_interactions_and_equipped_binding.md`: spe4 flash
  interaction repair, any-slot Curios equipment, placement auto-binding,
  permission rejection/reset and verification boundaries.

- `43_super_pattern_proxy_output_and_universal_steam_buses.md`: 5.7-spe3
  replaces the external proxy-output Mixin with the existing checked Coremod
  bridge and reuses the main buffer's shared persistent item/fluid output.

- `67_neutron_factory_single_recipe_power.md`: maximum2048 Neutron Control
  Factory batches with one recipe's converted EU/t, native content-only
  parallel checks, synchronized bilingual tooltip and quest formula.

- `66_complexity_and_unused_files.md`: reference-aware cleanup of dead pattern
  validation, passive Mixin plugin, obsolete overlays and no-op build entries;
  remaining complexity hotspots and build-validation boundary.

- `65_core_aligned_gradle_build.md`: Gradle 9.6.1 / LegacyForge 2.0.141
  migration, nine pinned dependencies, SRG release output, shared steam
  overlay, post-package build/libs cleanup, the repaired Java 21 online clean
  build and fixed-client verification. Source libs dependencies remain tracked.

- `64_idea_commit_inspection_fixes.md`: nineteen IDEA errors and sixteen
  project-owned warnings repaired; Java 21 clean-build verification and
  remaining dependency-advisory boundary.

- `63_5_7_spe2_version_comparison.md`: previous deployed5.7-spe1 baseline,
  entry-payload comparison, version bump, final clean build and deployment.

- `62_mineral_and_biochemical_shortcuts.md`: six mineral shortcuts, five
  native-derived biochemical batches, nine item inputs, T2 maintenance
  filtering, preserved source contracts and validation boundaries.

- `61_large_steam_petal_apothecary.md`: supplied 9 x 7 x 7 structure,
  native large-steam petal recipes, early workbench crafting, shared bus limits
  and the Universal Steam Factory's shared steam-oven controller overlay;
  corrected existing Added by GTO HJS provenance coverage.

- `60_basic_ore_processing_plant.md`: EnhancedCore-shaped steam-age ore
  processor, native GTO recipes/timing,2000 maximum parallel, steam-aware
  startup budget, native hatch upgrades and workbench acquisition.

- `59_chemical_distorter_halogen_shortcuts.md`: approved HV bromine/iodine
  shortcuts, exact IO, convenience loss, retained recycling and verification.

- `59_mana_converter.md`: user-confirmed 3x3x3 lossless bidirectional EU/mana
  converter, hatch/transaction contracts, post-manasteel MV acquisition and
  existing provenance-tooltip coverage.

- `../AGENT.md`: public contributor guidance for AI-assisted development,
  documentation, privacy, commit messages and release packaging.
- `../release/USAGE_zh-CN.txt`: public installation instructions included in
  release ZIPs and available to GitHub Actions packaging.
- `../.github/workflows/release.yml`: manual Java 21 clean build, version and
  changelog validation, release ZIP packaging, and GitHub Latest publication.

- `58_ultra_high_amperage_templates.md`: wireless 256A+ terminal-template
  repair, energy/laser slot mapping and build/deployment evidence.

- `54_ftb_quest_prose_and_layout.md`: user-directed horizontal categories,
  original-GTO prose style, tooltip deduplication and subtitle-only simple items.

- `53_ftb_quest_chapter.md`: complete HJS quest coverage, detailed player
  mechanisms, original-data preservation and static validation (no game run).

- `52_chemical_distorter_hv_parallel.md`: late-HV Chemical Distorter acquisition
  and voltage-based parallel implementation; clean-built/deployed, runtime pending.
- `51_acquisition_recipe_proposal.md`: 17 approved acquisition recipes and
  conflict review; implemented, clean-built and deployed, runtime checks pending.
- `50_acquisition_recipe_audit.md`: current 0.5.6 item acquisition coverage,
  missing recipes, initial-fragment gap and pending progression interview.

## License boundary

- `LICENSE`: LGPL-3.0-only text for GTO HJS source code.
- `LICENSE_BOUNDARY.md`: project-level boundary between GTO HJS source,
  original assets, GTOCore, GTOLib, and third-party content.
- `README_EN.md` and `README_ZH.md`: public license and attribution summaries.

> [!WARNING]
> This project contains AI-generated or AI-assisted code, documentation, textures, and quest content. Review and test it before use.

The current source version is `6.0-dev6-for-gtocore-0.6.0-dev33`.
The production JAR is `gtohjs-6.0-dev6-for-gtocore-0.6.0-dev33.jar`.

**Runtime baseline:** Minecraft 1.20.1, Forge 47.4.29, Java 21,
GTOCore and embedded GTOLib 26.11.10.

## Reading order

For the spe4 dedicated-server flash accessory rejection/ejection correction,
read `68_network_flash_interactions_and_equipped_binding.md`. Item eligibility
now uses Curios' equipment event independently of GTO's cached item tags.

For the Automatic Radiation Hatch's native block-predicate replacement repair
and retained shared hatch limits, read `automatic_radiation_hatch.md`.

For unrestricted inputs/controller recipe-type selection on the four processing
machines and the three derived biochemical families with maintenance filtering,
read `49_controller_inputs_and_biochemical_recipes.md`.

The four IV processing multiblocks accept optional Vacuum Interfaces at their
existing X/Q service positions. See the
[dev33 machine list and placement rules](DEV33_ADAPTATION.md#iv-multiblock-vacuum-interfaces).

For the Deep Chemical Distorter structure, dedicated native-derived recipes,
three-tier voltage/coil reductions and animated GTL attribution, read
`47_deep_chemical_distorter.md`.

Start the 5.6 port at `45_dev19_to_056_port_and_architecture.md` for ownership,
adaptive network, infinite energy, tooltip routing and current verification.

For the one-stop platinum recipe migration and the matrix's native
Thread/Accelerate/Overclock Hatches, read `46_platinum_refining_matrix.md`.
Document 45 also records the Plasma Machine Tool's rolling/cluster modes and
the four pattern-order machines' shared Accelerate/Overclock Hatch support.

For the subsequent local source additions, read `native_fusion_parallel.md`,
`automatic_radiation_hatch.md` and `biochemical_machine_markers.md`.
Their build/deployment checks remain pending: on 2026-10-24 the user explicitly
prohibited this agent from building or deploying while another AI works here.

1. `01_single_block_steam_electric.md`: single-block registration and steam/electric branching.
2. `02_low_level_steam_multiblock.md`: low-level steam hatches and vent hatches.
3. `03_advanced_steam_multiblock.md`: large steam, ordinary advanced input hatches, and the universal steam factory.
4. `04_electric_multiblock_basic.md`: ordinary electric multiblock template.
5. `05_electric_multiblock_advanced_hatches.md`: parallel, acceleration, thread, overclock, maintenance, muffler, and laser hatches.
6. `06_machine_modules_and_preview.md`: six representative machine families, module bonuses, and the preview chain.
7. `07_recipe_type_page_registration.md`: new recipe pages and RecipeType registration.
8. `08_recipe_registration.md`: GTO recipes and multi-roll/cluster-mill bulk recipes.
9. `10_hyperdimensional_multiblock_fix49.md`: four hyperdimensional multiblocks, hatch boundaries, coil formula, threading boundary, and Y-axis correction.
10. `11_hyperdimensional_multiblock_fix50.md`: squared coil formula, new smelter/chemical-factory models, dedicated muffler point, mandatory maintenance hatch, and source tooltip.
11. `12_fix51_parallel_pattern_and_ignored_spaces.md`: Chemical Complex exponential formula, unified parallel/thread cap, ignored spaces, and the universal steam factory's `5 x 5 x 5` model.
12. `13_fix52_coil_capacity_configurators.md`: separate parallel/thread ABI limits, dynamic coil clamping, left configurator pages, and product overflow protection.
13. `14_fix53_client_coil_limits_and_mv_steam.md`: client coil-limit correction and universal steam factory support through MV recipes.
14. `15_fix54_hyperdimensional_visual_redesign.md`: structure/material audit of six GTO reference machines, four new hyperdimensional appearances, and a unified generation/validation workflow.
15. `16_fix55_dense_rotor_towers.md`: fix55's three retained towers and the historical chemical-factory rotating-node baseline.
16. `17_fix56_imported_chemical_factory_and_mana_machines.md`: reference-image Chemical Factory 3 interior, Advanced Generator Array, and Advanced Alchemy Cauldron.
17. `18_fix57_sealed_rear_open_signal_array.md`: historical fix57 baseline for the chemical factory's sealed rear, open signal array, and pipe/gearbox design.
18. `19_fix58_imported_three_structures.md`: current user models, coordinate orientation, and exact import validation for the forge, steam furnace, and final chemical factory.
19. `20_fix59_explicit_diamond_hatches.md`: complete chemical factory and diamond hatch overlay, 27 explicit hatch positions, and unchanged ability contract.
20. `21_fix60_recipe_mode_and_duration.md`: two deduplicated chemical-factory recipe modes and the universal steam factory's final one-tick duration lock.
21. `22_fix61_final_hyperdimensional_smelter.md`: final hyperdimensional smelter model, Naquadah-alloy casing, the same 27-position service face as the chemical factory, and five candidate muffler positions.
22. `23_fix62_crafting_and_large_petal_apothecary.md`: three crafting recipes, LV circuit tag, Large Petal Apothecary structure, Botania Petal Apothecary proxy, and no-mana-output contract.
23. `24_fix64_unbounded_custom_parallel_threads.md`: removal of coil-derived limits from the hyperdimensional smelter and chemical factory, fully custom parallel/thread values, and product overflow protection.
24. `25_fix65_me_input_assemblies.md`: ME Input Assembly, ME Stocking Input Assembly, Pattern Buffer texture, direct-inventory semantics, and removal of the old custom lathe feature.
25. `26_fix66_deferred_me_ability_validation.md`: delay ME ability member validation until the load-complete phase after Registrate binding.
26. `27_fix67_me_assembly_recipes.md`: two native GTO assembler recipes for ME assemblies, LV/MV machine-casing crafting recipes, and final-table validation contract.
27. `28_preloaded_ae_component_packs.md`: external storage format, 16M count, full-charge initialization, over-capacity direct write, and server validation contracts for the normal and super AE component packs.
28. `29_pre3_recipe_directory_and_cauldron_constraints.md`: five recipe drafts, two ZPM circuit tags, Advanced Alchemy Cauldron heat-hatch filtering, and tooltip text.
29. `30_per4_universal_steam_factory_crafting.md`: universal steam factory crafting recipe and per4 no-client build acceptance.
30. `31_gtl_fragment_world_collection_research.md`: GTL Fragment World Collector, 254 upstream recipes, exact GTO mappings, unmapped-crystal blockers, and migrated content.
31. `32_per7_custom_parallel_and_steam_arrays.md`: custom parallelism for the Large Fragment World Collector and two steam boiler arrays.
32. `33_development_resource_reindex.md`: path fact baseline after reindexing development resources.
33. `34_me_placement_tool_gto_port.md`: ME Placement Tool's GTO AE2 adaptation and independent-mod separation boundary.
34. `35_alpha_shaped_recipe_id_validation.md`: raw/final ID validation rules for shaped crafting recipes.
35. `36_me_super_pattern_buffer_config.md`: ME Super Pattern Buffer configuration entry point, field names, capacity migration, and shrink warnings.
36. `37_me_super_wildcard_pattern_buffer.md`: slots, configuration, and isolation behavior of the ME Super Wildcard Pattern Buffer.
37. `43_super_pattern_proxy_output_and_universal_steam_buses.md`: late-bound Super Pattern Buffer proxy output forwarding and all-tier Universal Steam Factory item-bus acceptance.
43. `44_hyperdimensional_biochemical_factory.md`: new 43 x 22 x 49 user-authored biochemical factory, independent recipe type, 190 service positions, and native Chemical Complex coil/thread runtime reuse.
37. `38_fix1_dedicated_server_renderer_validation.md`: dedicated-server renderer validation and dual-distribution registration boundary.
38. `39_fixed_parallel_runtime_and_coremod_architecture.md`: real fixed-parallel runtime chain, fillable ignored positions, Coremod/Java responsibility boundary, and documentation-first maintenance rules.
39. `40_configurable_thermal_and_infinite_intake_hatches.md`: two electromagnetic thermal-control forms; MV hull plus user front texture; player-facing `0..3600 K` with a controller-local zero-ambient, two-raw-units-per-K calibration that returns the exact selected K; a `300 K` default, exact zero-energy machine temperature lock, client-localized current-mode and target-temperature labels, and direct primary-UI control; ordinary screwdriver right-click switching between hatch and machine, no Shift conversion, destination-only switch messages, and destructive hatch-content clearing on conversion; the sole centered crafting recipe `gtocore:heater -> gtocore:electromagnetic_thermal_control_hatch`; plus Advanced/Ultimate Infinite Intake Hatch reuse of GTOCore's intake front, input processing, bidirectional external-fluid ability, lower-left standard working toggle, complete grids, and vacuum-cover registration validation.

41. `41_gto_core_kotlin_inventory_and_gtohjs_migration.md`: complete inventory of GTOCore's 59 Kotlin files, the translation/GUI/utility/machine categories they cover, the three ABI-preserving GTOHJS migrations, Kotlin 2.3.20 build wiring, dependency requirements, and verification boundary.
42. `42_method_mode_recipe_sources.md`: shared recipe-source discovery, finite GT and contextual material provider contracts, workbench source contract, native ASM save lifecycle, generated Java-source workflow, and migration inventory.
43. `48_parallel_and_thread_hard_limits.md`: audit of the three independent ceilings bounding GTO 0.5.6-beta parallelism and threads — the `2^53 - 1` API constant imposed by `ContentModifier`'s `double` multiplier, the `256` stock thread hatch ceiling set by the `UV..MAX` tier range, and the `int` interface thread ceiling; which ceiling a GTOHJS controller can move by overriding `getMaxParallel()` and `getThread()`, and why the `parallel * thread` `long` product needs a guard.

Start with 01 for lifecycle rules, then 02/03 for steam controllers, 04/05/06 for electric and modular machines, 07/08 for recipe types and native recipe injection, and 28 for the preloaded AE component-pack storage contract. Read 41 before changing Kotlin sources or the Kotlin build.

## Fixed rules

- Do not modify GTOCore, GTOLib, or EMI sources.
- Use Java 21. After every build, deploy the JAR to the fixed client and wait for the user to launch it.
- Re-audit GTOCore/GTOLib before large behavior changes.
- Prefer the verified registration templates.
- Skip hash comparisons unless requested.
- Stop and wait for the user on network download failure.
- GTOLib is available for read-only ABI audits again.
- Consult these documents first; re-audit upstream sources only for missing coverage, ABI changes, behavioral conflicts, or failed verification.

## Restored Kotlin Baseline

On 2026-08-26, the active source was restored to the verified
`4.0-per1-for-gtocore-0.5.6-beta` artifact state immediately after the
Kotlin tooltip/resource migration. The later compatibility-port experiment,
its registrations, resources, Coremod injections, and active contracts are not
part of this source tree. The restoration intentionally performed no Gradle
build, client deployment, launch, or client shutdown.

## Current source summary

```text
me_input_assembly: EV, 16 item + 16 fluid configurations, IMPORT_ITEMS + IMPORT_FLUIDS + DUAL_INPUT
me_stocking_input_assembly: LuV, network-backed item/fluid consumption, four screwdriver stocking modes
ME renderer: shared gtceu:block/machine/part/me_pattern_buffer overlay; no copied GTO/GTCEu texture
removed: gtocore:custom_lathe, gtocore:large_custom_cutter, and the dedicated casing recipe/condition
universal_steam_factory: REGISTERED, 5 x 5 x 5 patternBuilt=true, cachedPatterns=1
universal steam recipes: 17 modes including Mixer and Centrifuge, MV-and-below only, final duration locked to 1t
electromagnetic thermal control: separate MV hatch and unpowered machine definitions, tiered hull equivalent to gtceu:mv_machine_casing plus only the user's ordinary front overlay (legacy blue emissive front excluded, side thermometers retained), player-facing 0..3600 K with a controller-local zero-ambient, two-raw-units-per-K calibration that returns the exact selected K, a 300 K default and exact temperature lock, client-localized current-mode and target-temperature labels with direct primary-UI temperature control, a heat-output-and-covers sidebar only, normal screwdriver switching between hatch and machine, no Shift conversion, destination-only switch messages, destructive hatch-content clearing on conversion, one centered heater-to-hatch crafting recipe, and the eight-frame front animation
advanced_infinite_intake_hatch: MV fluid-input part, 1,024,000 mB, IO.IN recipe handling with IO.BOTH external tank capability, selected air/oxygen/nitrogen generation, configurable external output, standard lower-left working toggle, and no Shift+screwdriver IO conversion
ultimate_infinite_intake_hatch: IV fluid-input part, 2,147,483,647 mB, IO.IN recipe handling with IO.BOTH external tank capability, selected gas refilled to full every tick
intake front: shared GTOCore infinite_intake_hatch front overlay on Advanced and Ultimate hatches; only the tiered hull changes (MV/IV)
vacuum_cover: passive vacuum tiers 1-3 on ordinary single-block machines and multiblock maintenance hatches
hyperdimensional machines: forge, steam furnace, smelter, imported chemical factory 3
patterns: 15x43x15, 15x43x15, 49x34x39, 49x34x39
forge/steam structures: user-authored tall models; forge uses explicit runtime parallel expansion, steam delegates it to BaseSteamMultiblockMachine
chemical design: user-authored final model with base, pipes, starmetal coils and two frame materials
chemical topology: 14511 positions, 922 coils, zero forbidden rotors, one component
chemical modes: large chemical reactor + polymerization; large chemical proxies ordinary chemical recipes
hyperdimensional_biochemical_factory: 43 x 22 x 49, independent gtceu:hyperdimensional_biochemical_processing recipe type, 190 clean-casing service positions, 432 cupronickel coils, native Chemical Complex CoilCross runtime
advanced generator array: fixed capacity of 16 generators, 2x generation, zero extra port loss, and full credit when the local MAX bank has zero loss and available capacity and throughput
advanced alchemy cauldron: 5x3x5, 14 ignored/fillable interior positions, non-consumable chanced inputs, guaranteed chanced outputs, both heat hatches excluded
pattern topology: one six-neighbor component per machine; smelter and chemical factory each use the same 27-position controller service face
footprint: at most 4 x 4 chunks under arbitrary chunk alignment
smelter: final user-authored model, naquadah-alloy controller casing, 825 coils and five top-crown muffler candidates with exactly one required muffler
crafting recipes: 22 established shaped recipes, including the sole electromagnetic thermal-control `heater -> hatch` recipe; the four retained new final IDs are validated through RecipeManager
recipe-directory imports: large petal apothecary assembler + hyperdimensional chemical factory assembly line + hyperdimensional smelter assembly line; both fixed ZPM circuits use CustomTags.ZPM_CIRCUITS
native assembler recipes: me_input_assembly at 480 EU/t for 300t + me_stocking_input_assembly at 30720 EU/t for 300t
large petal apothecary: 5x3x5 livingrock model, stock mana-garden UI/hatches plus item export buses
petal proxy: all botania:petal_apothecary recipes, reagent preserved, 16 EU/t, 100t, no mana output
petal proxy IDs: raw source namespace/path is passed to recipeBuilder; final type-prefixed ID is derived by RecipeBuilder.getTypeID
parallel/thread: smelter and chemical factory use fully custom left-tab values with no coil-derived limits; only GTOLib type ranges and product-overflow protection remain
thread note: only coil machines use GTOLib CrossRecipe threads; forge/steam remain single-recipe controllers
ignored spaces: Predicates.any(), not registered as monitored pattern positions
```
