package com.example.myapplication.feature.you

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.ProductRepository
import com.example.myapplication.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class YouUiState(
    val savedItems: List<Product> = emptyList(),
    val isLoading: Boolean = true,
)

@HiltViewModel
class YouViewModel @Inject constructor(private val productRepo: ProductRepository) : ViewModel() {

    val uiState: StateFlow<YouUiState> = productRepo.getSavedFlow()
        .map { saved -> YouUiState(savedItems = saved, isLoading = false) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), YouUiState())

    fun toggleSaved(product: Product) {
        viewModelScope.launch { productRepo.setSaved(product.id, !product.isSaved) }
    }
}
