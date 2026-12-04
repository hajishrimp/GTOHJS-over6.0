# Safety and maintainability review remediation

This change applies the 2026-11-21 review to the GTOCore 0.5.6-beta addon.
It keeps the existing native registry windows, IDs, and save formats.

[The second-round review](review_2026-11-21_round2.md) supersedes the
configuration, cache, lifecycle, and compatibility details changed below.

## Adaptive network

- Terminals, hatches, and the network map use one team lookup. The pinned
  GTMThings returns the player's UUID when they have no team. The addon also
  falls back to that UUID if a lookup returns null.
- Input transfers bound the request by available energy, the transfer rate,
  and remaining buffer capacity. The amount credited stays within the same
  capacity even when the buffer approaches the signed long limit.
- Templates with no positive voltage are unusable. An empty template family
  logs a compatibility warning and remains unavailable. The dump skips
  entries without an item registry ID, and frequency saves lock the registry
  for the entire snapshot.
- The scheduler removes hatches from older servers at startup and maintains
  its stop-event cleanup. The priority order remains unchanged.

## Recipe and structure drafts

- Each logical side holds its own pending recipe-editor selection. Opening
  the screen consumes that selection. The server discards pending selections
  on logout. LDLib cancels the opening when the UI factory returns null.
- An unavailable recipe type rejects a machine selection or save with a
  translated message. Fluid slots accept 1 to 1,000,000,000 mB. The amount
  action enforces the upper limit, and the phantom-slot setter also caps
  amounts from the native widget paths.
- The editor and the writer share one recipe-path validation rule. Both
  Java draft generators use the same Java string-literal escaping library.
  The structure exporter retains its stored role keys and omits player names
  from selection logs.
- Recipe discovery uses the Forge mod file when the class loader provides no
  usable code-source path. Both paths still scan the same recipe package.

## Wildcard pattern buffers and registrations

- The wildcard provider owns inventory, persistence, and publication.
  Dedicated classes own search, widgets, and language keys. The search
  keeps the existing source-slot catalyst maps and route checks. The two item
  blacklist grids share drawing code, and all three grids share layout code.
- The search uses the UID supplied by AE2 keys. A machine blacklist ignores
  unsupported recipe-type implementations. Tooltip labels skip unnamed
  recipe types. Searches with unnamed types bypass the shared cache because
  it restores types by registry ID.
- Four registration classes share the Kotlin registration slot. It publishes
  complete groups of definitions, suppresses reentrant calls, and retains the
  original exception for deferred load validation. Registration entry
  points, public state and definition accessors, and load checks remain in
  their owning Java classes.

## Dependency compatibility and diagnostics

- Native pattern adapters handle missing factories or candidate arrays.
  A fusion reactor whose supplier returns no appearance or pattern retains
  its native behavior. A missing boiler definition rejects the item as a
  boiler candidate.
- Radiation fuel access, client recipe display injection, and Petal
  Apothecary reflection use focused compatibility adapters. An unavailable
  private timer disables automatic hatch substitution and preserves native
  radiation results. Client
  recipe injection skips missing registration and reports ABI errors. Its
  identity set continues to track only the most recent injection.
- Routine recovery paths catch exceptions. The portable-cell migration
  attempts rollback before propagating errors to the caller.
  Client display injection handles linkage failures locally. Other errors
  can propagate through the reflection wrappers.
- The Kotlin logger keeps Forge's SLF4J route and removes the synchronous
  standalone log mirror. Strict JSR-305 handling applies only to annotated
  Java APIs at Kotlin call sites. Java source and unannotated APIs still
  require explicit guards.

## Verification boundary

Java 21.0.5 online `./gradlew clean build` passed through IntelliJ IDEA.
The draft ID and registration-slot checks passed alongside the existing
wildcard routing and queue, mana conversion, and steam parallel checks. The
production JAR contains the extracted classes and compatibility adapters.
Both localization JSON files parsed, and all 15 wildcard language keys
matched the baseline.

The build used the shared working tree, which also contained concurrent
Chemical Distorter recipe work. In-game UI, client recipe reloads, and
live ledger transfers remain unverified.
