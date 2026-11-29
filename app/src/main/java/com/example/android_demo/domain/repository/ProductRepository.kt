package com.example.android_demo.domain.repository

import com.example.android_demo.domain.model.Product

interface ProductRepository {

    suspend fun getProducts(): List<Product>
}