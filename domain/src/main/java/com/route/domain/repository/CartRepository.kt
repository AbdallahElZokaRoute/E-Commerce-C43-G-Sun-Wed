package com.route.domain.repository

import com.route.domain.model.Result
import com.route.domain.model.cart.CartResponse
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    suspend fun addToCart(productId: String): Flow<Result<CartResponse>>
    suspend fun removeFromCart(cartItemId: String): Flow<Result<CartResponse>>
    suspend fun updateQuantity(cartItemId: String, count: Int): Flow<Result<CartResponse>>
    suspend fun getCart(): Flow<Result<CartResponse>>
}

interface CartRemoteDataSource {
    suspend fun addToCart(productId: String): Flow<Result<CartResponse>>
    suspend fun removeFromCart(cartItemId: String): Flow<Result<CartResponse>>
    suspend fun updateQuantity(cartItemId: String, count: Int): Flow<Result<CartResponse>>
    suspend fun fetchCart(): Flow<Result<CartResponse>>
}