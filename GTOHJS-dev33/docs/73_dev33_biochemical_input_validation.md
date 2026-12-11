# Dev33 biochemical input validation repair

## Failure and implementation

The 2026-12-11 client failed during native recipe data loading with
`Native ingredient/chance/amount changed at 0`. The first addon caller was
`HyperdimensionalBiochemicalRecipes.accept`. The later incomplete-registration
exception came from that failed registration pass.

The pinned GTCEu `ContentList.trimLast(n)` retains the final n entries. A derived
biochemical recipe contains the original native inputs followed by one
nonconsumable machine marker. The previous `trimLast(1)` call selected the marker.

The validation now selects `recipe.itemInputs.range(0, inputCount)`, where
`inputCount` is the original source input count. The existing size check and
independent nonconsumable-marker check remain in the same registration path.
The native range operation preserves ingredients, amounts, chances, boosts and
roll units. Duration, EU/t, conditions, extensions and source recipe data retain
their existing validation.

## Regression and verification

`verifyBiochemicalInputSlice` runs through the Gradle `check` lifecycle. It
checks the compiled Kotlin consumer and executes the pinned native slicing
implementation for zero, one and three source inputs followed by a marker.
The fixture checks all five content values and reproduces the old final-entry
selection. The regression isolates the slicing API from game initialization.

The Java 21 online clean build and production remap passed with all verification
tasks. The production archive contains 525 entries, passes CRC and uses Java 21
class files. Its biochemical class invokes ContentList.range(II) and has no
trimLast reference. SHA-256:
df8b987c787bb4253966482c0f1b7d011b1843ae55cb2ba43e7d32a72048d194.

An isolated Java 21 client progressed beyond the previous recipe-data failure
point. Forge then stopped during mod construction because the unrelated
nolijium dependency threw an initializer NullPointerException. This run therefore
does not establish full menu or saved-world acceptance. Saved-world machine
processing requires a separate execution check.
