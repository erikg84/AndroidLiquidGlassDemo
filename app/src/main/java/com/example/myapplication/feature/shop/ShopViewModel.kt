package com.example.myapplication.feature.shop

import androidx.lifecycle.ViewModel
import com.example.myapplication.navigation.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class ShopUiState(
    val title: String = "Shop",
    val isLoading: Boolean = false,
)

@HiltViewModel
class ShopViewModel @Inject constructor(
    private val navigator: AppNavigator,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ShopUiState())
    val uiState: StateFlow<ShopUiState> = _uiState.asStateFlow()
}
