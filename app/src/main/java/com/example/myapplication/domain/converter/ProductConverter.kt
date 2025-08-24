package com.example.myapplication.domain.converter

import com.example.myapplication.data.models.ProductApiModel
import com.example.myapplication.domain.models.FullProductItem
import com.example.myapplication.domain.models.ProductItem
import com.example.myapplication.ui.utils.CommonConstants

class ProductConverter : IProductConverter {

    override fun convertToValue(productApiModel: ProductApiModel): ProductItem = ProductItem(
        id = productApiModel.id ?: 0,
        title = productApiModel.title ?: CommonConstants.EMPTY_STRING,
        category = productApiModel.category ?: CommonConstants.EMPTY_STRING,
        price = productApiModel.price?.toString() ?: CommonConstants.EMPTY_STRING,
        rating = productApiModel.rating?.toString() ?: CommonConstants.EMPTY_STRING,
        stock = productApiModel.stock?.toString() ?: CommonConstants.EMPTY_STRING,
        image = productApiModel.images.firstOrNull() ?: CommonConstants.EMPTY_STRING,
    )

    override fun convertToFullProductItem(productApiModel: ProductApiModel): FullProductItem =
        FullProductItem(
            id = productApiModel.id ?: 0,
            title = productApiModel.title ?: CommonConstants.EMPTY_STRING,
            category = productApiModel.category ?: CommonConstants.EMPTY_STRING,
            price = productApiModel.price?.toString() ?: CommonConstants.EMPTY_STRING,
            rating = productApiModel.rating?.toString() ?: CommonConstants.EMPTY_STRING,
            stock = productApiModel.stock?.toString() ?: CommonConstants.EMPTY_STRING,
            description = productApiModel.description ?: CommonConstants.EMPTY_STRING,
            discountPercentage = productApiModel.discountPercentage ?: 0.0,
            brand = productApiModel.brand ?: CommonConstants.EMPTY_STRING,
            images = productApiModel.images,
        )
}