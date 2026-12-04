# GTOCore dev33 source snapshot

The Core source baseline is upstream commit
`1bd24fd111ea45be837c1f3062f8485cd9bfd44f` for pack `0.6.0-dev33` and
Core `26.11.10`. Recovered GTOLib is part of the main source set under
[`src/main/java/com/gtolib`](src/main/java/com/gtolib).

The GTOLib directory contains 1,083 Java files. Its offline recovery accounted
for 1,644 class entries, including nested, synthetic, and anonymous classes.
Original name fidelity and a successful clean compile remain open. The last
recorded Core source probe reached `compileJava` with unresolved types and
access diagnostics. The source snapshot is available for cross-reference
while continuing the GTOHJS dev33 port.

Open this directory as a separate Gradle project. The Java 21 build uses
the recovered plain source profile from `gradle.properties`. The six local
dependencies in `libs/` come from the matching dev33 workspace snapshot and
can be restored from the private handoff when needed. The local binary
analysis and original client inputs are managed in that handoff.

- `calculatoroverlay-1.0.2.jar`
- `fastcollection-1.2.jar`
- `gto-seal-runtime-1.0.jar`
- `gtoepp-1.0.1.jar`
- `Jade-1.20.1-Forge-11.13.1.jar`
- `jecharacters-1.20.1-forge-4.5.11-dev-shadow.jar`
