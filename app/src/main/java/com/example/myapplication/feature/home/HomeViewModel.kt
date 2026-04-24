package com.example.myapplication.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.CartRepository
import com.example.myapplication.data.repository.ProductRepository
import com.example.myapplication.data.repository.StoreRepository
import com.example.myapplication.model.PickupStore
import com.example.myapplication.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

val homeDepartments = listOf("All", "Furniture", "Power Tools", "Hand Tools", "Lighting", "Paint & Finish", "Garden", "Kitchen & Bath")

data class HomeUiState(
    val products: List<Product> = emptyList(),
    val stores: List<PickupStore> = emptyList(),
    val selectedCategory: Int = 0,
    val selectedProduct: Product? = null,
    val showProductDetail: Boolean = false,
    val showFilters: Boolean = false,
    val showPickupStore: Boolean = false,
    val showAddedToCart: Boolean = false,
    val cartCount: Int = 0,
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val productRepo: ProductRepository,
    private val cartRepo: CartRepository,
    private val storeRepo: StoreRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _selectedDept = MutableStateFlow<String?>(null)

    init {
        viewModelScope.launch {
            _selectedDept.flatMapLatest { dept ->
                if (dept == null) productRepo.getAllFlow() else productRepo.getByDepartmentFlow(dept)
            }.collect { products ->
                _uiState.update { it.copy(products = products) }
            }
        }
        viewModelScope.launch {
            cartRepo.getCartCountFlow().collect { count ->
                _uiState.update { it.copy(cartCount = count) }
            }
        }
        viewModelScope.launch {
            storeRepo.getAllFlow().collect { stores ->
                _uiState.update { it.copy(stores = stores) }
            }
        }
    }

    fun onProductClick(product: Product) {
        _uiState.update { it.copy(selectedProduct = product, showProductDetail = true) }
    }
    fun onDismissProductDetail() { _uiState.update { it.copy(showProductDetail = false) } }
    fun onShowFilters() { _uiState.update { it.copy(showFilters = true) } }
    fun onDismissFilters() { _uiState.update { it.copy(showFilters = false) } }
    fun onShowPickupStore() { _uiState.update { it.copy(showPickupStore = true) } }
    fun onDismissPickupStore() { _uiState.update { it.copy(showPickupStore = false) } }
    fun onAddToCart() {
        val product = _uiState.value.selectedProduct ?: return
        viewModelScope.launch { cartRepo.addOrIncrement(product.id) }
        _uiState.update { it.copy(showProductDetail = false, showAddedToCart = true) }
    }
    fun onDismissAddedToCart() { _uiState.update { it.copy(showAddedToCart = false) } }
    fun onCategorySelected(index: Int) {
        _selectedDept.value = if (index == 0) null else homeDepartments[index]
        _uiState.update { it.copy(selectedCategory = index) }
    }
}
