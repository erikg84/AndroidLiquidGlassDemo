package com.example.myapplication.ui.sheets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.model.Product
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.WW
import dev.chrisbanes.haze.HazeState

private val previewProduct = Product(
    id = 1,
    name = "Walnut Lounge Chair",
    category = "Furniture",
    department = "Furniture",
    price = 489,
    originalPrice = 649,
    discountPercent = 25,
    rating = 4.5f,
    reviewCount = 312,
    emoji = "🪑",
    colorArgb = 0xFFE8DDD0L,
    description = "Hand-crafted from sustainably sourced walnut with premium cushioning.",
    isSaved = false,
)

// ── Light theme previews ────────────────────────────────────

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Product Detail · Light")
@Composable
private fun ProductDetailSheetPreview() {
    val hazeState = remember { HazeState() }
    MyApplicationTheme {
        Box(Modifier.fillMaxSize().background(WW.Bg)) {
            ProductDetailSheet(
                product = previewProduct,
                hazeState = hazeState,
                onDismiss = {},
                onAddToCart = {},
                onShowPickupStore = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Filters · Light")
@Composable
private fun FiltersSheetPreview() {
    val hazeState = remember { HazeState() }
    MyApplicationTheme {
        Box(Modifier.fillMaxSize().background(WW.Bg)) {
            FiltersSheet(
                hazeState = hazeState,
                onDismiss = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Pickup Store · Light")
@Composable
private fun PickupStoreSheetPreview() {
    val hazeState = remember { HazeState() }
    MyApplicationTheme {
        Box(Modifier.fillMaxSize().background(WW.Bg)) {
            PickupStoreSheet(
                stores = emptyList(),
                hazeState = hazeState,
                onDismiss = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Added to Cart · Light")
@Composable
private fun AddedToCartSheetPreview() {
    val hazeState = remember { HazeState() }
    MyApplicationTheme {
        Box(Modifier.fillMaxSize().background(WW.Bg)) {
            AddedToCartSheet(
                hazeState = hazeState,
                onDismiss = {},
            )
        }
    }
}

// ── Dark theme previews ─────────────────────────────────────

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Product Detail · Dark")
@Composable
private fun ProductDetailSheetDarkPreview() {
    val hazeState = remember { HazeState() }
    MyApplicationTheme(darkTheme = true) {
        Box(Modifier.fillMaxSize().background(WW.Bg)) {
            ProductDetailSheet(
                product = previewProduct,
                hazeState = hazeState,
                onDismiss = {},
                onAddToCart = {},
                onShowPickupStore = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Filters · Dark")
@Composable
private fun FiltersSheetDarkPreview() {
    val hazeState = remember { HazeState() }
    MyApplicationTheme(darkTheme = true) {
        Box(Modifier.fillMaxSize().background(WW.Bg)) {
            FiltersSheet(
                hazeState = hazeState,
                onDismiss = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Pickup Store · Dark")
@Composable
private fun PickupStoreSheetDarkPreview() {
    val hazeState = remember { HazeState() }
    MyApplicationTheme(darkTheme = true) {
        Box(Modifier.fillMaxSize().background(WW.Bg)) {
            PickupStoreSheet(
                stores = emptyList(),
                hazeState = hazeState,
                onDismiss = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Added to Cart · Dark")
@Composable
private fun AddedToCartSheetDarkPreview() {
    val hazeState = remember { HazeState() }
    MyApplicationTheme(darkTheme = true) {
        Box(Modifier.fillMaxSize().background(WW.Bg)) {
            AddedToCartSheet(
                hazeState = hazeState,
                onDismiss = {},
            )
        }
    }
}
