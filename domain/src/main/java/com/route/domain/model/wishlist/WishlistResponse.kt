package com.route.domain.model.wishlist

import com.route.domain.model.products.ProductItem

data class WishlistResponse(
    val status: String? = null,
    val count: Int? = null,
    val data: List<ProductItem>? = null
)