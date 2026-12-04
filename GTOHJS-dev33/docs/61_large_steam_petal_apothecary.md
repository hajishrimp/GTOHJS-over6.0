# Large Steam Petal Apothecary

## Current overlay (2026-11-07, supersedes the artwork below)

At the user's request, use exactly the Universal Steam Factory's
`gtceu:block/multiblock/steam_oven` overlay with the existing bronze-brick
casing and workableCasingRenderer. Reference the dependency-owned resource;
do not copy its textures or introduce a renderer. The two custom encoded
flower/screen PNG sources and their processResources mappings were removed.
All structure, processing, hatch and recipe contracts below are unchanged.

The accompanying Core-aligned build migration is recorded in document65.
The first Java21 online IDEA clean-build attempt stopped while downloading
Gradle9.6.1 with an SSLHandshakeException. The user-requested task22 retry
failed to unzip the incomplete distribution (zip END header not found).
Both stopped before configuration/compilation.
No new JAR, deployment or runtime appearance acceptance is established.
Earlier artwork/production evidence below is historical and superseded.

## Confirmed design

The user confirmed both interview rounds and clarified the controller overlay
on 2026-11-07: its artwork must occupy 14 x 14 pixels. Native GT overlays use
a 16 x 16 PNG with a one-pixel transparent border. Both idle and active
artwork must remain inside pixel coordinates (1,1) through (14,14).

Register `gtocore:large_steam_petal_apothecary` through the existing native
machine list. Reuse `LargeSteamMultiblockMachine` at base 32 EU/t and only
the existing `gtceu:large_petal_apothecary` proxy recipe type. Keep native
difficulty parallel limits, duration scaling and steam-hatch OC. Do not copy
the Universal Steam Factory's machine-specific 1t/MV overrides. Preserve the
existing electrical/mana machines and shared recipe conversion.

The supplied schematic contributes its 9 x 7 x 7, 161-block machine; exclude
the grass/dirt layer and replace the steam-cracker controller marker. Keep
126 steam casings, 7 lime glass, 20 bronze pipes, 5 bronze gearboxes and
2 bronze casings before service substitutions. Empty cells allow decoration.
Default pattern axes are LEFT/UP/FRONT, so reverse both source X and Z;
rows remain bottom-up. Source controller (2,1,0) becomes pattern (6,1,6).

Every steam casing accepts the same service predicate: exactly one steam
energy hatch, exactly one unobstructed steam vent, a shared total of 1-5 item
inputs and exactly one item output. Steam and ordinary buses share those
limits. No recipe-fluid, electrical, mana, maintenance or performance parts.
Five four-slot bronze input buses cover the recipe type's 17 input slots
when native unpainted/non-distinct handlers are merged.

Craft one controller at a workbench with PLP/LAL/PLP: P=bronze plate,
L=Botania livingrock, A=default Botania apothecary. Use the existing custom
crafting lifecycle, material tags and post-load recipe validation.

The corrected controller-front overlay uses a simple botanical flower and
shallow bronze bowl on a recessed parallel-hatch-style screen: charcoal metal
rim, inset dark glass and restrained diagonal reflection. Idle uses lilac/jade; working
uses bright mana teal. Store PNG
source as text through the existing encoded-assets/processResources flow.
No new renderer or resource generation framework is required.

## Initial implementation and validation

Implemented using the existing registration list, pattern loader, combined
ability predicates, crafting registration/output validation and PNG decoding.
Added four language resources and the bilingual changelog entry.

On 2026-11-07 the Java 21.0.5 online IDEA MCP `./gradlew clean build` passed
in 35 seconds: 16 actionable tasks, 14 executed and two from cache. Existing
mana-conversion checks passed 72,013 assertions; optimization contracts and
73,813 steam-budget checks passed. These are regression checks, not gameplay
acceptance of this controller. No new processing implementation was introduced.

Static verification compared all 441 pattern cells against the input NBT,
including native-axis orientation and controller position. Four JSON language
files parsed successfully. Both packaged PNGs are 16 x 16 RGBA with exact
alpha bounds (1,1,15,15), giving 14 x 14 artwork and a transparent outer border.
Whitespace checks and final JAR class/pattern/texture/language checks passed.

Artifact: `build/libs/gtohjs-5.7-spe1-for-gtocore-0.5.6-beta.jar`, 1,013,378
bytes at this check. It includes the current development worktree's other
existing changes; this task did not remove or publish them.

Runtime formation, exhaust blockage, complete ingredient/reagent consumption,
native parallel/OC behavior, workbench use and in-game overlay appearance
remain untested. No deployment, client launch or publication was performed.

## Attribution and overlay correction (2026-11-07)

The user reported the missing Added by GTO HJS line and rejected the initial
overlay, requesting a black background. The machine itself was already
registered. Add `large_steam_petal_apothecary` to the existing
`GTOHJSItemTooltipHandler.GTOCORE_ITEM_PATHS` allowlist. This reuses the
existing localized provenance callback; no duplicate builder tooltip or
second registration path is introduced.

Replace both encoded textures with a sparse flower/stem/bowl emblem. The user
clarified that the background means a parallel-hatch-style physical screen,
not a flat black fill. The final 16 x 16 RGBA PNGs contain a fully opaque
14 x 14 screen with a beveled charcoal rim and subtly reflective dark glass;
the outer one-pixel border remains transparent. Both states use the same
panel bounds and registered sampling grid. Active petals brighten to
mint/cyan. Machine casing, renderer and resource IDs stay
on the existing workableCasingRenderer/processResources path.

Native-size appearance and the paired enlarged inspection were reviewed.
Both source PNGs parse, have binary alpha and bounds (1,1,15,15), preserve
all edge transparency and differ in state colors. The existing zh_cn/en_us
provenance keys are reused. No in-game appearance or tooltip reload is
claimed by this static inspection.

Java21.0.5 online IDEA `./gradlew clean build` failed in5s while applying
ForgeGradle6.0.54, before compilation, because certificate validation for
Forge Maven failed. No retry, offline build or certificate bypass was used.
The final screen refinement remains source/resource-verified only; no new
JAR containing this correction or client deployment is claimed. Repeat the
required online clean build after the external certificate issue is resolved.

The subsequent user-requested retry also used Java21.0.5 and online IDEA
`./gradlew clean build`. It stopped in8s before compilation because
certificate validation for libraries.minecraft.net failed. No new artifact
or client update resulted; no offline/certificate bypass was used.

## Final screen asset production

Built-in imagegen used the actual parallel-hatch screen as a visual reference;
no upstream texture is redistributed. Reference first frames come from the
Core's `parallel_hatch/overlay_front.png`, its active counterpart, and embedded
GTCEu26.7.3's `parallel_hatch_mk1/overlay_front.png`.

Technical normalization uses common panel bounds and a registered central
sampling column, preserving dark neutral shades rather than flattening them
to black. The final encoded PNG payloads are601/577 bytes, each with196 opaque
panel pixels and60 transparent border pixels. Native-size inspection, PNG,
provenance-key and whitespace checks passed. Final PNGs and the enlarged pair
remain in the task cache; the two existing encoded sources remain production
inputs. Subsequent Java21 online IDEA clean build passed31s after repairing an
unrelated ItemEntry accessor error. The1018364-byte5.7-spe2 JAR contains both
exact final screen PNGs, provenance ID and pattern. No client acceptance.

Final idle prompt (built-in; flower edit target and parallel-screen references):

> Use case: precise-object-edit. Asset type: Minecraft GregTech controller overlay, IDLE state. Image 1 is the flower-and-bronze-bowl sprite to EDIT. Images 2-4 are REFERENCE ONLY: real parallel-hatch screen-panel textures, shown enlarged. The user does NOT want a flat pure-black tile. Preserve the recognizable lilac/teal flower, jade stem/leaves and small bronze bowl from image 1, but place that emblem on a compact recessed display panel matching the reference construction: a thin dark charcoal-gray metal perimeter, one-pixel bevel with lighter top/left and darker bottom/right, deep near-black smoked-glass interior and a very subtle diagonal gray glass reflection in a corner. Reference screen corners/rim should read as a physical GT machine screen, not a thick decorative picture frame. Do not copy the red/blue parallel-hatch indicator marks, letters or numbers. Keep the flower/bowl centered as one group; scale the group down only slightly if necessary to fit inside the rim. Target a STRICT logical 16x16 pixel sprite: one pixel transparent outer margin, 14x14 opaque framed display panel, simple crisp square pixel clusters and approximately 12-16 flat/dark neutral shades plus the emblem colors. Ensure the stem is at least one full logical pixel wide and survives at actual 16px size. Black-looking glass must stay opaque, only the outer margin transparent. No perspective, no rendered machine/block, no text, no runes, no screws, no glow spill, no new objects, no large empty margins. Front-facing pixel-art production asset.

Final active prompt (built-in; final idle source as edit target):

> Edit this exact Minecraft controller SCREEN PANEL into the ACTIVE state. Preserve the exact canvas, dark gray beveled metal frame, recessed smoked-glass surface, subtle diagonal reflections, flower/stem/leaves and bronze bowl positions and silhouette. Only brighten lilac petals to pale cyan-green, teal petals to vivid mint, leaves to slightly brighter jade. Keep all neutral panel pixels and bowl unchanged. No halo, no light spill, no new elements or text. This is a registered paired 16x16 pixel-art asset; do not shift, resize or redraw the geometry. Outer transparent area remains transparent. Interior glass remains dark opaque, with visible charcoal frame and corner reflection.

## Historical flat-background draft (superseded)

This initial draft used built-in imagegen and six-color normalization. The
subsequent user clarification supersedes its flat-black background. Its prompt
history below is retained for provenance; it is not the final screen design.
Only the existing two PNG-base64 sources are production inputs;
no new renderer, resource generator or build dependency is introduced.

Authoritative sources:
`src/main/encoded-assets/large_steam_petal_apothecary_front.png.b64` and
`src/main/encoded-assets/large_steam_petal_apothecary_front_active.png.b64`.
The existing Gradle map emits `overlay_front.png` and
`overlay_front_active.png` under the controller's multiblock texture directory.

Superseded idle generation prompt (built-in):

> Use case: stylized-concept. Asset type: production Minecraft GregTech controller overlay, IDLE state. Create ONE extremely simple readable pixel-art tile, not a block render or mockup. The image must follow a STRICT logical 16 by 16 pixel grid, with large perfectly square flat-color pixel cells (16 logical pixels across the entire canvas), no subpixel detail and no antialiasing. Outer one-logical-pixel border is genuinely TRANSPARENT. Inner 14 by 14 square is a fully opaque PURE BLACK (#000000) panel, with square corners, no gaps. Centered icon on the black panel: ONE simple stylized magical flower with large clearly separated soft lilac/teal petals and a small pale center, a short jade stem and two simple leaves, above a tiny shallow bronze apothecary bowl at the bottom. Flower occupies most of the central width. Bowl about seven logical pixels wide. Use only approximately eight flat colors: pure black panel, bronze bowl, jade stem/leaves, muted lilac and medium teal petals, pale ivory center. IDLE state is clearly visible but not luminous. No frame/bezel, no screws, no rings, no runes, no particles, no lettering, no shading gradients, no soft glow, no background scenery. The black negative space is essential for clarity at actual 16px game size. Front-on orthographic, symmetrical sparse icon, hard nearest-neighbor pixel clusters.

Superseded active editing prompt (built-in, idle source as edit target):

> Use case: precise-object-edit. Turn this exact Minecraft controller flower-and-bowl sprite into its ACTIVE WORKING state. Keep the exact canvas, silhouette, black square panel, petal shapes, positions, stem, leaves and bronze bowl geometry. Change ONLY the petal colors: the lilac cardinal petals become luminous pale cyan-green, the teal diagonal petals become bright saturated mint/teal, and the small center becomes pale ivory. Leaves and stem may become one step brighter jade. Keep the bronze bowl exactly unchanged. Keep the panel pure black and fully opaque, not dark green, with no light spill. No new pixels, glow, rings, runes, particles, outlines, frames, screws, text or background scenery. All pixel clusters remain hard-edged and flat-color. This is a paired animation state; alignment with the idle tile is essential. Preserve any outer transparent border.
