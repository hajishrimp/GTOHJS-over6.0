# All-in-One Water Treatment Plant

The GTOHJS controller is `gtocore:ev_water_purification_plant`. Its dedicated
recipe map is `gtceu:water_purification_shortcuts`. The eight fixed recipes
advance one grade per batch at the native 90% successful water yield. They
use 100 times the initial shortcut inputs and outputs, including reusable
lenses and co-products. Each runs for 2,400 base ticks and uses GTO's normal
duration rule. The native classified recipes carry water grades without
fixed EU/t, and the original units calculate energy from the water volume.
Each fixed shortcut takes its voltage from the assembler recipe for its
corresponding native purification unit.
The original controller and eight original purification units remain available.

## Structure and hatches

The 35 × 31 × 40 pattern comes from the supplied Litematica blueprint. The
north-facing Space Station marker at blueprint coordinate (17, 7, 1) becomes
the controller. The plant uses the Space Station controller's clean
stainless-steel casing and fusion reactor front overlay. Its 24 surrounding
clean stainless-steel casings can accept
hatches, all accessible from the front. Install exactly one maintenance hatch
and at least one energy input, fluid input and fluid output. Item input and
output hatches can be added for the lens and catalyst recipes. The service
face accepts one parallel hatch and one thread hatch at most.

The controller uses GTO's native hatch-controlled cross-recipe controller.
The parallel hatch sets the parallel limit. The thread hatch enables the
native thread behavior, with wireless energy available for independent
threads through a compatible energy hatch. Parallel work is also limited
by power and input and output capacity.

The 1,387 water cells and 13 kelp cells on the bottom layer are skipped by
the structure matcher and omitted from the preview. The fixed architectural
materials follow the blueprint.

## Client text

The block translation key is `block.gtocore.ev_water_purification_plant`.
Its Simplified Chinese display name is 一站式净化水处理厂. The existing
GTOHJS tooltip handler adds the addon attribution. During a language reload
the client language hook reads the bundled English and Simplified Chinese
files for the plant and fills only missing translations, including its
structure-preview title and recipe category. Active resource-pack
translations retain priority.

## Processing recipes

| Grade | Voltage | Previous-grade feed (mB) | Additional input | Guaranteed water output (mB) | Other output |
| --- | --- | ---: | --- | ---: | --- |
| 1 | HV · 480 EU/t | 100,000 raw water | — | 90,000 filtered water | — |
| 2 | HV · 480 EU/t | 1,000,000 | 100 mB ozone | 900,000 ozonated water | — |
| 3 | EV · 1,920 EU/t | 10,000,000 | 100,000,000 mB polyaluminium chloride | 9,000,000 flocculated water | 100,000,000 mB flocculation waste solution |
| 4 | IV · 7,680 EU/t | 100,000 | 100 mB hydrochloric acid | 90,000 pH-neutral water | — |
| 5 | LuV · 30,720 EU/t | 100,000 | 500,700 mB liquid helium and 24,900 mB helium plasma | 90,000 temperature-treated water | 525,600 mB gaseous helium |
| 6 | ZPM · 122,880 EU/t | 100,000 | 100 of each of the ten native colored glass lenses, reusable | 90,000 electrically equilibrated water | — |
| 7 | UV · 524,288 EU/t | 100,000 | — | 90,000 degassed water | — |
| 8 | UHV · 2,097,152 EU/t | 100,000 | 100 up-quark catalysts, 100 down-quark catalysts and 28,800 mB quark-gluon plasma | 90,000 baryonic perfection water | 200 unaligned catalysts and 100,000 mB stable baryonic matter |

- Grade 1 picks the raw-water-only native path. Grade 2 bills the native
  ozone charge and skips the ozone stockpile and higher-grade boosters.
- The initial grade 3 shortcut uses the native 100% threshold of ten
  100,000 mB doses. The 100-fold batch requires fluid storage to supply the
  flocculant and receive the waste.
- Grade 4 scales the initial single positive acid increment 100-fold and
  returns neutral water without pH management.
- The initial grade 5 shortcut models three optimized native heat cycles. Starting from 298
  and then 9, plasma charges of 81, 84 and 84 mB can reach 10,001.
  Each 1,669 mB liquid dose can cool from 10,001 to 9 with favorable
  per-step rolls. The scaled shortcut uses 100 such sets of charges and
  returns the corresponding gaseous helium.
- Grade 6 keeps the full lens set required by the original color sequence.
  Grade 7 picks the native empty-reagent case. Grade 8 fixes the two
  randomly selected catalyst types to up and down and retains each
  native conversion product.

## Assembler acquisition

| Output | Inputs | EU/t | Base ticks |
| --- | --- | ---: | ---: |
| 8 Liquid Sterilizing Filter Casings | 4 filter casings, 8 activated carbon filter meshes, 8 titanium foils, 1,000 mB chlorine | 1,920 | 200 |
| 1 Water Purification Plant controller | 1 EV machine hull, 4 Liquid Sterilizing Filter Casings, 4 EV pumps, 2 EV motors, 2 EV sensors, 4 EV circuits, 4 large stainless-steel fluid pipes, 576 mB soldering alloy | 1,920 | 400 |

The controller and recipe type use the existing native registry windows.
The eight processing recipes use the existing recipe batch discovery.
Both assembler recipes use the central acquisition provider, including its
native recipe-manager and input conflict checks.

## Verification

The IDEA MCP Java 21.0.5 online clean build and production remap passed.
The build also ran the existing recipe-discovery and native cross-recipe
verification tasks. The production archive passed CRC checks. Its pattern
matched all 43,400 input blueprint cells after the documented symbol
substitutions. All 24 service faces have open space in front. The
production archive contains the controller and recipe providers, both
locales and the filter casing texture. Formation, EMI display and recipe
execution in the game remain unverified.

The revised clean build and production remap passed all 21 tasks.
The production bytecode contains the eight native voltage values, the
scaled reagent and output quantities, and the native Space Station
renderer textures. The packaged structure pattern matches the archived
blueprint resource. The installed JAR in the reported client had the
translation entries, but the aggregate resource cache lacked them.
The service tooltip also has a readable fallback.

The dry-base revision passed the same IDEA Java 21 clean production build.
The packaged pattern differs at exactly 1,400 bottom-layer positions.
Archive checks confirmed the bilingual title, client language hook and
attribution. In-game verification of the new client language path is pending.
