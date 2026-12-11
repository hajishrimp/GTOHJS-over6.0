# Assembly-line ME pattern-buffer casing replacement

## Scope

Version `5.7-spe4_fix2-for-gtocore-0.5.6-beta` allows every existing native/HJS
ME Pattern Buffer variant at the solid-steel casing positions of
`gtceu:assembly_line` and `gtocore:advanced_assembly_line`. These are the native
F/Y symbols, including the repeatable middle slices. The replacement candidates
appear through the original predicate candidate supplier.

| Namespace | Pattern-buffer paths |
| --- | --- |
| `gtceu` | `me_pattern_buffer`, `me_pattern_buffer_proxy` |
| `gtocore` | `me_extend_pattern_buffer`, `me_extend_pattern_buffer_ultra`, `me_wildcard_pattern_buffer`, `me_catalyst_pattern_buffer` |
| `gtocore` (HJS) | `me_super_pattern_buffer`, `me_super_pattern_buffer_proxy`, `me_super_wildcard_pattern_buffer` |

Catalyst buffers and both proxy types are deliberately included. The four
controller-mode processing machines' separate catalyst exclusion does not apply
to these two assembly lines. Ordinary ME input/stocking assemblies and craft
pattern hatches are different parts and are not added by this feature.

## Implementation and native contracts

`AssemblyLinePatternBufferSupport.install()` runs in the existing load-complete
validation, after ME registration and ability validation. It resolves all nine
registered blocks and both target definitions, failing on missing native data.
It extends only block predicates that already contain
`GTBlocks.CASING_STEEL_SOLID` on those two definitions.

`NativePatternBlockSupport` extracts the existing automatic-radiation adapter's
in-place traversal; both features use the same implementation. It visits main
and subpatterns, de-duplicates shared predicate objects, retains the original
predicate and candidate blocks, and appends the requested block alternatives.
Controller predicates are excluded. The original predicate objects, global and
layer limits, preview counts, geometry, repeat bounds and pattern metadata remain
in place. No extra ability branch or independent hatch limit is introduced.

Native item buses, output, energy/laser and optical/data requirements remain.
The casing replacement does not change controller classes, recipes, modifiers,
buffer handlers, proxy binding, catalyst behavior or ordered-input configuration.
In particular, both native assembly controllers contain ordered item/fluid
handling paths. Structural eligibility alone does not establish compatibility
with every ordered-input setting or prove actual recipe processing.

## Circuit Assembly Line in 5.8-pre1

Version `5.8-pre1-for-gtocore-0.5.6-beta` adds the same nine variants to the
Pikyonium Machine Casing (`gtocore:pikyonium_machine_casing`) positions of
`gtocore:circuit_assembly_line`. The user selected symbol `b` in the native
18-slice pattern. All 95 `b` cells share the casing branch, including the
two end slices and the 16 repeated middle slices.

`AssemblyLinePatternBufferSupport` reuses the same buffer list and in-place
extension for the third controller, passing `GTOBlocks.PIKYONIUM_MACHINE_CASING`.
The native `b` alternatives retain the limit of two energy input hatches and
the requirement for exactly one maintenance hatch. The item and fluid inputs,
item output, glass, control casings and controller keep their native predicates.
The existing controller continues to manage its assembly robots and recipes.

## Verification for spe4_fix2

Current 0.5.6 source/dependency evidence is authoritative for this change; the
user explicitly identified the prior skill guidance as outdated.

- Java21.0.5, PowerShell7, online IDEA MCP `./gradlew clean build`: passed in8s,
  14 tasks (12 executed,2 cached). Existing mana72013 assertions,
  steam-budget73813 checks and optimization contracts also passed; those
  checks cover their own subsystems.
- 36 isolated assertions execute the actual compiled shared helper against
  world/pattern boundary fixtures. They cover all nine alternatives, original
  casing retention, candidates, shared main/subpattern predicates, duplicate
  prevention, controller/unrelated-position protection, retained global/layer
  limits and preview count, preserved native match guards, and the radiation
  single-alternative regression.
  This fixture does not load Minecraft or form real native machines.
- Production JAR metadata and bytecode confirm fix2, both target IDs, all nine
  buffer IDs, the load-complete hook, both callers of the shared extension,
  and the SRG block-state call. Final artifact:1,016,558 bytes.
- IDEA errors-only inspection of the four affected Java classes and
  `git diff --check` passed. Current bilingual release-note extraction passed
  against the preceding fix1 baseline. Starting with fix2, omit empty release
  categories entirely in both languages; this release contains only `feat`.

The AE skill was refreshed after verification with the exact target scope,
shared implementation, pending acceptance boundary and current two-pack IDs.
In-game formation, preview cycling, proxy binding and recipe processing remain
separate acceptance checks. No client deployment/launch or Git action occurred.

## Verification for 5.8-pre1

- Java 21.0.5 online IDEA MCP `./gradlew clean build` passed in 48 seconds
  with 14 tasks (12 executed, two cached).
- The existing fixture passed 36 assertions against the compiled helper,
  covering all nine variants, original casing acceptance, predicate limits,
  candidate preservation, and protection of unrelated positions.
- The production JAR contains all nine buffer IDs, the circuit-line
  registration ID paired with the Pikyonium casing, both steel-casing targets,
  the load-complete hook, and the production block-state mapping. Forge and JAR
  manifest versions match the release heading. IDEA errors-only inspection and
  `git diff --check` passed.

Minecraft formation, preview and recipe processing remain pending.
