package com.route.data.repository.wishlist

import com.route.domain.model.Result
import com.route.domain.model.wishlist.WishlistResponse
import com.route.domain.repository.WishlistRemoteDataSource
import com.route.domain.repository.WishlistRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class WishlistRepositoryImpl @Inject constructor(
    private val remoteDataSource: WishlistRemoteDataSource
) : WishlistRepository {

    override suspend fun addToWishlist(productId: String): Flow<Result<WishlistResponse>> {
        return remoteDataSource.addToWishlist(productId)
    }

    override suspend fun removeFromWishlist(productId: String): Flow<Result<WishlistResponse>> {
        return remoteDataSource.removeFromWishlist(productId)
    }

    override suspend fun getWishlist(): Flow<Result<WishlistResponse>> {
        return remoteDataSource.fetchWishlist()
    }
}