# GTOHJS dev33 cloud handoff

This independent addon project targets GTO 6.0dev33. It starts from the
GTOHJS 0.5.6-era Kotlin refactor at `291fec1`. The current snapshot includes
work in progress and has no verified release JAR. The companion Core source
snapshot is in [GTOCore-dev33](../GTOCore-dev33).

## Build inputs

- Use JDK 21 and the Gradle 9.8.2 wrapper, matching the dev33 Core snapshot.
  The Gradle daemon, LegacyForge tools, and Java and Kotlin compilers use JDK 21.
- Set `GTOHJS_DEV33_MODS` to the original dev33 pack's mods directory.
  The build pins Forge 47.4.29, Core and GTOLib 26.11.10, GTM 26.11.26,
  and AE2 15.2611.17. Original Core build `ci-44079057929.1-1bd24fd111`
  has SHA-256 `cc61d446361de1f205b51f6aef66185750770b826e875db96db1ceeba7960c68`.
- To reproduce the latest compiler checkpoint, pass
  `-Pdev33ReferenceDir=libs/dev33-reference` to `./gradlew clean build remapDev33Production`.
  The bundled [compile reference](libs/dev33-reference/gtocore-dev33-compile-reference-26.11.10.jar)
  has SHA-256 `ad1ea7d711eb5403cf2c7b1fcbfe2c96dd20bb7ce78df3a05a378a386585eb89`.
  The source and production maps are in [compat](compat). The remap task
  writes the mapped addon to `build/production-libs`.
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

The adaptive hatches and terminal use the dev33 energy port and UI APIs.
The infinite unit integrates with native provider registration and charge
release. Native fusion parallel hatches, the five-row steam factory mode
page, network catalyst matching and both Java export tools have dev33
integrations. The production addon passes static linkage against the original
Core, and all 28 CoreMod transforms and 57 injected addon call sites pass
bytecode verification.
See [the adaptation record](docs/DEV33_ADAPTATION.md) for the verification scope.

## Resume points

- Use a matching Core production remap for client testing. Repeat the
  production-linkage and transform checks after changing the addon or Core.
- The advanced generator array has zero array-specific wireless loss. The
  sealed native grid still applies its base transmission losses. See the
  [remaining behavior](docs/DEV33_ADAPTATION.md#remaining-056-behavior).
- Client world entry and release packaging remain pending.

## JSON packaging measurement

Across 44 dev33 JSON resources, per-entry DEFLATE payload totals were
23,173 bytes for JSON and 24,040 bytes for equivalent CBOR. In the warmed
Java 21 ZIP read, inflate, and parse benchmark, the medians were 632.3 and
620.6 microseconds. The measured ranges overlapped. The project retains
Forge's JSON resource paths and formats.
