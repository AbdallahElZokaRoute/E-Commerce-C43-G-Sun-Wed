package com.route.domain.model.cart

import com.route.domain.model.products.ProductItem

data class CartResponse(
    val status: String? = null,
    val message: String? = null,
    val numOfCartItems: Int? = null,
    val cartId: String? = null,
    val data: CartData? = null
)

data class CartData(
    val id: String? = null,
    val cartOwner: String? = null,
    val products: List<CartProductItem>? = null,
    val totalCartPrice: Int? = null
)

data class CartProductItem(
    val count: Int? = null,
    val id: String? = null,
    val product: ProductItem? = null,
    val price: Int? = null
)
