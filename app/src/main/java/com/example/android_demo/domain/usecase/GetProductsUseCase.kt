package com.example.android_demo.domain.usecase

import com.example.android_demo.domain.model.Product
import com.example.android_demo.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(

    private val repository: ProductRepository
) {

    suspend operator fun invoke(): List<Product>{

        return repository.getProducts()
    }
}