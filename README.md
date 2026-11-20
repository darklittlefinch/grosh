# Grosh

An Android app for tracking personal expenses and income.

## Project structure

Grosh uses a single Gradle module, `app`, with package-level separation for MVVM and Clean Architecture. All application code belongs to the `dev.emoritz.grosh` base package.

| Package | Responsibility |
| --- | --- |
| `application` | Application initialization and lifecycle |
| `data` | Storage, entities, and repositories |
| `di` | Dependency injection configuration |
| `domain` | Models and operation results |
| `ui` | Activities, Compose components, themes, and presentation data |

Packages are added to Git together with their source files. Empty package directories do not require placeholder files.

The current UI entry points are:

* `ui.activities.MainActivity` — enables edge-to-edge rendering and hosts the app theme.
* `ui.compose.MainComponent` — displays the app name in a root `Scaffold` and applies its system window insets. Includes light and dark theme previews.
* `ui.theme` — contains the existing theme, colors, and typography.

## Android configuration

* Minimum Android version: Android 8.0 (API 26).
* Compile and target SDK: API 37.
* Application ID and namespace: `dev.emoritz.grosh`.
* Language and UI: Kotlin and Jetpack Compose with Material 3.
* `MainActivity` requests portrait orientation in the manifest. On large screens, Android can override this request. Apps targeting API 37 cannot opt out of this behavior on Android 17; see the [Android platform documentation](https://developer.android.com/about/versions/17/behavior-changes-17#device-form-factors).

Dependency and project plugin versions are defined in [gradle/libs.versions.toml](gradle/libs.versions.toml). The Gradle Wrapper version and Gradle JVM criteria are defined in [gradle/wrapper/gradle-wrapper.properties](gradle/wrapper/gradle-wrapper.properties) and [gradle/gradle-daemon-jvm.properties](gradle/gradle-daemon-jvm.properties).

## Design system

Wrap app content in `GroshTheme`. It follows the system light/dark setting by default; pass `darkTheme = false` or `darkTheme = true` to select a theme explicitly. Dynamic wallpaper colors are disabled so the app uses its defined palette.

`Theme.kt` stays in `ui.theme`. Palette definitions live in `ui.theme.colors`, fonts and text styles in `ui.theme.typography`, corner shapes in `ui.theme.shapes`, and shared dimensions in `ui.theme.dimensions`. Color and typography extensions live together in `ui.theme.extensions`.

`LightColors.kt` and `DarkColors.kt` define the palettes. `GroshColors` provides named roles through `GroshTheme.colors`, including `screenBackground`, `cardBackground`, `listItemBackground`, `primaryText`, `secondaryText`, `accent`, `income`, and `expense`.

```kotlin
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.extensions.rowAmount

// Inside GroshTheme content:
Text(
    text = "+12 500,50 ₽",
    color = GroshTheme.colors.income,
    style = MaterialTheme.typography.rowAmount
)
```

Material 3 components receive a `ColorScheme` derived from the same palette. Theme selection is handled once in `GroshTheme`; components read colors without checking the active theme. Category colors are available through `GroshTheme.colors.categories`, for example `categories.blue.chartSegment`, `categories.blue.iconBackground`, and `categories.blue.icon`. The twelve chromatic colors are available for custom categories; `gray` is reserved for "Other", and `remainingChartSegment` colors the aggregated "Remaining" chart segment.

Typography uses bundled Manrope Medium (500), SemiBold (600), and Bold (700) fonts and works offline. Use `MaterialTheme.typography` for the approved text roles. Amount styles (`displaySmall`, `headlineLarge`, `headlineSmall`, and the `rowAmount` extension) enable tabular digits with `tnum`. `rowAmount` uses 16/24 sp and Bold; ordinary `bodyLarge` text uses Medium. Styles at 24 sp and above use -1% letter spacing. Additional Material roles reuse the approved scale. The font license is bundled in [manrope_license.txt](app/src/main/res/raw/manrope_license.txt).

`GroshShapes` defines the shared corner scale: 4, 8, 12, 16, 20, and 28 dp, plus a fully rounded shape. `GroshTheme` supplies the five base roles through `MaterialTheme.shapes`. Use `GroshShapes.largeIncreased` for 20 dp corners and `GroshShapes.full` for pills and circles; these roles are not exposed by the stable Material shape scale. Standard Material checkboxes retain their built-in 2 dp corners.

`GroshDimensions` provides shared touch target, control height, icon, padding, spacing, and border sizes. `controlMinHeight` is the 56 dp baseline for primary buttons and outlined text fields; `minimumTouchTargetSize` is 48 dp. Use minimum height constraints so controls can grow with larger fonts. Individual components define their own additional dimensions as they are implemented.

Reusable components belong in `ui.compose`, grouped by purpose when their source files are added. Their public composable functions use the `Component` suffix and accept `modifier: Modifier = Modifier`. Pass values, selection, enabled/error states, text, and callbacks from the caller. Components may own local focus, gesture, and animation state, while screen ViewModels own business rules and operation results. Reuse `GroshTheme.colors`, `MaterialTheme.typography`, and the shared shapes and dimensions instead of defining another palette or typography scale.

Text buttons live in `ui.compose.buttons`: `PrimaryButtonComponent`, `TonalButtonComponent`, `TextButtonComponent`, `DestructiveTextButtonComponent`, and `DestructiveButtonComponent`. They accept text, a modifier, an enabled state, a minimum height, an optional interaction source, and an `onClick` callback. Primary buttons default to a 56 dp minimum height; the other variants default to 48 dp. Use `Modifier.fillMaxWidth()` for form actions and `minHeight = GroshDimensions.minimumTouchTargetSize` for a compact primary action in a dialog. Labels wrap and controls grow when necessary. Use the filled destructive variant only for the final confirmation of a destructive action.

All button variants use Material click, focus, ripple, and disabled behavior without elevation. Pressing morphs their corners from a pill to 16 dp with a spring; the animation follows the system animator duration scale. Activating an enabled button provides a virtual key haptic effect through Compose before invoking the callback. Disabled buttons use Material's neutral disabled colors and do not invoke the callback. Width, screen padding, and placement above the keyboard belong to the containing screen.

Previews are added alongside each component's implementation in the same plan step. Button examples live in [ButtonComponentsPreview.kt](app/src/debug/java/dev/emoritz/grosh/ui/compose/preview/ButtonComponentsPreview.kt). All five variants have enabled, disabled, pressed, focused, and multiline-label examples in both themes at font scales 1.0 and 1.3. Pressed and focused samples are shown in interactive preview. Additional examples cover compact dialog sizing and intrinsic button width.

`IconButtonComponent` in `ui.compose.buttons` provides a circular 48 dp action target with a 24 dp icon. Pass a painter and an `onClick` callback; the icon uses `contentDescription = null`. Selection is caller-owned: pass `isSelected = true` and a filled `selectedIcon` to replace the regular outline icon. The component retains Material button semantics, focus, and disabled behavior, with the same press morphing and activation haptic as text buttons. Selection does not toggle automatically; filter actions can open a sheet while remaining selected. [IconButtonComponentsPreview.kt](app/src/debug/java/dev/emoritz/grosh/ui/compose/preview/IconButtonComponentsPreview.kt) covers regular and selected variants in enabled, disabled, pressed, and focused states in both themes. Pressed and focused samples require interactive preview. Debug-only filter icons are adapted from Google's [Material Symbols Rounded](https://github.com/google/material-design-icons/tree/master/symbols/web/filter_alt/materialsymbolsrounded), licensed under [Apache 2.0](third_party/material-symbols/MATERIAL_ICONS_LICENSE); the adaptations preserve the source paths and translate the SVG coordinate system into VectorDrawable coordinates.

Enabled regular icon buttons retain an `accent` icon on `accentBackground` in the light palette and `mutedBackground` in the dark palette. Selected buttons use a filled `accent` container with the contrasting `textOnAccent` icon. The dark palette uses the more saturated `#AF7DFF` accent consistently across all consumers. Pressing applies a subtle 12% accent overlay to light regular containers or a 12% scrim overlay to selected and dark regular containers to preserve icon contrast. The background animates smoothly without bounce while the existing spring morphs the circle into 16 dp rounded corners. Selection, theme, and enabled-state changes reset the press color animation to preserve icon contrast. Disabled regular buttons use `mutedBackground` with Material's muted icon tint; disabled selected buttons use `accent` at 10% opacity in the light palette and 30% in the dark palette, retaining the filled icon with the same `textOnAccent` tint as enabled selected buttons. Both disabled variants ignore press and focus interactions.

Icon button opacity is encoded directly in palette colors: `iconButtonPressedOverlay`, `selectedIconButtonPressedOverlay`, and `disabledSelectedIconButtonBackground`. The component composites the ready-made press overlay over its container and uses the disabled selected background directly.

Focused icon buttons have a 2 dp `accent` ring with a 2 dp gap outside the container. The ring follows the animated corner radius, including during a simultaneous press, and does not participate in measurement or layout. Material focus interactions drive the ring; Material's additional ripple/state layer stays disabled locally because press and focus feedback are explicit. The icon button previews also include a focused-and-pressed row, using the component's real interaction source rather than separate sample drawing.

`TextFieldComponent` in `ui.compose.fields` provides a Material outlined field with 12 dp corners,
a 56 dp minimum container height, a floating label, an optional placeholder, supporting text, and
a character counter. It uses Material's `DecorationBox` and `Container` over `BasicTextField` so an
error has a 2 dp border even without focus; the normal border is 1 dp and the focused border is 2 dp.
Pass `value`, `label`, and `onValueChange` from the caller. A nonblank `errorText` marks the error and
replaces the hint. Native keyboard options/actions, read-only and disabled states are supported.

`maxLength` is a non-null `Int` with an `Int.MAX_VALUE` default, which leaves input unrestricted and
hides the counter. A screen can supply its Remote Config limit; the component has no field-specific
limits. It counts UTF-16 code units, matching Compose's native length filter.
Oversized user edits are rejected as a whole; externally supplied values are preserved, and deletions
can reduce an existing overflow. The counter can be hidden with `hasCounter = false`. A nonempty,
focused, enabled, editable field shows a clear action that calls `onValueChange("")` without owning
the text state. The clear icon uses `contentDescription = null` according to the project convention.

Field examples live in
[TextFieldComponentPreview.kt](app/src/debug/java/dev/emoritz/grosh/ui/compose/preview/TextFieldComponentPreview.kt).
They cover empty, filled, focused, error, focused-error, disabled, read-only, and long-content states
in both themes at font scales 1.0 and 1.3. Focus samples and the editable example use interactive
preview; no Koin setup is required. The main clear icon is adapted from Google's
[Material Symbols Rounded cancel](https://github.com/google/material-design-icons/tree/master/symbols/web/cancel/materialsymbolsrounded)
under the existing [Material Icons license](third_party/material-symbols/MATERIAL_ICONS_LICENSE).

Debug-only examples live in [DesignSystemComponentsPreview.kt](app/src/debug/java/dev/emoritz/grosh/ui/compose/preview/DesignSystemComponentsPreview.kt). Open the file in Android Studio's Compose Preview to inspect core colors, all category colors, typography, income/expense amounts, and long amounts with and without a currency symbol. Each example has light and dark variants; typography also has variants at font scale 1.3. These previews use the theme directly and do not require Koin or runtime app navigation.

The theme uses stable Material 3 APIs. `MaterialExpressiveTheme` and `MotionScheme.expressive()` are deferred until available in a stable release, in accordance with the project's dependency policy. The profile theme selector and persistence of the user's choice belong to the profile feature.

## Dependency injection

Koin is initialized once in `GroshApplication.initializeKoin()`, called from `Application.onCreate()`. The application class is registered in the manifest. Compose uses this existing container automatically.

Modules live in `dev.emoritz.grosh.di`:

* `repositoriesModule` holds repositories.
* `modelsModule` holds model implementations bound to their interfaces.
* `viewModelsModule` holds screen ViewModels.
* `apiServiceModule` holds API services.

All four modules are passed directly to `modules(repositoriesModule, modelsModule, viewModelsModule, apiServiceModule)` inside `initializeKoin()`.

The modules are currently empty. Add definitions as features are implemented. Register model implementations against their interfaces and inject those interfaces into ViewModels.

### Compose ViewModels

`koin-androidx-compose` provides `koinViewModel()`. The following snippets illustrate a future `HomeViewModel` extending `androidx.lifecycle.ViewModel`; this class is not part of the current application.

Register the ViewModel in `ViewModelsModule.kt` and its constructor dependencies in the corresponding modules:

```kotlin
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelsModule = module {
    viewModelOf(::HomeViewModel)
}
```

Retrieve it at the screen entry point:

```kotlin
import androidx.compose.runtime.Composable
import org.koin.compose.viewmodel.koinViewModel

/**
 * Hosts the home screen and observes its ViewModel.
 */
@Composable
fun HomeComponent(viewModel: HomeViewModel = koinViewModel()) {
    // Observe screen state and events, then render screen content.
}
```

The ViewModel belongs to the current `ViewModelStoreOwner`, provided by the Activity or navigation destination. Keep reusable UI components independent of DI by passing data and callbacks; this also allows previews without starting Koin.

See the [Koin 4.1 Compose documentation](https://insert-koin.io/docs/4.1/reference/koin-compose/compose/).

## Development conventions

See [AGENTS.md](AGENTS.md) for project requirements and the branch workflow. Write comments, commit messages, and Pull Request text in English. Local IDE settings in `/.idea/` are ignored by Git.
