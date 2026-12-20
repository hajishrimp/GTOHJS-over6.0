# GTOHJS dev33 adaptation

## Large Solar Power Station

The [station](77_solar_power_station.md) uses the existing packed patterns,
GT acquisition registration and shaped crafting source. Dev33's layout
resolves the first `PredicateDirections` in a cell for previews and automatic
placement. The station supplies horizontal states through `StructureBlocks.face`
while allowing manual placements to match by block. Registering Ad Astra's
panel entity with `Structure.addWhitelistBlockEntity` preserves its ticker.
The bound panel's generation hook forwards the native amount exactly once.
Both animated and settled models use the same base, rod and plate matrices.

## Liquid Sterilizing Filter Casing

`gtohjs:liquid_sterilizing_filter_casing` is a standalone block and block item
in the Building Blocks creative tab. It drops itself when mined with an iron
pickaxe or better. Its block and inventory models share the edited GTCEu
`filter_casing` texture. The base and connected variants replace only the
two dark slat colors with `#79D43A` and `#9AE955`. All housing and bevel
pixels retain their upstream colors. The standard Gradle texture decoder
packages both PNGs, and the base sprite metadata links the LDLib connected
sprite. The GTCEu-derived textures remain subject to upstream terms.
The EV assembler produces eight per batch. The casing is used in the
[Water Purification Plant](76_water_purification_plant.md).

## Asynchronous client recipe initialization

The startup repair is identified as `6.0-dev6_fix2-for-gtocore-0.6.0-dev33`.

Dev33 can run `Data.commonInit()` on a client worker while Forge dispatches
`FMLLoadCompleteEvent`. Recipe checks run on the same thread as registration,
immediately after the native `RecipeBuilder.finish()` call. The existing
CoreMod hook verifies the GT recipe tables, material recipes and shaped
recipe registration state. The Forge event checks machine, block and item
registration. The server-start check still verifies shaped recipes in the
live recipe manager.

The Java 21 online clean build and production remap passed. An offline probe
applied the packaged CoreMod to the pinned dev33 `Data.commonInit()` method,
checked the three calls after native finish and verified both Forge listener
entry points in the production JAR. Startup in the reported client is pending.

## Advanced Alchemy Cauldron cycles

Select Advanced Alchemy Cycles (`gtceu:advanced_alchemy_cycles`) on the
existing `gtocore:advanced_alchemy_cauldron` controller. Its original mode
remains the default. The new mode provides 13 item and seven fluid input slots,
with one item and three fluid output slots, using the existing hatches.

| Recipe ID | Per batch | Base timing |
| --- | --- | --- |
| `gtohjs:advanced_alchemy_cycles/gaia_spirit_batch` | Four Gaia Cores, four Manipulation Essence, 16 Mana Powder, 16 Pixie Dust and 32,000 mB Gaia Soul Solvent produce four Gaia Spirits. Provide one Gaia Pylon, one Block of Gaia and four existing Gaia Spirits as reusable catalysts. | 800 ticks at 100 mana/t |
| `gtohjs:advanced_alchemy_cycles/heroic_fluids_batch` | Three Hero's Souls, the original essences and gems, 6,000 mB Well of Wisdom water, 500 mB Flowing Ciphers and five 100 mB liquid element inputs produce 2,000 mB of each of the three Hero fluids. The three original gems serve as reusable catalysts. | 200 ticks at 96 mana/t |

The Gaia batch uses the material totals from four unstable-spirit recipes and
the 80,000 mana cost of four industrial Mana Infuser operations. Providing
four existing Gaia Spirits preserves the original cycle's starter requirement.
The Hero batch uses the combined materials and 19,200 mana cost of the three
original fluid recipes, including the Apotheosis essences tied to the
Primordial Reconstructor. Use the original mode for standalone fluid batches
and Hero Medal assembly, which takes 1,000 mB of each fluid per medal.

The late recipe catalog reads the native definitions and uses their ingredient
filters, including gem NBT and essence tags. Repeated consumables such as
Hero's Souls and Well of Wisdom water are combined. The catalog validates the
registered definitions and applies the native duration setting to the authored
base times. The existing controller, structure and hatch rules apply to both
modes.

## AE Component Packs

The normal pack uses the dev33 ME Interface (II) block and cable part in
place of the two discontinued ExtendedAE Oversize Interface IDs. The super
pack preloads the dev33 Virtual Ingredient Provider. The
[component-pack development note](28_preloaded_ae_component_packs.md#dev33-me-interface-ii-compatibility)
records the registry IDs, full-pack validation, and retry behavior.

## Custom GTO recipe duration

GTOHJS `6.0-dev6-for-gtocore-0.6.0-dev33` includes this fix.

GTOCore dev33 applies `recipes.duration_multiplier` during
`RecipeBuilder.save()`. The Mana Converter acquisition recipe is authored
at 400 ticks. A custom multiplier can change the saved value and caused the
old acquisition check to abort the native registration pass.

Addon providers still configure their original base durations. Their saved
definition checks use the active GTO multiplier and the native integer
rounding and one-tick minimum for eligible recipes. Registration still checks
the recipe IDs, types, EU/t, ingredients and final registry entries.

Deferred recipes copy durations from native definitions that have already
been saved. Chemical Distorter copies and exclusive biochemical batches
keep their source duration. The other biochemical copies use half of the
saved source time, with a one-tick minimum. The existing CoreMod keeps
`RecipeBuilder.save()` inside `Data.commonInit()` and scopes the native
duration opt-out to each of those saves. It restores the recipe type's
setting after both a successful save and an exception. Standalone Chemical
Distorter shortcuts still use the global multiplier through the normal save.

The Java 21 online clean build and production remap passed. An offline test
of the compiled helper covered default, reduced, fractional, minimum and
maximum rule values and rejected incorrect saved durations. The packaged
CoreMod transformed the original dev33 `Data.commonInit()` bytecode and
passed operand-stack analysis and checks for both restore paths. Startup
with the affected player's configuration remains pending.

## Dev4 biochemical recipe input validation

Derived biochemical recipes validate the native input prefix using
`ContentList.range(0, inputCount)`. The final nonconsumable marker is checked
separately. This repairs the recipe-registration crash caused by selecting
the final entry with `trimLast(1)`. See the
[repair and verification record](73_dev33_biochemical_input_validation.md).

## Dev4 cross-recipe parallel budget

The addon adds a parallel getter override to the pinned native cross-recipe
multiblock base through its Mixin configuration. It reads the original native
parallel selection and caps the effective value at `Long.MAX_VALUE / max(1, threads)`.
The existing custom coil getter already applies this formula. Machines that
inherit the native shared getter receive the same execution-budget protection.

The Java 21 online clean build and production remap passed on 2026-12-11.
The new verification task checks the exact Core input and Mixin contract,
verifies the compiled method with ASM, and executes 11 JVM boundary cases.
The production archive passed CRC, metadata and Mixin instruction checks.
Game launch and recipe execution acceptance remain pending. The six review
findings and their addon applicability are recorded in the
[review repair note](72_dev33_review_and_cross_recipe_budget.md).

## Dev4 recipe registry correction

The Botania item used by the addon is `botania:fluix_mana_pool`. The old
AppBot compatibility alias is not present in the strict dev33 item registry
lookup. Both the Large Petal Apothecary assembler recipe
and the retained `gtohjs:fluix_mana_pool` crafting recipe now resolve the
canonical Botania item. The crafting recipe remains five Fluix blocks plus an
AE2 interface. The assembler output remains `gtocore:large_petal_apothecary`.
The existing Botania `fabulous_pool` crafting route remains available. The
quest task references the canonical item without changing its task ID,
dependencies or reward.

The seven remaining ordinary client/render and cover business classes use
Kotlin under their existing package and source paths. The Forge static event
entry points retain `@JvmStatic`. The Java 21 production build passed, and
`javap -s -p` confirmed the event entry points, renderer constructors and
methods, static `CASING` field, and public vacuum-cover signatures.

The repository root is now the dev33 Gradle project; the former nested
`GTOHJS-dev33` directory was removed. The root wrapper was run through the
IDEA terminal with Java 21. The ignored project-local `local.properties` can
set `dev33ModsDir` and `dev33ReferenceDir`. The mods directory defaults to
`libs/dev33` after Gradle, environment and local property overrides. The
compile-reference directory defaults to `libs/dev33-reference` after Gradle
and local property overrides. Both IDEA's Gradle import and command-line
Gradle resolve the same local reference by default. Configuration reports
the exact path of a missing dependency. When reopening a migrated checkout,
link the repository root as its Gradle project.

The isolated port starts from the old GTOHJS `6.0-refactor` commit `291fec1`.
The production contract is GTOCore and embedded GTOLib `26.11.10`, build
`ci-44079057929.1-1bd24fd111`, in the original dev33 pack.

Set `dev33ModsDir` in ignored `local.properties`, `GTOHJS_DEV33_MODS`, or
`-Pdev33ModsDir` to the original dev33 mod directory. The build takes
exact-version dependency JARs from that directory,
using the Forge 47.4.29 pack target, Java 21, and the Gradle 9.8.2 wrapper
from the dev33 Core snapshot. The historical `libs` content
remains in the worktree for provenance. The dev33 dependency group uses the
new directory exclusively. `-Pdev33ReferenceDir` may point to a reviewed
compile-reference directory. A reference never substitutes for the
original JARs in the production-link audit.

FastRecipeSearch ships `RecipeSearch-26.8.4.jar` as a nested runtime
library. The build uses that exact entry for compilation. The stocking
assembly and wildcard search now import its `com.gto.recipesearch.IntLongMap`.
Wildcard recipe input merging uses the native `addTo` API. It keeps the
old additive behavior and converts AE keys through the selected dev33
recipe type. The fixed input map follows `GTRecipeType.searchGeneration()`
so a recipe reload invalidates cached ingredient IDs.

Mana Converter uses the native `Piece`, `Symbols`, and `Structure` builder.
The old default axis order is `LEFT, UP, FRONT`, verified against the old
factory method. The three aisles, controller, air, mana glass, casing minimum,
and four hatch abilities carry over into the new structure declaration.

## Kotlin architecture

Use the same source layout as GTOHJS on GTO 0.5.6. Gradle compiles Kotlin
from `src/main/kotlin` and `src/main/java`. Kotlin registrars and feature
implementations keep their original packages and static JVM entry points.
The Java Forge entry point, registry holders, recipe source contracts, and
Mixin classes keep their existing boundaries. Java compilation sees the
Kotlin outputs. Dev33 uses Java 21 and the dev33 pack dependency versions.

## Native recipe tooling

The electric and steam Large Petal Apothecaries share the native Core
`RecipeType` registered at `gtceu:large_petal_apothecary`. Core initializes
recipe filters by casting every registered GT recipe type to that final
class. The addon hooks GTM's proxy conversion for this recipe type and the
Botania petal proxy. Conversion keeps the reagent, recipe IDs, 16 EU/t,
and 100-tick duration. Recipe synchronization rebuilds the client displays
from the synced recipes.

At Forge load completion, the Adaptive Grid Terminal field contract expects
the dev33 `StackInventory`. The field remains private and final, and the
save key and existing inventory decoder continue to handle its saved slots.
The dev3 production checks ran the field validator against all eleven
compiled machine field sets and verified the proxy transform against the
pinned GTM bytecode.

### Dev3 Super Pattern Buffer startup repair

GTM 26.11.26 snapshots each `PartAbility` on first use. The ordinary and
wildcard Super Pattern Buffers now bind item, fluid, and dual output in the
native GTO Registrate block completion callback. This makes the blocks
available before common setup builds multiblock predicates. The proxy
continues to declare all six abilities in its native machine builder.
Load-complete validation checks all three blocks and names any missing ability.

### Dev2 startup fixes

The HJS fallback Mixin configuration declares `JAVA_17`, matching the
original dev33 Core configurations under Forge 47.4.29. The addon still
builds and runs on Java 21.

GTM 26.11.26 appends recipe types one at a time through
`ArrayUtils.add(array, type)`. Starting with a null array makes the first
mana garden type determine the array's concrete component class. The
Botania proxy uses a different subclass and could not be added to that
array. The Large Petal Apothecary seeds its own builder with an empty
`GTRecipeType[]` before normal registration, preserving the mana garden,
fuel, and Botania modes in order.

The `gtohjs:recipe_editor` item opens the native editor for a recipe machine
or a crafting table. An item-scoped GTM window accessory adds **Export Java**
and saves complete providers to `gtohjs/recipe`. Machine providers wrap the
native dev33 recipe codec so ingredients, chances, recipe conditions and
registered extensions can round-trip together. The native codec still
rejects custom chance functions, recipe modifiers and unregistered recipe
data. Crafting providers use readable shaped or shapeless helper calls with
ingredient tags and NBT. The editor still provides native log and machine
binary exports. In the native editor, right-click edits item and fluid slot
quantities, and middle-click clears item slots. Dev33 caches editor state by
machine or crafting table position in the loaded world, so people who open
the same target can see a shared draft. The 0.5.6 addon opened a fresh
player-specific editor session on each use.

## Machine and buffer integration

The structure exporter turns existing steam and electric snapshots into
Java drafts using `Piece`, `Symbols`, and `Structure`. It preserves the
snapshot's axis orientation, controller marker, ignored positions, merged
hatch roles, and hatch limits. The default steam draft uses the original
dev33 low-pressure machine and keeps the vent requirement.

The addon ME buffers override their UI and mode tab using dev33 UIPro
pages, grids, native slot construction, and cache actions. The final
native proxy delegates addon output through the existing ID-scoped bridge.
The original language keys are retained. The addon ships the ten translations
that dev33 does not provide in its resources.

Automatic radiation hatches use the native part ability and share the
original structure limits. The infinite intake variants use dev33 gas
selection controls. Steam and generator structures use the native builder.
Both steam arrays and the advanced alchemy cauldron use an explicit list of
accepted parts at the restricted casing positions. This preserves the 0.5.6
rules, including the exclusion of the two heat hatches. The ME stocking
input assembly matches network catalysts without extracting them.

The original dev33 client overrides GTM addon discovery with its own
singleton. GTOHJS continues to enter the existing registration windows
through its established calls. The native large-steam and generator array
classes are final. The existing scoped calls retain the addon choices for
those machines. Dev33's native GTM tab registration substitutes the five-row
scrolling mode page for the universal steam factory. The five native fusion
definitions accept one optional parallel hatch at the existing outer casing
positions, with their original controllers and heat logic. See the
[fusion integration record](native_fusion_parallel.md).

## IV multiblock vacuum interfaces

The following machines accept the native GTOCore Vacuum Interface
(`gtocore:vacuum_interface`) at their existing X/Q service positions.

| Machine | Registry ID |
| --- | --- |
| Magnetic Confinement Plasma Machine Tool | `gtocore:plasma_machine_tool` |
| Hadron Flow Catalytic Refinery Tower | `gtocore:hadron_catalytic_refinery` |
| Quantum Field Mass Spectrometry Dissociation Array | `gtocore:quantum_mass_spectrum_array` |
| Superconducting Magnetic Confinement Fusion Assembler | `gtocore:superconducting_fusion_assembler` |

`PatternBufferPlacementMethods.serviceFace()` adds the native interface block
to the existing shared casing predicate. Installation is optional. Other
utility blocks keep their existing placement rules. The controller and its
recipe types use the existing native execution path. For recipes that require
vacuum, GTOCore checks the tier supplied by an interface in the formed
structure. Put a powered vacuum pump horizontally adjacent to the interface
and let it reach the required tier. The shared machine tooltip explains where
to place the pump.

The Java 21 online clean build and production remap passed through IDEA MCP.
The production JAR passed CRC verification. Its four registrations use the
same predicate at X and Q and retain their original patterns. Each pattern
has eight X and 26 Q positions with room for a horizontally adjacent pump.
Bytecode inspection confirmed the explicit native block branch and both
tooltip translations.

In-game formation and processing remain unverified. Let the pump reach the
required tier before supplying inputs during a client check. A controller
that has gone idle can require a new input event to start another search.

## JSON resources

All 44 JSON documents before the final localization update were compared with lossless
CBOR equivalents under the same per-entry ZIP DEFLATE settings. Their
compressed payloads were 22,345 bytes as JSON and 23,138 bytes as CBOR.
The warmed Java 21 tests measured median Jackson parse times of 161.8 and
143.1 microseconds per batch, respectively. The in-memory ZIP read, inflate,
and parse results were 616.1 and 617.2 microseconds. The experiment did not
measure client load time.

Forge discovers these JSON resources by their paths and formats. GTO's
resource reload layer already handles its own binary cache where available.
The dev33 port keeps the JSON packaging used by Forge and resource packs.

## Build and verification

With the original pack mods and the compile reference from GitLab commit
`cc87c63`, run Java 21 `./gradlew -Pdev33ReferenceDir=libs/dev33-reference clean build remapDev33Production`.
The explicit remap task applies [the production map](../compat/dev33-production.tiny)
to the Forge SRG addon and writes it under `build/production-libs`.
The clean build runs the mana conversion, steam budget, optimization,
recipe discovery and registration checks. The static audit resolved all 397
Core member references and 73 abstract implementations across 362 addon
classes. All 28 CoreMod transforms and 57 injected calls passed against the
original dev33 JARs. Steam and electric drafts were generated from fixture
snapshots and compiled with the dev33 dependencies. Machine, shaped crafting
and shapeless crafting provider samples compiled and were discovered by the
production recipe source scanner.
Client world entry remains unverified for this checkpoint.

## Wireless restart, 2026-11-30

The storage unit keeps its registry ID and displays `无限无线能源塔存储单元`
in Simplified Chinese and `Infinite Wireless Energy Tower Storage Unit` in
English. Both locale files parse successfully.

The adaptive hatches use the original dev33 `EnergyPort` with a fixed host
for the selected tower's owner and level. The hatches keep their local buffers,
voltage templates and saved frequencies. Native grid banks enforce transfer
availability and loss. Each hatch releases its old port on rebinding or unload.
The terminal uses the dev33 inventory and interface controls, and reads the
grid rates through GTM's energy information interface.

The native sized tower accepts an adaptive terminal in the frame and records
HJS storage unit positions in the assembled structure. A tower containing
an infinite unit registers one fixed-capacity contribution at MAX voltage
and uses the native maximum throughput. The custom unit works at any glass
tier. The original provider manages the transition between a formed tower
and energy stored in its units. The addon keeps the positions through the
native release delay and leaves energy in a unit until the grid accepts it.
The unit keeps its saved energy payload on placement, block save, and drops.
The tower's station panel and Jade display read native capacity and charge
and preserve the animated wording.

## Remaining 0.5.6 behavior

The advanced generator array retains its fixed twofold output. Its Kotlin
constructor hook selects the zero-extra-loss hatch port kind for the advanced
array and preserves the configured kind for the normal array. Dev33's
`EnergyPort` applies the destination bank's base loss when it settles queued
energy. The 0.5.6 per-machine loss override has no verified equivalent in
the pinned dev33 APIs.

The English and Chinese array tooltips describe the bank requirement. The
FTB Quests templates in `chapters/` contain 46 files: the 45 GTO task chapters
imported byte-for-byte from the dev33 client, plus the addon-owned
`gto_hjs.snbt` source chapter. The 45 upstream files remain review references
and are not packaged in the addon JAR or installed by GTOHJS.

`chapters/gto_hjs.snbt` is copied by `processResources` to
`ftbquests/chapters/gto_hjs.snbt`. When FTB Quests is present,
`FTBQuestsChapterInstaller` copies the clean starter chapter to
`config/ftbquests/quests/chapters/gto_hjs.snbt` only when that file is absent.
It does not overwrite an existing chapter or modify world progress. See the
[embedded chapter maintenance contract](75_embedded_ftb_quests_chapter.md).
The advanced array and infinite storage entries explain the dev33 setup while
preserving quest IDs, dependencies, coordinates, and rewards.

For zero-loss wireless output, enable the advanced array's wireless mode and
form a wireless energy substation in the same dimension under the same team.
Fit an Infinite Wireless Energy Tower Storage Unit
(`gtohjs:infinite_wireless_energy_storage_unit`) in a storage slot. It adds a
zero-loss MAX storage contribution with maximum native throughput at any glass
tier. The stock MAX storage unit also has zero loss with compatible glass.
Use zero-loss storage on the MAX bank because the grid averages the loss of
contributors to a bank. The native scheduler fills the highest local bank
first and credits the full amount while its remaining capacity and throughput
can accept the transfer. Overflow can route to a bank with a different loss.

The signed Core marks the bank quote, bank commit, and port settlement as
native. The reviewed source shows that `chargeTower` writes directly to a
tower balance and skips the port's capacity and throughput accounting. A
negative port loss can also return the wrong capacity quote near a full bank.
The zero-loss tower uses the existing native accounting path. This was
checked against the pinned Core declarations and source snapshot. Client
world entry remains unverified.
