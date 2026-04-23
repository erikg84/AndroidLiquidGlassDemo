package com.example.myapplication.navigation

import kotlinx.coroutines.flow.SharedFlow

interface AppNavigator {
    val navigationCommands: SharedFlow<NavigationCommand>
    fun navigateTo(destination: AppDestinations)
    fun navigateBack()
}

sealed class NavigationCommand {
    data class NavigateTo(val destination: AppDestinations) : NavigationCommand()
    data object Back : NavigationCommand()
}
