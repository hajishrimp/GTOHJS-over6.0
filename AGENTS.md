# GTOHJS dev33 Development Rules

Read this file and `AGENT.md` before each development run. Open
`GTOHJS-dev33/` directly as the standalone IDEA and Gradle project. Read its
`README_EN.md`, `docs/README_ZH_EN.md`, `docs/DEV33_ADAPTATION.md`, and
`docs/READ_INDEX.md` before source changes.

- The active addon target is GTO 0.6.0-dev33. `GTOCore-dev33/` is a read-only
  reference. Keep addon source and build outputs inside `GTOHJS-dev33/`.
- Use the exact original dev33 pack dependencies and the compile reference
  documented in `GTOHJS-dev33/docs/DEV33_ADAPTATION.md`.
- Use Java 21, allow Gradle network access, and run
  `./gradlew clean build remapDev33Production --console=plain` through IDEA MCP.
  Stop on dependency or network failure. Do not use offline mode.
- Write source and documentation changes using Codex client patches. Keep
  registries, save IDs, recipe identifiers and verified behavior stable.
- Update English development notes, the bilingual README, and read indexes
  with behavior changes. Keep build, package, deployment and client evidence
  distinct.
- Do not deploy, launch a client, publish, commit or push unless the current
  request explicitly authorizes that action.
- Keep local dependency paths in ignored `GTOHJS-dev33/local.properties`.
  Never publish credentials, local paths, caches, logs or client artifacts.
