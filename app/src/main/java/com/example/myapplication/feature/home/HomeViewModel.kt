package com.example.myapplication.feature.home

import androidx.lifecycle.ViewModel
import com.example.myapplication.model.Product
import com.example.myapplication.model.sampleProducts
import com.example.myapplication.navigation.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

val categories = listOf("All", "Power tools", "Hand tools", "Furniture", "Paint", "Lighting")

data class HomeUiState(
    val products: List<Product> = sampleProducts,
    val selectedCategory: Int = 0,
    val selectedProduct: Product? = null,
    val showProductDetail: Boolean = false,
    val showFilters: Boolean = false,
    val showPickupStore: Boolean = false,
    val showAddedToCart: Boolean = false,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val navigator: AppNavigator,
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun onProductClick(product: Product) {
        _uiState.update { it.copy(selectedProduct = product, showProductDetail = true) }
    }

    fun onDismissProductDetail() {
        _uiState.update { it.copy(showProductDetail = false) }
    }

    fun onShowFilters() {
        _uiState.update { it.copy(showFilters = true) }
    }

    fun onDismissFilters() {
        _uiState.update { it.copy(showFilters = false) }
    }

    fun onShowPickupStore() {
        _uiState.update { it.copy(showPickupStore = true) }
    }

    fun onDismissPickupStore() {
        _uiState.update { it.copy(showPickupStore = false) }
    }

    fun onAddToCart() {
        _uiState.update { it.copy(showProductDetail = false, showAddedToCart = true) }
    }

    fun onDismissAddedToCart() {
        _uiState.update { it.copy(showAddedToCart = false) }
    }

    fun onCategorySelected(index: Int) {
        val filtered = if (index == 0) {
            sampleProducts
        } else {
            val keyword = categories[index].lowercase()
            sampleProducts.filter { it.category.lowercase().contains(keyword) }
        }
        _uiState.update { it.copy(selectedCategory = index, products = filtered) }
    }
}
