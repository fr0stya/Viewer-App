package com.example.myapplication.domain.products_interactor

import com.example.myapplication.domain.models.FullProductItem
import com.example.myapplication.domain.models.ProductItem

interface IProductsInteractor {

    suspend fun getProductList(): List<ProductItem>

    suspend fun getProduct(id: Int): FullProductItem

}