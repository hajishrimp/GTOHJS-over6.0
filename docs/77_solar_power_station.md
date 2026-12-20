# Large Solar Power Station

The LV schematic places `gtocore:large_solar_power_station` at (31, 2, 25)
with its front facing north, out of the base. The tower
axis is six blocks behind it. Open the controller and click the highlighted
mode to switch between power and steam. The selected mode is saved. Power
is the default. Only the selected mode runs each tick.

## Obtaining the blocks at LV

Place one `gtocore:solar_heat_collector_pipe_casing` directly above one
`gtceu:steel_frame` in the crafting grid to get one `ad_astra:solar_panel`.
The pack filters Ad Astra's original recipe. This shaped recipe has its own
GTOHJS ID and works in any column with two vertically adjacent slots.

The LV assembler makes one controller at 30 EU/t with a base duration
of 400 ticks (20 seconds before pack duration modifiers).
It takes one LV machine hull, two Ad Astra solar panels, one steel pipe
casing, two LV electric pumps and two LV circuits. It needs no fluid.
Allow for **218 panels** when crafting the entire station, including the
two consumed by the controller. Starting from the collector blocks and
frames, the whole build needs 220 collectors and 366 steel frames before
counting ingredients within the casings themselves.

## Structure

The 63 × 24 × 63 pattern uses the existing packed pattern reader. It has a
tapered tower and 216 `ad_astra:solar_panel` blocks in rings of 16, 24, 32,
40, 48 and 56. Each panel needs one air block immediately above it. Facing,
lit state and redstone state do not affect structural membership. Other
empty spaces are unconstrained.

| Tower material | Count |
| --- | ---: |
| Solid steel machine casing (`gtceu:solid_machine_casing`) | 437 fixed and 36 interchangeable |
| Steel frame | 148 |
| Steel pipe casing | 44 |
| Solar heat collector pipe casing | 2 |
| Controller | 1 |

The steel base narrows into open frame sections joined by solid collars.
Five solid steel casings form a horizontal cross at height 22 and a sixth
caps its center at height 23. Two collectors sit directly beneath the cross
at heights 21 and 20. These heights count from zero at ground level.

The 36 interchangeable positions on the lower walls at heights 1 and 2
accept any tier of input bus, output bus, fluid input hatch, fluid output
hatch or dynamo. The pattern includes dual, multi-tank, steam, pump, laser
output and substation output abilities. Each hatch keeps its native filters,
so a water-only pump cannot carry steam. Unused positions can stay steel. Formation
requires no service corridor or mandatory hatch count. A formed station
with no suitable output still focuses the panels and suspends their local
generation. Item buses do not transfer water, steam or power.

## Accounting

GT's block entity whitelist keeps the Ad Astra panel ticker running after
formation. Only bound panels divert their native `generateEnergy(long)` calls
to the controller. This keeps Ad Astra's daylight, sky, redstone and planet
checks. The panel still holds its contents, side configuration and stored
FE. It can discharge existing energy. Generation resumes locally after
release. The server settles the tick once after the level's block entities
have run, independent of controller and panel tick order.

- **Power** multiplies the sum of native FE by ten before converting it at
  the configured FE-to-EU ratio. Fractions carry to the next illuminated
  power tick. Total insertion is capped at 2,048 EU/t across all dynamos.
  The physical output voltage and packet size belong to each installed
  hatch. A full or undersized dynamo limits production. Excess sunlight
  is discarded. At 16 FE/t per Overworld panel and 20 FE per EU, the field
  delivers 1,728 EU/t, equivalent to 27 EV packets over 32 ticks.
- **Steam** uses the active world's `steam.solar_boiler_rate`. The smallest
  native 5 × 5 boiler has nine collector tubes. Each illuminated panel
  contributes eight times that boiler's full-light rate. Ordinary water uses
  the current large-boiler steam-per-water ratio. Insufficient water limits
  production. A blocked output consumes no new water. Steam already paid for
  stays buffered across partial insertion, mode changes and saves. The
  buffer only tops up to one tick's target plus water rounding. It can
  discharge during illuminated steam ticks. No dry-boiler explosion is
  triggered.

| World preset | Steam per tube (mB/t) | Full field (mB/t) |
| --- | ---: | ---: |
| Easy | 20 | 311,040 |
| Normal | 15 | 233,280 |
| Expert | 10 | 155,520 |

At the normal preset's 320 mB steam per mB water, continuous full output
uses 14,580 mB of water over 20 ticks. Custom world rules may change both
rates. Shading removes the affected panels' contributions in either mode.

The base dev33 steam turbine recipe uses 1,280 mB over 20 ticks at 32 EU/t.
At that conversion rate, 233,280 mB/t has a theoretical value of 116,640
EU/t before turbine-specific limits, modifiers and transport constraints.
This makes steam substantially stronger than direct generation if enough
turbine capacity is available.

## Linking and rendering

The server rechecks the complete structure before claiming the 216 live
panel entities. It refuses missing or occupied panels. Claims are transient.
Invalidation and chunk or world unload release them without loading chunks
or replacing a block. The server sends complete per-chunk pose snapshots
to current watchers and newly tracking players, including players who
cannot see the tower. Empty snapshots remove old poses. The client replaces
immutable chunk maps and marks affected mesh sections dirty.

The pattern uses `N`, `E`, `S` and `W` for the four initial panel facings,
54 each in the north-facing layout. A horizontal predicate supplies GT's
preview and terminal placement with the same controller-relative heading.
Rotating or mirroring the layout transforms both the positions and the
directions. An existing manual placement still works in any horizontal
orientation.

The renderer wraps the Ad Astra block variants and keeps the inventory and
unbound models intact. The native north model supplies the original quads
and UVs. The base turns in 45-degree steps. The rod and face use the exact
inward azimuth, correcting the native 22.5-degree pitch. The normal bisects
the angle between overhead illumination and the vector from the moving
face center to a point just inside the upper collector at (31, 21, 31).
This is a fixed overhead-light
visual model. Actual production follows the native panels. The 27 tilts
are solved once and the 216 quad sets are baked on resource load.
Resource packs that replace the expected three-element geometry may
require their own transforms.

On formation the first 20 ticks complete all horizontal movement. The base
turns to the nearest inward octant while the head turns once to the exact
tower bearing. The supplied layout turns 100 corner bases by 45 degrees
and keeps the other 116 bases still.

Over the next 20 ticks both headings stay fixed. The rod telescopes as its
upper hinge slides vertically. From inside out, hinge travel in model pixels
is −3, −2, −1, +0.5, +1 and +1.5. The plate tilts about that moving hinge.
The renderer uses the same transforms for the animated and baked meshes
and keeps the shaft width fixed. It only draws moving models
directly during those two seconds at 20 TPS. It then restores the static
chunk meshes. Later watchers see the settled pose. Release and chunk
unload stop pending motion. The visual transition does not delay production.

## Verification

`verifySolarStation` runs under Gradle's `check`. It verifies counts, the
steel crown and two collectors, ring symmetry, preview headings and GT's relative
direction calculations for rotated and mirrored layouts,
rod contact, plate clearance, all 216 reflected rays, 864 motion paths from
four starting facings, ownership, re-formation,
replacement, release, the EV cap and the steam and water balance including
partial and blocked output. The tests use simulated panels and hatches.

For game acceptance, check all four facings, late joins, remote chunks,
resource reloads, day and night, obstructions, redstone, disassembly and
save reload. Test a native dynamo, small tanks and network-backed hatches.
Confirm the mode control, actual transfer and restored independent generation.
Check the shaped panel recipe and the LV assembler in a loaded pack.
The server recipe check tests every legal placement, reversed and horizontal
inputs, the recipe result and potential conflicts. Compare the preview with
a terminal build facing each way, then check the joint motion during formation.
