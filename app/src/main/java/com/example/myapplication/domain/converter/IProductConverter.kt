package com.example.myapplication.domain.converter

import com.example.myapplication.data.models.ProductApiModel
import com.example.myapplication.domain.models.FullProductItem
import com.example.myapplication.domain.models.ProductItem

interface IProductConverter {

    fun convertToValue(productApiModel: ProductApiModel): ProductItem

    fun convertToFullProductItem(productApiModel: ProductApiModel): FullProductItem

}