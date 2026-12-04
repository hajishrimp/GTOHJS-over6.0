# Network Configuration Flash interactions and equipped binding

Target: `5.7-spe4_fix1-for-gtocore-0.5.6-beta`, Minecraft 1.20.1 / GTOCore 0.5.6-beta.

The base spe4 release compares with spe2, including the neutron-power and
proxy-output repairs, in `69_5_7_spe4_vs_spe2_and_release_notes.md`. The fix1
release compares only with spe4 and repairs server-side equipment acceptance.

## Interaction contract

| Action | Result |
| --- | --- |
| Right-click a terminal | Copy its positive frequency after the existing configuration permission check. |
| Right-click or Shift-right-click an adaptive hatch | Apply the flash's positive frequency through the existing team/reservation-checked setter. |
| Apply an empty, nonpositive or unauthorized flash | Reject the write, preserve the hatch frequency and report the reason. |
| Shift-right-click a terminal | Consume the interaction without clearing flash data. |
| Shift-right-click air | Clear only the flash's saved frequency. |
| Place an adaptive hatch with an equipped flash | Attempt a server-side bind to the first equipped flash with a positive frequency. |

Supported terminal/hatch interactions return SUCCESS on the client before any
mutation and CONSUME/FAIL on the server. GTCEu ComponentItem forwards item-first
and generic item-use callbacks; the previous client PASS and unrestricted
sneaking item-use callback allowed clearing to fall through. Missing NBT also
read as zero and the old hatch setter accepted zero as disconnect. Flash writes
now reject zero, while the explicit hatch UI zero/disconnect remains available.

`NetDataStickBehavior.kt` remains the sole owner of flash NBT, interaction and
tooltip behavior. Reading tooltips and checking empty flashes do not create NBT.

## Equipped placement

`data/curios/tags/items/curio.json` adds `gtocore:net_data_stick` to Curios'
generic accessory tag without replacing other entries. This resource alone was
insufficient for the reported spe4 dedicated server. GTOLib's TagLoaderMixin
can reuse serialized tags and its process-local TAG_CACHE rather than read the
new resource. The remote server's cache was not inspected, so its exact cause
is not established by the local source review.

`GTOHJSItems.CuriosIntegration` registers Curios' native `CurioEquipEvent` on
the Forge gameplay bus on both physical sides. It returns ALLOW only for this
flash, regardless of saved frequency or slot identifier. Other items retain
their existing result. Curios 5.14.1's `DynamicStackHandler.isItemValid` checks
this event before tags; slot insertion and equipped-inventory reconstruction
therefore share the same acceptance decision, even with stale tags. The tag
remains additive metadata; equipment eligibility no longer depends on it.
No GTO/Curios class, cache, slot definition or global validator is modified.

The modpack must supply Curios; the build uses its versioned compile-only API
and does not bundle it. Optional linkage is isolated in a nested helper behind
native GTCEu's loaded-mod check. A server update requires replacing the addon
and restarting that server; changing only a connecting client's JAR cannot
change the server's equipment decision.

The existing `AdaptiveNetHatchPartMachine.onMachinePlaced` first records the
placer, then invokes the existing flash owner. Native MetaMachineBlock calls
this lifecycle hook server-side after setting ownership/loading saved item data.
Curios' `findFirstCurio` searches equipped functional slots, excluding cosmetic
slots and ordinary inventory. Empty/nonpositive flashes and other items are
ignored. If multiple valid flashes are worn, the first in native Curios search
order wins; no fallback to a different flash occurs after permission rejection.

Auto-binding calls the same player-aware `setFrequency` used by manual writes.
The acting player and reserved frequency owner must belong to the hatch
placer's team. An absent reservation or owner also rejects binding. Rejection
returns to the placement hook, which explicitly resets the hatch to 0 through
the existing `changeFrequency` path. The block stays placed, the flash stays
unchanged and a red localized chat message reads exactly:
`你没有写入该频率的权限` in Chinese.

The shared hatch class covers energy input, power output, laser target and
laser source. No tick scan, separate binding registry, signature or energy
transfer implementation is added. Existing live tower/team checks still apply.
Without an equipped positive flash, Curios or its inventory capability,
placement retains its prior behavior.

## Verification

The following describes the original spe4 build. The server-side equipment
correction and its separate verification are recorded below.

Java 21.0.5 online IDEA MCP `./gradlew clean build` passed in20s with all14
tasks executed. Existing checks passed:72,013 mana assertions, optimization
contracts and73,813 steam-budget checks. The existing infinite-unit Kotlin
deprecation warning remains unrelated to this change.

The local ignored `VerifyNetDataStick.java` harness executes the actual named
Kotlin class and its equipped-flash helper unchanged, using in-memory native
boundary fixtures. All41 assertions passed: both click variants, empty/negative
and unauthorized writes, client-only consumption, terminal permissions,
air-only clearing, read-only tooltips, later equipped slots, missing Curios /
capability, client placement and the red permission component. Fixture ABI
mismatches were corrected before the passing run; they were not source defects.

Production SRG JAR: `build/libs/gtohjs-5.7-spe4-for-gtocore-0.5.6-beta.jar`,
1,011,708 bytes. Metadata/manifest versions, the additive Curios tag, both
locales including the exact Chinese permission string, all flash/hatch classes
and absence of bundled Curios classes passed package checks. Packaged bytecode
retains the placement-failure zero reset and positive-frequency/team/reservation
guards. IDEA reports zero errors in both changed behavior classes, and
`git diff --check` passed.

These checks cannot establish native Curios equipment UI or in-world placement,
team-change handling, save/reload or energy transfer. Those remain manual
acceptance boundaries. No client deployment or launch has been requested.

### Spe4 fix1 server equipment correction

Final version: `5.7-spe4_fix1-for-gtocore-0.5.6-beta`, with `fix1` before `for`
as requested. Java 21 online IDEA MCP `./gradlew clean build`, launched through
PowerShell 7, passed in 11s (11 executed tasks, 3 from cache). Existing mana,
optimization and steam-budget checks passed.

The local ignored harness still passes all 41 actual Kotlin flash assertions.
It also runs the compiled `GTOHJSItems$CuriosIntegration` helper and the
unchanged `DynamicStackHandler.isItemValid` method extracted from the matching
Curios source JAR. All 98 additional assertions passed with tags deliberately
unavailable: pre-registration rejection, post-registration acceptance across
12 slot identifiers including custom/GTCEu slots, empty/negative/positive
frequencies, repeated validity checks, unchanged unrelated-item denials and
preserved frequency NBT. The event bus and Minecraft boundaries are fixtures;
this does not establish dedicated-server gameplay or persistence acceptance.

Production SRG JAR:
`build/libs/gtohjs-5.7-spe4_fix1-for-gtocore-0.5.6-beta.jar` (1,013,011 bytes).
Metadata/manifest version, packaged loaded-mod guard, listener registration,
item-only ALLOW decision, additive tag and absence of bundled Curios passed.
IDEA reports zero errors in the changed Java file. Release-note checks and
`git diff --check` passed. No deployment, client launch or remote change was
performed. Install the correction on the server and connecting clients, then
restart and verify actual equipment, placement binding and save/reload there.
