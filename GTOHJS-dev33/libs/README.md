# Build Dependencies

Spe4 additionally resolves the compile-only Curios API
`top.theillusivec4.curios:curios-forge:5.14.1+1.20.1:api` from the official
Curios Maven repository. The client supplies Curios at runtime; it is not
bundled or an additional pinned source JAR. Equipped flash integration remains
optional when Curios is absent.

> [!WARNING]
> This project contains AI-generated or AI-assisted code and documentation. Dependency names and compatibility constraints must be independently reviewed before building or redistributing the project.

The following nine pinned JARs are tracked in this repository so GitHub Actions and contributors can run the same build without remote CurseMaven access. They are compile/deobfuscation dependencies and are not copied into the GTOHJS release ZIP; the target modpack supplies runtime dependencies. Keep these exact filenames aligned with `build.gradle`:

The manually started release workflow retains these source `libs` dependencies.
After copying the production JAR into the versioned package and successfully
creating the ZIP, it removes only the runner's generated `build/libs` folder.
It uploads the release ZIP; the packaged JAR and source dependencies remain.
The generated `build/` tree is ignored by Git by default.

- `appliedenergistics2-forge-1.20.1-15.267.4.jar`
- `RecipeSearch-1.3.jar`
- `gtmthings-forge-1.20.1-26.7.1.jar`
- `jade-324717-6855440.jar`
- `configuration-forge-1.20.1-3.1.0.jar`
- `ldlib-forge-1.20.1-1.0.50.jar`
- `gtceu-forge-1.20.1-26.7.3.jar`
- `gtocore-forge-1.20.1-0.5.6-beta.jar`
- `gtolib-forge-1.20.1-26.7.4.jar`

The build resolves these nine files through an exclusive `gtohjs.pinned` flat-directory repository. LegacyForge's `modImplementation` and `modCompileOnly` configurations remap the Forge mods; RecipeSearch uses ordinary `compileOnly`. The Jade JAR is the exact formerly remote `curse.maven:jade-324717:6855440` artifact, pinned locally to avoid unstable HTTPS handshakes during compilation. GTOHJS does not directly import GTMThings classes, but GTOCore's public machine ABI inherits `IBindable`, so javac must be able to resolve the matching GTMThings API. Configuration 3.1.0 supplies the same annotation-driven in-game config UI used by GTOCore. Runtime copies are supplied by the GTO installation. Do not substitute nearby versions without auditing GTOCore API and Coremod bytecode compatibility. See `docs/65_core_aligned_gradle_build.md` for the current migration and validation boundary.

The project license file describes GTOHJS source and original assets. Each bundled dependency remains subject to its upstream license and terms. In particular, `gtceu-1.20.1-1.8.0.jar` is not required by the current build and must not be added.
