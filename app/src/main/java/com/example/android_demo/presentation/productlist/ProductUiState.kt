package com.example.android_demo.presentation.productlist

import androidx.core.app.NotificationCompat.MessagingStyle.Message
import com.example.android_demo.domain.model.Product

sealed interface ProductUiState {

    data object Loading: ProductUiState

    data class Success(
        val producta: List<Product>
    ): ProductUiState

    data class Error(
        val message: String
    ): ProductUiState

}