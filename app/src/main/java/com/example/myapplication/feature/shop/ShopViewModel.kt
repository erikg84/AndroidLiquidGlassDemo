package com.example.myapplication.feature.shop

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.CartRepository
import com.example.myapplication.data.repository.ProductRepository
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

val shopDepartments = listOf("All", "Power Tools", "Hand Tools", "Paint & Finish", "Garden", "Kitchen & Bath")

data class ShopUiState(
    val products: List<Product> = emptyList(),
    val selectedDeptIndex: Int = 0,
    val selectedProduct: Product? = null,
    val showProductDetail: Boolean = false,
    val showAddedToCart: Boolean = false,
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ShopViewModel @Inject constructor(
    private val productRepo: ProductRepository,
    private val cartRepo: CartRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ShopUiState())
    val uiState: StateFlow<ShopUiState> = _uiState.asStateFlow()

    private val _selectedDept = MutableStateFlow<String?>(null)

    init {
        viewModelScope.launch {
            _selectedDept.flatMapLatest { dept ->
                if (dept == null) productRepo.getAllFlow() else productRepo.getByDepartmentFlow(dept)
            }.collect { products ->
                _uiState.update { it.copy(products = products) }
            }
        }
    }

    fun onDeptSelected(index: Int) {
        _selectedDept.value = if (index == 0) null else shopDepartments[index]
        _uiState.update { it.copy(selectedDeptIndex = index) }
    }

    fun onProductClick(product: Product) {
        _uiState.update { it.copy(selectedProduct = product, showProductDetail = true) }
    }
    fun onDismissProductDetail() { _uiState.update { it.copy(showProductDetail = false) } }
    fun onAddToCart() {
        val product = _uiState.value.selectedProduct ?: return
        viewModelScope.launch { cartRepo.addOrIncrement(product.id) }
        _uiState.update { it.copy(showProductDetail = false, showAddedToCart = true) }
    }
    fun onDismissAddedToCart() { _uiState.update { it.copy(showAddedToCart = false) } }
}
