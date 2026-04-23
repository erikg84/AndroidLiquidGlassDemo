# Wrenchworks Android · Compose Handoff

**Goal:** Rebuild the Wrenchworks mobile UI (from `Wrenchworks.html` + `wrenchworks-sheets.jsx`) in Jetpack Compose + Material 3, with bottom sheets that behave like iOS 26 Liquid Glass — floating, inset, all-corners-rounded, content visible through blur.

## Stack
- Kotlin 2.0+, Compose BOM 2024.10+
- Material 3 (`androidx.compose.material3`)
- **`dev.chrisbanes.haze:haze-materials:1.2.x`** — real-time backdrop blur + tint. Non-negotiable for the liquid-glass feel; stock `Modifier.blur()` only blurs the composable it's applied to, not what's behind.
- Min SDK 31 (Android 12) — blur requires `RenderEffect`. Below that, fall back to a translucent dim with no blur.

## Design tokens (`Theme.kt`)
```kotlin
object WW {
  val Primary = Color(0xFFB8371F)
  val PrimarySoft = Color(0xFFD04A2F)
  val Bg = Color(0xFFF4F1EC)
  val Paper = Color(0xFFFFFFFF)
  val Ink = Color(0xFF1F1A16)
  val InkSoft = Color(0xFF3D342E)
  val Muted = Color(0xFF6B5E55)
  val Line = Color(0x141E140F)
  val Sale = Color(0xFF3D6B3F)
  val Gold = Color(0xFFC9A050)
}
// Typography: Fraunces (display, italic variants), Inter (body), JetBrains Mono (labels)
```

## Scaffolding
- **Don't use `Scaffold { bottomBar }`** — that anchors the nav. Use a `Box` with content + floating nav + floating search as overlaid children.
- **Nav:** `NavigationBar` wrapped in `Modifier.padding(14.dp).clip(RoundedCornerShape(32.dp)).hazeChild(state, HazeMaterials.ultraThin())` aligned `Alignment.BottomCenter`.
- **Search:** same pattern aligned `Alignment.TopCenter` with `padding(start=16.dp, end=16.dp, top=60.dp)` (status bar + 16dp).
- Scrollable content sits inside a `haze(state)` modifier so glass elements can sample it.

## Bottom sheet behavior

Stock `ModalBottomSheet` needs three overrides to match iOS 26:

1. **All-corners rounded + inset from edges:**
   ```kotlin
   ModalBottomSheet(
     shape = RoundedCornerShape(32.dp),
     modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
     containerColor = Color.Transparent,  // let Haze draw the glass
     contentWindowInsets = { WindowInsets(0) },
     dragHandle = { LiquidGlassDragHandle() },
   )
   ```
2. **Glass container** — wrap content in a `LiquidGlassSurface` composable (below) that does Haze blur + tint + 0.5dp inner border + top highlight gradient.
3. **Lighter scrim + detents:**
   ```kotlin
   val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
   // For toast-style sheets: scrimColor = Color.Transparent
   ```

**Detent map:**
| Sheet | Detent | Scrim |
|---|---|---|
| Product detail | PartiallyExpanded (~55%) | 25% black + blur |
| Filters | Expanded (~90%) | 25% black + blur |
| Pickup store | Custom small (~35%) | none |
| Added to cart | Custom small (~30%), auto-dismiss 3s | none |

## Reusable `LiquidGlassSurface`
```kotlin
@Composable
fun LiquidGlassSurface(
  hazeState: HazeState,
  shape: Shape = RoundedCornerShape(32.dp),
  tint: Color = Color.White.copy(alpha = 0.48f),
  content: @Composable BoxScope.() -> Unit
) {
  Box(
    Modifier
      .clip(shape)
      .hazeChild(hazeState, style = HazeStyle(
        tint = tint, blurRadius = 24.dp, noiseFactor = 0.03f
      ))
      .border(0.5.dp, Color.White.copy(alpha = 0.9f), shape)
      .drawWithContent {
        drawContent()
        drawRect(
          brush = Brush.verticalGradient(
            0f to Color.White.copy(alpha = 0.7f),
            0.4f to Color.Transparent
          ),
          blendMode = BlendMode.SrcAtop
        )
      },
    content = content
  )
}
```

## Navigation
- Compose Navigation with 5 top-level routes matching nav tabs: `home`, `shop`, `you`, `store`, `cart`.
- Sheets are `ModalBottomSheet` composables launched by `sheetState` hoisted at screen level — not routes. Keeps nav visible through the glass.

## Gotchas
- **Haze performance:** throttle blur radius while dragging (`blurRadius = if (isScrolling) 12.dp else 24.dp`).
- **Edge-to-edge required:** `WindowCompat.setDecorFitsSystemWindows(window, false)` + handle insets manually.
- **Drag handle:** replace default with a 38×5dp rounded rect, 20% black fill.
- **Motion:** override `SheetState.animationSpec = spring(dampingRatio = 0.85f, stiffness = 400f)` — Compose default is stiffer than iOS.

## Reference files
- `Wrenchworks.html` — overall screen + 4 sheet states
- `wrenchworks-sheets.jsx` — exact sheet layouts; copy content, spacing, typography
- `screen-wrenchworks.jsx` — home; copy product card + promo + category strip
- `theme.jsx` — color/type tokens (mirror into `Theme.kt`)

**Build order:** tokens → `LiquidGlassSurface` → floating `NavigationBar` + `SearchBar` → home content → sheets (product detail first, then copy pattern).
