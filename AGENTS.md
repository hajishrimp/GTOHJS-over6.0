# GTOHJS dev33 Development Rules

Read this file and `AGENT.md` before each development run. Open this repository
root directly as the standalone IDEA and Gradle project. Read its
`README_EN.md`, `docs/README_ZH_EN.md`, `docs/DEV33_ADAPTATION.md`, and
`docs/READ_INDEX.md` before source changes.

- The active addon target is GTO 0.6.0-dev33. Keep addon source and build
  outputs inside this repository root.
- Use local ignored dependencies and compile reference documented in
  `libs/README.md` and `docs/DEV33_ADAPTATION.md`. Never commit or upload
  third-party dependency JARs.
- Use Java 21, allow Gradle network access, and run
  `./gradlew clean build remapDev33Production -Pdev33ModsDir=libs/dev33 -Pdev33ReferenceDir=libs/dev33-reference --console=plain` through IDEA MCP.
  Stop on dependency or network failure. Do not use offline mode.
- Write source and documentation changes using Codex client patches. Keep
  registries, save IDs, recipe identifiers and verified behavior stable.
- Update English development notes, the bilingual README, and read indexes
  with behavior changes. Keep build, package, deployment and client evidence
  distinct.
- Do not deploy, launch a client, publish, commit or push unless the current
  request explicitly authorizes that action.
- Keep local dependency paths in ignored `local.properties`.
  Never publish credentials, local paths, caches, logs or client artifacts.
