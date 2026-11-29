package com.example.android_demo.data.repository

import com.example.android_demo.domain.model.Product
import com.example.android_demo.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(): ProductRepository {
    override suspend fun getProducts(): List<Product> {

        return listOf(

            Product(
                id=1,
                title = "Mobile Phone",
                description = "Android Smartphone",
                price = 299.0,
                thumbnail = ""
            ),
            Product(
                id=2,
                title = "Laptop",
                description = "Professional lapto",
                price = 899.0,
                thumbnail = ""
            )
        )
    }


}