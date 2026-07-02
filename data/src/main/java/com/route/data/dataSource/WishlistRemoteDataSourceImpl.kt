package com.route.data.dataSource

import com.route.data.dataSource.api.wishlist.WishlistService
import com.route.data.dataSource.utils.safeApiCall
import com.route.data.mapper.wishlist.toDomainEntity
import com.route.domain.model.Result
import com.route.domain.model.wishlist.WishlistResponse
import com.route.domain.repository.WishlistRemoteDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class WishlistRemoteDataSourceImpl @Inject constructor(
    private val service: WishlistService
) : WishlistRemoteDataSource {

    override suspend fun addToWishlist(productId: String): Flow<Result<WishlistResponse>> {
        return safeApiCall(
            apiCall = { service.addToWishlist(mapOf("productId" to productId)) },
            mapper = { it.toDomainEntity() }
        )
    }

    override suspend fun removeFromWishlist(productId: String): Flow<Result<WishlistResponse>> {
        return safeApiCall(
            apiCall = { service.removeFromWishlist(productId) },
            mapper = { it.toDomainEntity() }
        )
    }

    override suspend fun fetchWishlist(): Flow<Result<WishlistResponse>> {
        return safeApiCall(
            apiCall = { service.getWishlist() },
            mapper = { it.toDomainEntity() }
        )
    }
}