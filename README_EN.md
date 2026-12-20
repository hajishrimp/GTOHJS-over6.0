# GTO HJS

GTO HJS is a compatibility extension for the Minecraft 1.20.1 Forge build of
GregTech Odyssey 0.6.0-dev33. It retains the existing machine, recipe,
embedded quest-chapter and resource content while adapting registration and
runtime behavior to the dev33 API.

**GTO 0.6.0-dev33 release line.** See the
[adaptation record](docs/DEV33_ADAPTATION.md)
for the active target, build inputs, and open work. The feature tables below
describe the retained GTOHJS feature set.

The four processing machines accept any input hatch except the Catalyst Pattern
Buffer, with recipe types selected independently on their controllers. The
Hyperdimensional Biochemical Factory derives extraction, reaction and incubation
recipes at half duration with unchanged EU/t and nonconsumable machine markers.
Incubation filtering follows cleaning/sterile/absolute-clean maintenance tiers.
See [the implementation record](docs/49_controller_inputs_and_biochemical_recipes.md)
for the build, deployment and pending runtime verification.

The four IV processing multiblocks accept optional Vacuum Interfaces at their
X/Q service positions. Place a vacuum pump horizontally next to an interface.
[Dev33 vacuum interface support](docs/DEV33_ADAPTATION.md#iv-multiblock-vacuum-interfaces)

> [!WARNING]
> This project contains code, documentation, textures and quest content generated or produced with AI assistance. They may contain errors, security issues, or incompatibilities with upstream APIs and licenses. Review and test them before use, modification, or redistribution; no accuracy, completeness, or fitness is guaranteed.

[中文 README](README_ZH.md) | [Development documentation (English)](docs/README_ZH_EN.md) | [Bilingual changelog](CHANGELOG.md) | [Latest GitHub release](https://github.com/hajishrimp/GTOHJS-over6.0/releases/latest)

The project adds items, blocks, machines, multiblock parts, recipe types and recipes through GTOCore's native registration windows without modifying GTOCore or EMI files.

Build the [Large Solar Power Station](docs/77_solar_power_station.md) at LV.
Craft each Ad Astra panel by placing a solar heat collector pipe casing
above a steel frame. Assemble the controller in an LV assembler. The 216
panels in six rings turn toward the steel tower, then their rods adjust the plate
heights to focus on the two collectors beneath its steel crown. Formation suspends
independent generation on those panels. Disassembly restores their normal
models and generation. Use the controller to switch between power capped at
1 A EV and steam from water. Its 36 base ports accept input, output and
dynamo hatches of any tier.

The All-in-One Water Treatment Plant uses the Space Station controller appearance
and fixed 100-fold batches at the original purification units' voltage tiers
and successful water yield. It uses a maintenance
hatch and supports one parallel hatch and one thread hatch.
[Water Purification Plant recipes and structure](docs/76_water_purification_plant.md)

Eligible GTOHJS recipes follow GTO's custom recipe duration multiplier.
Derived recipes use the source recipe's effective duration to preserve their
intended timing. [Dev33 recipe duration compatibility](docs/DEV33_ADAPTATION.md#custom-gto-recipe-duration)

Source version `6.0-pre1-for-gtocore-0.6.0-dev33` adds the Large Solar Power
Station, the All-in-One Water Treatment Plant and the Liquid Sterilizing Filter
Casing. [Bilingual changelog](CHANGELOG.md#60-pre1-for-gtocore-060-dev33---2026-12-20)

Cross-recipe machines using the native shared parallel getter now limit effective parallelism to keep the parallel-times-thread execution budget within the signed 64-bit range. The addon reuses the native getter and machine factories. [Review repair and verification](docs/72_dev33_review_and_cross_recipe_budget.md)

The Platinum Refining Matrix EMI category now uses the localized `Platinum Refining` title instead of the raw `gtceu.platinum_refining` key.

Every native/HJS ME Pattern Buffer variant, including proxies and catalyst buffers, can replace Pikyonium Machine Casings at the Circuit Assembly Line's b positions or solid-steel casings on the Assembly Line and Advanced Assembly Line. See [the assembly-line replacement record](docs/70_assembly_line_pattern_buffer_casings.md) for the exact variants and verification boundary. Previous flash fixes remain documented in [the flash interaction record](docs/68_network_flash_interactions_and_equipped_binding.md). Existing ported machines, recipes and registry IDs remain as documented in [the port and architecture record](docs/45_dev19_to_056_port_and_architecture.md) and [the release report](docs/74_dev4_release_report.md). The repaired Core-aligned build is recorded in [the build migration record](docs/65_core_aligned_gradle_build.md). Feature-level client checks remain separate from build acceptance. The GTO-compatible ME Placement Tool is a separate Mod and is not a GTOHJS dependency.

## Runtime and development dependencies

| Component | Version or range |
| --- | --- |
| Minecraft | 1.20.1 |
| Forge | 47.4.29 |
| Java | JDK 21 and Java 21 bytecode |
| GTCEu | 26.11.26 |
| GTOCore and GTOLib | 26.11.10 from GTO 0.6.0-dev33 |
| AE2 | 15.2611.17 |
| Configuration | 3.1.1; supplies the in-game mod configuration screen |

The Large Petal Apothecary uses Botania's canonical `botania:fluix_mana_pool` item. The original dev33 pack supplies Botania and the related GTO integrations. [Build inputs and checks](docs/DEV33_ADAPTATION.md#build-and-verification)

## Install and build

After closing the client, place the production GTOHJS JAR in the `mods` directory of the GTO 0.6.0-dev33 instance and remove older GTOHJS JARs. `ME Placement Tool for gto` may be installed separately.

If FTB Quests is installed, the first launch creates
`config/ftbquests/quests/chapters/gto_hjs.snbt` from the chapter embedded in
the JAR when that file is absent. The bundled file is a clean starter template
with no player completion or claim records. GTOHJS does not overwrite an
existing chapter or modify world progress, and it does not install or replace
the 45 upstream GTO chapters. See
[the embedded chapter contract](docs/75_embedded_ftb_quests_chapter.md).

Open this directory as the standalone IDEA Gradle project. Use Java 21, the Gradle 9.8.2 wrapper, and local ignored `libs/dev33` plus `libs/dev33-reference` build inputs. Third-party dependency JARs are not committed or uploaded; see [libs/README.md](libs/README.md).

```powershell
$env:JAVA_HOME = '<JDK 21 path>'
./gradlew clean build remapDev33Production -Pdev33ModsDir=libs/dev33 -Pdev33ReferenceDir=libs/dev33-reference --console=plain
```

The production JAR is written to `build/production-libs/gtohjs-6.0-pre1-for-gtocore-0.6.0-dev33.jar`.

Most of the mod source has moved to Kotlin in this version. [Kotlin migration notes](docs/review_2026-11-21_round3_kotlin.md)

Stop the build and wait for manual dependency handling if a network download fails. Do not package against an unknown or incomplete dependency state.

## Standalone items and blocks

These are all non-machine entries currently registered in the GTOHJS namespace.

| Name | Registry ID | Function |
| --- | --- | --- |
| GTOHJS Recipe Editor | `gtohjs:recipe_editor` | Opens the dev33 recipe editor for a GT recipe machine or a vanilla crafting table. |
| Custom Multiblock Structure Exporter | `gtohjs:multiblock_structure_generator` | Selects a cuboid and exports a GTO multiblock Java draft. |
| Vacuum Cover | `gtohjs:vacuum_cover` | Passively satisfies vacuum tiers 1-3 when installed on a single-block machine or a multiblock maintenance hatch. |
| Normal AE Component Pack | `gtohjs:normal_ae_component_pack` | Preloads 129 normal AE and addon component types. |
| Super AE Component Pack | `gtohjs:super_ae_component_pack` | Preloads 17 super pattern-buffer and assembler component types. |
| Integral Bronze Framework | `gtohjs:integral_bronze_framework` | A standalone structure block and block item with its own model, texture, loot table and crafting recipe. |
| Liquid Sterilizing Filter Casing | `gtohjs:liquid_sterilizing_filter_casing` | A white GTCEu filter casing variant with bright leaf-green slats, available in the Building Blocks creative tab. |

### World fragments

| Name | Registry ID | Name | Registry ID |
| --- | --- | --- | --- |
| Overworld Fragment | `gtohjs:world_fragments_overworld` | Nether Fragment | `gtohjs:world_fragments_nether` |
| End Fragment | `gtohjs:world_fragments_end` | Ancient World Fragment | `gtohjs:world_fragments_reactor` |
| Moon Fragment | `gtohjs:world_fragments_moon` | Mars Fragment | `gtohjs:world_fragments_mars` |
| Venus Fragment | `gtohjs:world_fragments_venus` | Mercury Fragment | `gtohjs:world_fragments_mercury` |
| Ceres Fragment | `gtohjs:world_fragments_ceres` | Io Fragment | `gtohjs:world_fragments_io` |
| Ganymede Fragment | `gtohjs:world_fragments_ganymede` | Pluto Fragment | `gtohjs:world_fragments_pluto` |
| Enceladus Fragment | `gtohjs:world_fragments_enceladus` | Titan Fragment | `gtohjs:world_fragments_titan` |
| Glacio Fragment | `gtohjs:world_fragments_glacio` | Barnarda C Fragment | `gtohjs:world_fragments_barnarda` |

### AE component pack behavior

- Both packs use the appearance of an AE2 256K portable item cell and start with both current and maximum power set to `20,000`.
- Every listed item type is stored at exactly `16,777,216`, bypassing the ordinary interactive 256K insertion capacity.
- Every new pack receives an independent GTO external-storage UUID and cannot be disassembled back into components.
- The Normal pack contains 129 item types. The Super pack contains 17 pattern-buffer and assembler component types.
- Each newly created pack receives its own external-storage UUID. The replacement neither migrates nor mutates instances of the removed three item IDs.
- New `gtohjs:*` items use the shared colored "Added by GTO HJS" attribution line. Injected `gtocore` machine items join the same behavior through a controlled list.

## All machines and multiblock parts

These 22 existing definitions retain their `gtocore` IDs. The GTL-derived additions are listed after the table.

| Name | Registry ID | Core behavior |
| --- | --- | --- |
| Fragment World Collection Machine | `gtocore:ulv_fragment_world_collection_machine` | ULV single-block collector that runs Fragment World Collection recipes with tiered overclocking. |
| Large Fragment World Collection Machine | `gtocore:large_fragment_world_collection_machine` | Item I/O only; uses 256x energy and 0.25x duration, with left-tab parallelism from `1..9,007,199,254,740,991`. |
| Universal Steam Factory | `gtocore:universal_steam_factory` | Steam-powered 17-mode factory accepting MV-and-below recipes and locking final duration to 1t. |
| One-Stop Rare Earth Processing Plant | `gtocore:one_stop_rare_earth_processing_plant` | Runs its dedicated recipe type with 6 item/9 fluid inputs, 18 item/3 fluid outputs, parallel and acceleration support, and required maintenance. |
| Hyperdimensional Forge | `gtocore:hyperdimensional_forge` | Requires no energy, runs only primitive blast-furnace recipes, uses fixed 524,288 parallelism and forces 1t. |
| Hyperdimensional Steam Furnace | `gtocore:hyperdimensional_steam_furnace` | Steam-powered furnace recipes with fixed 524,288 parallelism and 1t duration; no steam vent hatch is required. |
| Hyperdimensional Smelter | `gtocore:hyperdimensional_smelter` | Runs electric blast-furnace or alloy-smelter recipes after meeting recipe temperature; parallelism and threads are independently configurable and recipes are forced to 1t. |
| Hyperdimensional Chemical Factory | `gtocore:hyperdimensional_chemical_factory` | Runs large chemical-reactor or polymerization recipes, needs no external heat source, uses vacuum tier 4, exposes custom parallelism/threads and forces 1t. |
| Advanced Generator Array | `gtocore:advanced_generator_array` | Holds up to 16 supported generators, including steam turbine, combustion/gas/semi-fluid, rocket-engine and naquadah-reactor families. Generation is fixed at 2×. Its extra wireless charge is zero and the native grid still applies its standard losses. |
| Steam Array | `gtocore:steam_array` | Holds up to 16 LP solid or liquid boilers, has no warmup and produces 1.5x nominal steam. |
| Advanced Steam Array | `gtocore:advanced_steam_array` | Holds up to 64 LP/HP solid, liquid or solar boilers; solar mode requires valid sunlight and steam output remains 1.5x. |
| Advanced Alchemy Cauldron | `gtocore:advanced_alchemy_cauldron` | Chanced inputs are present but not consumed, and chanced outputs always succeed; maintenance is required, thermal hatches are forbidden, and it cannot be used for bathing. |
| Large Petal Apothecary | `gtocore:large_petal_apothecary` | Supports Mana Garden, Mana Garden Fuel and Large Petal Apothecary modes and proxies Botania petal-apothecary recipes. |
| ME Input Assembly | `gtocore:me_input_assembly` | Combines an ME item input bus and fluid input hatch with 16 item and 16 fluid configuration slots. |
| ME Stocking Input Assembly | `gtocore:me_stocking_input_assembly` | Stocks items and fluids from ME; a screwdriver cycles disabled, both, item-only and fluid-only modes. |
| ME Super Pattern Buffer | `gtocore:me_super_pattern_buffer` | Defaults to `9x6x6=324` slots, configures up to `18x10x10=1800`, and supports bidirectional I/O with per-slot isolation. |
| ME Super Pattern Buffer Proxy | `gtocore:me_super_pattern_buffer_proxy` | Proxies the Super Pattern Buffer's pattern slots and bidirectional I/O; output forwarding is enabled only when correctly bound to the custom super buffer. |
| ME Super Wildcard Pattern Buffer | `gtocore:me_super_wildcard_pattern_buffer` | Defaults to one `3x3` page, configures up to `8x8`, retains wildcard search/blacklisting and routes execution to the exact source slot. |
| Electromagnetic Thermal Control Hatch (part form) | `gtocore:electromagnetic_thermal_control_hatch` | MV multiblock heat part configurable from `0..3600 K`; a normal screwdriver right-click changes it into the standalone machine form. |
| Electromagnetic Thermal Control Hatch (machine form) | `gtocore:electromagnetic_thermal_control_machine` | MV standalone zero-energy heat source, defaulting to `300 K`, with primary-UI target-temperature control and a configurable heat-output side; a normal screwdriver right-click changes it back into the part form. |
| Advanced Infinite Intake Hatch | `gtocore:advanced_infinite_intake_hatch` | MV tiered hull plus the GTOCore intake front; `IO.IN` recipe handling with bidirectional external fluid capability, `1,024,000 mB` capacity, selectable air/oxygen/gaseous nitrogen and configurable output. |
| Ultimate Infinite Intake Hatch | `gtocore:ultimate_infinite_intake_hatch` | IV tiered hull plus the same GTOCore intake front; `IO.IN` recipe handling with bidirectional external fluid capability, `2,147,483,647 mB` capacity and per-tick refill of the selected gas. |

### GTL-derived additions

The seven new multiblocks are `gtocore:neutron_control_factory`,
`gtocore:platinum_refining_matrix`, `gtocore:dragon_field_proliferation_core`,
`gtocore:plasma_machine_tool`, `gtocore:hadron_catalytic_refinery`,
`gtocore:quantum_mass_spectrum_array` and
`gtocore:superconducting_fusion_assembler`. Their dedicated recipe types are
`gtceu:platinum_refining` and `gtceu:exotic_proliferation`.
The fusion assembler also supports native laser welding and unpacking; the
plasma tool supports native loom recipes, and the quantum array supports
native laminator recipes. The unsupported Lightning Processor mode was removed.

The four adaptive input/output and laser hatches and one terminal use their
established `gtocore:adaptive_net_*` IDs. The tower accepts an adaptive terminal
on a steel casing position and the Infinite Wireless Energy Tower Storage Unit
at a native unit position. Adaptive transfers use the dev33 energy grid for
the selected tower's owner and level. Frequency, template, voltage, amperage,
buffer and transfer rate still govern each hatch.
The data stick is `gtocore:net_data_stick`; the unit is
`gtohjs:infinite_wireless_energy_storage_unit`. Use `/gtohjs netmap` and
`/gtohjs dumptemplates` for network and template information.

For zero-loss advanced generator array output, use a formed tower owned by
the same team in the same dimension. A local MAX bank with zero-loss storage,
such as the Infinite Wireless Energy Tower Storage Unit, can receive the
full output while capacity and throughput are available. [Dev33 wireless accounting](docs/DEV33_ADAPTATION.md#remaining-056-behavior)

### Modes and multiblock behavior

- The Universal Steam Factory has 17 modes: Bender, Rolling, Wiremill, Loom, Fluid Solidification, Lathe, Extractor, Packer, Unpacker, Extruder, Forming Press, Cluster Mill, Forge Hammer, Chemical Bath, Circuit Assembler, Mixer and Centrifuge. Its mode page shows at most five rows and supports scrolling.
- Electromagnetic thermal control uses two definitions because workable single-block machines and multiblock parts have incompatible inheritance contracts. A normal screwdriver right-click switches hatch and machine forms; Shift+screwdriver does not convert either form. Hatch-to-machine conversion interrupts attached recipes and deliberately destroys hatch items and fluids.
- The machine form consumes no fuel or electricity and has no alternate supply mode. Both forms share the same primary UI with a translated target-temperature label and a `0..3600 K` input; no current-mode row is added. The machine defaults to `300 K`, and its temperature lock restores the selected condition every server tick. The sidebar provides only heat-output direction and covers.
- Player input, persisted settings and form transfers use K. The controller-local `HeatHandler` calibration fixes its ambient term to `0 K` and retains a `2.0` heat capacity, so `0 K`, `300 K`, `1800 K`, and `3600 K` write raw values `0`, `600`, `3600`, and `7200` respectively and return the same actual temperatures in K.
- Normal screwdriver switching reports only the destination form in its action-bar message. Hatch-to-machine conversion still interrupts attached recipes and clears hatch items and fluids.
- Both definitions reuse the verified white temperature line, `Set the temperature in Kelvin from the UI. Use a screwdriver right-click to switch forms.` The yellow form lines remain unchanged: the part shows `-> Hatch Mode` and the standalone form shows `-> Machine Mode`.
- Both forms share the user-supplied eight-frame ordinary front overlay and its `.mcmeta` animation definition. The renderer explicitly ignores the co-located legacy `overlay_front_emissive.png`, so the front no longer gains a blue layer while both side thermometers remain visible. The sole thermal crafting recipe is centered `gtocore:heater -> gtocore:electromagnetic_thermal_control_hatch`; machine form selection requires a screwdriver after placement.
- The Advanced Intake generates one second of the selected gas every 20 ticks and requires its old gas to be drained before switching. The Ultimate Intake refills to `2,147,483,647 mB` every tick; changing its filter drains the old gas and immediately fills the new gas when its front is clear. Recipe handling remains `IO.IN`, while the external fluid capability is `IO.BOTH`, so the tank can export without becoming a recipe-output hatch; Shift+screwdriver cannot convert either hatch into a normal export hatch.
- The start/stop control is the standard lower-left button in the left configurator panel; the filter page contains only air, oxygen and gaseous-nitrogen choices. Generation stops while obstructed or disabled.
- Both hatches directly reuse the GTOCore `infinite_intake_hatch` front model/overlay with complete upper and lower intake grilles; only the MV/IV tiered hull changes.
- The standalone `gtohjs:vacuum_cover` cover can be installed directly on an ordinary single-block machine or on a multiblock maintenance hatch. It satisfies vacuum requirements from tier 1 through tier 3, never tier 4, and does not attach to other multiblock controllers or parts. Attaching or removing it refreshes the relevant recipe logic.
- The Hyperdimensional Smelter exposes Electric Blast Furnace and Alloy Smelter modes. The Hyperdimensional Chemical Factory exposes only Large Chemical Reactor and Polymerization; the redundant normal Chemical Reactor mode was removed.
- Smelter and Chemical Factory parallelism is capped at `9,007,199,254,740,991`, while threads are capped at `2,147,483,647`. Both are set independently with `long` product-overflow protection and are not limited by a coil-capacity formula.
- The Smelter accepts up to two energy or laser inputs and requires one maintenance and one muffler hatch. The Chemical Factory accepts up to two energy or laser inputs, up to two catalyst hatches and exactly one maintenance hatch.
- Hyperdimensional machines forbid parallel, acceleration, thread and overclock hatches. Air/space coordinates use ignored predicates, so ordinary blocks placed there do not retrigger structure validation.
- Both Steam Arrays accept only input/output hatch families and have no warmup or cooldown. The Advanced Array separately validates that a solar boiler's collector position can see the sun.
- Botania proxy recipes in the Large Petal Apothecary use `16 EU/t` for `100t` and neither consume nor output mana.

## ME pattern and output behavior

- The ME Input Assembly and ME Stocking Input Assembly provide item, fluid and dual-input abilities. The stocking assembly extracts recipe inputs directly from its connected ME network.
- All three super pattern parts provide item/fluid input, item/fluid output, dual-input and dual-output abilities simultaneously.
- Products enter ME using complete AE keys and `long` quantities. Blocked or offline output persists and retries every 20 ticks.
- Every pattern slot can access only its own private circuit, item and fluid catalysts plus machine-level shared catalysts. It cannot read another pattern slot's private catalysts.
- The Super Wildcard buffer maps generated patterns back to one source slot by identity and equivalent-detail lookup. Ambiguous or unknown origins are rejected instead of falling back to slot zero.
- The Super Pattern Buffer and Super Wildcard Pattern Buffer mode selectors show up to five rows with scrolling. Their machine types are read dynamically from the connected controller rather than from a fixed list.

## In-game configuration

Open the screen through Mods -> GTO HJS -> Config. Changes take effect after restarting the game.

| Option | Default | Range |
| --- | --- | --- |
| ME Super Pattern Buffer: patterns per row | 9 | 1-18 |
| ME Super Pattern Buffer: rows per page | 6 | 1-10 |
| ME Super Pattern Buffer: maximum pages | 6 | 1-10 |
| ME Super Wildcard Pattern Buffer: patterns per row | 3 | 3-8 |
| ME Super Wildcard Pattern Buffer: rows per page | 3 | 3-8; always one page |

Expansion preserves all patterns and per-slot settings in linear slot order. Shrinking keeps only the range that fits and deletes overflow slots. Only the ME Super Pattern Buffer dynamically widens its UI to fit extra columns; native GTO buffers and the Super Wildcard buffer retain native width.

## Development tools

### GTOHJS Recipe Editor

- Right-click a GT recipe machine or a vanilla crafting table to open the native dev33 editor.
- Select **Export Java** to save a machine or vanilla crafting recipe provider under `<game directory>/gtohjs/recipe`. The native log and machine-recipe binary export remain available.

### Custom Multiblock Structure Exporter

- Supports steam/electric machine types, two-point selection and controller, input, output, maintenance, parallel and acceleration substitute blocks.
- Electric mode allows an energy-hatch limit of `1..64`, input/output limits of `-1..64`, and maintenance/parallel/acceleration switches. Steam mode forcibly disables maintenance, parallel and acceleration.
- Each axis is limited to 32 blocks and total volume to 32,768. Air exports as spaces with ignored predicates, allowing arbitrary blocks in unused structure coordinates.
- The Java draft uses dev33's `Piece`, `Symbols`, and `Structure` APIs. Structures export back-aisle first and top-to-bottom per layer into `<game directory>\gtohjs\structures`.
- Preview support is completely removed in the current version; this tool only scans and generates Java drafts.

## New recipe types

| Recipe type | I/O limits | Purpose |
| --- | --- | --- |
| `gtceu:one_stop_rare_earth_processing` | Items 6 in/18 out; fluids 9 in/3 out | One-stop rare-earth processing. |
| `gtceu:large_petal_apothecary` | Items 17 in/1 out; no fluids | Botania petal-apothecary proxy. |
| `gtceu:fragment_world_collection` | Items 3 in/12 out; fluids 1 in/1 out | World fragments, ores, fluids and special-resource collection. |
| `gtceu:advanced_alchemy_cycles` | Items 13 in/1 out, fluids 7 in/3 out | Gaia Spirit stabilization and combined Heroic fluids in the Advanced Alchemy Cauldron. |

## Recipe content

The inventory below covers 770 registered or proxied recipes. [Recipe changes](CHANGELOG.md)

| Category | Count | Content |
| --- | ---: | --- |
| Fragment World Collection | 254 | 15 world-fragment conversions, 101 ore recipes, 130 fluid recipes, seven special-resource recipes and one Damascus steel dust recipe. |
| Bulk Cluster Mill | 408 | Registers `64 ingots -> 64 dust` in the multi-roll/cluster mill for every currently loaded material with ingot and dust forms, at `16 EU/t` for `max(1, material mass/2)`; no HJS bulk recipe remains in the forge hammer. |
| Botania Petal Apothecary proxy | 71 | Converts to Large Petal Apothecary recipes at `16 EU/t`, `100t`, with no mana I/O. |
| Shaped crafting | 22 | Final IDs use `gtohjs:shaped/<path>`. |
| Chemical Reactor platinum-group sludge | 4 | Tetrahedrite, chalcocite, bornite and cooperite processing. |
| Platinum-group sludge electrolysis | 1 | 36 sludge dust produces 4 platinum, 4 palladium, 4 ruthenium, 4 iridium, 2 osmium and 3 rhodium at `2048 EU/t` for `1000t`. |
| One-stop rare-earth processing | 3 | Monazite, bastnasite and rare-earth oxide separation recipes at `1920 EU/t`. |
| ME input assembly crafting | 2 | Normal assembly at `480 EU/t, 300t`; stocking assembly at `30720 EU/t, 300t`. |
| Imported machine crafting | 3 | Large Petal Apothecary assembler recipe plus assembly-line recipes for the Hyperdimensional Chemical Factory and Smelter; the latter two use a ZPM circuit tag. |
| Advanced Alchemy Cycles | 2 | Four Gaia Spirits per batch or 2,000 mB each of the three Hero fluids. [Cycle details](docs/DEV33_ADAPTATION.md#advanced-alchemy-cauldron-cycles) |

The Fragment World Collection set omits three probabilistic crystal outputs unavailable in GTO and maps the missing pure-titanium drill head to `gtocore:titanium_ti64_drill_head`. The large collector has no fluid hatch positions, so fluid collection recipes run in the single-block collector.

The 22 shaped recipes produce: Integral Bronze Framework, One-Stop Rare Earth Processing Plant, Universal Steam Factory, Advanced Alchemy Cauldron, Advanced Generator Array, Steam Array, Advanced Steam Array, Fluix Mana Pool, LV Machine Hull, MV Machine Hull, Hyperdimensional Forge, Hyperdimensional Steam Furnace, the Fragment World Collection compatibility entry, Large Fragment World Collection Machine, ULV Fragment World Collection Machine, ME Super Pattern Buffer, its Proxy, the ME Super Wildcard Pattern Buffer, the centered `gtocore:heater -> gtocore:electromagnetic_thermal_control_hatch` recipe, Advanced Infinite Intake Hatch, Ultimate Infinite Intake Hatch and Vacuum Cover. The retained final IDs are `gtohjs:shaped/electromagnetic_thermal_control_hatch`, `gtohjs:shaped/advanced_infinite_intake_hatch`, `gtohjs:shaped/ultimate_infinite_intake_hatch` and `gtohjs:shaped/vacuum_cover`.

## Compatibility and documentation scope

- Machine and recipe registration follows GTO's native lifecycle and validates registry identity, recipes, structures and abilities after loading.
- Pattern grids, dynamic UI width, scrolling mode selectors, proxy output and isolation fixes are limited to their matching GTOHJS machines and do not alter native GTO pattern buffers.
- The Large Petal Apothecary synchronizes its 71 runtime proxy recipes into GTO's client recipe cache for display. No EMI source file is modified.
- The current clean source bundle includes all development documents under `docs`, the registration template, project rules and index. Whether a public Git mirror contains internal development documents is decided separately during publishing.
- The current source does not contain the removed Custom Lathe, Large Custom Cutter, Ultimate Terminal or exporter preview. Historical translation keys do not register items.

## License Boundary and Third-Party Notices

GTO HJS source code is licensed under `LGPL-3.0-only`. Original GTO HJS
textures, artwork and quest content are licensed under `CC-BY-NC-SA-4.0`.
GTOCore and GTOLib are external dependencies and are not relicensed by this
project. The inspected GTOLib artifact identifies itself as `All Right
Reserved`; this project does not grant permission to redistribute or modify
GTOLib source.

See [LICENSE](LICENSE) for the complete program license. The notices below
record the provenance of original assets and third-party content; those files
remain governed by their respective upstream terms.

### Asset and quest content license

SPDX identifier: `CC-BY-NC-SA-4.0`

Except for the third-party content listed in `the third-party notices section below`, original textures, artwork, and quest content owned by GTOHJS contributors are licensed under [Creative Commons Attribution-NonCommercial-ShareAlike 4.0 International (CC BY-NC-SA 4.0)](https://creativecommons.org/licenses/by-nc-sa/4.0/).

You may share and adapt this content subject to attribution, non-commercial use, and ShareAlike requirements. Attribution should name `GTO HJS contributors` and link to the project source page from which the content was obtained. The [CC BY-NC-SA 4.0 Legal Code](https://creativecommons.org/licenses/by-nc-sa/4.0/legalcode) controls if this summary differs from the license.

This license does not apply to Java, JavaScript, JSON, Gradle scripts, or other program source code; program source code is licensed under `LGPL-3.0-only` in the root `LICENSE` file. It also does not relicense third-party content. See `the third-party notices section below` for third-party asset provenance and applicable upstream terms.

### Third-party asset notices

Original GTOHJS textures and quest content are licensed under `CC-BY-NC-SA-4.0` as described in `the license section above`. GTOHJS also includes assets copied or adapted from other mods. Those files are excluded from the GTOHJS content license and remain governed by their upstream terms. This notice records their provenance; it does not replace or expand the upstream license terms.

#### ExtendedAE recipe editor icon

- GTOHJS asset: `assets/gtohjs/textures/item/recipe_editor.png`
- Upstream asset: `assets/expatternprovider/textures/item/pattern_modifier.png`
- Upstream project: [ExtendedAE](https://github.com/GlodBlock/ExtendedAE), version 1.4.17
- Relationship: byte-for-byte copy. GTOCore 0.5.6-beta also points its recipe editor item model at this upstream asset.
- License record: the inspected ExtendedAE Forge artifact declares `LGPL-3.0` in `META-INF/mods.toml`.

#### GTOCore integral bronze framework

- GTOHJS asset: `assets/gtohjs/textures/block/casings/integral_bronze_framework.png`
- Upstream asset: `assets/gtocore/textures/block/casings/integral_framework/ulv.png`
- Upstream project: [GTOCore](https://github.com/GregTech-Odyssey/GTOCore), version 0.5.6-beta
- Relationship: recolored/adapted texture for the GTOHJS integral bronze framework.
- License record: the inspected GTOCore source repository includes the GNU Lesser General Public License version 3 text in its `LICENSE` file.

#### GTOCore and GTCEu configurable hatch and cover overlays

- GTOHJS assets: the ordinary front animation under `assets/gtohjs/textures/block/machines/electromagnetic_thermal_control_hatch/` and `assets/gtohjs/textures/block/cover/vacuum_cover.png`. Intake hatches reference Core's overlay directly; obsolete custom intake and thermal emissive textures were removed. Earlier composites used GTCEu parallel/magnet and Core accelerate/intake elements; that provenance is retained below for historical attribution.
- Upstream assets: GTCEu IV parallel hatch, HV item magnet and advanced item detector cover textures; GTOCore MV accelerate hatch, infinite-intake hatch and high-pressure steam vacuum-pump textures.
- Upstream projects: [GregTech CEu Modern](https://github.com/GregTechCEu/GregTech-Modern) and [GTOCore](https://github.com/GregTech-Odyssey/GTOCore), GTO 0.5.6-beta dependency set.
- Relationship: deterministic cropped and recolored composite overlays. The electromagnetic hatch retains the IV parallel-hatch center and HV magnet upper half, with the MV accelerate-hatch blue animation used as the emissive magnetic field. The intake hatch retains the infinite-intake louver pattern in its upper half. The Vacuum Cover combines the detector-cover base with the vacuum-pump side glass, then adds a blue border and `#` mark.
- License record: the inspected GTOCore source repository includes the GNU Lesser General Public License version 3 text in its `LICENSE` file. GTCEu assets remain governed by their upstream project license.

#### GTLCore world fragments and collector overlays

- GTOHJS assets: `assets/gtohjs/textures/item/world_fragments_*.png` and `assets/gtohjs/textures/block/machines/fragment_world_collection_machine/*`
- Upstream assets: the corresponding `assets/gtlcore/textures/item/world_fragments_*` and `assets/gtceu/textures/block/machines/fragment_world_collection_machine/*` files
- Upstream project: [GTLCore](https://github.com/nutant233/GTLCore), version `1.2.2.9-fix4`, distributed with GregTech Leisure 1.4.5.1
- Relationship: texture copies. The GTOHJS item model JSON files only change the texture namespace from `gtlcore` to `gtohjs`.
- License record: the inspected GTLCore artifact declares `LGPLv3.0` in `META-INF/mods.toml`.

Copyright remains with the respective upstream contributors.
