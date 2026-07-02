package com.route.data.repository.cart

import com.route.domain.model.Result
import com.route.domain.model.cart.CartResponse
import com.route.domain.repository.CartRemoteDataSource
import com.route.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val remoteDataSource: CartRemoteDataSource
) : CartRepository {

    override suspend fun addToCart(productId: String): Flow<Result<CartResponse>> {
        return remoteDataSource.addToCart(productId)
    }

    override suspend fun removeFromCart(cartItemId: String): Flow<Result<CartResponse>> {
        return remoteDataSource.removeFromCart(cartItemId)
    }

    override suspend fun updateQuantity(cartItemId: String, count: Int): Flow<Result<CartResponse>> {
        return remoteDataSource.updateQuantity(cartItemId, count)
    }

    override suspend fun getCart(): Flow<Result<CartResponse>> {
        return remoteDataSource.fetchCart()
    }
}