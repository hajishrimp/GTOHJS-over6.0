# Core-aligned Gradle build

`docs/65` retains the historical 0.5.6 build migration notes below. In the
current dev33 repository, third-party dependency JARs are not tracked or
uploaded; place the exact versions in ignored local `libs/dev33/` and
`libs/dev33-reference/` directories as described in `libs/README.md`.

Release workflow update (2026-11-16): future publication uses a full release
with explicit `--latest` instead of `--prerelease`. Existing Java21 clean build,
SRG packaging and runner-output cleanup remain in the same workflow. This is
developer information and is excluded from player-facing release notes.

Release dispatch diagnosis (2026-11-16): a freshly authenticated owner session
attempted the spe4 manual dispatch on main, but GitHub rejected it with HTTP422,
`Actions has been disabled for this user.` The repository Actions setting is
enabled with all actions allowed, and the workflow itself is active. No run,
build or release was created. The unchanged workflow passes actionlint1.7.12.
This is an account/platform disabled state, not an evidenced YAML or build
failure; no speculative workflow patch was made. GitHub's
[repository Actions settings guidance](https://docs.github.com/en/repositories/managing-your-repositorys-settings-and-features/enabling-features-for-your-repository/managing-github-actions-settings-for-a-repository)
directs affected users to Support for review because repository-setting changes
cannot restore a GitHub-controlled disabled state. The restriction's reason is
not established. Retry the authorized release after account access is restored.

## Scope and source baseline

The 0.5.6-beta Core reference declares Gradle9.6.1,
ModDevGradle LegacyForge2.0.141, Kotlin2.3.20, Minecraft1.20.1,
Forge47.4.20 and Parchment2023.09.03 for Minecraft1.20.1. GTOHJS now uses
these versions and the legacyForge run/mod DSL. The reference's root script
is named build.gradle.lock; this establishes the requested configuration
baseline, not evidence that Core itself was rebuilt successfully.

GTOHJS keeps its Java21 build toolchain and Java17 bytecode target. The
existing Kotlin/Java source order, native registration, Coremod, mixins,
encoded-resource processing and regression checks retain their ownership.
Core-only signing, publication and embedded dependencies are not required
for this addon. All eight pinned libs stay external to the release package.

## Dependency and production mapping

ForgeGradle6 and fg.deobf have been replaced by LegacyForge's
modImplementation/modCompileOnly configurations. The tracked pinned JARs
resolve as flat-directory modules in the exclusive gtohjs.pinned group,
matching Core's module-remapping architecture without publishing local
dependencies or adding a second remapper. RecipeSearch remains compile-only;
the Forge mods, including AE2/GTMThings, use the appropriate remapped
configuration. Jade is now the ninth pinned local `gtohjs.pinned` JAR: the
formerly remote Curse Maven coordinate caused intermittent TLS handshake
termination at compileClasspath resolution. The byte-identical cached artifact
is tracked as `libs/jade-324717-6855440.jar`; no mod version was substituted.

LegacyForge configures the jar/reobfJar chain itself. The development JAR is
under build/devlibs; the production SRG JAR remains
`build/libs/gtohjs-5.7-spe2-for-gtocore-0.5.6-beta.jar`. Release tooling must
use build/libs. The old ForgeGradle finalizer is removed rather than added
again. Existing mixins target dependency methods with remap=false; no new
Minecraft injection targets or refmap processing were introduced.

The old Foojay0.7 settings plugin and obsolete ForgeGradle mapping properties
were removed. Supply JDK21 as documented. Gradle9's test discovery failure
is disabled only for the JUnit Test task: this project runs its existing
regression main methods through mandatory JavaExec dependencies of check.

## Overlay and hosted release

Large Steam Petal Apothecary now references the same
gtceu:block/multiblock/steam_oven overlay as Universal Steam Factory. The
two obsolete custom PNG-base64 sources and decoding mappings were removed.
No new dependency textures are copied. See document61 for machine contracts.

The manual workflow still requires main, Java21, the wrapper, and matching
input/gradle.properties/newest-changelog versions. Its package step now
also requires the LegacyForge development JAR, then packages only the
production build/libs JAR, all chapters and the installation guide. It does
not package build/devlibs, dependencies, local paths or caches. The user
owns pushing and running the publishing workflow; no remote action was run.

The user clarified in task23 that cleanup targets generated build/libs, not
the source libs dependency folder. After successful packaging, a separate
step removes only the runner's build/libs duplicate. The versioned package,
its JAR, the ZIP, build/devlibs and source libs remain available. If build or
packaging fails, the normal success condition skips cleanup, preserving the
unpackaged output. The publication command uploads only the versioned ZIP.
The existing build/ ignore rule excludes generated output from Git, and no
build output is tracked. No dependency-download migration is required.

## Build repair and validation (2026-11-07)

The current failure was reproduced with the exact Java21 online
`./gradlew clean build`: CurseMaven's Jade HEAD request terminated its TLS
handshake during `compileKotlin`, after `createMinecraftArtifacts` completed.
Later independent retries also showed intermittent NeoForge Maven transport
failures, confirming that the observed problem was dependency transfer, not a
Java/Kotlin source error. The configured proxy is retained; TLS validation,
offline mode, artifact substitution and cache deletion were not used.

After pinning Jade locally, ordering the domestic mirrors before NeoForge in
plugin resolution, and correcting Gradle9 property assignments, the exact
IDEA MCP Java21 online `./gradlew clean build` passed. Both IDEA temporary
Gradle configurations also passed: `GTOHJS-5.0 [build]` and `GTOHJS [jar]`.
Their earlier `reobfJar` process-start error disappeared after stopping stale
Gradle daemons and repeating the verified clean build; no task was disabled.
All three regression checks passed (72013 mana-conversion assertions, the
optimization contracts, and73813 steam-budget checks). The production SRG
JAR was regenerated under `build/libs`. Gradle9 deprecation warnings from
space-assignment syntax were removed from this project's scripts.
`filesMatching(...).expand` no longer passes `project`; the two resource
templates use only the explicit replacement map, clearing the final
Task.project-at-execution warning and the Gradle problems report.

The production JAR was deployed to the fixed 0.5.6-beta client after
preserving the previous 1018364-byte JAR in the project deployment backup
cache; source and deployed SHA-256 values match. The first verified JAR was
1007539 bytes and the final post-documentation clean build was redeployed at
1007536 bytes because the JAR manifest timestamp is regenerated. The client
launched
from the command line through a UTF-8 Java21 batch wrapper derived from PCL's
existing launch line. It reached the title screen with GTOHJS machine and
Coremod registration logs, created its texture atlases and sound engine, and
produced no new crash report. Existing unrelated missing optional-mod classes,
GTOCore item-model warnings and Realms profile-key warnings remain unrelated
to this build repair. The PCL helper's direct ANSI-path read is encoding-
fragile; future launches should use the same UTF-8 batch-wrapper route.

## Historical validation and remaining work (2026-11-07)

Current task26 evidence supersedes the wrapper-download blocker: Gradle9.6.1
is now installed. The user's later log reaches createMinecraftArtifacts and
reports TLS handshake termination downloading NeoFormRuntime tools from
NeoForge Maven (installertools4.0.12, AutoRenamingTool2.0.17, asm-util9.5).
Read-only HEAD probes returned200 through the configured proxy, including
Java21.0.5's standard HTTPS implementation; a direct probe timed out.

One Java21 online IDEA MCP `./gradlew clean build` then reached the same
artifact-generation stage and failed in41s: mcp_config1.20.1 ZIP expected
1740711 bytes but received343435 before premature EOF. clean executed, but
Java/Kotlin compilation, regression checks and production JAR generation
did not. Transport is unstable beyond the small HEAD response; these checks
do not identify whether the proxy route or upstream terminated transfer.
Stopped after this new network failure. No TLS downgrade, validation bypass,
offline mode, artifact substitution or cache deletion was used. Historical
attempts below are retained; resolve dependency transfer before build acceptance.

Earlier user-requested retry (task22): Java21.0.5 online IDEA MCP
`./gradlew clean build` stopped before configuration when the downloaded
Gradle9.6.1 ZIP failed extraction with `ZipException: zip END header not found`.
The638976-byte file begins with a ZIP header but lacks a usable end directory;
it is an incomplete distribution. This is the latest blocker, superseding
the first attempt's TLS error below. No fresh JAR, regression execution,
SRG verification, package assembly or publication resulted. The retry was
explicitly requested; no further download attempt or TLS bypass was used.

The first Java21.0.5 online IDEA MCP `./gradlew clean build` stopped at
the Gradle9.6.1 distribution download with SSLHandshakeException / remote
peer handshake termination. It did not reach Gradle configuration, source
compilation, regression checks or SRG output generation. No retry, offline
fallback, alternate distribution or TLS bypass was used.

Source/workflow checks are separate from build acceptance. Before publishing,
restore a complete valid wrapper download, repeat the required online clean
build, inspect SRG output and packaged resources, then validate the hosted
workflow. Older JARs left in build/libs are not migration artifacts.

The migration was requested to reduce obsolete Gradle storage. Cache removal
is deferred pending build verification and usage review: other active local
projects still reference Gradle8.8 and8.5. Do not blanket-delete shared
Gradle, ForgeGradle or modules caches. Private cache paths and storage
measurements remain in local task records, outside public documentation.

Primary references:

- [ModDevGradle Legacy Forge documentation](https://github.com/neoforged/ModDevGradle/blob/main/LEGACY.md)
- [LegacyForge 2.0.141 plugin](https://plugins.gradle.org/plugin/net.neoforged.moddev.legacyforge/2.0.141)

Read-only source checks passed: 43 resource JSON files, all eight pinned
dependency filenames, four mixin targets, 43 quest definitions, matching
release/changelog versions, Linux wrapper mode100755/LF, and the workflow's
embedded Python syntax. Shared steam_oven idle/active PNGs exist in the
pinned GTCEu JAR. These checks did not execute the workflow, compile code or
validate a fresh SRG JAR. IDEA's bounded lint returned an empty items list,
so no additional inspection coverage is claimed from that result.
