package com.route.domain.repository

import com.route.domain.model.Result
import com.route.domain.model.wishlist.WishlistResponse
import kotlinx.coroutines.flow.Flow

interface WishlistRepository {
    suspend fun addToWishlist(productId: String): Flow<Result<WishlistResponse>>
    suspend fun removeFromWishlist(productId: String): Flow<Result<WishlistResponse>>
    suspend fun getWishlist(): Flow<Result<WishlistResponse>>
}

interface WishlistRemoteDataSource {
    suspend fun addToWishlist(productId: String): Flow<Result<WishlistResponse>>
    suspend fun removeFromWishlist(productId: String): Flow<Result<WishlistResponse>>
    suspend fun fetchWishlist(): Flow<Result<WishlistResponse>>
}