package com.example.myapplication.model

data class PickupStore(
    val id: Int,
    val name: String,
    val address: String,
    val city: String,
    val distance: String,
    val stock: String,
    val stockCount: Int,
    val isActive: Boolean = false,
    val isLowStock: Boolean = false,
    val readyTime: String,
    val phone: String,
    val hours: String,
)
