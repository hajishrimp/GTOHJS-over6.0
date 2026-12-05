# GTOHJS dev33 adaptation

The isolated port starts from the old GTOHJS `6.0-refactor` commit `291fec1`.
The production contract is GTOCore and embedded GTOLib `26.11.10`, build
`ci-44079057929.1-1bd24fd111`, in the original dev33 pack.

Set `GTOHJS_DEV33_MODS` or `-Pdev33ModsDir` to the original dev33 mod
directory. The build takes exact-version dependency JARs from that directory,
using the Forge 47.4.29 pack target and Java 21. The historical `libs` content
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

The Large Petal Apothecary uses the GTM proxy extension point on
`GTRecipeType`. The GTO `RecipeType` implementation is final in dev33.
The existing conversion still adds the Botania reagent and retains the
recipe namespace and path, 16 EU/t, and 100-tick duration. Validation reads
the native content lists and checks that both recipe extension arrays are empty.

The `gtohjs:recipe_editor` item attaches the native dev33 editor component.
It supports opening on a recipe machine or a crafting table. Dev33 writes
source snippets to the game log and can export machine recipes as binary.
The old complete Java provider export to `gtohjs/recipe` has no equivalent
callback in the native component and is pending a separate integration.

## Machine and buffer integration

The addon ME buffers override their UI and mode tab using dev33 UIPro
pages, grids, native slot construction, and cache actions. The final
native proxy delegates addon output through the existing ID-scoped bridge.
The original language keys are retained. The addon ships the ten translations
that dev33 does not provide in its resources.

Automatic radiation hatches use the native part ability and share the
original structure limits. The infinite intake variants use dev33 gas
selection controls. Steam and generator structures use the native builder
and part-aware symbols. The advanced generator array bypasses its
additional array-specific wireless charge. Native network losses still apply.

The original dev33 client overrides GTM addon discovery with its own
singleton. GTOHJS continues to enter the existing registration windows
through its established calls. The native large-steam and generator array
classes are final. The existing scoped calls retain the addon choices for
those machines. Native fusion lacks a verified public structure replacement
that preserves its existing binding, geometry, and hatch limits.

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

## Build status

The earlier Java 21 IDEA clean checkpoint stopped at `compileKotlin`.
The cloud Java 21 online clean build passed with the original dev33 pack
dependencies and the compile reference from GitLab commit `cc87c63`.
It ran the existing mana conversion, steam budget, optimization, recipe
discovery, and registration checks. The Forge SRG addon was then remapped
from the compile reference's readable declarations to the original Core's
production symbols. Static linkage checked all 360 addon classes, 88 Core
types, 394 Core member references, and 73 abstract implementations with
zero unresolved links.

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

The advanced generator array resolves both port kinds in the native constructor.
Its Kotlin hook selects the zero-extra-loss hatch kind for the advanced array
and preserves the configured kind for the normal array. The configured
transmission losses of the native grid still apply.

All 25 CoreMod transforms and 54 injected addon call sites passed ASM and
signature verification with the original dev33 pack classes.
The adaptive parts and infinite storage Kotlin sources passed focused JVM 21
compilation against the dev33 mod dependencies and Forge 47.4.29, with
stand-ins for adjacent addon registry entries. In-world energy transfer,
saved-world compatibility, and client execution remain pending.
