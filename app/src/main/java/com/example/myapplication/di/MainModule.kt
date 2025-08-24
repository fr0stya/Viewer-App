package com.example.myapplication.di

import com.example.myapplication.data.service.Service
import com.example.myapplication.data.repository.IProductListRepository
import com.example.myapplication.data.repository.ProductListRepository
import com.example.myapplication.domain.products_interactor.IProductsInteractor
import com.example.myapplication.domain.products_interactor.ProductsInteractor
import com.example.myapplication.ui.viewmodel.MainViewModel
import com.example.myapplication.domain.converter.IProductConverter
import com.example.myapplication.domain.converter.ProductConverter
import com.example.myapplication.ui.viewmodel.DetailsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

val mainModule = module {
    single<IProductsInteractor> { ProductsInteractor(get(), get()) }

    single<IProductListRepository> { ProductListRepository(get()) }

    single<Service> {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create<Service>()
    }

    viewModel<MainViewModel> { MainViewModel(get()) }

    viewModel<DetailsViewModel> { DetailsViewModel(get()) }

    single<IProductConverter> { ProductConverter() }
}