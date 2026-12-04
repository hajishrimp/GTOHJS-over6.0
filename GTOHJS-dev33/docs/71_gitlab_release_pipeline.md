# Automated GTOHJS releases on GitLab

The old GTOCore 0.5.6-beta line uses GitLab CI/CD to build, package, and
publish player releases. GitHub Actions uses the same package preparation
script and retains its existing manual release workflow.

## Start a release

Use either of these entry points:

- Open **Build → Pipelines → New pipeline** on GitLab, select the default
  branch, and enter the complete `mod_version` as `release_version`.
- Push a GitLab tag named exactly after `mod_version` from a commit on the
  default branch. The version must end in `-for-gtocore-0.5.6-beta`.

The version must also match the newest heading in `CHANGELOG.md`. To verify
the build and download a temporary ZIP from a job, run a default-branch
pipeline with an empty version input. A default-branch push that changes the
GitLab configuration or files in `release/` also runs this verification.

## Published files

The Linux job runs a clean online Gradle build on Java 21. It installs
OpenJDK 17 alongside Java 21 for Forge's `createMinecraftArtifacts` task.
The versioned ZIP contains the SRG JAR, the complete `chapters/` tree,
and `使用方法.txt`. The newest changelog section supplies the player-facing
release notes.

The publish job uses GitLab's built-in job token to store the ZIP in the
Generic Package Registry and create a Release for the built commit. The
Release provides a versioned asset and a fixed download path
(`/-/releases/permalink/latest/downloads/gtohjs.zip` for the latest Release).
Retrying the publish job reuses the uploaded ZIP for the same source commit.
A conflicting existing tag or Release stops publication.
