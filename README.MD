# ktheme

_ktheme_ is a Compose Multiplatform library built to provide a Material Design 3 Expressive theme with persistent settings and ready-to-use configuration UI.

## Features

- Android 12+ dynamic color support (with AMOLED dark mode).
- Material 3 Expressive theme (`MaterialExpressiveTheme` + `MotionScheme.expressive()`) powered by [MaterialKolor](https://github.com/jordond/MaterialKolor).
- Session-persistent settings across platforms via `multiplatform-settings`.
- Individual components for every theme setting, a dedicated settings screen, and drop-in entry points (`ModalBottomSheet` out of the box or custom navigation).
- Localizable UI copy via `ThemeSettingsStrings`.

### Kotlin Multiplatform Support

| Platform | Support |
|:---:|:---:|
| Android | ✅ |
| Desktop (JVM) | ✅ |
| iOS (`iosArm64` / `iosSimulatorArm64`) | ✅ |
| WasmJs | ✅ |

## Configuration

1. Add the dependency to your `libs.versions.toml`:

```toml
[versions]
ktheme = "0.1.0"

[libraries]
ktheme = { module = "com.feraxhp.ktheme:ktheme-compose", version.ref = "ktheme" }
```

2. Add it to `commonMain.dependencies` in your `build.gradle.kts`:

```kotlin
implementation(libs.ktheme)
```

3. Sync Gradle and wrap your app content with `DynamicTheme`:

```kotlin
import com.feraxhp.ktheme.DynamicTheme

@Composable
fun App() = DynamicTheme { // default baseColor is 0xFF4C662B
    // Your KMP app content
}
```

## Providers & Settings

_ktheme_ exposes theme state and localization through four composition locals:

- `LocalThemeIsDark`: `MutableState<Boolean>` -> tracks whether the resolved theme is currently dark or light.
- `LocalThemeSettings`: `DynamicThemeSettings` -> reads and updates persisted theme settings (`LocalThemeSettings.current`).
- `LocalDynamicColorSupported`: `Boolean` -> `true` on Android 12+ (`API 31+`), `false` elsewhere.
- `LocalThemeSettingsStrings`: `ThemeSettingsStrings` -> UI labels and copy (English by default, override to localize).

### Reading and updating settings

```kotlin
val dts = LocalThemeSettings.current

val seedColor by dts.seedColor.collectAsState()
val theme by dts.theme.collectAsState()
val useDynamicColor by dts.useDynamicColor.collectAsState()
val useAmoled by dts.useAmoled.collectAsState()
val style by dts.style.collectAsState()
val contrastLevel by dts.contrastLevel.collectAsState()
val colorSpec by dts.colorSpec.collectAsState()
val hasAnimation by dts.hasAnimation.collectAsState()

// Update or reset
dts.setUseAmoled(true)
dts.resetToDefaults()
```

### Available settings

- `seedColor`: `Color` -> base color for palette generation (default `Color(0xFF4C662B)` or `baseColor`).
- `secondary`, `tertiary`, `neutral`, `neutralVariant`, `error`: `Color?` -> optional role overrides (default `null`, auto-generated).
- `theme`: `Boolean?` -> appearance mode (`null` -> System, `true` -> Dark, `false` -> Light).
- `useDynamicColor`: `Boolean` -> uses Android 12+ wallpaper colors when supported (default `true`).
- `useAmoled`: `Boolean` -> true black backgrounds in dark mode (default `false`).
- `style`: `PaletteStyles` -> tonal palette algorithm (`TonalSpot`, `Neutral`, `Vibrant`, `Expressive`, `Rainbow`, `FruitSalad`, `Monochrome`, `Fidelity`, `Content`).
- `contrastLevel`: `Double` -> contrast offset from `-1.0` to `1.0` (presets in `ContrastPreset`: `Reduced`, `Default`, `Medium`, `High`).
- `colorSpec`: `Spec` -> Material color spec (`Default`, `SPEC_2021`, `SPEC_2025`).
- `hasAnimation`: `Boolean` -> animates color transitions on theme updates (default `true`).

## Components

All UI components live under `com.feraxhp.ktheme.components.*` and bind directly to `LocalThemeSettings.current` by default.

### Settings Screen & Entry Points

- `ThemeSettingsScreen`: dedicated full-screen settings view with `TopAppBar`, optional `onBack`, static `ThemePreviewCard`, and scrollable grouped controls.
- `ThemeSettingsContent`: standalone settings body (static `ThemePreviewCard` + scrollable groups) for custom containers.
- `ThemeSettingsTile`: card entry point showing active mode, style, and color dots. Opens a `ModalBottomSheet` by default, or delegates to `onClick` for custom navigation.
- `ThemeSettingsButton`: compact icon or extended tonal button for app bars and toolbars (same `ModalBottomSheet` / `onClick` behavior).
- `ThemePreviewCard`: live Material 3 Expressive preview card.

### Individual Setting Components

- `ThemeSelector`: connected `ToggleButton` group for `System`, `Dark`, and `Light`.
- `DynamicColorToggle`: switch for Android 12+ dynamic color (automatically disabled on unsupported platforms).
- `AmoledToggle`: switch for pure black AMOLED dark mode.
- `ThemeAnimationToggle`: switch for animated color transitions.
- `SeedColorPicker` / `SeedColorSelector`: icon trigger or curated swatch grid + custom HSV `ColorPicker` dialog.
- `SecondaryColorPicker`, `TertiaryColorPicker`, `NeutralColorPicker`, `NeutralVariantColorPicker`, `ErrorColorPicker`: individual color-role override pickers with one-tap auto reset.
- `ColorOverridesSection`: collapsible group containing all five optional role overrides.
- `PaletteStyleSelector`: `ToggleButton` chips for all 9 `PaletteStyles` with live 3-color previews.
- `ContrastLevelSelector`: connected `ContrastPreset` buttons paired with a fine-tuning `Slider`.
- `ColorSpecSelector`: connected `ToggleButton` group for `Auto`, `2021`, and `2025`.
- `ResetThemeButton`: tonal action button to restore all settings to defaults.

See `:sample:sharedUI` (`sample/sharedUI/src/commonMain/kotlin/sample/app/App.kt`) for a complete working example with multiplatform backstack navigation.

---

Based on [MaterialKolor](https://github.com/jordond/MaterialKolor).
