# Third-round Kotlin migration

The first increment migrated the 12 handwritten method-mode providers, the
fragment-world recipe table, the generated-source runtime helpers, and the
ME pattern-buffer configuration. The second increment migrated the recipe
catalog, scanner, Large Petal Apothecary recipe type, and three compatibility
adapters. The third increment migrated the 26 Java registration classes in
`bootstrap`. The final increment migrated 81 more sources from `gtl`,
`item`, `machine`, `adaptivenet`, and the handwritten recipe helpers.
The generated Reactor Core recipe and four recipe source interfaces remain
Java. The Forge entrypoint, mixins, registry holders named in the review,
and wildcard language annotation holder also remain Java.

## Discovery and Java compatibility

- The Kotlin scanner reads the separate compiler output directories in
  development. `GTRecipeBatchSource` anchors the Java directory and
  `RecipeSourceDiscovery` anchors the Kotlin directory. Packaged discovery
  reads the mod JAR and retains the Forge mod-file fallback.
- Collect direct class names once in binary-name order and ignore nested
  classes. A provider uses a public no-argument constructor when available.
  Otherwise a singleton needs its own public static final `INSTANCE` field
  of the exact provider type. A constructor that throws retains its cause.
- The catalog exposes its Java and ASM entry points through synchronized JVM
  static methods. The early, late and material builder/save windows use the
  same injected calls. The catalog accepts a nullable save result and reports
  null and DUMMY recipes through its original validation. Material sources
  still decide eligibility for nullable material inputs.
- Acquisition, Distorter, biochemical, and fragment-world recipe data retain
  the same values and order. The existing recipe code still verifies the
  native source families, final identities, recipe I/O, and acquisition
  conflicts.

## Petal Apothecary and compatibility

The proxy recipe type keeps its native converter override, public JVM
constants, synchronized methods, and separate client recipe-manager accessor.
It still validates the output stack, appends the Botania reagent, and refreshes
the GT recipe category before rebuilding representative recipes.

The three compatibility objects keep static Java entry points. Petal reagent
access and category removal still cache the reflected methods by class.
Client cache replacement keeps identity-based removal of previously injected
entries and completes the reflection before replacing the cache. The native
radiation timer read still uses the primitive `int` VarHandle descriptor.

## Bootstrap registration

The Kotlin registration objects keep their original JVM class names, static
methods, public fields, and synchronization. The four static CoreMod entry
points retain their existing signatures. The central coordinator preserves
the recipe type, machine, and AE registration order and the load-complete
validation and installation order.

The ME assemblies, pattern buffers, and thermal and intake hatches continue
to publish definitions through the existing `RegistrationSlot`. The private
definition groups use Kotlin data classes. The 17 public nested state enums
retain their binary names and values. Their registrars retain their existing
retry, validation, and failure reporting paths. GTL registers the same
machines and recipe types through the original bootstrap calls.

## Item drafts and wildcard buffers

The item editors retain the Java draft format, recipe ID validation, and
structure tag schema. Structure selection uses explicit role identifiers,
and the machine settings use data-class copies followed by normalization.
`DraftIdentity` keeps record accessors through `@JvmRecord`.
`StructureSnapshot` retains its constructor, accessor descriptors, value
semantics, and defensive collection copies. Its Kotlin implementation is
an ordinary JVM class, which changes the result of record reflection.

The wildcard buffer retains its request/cache distinction, push invalidation,
per-source routing, and local input map for each search. The native toolbox
implementation runs through a JVM super-method handle after the custom row
is added. The existing wildcard tests exercise the queue, routing,
cache limits, automatic recipe selection, and push changes.

## Configuration and migration boundaries

The pinned Configuration 3.1.0 uses `Class.getFields()` and stores its config
instance in a final holder field. The Kotlin configuration and its two
section classes keep public no-argument constructors and seven public
configurable fields. The fields use `@JvmField` and explicit `@field:`
annotations with their existing names, defaults, ranges, and restart
rules. The synchronized holder registers the configuration on first use.
The ordinary instance getter reports a missing value with an
`IllegalStateException`.

The pinned GTCEu annotations `SaveToDisk` and `SyncToClient` have runtime
retention and Java `FIELD` targets. The migrated machine properties use
`@field:` and retain their original names, descriptors and modifiers.
`MachineFieldContracts` checks the declared field inventory and effective
annotation parameters at Forge load complete. The Java baseline has
40 distinct fields and 52 annotation instances across 11 classes. The
subclass and member comparison also checks that formerly open classes
and overridden methods stay open. The four Java provider interfaces
keep their 12 JVM default methods.

## Source share and verification

Counting physical Java and Kotlin source lines under `src/main`, the first
increment reached 3,495 Kotlin lines out of 23,764 (14.7%). The second
reached 4,298 of 23,640 (18.2%) across 40 Kotlin files. The third reached
8,293 of 23,763 (34.9%) across 66 Kotlin files. The final source tree
has 148 Kotlin files and 20 Java files. Kotlin accounts for 24,107 of
25,069 Java and Kotlin source lines (96.2%).

Verification covers mixed-directory discovery, Kotlin singleton versus Java
constructor selection, rejection of invalid singleton fields, propagation
of constructor failures, recipe data comparisons, static JVM descriptors
and configuration field annotations.

The first Java 21.0.5 online IDEA clean build verified the 12 Kotlin
singleton providers, generated Java provider, seven configuration fields,
and three public configuration constructors. The second clean build ran
the same discovery checks and verified all 17 CoreMod call descriptors and
their static synchronization, the petal override, and the native radiation
timer descriptor. The packaged CoreMod script matches its source.

The third online Java 21 IDEA clean build passed in 35 seconds. The
packaged bootstrap classes retain 151 public members and their descriptors,
17 state enums, four CoreMod call targets, and the original sequence of
74 registration, validation, and installation calls. The packaged
machine-registration and vacuum-cover CoreMod scripts match their sources.

The final online Java 21 IDEA clean build passed with every configured
verification task. The packaged ABI comparison matched 696 existing
public and protected members from the final migration. Both packaged
CoreMod scripts match their sources and all 45 checked static call sites
resolve to the expected descriptors. All 40 persisted and synchronized
field contracts match the preceding Java JAR.

In-game acceptance still covers client and dedicated-server registration,
structure formation, gameplay recipe loading, and opening and resaving
existing machine data.

## IDEA inspection follow-up

On the post-migration working tree, IDEA reported removal-level errors
for 72 resource ID constructors and the Forge loading-context getter.
Two Java test entry points accounted for 16 more errors by reading
Kotlin `internal` declarations across the main and test modules.

Resource IDs use `ResourceLocation.parse` or `GTOHJS.id`, including the
generated Java recipe drafts. Forge 47.4.20 supplies the mod loading
context through the public mod constructor. The large petal
apothecary reads the Botania recipe type through the Forge recipe-type
registry and retains the reflected field fallback.

The Gradle safety check keeps its class name and assertions. Its Kotlin
test code can access main-module internals through the existing friend
module, and the discovery fixtures still exercise Java constructors
and Kotlin singletons. Both recipe draft writers share Java literal
escaping with the previous UTF-16 behavior.

The ME stocking assembly again returns no storage when its grid is
missing, so item and fluid handlers can decline matching safely. The
recipe directory preserves validation of missing items and fluid
entries. Collection types and nullable values at Java boundaries
reflect their existing contracts, including immutable snapshots.

After the clean build regenerated the Forge classpath, IDEA inspected
the 178-file Java, Kotlin, CoreMod, and Gradle scope and reported zero
errors. The Java 21.0.5 online clean build through IDEA finished in 17 seconds
with all 15 tasks executed. Recipe discovery and draft validation,
optimization contracts, 72,013 mana transfer assertions, and 73,813
steam budget assertions passed. The resulting JAR contains the Forge
loading-context constructor, the matching CoreMod resources, and all
45 checked CoreMod static call descriptors.

The Kotlin compiler reports two compatibility warnings. The pinned
Minecraft block-entity builder accepts the legacy missing data-fixer
argument under an inaccurate nullability annotation. The pinned
LDLib label setter disables the default shadow for the thermal
control display. Both behaviors still use the existing dependency
entry points. This follow-up verifies source, build, and package
behavior. Client and dedicated-server acceptance are pending.
