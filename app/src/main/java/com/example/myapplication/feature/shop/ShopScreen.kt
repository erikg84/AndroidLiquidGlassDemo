package com.example.myapplication.feature.shop

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.ui.components.ProductCard
import com.example.myapplication.ui.components.WWChip
import com.example.myapplication.ui.sheets.AddedToCartSheet
import com.example.myapplication.ui.sheets.ProductDetailSheet
import com.example.myapplication.ui.theme.WW
import dev.chrisbanes.haze.HazeState

@Composable
fun ShopScreen(
    hazeState: HazeState,
    onScrollingChanged: (Boolean) -> Unit = {},
    viewModel: ShopViewModel = hiltViewModel(),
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
        modifier = Modifier.fillMaxSize().background(WW.Bg),
        contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 120.dp, bottom = 100.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item(span = { GridItemSpan(2) }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                LazyRow(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    contentPadding = PaddingValues(end = 4.dp),
                ) {
                    itemsIndexed(shopDepartments) { index, dept ->
                        WWChip(
                            label = dept,
                            active = index == uiState.selectedDeptIndex,
                            onClick = { viewModel.onDeptSelected(index) },
                        )
                    }
                }
            }
        }

        items(uiState.products, key = { it.id }) { product ->
            ProductCard(product = product, onClick = { viewModel.onProductClick(product) })
        }
    }

    if (uiState.showProductDetail && uiState.selectedProduct != null) {
        ProductDetailSheet(
            product = uiState.selectedProduct!!,
            hazeState = hazeState,
            onDismiss = { viewModel.onDismissProductDetail() },
            onAddToCart = { viewModel.onAddToCart() },
            onShowPickupStore = {},
        )
    }

    if (uiState.showAddedToCart) {
        AddedToCartSheet(hazeState = hazeState, onDismiss = { viewModel.onDismissAddedToCart() })
    }
}
