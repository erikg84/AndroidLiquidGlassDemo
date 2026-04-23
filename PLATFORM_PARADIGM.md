# Liquid Glass Bottom Sheets · Platform Paradigm

A design + engineering reference for why the floating liquid-glass bottom sheet pattern exists on iOS, how Android is converging on it, and what actually ships on each platform.

---

## 1. Why iOS 26 moved here

**The problem with opaque bottom sheets.** Pre-iOS 26, a modal bottom sheet was a flat opaque panel anchored to the screen edges. It broke spatial continuity — the content behind "disappeared," and the user lost context. Tab bars were either hidden or stacked awkwardly.

**The Liquid Glass thesis.** Apple's Human Interface Guidelines for iOS 26 reframe modal surfaces as **floating material, not solid panels**. Content beneath remains visible, blurred, and refracted. This preserves context, signals "this is temporary," and makes dismissal feel physical rather than modal-exit-y.

Four specifics that define the pattern:
1. **Inset from edges** — 10–14pt gap on left, right, and bottom so the sheet reads as floating, not pinned.
2. **All corners rounded** — typically 28–32pt. Top-only rounding reads as "attached," which contradicts the float.
3. **Refractive material** — heavy backdrop blur (~24pt) + saturation boost + subtle warm/cool tint that adapts to content beneath.
4. **Preserved chrome** — the tab bar stays visible behind the sheet at small/medium detents. The glass refracts it; the user never loses their place in the app.

Scrims are lighter than before (≤25% black) or absent entirely — the blur itself does the focus work.

---

## 2. How Android is converging

Android has been moving the same direction but through a different path:

- **Material 3 Expressive** (Google I/O 2025) formalized larger corner radii, lighter scrims, and more motion-forward sheet behavior.
- **Samsung One UI 7** and **OxygenOS 15** shipped floating, inset sheets across system surfaces before stock Android did.
- **`ModalBottomSheet` in Compose Material 3** still ships with top-only corner rounding and a heavier scrim by default — but the composable is shape-configurable, so production apps (Google Wallet, Maps redesign, Spotify) routinely override it toward the iOS-style floating sheet.

Net: the pattern is becoming standard on Android, but unlike iOS 26 where the OS pushes it, on Android you have to opt in with deliberate overrides.

---

## 3. iOS implementation sketch (SwiftUI)

```swift
struct ProductDetailSheet: View {
  @Binding var isPresented: Bool
  var body: some View {
    ContentView()
      .sheet(isPresented: $isPresented) {
        ProductSheetContent()
          .presentationDetents([.fraction(0.55), .large])
          .presentationDragIndicator(.visible)
          .presentationBackground(.ultraThinMaterial) // ← the glass
          .presentationCornerRadius(32)
          .presentationBackgroundInteraction(.enabled(upThrough: .fraction(0.55)))
      }
  }
}
```
Key APIs:
- `presentationBackground(.ultraThinMaterial)` — iOS 16.4+; gives the liquid-glass refractive fill for free.
- `presentationDetents` — medium/large/custom anchors.
- `presentationBackgroundInteraction(.enabled(upThrough:))` — lets the tab bar + content behind stay interactive until the sheet expands past a threshold. Crucial for the "nav stays alive" feel.
- `presentationCornerRadius(32)` — iOS 16.4+; rounds all corners automatically because the sheet is already inset.

**iOS limitations**
- `presentationBackground(.ultraThinMaterial)` is iOS 16.4+. Backports use a UIKit shim with `UIVisualEffectView(effect: UIBlurEffect(style: .systemUltraThinMaterial))`.
- Color-adaptive tint isn't exposed as an API — you pick one of Apple's material variants (`.ultraThin`, `.thin`, `.regular`, `.thick`, `.chrome`). True content-aware color shifting happens automatically inside Liquid Glass in iOS 26+ and is not replicable with public API.
- Custom blur radius isn't configurable — you pick a material, not a number.

---

## 4. Android implementation sketch (Compose + Haze)

```kotlin
@Composable
fun ProductDetailSheet(
  hazeState: HazeState,
  onDismiss: () -> Unit
) {
  val sheetState = rememberModalBottomSheetState(
    skipPartiallyExpanded = false
  )

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    shape = RoundedCornerShape(32.dp),
    containerColor = Color.Transparent,          // let Haze paint the glass
    scrimColor = Color.Black.copy(alpha = 0.25f),
    dragHandle = { LiquidGlassDragHandle() },
    contentWindowInsets = { WindowInsets(0) },
    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
  ) {
    Box(
      Modifier
        .clip(RoundedCornerShape(32.dp))
        .hazeChild(hazeState, style = HazeStyle(
          tint = Color.White.copy(alpha = 0.48f),
          blurRadius = 24.dp,
          noiseFactor = 0.03f
        ))
        .border(0.5.dp, Color.White.copy(alpha = 0.9f), RoundedCornerShape(32.dp))
    ) {
      ProductSheetContent()
    }
  }
}
```
Host setup:
```kotlin
val hazeState = remember { HazeState() }
Box(Modifier.haze(hazeState)) {
  HomeScreen()
}
// Sheet is drawn above; its hazeChild modifier samples hazeState.
```

**Android limitations**
- `Modifier.blur()` (stock Compose) only blurs its own composable, not what's behind — useless for backdrop blur. `RenderEffect.createBlurEffect()` (API 31+) can do true backdrop blur but requires manual layer management.
- `dev.chrisbanes.haze` wraps `RenderEffect` into a composable-friendly API and is the current de facto standard. Performance is good on flagship devices; throttle `blurRadius` during scroll/drag on mid-range hardware.
- Real-time blur is **API 31+ (Android 12) only**. Below that, fall back to a tinted translucent surface with no blur.
- `ModalBottomSheet` default shape has top-only rounding — always override `shape`.
- `ModalBottomSheet` scrim defaults to ~32% black, heavier than iOS — always lower it.
- Color-adaptive tint: not automatic. Use `androidx.palette:palette` to sample dominant color from content behind and animate the tint, or theme statically per screen.

---

## 5. Bottom sheet behavior details (both platforms)

| Behavior | iOS 26 | Android 14 + Haze |
|---|---|---|
| Corner radius | 32pt all corners, auto when inset | 32dp, manual via `shape` |
| Edge inset | Automatic on iOS 16.4+ | Manual `padding(10.dp)` |
| Drag handle | `presentationDragIndicator(.visible)` — OS-drawn | Custom composable, 38×5dp |
| Detent snapping | `.fraction(0.55)`, `.medium`, `.large`, custom | `SheetValue` anchors, custom `SheetState` for intermediate |
| Scrim opacity | 0% (small) → 15% (med) → 25% (large) | Manual `scrimColor`, same ramp |
| Blur radius | Material preset, not tunable | `HazeStyle(blurRadius = 24.dp)`, tunable |
| Background interaction | `presentationBackgroundInteraction(.enabled(upThrough:))` | Cannot pass gestures through by default — requires custom `ModalBottomSheetProperties(securePolicy = ...)` workarounds |
| Swipe to dismiss | Automatic | Automatic |
| Nested scroll | Seamless — sheet drag + content scroll unified | Needs `Modifier.nestedScroll` wiring inside content |
| Motion | Spring, ~0.85 damping, ~400 stiffness, OS-tuned | Override `animationSpec = spring(0.85f, 400f)` — default is stiffer |

---

## 6. When to use what detent

| Pattern | Detent | Scrim | Example in this project |
|---|---|---|---|
| Detail peek | Medium (~55%) | 15–25% + blur | Product detail |
| Full picker / form | Large (~90%) | 25% + blur | Filters, seat selection |
| Contextual action | Small (~30–35%) | None | Pickup store |
| Confirmation / toast | Small, auto-dismiss | None | Added to cart |

Rule of thumb: if the sheet needs full attention, use a larger detent + scrim. If it's an augment to the current task (picker, confirmation), use a small detent + no scrim and let the nav stay visible through the glass.

---

## 7. Documentation links

**iOS / SwiftUI**
- Human Interface Guidelines — Sheets: https://developer.apple.com/design/human-interface-guidelines/sheets
- Human Interface Guidelines — Materials (Liquid Glass): https://developer.apple.com/design/human-interface-guidelines/materials
- `presentationDetents(_:)`: https://developer.apple.com/documentation/swiftui/view/presentationdetents(_:)
- `presentationBackground(_:)`: https://developer.apple.com/documentation/swiftui/view/presentationbackground(_:)
- `presentationCornerRadius(_:)`: https://developer.apple.com/documentation/swiftui/view/presentationcornerradius(_:)
- `presentationBackgroundInteraction(_:)`: https://developer.apple.com/documentation/swiftui/view/presentationbackgroundinteraction(_:)

**Android / Compose**
- Material 3 — Bottom sheets: https://m3.material.io/components/bottom-sheets/overview
- Compose `ModalBottomSheet`: https://developer.android.com/reference/kotlin/androidx/compose/material3/package-summary#ModalBottomSheet(kotlin.Function0,androidx.compose.ui.Modifier,androidx.compose.material3.SheetState,androidx.compose.ui.graphics.Shape,androidx.compose.ui.graphics.Color,androidx.compose.ui.graphics.Color,androidx.compose.ui.unit.Dp,androidx.compose.ui.graphics.Color,kotlin.Function0,androidx.compose.foundation.layout.WindowInsets,androidx.compose.material3.ModalBottomSheetProperties,kotlin.Function1)
- `rememberModalBottomSheetState`: https://developer.android.com/reference/kotlin/androidx/compose/material3/package-summary#rememberModalBottomSheetState(kotlin.Boolean,kotlin.Function1)
- `RenderEffect.createBlurEffect` (API 31+): https://developer.android.com/reference/android/graphics/RenderEffect#createBlurEffect(float,%20float,%20android.graphics.Shader.TileMode)
- Haze library (de facto backdrop-blur solution): https://chrisbanes.github.io/haze/
- Material 3 Expressive announcement (I/O 2025): https://m3.material.io/blog/expressive-design-system

---

## 8. Summary

iOS 26 treats bottom sheets as **floating material** that preserves spatial context. Android is moving the same way — the Material 3 components allow it today with overrides, and Expressive is nudging the defaults that direction. The engineering gap isn't API surface; it's performance (Android backdrop blur costs more) and consistency (iOS gets the look for free on 16.4+; Android requires Haze or equivalent and API 31+).

For this project's Wrenchworks implementation, the target is visual + behavioral parity across both platforms using the patterns documented in `ANDROID_HANDOFF.md` and verified via `ANDROID_SHEET_TESTING.md`.
