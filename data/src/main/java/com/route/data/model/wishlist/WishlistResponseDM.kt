package com.route.data.model.wishlist

import com.google.gson.annotations.SerializedName
import com.route.data.model.products.ProductDM

data class WishlistResponseDM(
    @SerializedName("status") val status: String? = null,
    @SerializedName("count") val count: Int? = null,
    @SerializedName("data") val data: List<ProductDM>? = null,
    @SerializedName("message") val message: String? = null
)