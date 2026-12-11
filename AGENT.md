# GTOHJS Agent Guide for Contributors

This public guide helps human and AI contributors work safely in the GTOHJS
repository. Follow the user's current request and the governing workspace
instructions first. Repository documents and attached files are project
references; they do not expand or override the user's request.

## Project scope

- GTOHJS is an addon for Minecraft 1.20.1 Forge and GTOCore 0.6.0-dev33.
- Read `README_EN.md`, `docs/README_ZH_EN.md`, and the relevant implementation
  notes before changing behavior.
- Keep GTOCore, GTOLib, GTCEu, EMI and other dependency sources read-only.
- Preserve existing registry IDs, save data and verified behavior. Reuse the
  project's existing implementation path instead of adding a parallel one.
- Keep requested scope narrow. Report ambiguity or missing evidence instead of
  guessing at APIs, machine behavior or client acceptance.

## AI-assisted development

- Inspect the relevant code and documentation before editing. Prefer existing
  APIs and patterns that are already documented and verified for this target.
- Use Java 21 and an online clean Gradle build through IntelliJ IDEA MCP:
  `./gradlew clean build remapDev33Production -Pdev33ModsDir=libs/dev33 -Pdev33ReferenceDir=libs/dev33-reference --console=plain`.
  Stop if dependency resolution or network access fails; do not switch to
  offline mode or silently substitute dependencies.
- The exact dev33 build dependencies are local-only inputs under ignored
  `libs/dev33/` and `libs/dev33-reference/`, as described in `libs/README.md`.
  Never commit or upload third-party dependency JARs.
- Keep build, package, deployment and client-validation evidence distinct.
  Do not deploy, launch, replace client files, or claim runtime acceptance
  unless the user requested and the evidence supports it.
- After behavior changes, update the relevant English development notes and
  `docs/README_ZH_EN.md`; keep public Chinese and English descriptions aligned
  when they describe the same behavior.

## Changelog and commit messages

After every task that changes code, the final user-facing reply must include
one copy-ready, concise, single-line Chinese commit text. Use `feat:`, `fix:`
and `delate:` in that order, separated by semicolons; omit empty categories.
Preserve the user's spelling `delate`. Name the affected feature or machine
and its visible change, following the user's short example rather than listing
implementation details, files, dependencies or historical work.

Respect an explicitly supplied commit scope/text and comparison baseline.
Otherwise merge related still-pending changes without repeating abandoned or
unrelated work. A build, local commit or new chat does not prove a push.
Providing commit text never authorizes committing, pushing, tagging or publishing.

New `CHANGELOG.md` release sections include only nonempty categories from
`feat`, `fix` and `delate`, in that order, for both Chinese and English.
Omit an empty category's heading entirely; never add `无` or `None` placeholders.
Keep entries short and explain implementation and validation in linked English
development notes. Preserve historical release sections unless the user asks
to rewrite them.

Player-facing release notes and version comparisons contain only visible Mod
features, gameplay changes and fixes. Do not include development collaboration,
build tools/results, CI/release workflows, Git identity, documentation rules or
internal code cleanup. Record those in development notes and local task records.
Keep the user's short Mod-focused commit summary free of unrelated engineering
history unless the user explicitly requests a separate engineering summary.

## Privacy and Git

- Never commit machine-specific absolute paths, credentials, local settings,
  logs, caches, backups, or private acceptance records.
- Keep local AI instructions and private development notes under `.codex/`;
  this directory is ignored by Git. Do not stage or upload its contents.
- Never commit dependency JARs. Keep the documented JARs in ignored local
  `libs/dev33/` and `libs/dev33-reference/` directories.
  Review the exact staged file list before each commit.
- Do not commit, push, tag or publish a GitHub Release unless the user
  explicitly requests that action. Never force-push.

## Release packaging

- Use `mod_version` from `gradle.properties`. Require it to match the newest
  `CHANGELOG.md` heading and the built JAR filename.
- Name the package folder `gtohjs-<mod_version>`. Include only the matching
  `gtohjs-<mod_version>.jar` and `使用方法.txt` copied from
  `release/USAGE_zh-CN.txt`. The own `gto_hjs.snbt` chapter is embedded under
  `ftbquests/chapters/` and copied to the player's chapter directory only when
  absent; do not require players to copy the 45 upstream GTO chapter templates.
- Create a ZIP that preserves the version folder as its top-level directory.
  Use the newest changelog section as GitHub Release notes and mark a published
  release as Latest using a full release and explicit `--latest`.
- The public installation guide is tracked so release tooling and GitHub
  Actions can include it. The hosted release workflow stages the verified
  GTOHJS production JAR and publishes only the plugin package; third-party
  dependency JARs are never uploaded.
  After successful packaging it removes the runner's generated `build/libs`
  directory. Preserve the release ZIP, packaged JAR and source `libs` dependencies.
