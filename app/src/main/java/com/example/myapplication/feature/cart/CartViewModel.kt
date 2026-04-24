package com.example.myapplication.feature.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.CartRepository
import com.example.myapplication.model.CartItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val subtotal: Int = 0,
    val isLoading: Boolean = true,
)

@HiltViewModel
class CartViewModel @Inject constructor(private val cartRepo: CartRepository) : ViewModel() {

    val uiState: StateFlow<CartUiState> = cartRepo.getCartFlow()
        .map { items ->
            CartUiState(
                items = items,
                subtotal = items.sumOf { it.product.price * it.quantity },
                isLoading = false,
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CartUiState())

    fun increment(item: CartItem) {
        viewModelScope.launch { cartRepo.updateQuantity(item.id, item.quantity + 1) }
    }

    fun decrement(item: CartItem) {
        viewModelScope.launch { cartRepo.updateQuantity(item.id, item.quantity - 1) }
    }

    fun remove(item: CartItem) {
        viewModelScope.launch { cartRepo.removeItem(item.id) }
    }

    fun clear() {
        viewModelScope.launch { cartRepo.clear() }
    }
}
