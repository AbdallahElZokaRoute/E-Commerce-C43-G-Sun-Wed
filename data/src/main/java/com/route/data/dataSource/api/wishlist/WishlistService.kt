package com.route.data.dataSource.api.wishlist

import com.route.data.model.wishlist.WishlistResponseDM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface WishlistService {
    @POST("wishlist")
    suspend fun addToWishlist(@Body body: Map<String, String>): Response<WishlistResponseDM>

    @DELETE("wishlist/{productId}")
    suspend fun removeFromWishlist(@Path("productId") productId: String): Response<WishlistResponseDM>

    @GET("wishlist")
    suspend fun getWishlist(): Response<WishlistResponseDM>
}