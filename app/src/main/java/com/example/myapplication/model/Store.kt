package com.example.myapplication.model

data class PickupStore(
    val name: String,
    val distance: String,
    val stock: String,
    val isActive: Boolean = false,
    val isLowStock: Boolean = false,
    val readyTime: String,
)

val sampleStores = listOf(
    PickupStore(
        name = "North Irving",
        distance = "2.3 mi",
        stock = "In stock · 6",
        isActive = true,
        readyTime = "Ready today",
    ),
    PickupStore(
        name = "Plano West",
        distance = "5.8 mi",
        stock = "In stock · 12",
        readyTime = "Ready today",
    ),
    PickupStore(
        name = "Lewisville",
        distance = "9.1 mi",
        stock = "Low stock · 2",
        isLowStock = true,
        readyTime = "Ready tomorrow",
    ),
)
