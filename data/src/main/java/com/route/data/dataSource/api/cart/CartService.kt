package com.route.data.dataSource.api.cart

import com.route.data.model.cart.CartResponseDM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface CartService {
    @POST("cart")
    suspend fun addToCart(@Body body: Map<String, String>): Response<CartResponseDM>

    @DELETE("cart/{productId}")
    suspend fun removeFromCart(@Path("productId") productId: String): Response<CartResponseDM>

    @PUT("cart/{productId}")
    suspend fun updateQuantity(
        @Path("productId") productId: String,
        @Body body: Map<String, Int>
    ): Response<CartResponseDM>

    @GET("cart")
    suspend fun getCart(): Response<CartResponseDM>
}