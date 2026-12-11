# Build Dependencies

The dev33 build uses these exact pinned compile/deobfuscation JARs in
`libs/dev33/`. The release workflow builds with
`-Pdev33ModsDir=libs/dev33 -Pdev33ReferenceDir=libs/dev33-reference`.
They are not copied into the GTOHJS release ZIP; the target dev33 modpack
supplies runtime dependencies. Keep these exact filenames aligned with
`build.gradle`.

> [!WARNING]
> This project contains AI-generated or AI-assisted code and documentation. Dependency names and compatibility constraints must be independently reviewed before building or redistributing the project.

The manually started GitHub Actions workflow retains these source `libs`
dependencies. After copying the production JAR into the versioned package and
successfully creating the ZIP, it removes only the runner's generated build
outputs. It uploads the release ZIP; the packaged JAR and source dependencies
remain. The generated `build/` tree is ignored by Git by default.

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

The `gtocore-dev33-compile-reference-26.11.10.jar` in
`libs/dev33-reference/` is the separate production-remap compile reference.
It must remain version-matched to the runtime GTOCore JAR.

The build resolves the dev33 files through the exclusive `gtohjs.dev33`
flat-directory repository. LegacyForge's `modImplementation` and
`modCompileOnly` configurations remap the Forge mods; RecipeSearch uses
ordinary `compileOnly`. Runtime copies are supplied by the GTO installation.
Do not substitute nearby versions without auditing the GTOCore API and
production remap boundary. See `docs/65_core_aligned_gradle_build.md` and
`docs/DEV33_ADAPTATION.md` for the current build contract.

The project license file describes GTOHJS source and original assets. Each
bundled dependency remains subject to its upstream license and terms.
