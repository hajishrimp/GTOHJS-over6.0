# GTOHJS 6.0-dev4 release report

## Release

Target release: `6.0-dev4-for-gtocore-0.6.0-dev33`.

The GitHub package contains the production GTOHJS JAR, the complete
`chapters/` template directory and the installation guide. Players replace
the task chapter manually when they want to adopt the latest template.

## Player-visible changes

### Fix

- Corrected the Platinum Refining Matrix EMI category title from the raw
  `gtceu.platinum_refining` key to the localized `Platinum Refining` /
  `铂系精炼` name.
- Fixed the derived Hyperdimensional Biochemical Factory input validation
  startup crash.
- Fixed cross-recipe execution-budget overflow at high parallel and thread
  settings.
- Kept the Large Petal Apothecary and crafting paths on Botania's canonical
  `botania:fluix_mana_pool` item.

## Packaging

- Production JAR: `build/production-libs/gtohjs-6.0-dev4-for-gtocore-0.6.0-dev33.jar`.
- Release ZIP: `gtohjs-6.0-dev4-for-gtocore-0.6.0-dev33.zip`.
- The JAR is remapped for the dev33 production runtime; development classes
  and unrelated caches are not packaged.

## Verification

The Java 21 online clean build and `remapDev33Production` pass with the
existing regression checks. The production JAR is checked for version
metadata, ZIP integrity, Java 21 class files, the corrected EMI language
keys and the absence of bundled task files. Client menu and saved-world
acceptance remain separate from this packaging result.
