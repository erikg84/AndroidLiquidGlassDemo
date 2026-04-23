# Wrenchworks Android · Bottom Sheet Testing Brief

**Companion to `ANDROID_HANDOFF.md`.** This document describes how the Android/Compose implementation should let us test and validate all four bottom sheet patterns shown in `Wrenchworks.html`.

## Goal
Every sheet variant in `wrenchworks-sheets.jsx` must be reachable, comparable side-by-side, and verifiable against the HTML mocks. Reviewers should be able to open each one without needing to complete a real user flow (e.g. no need to add an item to cart just to see the cart toast).

## What to build

### 1. Reachable from real entry points (production paths)
Wire each sheet to its natural trigger in the app:
- **Product detail sheet** → tap any product card on Home or Shop
- **Filters sheet** → tap the filter icon on Shop / search results
- **Pickup store sheet** → tap "Ready in 20 min" chip on a product card, or the store tab's "Change store" action
- **Added to cart toast** → tap "Add to cart" from the product detail sheet (chained sheet → toast)

### 2. A hidden "Sheet Gallery" screen for QA
Add a debug-only route `/debug/sheets` (toggle with `BuildConfig.DEBUG`) that lists all four sheets as buttons. Tapping any button launches that sheet over a static snapshot of the Home screen so we can verify:
- Corner radius, inset, drag-handle position
- Scrim opacity + blur intensity per detent
- Glass tint, inner border, top highlight
- Nav visibility behind the sheet (should remain visible on toast/small detents)
- Animation spec (spring damping, stiffness) matches iOS feel

Expose a top-bar toggle on this screen to switch between **light** and **dark** mode — Liquid Glass tint + border need separate values for each.

### 3. Detent test controls
Each sheet in the gallery should expose buttons to force it into each detent (`Hidden`, `PartiallyExpanded`, `Expanded`) so we can confirm:
- Content doesn't clip at medium detent
- Scroll works at expanded detent
- Drag gestures snap to the correct anchors

### 4. Instrumented Compose tests
Write `androidx.compose.ui.test` tests for each sheet:
```kotlin
@Test fun productDetailSheet_opensAtMediumDetent_showsAllCTAs() { ... }
@Test fun filtersSheet_opensAtLargeDetent_showsResetAction() { ... }
@Test fun pickupSheet_hasNoScrim_navRemainsVisible() { ... }
@Test fun cartToast_autoDismissesAfter3Seconds() { ... }
```
Assertions to include: sheet shape has 32dp radius, horizontal padding == 10.dp, drag handle present, grabber size 38×5dp.

### 5. Screenshot tests (Paparazzi or Roborazzi)
Lock visual parity with the HTML mocks:
- One screenshot per sheet × 2 themes (light/dark) × 2 detents where applicable = ~12 golden images
- Compare against PNG exports of each artboard in `Wrenchworks.html`

### 6. Side-by-side comparison harness
A single Compose preview file `SheetPreviews.kt` with `@Preview` functions for each sheet at each detent. Reviewers running the IDE preview panel see all variants at once for visual QA against the HTML canvas.

## Definition of done
- [ ] All four sheets reachable via production entry points
- [ ] `/debug/sheets` gallery exists and is excluded from release builds
- [ ] Detent toggle buttons work for each sheet
- [ ] Compose UI tests pass for every sheet
- [ ] Screenshot goldens match HTML mocks within 2% diff
- [ ] Side-by-side preview file compiles and renders all variants
- [ ] Nav visibility verified: toast + pickup sheets → nav visible; product + filters → nav hidden or blurred

## Reference
- `Wrenchworks.html` §"Bottom sheets · for this UI" — four canonical artboards
- `wrenchworks-sheets.jsx` — exact layouts per sheet
- `ANDROID_HANDOFF.md` — Compose/Haze setup, `LiquidGlassSurface`, detent mapping
