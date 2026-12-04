# Second-round GTOHJS review

Target: GTOCore 0.5.6-beta, Forge 1.20.1.

## Disposition

| Finding | Result |
| --- | --- |
| A-1 | Register and validate the Configuration holder from ordinary methods. A null instance or a registration exception keeps its direct configuration error and does not poison the addon config class. Keep the startup validation and existing capacities. |
| A-2 | The pinned Forge 47.4.20 `ModFile.findResource` delegates to SecureJar 2.1.10 `getPath`. It can construct a path for a missing entry. The fallback diagnoses an absent mod file, a null path, or a path that is not a directory instead of silently dropping recipe sources. |
| A-3 | Adaptive hatches use the same logical-side check for enrollment, unload, and removal. Pinned GTCEu 26.7.3 `MetaMachine.isRemote` uses `GTCEu.isClientThread` when the level is already detached. |
| A-4 | Fusion tooltips are enabled only once both the pattern and recipe adapters are installed for that reactor. Load completion retries unavailable suppliers after deferred work is collected. Completed patterns and modifiers are applied once. |
| A-5 | The ME input assembly reports a deferred registration failure immediately. Its load-complete validation still throws with the same original cause. |
| B-1 | The rebuild key uses the requested mode. A learned automatic type can still populate the native selected type without becoming a fixed search filter on the next rebuild. Cache restoration skips template decoding and traversal of all registered materials. |
| B-2 | Native catalyst-change callbacks advance the coordinator's revision during a push. The outermost push coalesces them into one invalidation, even if the push throws. Reentrant notifications join the pending rebuild. A push without a change callback preserves the published snapshot. |
| B-3 | Each candidate gets its own working input map and resolved output array. The native search holder and memo tables belong to one rebuild, which remains on the cooperative server queue. |
| B-4 | A proxy with no definition passes through native output handlers. The universal steam factory page captures its validated definition once for the title and icon. The wildcard machine blacklist skips entries whose definition is unavailable. |
| B-5 | Keep `HIGHEST`. The pinned Core's only write to `EMI_RECIPES` is in `Data.clientInit`, started by `CommonProxy.commonSetup`. Core has no `RecipesUpdatedEvent` listener that can overwrite the cache. EMI 1.1.24 registers its recipe reload listener on the same event at the default priority. |
| B-6 | The enabled `-Xjsr305=strict` checks annotated Java APIs at Kotlin call sites. Java source and unannotated APIs still require explicit guards. |
| C-1 | Use the slot's state enum as the single state representation. Removed four unused duplicate enum and `state()` accessors. Kept native registration entry points and definition accessors. |
| C-2 | The exporter shares its stored role IDs and translation-key mapping. Checks exercise that mapping against both English and Chinese resources, including fallback messages. |
| C-3 | LDLib builds synchronized widget trees on both logical sides. Both use the same slot actions and IDs. Only the physical client creates the rendering subclass with `GuiGraphics` and hover drawing. |
| D-1 | Pinned `gtmthings-forge-1.20.1-26.7.1.jar` returns the input player UUID when there is no applicable team. `TeamUtil.getTeamUUID` passes it to `Optional.orElse` on the server and returns it directly on the final client/no-team branch. Existing solo frequency listings are unchanged. |
| D-2 | If the native fuel timer is unavailable, the compatibility probe logs that automatic hatch substitution is disabled. Existing native radiation processing retains its original value. Automatic hatches already present in save data cannot be used to form a replacement structure until the ABI is available. |
| D-3 | Resolve a typed fuel-timer `VarHandle` during probing. The tick-time read no longer catches a checked reflective access exception. |

## Wildcard save and cache behavior

The provider records whether its native selected recipe type came from an
automatic rebuild. Selecting a type explicitly clears that marker, even if
the type equals the displayed result. Clearing the type returns to automatic
search. For older saves without the marker, a non-null saved type stays
fixed as before, since those saves do not distinguish learned from explicit
types. Item copies continue to use the native item-save behavior.

All original signature inputs remain in the key. A data epoch, ordered types,
patterns, catalysts, blacklists, limits, or capacity change can still cause a
miss. Cache hits restore only complete results and retain exact source-slot
routing. Working inputs and outputs are owned by each candidate. No parallel
search or change to native recipe registration is introduced.

## Verification boundary

The Java 21.0.5 online clean build passed through IntelliJ IDEA in 28 seconds
with all 15 tasks executed. The new checks cover automatic cache selection,
push invalidation, missing recipe directories, registration diagnostics, and
28 role-key and locale combinations. Packaged class inspection confirmed
the layout of the client renderer and the ordinary configuration
initialization path.

Game-world acceptance remains for save reloads, live AE pushes,
dedicated-server GUI creation, and client recipe synchronization.
