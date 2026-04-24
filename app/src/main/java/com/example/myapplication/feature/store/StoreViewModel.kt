package com.example.myapplication.feature.store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.StoreRepository
import com.example.myapplication.model.PickupStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StoreUiState(
    val stores: List<PickupStore> = emptyList(),
    val activeStore: PickupStore? = null,
    val isLoading: Boolean = true,
)

@HiltViewModel
class StoreViewModel @Inject constructor(private val storeRepo: StoreRepository) : ViewModel() {

    val uiState: StateFlow<StoreUiState> = storeRepo.getAllFlow()
        .map { stores -> StoreUiState(stores = stores, activeStore = stores.firstOrNull { it.isActive }, isLoading = false) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StoreUiState())

    fun setActive(store: PickupStore) { viewModelScope.launch { storeRepo.setActive(store.id) } }
}
