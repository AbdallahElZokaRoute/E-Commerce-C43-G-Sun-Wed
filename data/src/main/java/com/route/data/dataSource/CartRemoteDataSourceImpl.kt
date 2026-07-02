package com.route.data.dataSource.cart

import com.route.data.dataSource.utils.safeApiCall
import com.route.data.mapper.cart.toDomainEntity
import com.route.domain.model.Result
import com.route.domain.model.cart.CartResponse
import com.route.domain.repository.CartRemoteDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CartRemoteDataSourceImpl @Inject constructor(
    private val service: com.route.data.dataSource.api.cart.CartService
) : CartRemoteDataSource {

    override suspend fun addToCart(productId: String): Flow<Result<CartResponse>> {
        return safeApiCall(
            apiCall = { service.addToCart(mapOf("productId" to productId)) },
            mapper = { it.toDomainEntity() }
        )
    }

    override suspend fun removeFromCart(cartItemId: String): Flow<Result<CartResponse>> {
        return safeApiCall(
            apiCall = { service.removeFromCart(cartItemId) },
            mapper = { it.toDomainEntity() }
        )
    }

    override suspend fun updateQuantity(cartItemId: String, count: Int): Flow<Result<CartResponse>> {
        return safeApiCall(
            apiCall = { service.updateQuantity(cartItemId, mapOf("count" to count)) },
            mapper = { it.toDomainEntity() }
        )
    }

    override suspend fun fetchCart(): Flow<Result<CartResponse>> {
        return safeApiCall(
            apiCall = { service.getCart() },
            mapper = { it.toDomainEntity() }
        )
    }
}