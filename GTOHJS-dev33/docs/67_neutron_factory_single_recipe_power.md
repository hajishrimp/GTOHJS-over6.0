# Neutron Control Factory single-recipe power

## Current behavior (2026-11-17)

`gtocore:neutron_control_factory` supports batches of1..2048 recipes, and
the batch consumes only one recipe's converted EU/t:

```text
batch EU/t = max(0, recipe EVT in keV/t) * 2
1 keV/t -> 2 EU/t for the entire batch, whether1 or2048 parallel
```

The former extra `* 2048` power factor is removed. This remains a per-tick
running cost. The user corrected the conversion to 2 EU per keV on2026-11-17;
the previous2000 coefficient was1000 times too high. Duration, recipe
types, registry ID, structure, maintenance and ZPM muffler requirements are
unchanged. Material inputs and outputs scale to the actual parallel count.
Available inputs and output capacity automatically reduce the batch below
2048; one recipe is enough. A zero-feasible batch is rejected. Normal runtime
energy checks still apply to the
final single-recipe EU/t.

## Implementation

`gtl/NeutronFactoryRecipeSupport.java` remains the sole modifier owner. It
copies the source recipe and applies the existing checked EVT conversion.
It now uses native `ParallelLogic.getMaxContentParallelAmount` and
`GTRecipe.modifier(parallel, false)`, the same content-only pattern already
used by `machine/FusionParallelSupport.java`. The native helper preserves
material and output-capacity checks without the previous batch-power limit.
Any positive native result up to2048 is accepted. The former exact2048
checks returned null for smaller valid batches, causing the no-recipe symptom
before energy handling. Those checks are removed; this modifier does not
reject recipes based on energy availability or replace native status handling.

In the pinned GTCEu 26.7.3 JAR, both `accurateParallel` and
`accurateContentParallel` call `modifier(multiplier, true)`; merely switching
between those helpers would still multiply EU/t. The explicit `false` flag
preserves the converted EU/t while scaling recipe contents.

`GtlPortedMachineText.kt` owns the synchronized Chinese/English tooltip.
`chapters/gto_hjs.snbt` uses the same formula and 2 EU/t example. The
chapter update affects the distributed template; installed client chapters
are not synchronized by this source task.

The 5.8-pre1 quest follow-up clarifies the existing formula and adaptive
parallel range and synchronizes the corrected chapter to the designated
client. See [the quest revision record](54_ftb_quest_prose_and_layout.md).

## Verification

The adaptive-batch follow-up is tracked separately from earlier fixed-batch
builds below. In-game status and processing acceptance remain pending.
Its Java21 online IDEA clean build passed in11s with all three existing
regression groups. Packaged bytecode confirms the2048 maximum, acceptance of
positive smaller batches and unchanged2 EU per keV; packaged tooltip wording
also passed. This follow-up has not been deployed or tested in-game.

The2026-11-16 evidence below covers the former2000 coefficient. The2026-11-17
unit correction changes only that coefficient and matching text; its new
build result is recorded separately in the task checklist.

The corrected coefficient passed Java21 online IDEA clean build in48s on
2026-11-17. Existing regression checks passed; packaged bytecode and tooltip
confirm2 EU per keV. This correction has not been deployed or tested in-game.

Pinned dependency bytecode confirms the helper and modifier semantics.
The online Java 21.0.5 `./gradlew clean build` through IDEA MCP passed on
2026-11-16; the final run completed in33s with14 actionable tasks (10 executed,
4 from cache). The existing optimization contracts,72013 mana-conversion
assertions and73813 steam-budget checks passed. These existing checks cover
their own subsystems rather than in-game neutron processing.

The current worktree's version was independently changed to
`5.7-spe3-for-gtocore-0.5.6-beta` by concurrent work. The resulting1007468-byte
production JAR contains the content-only helper, the complete2048 check and
`modifier(parallel, false)`, verified with Java21 `javap`. Its Chinese and
English tooltip strings, version metadata and the source quest's2000 EU/t
example also passed packaged/text checks. `git diff --check` passed.

No client processing acceptance, deployment, launch or publication is claimed.
Concurrent ME proxy-output, version and changelog changes were preserved and
are outside this task's implementation scope.

The subsequent user-requested rebuild/deployment on2026-11-16 passed the
Java21 online IDEA clean build in7s, including all existing regression checks.
The1007468-byte spe3 production JAR was installed in the fixed0.5.6-beta client
after preserving the previous spe2 addon and targeted generated-resource
indexes. One installed addon and byte equality were verified. The client was
not launched, and installed quest templates were not synchronized. In-world
processing acceptance remains pending.
