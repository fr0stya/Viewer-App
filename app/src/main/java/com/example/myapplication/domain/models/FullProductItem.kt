package com.example.myapplication.domain.models

data class FullProductItem(
    val id: Int,
    val title: String,
    val category: String,
    val price: String,
    val rating: String,
    val stock: String,
    val description: String,
    val discountPercentage: Double,
    val brand: String,
    val images: List<String>
)
