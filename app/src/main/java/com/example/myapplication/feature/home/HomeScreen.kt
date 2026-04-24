package com.example.myapplication.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.ui.components.ProductCard
import com.example.myapplication.ui.components.WWChip
import com.example.myapplication.ui.sheets.AddedToCartSheet
import com.example.myapplication.ui.sheets.FiltersSheet
import com.example.myapplication.ui.sheets.PickupStoreSheet
import com.example.myapplication.ui.sheets.ProductDetailSheet
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif
import dev.chrisbanes.haze.HazeState

@Composable
fun HomeScreen(
    hazeState: HazeState,
    onScrollingChanged: (Boolean) -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val gridState = rememberLazyGridState()

    LaunchedEffect(gridState) {
        snapshotFlow { gridState.isScrollInProgress }
            .collect { onScrollingChanged(it) }
    }

    LazyVerticalGrid(
        state = gridState,
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxSize()
            .background(WW.Bg),
        contentPadding = PaddingValues(
            start = 12.dp,
            end = 12.dp,
            top = 120.dp,  // clear floating search bar
            bottom = 100.dp, // clear floating nav bar
        ),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Promo banner — full width
        item(span = { GridItemSpan(2) }) {
            PromoBanner()
        }

        // Category strip — full width
        item(span = { GridItemSpan(2) }) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                LazyRow(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    contentPadding = PaddingValues(end = 4.dp),
                ) {
                    itemsIndexed(homeDepartments) { index, category ->
                        WWChip(
                            label = category,
                            active = index == uiState.selectedCategory,
                            onClick = { viewModel.onCategorySelected(index) },
                        )
                    }
                }
                IconButton(onClick = { viewModel.onShowFilters() }) {
                    Icon(
                        imageVector = Icons.Outlined.Tune,
                        contentDescription = "Filters",
                        tint = WW.InkSoft,
                    )
                }
            }
        }

        // Product grid
        items(uiState.products, key = { it.id }) { product ->
            ProductCard(
                product = product,
                onClick = { viewModel.onProductClick(product) },
            )
        }
    }

    // Bottom sheets
    if (uiState.showProductDetail && uiState.selectedProduct != null) {
        ProductDetailSheet(
            product = uiState.selectedProduct!!,
            hazeState = hazeState,
            onDismiss = { viewModel.onDismissProductDetail() },
            onAddToCart = { viewModel.onAddToCart() },
            onShowPickupStore = { viewModel.onShowPickupStore() },
        )
    }

    if (uiState.showFilters) {
        FiltersSheet(
            hazeState = hazeState,
            onDismiss = { viewModel.onDismissFilters() },
        )
    }

    if (uiState.showPickupStore) {
        PickupStoreSheet(
            stores = uiState.stores,
            hazeState = hazeState,
            onDismiss = { viewModel.onDismissPickupStore() },
        )
    }

    if (uiState.showAddedToCart) {
        AddedToCartSheet(
            hazeState = hazeState,
            onDismiss = { viewModel.onDismissAddedToCart() },
        )
    }
}

@Composable
private fun PromoBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(WW.Primary, RoundedCornerShape(20.dp))
            .padding(20.dp),
    ) {
        Column {
            Text(
                text = "SPRING SALE",
                style = TextStyle(
                    fontFamily = WWMono,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                ),
                color = Color.White.copy(alpha = 0.7f),
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "25% off furniture",
                style = TextStyle(
                    fontFamily = WWSerif,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Italic,
                    letterSpacing = (-0.3).sp,
                ),
                color = Color.White,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Free delivery on orders over \$200",
                style = TextStyle(
                    fontFamily = WWSans,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                ),
                color = Color.White.copy(alpha = 0.8f),
            )
        }
    }
}
