package com.example.myapplication.feature.you

import androidx.lifecycle.ViewModel
import com.example.myapplication.navigation.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class YouUiState(
    val title: String = "You",
    val isLoading: Boolean = false,
)

@HiltViewModel
class YouViewModel @Inject constructor(
    private val navigator: AppNavigator,
) : ViewModel() {

    private val _uiState = MutableStateFlow(YouUiState())
    val uiState: StateFlow<YouUiState> = _uiState.asStateFlow()
}
