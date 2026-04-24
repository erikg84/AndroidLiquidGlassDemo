# Gel-Lens Tab Indicator · Implementation Brief

**Goal:** Recreate the morphing "gel / metaball" effect where the active-tab indicator on a bottom nav bar stretches, merges with, and releases from tab icons as it moves between them — like a drop of mercury snapping to the selected tab.

**Companion to:** `ANDROID_HANDOFF.md`, `ANDROID_SHEET_TESTING.md`, `PLATFORM_PARADIGM.md`.

---

## The technique: goo / metaball filter

The effect is produced by a **two-step SVG filter** (or its shader equivalent):

1. **Gaussian blur** — softens all edges inside the filtered container.
2. **Alpha contrast (color matrix)** — pushes the blurred alpha channel to extremes: above a threshold → fully opaque, below → fully transparent.

When two blurred shapes approach each other, their blurred halos overlap. The alpha clamp then treats the overlapping region as solid, **fusing the two shapes into one continuous blob**. As they separate, the halo thins, the clamp cuts it off, and the blob splits — producing the gel-stretch-and-snap look.

Everything else is animation: a spring-driven translate on the indicator between tab centers.

---

## Web / HTML reference implementation

### 1. Define the filter once per page
```html
<svg style="position:absolute; width:0; height:0" aria-hidden="true">
  <defs>
    <filter id="goo">
      <feGaussianBlur in="SourceGraphic" stdDeviation="8" result="blur" />
      <feColorMatrix in="blur" values="
        1 0 0 0 0
        0 1 0 0 0
        0 0 1 0 0
        0 0 0 22 -10" result="goo" />
      <feComposite in="SourceGraphic" in2="goo" operator="atop" />
    </filter>
  </defs>
</svg>
```
Tuning:
- `stdDeviation` (blur amount): 6–12. Higher = more "sticky" / longer bridge.
- Last row of matrix `[0 0 0 A B]`: `A` = alpha multiplier (contrast), `B` = threshold offset. Typical safe range: A∈[18, 26], B∈[-12, -7].

### 2. Apply to the nav's inner layer
```css
.nav-goo-layer { filter: url(#goo); }
.indicator { transition: transform 0.55s cubic-bezier(0.5, 1.4, 0.4, 1); }
```
The `cubic-bezier(0.5, 1.4, 0.4, 1)` is a mild overshoot spring — key for the jelly feel.

### 3. Layer order inside the nav
```
<nav class="liquid-glass">               ← background glass (NOT filtered)
  <div class="nav-goo-layer">            ← filtered layer
    <span class="indicator"></span>      ← animated blob
    <button class="tab" data-idx="0">…</button>  ← tab icon fills (SOLID shapes)
    …
  </div>
  <div class="tab-labels">…</div>        ← labels (NOT filtered; keeps text crisp)
</nav>
```
Critical: **icons inside the goo layer must be solid fills, not strokes**. Strokes don't fuse cleanly. Labels and text stay outside so they aren't blurred.

### 4. Move the indicator
```js
function selectTab(i) {
  const tab = document.querySelector(`[data-idx="${i}"]`);
  const navRect = document.querySelector('.nav-goo-layer').getBoundingClientRect();
  const tabRect = tab.getBoundingClientRect();
  const x = tabRect.left - navRect.left + tabRect.width / 2 - INDICATOR_W / 2;
  indicator.style.transform = `translateX(${x}px)`;
}
```

---

## Android / Jetpack Compose implementation

Three viable paths, in order of preference:

### Option A — AGSL runtime shader (API 33+, pixel-accurate)
Write an AGSL shader that replicates the blur + alpha clamp:

```kotlin
// gel.agsl
uniform shader content;
uniform float blurRadius;
uniform float contrast;   // ~22
uniform float threshold;  // ~-10

half4 main(float2 coord) {
  // Sample a small Gaussian-weighted neighborhood
  half4 sum = half4(0);
  float weightSum = 0.0;
  for (float dy = -blurRadius; dy <= blurRadius; dy += 1.0) {
    for (float dx = -blurRadius; dx <= blurRadius; dx += 1.0) {
      float w = exp(-(dx*dx + dy*dy) / (2.0 * blurRadius * blurRadius));
      sum += content.eval(coord + float2(dx, dy)) * w;
      weightSum += w;
    }
  }
  half4 blurred = sum / weightSum;
  half alpha = clamp(blurred.a * contrast + threshold, 0.0, 1.0);
  return half4(blurred.rgb, alpha);
}
```

Apply to a Compose layer:
```kotlin
val shader = remember { RuntimeShader(agslSource) }
    .also {
      it.setFloatUniform("blurRadius", 8f)
      it.setFloatUniform("contrast", 22f)
      it.setFloatUniform("threshold", -10f)
    }

Box(
  modifier = Modifier
    .graphicsLayer {
      renderEffect = RenderEffect
        .createRuntimeShaderEffect(shader, "content")
        .asComposeRenderEffect()
    }
) {
  // Indicator blob + tab icon fills here
}
```

### Option B — `RenderEffect.createBlurEffect` + `BlendMode.Modulate` mask (API 31+)
Simpler, no AGSL:
```kotlin
Modifier.graphicsLayer {
  renderEffect = RenderEffect.createBlurEffect(8f, 8f, Shader.TileMode.DECAL)
    .asComposeRenderEffect()
}
// Then compose with a high-contrast alpha mask via BlendMode.Modulate on a second layer.
```
Less precise threshold control than AGSL, but good enough for most cases.

### Option C — Faked bridge (API 21+ fallback)
Two animated `Canvas` circles (indicator + target tab) with a dynamically drawn quadratic Bezier "bridge" between them whose width shrinks with distance. Not a real metaball, but looks ~80% right for a 5-tab nav.
```kotlin
Canvas(Modifier.fillMaxSize()) {
  drawCircle(color = accent, radius = 18.dp.toPx(), center = indicatorCenter)
  drawCircle(color = accent, radius = iconRadius, center = targetTabCenter)
  val dist = (indicatorCenter - targetTabCenter).getDistance()
  if (dist < bridgeMaxDist) {
    val bridgeW = lerp(18.dp.toPx(), 4.dp.toPx(), dist / bridgeMaxDist)
    drawPath(bezierBetween(indicatorCenter, targetTabCenter, bridgeW), accent)
  }
}
```

### Animation spec (all options)
```kotlin
val indicatorX by animateFloatAsState(
  targetValue = tabCenterX(selectedIndex),
  animationSpec = spring(
    dampingRatio = 0.65f,    // overshoot — lower = bouncier
    stiffness = 400f         // speed — higher = snappier
  )
)
```

---

## iOS / SwiftUI notes
Same pattern via `Canvas` + `colorEffect` on iOS 17+, or `filter: goo` inside a `UIView` rendered with a `CIFilter` stack (`CIGaussianBlur` → `CIColorMatrix`). For a SwiftUI-first approach, use `ZStack` + `.compositingGroup()` + `.blur()` + a custom `ShapeStyle` that thresholds alpha.

---

## Platform-specific caveats

| Concern | Web | Android | iOS |
|---|---|---|---|
| Real-time filter cost | Low if region is small (nav only) | High without API 33 AGSL | Low on A12+ |
| Min supported version | All modern browsers | AGSL: API 33 · Blur: API 31 · Fallback: API 21 | iOS 15 for `CIFilter` path, iOS 17 for `colorEffect` |
| Threshold precision | Excellent (`feColorMatrix`) | Excellent with AGSL; moderate with BlendMode | Excellent |
| Labels crispness | Keep outside filter layer | Keep outside `graphicsLayer` | Keep outside `compositingGroup` |

### Gotchas
- **Do not apply the filter to the whole nav** — only the layer containing the indicator + icon fills. Labels must stay outside or they blur.
- **Icons must be solid fills**, not outlined strokes. Strokes don't fuse.
- **Performance**: clamp the filtered layer size to exactly the nav's bounding box. A full-screen goo filter will stutter.
- **Safari alpha overflow**: if the blob flickers on iOS Safari, reduce alpha multiplier from 22 → 18.
- **Android API < 31**: no real blur — use the Bezier-bridge fallback or accept a hard snap without the gel effect.

---

## Testing checklist
- [ ] Tab switch triggers spring animation with visible overshoot
- [ ] Blob stretches and bridges between source and target tab mid-animation
- [ ] Blob fuses cleanly with target icon at rest (no visible seam)
- [ ] Labels remain crisp (not blurred)
- [ ] Performance: 60fps on mid-range device during animation
- [ ] Fallback path renders on pre-API-31 Android without crashing
- [ ] Matches web reference visually (side-by-side screenshot diff)

---

## Documentation links
- **SVG filter primitives** — https://developer.mozilla.org/en-US/docs/Web/SVG/Element/feColorMatrix
- **CSS `filter: url()`** — https://developer.mozilla.org/en-US/docs/Web/CSS/filter
- **Android `RenderEffect`** — https://developer.android.com/reference/android/graphics/RenderEffect
- **AGSL (Android Graphics Shading Language)** — https://developer.android.com/develop/ui/views/graphics/agsl
- **Compose `graphicsLayer` + renderEffect** — https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/GraphicsLayerScope
- **Compose `animateFloatAsState` + spring** — https://developer.android.com/jetpack/compose/animation/value-based
- **SwiftUI `colorEffect`** — https://developer.apple.com/documentation/swiftui/view/coloreffect(_:isenabled:)
- **Core Image `CIColorMatrix`** — https://developer.apple.com/documentation/coreimage/cicolormatrix
- **Original metaball article (still the best primer)** — https://css-tricks.com/gooey-effect/

---

## Reference files in this project
- `Bottom Sheets.html` — current nav implementation (hard snap, no gel)
- `theme.jsx` — `FloatingNav` component; this is where to patch in the goo layer
- `Wrenchworks.html` — alternative nav to apply the effect to

**Build order:** web prototype first (fastest iteration on matrix values) → translate matrix constants into AGSL shader → drop into Compose `FloatingNavBar`.
