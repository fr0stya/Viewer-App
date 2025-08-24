package com.example.myapplication.data.repository

import com.example.myapplication.data.service.Service
import com.example.myapplication.data.models.ProductApiModel
import com.example.myapplication.data.models.ProductListApiModel
import org.koin.core.component.KoinComponent

class ProductListRepository(
    val service: Service
): IProductListRepository, KoinComponent {

    override suspend fun getProductList(): ProductListApiModel = service.getProductList()

    override suspend fun getProduct(id: Int): ProductApiModel = service.getProduct(id)

}

