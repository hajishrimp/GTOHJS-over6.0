# Complexity and unused-file review

## Findings and narrow cleanup (2026-11-07)

The initial inventory after task65's two custom flower-overlay removals had
155 production Java/Kotlin files, three regression entry-point files, two
Coremod scripts and 17 plain structure patterns plus one compressed pattern.
Java/Kotlin sources span native registration, machine runtime, adaptive energy,
recipe providers, tools, client rendering and integrations. File count alone
does not establish duplicate behavior.

Removed in this review:

- `gtl/PatternOrderMethods.java`: no references in Java/Kotlin, Coremod,
  configuration or dynamic-loading paths. Document49 already replaced its
  buffer-mode/recorded-recipe veto with native controller selection; the
  current OrderAwareElectricMultiblockMachine constructor does not invoke it.
  Removing this obsolete helper also removes its unused Failure/Decision types.
- `mixin/GTOHJSMixinPlugin.java` and its JSON plugin entry: the class only
  logged onLoad; its other callbacks used default/no-op behavior. The four
  explicit mixins remain in the config. No fallback registration or live
  proxy-output mixin is removed.
- The custom advanced-intake overlay PNG and matching animation metadata:
  both intake definitions reference Core's block/machine/part/intake_hatch.
- The legacy thermal overlay_front_emissive PNG and animation metadata:
  ElectromagneticThermalControlRenderer renders only ordinary front sprites
  and native side thermometers. The active ordinary animation is retained.
- Two jar-copy blocks for absent LICENSE_ASSETS.md/THIRD_PARTY_NOTICES.md:
  neither source file exists in this repository. These were no-op copies;
  the existing LICENSE and public attribution/license-boundary documents remain.

This review removes six files (two Java files and four resource files).
Together with task65, eight obsolete source/resource files are removed.
Production Java/Kotlin files decrease from155 to153; the two Java deletions
remove141 nonblank lines. Runtime registry IDs, recipes, structures, save data,
event subscriptions and the four explicit mixins retain their owners.

## Files deliberately retained

The single-reference recipe classes are discovered by RecipeSourceDiscovery
under com.gtohjs.recipes. GeneratedStemCellsRecipe and GeneratedReactorCoreRecipe
are active providers, not unused generation output. The three client classes
use Forge EventBusSubscriber/SubscribeEvent discovery. The regression classes
are launched by Gradle JavaExec tasks. Removing them based on direct-call
counts would silently remove behavior or verification.

OrderAwareElectricMultiblockMachine is small but centralizes the native
CrossRecipe constructor contract used by four registrations. Keeping that
wrapper avoids four copied constructor expressions. Per-machine registration
classes retain distinct structures, capabilities, IDs and validations; merging
them into one large registry would hide those differences rather than remove
the work they perform. Client-only classes preserve distribution boundaries.

## Remaining opportunities

The largest nonblank files are MESuperWildcardPatternBufferPartMachine(1164),
MultiblockStructureGeneratorBehavior(996), the main Coremod script(991),
GTOHJSRecipeEditorBehavior(675), MEStockingInputAssemblyPartMachine(633), and
CustomCraftingRecipeRegistration(595). These are inventory measurements, not
proof that those files are dispensable. FragmentWorldCollectionRecipeData's
510 lines primarily hold recipe data; shrinking it would not necessarily
reduce implementation complexity.

Focused follow-up candidates are shared row/page construction in the two
Scrollable mode configurators, and common final-table/IO validation across
recipe registrations. Existing RowSnappingScrollGroup and RecipeSourceCatalog
should remain the reuse points. Any extraction should remove net duplicated
logic, preserve special mode synchronization and lifecycle contracts, and
pass the online clean build before further changes. No new abstraction or
behavioral rewrite was introduced during the blocked build migration.

## Verification boundary

Static reference/configuration/resource checks and whitespace validation are
recorded separately from compilation. They passed for43 resource JSON files,
eight pinned dependencies, four retained mixins,43 chapter definitions and
153 production source files. No deleted class/resource references remain in
active source/build wiring; both shared steam overlay PNGs exist in pinned
GTCEu. The workflow's Python syntax and version contract passed source checks.
The first Gradle9.6.1 download TLS failure and the latest user-requested
task22 retry's incomplete ZIP still block the required Java21 online IDEA
clean build (document65). No fresh production JAR, gameplay acceptance,
deployment or publication is claimed for this cleanup. Complete the build
before publishing.
