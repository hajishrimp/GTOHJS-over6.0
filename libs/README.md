# Build Dependencies

Third-party GTO, GTCEu, AE2 and support JARs are **not tracked or uploaded**
by this repository. The exact files belong in the ignored local directories
`libs/dev33/` and `libs/dev33-reference/`, or in a controlled CI dependency
directory supplied outside Git.

The required dev33 filenames are:

- `appliedenergistics2-forge-1.20.1-15.2611.17.jar`
- `configuration-forge-3.1.1-1.20.1.jar`
- `curios-forge-5.14.1+1.20.1.jar`
- `datasynclib-forge-1.20.1-26.11.2.jar`
- `extendedae-forge-1.20.1-1.26.1107.jar`
- `fastrecipesearch-1.20.1-26.8.4-forge.jar`
- `gtceu-1.20.1-forge-1.20.1-26.11.26.jar`
- `gtocore-forge-1.20.1-26.11.10.jar`
- `gtorenders-forge-1.20.1-26.10.5.jar`
- `gtoutils-forge-1.20.1-26.11.7.jar`
- `Jade-1.20.1-Forge-11.13.3.jar`
- `ldlib-forge-1.20.1-1.0.52.a.jar`
- `leanobject-1.20-26.11.1-forge.jar`

The production remap reference is the matching
`gtocore-dev33-compile-reference-26.11.10.jar` in the separate local
`libs/dev33-reference/` directory. It must remain version-matched to the
runtime GTOCore JAR. IDEA's Gradle import and the Gradle wrapper use these
local directories by default. The properties below override those defaults.

The repository ignores JARs and local dependency directories. A local build
can use:

```powershell
./gradlew clean build remapDev33Production `
  -Pdev33ModsDir=libs/dev33 `
  -Pdev33ReferenceDir=libs/dev33-reference
```

The release package includes only the GTOHJS production JAR, chapters and
installation guide. Third-party runtime JARs remain supplied by the target
modpack. Each dependency remains subject to its upstream license and terms;
never publish a dependency from this repository.
