package com.example.myapplication.data.models

data class ProductApiModel(
    val id: Int? = null,
    val title: String? = null,
    val category: String? = null,
    val price: Double? = null,
    val rating: Double? = null,
    val stock: Int? = null,
    val description: String?,
    val discountPercentage: Double?,
    val brand: String?,
    val images: List<String>
)
