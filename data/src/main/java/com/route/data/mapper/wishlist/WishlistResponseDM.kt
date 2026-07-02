package com.route.data.mapper.wishlist

import com.route.data.mapper.products.toDomainProduct
import com.route.data.model.wishlist.WishlistResponseDM
import com.route.domain.model.wishlist.WishlistResponse

fun WishlistResponseDM.toDomainEntity() = WishlistResponse(
    status = status,
    count = count,
    data = data?.map { it.toDomainProduct() }
)