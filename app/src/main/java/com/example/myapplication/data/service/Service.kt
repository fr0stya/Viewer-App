package com.example.myapplication.data.service

import com.example.myapplication.data.models.ProductApiModel
import com.example.myapplication.data.models.ProductListApiModel
import retrofit2.http.GET
import retrofit2.http.Path

interface Service {

    @GET("products")
    suspend fun getProductList(): ProductListApiModel

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: Int): ProductApiModel

}