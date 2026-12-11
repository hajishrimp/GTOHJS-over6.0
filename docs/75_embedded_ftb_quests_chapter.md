# Embedded FTB Quests chapter

## Contract

GTOHJS owns one FTB Quests chapter, `chapters/gto_hjs.snbt`. The canonical
source remains in the repository root. During `processResources`, Gradle copies
that file to the JAR path `ftbquests/chapters/gto_hjs.snbt`; the source chapter
is not duplicated under `src/main/resources`.

The file is a clean chapter template. It contains quest definitions, tasks,
rewards, layout and dependencies, but no player completion or reward-claim
records. FTB Quests stores those records in world team data separately.

The other 45 files in `chapters/` are upstream GTO task chapters retained for
comparison and review. The addon does not install or replace those files.

## Runtime installation

`GTOHJS` calls `FTBQuestsChapterInstaller.installBundledChapter()` during mod
construction. The installer returns without touching the filesystem when the
`ftbquests` mod is absent.

When FTB Quests is installed, the installer targets
`config/ftbquests/quests/chapters/gto_hjs.snbt`. If that file already exists,
the installer leaves it untouched. If it is absent, the bundled clean template
is written through a temporary file in the same directory and moved into place.
This does not create, reset or modify any player progress. In a new world, the
HJS chapter therefore starts with no completed quests or claimed rewards.

## Release package

The player installs only the production JAR. The release package does not
require copying a `chapters/` directory. With FTB Quests installed, the clean
HJS chapter is created on first launch if the target file is absent; without
FTB Quests, the JAR leaves task configuration untouched.

## Verification

The `verifyBundledQuestChapter` Gradle check compares the packaged resource
bytes with `chapters/gto_hjs.snbt`, verifies the filename field, and rejects
missing or duplicate SNBT object IDs.

On 2026-12-12, Java 21 online
`clean build remapDev33Production` passed all 21 tasks, including the new
chapter check and the existing biochemical, cross-recipe, mana, optimization,
safety and steam verification tasks. The isolated installer check passed seven
assertions covering directory creation, clean-template bytes, temporary-file
cleanup and existing-file preservation. Production JAR inspection found one
SNBT entry at `ftbquests/chapters/gto_hjs.snbt`, byte-identical to the source.

Runtime installation into a fresh configuration, migration-free behavior in an
existing instance, and in-game chapter rendering remain separate
client-acceptance checks.

The dev5 JAR was deployed to the fixed
`GregTech.Odyssey-0.6.0-dev33` client on 2026-12-12 after confirming that no
Minecraft client process was running. The live `mods` directory contains only
the dev5 addon; the previous dev4 JAR is retained in the workspace deployment
cache for rollback. The HJS chapter was absent before launch, so the next
client start will exercise the clean-template installer.
