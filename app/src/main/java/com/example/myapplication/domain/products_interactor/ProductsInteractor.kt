package com.example.myapplication.domain.products_interactor

import com.example.myapplication.data.repository.IProductListRepository
import com.example.myapplication.domain.models.ProductItem
import com.example.myapplication.domain.converter.IProductConverter
import com.example.myapplication.domain.models.FullProductItem
import org.koin.core.component.KoinComponent

class ProductsInteractor(
    val repository: IProductListRepository,
    val converter: IProductConverter,
) : IProductsInteractor, KoinComponent {

    override suspend fun getProductList(): List<ProductItem> =
        repository.getProductList().products.map { converter.convertToValue(it) }

    override suspend fun getProduct(id: Int): FullProductItem =
        repository.getProduct(id).let(converter::convertToFullProductItem)

}