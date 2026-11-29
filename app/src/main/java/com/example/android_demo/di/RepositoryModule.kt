package com.example.android_demo.di

import com.example.android_demo.data.repository.ProductRepositoryImpl
import com.example.android_demo.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRepository(
        implemenatation: ProductRepositoryImpl
    ): ProductRepository
}