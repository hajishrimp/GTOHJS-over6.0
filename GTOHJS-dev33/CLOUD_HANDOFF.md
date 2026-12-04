# GTOHJS dev33 cloud handoff

This independent addon project targets GTO 6.0dev33. It starts from the
GTOHJS 0.5.6-era Kotlin refactor at `291fec1`. The current snapshot includes
work in progress and has no verified release JAR. The companion Core source
snapshot is in [GTOCore-dev33](../GTOCore-dev33).

## Build inputs

- Use JDK 21 and the Gradle wrapper in this directory.
- Set `GTOHJS_DEV33_MODS` to the original dev33 pack's mods directory.
  The build pins Forge 47.4.29, Core and GTOLib 26.11.10, GTM 26.11.26,
  and AE2 15.2611.17. Original Core build `ci-44079057929.1-1bd24fd111`
  has SHA-256 `cc61d446361de1f205b51f6aef66185750770b826e875db96db1ceeba7960c68`.
- To reproduce the latest compiler checkpoint, pass
  `-Pdev33ReferenceDir="$DEV33_REFERENCE_DIR"` to `./gradlew clean build`.
  Point the variable at the directory containing
  `gtocore-dev33-compile-reference-26.11.10.jar`. The last checked reference
  has SHA-256 `ad1ea7d711eb5403cf2c7b1fcbfe2c96dd20bb7ce78df3a05a378a386585eb89`.
  The additive Tiny source maps are in [compat](compat).
  Provision the pack inputs and the compile-only reference separately.

## Resume points

- A Java 21 online clean build reached `:compileKotlin` and reported 96
  diagnostics. The adaptive wireless grid accounts for 92. Four are
  unresolved `PortKind` references in the advanced generator array.
  Java compilation and client linkage remain pending.
- The adaptive wireless grid still needs the exact dev33 host identity
  and production bindings. The infinite storage unit retains its
  registry ID and the display name 无限无线能源塔存储单元.
- ME geometry and mode selection run through the addon Kotlin subclasses.
  Exact original-client declaration checks found 18 matching CoreMod
  targets; five old wireless tower and binding-tool targets remain open.
  Native fusion structure replacement and the old recipe editor's
  complete Java provider export remain pending.
- Verify original-client linkage before packaging. The compile reference
  applies two naming layers, while the client uses production names.

## JSON packaging measurement

Across 44 dev33 JSON resources, per-entry DEFLATE payload totals were
23,173 bytes for JSON and 24,040 bytes for equivalent CBOR. In the warmed
Java 21 ZIP read, inflate, and parse benchmark, the medians were 632.3 and
620.6 microseconds. The measured ranges overlapped. The project retains
Forge's JSON resource paths and formats.
