package com.example.myapplication.data.repository

import com.example.myapplication.data.models.ProductApiModel
import com.example.myapplication.data.models.ProductListApiModel

interface IProductListRepository {

    suspend fun getProductList(): ProductListApiModel

    suspend fun getProduct(id: Int): ProductApiModel

}