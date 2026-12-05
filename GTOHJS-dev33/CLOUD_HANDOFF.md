# GTOHJS dev33 cloud handoff

This independent addon project targets GTO 6.0dev33. It starts from the
GTOHJS 0.5.6-era Kotlin refactor at `291fec1`. The current snapshot includes
work in progress and has no verified release JAR. The companion Core source
snapshot is in [GTOCore-dev33](../GTOCore-dev33).

## Build inputs

- Use JDK 21 and the Gradle wrapper in this directory. LegacyForge also
  uses a Java 17 toolchain to prepare its Minecraft dependencies.
- Set `GTOHJS_DEV33_MODS` to the original dev33 pack's mods directory.
  The build pins Forge 47.4.29, Core and GTOLib 26.11.10, GTM 26.11.26,
  and AE2 15.2611.17. Original Core build `ci-44079057929.1-1bd24fd111`
  has SHA-256 `cc61d446361de1f205b51f6aef66185750770b826e875db96db1ceeba7960c68`.
- To reproduce the latest compiler checkpoint, pass
  `-Pdev33ReferenceDir=libs/dev33-reference` to `./gradlew clean build`.
  The bundled [compile reference](libs/dev33-reference/gtocore-dev33-compile-reference-26.11.10.jar)
  has SHA-256 `ad1ea7d711eb5403cf2c7b1fcbfe2c96dd20bb7ce78df3a05a378a386585eb89`.
  The additive Tiny source maps are in [compat](compat).
  Provision the original pack inputs separately. The build uses the reference
  and the original Core on the compile classpath. It extracts the original
  wireless host declaration so the Kotlin adapter implements the exact
  production methods.

## Cloud checkpoint

The GitLab `hjs-workspace/gtohjs` tag
`6.0-refactor-for-gtocore-0.5.6-beta` resolves to `291fec1`. The Core JAR
from the official dev33 client archive matches the production hash above.
The compile reference from GitLab commit `cc87c63` also matches its recorded
hash. With these inputs, the Java 21 online clean build passed Kotlin and
Java compilation and the existing test and contract checks.

The adaptive hatches and terminal now use the dev33 energy port and UI APIs.
The infinite unit integrates with native provider registration and charge
release. The Forge SRG addon passed static linkage against the original Core
after a separate remap to Core's production names. All 25 CoreMod transforms
and 54 injected addon call sites passed verification.
See [the adaptation record](docs/DEV33_ADAPTATION.md) for the verification scope.

## Resume points

- Use a matching Core production remap for client testing. Repeat the
  production-linkage and transform checks after changing the addon or Core.
- The infinite storage unit retains its registry ID and the display name
  无限无线能源塔存储单元. In-world verification of forming, removing, and
  replacing the unit remains pending.
- ME geometry and mode selection run through the addon Kotlin subclasses.
  The five old wireless tower and binding-tool targets have been replaced
  with dev33 provider, limit, removal, release, and status targets.
  Native fusion structure replacement and the old recipe editor's
  complete Java provider export remain pending.
- In-game validation and release packaging remain pending.

## JSON packaging measurement

Across 44 dev33 JSON resources, per-entry DEFLATE payload totals were
23,173 bytes for JSON and 24,040 bytes for equivalent CBOR. In the warmed
Java 21 ZIP read, inflate, and parse benchmark, the medians were 632.3 and
620.6 microseconds. The measured ranges overlapped. The project retains
Forge's JSON resource paths and formats.
